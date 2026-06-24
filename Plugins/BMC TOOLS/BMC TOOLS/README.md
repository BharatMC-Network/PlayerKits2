# BMCTools

Premium BharatMC Network custom tools plugin, developed by **Raptor** aka **Raptor_ji**.

## Developer Credits

- Developer: Raptor / Raptor_ji
- Discord Username: Raptor_ji
- Discord User ID: 1072733945667538985
- Network: BharatMC Network
- Year: 2026
- Package: bmctools

## Features

- Hyper Pickaxe with protected 3x3 block breaking.
- Lumberjack Axe with configurable connected-tree chopping limits.
- Cultivator Hoe with 3x3 tilling, planting, harvesting, and replanting.
- Infinite Pearl with configurable cooldown and vanilla cooldown overlay.
- PersistentDataContainer tracking for tool type, unique ID, creation timestamp, expiration timestamp, and original duration.
- Global expiration tracking for player inventories, ender chests, open containers, and dropped item entities.
- Live lore countdown refreshed from stored NBT/PDC data.
- Premium enchantment lore formatter with cleaned names and Roman numerals.
- Hot reload for config settings, messages, scanner intervals, and enchantment matrices.

## Commands

```text
/bmctools give <player> <tool_type> [duration]
/bmctools reload
```

Tool types:

```text
pickaxe
axe
hoe
pearl
```

Duration examples:

```text
30m
12h
1d
7d12h
permanent
```

If `[duration]` is omitted, BMCTools creates a permanent item.

## Permissions

```text
bmctools.admin
```

Default: OP only.

## Setup

1. Place `BMCTools.jar` in your server `plugins` folder.
2. Start or restart the server.
3. Edit `plugins/BMCTools/config.yml`.
4. Run `/bmctools reload` after config changes.

## Expiration Safety

BMCTools stores all custom item identity and expiration data in Bukkit `PersistentDataContainer`. The global tracker runs on the main server thread because Bukkit inventories and entities are not safe to mutate asynchronously. It scans online player inventories, ender chests, currently open container inventories, and loaded dropped item entities. Event listeners additionally validate items during clicks, drags, pickups, drops, item spawns, holds, swings, and interactions.

Expired items are deleted immediately and cannot be moved into containers, reused, picked up, or preserved as dropped entities.
