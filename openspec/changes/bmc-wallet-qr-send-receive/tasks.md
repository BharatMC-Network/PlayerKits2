# Implementation Tasks: bmc-wallet-qr-send-receive

- [ ] 1. Backend Controller & Routes
  - [ ] 1.1 Add `getPayPlayerInfo` controller in `bmc/backend/controllers/walletController.ts` (resolves player IGN, avatar URL, rank, verification status).
  - [ ] 1.2 Add `transferUserCoins` controller in `bmc/backend/controllers/walletController.ts` (protected P2P transfer, checks `wallet_purchased_coins`, debits sender, credits receiver, writes `wallet_transactions`, emits WebSocket & Redis event).
  - [ ] 1.3 Add `createDirectWalletTopup` controller in `bmc/backend/controllers/walletController.ts` (creates topup order for a designated target player with PayU/PayPal support).
  - [ ] 1.4 Register endpoints in `bmc/backend/routes/walletRoutes.ts`.
  - [ ] 1.5 Update `paymentController.ts` to emit Redis and WebSocket notifications when wallet topup completes.

- [ ] 2. Frontend Wallet Action Buttons & Modals
  - [ ] 2.1 Update `UserWalletPage.tsx` to include `SEND` and `RECEIVE` action buttons alongside `Add Funds` and `Redeem Code`.
  - [ ] 2.2 Create `SendCoinsModal.tsx` in `bmc/frontend/src/components/profile/` with IGN lookup, avatar preview, transferable balance check, preset amounts, and live confirmation.
  - [ ] 2.3 Create `ReceiveQrModal.tsx` in `bmc/frontend/src/components/profile/` with `QRCodeSVG` from `qrcode.react`, copy link, amount request field, and download QR button.

- [ ] 3. Universal Public Pay Page (`/pay/:username`)
  - [ ] 3.1 Create `PublicPayPage.tsx` in `bmc/frontend/src/pages/`.
  - [ ] 3.2 Implement dual-state interface (Logged-in player transfer vs Guest UPI recharge).
  - [ ] 3.3 Register `/pay/:username` and `/pay` route in `bmc/frontend/src/App.tsx`.

- [ ] 4. In-Game Sync (Bharatcore / Paper)
  - [ ] 4.1 Check and add Redis listener in `Bharatcore` for `bharatmc:wallet_events`.
  - [ ] 4.2 Trigger online actionbar/chat notification and chime sound when player receives payment.

- [ ] 5. Verification & Deployment
  - [ ] 5.1 Test P2P transfer API with transferable balance validation.
  - [ ] 5.2 Test direct top-up flow for target IGN.
  - [ ] 5.3 Commit, push, build frontend bundle, and deploy to VPS PM2.
  - [ ] 5.4 Update graphify knowledge graph (`graphify update .`).
