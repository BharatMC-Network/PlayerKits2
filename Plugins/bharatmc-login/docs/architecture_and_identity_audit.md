# BharatMC V5.0 — Authentication & Player Identity Architecture

## 1. Single Authoritative Identity Model

A player on BharatMC is authoritatively classified into one of three mutually exclusive identity categories:

```text
               INCOMING CONNECTION
                       │
         ┌─────────────┴─────────────┐
         ▼                           ▼
Is Bedrock / Floodgate?      Is Java Client?
(Prefix '.', XUID, MSB=0)            │
         │                           │
         ▼                           ▼
[BEDROCK_FLOODGATE]       Mojang Premium Check
                          (PreLogin forceOnlineMode)
                                     │
                        ┌────────────┴────────────┐
                        ▼                         ▼
                  [JAVA_PREMIUM]            [JAVA_CRACKED]
```

### Identity Classifications:
1. **`JAVA_PREMIUM`**:
   - **Identifier**: Real Mojang UUID (e.g., `8667ba71-b85a-4004-af54-457a9734eed7`) and Mojang-verified username.
   - **Handshake**: Authenticated cryptographically by Mojang at proxy pre-login via `forceOnlineMode()`.
   - **Database**: `player_type = 'premium'`, `uuid = <mojang_uuid>`, `premium_uuid = <mojang_uuid>`, `ingame_password = NULL`.
   - **In-Game Flow**: Seamless bypass into lobby without password challenge.

2. **`JAVA_CRACKED`**:
   - **Identifier**: Deterministic offline UUID generated via `UUID.nameUUIDFromBytes("OfflinePlayer:" + username)`.
   - **Handshake**: Offline mode proxy handshake (`forceOfflineMode()`).
   - **Database**: `player_type = 'cracked'`, `uuid = <offline_uuid>`, `ingame_password = <argon2id_hash>`.
   - **In-Game Flow**: Captured into virtual Auth Limbo until authenticated via `/login <password>` or `/register <password> <password>`.

3. **`BEDROCK_FLOODGATE`**:
   - **Identifier**: Deterministic Floodgate UUID (MSB == 0L, e.g. `00000000-0000-0000-xxxx-xxxxxxxxxxxx`), Xbox User ID (XUID), and dot-prefixed username (e.g. `.PlayerName`).
   - **Handshake**: Authenticated via Floodgate/Geyser encrypted handshake.
   - **Database**: `player_type = 'bedrock'`, `uuid = <floodgate_uuid>`, `ingame_password = NULL`.
   - **In-Game Flow**: Seamlessly routed to lobby without Limbo capture or password challenge. Any Java ghost rows under bare names are soft-deleted.

---

## 2. Session Architecture & Zero-Trust Verification

### Redis Session Key & Value
- **Key**: `auth:session:<username.toLowerCase()>`
- **Value**: `<client_ip>:<player_uuid>` (e.g. `127.0.0.1:8667ba71-b85a-4004-af54-457a9734eed7`)
- **TTL**: Continuous 24 hours (`86400s`), refreshed on player disconnect.
- **Security Invariant**:
  - A session is **invalid** if the connecting IP does not match the session IP.
  - A session is **invalid** if the connecting player's UUID does not match the bound UUID in the session.
  - An imposter connecting from the same IP (shared network, dorm, LAN, CGNAT) under the same username cannot hijack another identity's session because their UUID will mismatch.

### Backend Trust Boundary
Every backend server (e.g. `BharatPVP`) executes zero-trust verification in `PlayerJoinEvent`:
1. Queries Redis key `auth:session:<player.getName().toLowerCase()>`.
2. Fails closed: If Redis is unreachable, kicks player with security reconnect message.
3. If no session exists, kicks player immediately.
4. Splits session value on `:`: asserts `sessionUuid.equalsIgnoreCase(player.getUniqueId().toString())`.
5. If UUID mismatches, kicks the spoofer with `[ZeroTrust] Identity verification failed. Session does not match player UUID.`

---

## 3. Sequence Flows

### Java Premium Flow
```text
Client                Velocity Proxy (BharatLogin)              Mojang API                 Backend (Paper/Leaf)
  │                                │                                │                               │
  ├────── Handshake / PreLogin ───►│                                │                               │
  │                                ├──── Verify Account Type ──────►│                               │
  │                                │◄─── Returns Mojang UUID ───────┤                               │
  │                                ├──── forceOnlineMode()          │                               │
  │◄───── Encryption Request ──────┤                                │                               │
  ├────── Encryption Response ────►│ (Mojang Cryptographic Handshake)                               │
  │                                ├──── Store Session in Redis ───────────────────────────────────►│ (auth:session:user -> ip:uuid)
  │                                ├──── Route directly to Backend Lobby ──────────────────────────►│
  │                                │                                                                ├─ Validates Session & UUID
  │◄───────────────────────────────┴──── Connects to World ─────────────────────────────────────────┤
```

### Java Cracked Flow
```text
Client                Velocity Proxy (BharatLogin)              Virtual Limbo              Backend (Paper/Leaf)
  │                                │                                │                               │
  ├────── Handshake / PreLogin ───►│                                │                               │
  │                                ├──── forceOfflineMode()         │                               │
  │                                ├──── Assign Stable Offline UUID │                               │
  │                                ├──── Capture into Auth Limbo ──►│                               │
  │◄───── In Virtual World ────────┼────────────────────────────────┤                               │
  ├────── /login <password> ──────►│ (Verify Argon2id via Worker)   │                               │
  │                                ├──── Check DB & 2FA             │                               │
  │                                ├──── Create Session in Redis ───┼──────────────────────────────►│ (auth:session:user -> ip:uuid)
  │                                ├──── Release from Limbo ────────┤                               │
  │                                ├──── Connect to Backend Lobby ─────────────────────────────────►│
  │                                │                                                                ├─ Validates Session & UUID
  │◄───────────────────────────────┴──── Connects to World ─────────────────────────────────────────┤
```

### Bedrock / Floodgate Flow
```text
Bedrock Client           Geyser / Floodgate                  Velocity Proxy                   Backend
      │                           │                                 │                            │
      ├───── RakNet Handshake ───►│                                 │                            │
      │                           ├─ Encrypted Floodgate Auth ─────►│                            │
      │                           │  (MSB=0 UUID, XUID, '.' prefix) ├─ Detects Bedrock           │
      │                           │                                 ├─ Creates Redis Session ───►│ (auth:session:user -> ip:uuid)
      │                           │                                 ├─ Bypasses Limbo Capture    │
      │                           │                                 ├─ Soft-deletes Java ghost   │
      │                           │                                 ├─ Routes to Lobby ─────────►│
      │                           │                                 │                            ├─ Validates Session & UUID
      │◄──────────────────────────┴─────────────────────────────────┴── Connects to World ───────┤
```

---

## 4. Mode Switching & Session Invalidation Matrix

| Trigger / Action | DB Changes | Redis Session Status | Player State |
| :--- | :--- | :--- | :--- |
| **`/premium`** | Sets `player_type='premium'`, clears password | Purges session, premium cache, uuid cache | Kicked with instructions to rejoin via Mojang launcher |
| **`/cracked`** | Sets `player_type='cracked'`, updates password | Purges session, premium cache, uuid cache | Kicked with instructions to rejoin via offline launcher |
| **`/changepassword`** | Updates `ingame_password` | Deletes old session, re-issues fresh session bound to UUID/IP | Stays online in active session |
| **`/forcechangepassword`** | Admin updates password | Deletes active Redis session | Captured into Limbo to force re-authentication |
| **`/forcedestroysession`** | None | Deletes active Redis session | Captured into Limbo immediately |
| **`/unregister`** | Sets `status='deleted'` | Deletes session and cache keys | Disconnected from proxy |
| **`/logout`** | None | Deletes active Redis session | Java: captured into Limbo; Bedrock: clean disconnect |
| **Proxy Restart** | None | `clearAllSessions()` scans & deletes `auth:session:*` | All players must re-authenticate |

---

## 5. Failure Modes & Mitigations

1. **Redis Completely Down**:
   - PreLogin/Join: Fails closed. Prevents unauthenticated routing to backends.
   - Backend: Fails closed. Any backend join without an accessible Redis verification is rejected.
2. **Database Down**:
   - Login commands fail with user-friendly retry notifications ("Authentication server is syncing").
   - Existing active sessions in Redis continue operating without disruption.
3. **Argon2 Thread Saturation**:
   - Isolated in a dedicated bounded worker pool (`BharatLogin-Crypto-Worker`). Netty threads and Velocity scheduler threads remain completely unaffected during traffic spikes.
4. **Ghost Reconnect / Dual Login**:
   - `evictGhostSession` matches raw username, clean name, dot name, UUID, and XUID. Immediately disconnects ghost connections and publishes clean disconnect events to backends.
