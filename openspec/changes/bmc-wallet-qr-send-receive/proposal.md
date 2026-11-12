# Change: bmc-wallet-qr-send-receive

## Why
1. Players need an intuitive, fast way to send and receive BMC coins directly from their wallet dashboard (`UserWalletPage.tsx`), currently lacking `SEND` and `RECEIVE` action buttons.
2. In-game and web coin economy needs a universal QR code system (akin to UPI / PhonePe) where scanning a player's QR code (`bharatmc.net/pay/:username`) empowers:
   - **Scenario A (Guests/Parents/Dukaandar):** Top up any fiat amount (₹50, ₹100, ₹500, custom) directly into the target player's wallet via UPI/PayU as verified `PURCHASED` coins.
   - **Scenario B (Existing BharatMC Players):** Transfer transferable purchased coins peer-to-peer directly from their wallet to the target player.
3. Strict enforcement that only real-money **Purchased coins** can be transferred, protecting the server economy from promotional/bonus coin exploits.
4. Seamless real-time sync across Web (WebSocket) and In-Game (Redis pub/sub $\rightarrow$ Paper/Velocity) with level-up sound and chat alerts.

## Scope
- **Frontend Wallet Dashboard (`UserWalletPage.tsx`)**:
  - Add `SEND` button with `SendCoinsModal`: IGN lookup, avatar preview, transferable balance check, notes, and instant transfer.
  - Add `RECEIVE` button with `ReceiveQrModal`: Personalized SVG QR code (`qrcode.react`), shareable URL (`bharatmc.net/pay/:username`), optional requested amount presets, copy link, and QR download.
- **Frontend Universal QR Pay Page (`PublicPayPage.tsx` at `/pay/:username`)**:
  - Displays target player's Minecraft avatar, verified badge, and IGN.
  - Dual-mode checkout:
    - Logged-in players: Pay from Wallet (P2P Transfer) OR Pay via UPI.
    - Guests/Dukaandar: Direct UPI recharge form with instant gateway checkout.
- **Backend API Endpoints (`walletRoutes.ts` & `walletController.ts`)**:
  - `GET /api/wallet/pay-info/:username`: Public target player validation and avatar/rank details.
  - `POST /api/wallet/transfer`: Protected P2P transfer route verifying `amount <= wallet_purchased_coins`, executing atomic FEFO deduction, creating transaction records, and emitting WebSocket events.
  - `POST /api/wallet/direct-topup`: Allows guest or player to create a topup order for a designated target IGN.
  - Enhance `paymentController.ts` topup completion to broadcast real-time Redis notification to in-game Paper servers.
- **In-Game Sync (Bharatcore / Redis)**:
  - Redis channel `bharatmc:wallet_events` broadcast for live in-game chat alert & sound chime upon receiving coins.
