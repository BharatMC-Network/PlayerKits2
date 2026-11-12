# Design: BMC Wallet Universal QR & Send/Receive Architecture

## 1. Architectural Overview

```
                      [ BHARATMC WALLET SYSTEM ]
                                  │
       ┌──────────────────────────┴──────────────────────────┐
       ▼                                                     ▼
 [ SEND COINS FLOW ]                                   [ RECEIVE COINS FLOW ]
 • Initiated from /profile/wallet                      • Displays personal dynamic QR
 • Target player lookup + live head                    • Encodes: bharatmc.net/pay/:username
 • Validates: Amount <= Purchased                      • Copy link & download QR options
 • Debits sender PURCHASED coins                       • Option to pre-fill requested amount
 • Credits receiver PURCHASED coins                                  │
                                                                     ▼
                                                          [ UNIVERSAL PAY PAGE ]
                                                          (bharatmc.net/pay/:username)
                                                                     │
                                    ┌────────────────────────────────┴────────────────────────────────┐
                                    ▼                                                                 ▼
                         [ Logged-in User ]                                              [ Guest / Dukaandar / Parent ]
                   1. Pay from Wallet (P2P Transfer)                                     1. Select Pack (₹50, ₹100, ₹500, Custom)
                   2. Direct UPI / Card Top-up                                           2. Enter mobile/email
                                                                                         3. Pay via UPI (PayU Gateway)
                                                                                         4. Webhook credits target wallet
                                                                                         5. Real-time in-game + web alert
```

## 2. Data Invariants & Security
- **Transferable Balance**: Only `wallet_purchased_coins` can be transferred.
- **Decline Guard**: If `amount > wallet_purchased_coins`, decline with precise breakdown.
- **Atomic Transactions**: P2P transfers run in `prisma.$transaction` with row-level locks.
- **Double-Entry Ledger**: Topups record discrete `PURCHASED` coin lots and balance journals.
- **Direct Topup Target**: Direct topup orders set `order.minecraft_username = recipientUsername`, `order.order_type = 'wallet_topup'`. Fulfill handler automatically links to target user.

## 3. Real-Time Sync Channels
1. **Web (WebSocket)**: Event `wallet_balance_updated` with payload `{ playerName, newBalance, change, sender }`.
2. **In-Game (Redis Pub/Sub)**: Channel `bharatmc:wallet_events` listened to by Paper servers (`Bharatcore`).
   - If player is online: Plays chime `ENTITY_PLAYER_LEVELUP` and displays delivery title/chat.
   - If player is offline: Queued in `bmc_delivery_notifications` for delivery on next join.

