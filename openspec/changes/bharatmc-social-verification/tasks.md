# Implementation Tasks: BharatMC Social Verification

- [x] Query knowledge graph (Graphify) to map relations between `BharatMCSocial`, `MessageRouter`, `SocialWebSocketClient`, and `SocialStreamConsumer`.
- [x] Verify production Redis password (`BharatMC_Redis@2580`) in `config.yml`.
- [x] Verify WebSocket upgrade handling on `/ws` in `enhancedWebSocketManager.ts`.
- [x] Verify fallback behavior in `MessageRouter.java` ensuring `/msg` and `/reply` work even without external services.
- [x] Verify `/link` command integration with the backend and Discord Bot.
