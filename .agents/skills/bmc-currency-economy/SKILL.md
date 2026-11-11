---
name: bmc-currency-economy
description: Governs currency conversions, wallet BMC coin balances, creator commission tiers, and order discount caps across BharatMC.
---

# BharatMC Currency & Economy Skill

This skill enforces strict boundaries between real-world fiat money (INR/USD) and in-game virtual wallet currency (BMC Coins), as well as progressive creator tier logic and maximum cap safeguards.

## 1. Domain Model: Currency Distinction

1. **BMC Coins (`BMC`)**:
   - In-game virtual currency stored in `users.wallet_balance` and tracked in `wallet_transactions`.
   - Used for purchasing ranks, crates, and cosmetics in the store or in-game.
   - Payouts (referrals, creator commissions, bonus drops) **ALWAYS** credit in **BMC Coins**, never fiat currency.

2. **Indian Rupees (`INR`)**:
   - Real fiat currency collected via Indian gateways (Razorpay, PayU, Cashfree).
   - Real profit / revenue metrics for the server.

3. **US Dollars (`USD`)**:
   - Real fiat currency collected via global gateways (PayPal, Stripe).

---

## 2. Progressive Creator Tiers, Coin Caps & Fiat Discount Caps

```
Orders 1 – 50:    5% Commission (Cap: 500 BMC)   |  5% Discount (Cap: ₹50 INR)
Orders 51 – 100:  7% Commission (Cap: 700 BMC)   |  7% Discount (Cap: ₹70 INR)
Orders 101+:     10% Commission (Cap: 1000 BMC)  | 10% Discount (Cap: ₹100 INR)
```

### Calculation Implementation
```typescript
import { convertINRToBMC, convertUSDToBMC } from '../config/exchangeRates';

// 1. Determine completed order sequence for this creator code
const priorCompletedOrders = await prisma.orders.count({
    where: {
        coupon_code: coupon.code,
        status: { equals: 'Completed', mode: 'insensitive' }
    }
});

// 2. Progressive Tier Parameters
let tierRate = 0.05;         // 5%
let creatorCoinCap = 500;    // 500 BMC Coins
let buyerDiscountCapInr = 50; // ₹50 INR

if (priorCompletedOrders >= 100) {
    tierRate = 0.10;          // 10%
    creatorCoinCap = 1000;    // 1000 BMC Coins
    buyerDiscountCapInr = 100; // ₹100 INR
} else if (priorCompletedOrders >= 50) {
    tierRate = 0.07;          // 7%
    creatorCoinCap = 700;     // 700 BMC Coins
    buyerDiscountCapInr = 70;  // ₹70 INR
}

// 3. Buyer Checkout Discount (Calculated in fiat INR)
const rawDiscount = orderSubtotal * tierRate;
const finalDiscount = Math.min(rawDiscount, buyerDiscountCapInr);

// 4. Creator Wallet Payout (Calculated in BMC Coins)
let orderBmcValue = 0;
if (order.currency === 'BMC') {
    orderBmcValue = Number(order.price || 0) > 0 ? Number(order.price) : Number(order.bmc_points_used || 0);
} else if (order.currency === 'USD') {
    orderBmcValue = convertUSDToBMC(Number(order.price || 0)) + Number(order.bmc_points_used || 0);
} else {
    orderBmcValue = convertINRToBMC(Number(order.price || 0)) + Number(order.bmc_points_used || 0);
}

const rawCommissionBmc = Math.round((orderBmcValue * tierRate) * 100) / 100;
const finalCommissionBmc = Math.min(rawCommissionBmc, creatorCoinCap);
```

---

## 3. Shared Value Peer Referral (2.5% / 2.5% Split with Caps)

- **Buyer Discount**: 2.5% instant discount, capped at **₹50 INR max**.
- **Referrer Cashback**: 2.5% order value in **BMC Coins**, capped at **100 BMC Coins max**.
- **Self-Redemption**: Prohibited across User ID, IGN, UUID, and IP.
