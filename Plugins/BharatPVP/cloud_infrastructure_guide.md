# 🏛️ BharatPVP Cloud Infrastructure Guide

This document serves as the Technical Specification for the BharatPVP Combat Engine. It explains how we achieve horizontal scalability and zero-lag performance using Cloud technologies.

---

## 🛰️ 1. Distributed Networking (Redis)
We use **Redis** as the "Nervous System" of the network.

### Heartbeat Pulse
Every server node runs an async task every 5 seconds that sends a "Pulse" to Redis.
*   **Key:** `pvp:network:servers` (Hash)
*   **Data Sent:** `ID`, `IP:Port`, `Type` (LOBBY/ARENA), `Fighting Count`, `Queue Count`.
*   **Purpose:** Allows the Proxy (Velocity) and Matchmaker to "discover" new servers instantly without reloading configs.

### Global Messaging
*   `CH_MATCHMAKING`: Sends duel requests between servers.
*   `CH_ARENA_STATUS`: Tells the network when a map is being edited or is broken.
*   `CH_GLOBAL_ALERTS`: Syncs cross-server invites (Parties) and Staff alerts.

---

## 📦 2. Stateless Map Storage (SlimeWorldManager + SQL)
Traditional servers store maps on the Hard Drive (HDD). We store them in the **Cloud (PostgreSQL)**.

### The Virtual Memory Loop:
1.  **Template Storage**: Maps are stored as binary blobs in the `arenas` table.
2.  **On-Demand Loading**: When a match starts, SWM pulls the blob into the server's **RAM**.
3.  **Virtualization**: A temporary world is created. Players fight.
4.  **Instant Cleanup**: When the match ends, the world is deleted from RAM.
*   **Result:** 0MB disk usage for matches and 100% protection against map griefing.

---

## 🛡️ 3. Security: Modern Proxy Forwarding
We use Velocity's **Modern Forwarding** to ensure that only your Proxy can connect to your Backend servers.

*   **The Shared Secret**: Every Paper server and your Velocity proxy share a matching `forwarding-secret`.
*   **Effect**: Even if someone finds your server's IP address, they cannot join directly. They MUST go through the Velocity Proxy.

---

## 👥 4. Party Synchronization (Redis-Only)
Parties are no longer stored in server memory. They exist in the **Redis Cloud**.

*   **Invite TTL**: Invites use the Redis `EXPIRE` command (60s). This prevents "ghost invites" from cluttering the DB.
*   **Cross-Server Movement**: Because the party data is in Redis, a leader in Lobby-1 and a member in Lobby-2 are still technically "Together" and can be teleported to the same Arena server for a match.

---

## 📊 5. Data Persistence (PostgreSQL)
*   **Profiles**: Kills, Deaths, and ELO are saved to SQL immediately.
*   **Global Spawn**: The `/setlobby` command saves coordinates to the DB, ensuring every server uses the same hub exit point.

---

## 📈 6. Scaling Strategy
1.  **Adding a Server**: Copy-paste your "Base Server" template.
2.  **Configuration**: Change the `serverId` in `config.yml`.
3.  **Velocity**: Add the server to `velocity.toml` and run `/velocity reload`.
4.  **The Result**: The server instantly reports to Redis, and the Matchmaker starts sending it players.

---

**Built by Antigravity for BharatMC.** 🚀💎⚔️
