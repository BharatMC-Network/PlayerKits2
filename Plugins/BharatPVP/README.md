# BharatPVP - High Performance Multi-Server Duels & FFA

Welcome to the development of **BharatPVP**. The absolute focus of this project is high scalability, zero-blocking (no single load on the main thread), and cross-server compatibility.

## 🏗️ Architecture & Infrastructure

To ensure a lightweight load and support multiple servers natively, we employ a distributed microservice-like architecture:

1. **Lobby Servers:** Lightweight servers where players spawn. These servers only handle cosmetic features, leaderboards, and the **Matchmaking Queue**.
2. **Arena/Game Servers:** Dedicated servers where the actual gameplay happens. These servers don't handle queuing; they just wait for the network to send them players and start the match.
3. **The Synchronization Layer (Redis):** Instead of making database calls every second, servers will communicate over Redis Pub/Sub. When a match is found in the lobby, Redis tells the Arena server to prepare the arena, and the Proxy (Velocity/Bungee) routes the players.
4. **The Persistent Storage (PostgreSQL):** PostgreSQL will be the single source of truth. Read/Write actions happen *asynchronously* only upon login and logout, or at the end of a match.

### 🧠 The Ranked System (Chess-Style Placement)

Inspired by professional ELO systems:
- **Placement Phase:** New players must play **5 placement matches**. Before their first match, they select a "Playstyle/Confidence Level" (e.g., Beginner, Advanced, Veteran). This gives them a hidden starting MMR (Matchmaking Rating).
- **Placement Matches:** Based on wins/losses in these 5 matches, their ELO rating swings dramatically.
- **Tiers (1 to 5):** After 5 games, they are assigned a visible Rank Tier.
  - **Tier 5:** Lowest (e.g., 0 - 800 ELO)
  - **Tier 4:** (801 - 1200 ELO)
  - **Tier 3:** (1201 - 1600 ELO)
  - **Tier 2:** (1601 - 2000 ELO)
  - **Tier 1:** Highest / Grandmaster (2001+ ELO)

## 📦 Ecosystem & Libraries (Selected for Our Use Case)

To guarantee the "best possible" and "very lightweight" resource usage, we have mapped these specific libraries to our exact requirements:

1. **io.lettuce (Lettuce Redis Client)**
   - *Use Case:* Matchmaking synchronization and cross-server communication.
   - *Why:* Unlike Jedis, Lettuce is fully asynchronous (Netty-based). When the Lobby server hunts for an open Arena server and sends the matched players, it won't freeze the main thread waiting for an answer.
2. **com.zaxxer (HikariCP) & org.postgresql**
   - *Use Case:* Storing Elo, Tiers, Match History, and Placement Status.
   - *Why:* HikariCP is mathematically the fastest JDBC connection pool. We only trigger queries asynchronously on PlayerJoin/Quit.
3. **com.github.ben-manes.caffeine (Caffeine Cache)**
   - *Use Case:* Local server memory storage during a match.
   - *Why:* When a player kills another player, we don't want to query the database to get their Elo to calculate the new Elo. Caffeine holds their active profile in memory instantly during their session and destroys it asynchronously when they quit.
4. **revxrsal.lamp (Lamp Command Framework)**
   - *Use Case:* Slash commands (`/duel`, `/stats`, `/arena`).
   - *Why:* It parses commands on separate threads if requested and eliminates massive `if/else` ladders, making adding new kits or duel types effortless.
5. **fr.mrmicky.fastboard (FastBoard)**
   - *Use Case:* Scoreboards for lobbies (showing Elo) and Arenas (showing opponent health).
   - *Why:* A 1-class lightweight scoreboard API that uses raw packets, ensuring zero-flicker and minimal server load for rapid updates like HP changes.

## 🚀 "No Single Load" Principle

The golden rule for this plugin's code:
- **Main Thread:** Used ONLY for Minecraft API interactions (spawning entities, hitting players, teleporting).
- **Async Threads:** Used for *everything else*. Database read/writes, Redis Pub/Sub, Elo calculations, matching logic, and network requests will be strictly isolated to threads outside of the primary tick loop.
