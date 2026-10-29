# OpenSpec Proposal: Enterprise Multi-Server Discord Ticketing Architecture V2

## Why
The legacy `bmc-tickets` bot (`/var/www/bmc-tickets`) houses months of tuned server configurations:
- 6 primary ticketing categories: `GeneralSupport`, `StorePurchase`, `StaffReport`, `PlayerReport`, `BanAppeal`, `MediaApply`.
- Rich modal intake questions with regex/lengths (e.g. Bedrock dot IGN, Transaction IDs, Email, Punish dates, Proof links).
- Custom channel naming patterns (`support-{username}`, `store-{username}`, `report-{username}`).
- Moving tickets on claim to dedicated staff categories (`1473695381509505120`).
- HTML transcript archiving in channel (`1473684434913071145`).

The user requested:
1. Full analysis and enterprise-grade implementation into **Veer** bot.
2. Premium, modern UI/UX in Web Admin (`DiscordTicketingPage.tsx`) adhering to the `enterprise-ui-ux` skill (clean Magic UI / SaaS aesthetic with glassmorphism, glowing accents, 0 clutter, full modal questions editor).
3. Server isolation: Everything grouped and scoped strictly per Discord Guild node.
4. Auto-migration tool to import existing `bmc-tickets` categories & questions straight into MongoDB `veer_tickets`.
5. Update AST knowledge graph via `graphify update .`.

## Scope
1. **Database Models (`ticketModels.ts` & `ticketDatabase.ts`)**:
   - Add `channel_name_format`, `claimed_category_id`, `naming_scheme`, and `questions: [{ customId, question, placeholder, style, required, minLength }]` to button schemas.
2. **Backend Controllers & Routes (`adminDiscordTicketController.ts`)**:
   - Accept questions array, channel format, and move-on-claim category in `upsertTicketButton`.
   - Add `/admin/discord/migrate-legacy` endpoint to import all 6 legacy categories automatically from `bmc-tickets`.
3. **Veer Bot (`ticketManager.ts`)**:
   - Read dynamic questions from button schema and build Discord `ModalBuilder` with up to 5 custom text inputs.
   - Format channel name using `channel_name_format` (e.g. `store-{username}` or `appeal-{username}`).
   - Support `MoveClaimedTickets`: Move channel to `claimed_category_id` when staff clicks `Claim Ticket`.
4. **Frontend (`DiscordTicketingPage.tsx`)**:
   - Implement Question Builder in Button Modal: Add/remove questions, set custom placeholder, style (Short vs Paragraph), and required flags.
   - Channel Naming Format picker (`support-{username}`, `ticket-{count}`, etc.).
   - Target Claim Category selector.
   - One-Click "Import Legacy Categories" action button.
   - Modern Magic UI polish with glassmorphic cards and glowing badges.
