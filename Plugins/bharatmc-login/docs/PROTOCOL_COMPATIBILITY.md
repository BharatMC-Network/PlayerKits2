# Universal Protocol Compatibility & Multi-Version Architecture

## Overview
This document specifies the universal Minecraft Java Edition protocol compatibility architecture implemented in `bharatmc-login` (`com.bharatmc.login.embedded`).

The embedded auth limbo server provides a self-contained in-process Netty backend that runs entirely within the Velocity proxy JVM, eliminating any external Limbo server dependencies. It supports **every protocol version supported by Velocity**:
- **Minimum:** Minecraft 1.7.2 (`MINECRAFT_1_7_2`, Protocol 4)
- **Maximum:** Minecraft 26.x (`MINECRAFT_26_3`, Protocol 777)
- **Total Coverage:** All 48 protocol versions supported by Velocity.

---

## 1. Root Cause Analysis: The 1.21.11 `open_screen` DecoderException

### The Production Failure
When players connected to the embedded limbo server using Minecraft 1.21.11 clients, the client immediately disconnected with:
```
Internal Exception: io.netty.handler.codec.DecoderException: Failed to decode packet 'clientbound/minecraft:open_screen'
```

### The Bug
1. In Minecraft 1.21.9 - 1.21.11, four new clientbound PLAY packets were introduced before `JoinGame` and `PlayerAbilities`, causing packet IDs to shift.
2. In Minecraft 1.21.2 - 1.21.8:
   - `JoinGame` = `0x2C`
   - `OpenScreen` = `0x32`
   - `PlayerAbilities` = `0x3A`
3. In Minecraft 1.21.9 - 1.21.11:
   - `JoinGame` = `0x30` (+4 shift)
   - `OpenScreen` = `0x36` (+4 shift)
   - `PlayerAbilities` = `0x3E` (+4 shift)
4. The previous legacy logic in `EmbeddedAuthPacketCodec.getPlayerAbilitiesPacketId(version)` used a hardcoded fallback:
   ```java
   if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_2)) {
       return 0x39; // WRONG FOR 1.21.9 - 1.21.11!
   }
   ```
5. When the 1.21.11 client received a packet with an ID shifted into the client's `clientbound/minecraft:open_screen` slot (`0x36`), the client's `ClientboundOpenScreenPacket` decoder executed. Because the payload sent was actually `PlayerAbilities` (flags + speed floats = 9 bytes) rather than the expected `OpenScreen` payload (VarInt windowId, VarInt menuType, and NBT Component title), the client failed to parse the buffer and threw `DecoderException: Failed to decode packet 'clientbound/minecraft:open_screen'`.

---

## 2. Architecture: `ProtocolAdapter` & Registry Pattern

Rather than scattering fragile `if/else` ladders across the codebase, version-specific protocol encoding is centralized into the `com.bharatmc.login.embedded.protocol` package:

```
com.bharatmc.login.embedded.protocol/
├── ProtocolAdapter.java              # Universal interface for version operations
├── AbstractProtocolAdapter.java      # Base abstract adapter with shared codecs & fallbacks
├── LegacyProtocolAdapter.java        # Era 1: Minecraft 1.7.2 - 1.7.10 (protocols 4 - 5)
├── ClassicProtocolAdapter.java       # Era 2: Minecraft 1.8 - 1.13.2 (protocols 47 - 404)
├── PreConfigProtocolAdapter.java     # Era 3: Minecraft 1.14 - 1.20.1 (protocols 477 - 763)
├── Config1202ProtocolAdapter.java    # Era 4: Minecraft 1.20.2 - 1.20.4 (protocols 764 - 765)
├── Config1205ProtocolAdapter.java    # Era 5: Minecraft 1.20.5 - 1.21.1 (protocols 766 - 767)
├── Modern1212ProtocolAdapter.java    # Era 6: Minecraft 1.21.2 - 1.21.8 (protocols 768 - 772)
├── Modern12111ProtocolAdapter.java   # Era 7: Minecraft 1.21.9 - 1.21.11 (protocols 773 - 774)
├── Modern26xProtocolAdapter.java     # Era 8: Minecraft 26.x (protocols 775 - 777)
└── ProtocolAdapterRegistry.java      # Mapping for all 48 ProtocolVersion enum constants
```

### Core Interface: `ProtocolAdapter`
Each adapter provides:
- `boolean hasConfigurationPhase()`: Disables CONFIGURATION phase for clients `< 1.20.2`.
- `int getOpenScreenPacketId()`: Correct packet ID for GUI/container menus per version.
- `int getPlayerAbilitiesPacketId()`, `int getSpawnPositionPacketId()`, `int getPlayerPositionAndLookPacketId()`: Exact PLAY packet IDs.
- `ByteBuf createJoinGame()`: Dimension type encoding (int, compound NBT, identifier string, or registry index depending on version).
- `ByteBuf createPlayerAbilities()`: Abilities payload.
- `ByteBuf createSpawnPosition()`: Coordinate packing (int X/Y/Z for 1.7, bit-shifted long for 1.8+).
- `ByteBuf createPlayerPositionAndLook(int teleportId)`: Stance double (1.7), flags byte (1.8-1.21.1), delta velocity doubles + flags int (1.21.2+).
- `ByteBuf createOpenScreen(int windowId, int windowType, Component title)`: Legacy section string (1.7), JSON string (1.8-1.20.4), nameless NBT (1.20.5+).

---

## 3. Protocol Era Reference Table

| Era | Versions | Protocols | Config Phase | JoinGame ID | OpenScreen ID | Abilities ID | Spawn ID | Position ID | Title Format |
|---|---|---|---|---|---|---|---|---|---|
| **Era 1: Legacy** | 1.7.2 - 1.7.10 | 4 - 5 | No | 0x01 | 0x2D | 0x39 | 0x05 | 0x08 | Legacy string |
| **Era 2: Classic 1.8** | 1.8.x | 47 | No | 0x01 | 0x2D | 0x39 | 0x05 | 0x08 | JSON |
| **Era 2: Classic 1.9-1.12** | 1.9 - 1.12.2 | 107 - 340 | No | 0x23 | 0x13 | 0x2B / 0x2C | 0x43 / 0x45 / 0x46 | 0x2E / 0x2F | JSON |
| **Era 2: Classic 1.13** | 1.13 - 1.13.2 | 393 - 404 | No | 0x25 | 0x14 | 0x2E | 0x49 | 0x32 | JSON |
| **Era 3: Pre-Config 1.14-1.20.1** | 1.14 - 1.20.1 | 477 - 763 | No | 0x24 - 0x28 | 0x13 - 0x17 | 0x2F - 0x34 | 0x42 - 0x50 | 0x34 - 0x3C | JSON |
| **Era 4: Early Config** | 1.20.2 - 1.20.4 | 764 - 765 | Yes | 0x29 | 0x2E | 0x36 | 0x54 | 0x3E | JSON |
| **Era 5: Modern Config** | 1.20.5 - 1.21.1 | 766 - 767 | Yes | 0x2B | 0x31 | 0x38 | 0x56 | 0x40 | Nameless NBT |
| **Era 6: Modern 1.21.2-1.21.8** | 1.21.2 - 1.21.8 | 768 - 772 | Yes | 0x2C | 0x31 / 0x32 | 0x39 / 0x3A | 0x5A / 0x5B | 0x41 / 0x42 | Nameless NBT |
| **Era 7: Modern 1.21.9-1.21.11** | 1.21.9 - 1.21.11 | 773 - 774 | Yes | 0x30 | 0x36 | 0x3E | 0x5F | 0x46 | Nameless NBT |
| **Era 8: Modern 26.x** | 26.1 - 26.3 | 775 - 777 | Yes | 0x31 / 0x32 | 0x38 | 0x40 | 0x61 | 0x48 | Nameless NBT |

---

## 4. Client Lifecycle Rules

1. **Pre-1.20.2 Clients (`protocol < 764`):**
   - Directly transition `LOGIN -> PLAY` upon receiving `LoginPluginResponse` and sending `ServerLoginSuccess`.
   - Never receive `LoginAcknowledged`, `KnownPacks`, `RegistrySync`, `TagsUpdate`, or `FinishConfiguration` packets.
   - Initial PLAY packets (`JoinGame`, `PlayerAbilities`, `SpawnPosition`, `PlayerPositionAndLook`) are dispatched immediately.

2. **Post-1.20.2 Clients (`protocol >= 764`):**
   - Transition `LOGIN -> CONFIGURATION` upon receiving `LoginAcknowledged`.
   - Versions `>= 1.20.5` exchange `KnownPacksPacket`.
   - Send `RegistrySync` and `TagsUpdate` packets corresponding to the version NBT assets.
   - Send `FinishedUpdatePacket` and transition to `PLAY` upon client acknowledgement.

3. **Open Screen / Auth GUI:**
   - GUI screens (such as pin/password login containers) use `createOpenScreen(windowId, windowType, title)`.
   - Window titles automatically format as legacy section strings (1.7), JSON strings (1.8 - 1.20.4), or nameless NBT compounds (1.20.5+), ensuring clients never crash or throw `DecoderException`.
