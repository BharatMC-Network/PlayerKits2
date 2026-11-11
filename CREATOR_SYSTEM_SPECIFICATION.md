# BharatMC Creator & Media Operations: Complete System Architecture, Security & Business Plan

---

## 1. Executive Summary & Core Philosophy

The BharatMC Creator & Media Operations system is built upon two immutable architectural principles:
1. **The Air-Gap Principle (Content vs. Finance)**:
   - Media Managers hold jurisdiction strictly over **content, community promotion, and in-game clout** (`smol`, `media`, `famous` LuckPerms ranks + video quota verifications).
   - Media Managers have **ZERO access** to bank accounts, payout approvals, wallet balance adjustments, or coupon financial percentages.
   - All real-money fiat payouts (UPI / Bank transfer) are restricted exclusively to the **Super Admin**.
2. **Decoupled Social Status vs. Economic Performance**:
   - **In-Game Ranks (`smol`, `media`, `famous`)**: Assigned by Media Managers based on **channel subscriber count, video reach, and production quality**. (A creator can be a high-profile `famous` partner even if they have only driven 2 store orders).
   - **Store Commission & Discount Progression (`Tier 1`, `Tier 2`, `Tier 3`)**: **100% automated by order volume** driven through the creator's code. (A `smol` creator who drives 100+ orders automatically climbs to Tier 3 commission rates).

---

## 2. In-Game Rank Delegation via LuckPerms (`smol`, `media`, `famous`)

- **Ranks**:
  - `smol`: Entry-level verified YouTube / Instagram creator.
  - `media`: Established content creator with regular viewership.
  - `famous`: High-reach celebrity / partner creator.
- **Media Manager Powers**:
  - Select any creator from the roster and assign or revoke their in-game rank (`smol`, `media`, `famous`).
  - Network-wide real-time sync: The rank is written to the LuckPerms PostgreSQL database and broadcasted across all Velocity proxies and Paper nodes via Redis pub/sub (`luckperms:update`).
- **Administrative Guardrails**:
  - The rank dropdown excludes administrative and staff roles (`default`, `admin`, `owner`, `mod`, `helper`, `staff`, etc.) to prevent privilege escalation or accidental staff rank assignment.

---

## 3. Automated Progressive Commission Tiers

Progressive tiering based on verified order volume:

```
┌──────────┬─────────────────┬───────────────────────┬──────────────────────────┐
│ Tier     │ Orders Driven   │ Creator Commission    │ Viewer Store Discount    │
├──────────┼─────────────────┼───────────────────────┼──────────────────────────┤
│ Tier 1   │ Orders 0 – 49   │ 5%                    │ 5%                       │
│ Tier 2   │ Orders 50 – 99  │ 7%                    │ 7%                       │
│ Tier 3   │ Orders 100+     │ 10%                   │ 10%                      │
└──────────┴─────────────────┴───────────────────────┴──────────────────────────┘
```

- **Super Admin Dynamic Control**: All tier thresholds (orders), commission percentages, and discount percentages can be customized in the Super Admin Command Center (`system_settings`) without editing code.

---

## 4. Peer Referral Economy (Players & Friends)

Distinct from the Creator Program, player peer referrals operate strictly within virtual loyalty tokens:
- **Friend / Buyer**: Receives **2.5% instant store discount** (capped at ₹50 INR max off).
- **Referrer (Player)**: Receives **2.5% cashback in BMC Coins** (capped at 100 BMC Coins max per order).
- **Non-Withdrawable**: Peer referrals earn loyalty coins, not real fiat currency.

---

## 5. Real-Money Withdrawal Engine & Security Protections

### Dual-Wallet Architecture:
1. **Game Wallet (`BMC Coins`)**: Virtual in-game tokens for crate keys, cosmetics, and store packages. Non-withdrawable.
2. **Creator Cash Ledger (`INR ₹`)**: Accumulated from verified store sales via the creator's code (`users.creator_cash_balance`).

### Cashout Options:
- **Option A: Real Cash Withdrawal (UPI / Bank Transfer)**:
  - Minimum payout threshold: **₹500 INR**.
  - Creator enters UPI ID (`name@upi`) or Bank Account + IFSC.
  - Moves to Super Admin Cashout Queue.
- **Option B: +20% BMC Coin Reinvestment**:
  - Instant in-app conversion of cash earnings into BMC Coins with a **+20% bonus** (e.g. ₹500 cash $\rightarrow$ 600 BMC Coins).
  - Keeps real cash inside server reserves while rewarding creators who want in-game perks.

### Security & Fraud Defenses:
1. **14-Day Escrow Maturation Period**:
   - Commissions remain in escrow for 14 days before becoming withdrawable.
   - If a buyer initiates a gateway refund or chargeback, commission is clawed back from the creator's ledger automatically.
2. **Wash-Trading & Self-Redemption Defense**:
   - Creators are strictly blocked from applying their own creator codes via User ID, Minecraft IGN, UUID, and IP/session checks.
   - Zero-cash orders (100% off discounts) generate 0% commission and 0 tier progression.
   - A single buyer cannot contribute more than 3 qualifying orders toward a creator's tier milestone.
3. **Double-Withdrawal Race Condition Defense**:
   - Protected by Redis Distributed Locking (`lock:payout:<creatorId>`) and PostgreSQL transactions.
4. **Proof-of-Work (Active Creator Gate)**:
   - Cashout requests require the creator to have at least **1 approved BharatMC video within the past 30 days** to eliminate passive drainage from inactive creators.

---

## 6. Periodic Video Submission & Community Discord Broadcast

1. **Submission Pipeline**:
   - Creators submit YouTube video/Short or Instagram Reel links in Creator Studio.
   - System extracts title, thumbnail, and view count automatically via oEmbed metadata scrapers with Redis caching.
2. **Media Manager Review Queue**:
   - Media Managers view submissions with thumbnail previews and channel verification tags.
   - One-click **Approve** or **Reject** with feedback reasons (*"No BharatMC gameplay"*, *"Re-upload"*, *"Audio missing"*).
3. **Discord Community Broadcast**:
   - Approving a video automatically formats an embed and posts it to the community's designated Discord promotional channel to give the creator exposure.

---

## 7. Super Admin Financial Verification Queue

- Accessible strictly by Super Admins (`admin.finance.payout`).
- Displays creator IGN, amount in INR, payout method (UPI/Bank details), and fraud risk telemetry.
- Admin disburses funds via bank/UPI and enters the **Bank UTR / Transaction Reference Number** (e.g., `UTR982736154`).
- Upon confirmation: Request is marked `completed`, UTR is recorded, and transaction receipt is logged.
- If rejected: Funds are instantly refunded back to the creator's cash ledger.

