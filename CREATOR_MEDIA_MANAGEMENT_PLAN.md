# High-Fidelity UI/UX & End-to-End Engineering Architecture

---

## 1. UI/UX Design System & Theme Foundations

The BharatMC Creator & Media Management suite adheres to the **Cyber-Gamer Glassmorphic Design System** matching BharatMC’s enterprise dark theme:

```
┌────────────────────────────────────────────────────────────────────────┐
│                        DESIGN TOKENS & PALETTE                         │
├───────────────────┬──────────────┬─────────────────────────────────────┤
│ Token Name        │ Hex / Value  │ Usage Context                       │
├───────────────────┼──────────────┼─────────────────────────────────────┤
│ Surface Darkest   │ #0a0e17      │ Base backdrop / Background canvas   │
│ Surface Dark      │ #0f172a      │ Card containers & modal surfaces    │
│ Surface Glass     │ #1e293b / 60%│ Glassmorphic panels (backdrop-blur) │
│ Border Subtle     │ rgba(255,255,255,0.06) │ Divider & card borders    │
│ Brand Accent      │ #2b9dee      │ Primary actions, active tabs, glows │
│ Emerald Success   │ #10b981      │ Approved status, earnings, cash in  │
│ Amber Warning     │ #f59e0b      │ Pending review, tier progress       │
│ Rose Destructive  │ #ef4444      │ Revoke rank, rejected, fraud alerts │
│ Rank 'smol'       │ #38bdf8      │ Sky blue badge & rank tag           │
│ Rank 'media'      │ #a855f7      │ Purple luxury badge & rank tag      │
│ Rank 'famous'     │ #f59e0b      │ Gold metallic badge & rank tag      │
└───────────────────┴──────────────┴─────────────────────────────────────┘
```

---

## 2. Creator Studio Redesign (`/profile/creator`)

### Layout & Information Architecture
```
┌──────────────────────────────────────────────────────────────────────────────┐
│  CREATOR HUB (Profile Portal)                                                │
│  [Overview]  [Submit Video]  [Revenue & Cashout]  [Coupons]  [Guidelines]    │
└──────────────────────────────────────────────────────────────────────────────┘
 ┌─────────────────────────────┐ ┌────────────────────────────────────────────┐
 │ CREATOR BADGE & IN-GAME RANK│ │ ACTIVE TIER & AUTOMATED COMMISSION PROGRESS│
 │ Avatar + Channel Handle     │ │ Tier 2: Rising Creator (7% Commission) │
 │ In-Game Rank: [★ famous]    │ │ Progress: 64/100 Orders [██████░░░░] 64%   │
 │ (Assigned by Media Manager) │ │ Next: Tier 3 (10% Commission at 101)  │
 └─────────────────────────────┘ └────────────────────────────────────────────┘
 ┌─────────────────────────────┐ ┌────────────────────────────────────────────┐
 │ MONTHLY VIDEO QUOTA MONITOR │ │ DUAL-WALLET EARNINGS OVERVIEW              │
 │ Progress: 2 / 2 Videos      │ │ In-Game Coins: 1,420 BMC Coins (Store)     │
 │ Status: Compliant (Active)  │ │ Withdrawable Cash: ₹2,150 INR (Escrow: ₹350)│
 │ Next video due in: 8 days   │ │ [Request Cashout (UPI)] [Convert to +20% BMC]│
 └─────────────────────────────┘ └────────────────────────────────────────────┘
```

### Component Details:
1. **Interactive Quota Progress Ring**:
   - Visual SVG ring meter showing submitted vs required videos (e.g., `2/2 Completed` in glowing emerald, or `0/2 Action Required` in pulsing amber).
   - Directly links to the **Submit New Video** modal.
2. **Video Submission Modal**:
   - Platform toggle: **YouTube Video / Short** vs **Instagram Reel**.
   - Live URL preview: As soon as the creator pastes `https://youtu.be/...`, the system queries oEmbed, extracts the thumbnail, duration, and title, rendering an instant preview card before submission.
3. **Dual-Wallet Cashout Engine**:
   - Two clear action cards:
     - **Card A (Bank / UPI Cashout)**: Enter UPI ID (`creator@upi`) or Bank Account + IFSC. Displays 14-day maturation breakdown: `₹2,150 Withdrawable | ₹350 Pending Escrow`.
     - **Card B (Reinvest in BMC Coins)**: Instant conversion with a **+20% Bonus** (e.g. ₹500 cash $\rightarrow$ 600 BMC Coins) to use for store crates and ranks.

---

## 3. Media Manager Suite Redesign (`/admin/media-management`)

The Media Management dashboard is expanded with dedicated creator operational tabs:

```
┌──────────────────────────────────────────────────────────────────────────────┐
│  MEDIA & CREATOR OPERATIONS CENTER                                           │
│  [1. Media Library] [2. Creator Roster & Ranks] [3. Video Review Queue]      │
│  [4. Quota & Criteria Settings]                                              │
└──────────────────────────────────────────────────────────────────────────────┘
```

### Tab 2: Creator Roster & In-Game Rank Delegator
- **Creator Table**:
  - Columns: `Creator IGN`, `Channel Name & Reach`, `In-Game Rank`, `Store Tier`, `Quota Status`, `Quick Actions`.
  - **In-Game Rank Selector Dropdown**:
    - Media Manager selects between: `smol` (Sky Blue), `media` (Purple), `famous` (Gold), or `Revoke Rank` (Red).
    - Clicking any rank triggers an instant preview modal: *"Assign 'famous' rank to RoizPlayz in LuckPerms?"*
    - On confirmation: Direct PostgreSQL update + Redis broadcast (`luckperms:update`). The creator receives their in-game rank in milliseconds.

### Tab 3: Video Submissions Review Queue
- **Filterable Card Grid**: `Pending Review (4)`, `Approved (28)`, `Rejected (2)`.
- **Card Preview**:
  - Embedded video thumbnail with play trigger.
  - Video Title, View Count, Creator IGN, Platform icon.
  - Verification checklist badges: `[✓ Channel Matches]` `[✓ Min Duration Met]` `[✓ Published Recently]`.
  - **One-Click Actions**:
    - `Approve Video`: Increments creator's quota for the active period.
    - `Reject with Reason`: Opens modal with presets (*"No BharatMC gameplay found"*, *"Audio missing"*, *"Re-upload of old clip"*) and notifies the creator via Discord & web toast.

### Tab 4: Periodic Criteria Configurator
- Allows configuring:
  - Cycle Duration: `Weekly`, `Bi-weekly`, or `Monthly`.
  - Minimum Videos: `1 Long Video` or `2 Shorts/Reels`.
  - Mandatory Voice/Facecam toggle.

---

## 4. Super Admin Financial Payout Queue (`/admin/creator-payouts`)

A high-security financial interface accessible **strictly** by users with `admin.finance.payout`:

```
┌──────────────────────────────────────────────────────────────────────────────┐
│  SUPER ADMIN CREATOR FINANCE GATEWAY                                         │
│  Pending Payouts: ₹18,450 INR (12 requests)  |  Total Paid Out: ₹1,42,000 INR│
└──────────────────────────────────────────────────────────────────────────────┘
```

### Financial Audit Table:
- **Columns**: `Request ID`, `Creator IGN`, `Amount Requested`, `Payout Method & Details`, `7-Day Escrow Check`, `Fraud Risk Score`, `Action`.
- **Fraud Risk Pill**:
  - `Low Risk (0 Chargebacks, 45 Unique Buyers, Verified IGN)` $\rightarrow$ Emerald.
  - `Suspicious (IP Collision with Buyer, 2 Chargebacks)` $\rightarrow$ Pulsing Red.
- **Approval Modal**:
  - Shows creator's UPI ID or Bank details.
  - Admin conducts transfer via GPay / NetBanking.
  - Admin enters bank **UTR / Reference ID** (e.g. `UTR9283741129`).
  - Clicking **"Confirm Payout"** marks the request as `completed`, permanently logs the UTR, sends an automated receipt email, and posts an announcement in the staff Discord channel.

---

## 5. End-to-End Technical Stack Integration

```mermaid
graph TD
    subgraph Client ["Frontend (React 18 + Tailwind + Lucide)"]
        CD["Creator Studio (/profile/creator)"]
        MM["Media Manager Suite (/admin/media)"]
        SA["Super Admin Finance (/admin/payouts)"]
    end

    subgraph Backend ["Node.js / Express Backend Engine"]
        AuthMiddleware["RBAC Permission Gate\n(admin.creator.ranks vs admin.finance.payout)"]
        VideoService["Video Scraping & Quota Engine"]
        CommissionEngine["Dual-Capped Automated Commission\n(Tier 1/2/3 Calculator)"]
        PayoutService["Payout & Escrow Service\n(Redis Distributed Lock)"]
    end

    subgraph Data ["Databases & Cache Cluster"]
        PG["PostgreSQL (BharatCore Database)"]
        LP_DB["LuckPerms PostgreSQL Database\n(luckperms_user_permissions)"]
        RedisCluster["Redis (Pub/Sub & Caching)\n- luckperms:update channel\n- lock:payout:<id>\n- video:meta:<url>"]
    end

    subgraph Minecraft ["Minecraft Server Network"]
        Velocity["Velocity Proxy"]
        SubServers["Lobby / Survival / Bedwars Nodes"]
    end

    CD -->|Submit Video & Cashout| AuthMiddleware
    MM -->|Assign Rank & Review Video| AuthMiddleware
    SA -->|Approve Real Money Transfer| AuthMiddleware

    AuthMiddleware --> VideoService
    AuthMiddleware --> CommissionEngine
    AuthMiddleware --> PayoutService

    VideoService -->|Metadata Cache| RedisCluster
    VideoService -->|Store Submissions| PG

    CommissionEngine -->|Check Prior Orders & Escrow| PG

    PayoutService -->|Distributed Lock| RedisCluster
    PayoutService -->|Update Cash Balance| PG

    MM -.->|Assign smol / media / famous| LP_DB
    LP_DB -.->|Publish Sync Event| RedisCluster
    RedisCluster -.->|Real-time Rank Update| Velocity
    RedisCluster -.->|Real-time Rank Update| SubServers
```

---

## 6. Detailed Database Schema Additions (`schema.prisma`)

```prisma
// 1. Creator Video Submissions Queue
model creator_video_submissions {
  id                 Int       @id @default(autoincrement())
  creator_user_id    Int
  user               users     @relation(fields: [creator_user_id], references: [id])
  platform           String    // 'youtube' | 'instagram'
  video_type         String    // 'long_form' | 'short_reel'
  video_url          String
  video_title        String?
  thumbnail_url      String?
  view_count         Int?      @default(0)
  status             String    @default("pending") // 'pending' | 'approved' | 'rejected'
  rejection_reason   String?
  reviewed_by        Int?      // Media Manager User ID
  reviewed_at        DateTime?
  period_key         String    // e.g. "2026-W46" or "2026-11"
  created_at         DateTime  @default(now())
  updated_at         DateTime  @updatedAt

  @@index([creator_user_id, period_key])
  @@index([status])
}

// 2. Creator Cash Ledger & Payout Requests
model creator_payout_requests {
  id                 Int       @id @default(autoincrement())
  creator_user_id    Int
  user               users     @relation(fields: [creator_user_id], references: [id])
  amount_inr         Decimal   @db.Decimal(10, 2)
  payout_method      String    // 'upi' | 'bank_transfer'
  payout_details     Json      // { upi_id: "...", account_number: "...", ifsc: "..." }
  status             String    @default("pending") // 'pending' | 'approved' | 'rejected' | 'processing'
  rejection_reason   String?
  transaction_ref    String?   // Bank UTR or Transaction Ref ID
  processed_by       Int?      // Super Admin User ID
  processed_at       DateTime?
  created_at         DateTime  @default(now())
  updated_at         DateTime  @updatedAt

  @@index([creator_user_id])
  @@index([status])
}

// 3. User Table Extensions
// users.creator_cash_balance (Decimal 10,2) -> stores withdrawable fiat INR
// users.creator_in_game_rank (String?)     -> 'smol' | 'media' | 'famous'
```

---

## 7. Execution Phasing & Next Action

- **Phase 1: Database Migration**: Run Prisma migration to add the 2 models and columns.
- **Phase 2: Backend Commission Engine & Dual-Sided Caps**: Update `orderController.ts` & `paymentController.ts`.
- **Phase 3: LuckPerms Delegation Service**: Add rank assignment & removal methods in `luckPermsService.ts` with Redis pub/sub.
- **Phase 4: Creator Video Pipeline & API**: Build video submission, scraping cache, and review endpoints.
- **Phase 5: Real-Money Payout Pipeline**: Build payout request with Redis locking, 14-day escrow check, and Super Admin approval queue.
- **Phase 6: Frontend UI**: Build Creator Hub tabs, Media Manager Rank & Video Suite, and Super Admin Finance Queue.
