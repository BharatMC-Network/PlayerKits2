# 🗺️ BharatPVP Master Architecture & Development Roadmap

This is the exhaustive, from-scratch specification and roadmap for building **BharatPVP**, a highly scalable, multi-server PvP and Duels network. This document serves as the master engineering plan.

---

## 🏗️ Core Engineering Philosophy
1. **Absolute Asynchrony:** The Minecraft main tick thread (`Server Thread`) must only be used for interacting with the native Bukkit/Paper API (moving players, dealing damage, spawning blocks). **Everything else** (File I/O, Database calls, Matchmaking logic, JSON parsing, Redis signaling) must occur on isolated, detached background threads.  
2. **Stateless Game Servers:** An Arena server should not inherently "know" anything about a player permanently. It only knows what Redis and the Database tell it for the duration of the match. If an Arena server crashes, the network simply spins up another one with zero data loss.
3. **The "Prove It" Mechanics:** Eliminate grinding from 0 Elo. Force players to estimate their own skill, test them strictly, and place them immediately into highly competitive brackets (Tiers 1-5).

---

## ✅ Phase 1: Environment & Foundational Identity (COMPLETED)
*Objective: Prepare the Java ecosystem and establish the fastest possible data pipelines.*

### 1.1 The Dependency Matrix
- **Paper API (1.21.1):** The core fork. Provides native async entity tracking and chunk loading APIs.
- **HikariCP:** The lightest, mathematically fastest SQLite/PostgreSQL connection pool.
- **Lettuce:** Replaces Jedis. Netty-based, fully asynchronous Redis driver.
- **Caffeine:** High-performance, near-cache system to hold player stats in live memory.
- **TriumphGui:** The best anti-duplication, object-oriented GUI library for Paper.
- **Lamp:** Advanced command framework that handles async command execution automatically.

### 1.2 Database & Storage (PostgreSQL)
- **Table Construction:** Created `player_profiles` table explicitly holding `uuid, playstyle, placement_matches_played, placement_wins, elo, tier`.
- **Query Optimization:** Implemented `ON CONFLICT (uuid) DO UPDATE` for hyper-fast single-query UPSERT mechanics during player logout.

### 1.3 Memory Persistence (Caffeine)
- Cached the `PlayerProfile` upon login.
- Configured a 30-minute `ExpireAfterAccess` rule. If the velocity proxy redirects them, or they mysteriously disconnect, the server effortlessly clears their memory footprint without memory leaks.

### 1.4 Initial UX (The Placement GUI)
- Implemented TriumphGui bound to a `UI_TOAST_CHALLENGE_COMPLETE` auditory cue.
- Displays the cinematic "Prove It" title to forcefully lock users into declaring their skill bracket.

---

## 📡 Phase 2: The Redis Messaging Protocol (In Progress)
*Objective: Build the cross-server nervous system.*

### 2.1 The Lettuce Reactor
- Implement `RedisManager.java` which initializes an asynchronous connection loop linking back to the Redis host.
- Build automatic retry/reconnect sequences so if the Redis docker container goes down, Minecraft servers pause matching instead of throwing violent `NullPointerExceptions`.

### 2.2 Pub/Sub JSON Payload Contracts
We must build strict Data Transfer Objects (DTOs) converted to JSON using Gson.
- **`MatchRequestEvent`:** Sent by Lobby. 
  - `{"requesterServer": "lobby-1", "uuid": "...", "elo": 1500, "mode": "nodebuff"}`
- **`ArenaFoundEvent`:** Sent by Arena. 
  - `{"targetServer": "arena-1", "matchId": "...", "player1": "uuid", "player2": "uuid"}`
- **`MatchResultEvent`:** Sent by Arena. 
  - `{"winner": "uuid", "loser": "uuid", "mode": "nodebuff"}`

---

## ⚔️ Phase 3: The Matchmaking & ELO Engine
*Objective: Process queue ticks and mathematical Elo adjustments.*

### 3.1 The Rank Math (Calculations)
- **The Elo Formula:** Implement standard chess ELO logic (`1 / (1 + 10 ^ ((opponentElo - playerElo) / 400))`).
- **K-Factor Tuning:** Unranked/Placements get a massive K-Factor (e.g., K=100) leading to huge rank swings. 1000+ matches played use a small K-Factor (e.g., K=16) meaning highly stable ranks.
- **Placement Logic:** If a player completes 5 matches, calculate their final `tier`. If they declared Tier 1 but scored 0 wins, hard-drop their Elo to 800 (Tier 5).

### 3.2 The Expanding Queue Tick Loop
- When queued, players are added to a `ConcurrentSkipListSet` or similar thread-safe collection.
- A ticking `Runnable` scans the queue every 1 second.
- **The Tolerance System:** Base tolerance is `+/- 25 Elo`. Every 5 seconds spent waiting, expand tolerance by `10 Elo`. Max out at `+/- 300 Elo`. Ensures players always find a match eventually, but prioritizes perfect matches first.

---

## 🗺️ Phase 4: SlimeWorldManager & Arena Lifecycle
*Objective: Instantiate arenas mid-air seamlessly in 50 milliseconds.*

### 4.1 Memory-Based Map Instancing
- We will integrate the **SlimeWorldManager API** (or FastAsyncWorldEdit).
- **Why?** Normal Minecraft worlds load from disk, freeze the thread, and consume hundreds of megabytes. SWM compresses small PvP maps into a few kilobytes and injects them directly into the server RAM dynamically.
- **Lifecycle:**
  1. Arena server receives `MatchRequestEvent`.
  2. Spawns `nodebuff_arena_template` into RAM as `match-uuid-1234`.
  3. Sends `ArenaFoundEvent` to proxy.
  4. Once players quit/die, Arena server unloads the map, completely wiping it from existence (auto-cleaning).

---

## 🤺 Phase 5: Core Combat Flow & Proxy Routing
*Objective: Handle what happens when two players actually meet.*

### 5.1 Proxy Teleportation
- Hook into the Velocity/BungeeCord Plugin Messaging channel (or execute proxy commands).
- Lobby server instructs the proxy: "Send PlayerA and PlayerB to arena-1 immediately".

### 5.2 Sandbox Isolation
- When the players land in `arena-1`, they are frozen inside specific coordinates on the newly instantiated SlimeWorld.
- **The Countdown:** 
  - Second 3: High note.
  - Second 2: High note.
  - Second 1: High note.
  - GO: Ender Dragon Growl. Unfreeze players.

### 5.3 Death & Conclusion
- Capture `PlayerDeathEvent`.
- Immediately cancel standard drops (unless requested by mode).
- Arena Server mathematically resolves Elo changes, applies them to local Caffeine temp-profiles, and fires `MatchResultEvent` back to the origin Lobby.
- Eject both players back to the Lobby and delete the SlimeWorld.

---

## ✨ Phase 6: FastBoard & UI Polish
*Objective: The Premium Visual Finish.*

### 6.1 The Flicker-Free Scoreboards
- Build `ScoreboardManager.java` wrapping `fr.mrmicky:FastBoard`.
- **Lobby Board:**
  - `Profile` -> Tier, Elo, W/L Ratio.
  - `Status` -> Idle / Queued (with animated dots `.` `..` `...`).
- **Arena Board:**
  - `Match` -> Opponent Name, Ping.
  - `Combat Status` -> Opponent HP (tracked live via `EntityDamageEvent`).

### 6.2 The Command Registry
- Hook `revxrsal.lamp` for executing:
  - `/duel <player>` (Creates a targeted Redis payload for a private duel).
  - `/stats <player>` (Queries PostgreSQL asynchronously and renders in a TriumphGui menu).
  - `/arenaadmin` (Commands to set template spawn-points).

---

## 🚀 Phase 7: Quality Assurance & Load Testing
*Objective: Ensure it survives reality.*

- **Chaos Testing:** Spawn 500 fake player profiles locally. Connect 5 fake lobbies. Flood the Redis Pub/Sub with 500 simultaneous match requests to test `MatchRequestEvent` queue sorting bandwidth.
- **Edge Cases Handling:** 
  - Player disconnects during the 3-second countdown. (Auto-cancel match, delete map).
  - Proxy crashes mid-game. (Ensure Caffeine cache sweeps data securely back to PostgreSQL via Shutdown Hook).
