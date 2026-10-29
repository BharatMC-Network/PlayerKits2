# Proposal: Verify & Stabilize BharatMC Social Plugin and Messaging Systems

## Goal
Verify the operational readiness of the `BharatMCSocial` Velocity plugin without Redis or WebSocket errors, ensuring cross-server messaging (`/msg`, `/reply`, `/r`, `/ignore`, `/dnd`, `/mail`, `/link`) works seamlessly with robust fallback behavior.

## Scope
- Validate `BharatMCSocial` WebSocket configuration against the backend `enhancedWebSocketManager`.
- Validate Redis Stream & Connection Manager credentials on production (`157.15.98.189`, port `6379`, password `BharatMC_Redis@2580`).
- Ensure graceful degradation: if Redis or WebSocket experiences temporary latency or downtime, in-game proxy messaging between online players remains completely unaffected (Zero player drop/lag).
- Verify command handlers and routing engine in `MessageRouter.java`.
