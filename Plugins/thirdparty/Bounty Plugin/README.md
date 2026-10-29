# BMC-Bounty

Professional bounty hunting plugin for Paper, Spigot, and Purpur PvP servers running Minecraft 1.20+.

## Build

```bash
mvn clean package
```

The production jar is written to `target/bmc-bounty-1.0.0.jar`.

## Install

1. Install Vault and an economy plugin such as EssentialsX.
2. Optional: install PlaceholderAPI.
3. Drop `bmc-bounty-1.0.0.jar` into `plugins/`.
4. Start the server once, then edit `plugins/BMC-Bounty/config.yml`.
5. Restart or run `/bounty reload`.

## Main Commands

- `/bounty`
- `/bounty add <player> <amount>`
- `/bounty remove <player>`
- `/bounty top`
- `/bounty gui`
- `/bounty stats`
- `/bounty search <player>`
- `/bounty help`
- `/bounty reload`
- `/bounty track <player>`
- `/bounty admin`
- `/bounty inspect <player>`
- `/bounty wipe <player>`

## Permissions

- `bmcbounty.use`
- `bmcbounty.admin`
- `bmcbounty.remove`
- `bmcbounty.reload`
- `bmcbounty.bypasscooldown`

## Placeholders

- `%bmcbounty_rank%`
- `%bmcbounty_kills%`
- `%bmcbounty_target%`
- `%bmcbounty_streak%`
- `%bmcbounty_money%`

## Database

SQLite is enabled by default. MySQL can be enabled in `config.yml`.

## Anti-Exploit

BMC-Bounty blocks self-claims, repeated claim farming, same-IP claims, very short combat claims, and daily target abuse. Tune these checks in `security`.
