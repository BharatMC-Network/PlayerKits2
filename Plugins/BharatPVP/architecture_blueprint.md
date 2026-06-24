# 🏛️ BharatPVP: Pro-Grade Network Architecture

This document outlines the decentralized infrastructure of BharatPVP. This is a **Cloud-Native Hybrid Architecture** designed for high concurrency (1,000+ players) and infinite horizontal scalability.

---

## 🛠️ The Tech Stack
*   **Engine:** Paper/Spigot (1.20.x+)
*   **Orchestration:** Velocity / BungeeCord (Cross-server movement).
*   **Persistence (SQL):** PostgreSQL (Centralized truth for Kits, Arenas, and Profiles).
*   **Real-time State (Redis):** Lettuce Async Driver. Handles Queueing, Parties, Heartbeats, and Pub/Sub alerts.
*   **Map Management:** SlimeWorldManager (API-based fast world cloning).

---

## 📡 1. The Dynamic Network Flow
The network utilizes a **Masterless Discovery** pattern. Every server instance is self-aware.

### **The Heartbeat Sequence:**
1.  **Startup:** Server generates a Unique ID (e.g., `LOBBY-3a1f`) and identifies its type from `config.yml`.
2.  **Registration:** Logs into Redis `pvp:network:servers` and starts a 5s pulse.
3.  **Discovery:** When a match is found, any Lobby can scan this Redis list to find an "Alive" Arena server.
4.  **Auto-Removal:** If a node stops pulsing for 10s, it is purged from the network.

---

## ⚔️ 2. The Match Life-Cycle (Exact Flow)

### **Phase A: The Request**
*   **Player** clicks a kit in the Lobby Selector.
*   **Lobby Server** pushes a JSON entry into the Redis Global Queue (`pvp:global_queue`).
*   **Master Lock:** Only ONE Lobby server (the one holding the Redis NX Lock) processes the queue to find a match.

### **Phase B: Handshake**
*   Matched! The Master Lobby server picks a random Arena Template from **PostgreSQL**.
*   Master Lobby broadcasts a `MatchRequestPacket` via Redis Pub/Sub (`CH_MATCHMAKING`).
*   **Arena Node** picks up the packet, clones the Slime world, and broadcasts an `ArenaStatusPacket` saying "I'm ready!"

### **Phase C: Combat**
*   **ProxyManager** sends a `BungeeCord:Connect` packet to move both players to the Arena server.
*   **CombatManager** freezes players, applies Kits from **PostgreSQL**, and handles the 3s countdown.
*   **CombatListener** tracks Hits, Combos, and Potions thrown.

### **Phase D: Persistence**
*   **Match Ends:** Winner/Loser detected.
*   **Elo Math:** Calculated asynchronously. Results saved to **PostgreSQL**.
*   **Cosmetics:** Winner's `KILL_EFFECT` triggered globally on the arena.
*   **Cleanup:** Players sent back to a random Lobby; Arena world is unloaded and deleted.

---

## 🎨 3. The Cosmetic & Settings Engine
Every player has a **Global Profile**.

*   **Profiles** are cached in the `RankingManager` using **Caffeine** for ultra-fast access.
*   **Synchronicity:** When a player changes a setting (e.g., `/settings` or `/cosmetics`), a `meta_sync` packet is fired.
*   **Result:** All servers refresh that player's local cache immediately. A player never has to "re-set" their preferences when switching servers.

---

## 📊 4. Developer API & Admin Control
*   **`/network`**: View live node status and player distribution.
*   **`/arena`**: (DB Integrated) High-speed arena configuration.
*   **`/kit`**: (DB Integrated) NBT-safe kit editing.
*   **Redis CLI Debugging:** Monitor the heartbeat via `HGETALL pvp:network:servers`.

---

## 🚀 Scaling Strategy
To add capacity:
1.  **Copy the Arena Server** folder to a new machine.
2.  **Point it** to the same PostgreSQL and Redis instances.
3.  **Start.** It will immediately appear in `/network` and start hosting duels. No Velocity configuration needed.

---
**BharatPVP Infrastructure | Designed for BharatMC Network**
