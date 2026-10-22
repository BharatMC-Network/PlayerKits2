# OpenSpec Change Proposal: Native Prisma Migration, Database Integrity & Resilience

## 1. Context & Motivation
The BharatMC backend currently relies on a hybrid persistence architecture:
- Modern endpoints use `@prisma/client` directly.
- Legacy controllers/services import models through a Sequelize compatibility shim (`models/index.ts` and `shared/config/database.ts`).
- Critical payment flows (e.g., `controllers/orderController.ts`) invoked `sequelize.transaction()` without a callback. Because the shim returned a dummy object `{ commit: async () => {}, rollback: async () => {} }`, database operations were executed unmanaged without atomic rollback protection.
- High-concurrency events (such as player logins) triggered check-then-act race conditions (`findFirst` followed by `create`), resulting in thousands of unique constraint violations on `player_sessions.session_id`.
- The Redis integration utilized blocking $O(N)$ `KEYS` operations and sequential per-key lookups.
- Global connection allocation was set to a flat 30 connections per process across 6 PM2 daemons, risking pool exhaustion against PostgreSQL's 300 connection limit.

## 2. Scope of Changes
1. **Sequelize Elimination & Type-Safe Prisma Models**:
   - Provide fully type-safe model proxies generated directly against Prisma Client.
   - Refactor unmanaged transactions to native `prisma.$transaction(async (tx) => { ... })`.
2. **Postgres Race Condition & Balance Remediation**:
   - Refactor `statusController.ts` to atomic `prisma.player_sessions.upsert`.
   - Implement database-level atomic balance updates (`decrement`) with `gte` guards in `walletController.ts` and `orderController.ts`.
3. **Redis Optimization**:
   - Implement cursor-based non-blocking `SCAN` and single-roundtrip `pipeline()` in `routes/adminSessionRoutes.ts`.
   - Add status/readiness checks and graceful fallback wrappers in `services/RedisService.ts`.
4. **Connection Pool Optimization**:
   - Dynamically allocate connection limits in `shared/config/prisma.ts` according to the host process name.
5. **TypeScript & Schema Hygiene**:
   - Fix existing TypeScript compiler errors in `controllers/publicPlayerController.ts` and `routes/shortlinkRoutes.ts`.
   - Enforce type safety and eliminate runtime failure points.
6. **PHP Hardening**:
   - Upgrade and modernize legacy PHP integration scripts in `Plugins/AuthMeReloaded/samples/website_integration` to enforce `declare(strict_types=1);` and secure prepared PDO statements.

## 3. Database Table Relationships & Invariants
- `orders`: Belongs to `users` (`user_id`), referenced by `queued_commands` and `order_items`.
- `player_verifications`: Tracks player tokens, coins, and verification status.
- `player_sessions`: Keyed uniquely by `session_id`.
- `wallet_transactions`: Audit log for user balance credits/debits.
- `queued_commands`: Pending actions dispatched to Minecraft game servers.
