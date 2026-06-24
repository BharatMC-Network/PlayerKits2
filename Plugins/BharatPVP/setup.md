# 🛡️ BharatPVP — Complete Production Setup Guide

> **Covers**: Infrastructure, Plugin Config, Database, Redis, Velocity Proxy, Arenas,
> Kits, FFA, Cosmetics, and all new systems (Spectate, Bounty, Party Duels, Elo Decay).

---

## 📋 Prerequisites Checklist

Before you start, make sure you have the following ready:

| Requirement | Version | Notes |
|-------------|---------|-------|
| Java | 21+ | Paper requires Java 21 |
| Paper / Folia | 1.21.x | Both supported |
| Velocity Proxy | 3.x | With `Velocity-CTD` jar |
| PostgreSQL | 14+ | For player profiles, match history, kits |
| Redis | 7+ | Required for cross-server queue & party |
| SlimeWorldManager | Latest | For per-match world cloning (ARENA servers only) |
| LiteBans | Latest | For moderation integration |
| PlaceholderAPI | 2.11+ | For scoreboards & holograms |
| DecentHolograms *(optional)* | Latest | For lobby leaderboard holograms |

---

## 🏗️ Step 1 — PostgreSQL Database Setup

Run these SQL statements **once** to create all required tables:

```sql
-- Player profiles & Elo
CREATE TABLE IF NOT EXISTS player_profiles (
    uuid         UUID PRIMARY KEY,
    username     VARCHAR(16) NOT NULL,
    last_seen    TIMESTAMP DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS player_mode_stats (
    uuid         UUID REFERENCES player_profiles(uuid),
    mode         VARCHAR(32) NOT NULL,
    elo          INT DEFAULT 1000,
    wins         INT DEFAULT 0,
    matches      INT DEFAULT 0,
    last_match   TIMESTAMP DEFAULT NOW(),
    PRIMARY KEY (uuid, mode)
);

-- Match history
CREATE TABLE IF NOT EXISTS match_history (
    id           SERIAL PRIMARY KEY,
    winner_uuid  UUID NOT NULL,
    loser_uuid   UUID NOT NULL,
    winner_name  VARCHAR(16),
    loser_name   VARCHAR(16),
    mode         VARCHAR(32) NOT NULL,
    arena_name   VARCHAR(64),
    elo_change   INT DEFAULT 0,
    duration_sec INT DEFAULT 0,
    played_at    TIMESTAMP DEFAULT NOW()
);

-- Kits
CREATE TABLE IF NOT EXISTS kits (
    name         VARCHAR(64) PRIMARY KEY,
    mode         VARCHAR(32) NOT NULL,
    contents     TEXT NOT NULL,  -- serialized Base64 item array
    icon         TEXT,
    created_by   UUID
);

-- Arenas
CREATE TABLE IF NOT EXISTS arenas (
    name            VARCHAR(64) PRIMARY KEY,
    arena_type      VARCHAR(16) DEFAULT 'NORMAL',
    allowed_modes   TEXT,        -- comma-separated
    spawn1          TEXT,
    spawn2          TEXT,
    corner1         TEXT,
    corner2         TEXT,
    center          TEXT,
    safezone_radius DOUBLE PRECISION DEFAULT 0,
    safezone_height DOUBLE PRECISION DEFAULT 0,
    safezone_depth  DOUBLE PRECISION DEFAULT 0,
    display_name    VARCHAR(64)
);

-- Lobby hotbar items
CREATE TABLE IF NOT EXISTS lobby_items (
    slot   INT PRIMARY KEY,
    data   TEXT NOT NULL
);

-- Coins (for Bounty System rewards)
CREATE TABLE IF NOT EXISTS player_coins (
    uuid   UUID PRIMARY KEY REFERENCES player_profiles(uuid),
    coins  INT DEFAULT 0
);
```

> ✅ **Tip:** Create a dedicated DB user for the plugin — don't use the `postgres` superuser in production.
```sql
CREATE USER bharatpvp_user WITH PASSWORD 'your_secure_password';
GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO bharatpvp_user;
GRANT USAGE, SELECT ON ALL SEQUENCES IN SCHEMA public TO bharatpvp_user;
```

---

## ⚡ Step 2 — Redis Setup

Redis is **required**. It handles:
- Global cross-server matchmaking queue
- Party system (invites, membership)
- Matchmaking master lock (prevents duplicate matches)
- Real-time alerts and scoreboard sync

```bash
# Start Redis (Linux / WSL)
redis-server --requirepass "your_redis_password" --daemonize yes

# Verify it's running
redis-cli -a your_redis_password ping
# Expected output: PONG
```

If using a hosted Redis (e.g., Redis Cloud, Aiven), just set the `host`, `port`, and `password` in `config.yml`.

---

## 🌐 Step 3 — Velocity Proxy Setup

1. Place `Velocity-CTD.jar` into your Velocity `plugins/` folder.
2. In `velocity.toml`, register all your servers:
```toml
[servers]
  lobby-1  = "127.0.0.1:25566"
  arena-1  = "127.0.0.1:25567"
  arena-2  = "127.0.0.1:25568"
  # Add more arena servers as needed — plugin auto-scales!

[forced-hosts]
  # Optional: your domain → lobby

try = ["lobby-1"]
```
3. Set `online-mode = true` on Velocity, `offline-mode` on all backend servers (bungeecord/velocity mode must match your setup).

---

## 🔌 Step 4 — Plugin Installation (Per Server)

### Lobby Server
1. Copy `BharatPVP.jar` to `plugins/`
2. Start once to generate `plugins/BharatPVP/config.yml`
3. Edit `config.yml`:
```yaml
server:
  type: "LOBBY"

database:
  host: "your_db_host"
  port: 5432
  database: "bharatpvp"
  username: "bharatpvp_user"
  password: "your_secure_password"

redis:
  host: "your_redis_host"
  port: 6379
  password: "your_redis_password"
```
4. Restart the server.

### Arena Server(s)
Same as above, but change:
```yaml
server:
  type: "ARENA"
```

> ℹ️ Each Arena server **auto-generates its own unique ID** on boot.
> You can run unlimited Arena servers pointing at the same DB/Redis — they all auto-register.

### FFA Server *(optional separate server)*
```yaml
server:
  type: "FFA"
```

---

## 🗺️ Step 5 — Arena Setup

### 5a. Import your map into SlimeWorldManager (ARENA server)
```
# In-game as OP:
/swm import <folder_name> mysql
```
This moves the map from disk into your database. You can delete the folder after.

### 5b. Teleport into the map and configure it
```
/arena tp <map_name>
```
Stand at each position and run:
```
/arena pos1 <map_name>       ← Player 1 spawn
/arena pos2 <map_name>       ← Player 2 spawn
/arena center <map_name>     ← Center point (used for safezone)
/arena corner1 <map_name>    ← Arena boundary corner 1
/arena corner2 <map_name>    ← Arena boundary corner 2
```

### 5c. Link a kit to the arena
```
/arena link <map_name> NoDebuff
/arena link <map_name> Sumo
```

### 5d. (Optional) Set arena type
```
/arena type <map_name> SUMO    ← enables fall = loss logic
/arena type <map_name> NORMAL  ← default
```

### 5e. Set safezone (for FFA arenas)
```
/arena safezone <map_name> <radius> <height> <depth>
# Example: /arena safezone ffa_map 8 4 2
```

### 5f. Unload the map
```
/swm unload <map_name>
```

---

## ⚔️ Step 6 — Kit Setup (Do once on any server)

### Create a kit
1. Put on the armor, potions, and weapons you want in your inventory exactly as you want players to have them
2. Run:
```
/battlekit create NoDebuff
```
3. Set the display icon (hold the item you want as the GUI icon):
```
/battlekit seticon NoDebuff
```
4. Verify:
```
/battlekit list
```

---

## 🏠 Step 7 — Lobby Spawn Setup

```
# Stand at your desired spawn point and run:
/bharatpvp setlobby
```

Players will be sent here after matches and on join.

---

## 🏝️ Step 8 — FFA Setup

### On your FFA server (or FFA arena on the ARENA server):
1. Import the FFA map: `/swm import ffa_world mysql`
2. Teleport in: `/arena tp ffa_world`
3. Set center spawn: `/arena center ffa_world`
4. Set safezone: `/arena safezone ffa_world 10 5 3`
5. Set arena type: `/arena type ffa_world FFA`
6. Link a kit: `/arena link ffa_world NoDebuff`
7. Unload: `/swm unload ffa_world`

---

## 🎁 Step 9 — Lobby Hotbar Items

Set up the clickable hotbar items players get on lobby join:

```
/lobbyitem set 0 DIAMOND_SWORD "§b§lDuel" "§7Click to find a match"
/lobbyitem set 1 GRASS_BLOCK   "§a§lFFA"  "§7Click to enter the FFA arena"
/lobbyitem set 2 YELLOW_BED    "§e§lParty" "§7Manage your party"
/lobbyitem set 4 NETHER_STAR   "§d§lCosmetics" "§7Customize your kills"
/lobbyitem set 8 PAPER          "§f§lStats" "§7View your statistics"
```

---

## 🔧 Step 10 — Permissions

Give these permissions to your staff and players:

| Permission | Who | Effect |
|-----------|-----|--------|
| `bharatpvp.admin` | Staff/Owners | Full admin access, bypass all protections |
| `bharatpvp.stats` | All players | Use `/stats` command |
| `bharatpvp.spectate` | All players | Use `/spectate` |
| `bharatpvp.build` | Builders only | Use `/build` mode to edit arenas |
| `bharatpvp.battlekit.create` | Staff | Create kits |
| `bharatpvp.arena.manage` | Staff | Manage arenas |

---

## 🔍 Step 11 — Verify Everything Works

Run through this checklist after full setup:

```
✅ Lobby server starts without errors in console
✅ ARENA server starts without errors in console
✅ /battlekit list shows your kits
✅ /arena gui shows your arenas
✅ Queue a player → match found → teleport to arena → match starts
✅ Kill a player → Elo updates → both sent to lobby
✅ /stats shows correct Elo after match
✅ /history shows the match you just played
✅ FFA: join → spawn in safezone → can't be damaged in safezone
✅ FFA: 10 kill streak → bounty placed → other player claims it
✅ /spectate <player> → enters spectator mode → /stopspectate → returns to lobby
✅ /party create → /party invite <player> → /party duel <other_leader>
✅ Redis: redis-cli HLEN pvp:global_queue updates while in queue
```

---

## ❌ Common Errors & Fixes

| Error | Cause | Fix |
|-------|-------|-----|
| `Redis connection refused` | Redis not running or wrong host/port | Start Redis, check `config.yml` |
| `Failed to connect to PostgreSQL` | Wrong DB credentials | Double check `username`/`password`/`database` name |
| `SlimeWorldManager not found` | SWM jar missing on ARENA server | Add SWM to `plugins/` on ARENA servers only |
| `Arena world 'match-xxx' not found` | SWM MySQL loader config issue | Verify SWM has DB connection in its own `config.yml` |
| `Player not found or stats not loaded` | Profile load failed | Check DB tables exist (Step 1 SQL) |
| `You cannot use this command while in a match` | Working as intended | Use `/leavefight` to forfeit |
| Players can break blocks in lobby | Missing `bharatpvp.admin` | Set `serverType: LOBBY` in config |
| Elo not updating after match | `match.ranked = false` | Queue via `/openranked` not `/openunranked` |

---

## 📡 PlaceholderAPI Integration

Use these placeholders in scoreboards, holograms, and tab:

| Placeholder | Returns |
|------------|---------|
| `%bharatpvp_elo%` | Player's current Elo (active mode) |
| `%bharatpvp_wins%` | Total wins |
| `%bharatpvp_losses%` | Total losses |
| `%bharatpvp_winrate%` | Win % |
| `%bharatpvp_in_fight%` | Number of active matches network-wide |
| `%bharatpvp_queue_count%` | Players currently in queue |
| `%bharatpvp_killstreak%` | Current FFA killstreak |
| `%bharatpvp_rank%` | Rank tier name (Bronze, Silver, Gold…) |

---

## 🚀 Scaling to Multiple Arena Servers

The plugin is built for horizontal scaling out of the box:

1. Clone the ARENA server folder
2. Change the port (`server.properties`)
3. Register it in `velocity.toml` (e.g., `arena-3 = "127.0.0.1:25569"`)
4. Start it — it auto-registers with the same Redis/DB

The `QueueManager` master lock ensures only **one** Lobby server runs matchmaking at a time, preventing duplicate matches.

---

> 💬 **Need help?** Check the console logs on both the Lobby and Arena servers first.
> Most issues are either a Redis connection problem or a missing DB table.
