# BharatMC V5.0 Authentication & Queue Flow
This document breaks down exactly how Velocity, LimboAPI, BharatMC-Login, and Redis all work together to create a seamless, multi-proxy compatible authentication and queue system.

## The Core Components
1. **Velocity:** The proxy engine. It sits at the edge of your network and routes players to backend servers.
2. **Redis:** Your ephemeral cache. It allows multiple Velocity nodes to share data instantly (e.g. knowing if a player logged in on Node-A so they don't have to log in again on Node-B).
3. **LimboAPI:** A library that allows Velocity to host "fake" virtual servers inside the proxy itself. This saves RAM because you don't need dedicated Spigot servers just for logging in or waiting in queue.
4. **BharatMC-Login:** Handles `/login` and `/register`, capturing players in a Limbo server until they prove who they are.
5. **Velocity-CTD (Queue):** Handles server capacity, capturing players in a different Limbo server until a slot opens up on the backend.

---

## The Player Journey (Step-by-Step)

```mermaid
sequenceDiagram
    participant P as Player Client
    participant V as Velocity (Proxy)
    participant Redis as Redis Cache
    participant DB as PostgreSQL DB
    participant LAuth as Auth Limbo
    participant LQueue as Queue Limbo
    participant Spigot as Backend Server (Lobby)

    Note over P,Spigot: 1. Network Connection
    P->>V: Connects to server (TCP/IP)
    
    Note over P,Spigot: 2. Authentication Check (PreLoginEvent)
    V->>DB: Check if player is Premium/Cracked?
    V->>Redis: Does this IP have an active session?
    
    Note over P,Spigot: 3. Server Connection (ServerPreConnectEvent)
    V-->>P: Attempts to connect to "Lobby"
    
    alt Player needs to authenticate
        V->>V: BharatMC-Login intercepts the connection
        V->>LAuth: Spawn player in Auth Limbo
        LAuth-->>P: "Please /login or /register"
        P->>V: Types /login <password>
        V->>DB: Verify BCrypt Password
        V->>Redis: Set auth:session:<username> = IP
        V->>V: Player authenticated! Route to Lobby.
    end
    
    alt Lobby is full
        V->>V: Velocity-CTD (Queue) intercepts the connection
        V->>LQueue: Spawn player in Queue Limbo
        LQueue-->>P: "You are position #5 in queue"
        LQueue-->>P: Wait until slot opens...
        V->>V: Slot opens! Route to Lobby.
    end

    Note over P,Spigot: 4. Final Connection
    V->>Spigot: Send player to actual Spigot server
```

## How they Sync Together

### 1. The Redis Sync (Cross-Proxy)
When a player types `/login`, `BharatMC-Login` generates a session. It writes this to Redis as a key: `auth:session:<username>` with the value of their IP Address and an expiration timer. 
If the player disconnects and joins a completely different Velocity proxy node, that node checks Redis, sees the IP matches, and completely skips the "Auth Limbo" phase.

### 2. The LimboAPI Sync
Limbo is completely virtual. When `BharatMC-Login` captures a player, it denies Velocity's attempt to send them to a real server (`event.setResult(ServerPreConnectEvent.ServerResult.denied())`). It then asks LimboAPI to spawn the player in a fake, empty dimension.

### 3. The Handoff (Auth -> Queue)
Because both plugins use LimboAPI, there is a very strict sequence of events:
1. When a player connects, `BharatMC-Login` intercepts them **first**. It captures them in the **Auth Limbo**.
2. Once the player types `/login`, `BharatMC-Login` releases them and tells Velocity to send them to the `Lobby`.
3. As Velocity attempts to send them to the `Lobby`, `Velocity-CTD` checks the server capacity.
4. If the Lobby is full, `Velocity-CTD` intercepts them **second**. It captures them in the **Queue Limbo**.
5. Once a slot opens, `Velocity-CTD` releases them, and Velocity successfully sends them to the backend Spigot server.
