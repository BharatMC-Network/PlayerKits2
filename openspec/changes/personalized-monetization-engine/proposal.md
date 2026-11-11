# OpenSpec Proposal: Personalized Live-Ops Monetization & Dynamic Bundling Engine

## 1. Context & Motivation
Following the behavioral monetization mechanics of top-tier F2P mobile games (Garena Free Fire, Supercell, Tencent), BharatMC requires an automated telemetry-driven live-ops system. The engine breaks the zero-spender barrier with low-friction starter airdrops (e.g. ₹29 starter packs with 90%+ discount framing), tracks dayparting impulse windows (Night Owl vs. Weekend Grinders), senses combat frustration (Lifesteal heart loss and death streaks), and liquidates zero-cost dead cosmetic stock by bundling it with high-velocity demand commodities (keys, coins, hearts).

## 2. Micro-Level Architecture & Contracts

### 2.1 Database & Persistence Contracts
- **`player_monetization_dossier`**:
  - `player_uuid` (PK, VARCHAR(36))
  - `minecraft_username` (VARCHAR(32), indexed)
  - `spending_tier` (`UNCONVERTED_F2P`, `MINNOW`, `DOLPHIN`, `WHALE`, `CHURN_RISK`, indexed)
  - `spending_power_score` (DECIMAL(4,2), normalized 0.00-1.00)
  - `price_sensitivity_score` (DECIMAL(4,2), normalized 0.00-1.00)
  - `preferred_gamemode` (VARCHAR(32), e.g. `lifesteal`, `survival`, `pvp`)
  - `gamer_schedule_type` (`NIGHT_OWL`, `AFTER_SCHOOL`, `EVENING`, `WEEKEND_GRINDER`)
  - `lifetime_spent_inr` (DECIMAL(10,2))
  - `total_orders_count` (INTEGER)
  - `frustration_score` (DECIMAL(4,2))
  - `last_death_timestamp` (TIMESTAMPTZ)
- **`personalized_offer_templates`**:
  - `id` (PK, SERIAL)
  - `slug` (UNIQUE, VARCHAR(64))
  - `name` (VARCHAR(128))
  - `target_tier` (VARCHAR(32))
  - `offer_price_inr` (DECIMAL(10,2))
  - `anchor_price_inr` (DECIMAL(10,2))
  - `discount_badge_text` (VARCHAR(32))
  - `duration_minutes` (INTEGER, default 120)
  - `hero_product_ids` (JSONB)
  - `dead_stock_perk_ids` (JSONB)
  - `in_game_commands` (JSONB)
- **`user_personalized_offers`**:
  - `id` (PK, SERIAL)
  - `offer_code` (UNIQUE, VARCHAR(32))
  - `player_uuid` (VARCHAR(36), indexed)
  - `minecraft_username` (VARCHAR(32), indexed)
  - `template_id` (INTEGER)
  - `bundle_items_snapshot` (JSONB)
  - `price_inr` (DECIMAL(10,2))
  - `anchor_price_inr` (DECIMAL(10,2))
  - `status` (VARCHAR(20), `ACTIVE`, `EXPIRED`, `PURCHASED`, indexed)
  - `activated_at` & `expires_at` (TIMESTAMPTZ, indexed)

### 2.2 Ingestion & Calculation Engine Contracts
- **`PlayerDossierService.ts`**:
  - Real-time aggregation of orders (`orders` table, INR/USD currency conversion at ₹85/USD).
  - Dayparting analysis over last 20 sessions (`player_sessions` table): hours 23:00-04:00 classify as `NIGHT_OWL`.
  - Frustration scoring: scans `player_activity_log` for combat deaths in past 2 hours.
- **`PersonalizedOfferService.ts`**:
  - Idempotent default template seeding (`starter-airdrop-29`, `minnow-booster-79`, `whale-prestige-799`).
  - Active offer retrieval with 2-hour sliding window expiration.
  - Unique offer code generator (`DROP-<IGN>-<HEX>`).
  - Dead stock bundle assembly combining high-demand crate keys with Phoenix tag, blood flame particles, and 500 BMC coins.

### 2.3 API Routing Contracts
- `GET /monetization/my-airdrop`: Resolves authenticated user or `?username=` query, calculates dossier, yields active airdrop bundle snapshot with countdown timer.
- `GET /monetization/dossier/:username`: Admin diagnostics endpoint to inspect calculated scores.

## 3. Verification & Validation Metrics
1. **Prisma Client Generation**: Confirmed schema parity with TypeScript client.
2. **Startup Migrations**: Idempotent DDL execution in `StartupMigrationService.ts` with index protection.
3. **Graphify AST Extraction**: Re-extracted 321 files across backend and frontend, validating all imports and references.
4. **Zero Frontend Regression**: Full production Vite compilation passing without errors.
