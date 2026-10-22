# OpenSpec Change Proposal: Native Prisma Migration, Database Integrity & Resilience

## 1. Context & Motivation
The BharatMC backend transitioned from a hybrid persistence architecture (legacy Sequelize shims and unmanaged transactions) to a production-hardened, high-concurrency microservice stack:
- Modern endpoints use native `@prisma/client` and interactive transactions (`prisma.$transaction(async (tx) => { ... })`).
- High-concurrency wallet transactions, balance deductions, and store checkouts now feature atomic Lua-based distributed locking (`withDistributedLock`) via Redis to eliminate race conditions and double-spending.
- Bedrock username handling across the entire network has been strictly unified to the `.` (dot) prefix (e.g. `.Player123`), eliminating legacy `*` and `_` anomalies.
- PostgreSQL performance on high-cardinality tables (`queued_commands`, `orders`) has been optimized with zero-downtime composite and partial indexes.
- Real-time observability has been fortified with `/health/live` and `/health/ready` dependency probes.

## 2. Scope of Changes & Architecture Hardening
1. **Sequelize Elimination & Type-Safe Prisma Models**:
   - Replaced all legacy Sequelize shims with native Prisma Client delegates.
   - Refactored unmanaged transaction blocks to native interactive `prisma.$transaction`.
2. **PostgreSQL Race Condition & Balance Remediation**:
   - Refactored `statusController.ts` to atomic `prisma.player_sessions.upsert` (eliminating duplicate session key collisions).
   - Enforced database-level atomic decrements (`{ decrement: amount }`, `{ gte: amount }`) with distributed locking in `walletController.ts` and `orderController.ts`.
3. **Redis Distributed Locking & Reliability**:
   - Implemented `withDistributedLock` using atomic Lua scripts (`SET NX PX` and token-validated `DEL`) with auto-renewing TTL heartbeats and `LockContentionError` (HTTP 409).
   - Replaced O(N) `KEYS` with non-blocking `SCAN` and `pipeline()` in session lookups.
   - Added readiness checks (`isReady()`) and fallback execution wrappers in `services/RedisService.ts`.
4. **Bedrock Prefix Strict Enforcement**:
   - Enforced Floodgate/Bedrock rule across `commandExecutionManager.ts` and `voteRewardController.ts`: only `.` prefix is recognized.
   - Fully stripped out legacy `*` and `_` matching logic.
5. **Zero-Downtime Composite & Partial Database Indexes**:
   - `idx_queued_commands_active_delivery`: `(server, priority DESC, created_at ASC) WHERE status IN ('Pending', 'Processing')`
   - `idx_queued_commands_status_user`: `(status, LOWER(minecraft_username))`
   - `idx_orders_user_status_created`: `(user_id, status, created_at DESC)`
6. **Observability & Probes**:
   - `GET /health/live`: Fast process uptime ping.
   - `GET /health/ready`: Deep health probe verifying PostgreSQL (`SELECT 1`) and Redis (`.ping()`) latency metrics.
7. **Connection Pool Optimization**:
   - Dynamically scaled connection limits in `shared/config/prisma.ts` based on host process identity.
8. **PHP Hardening**:
   - Modernized legacy AuthMe integration with PHP 8.3 `declare(strict_types=1);`, prepared PDO statements, CSPRNG salts (`random_bytes`), and `hash_equals`.

## 3. Verified Production Metrics (VPS `157.15.98.189`)
- **Health & Readiness Latency**:
  - PostgreSQL Pool Ping (`SELECT 1`): **1ms**
  - Redis Client Ping: **1ms**
  - Live Endpoint Status: **200 OK** (`/health/live`, `/health/ready`)
- **Concurrency Stress Test (10 Simultaneous Deduction Requests)**:
  - Initial Balance: `100.00 BMC`
  - 10 Concurrent Deductions of `15.00 BMC` (Requested: `150.00 BMC`)
  - Successful Deductions: **6** (`6 × 15.00 = 90.00 BMC`)
  - Rejected (Insufficient Funds): **4**
  - Final Database Balance: **`10.00 BMC`**
  - Double-Spend Anomalies / Balance Discrepancies: **0 (100% Consistent)**

## 4. Database Table Invariants & Core Relationships
- `orders`: Belongs to `users` (`user_id`), referenced by `queued_commands` and `order_items`.
- `player_verifications`: Tracks player tokens, coins, and verification status.
- `player_sessions`: Keyed uniquely by `session_id`.
- `wallet_transactions`: Audit log for user balance credits/debits (`admin_add`, `admin_remove`, `purchase`, `deposit`).
- `queued_commands`: Pending actions dispatched to Minecraft game servers (filtered by active index).
