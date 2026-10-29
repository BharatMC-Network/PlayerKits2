# BharatMC Social Architectural Verification & Robustness

## 1. WebSocket Reliability
- **Connection Endpoint**: `wss://api.bharatmc.net/ws?apiKey=...&type=social&version=1.0.0&server=Velocity`
- **Backend Handler**: [`enhancedWebSocketManager.ts`](file:///d:/BharatMC/BharatMC%20V5.0/bmc/backend/utils/enhancedWebSocketManager.ts) handles HTTP upgrade to WebSocket on `/ws`.
- **Fault-Tolerance**: `SocialWebSocketClient.java` has an exponential backoff reconnect task with `MAX_RECONNECT = 15`. It never crashes the Velocity proxy if the backend is restarting.

## 2. Redis Stream Resilience
- **Connection Mode**: Connects using Lettuce connection pool to `157.15.98.189:6379`.
- **Fault-Tolerance**: If Redis is unreachable, `BharatMCSocial.java` catches `Exception redisEx` gracefully without aborting startup:
  ```java
  logger.error("⚠️ Phase 2A Redis initialization failed (non-fatal): {}", redisEx.getMessage());
  redisManager = null;
  streamConsumer = null;
  ```

## 3. Direct In-Game Messaging (`/msg`, `/r`, `/reply`)
- **Direct Online Delivery**: When two players are on the network, `MessageRouter.java` resolves recipient directly via `server.getPlayer(recipientName)`.
- **Fallback Encryption**: If the recipient's public key cannot be fetched from the API, it delivers through `deliverUnencryptedMessage` immediately so player chat is never blocked or lost.
- **Last Sender Tracker**: `lastSenders` map in memory enables instantaneous `/r` and `/reply` across all subservers.
