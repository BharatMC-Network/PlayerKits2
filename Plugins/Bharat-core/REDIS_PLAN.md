# Redis Horizontal Scaling Plan (Multi-Server Synchronization)

*Note: Redis implementation is currently paused/reverted. This document serves as the architectural blueprint for when we are ready to proceed.*

This document outlines the architecture for converting BharatCore into a multi-node proxy network core. By adding Redis and Velocity messaging, we can link multiple instances of the same gamemode (`survival-1`, `survival-2`, `survival-3`).

Because you are using **World Sharding** (where `server1` hosts coordinates `0,0` to `1000,1000` and `server2` hosts `1000,1000` to `2000,2000`), players will frequently cross server boundaries.

## The Cross-Server Teleport Handshake
You asked: *If a player is on `server2` and types `/home`, and their home is at `510, 320` (which is located on `server1`), how does the teleport work without glitching?*

If we teleported them to `510, 320` while they were still physically on `server2`, they would fall into the void or load the wrong chunks before Velocity transferred them. To prevent this, we use a **3-Step Handshake**:

1. **The Request**: Player types `/home base` while on `server2`.
2. **The Database Lookup**: `server2` checks the database and sees the home is saved as `[server1, world, 510, 320]`. 
3. **The Redis Warning**: `server2` DOES NOT teleport them. Instead, it sends a hidden Redis message to `server1` saying: *"Player X is coming to you. When they arrive, instantly spawn them at 510, 320."* `server1` saves this instruction in memory.
4. **The Transfer**: `server2` sends a plugin message to Velocity telling it to transfer Player X to `server1`. 
5. **The Arrival**: Player X connects to `server1`. Before the world even finishes loading on the player's screen, `server1` sees the player joining, checks its memory, finds the pending Redis instruction, and instantly places the player at `510, 320`.

**The result**: The player sees a single loading screen and instantly appears in their house on `server1`. There is absolutely zero glitching, falling into the void, or loading wrong chunks.

## Seamless Boundary Crossing
If you want players to walk seamlessly across the `1000x1000` border from `server1` to `server2` without typing a command:
*   We can add a border listener. If a player on `server1` crosses the `X=1000` coordinate line, the core will automatically initiate the exact same **3-Step Handshake** described above. Velocity will transfer them to `server2`, and they will instantly spawn at `X=1001` on `server2`.

## Global Network Chat & DMs
*   **Public Chat**: When a player talks, Redis broadcasts the payload across all linked servers so the chat feels unified.
*   **Direct Messages**: `/msg` and `/reply` will seamlessly route across nodes.

## Live Teams & Economy Synchronization
*   When a team update occurs on `survival-1`, a JSON payload is fired via a Redis PubSub channel.
*   The other nodes receive this packet, drop their stale cached data, and pull the fresh team/economy profile directly from the SQL database.
