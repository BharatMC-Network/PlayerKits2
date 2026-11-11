# OpenSpec Tasks: Personalized Live-Ops Monetization & Dynamic Bundling Engine

## Phase 1: Database & Telemetry Core (Completed)
- [x] Define Prisma models in `backend/prisma/schema.prisma` (`player_monetization_dossier`, `personalized_offer_templates`, `user_personalized_offers`).
- [x] Run Prisma Client generation (`npx prisma generate`).
- [x] Add idempotent DDL migration queries and table indexes into `StartupMigrationService.ts`.
- [x] Implement `PlayerDossierService.ts` for spending tier classification, schedule categorization (`NIGHT_OWL`), and frustration calculation.
- [x] Implement `PersonalizedOfferService.ts` for automated template seeding, dynamic bundle assembly, and active airdrop creation.
- [x] Implement `PersonalizedOfferController.ts` and mount `/monetization` routes in `server.ts`.
- [x] Verify backend TypeScript compilation and module imports.
- [x] Run production Vite build on frontend to ensure zero cross-module regression.
- [x] Run `graphify update .` to index all newly created services and controllers into the local AST knowledge graph.

## Phase 2: Web Store Surface & Dynamic Airdrop Modal (Upcoming)
- [ ] Create frontend `AirdropFloatingWidget.tsx` with pulsing glow and countdown timer.
- [ ] Create `PersonalizedAirdropModal.tsx` displaying the dynamically generated bundle items, crossed-out anchor price (`₹299` -> `₹29`), and instant UPI QR code button.
- [ ] Integrate airdrop trigger on web store visit (`/store`) for players with active drops.

## Phase 3: In-Game Delivery Pipeline (Upcoming)
- [ ] Implement Velocity/Paper plugin listener for login and death events to prompt `/offer`.
- [ ] Add MiniMessage chat JSON notification linking directly to web airdrop checkout.
