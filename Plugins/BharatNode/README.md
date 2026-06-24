# BharatNode - Dynamic Heartbeat Plugin

BharatNode is a lightweight Spigot/Paper plugin designed to work with the **Velocity-CTD** Dynamic Discovery engine. It enables backend servers to automatically register themselves into the proxy network without manual configuration.

## Features
- **Auto-Discovery**: Automatically joins the Velocity-CTD network on startup.
- **Heartbeat System**: Sends real-time player counts and status updates to Redis.
- **Group-Based Routing**: Defines which server group (e.g., `Hub`, `PVP`) this node belongs to.
- **Self-Healing**: If a server crashes, the proxy automatically removes it from the routing table after 45 seconds.

## Configuration (`config.yml`)
```yaml
redis:
  host: "localhost"
  port: 6379
  password: ""

server:
  # The unique name of this server in the proxy network
  name: "hub-1"
  # The group this server belongs to (for load balancing)
  group: "hub"
```

## How it Works
BharatNode communicates with Velocity-CTD using a Redis Pub/Sub model.

### 1. Heartbeat Format
The plugin publishes a JSON payload to the `bharatmc:node_heartbeat` channel every 10 seconds.
```json
{
  "packetId": "uuid-string",
  "payloadType": "com.velocitypowered.proxy.bharatmc.redis.packet.NodeHeartbeat",
  "payload": {
    "name": "hub-1",
    "group": "hub",
    "address": "127.0.0.1",
    "port": 25565,
    "online": 42,
    "capacity": 100,
    "status": "OPEN"
  }
}
```

### 2. Status Scopes
- **OPEN**: Normal operation. Available for routing.
- **MAINTENANCE**: Visible to proxy, but only accessible to bypass players.
- **FULL**: Reached player capacity.

## Integration
If you are building your own backend system, you can implement the `NodeHeartbeat` protocol in any language (Go, Python, etc.) by matching the JSON structure above and publishing to the specified Redis channel.
