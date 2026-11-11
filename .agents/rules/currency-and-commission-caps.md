# BharatMC Currency Architecture & Valuation Rules

## 1. Absolute Distinction of Currencies
In BharatMC, developers and AI agents must NEVER conflate real fiat money with in-game wallet currency:

| Currency Identifier | Name / Symbol | Type | Storage & Semantics | Can Buy Real Money? |
|:---|:---|:---|:---|:---:|
| `BMC` | **BMC Coins** / **Points** | In-Game Virtual Currency | Stored in `users.wallet_balance` & `wallet_transactions.amount`. Virtual game points. | **NO** (Virtual currency, strictly in-game store credit) |
| `INR` | **Indian Rupee (₹ / Rs)** | Fiat Currency (India) | Real world payment gateway currency & `creator_payout_requests`. | **YES** (Real money collected / paid out) |
| `USD` | **US Dollar ($)** | Fiat Currency (Global) | Real world payment gateway currency (PayPal, Stripe). | **YES** (Real money collected) |

---

## 2. Decoupled Architecture: In-Game Ranks vs. Commission Tiers

### A. In-Game Channel Ranks (`smol`, `media`, `famous`)
- **Basis**: Evaluated purely by **Channel Reach & Audience Size** (Subscribers, views, content quality).
- **Authority**: **Media Managers** have full operational authority to assign or revoke these ranks to creators based on their channel size.
- **Independence**: A creator with the `smol` rank can reach Tier 3 commissions if they drive high sales volume, and a `famous` creator starts at Tier 1 commissions until their code drives sales.

### B. Store Commission Tiers (Tier 1, Tier 2, Tier 3)
- **Basis**: **100% Automated by Store Order Volume** (verified completed orders).
- **Authority**: Untouchable by Media Managers (they cannot manually alter commission percentages). Global rates/caps are configurable by Super Admins.
  - **Tier 1 (Orders 1 – 50)**: 5% Commission (Cap: 500 BMC / ₹50 INR) | 5% Buyer Discount (Cap: ₹50 INR off).
  - **Tier 2 (Orders 51 – 100)**: 7% Commission (Cap: 700 BMC / ₹70 INR) | 7% Buyer Discount (Cap: ₹70 INR off).
  - **Tier 3 (Orders 101+)**: 10% Commission (Cap: 1,000 BMC / ₹100 INR) | 10% Buyer Discount (Cap: ₹100 INR off).

---

## 3. Financial Security & Anti-Fraud Guardrails
1. **14-Day Escrow Maturation**: Commissions are held for 14 days before becoming withdrawable to prevent loss from refunds or chargebacks.
2. **Automatic Chargeback Clawback**: If an order is refunded, the commission is automatically deducted. If balance goes negative, the coupon is frozen.
3. **Paid Order Threshold**: Only orders with net cash $\ge$ ₹100 INR count towards tier progression. Zero-value (100% off) orders generate zero commission and zero milestone progress.
4. **Unique Buyer Requirement**: A single buyer can contribute at most 3 qualifying orders to a creator's tier progression.
5. **Double-Withdrawal Prevention**: All payout requests require a Redis distributed lock (`lock:payout:<creatorId>`) and `SERIALIZABLE` database transactions.
6. **Video Quota Gating**: Creators must have at least 1 approved video in the last 30 days to unlock payouts.
