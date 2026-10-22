# BharatMC Network: Player Authentication, Session Lifecycle & Command Delivery Architecture

Comprehensive technical documentation for developers and server administrators regarding player authentication, session synchronization, and cross-server store order/vote delivery between Velocity (`bharatmc-login`), Paper sub-servers (`Bharat-core`), and the Web Backend (`bmc/backend`).

---

## 1. Network Architecture Overview

```
                      +---------------------------------------+
                      |       Minecraft Client (Java/Bedrock) |
                      +-------------------+-------------------+
                                          |
                                          v
                      +-------------------+-------------------+
                      |      Velocity Proxy (:25565)          |
                      |   Plugin: bharatmc-login (v5.0.0)     |
                      |  - EmbeddedAuthLimbo (Virtual Server) |
                      |  - Modern Packet Translators (1.7-26x)|
                      +----------+-----------------+----------+
                                 |                 |
     Postgres DB Write / Read    |                 | Pub/Sub Events, Session Leases
                                 v                 v
                 +---------------+----+       +----+---------------+
                 |  PostgreSQL DB     |       |    Redis Hub       |
                 | - users            |       | - auth:session:*   |
                 | - user_ips         |       | - network:players  |
                 | - queued_commands  |       | - Pub/Sub Channels |
                 +---------------+----+       +----+---------------+
                                 ^                 ^
                                 |                 |
                   Polls / Updates Status          | Pub/Sub Command Dispatch
                                 |                 |
                      +----------+-----------------+----------+
                      |        BMC Node.js Web Backend        |
                      |   Service: CommandExecutionManager    |
                      |  - Tracks online player server locs   |
                      |  - Dispatches Orders, Votes, Rewards  |
                      +-------------------+-------------------+
                                          |
                  Redis Pub/Sub Channel: `bharatsync:commands:<server>`
                                          |
                                          v
                      +-------------------+-------------------+
                      |       Paper Sub-Servers (Survival/LS) |
                      |   Plugin: Bharat-core (v1.0.0)        |
                      |  - RedisManager (Jedis Subscriber)    |
                      |  - StoreCommandManager (Sync Exec)    |
                      |  - Kit & Crates Inventory Guards      |
                      +-------------------+-------------------+
                                          |
                                          v
                      +-------------------+-------------------+
                      |  Execution Confirmation to Backend    |
                      | Channel: `bharatsync:command_results` |
                      +---------------------------------------+
```

---

## 2. Player Authentication & Session State Machine

### 2.1 Connection States (`bharatmc-login`)
1. **`HANDSHAKE` / `LOGIN`**:
   - Player initiates connection.
   - For cracked players: Auto-detects protocol version (1.8 through modern 1.21.11 / 26.x).
   - For Bedrock players: Handled via Floodgate API; prefixed with `.` (or configured prefix).
2. **`CONFIGURATION`** (1.20.2+):
   - Injects custom `KnownPacks`, `RegistryData`, `UpdateTags`, and sends `FinishConfiguration`.
3. **`PLAY` (Embedded Auth Limbo)**:
   - Player is placed inside the virtual auth limbo.
   - Hotbar slot 0 placed with tutorial/auth book silently.
   - If sticky IP session is active and valid: player auto-logs in and routes directly to their target server.
   - Otherwise, player executes `/login <password>` or `/register <password> <confirm>`.

### 2.2 Redis Keys Maintained per Player
| Redis Key | Type | TTL | Description |
| :--- | :--- | :--- | :--- |
| `auth:session:<username>` | String (UUID) | 24h (Configurable) | Active session lease token |
| `auth:owner:<username>` | String (ConnId) | 30s Heartbeat | Atomic lease preventing concurrent logins |
| `player:current_server:<username>` | String | 24h | Current connected server name (e.g. `survival`) |
| `network:player_servers` | Hash (User -> Server) | Persistent | Central routing registry used by the Web Backend |
| `auth:grace:<username>` | String (Server) | 120s | Fast-reconnect target server upon disconnect |

---

## 3. Command Delivery Pipeline (Orders & Votes)

Commands generated from store checkouts or vote listeners follow this lifecycle:

```
[Web Store / Vote Site] 
       │
       ▼
Insert into PostgreSQL `queued_commands` (Status: 'Pending')
       │
       ▼
CommandExecutionManager.processPendingCommands() [Every 3s]
       │
       ├─► 1. Check Target Server Online Status
       │       └── If server offline -> Hold Command (Kept 'Pending')
       │
       ├─► 2. Check Player Online Status (isPlayerOnline)
       │       └── If player offline -> Hold Command (Kept 'Pending')
       │
       ├─► 3. Check Player Server Location
       │       └── If player is in Lobby/Limbo instead of Target -> Hold Command
       │
       ▼
All Checks Pass: Mark status = 'Processing' -> 'Sent'
Publish payload to Redis Channel: `bharatsync:commands:<server>`
       │
       ▼
[Paper Server: Bharat-core StoreCommandManager]
       │
       ├─► Deduplication check (60s window)
       ├─► Kit / Crate Inventory check (Prevents item drops on full inventory)
       ├─► Main Thread execution (`Bukkit.dispatchCommand`)
       │
       ▼
Send execution result to Redis Channel: `bharatsync:command_results`
       │
       ▼
[BMC Backend: CommandExecutionManager]
Update PostgreSQL `queued_commands`:
       ├─► If Success: status = 'Completed', executed_at = NOW()
       │   └── Triggers updateOrderStatus / updateVoteStatus
       └─► If Delayed (Inventory Full): status = 'Pending', delay_retry = true
```

---

## 4. Common Issues & Root Causes

### 4.1 Bedrock Player Identity Desynchronization
* **Symptom:** Bedrock players buy ranks, kits, or vote, but commands stay `Pending` indefinitely.
* **Cause:** Floodgate prefixes Bedrock usernames with `.` (e.g., `.Player123`). When the player votes or orders from the website, they enter `Player123`.
* **Fix:** The backend `CommandExecutionManager` must check both `ign` and `.` + `ign` against the online players map.

### 4.2 Server Name Inconsistency
* **Symptom:** Commands are marked `Sent`, but Paper servers never execute them.
* **Cause:** `queued_commands.server` says `svglifesteal` or `Survival`, while Paper `Bharat-core/config.yml` defines `server-name: survival`.
* **Fix:** Ensure Paper `server-name` strictly matches the backend server identifier, or ensure `BharatCore` subscribes to normalized forms.

### 4.3 `chunks_biomes` DecoderException on 1.21.11 Clients
* **Symptom:** Players on Minecraft 1.21.11 instantly disconnect when joining auth-limbo.
* **Cause:** Packet ID `0x0D` was mapped to `ChunkBatchStart` instead of `0x0C`. 1.21.11 interpreted `0x0D` as `chunks_biomes`.
* **Fix:** Implemented in `Modern12111ProtocolAdapter` and `Modern26xProtocolAdapter` (`0x0C` for start, `0x0B` for finished).

### 4.4 Redis Command Interrupted Warnings
* **Symptom:** `Redis pool error: Command interrupted. Using fallback cache.` in proxy logs.
* **Cause:** Netty threads interrupted during rapid connection disconnects while waiting on synchronous Lettuce connections.
* **Fix:** Added automatic single-attempt retry with thread interrupt flag clearing in `RedisManager.java`.

---

## 5. Verification & Health Check Commands

### Test Redis Pub/Sub from CLI
```bash
# Listen to commands sent to survival server:
redis-cli -a "<password>" SUBSCRIBE "bharatsync:commands:survival"

# Listen to command delivery feedback:
redis-cli -a "<password>" SUBSCRIBE "bharatsync:command_results"
```

### Inspect Queued Commands in PostgreSQL
```sql
-- Check stalled pending commands
SELECT id, minecraft_username, command, server, status, created_at, error_message 
FROM queued_commands 
WHERE status IN ('Pending', 'Processing', 'Sent') 
ORDER BY id DESC LIMIT 20;
```
