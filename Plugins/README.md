# 🇮🇳 BharatMC v5.0 "Ultimate" Infrastructure

This repository contains the unified core for BharatMC, bridging the Web Dashboard, Discord Services, and high-traffic Minecraft Servers.

## 🚀 The "Nitro Bridge" Approach (v5.0 Innovation)
Unlike traditional systems that use periodic polling, BharatMC v5.0 utilizes a **Reactive Push Architecture**:

1.  **Reactive Hooks**: The Backend utilizes Sequelize hooks (`afterCreate`) on the `QueuedCommand` model.
2.  **Instant Pulse**: When a command is generated (Store Purchase/Vote), it is instantly pushed through the `EnhancedWebSocketManager`.
3.  **Atomic Execution**: Connected servers receive commands in <50ms. A 60-second database lock (`Queued` status) ensures zero duplicate deliveries.
4.  **Deduplication**: The `CommandJobManager` (Plugin-side) provides a secondary memory-lock layer for absolute safety.

## 🛠️ Technology Stack
- **Frontend**: Vite + React + TypeScript (Resilient UI with automatic `ChunkLoadError` recovery).
- **Backend**: Express + TypeScript (Node.js Reactive Bridge Engine).
- **Primary DB**: PostgreSQL (Relational data: Finance, Orders, Identities, Permissions).
- **Secondary DB**: MongoDB (High-volume data: Ticket Threads, Chat Logs, Event History).
- **The Glue**: Redis (Real-time Pub/Sub, Global Player Locking, and High-Speed Caching).

## 🔒 Security & Stability Standards
- **Plugin Signature**: All plugin-to-backend communication requires an HMAC signature + API Key validation.
- **Version Tracking**: Frontend periodically polls the version header to force-refresh during deployments, preventing UI crashes.
- **Sync Guard**: `BharatSync` utilizes Redis pulses to prevent "Split-Brain" data loss during cross-server server jumps.
- **Self-Healing**: Automated cleanup tasks (`resetStaleQueuedCommands`) recover lost commands if a server crashes during execution.

## 📂 Project Structure
- `/bmc/backend`: The Reactive Bridge Engine and API.
- `/bmc/frontend`: The Premium Staff & User Dashboard.
- `/BharatSync`: Core cross-server synchronization and reward delivery plugin.
- `/BharatMCSocial`: Integrated social, identity, and bridge connector.
- `/BMC-Auction`: Real-time cross-server auction house bridge.

---
*Maintained by BharatMC Development. Engineered for Zero-Latency and Maximum Scalability.*
