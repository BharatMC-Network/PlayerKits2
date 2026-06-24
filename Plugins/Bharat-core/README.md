# 🌌 BharatCore Documentation

BharatCore is the heart of the BharatMC network, providing a high-performance, Folia-ready infrastructure for administration, economy, teams, and social interaction. This documentation covers every command, permission, and utility available in the current version.

---

## 🚀 All Feature Modules

BharatCore is built around a modular architecture. Each module can be toggled in `config.yml`.

### 1. 💬 Ultimate Chat Module
- **MiniMessage & HEX**: Complete support for gradients, rainbow text, and all MiniMessage tags.
- **LuckPerms Integration**: Automatically pulls prefixes and suffixes from LuckPerms.
- **Advanced Chat Filters**:
  - **Anti-Swear**: Dynamically censors or blocks offensive words with staff-wide alerts.
  - **Anti-Caps**: Intelligent shout filtering that lowers case excessive uppercase text.
  - **Anti-Flood**: Prevents character repetition (e.g., "Heeeeeey") and rapid line spam.
  - **Anti-Spam**: Uses similarity algorithms to prevent repetitive or nearly-identical messages.
- **Rich Communication**:
  - **Papi Support**: Use any placeholder in your chat format.
  - **Smart Mentions**: "Ping" players with `@Player` to send them a sound notification and highlight their name.
  - **Custom Emojis**: Fully customizable emoji mapping (e.g., `:heart:` ➡ ❤).

### 2. 🛡️ Professional Moderation & Staff
- **Advanced Vanish**: Disappear completely with full tablist removal and auto-vanish for staff on join.
- **Staff Utilities**:
  - **In-Game InvSee**: Inspect and manipulate live player inventories through a polished GUI.
  - **In-Game EnderSee**: View and edit player enderchests remotely.
  - **Flight & Speed Control**: Toggle flight and set custom walk/fly speeds (0.1 to 10.0).
  - **Gamemode GUI & Aliases**: Quick switches (`/gmc`, `/gms`) with cinematic titles and staff activity logging.
  - **Item Customization**: Professional `/rename` and `/lore` commands with full MiniMessage/HEX support.
  - **Staff Alerts**: Real-time notifications for staff actions and filter violations.

### 3. ⚔️ Dynamic Team System (Gangs)
- **Shared Enderchest**: A persistent, team-wide vault for shared items.
- **Stat Tracking**: Automated tracking of team **Kills**, **Deaths**, and a live **K/D Ratio** displayed in GUIs.
- **Management Tools**: Invite players, promote members to Mod/Admin, transfer leadership, or disband teams.
- **Social Features**: Internal Team Chat (`/tc`) and a Team Home command.
- **Access Control**: Switch between Open (anyone join) and Closed (invite-only) statuses.
- **Safety**: Toggle Friendly Fire (SafePvP) to prevent internal damage.
- **Blacklist**: Admins can block specific words from being used in team names.

### 4. 🏠 Warp, Home & Spawn Systems
- **Warp System**: Admin-managed public teleport points with a categorized GUI.
- **Home System**: Multiple personal homes with permission-based limits and stacking.
- **Spawn System**: Precision-stored server spawn with rotation (Yaw/Pitch) persistence.
- **Warmup Protection**: Configurable teleport timers that cancel upon movement.

### 5. 📢 Announcement & Alert System
- **Global Broadcasts**: Send formatted alerts via Chat, Cinematic Titles, or the ActionBar via `/broadcast`.
- **Join/Quit Module**: Custom join/quit messages with MiniMessage support.
- **Unique Join Counter**: Track absolute player growth with custom messages for first-time joins.
- **Join Titles**: Cinematic welcome titles and subtitles shown to entering players.

### 6. ✨ Cosmetics & Player Identity
- **Equippable Tags**: A vast collection of prefixes and titles managed through `/tags`.
- **Name & Chat Colors**: Individual selection of name and typing colors via interactive GUIs.
- **Colored Glow**: Stand out with custom colored glowing effects managed via `/glow`.

### 7. 📁 Technical & Data
- **Custom Playtime Tracker**: Network-persistent playtime saved to SQL.
- **AFK Detection**: Built-in inactivity tracker that automatically pauses playtime tracking for idle players (to prevent AFK farming).
- **Multi-DB Support**: Connect to **MySQL**, **Postgres**, **MongoDB**, or use the zero-setup **H2** SQL engine.
- **Folia Multithreading**: Native support for region-based threading for maximum scalability.
- **Custom Commands**: Define infinite dynamic aliases in `custom_commands.yml`.
- **Ticket Reports**: Player reports (`/report`) are automatically piped to a **Discord Webhook**.
- **Void Spawn Recovery**: Automatically teleports players back to spawn if they fall into the void in defined worlds.
- **Player Perks**: A comprehensive utility suite including `/heal`, `/ptime`, `/craft`, and more for ranked players.
- **Permission-Based Perk Cooldowns**: Assign per-perk cooldowns directly from LuckPerms using nodes like `bharatcore.perks.heal.60`. No config needed — the duration is embedded in the permission itself. Multiple groups? The lowest value always wins.

---

## 🛠 1. Core System & Administration
Commands for managing the plugin's internal state and global filters.

| Command | Usage | Permission | Description |
| :--- | :--- | :--- | :--- |
| `/bc` | `/bc` | `bharatcore.admin` | Displays the admin help menu. |
| `/bc reload` | `/bc reload` | `bharatcore.admin` | Reloads all configuration files and modules. |
| `/bc version` | `/bc version` | `bharatcore.admin` | Shows version info and active module status. |
| `/bc filter add` | `/bc filter add <word>` | `bharatcore.admin.filter` | Adds a word to the global swear/chat filter. |
| `/bc filter remove` | `/bc filter remove <word>` | `bharatcore.admin.filter` | Removes a word from the chat filter. |
| `/bc filter list` | `/bc filter list` | `bharatcore.admin.filter` | Lists all currently blocked words. |

---

## 🛡 2. Staff Utilities
High-privilege commands for server moderation and management.

| Command | Usage | Permission | Description |
| :--- | :--- | :--- | :--- |
| `/vanish` | `/vanish [player]` | `bharatcore.vanish` | Hide yourself (or others) from online players. |
| `/fly` | `/fly [player]` | `bharatcore.fly` | Toggle flight for yourself or another player. |
| `/speed` | `/speed <type> <0-10> [player]` | `bharatcore.speed` | Set fly/walk speed. Aliases: `/flyspeed`, `/walkspeed`. |
| `/gamemode` | `/gm <c/s/a/sp> [player]` | `bharatcore.gamemode` | Change gamemode. Aliases: `/gmc`, `/gms`, `/gma`, `/gmsp`. |
| `/invsee` | `/invsee <player>` | `bharatcore.invsee.view` | View or edit a player's inventory (Live/Offline). |
| `/endersee` | `/endersee <player>` | `bharatcore.endersee.view` | View or edit a player's enderchest. |
| `/freeze` | `/freeze <player>` | `bharatcore.freeze` | Prevent a player from moving or interacting. |
| `/unfreeze` | `/unfreeze <player>` | `bharatcore.freeze` | Release a frozen player. |
| `/killall` | `/killall <type>` | `bharatcore.killall` | Remove entities (mobs, items, arrows, etc.). Supports TAB. |
| `/fixvisibility` | `/fixvisibility` | `bharatcore.admin` | Forcefully reset visibility for all online players. |
| `/socialspy` | `/socialspy` | `bharatcore.socialspy` | See all private messages sent on the server. |
| `/setspawn` | `/setspawn` | `bharatcore.admin` | Set the global server spawn point. |
| `/setwarp` | `/setwarp <name>` | `bharatcore.admin` | Create a new public warp point. |
| `/delwarp` | `/delwarp <name>` | `bharatcore.admin` | Delete an existing warp point. |
| `/afkzone` | `/afkzone <wand/create/reload>`| `bharatcore.admin` | Manage AFK reward zones. |
| `/rename` | `/rename <name>` | `bharatcore.staff.rename` | Rename held item with MiniMessage support. |
| `/lore` | `/lore <add/set/clear> <txt>` | `bharatcore.staff.lore` | Edit item lore (use `|` for multiple lines). |
| `/spectate` | `/spectate [player]` | `bharatcore.spectate` | Silently monitor a player and return home after. |

---

## 💸 3. Economy (Credits)
The primary financial system for player-to-player transactions.

| Command | Usage | Permission | Description |
| :--- | :--- | :--- | :--- |
| `/balance` | `/balance [player]` | `None` | Check your credits or another player's. |
| `/pay` | `/pay <player> <amount>` | `None` | Send money to another player. Supports suffixes (1k, 1M). |
| `/paytoggle` | `/paytoggle` | `None` | Enable or disable receiving incoming payments. |
| `/eco give` | `/eco give <player> <amount>` | `bharatcore.admin` | Add credits to a player's account. |
| `/eco take` | `/eco take <player> <amount>` | `bharatcore.admin` | Remove credits from a player. |
| `/eco set` | `/eco set <player> <amount>` | `bharatcore.admin` | Set a player's balance to a specific value. |
| `/eco reset` | `/eco reset <player>` | `bharatcore.admin` | Reset a player's balance to the default starting amount. |
| `/eco history` | `/eco history <player> [limit]` | `bharatcore.admin` | View the last 10 transactions for a player. |
| `/eco rollback` | `/eco rollback <player> <count> [type]` | `bharatcore.admin` | Revert the last N transactions for a player. |

---

## 💎 4. Shards System
The premium/gameplay currency system often used for special rewards.

| Command | Usage | Permission | Description |
| :--- | :--- | :--- | :--- |
| `/shards` | `/shards [player]` | `None` | View your current Shard count. |
| `/shards top` | `/shards top` | `None` | View the top 10 richest players in Shards. |
| `/shards give` | `/shards give <player> <amount>` | `bharatcore.shards.admin` | Admin command to give Shards. |
| `/shards take` | `/shards take <player> <amount>` | `bharatcore.shards.admin` | Admin command to remove Shards. |
| `/shards set` | `/shards set <player> <amount>` | `bharatcore.shards.admin` | Admin command to set Shard balance. |

---

## 🚀 5. Teleportation & Travel
Universal movement system with TAB-completion support.

| Command | Usage | Permission | Description |
| :--- | :--- | :--- | :--- |
| `/tp` | `/tp <player>` | `bharatcore.teleport` | Teleport to an online player. |
| `/tp` | `/tp <x> <y> <z> [yaw] [pitch]` | `bharatcore.teleport` | Teleport to specific coordinates. |
| `/tp` | `/tp <player> <player>` | `bharatcore.teleport.others` | Teleport one player to another. |
| `/tphere` | `/tphere <player>` | `bharatcore.teleport.others` | Teleport a player to your current location. |
| `/tpall` | `/tpall` | `bharatcore.teleport.all` | Teleport all online players to you. |
| `/warp` | `/warp <name>` | `bharatcore.warp.use` | Teleport to a public warp. Supports TAB. |
| `/warps` | `/warps` | `None` | List all available public warps. |
| `/home` | `/home <name>` | `None` | Teleport to your home. Supports TAB. |
| `/homes` | `/homes [player]` | `None` | List your homes (Staff can see others). |
| `/sethome` | `/sethome <name>` | `None` | Create a new home at your location. |
| `/delhome` | `/delhome <name>` | `None` | Delete an existing home. |
| `/spawn` | `/spawn` | `None` | Teleport to the server spawn. |
| `/tpa` | `/tpa <player>` | `None` | Request to teleport to a player. |
| `/tpahere` | `/tpahere <player>` | `None` | Request a player to teleport to you. |
| `/tpaccept` | `/tpaccept` | `None` | Accept the most recent TP request. |
| `/tpdeny` | `/tpdeny` | `None` | Decline the most recent TP request. |
| `/tpatoggle` | `/tpatoggle` | `None` | Enable or disable receiving TPA requests. |

---

## 👥 6. Teams (Clans)
Advanced collaborative system with leveling, banks, and shared storage.

| Command | Usage | Permission | Description |
| :--- | :--- | :--- | :--- |
| `/team` | `/team` | `None` | Open the Team GUI (List or Info). |
| `/team create` | `/team create <name>` | `None` | Create a new team. |
| `/team invite` | `/team invite <player>` | `None` | Invite a player to join (Moderator+). |
| `/team accept` | `/team accept <leader>` | `None` | Join a team you were invited to. |
| `/team home` | `/team home` | `None` | Teleport to the shared team home. |
| `/team sethome` | `/team sethome` | `None` | Set the team's home location (Moderator+). |
| `/team msg` | `/team msg <message>` | `None` | Send a private message to team members. |
| `/team ec` | `/team ec` | `None` | Open the shared Team Enderchest. |
| `/team upgrades` | `/team upgrades` | `None` | Purchase slots/perks with Shards (Leader). |
| `/team logs` | `/team logs` | `None` | View team history and activity logs. |
| `/team color` | `/team color` | `None` | Set team branding color (Leader). |
| `/team safepvp` | `/team safepvp` | `None` | Toggle friendly fire within the team. |
| `/team deposit` | `/team deposit <amount>` | `None` | Add Shards to the Team Bank. |
| `/team withdraw`| `/team withdraw <amount>`| `None` | Take Shards from the Team Bank (Moderator+). |
| `/team top` | `/team top` | `None` | View top teams by Level/Experience. |
| `/team leave` | `/team leave` | `None` | Leave team (12h cooldown starts). |

---

## 🛡️ Advanced Team Systems

### 💎 Asset-Based Model
In BharatCore, teams are **persistent assets**. Upgrades like `Extra Member Slots` are tied to the team itself, not the leader. This means that if leadership is transferred, the team keeps all its purchased slots and progress.

### ⏳ Leadership Grace Period
To ensure fair play and prevent rank-limit exploitation, transferring leadership to a lower-ranked player triggers a **24-hour Grace Period**:
* If the team size exceeds the new leader's rank limit, they have 24 hours to either upgrade the team slots or remove members.
* After 24 hours, the system will **auto-kick** the newest members until the limit is met.

### 📜 Historical Activity Logs
Every significant event—joins, kicks, rank changes, and bank transactions—is recorded in the **Team Logs**. This provides full transparency for team management.

### ❄️ Join Cooldown
To prevent team-hopping and exploit-based membership scaling, players who leave a team must wait **12 hours** before joining another.

---

## 🎨 7. Cosmetics & Profile
Personalization commands for a premium server experience.

| Command | Usage | Permission | Description |
| :--- | :--- | :--- | :--- |
| `/chatcolor` | `/chatcolor` | `bharatcore.chatcolor` | Select your default chat color/gradient. |
| `/namecolor` | `/namecolor` | `bharatcore.namecolor` | Select your username color in chat/TAB. |
| `/tags` | `/tags` | `bharatcore.tags` | Open the Prefix/Suffix tag selection menu. |
| `/nick` | `/nick <name>` | `bharatcore.nick` | Change your display name. |
| `/unnick` | `/unnick` | `bharatcore.nick` | Reset your display name to your real name. |
| `/glow` | `/glow` | `bharatcore.glow` | Toggle a glowing outline on your character. |
| `/nv` | `/nv` | `bharatcore.nv` | Toggle permanent Night Vision (Fullbright). |
| `/settings` | `/settings` | `None` | Open the personal settings GUI. |
| `/togglementions` | `/togglementions` | `None` | Enable or disable chat mention pings. |

---

## 📢 8. Social & Messaging
Communication tools for players and staff.

| Command | Usage | Permission | Description |
| :--- | :--- | :--- | :--- |
| `/msg` | `/msg <player> <msg>` | `None` | Send a direct message. Aliases: `/w`, `/tell`. |
| `/reply` | `/r <message>` | `None` | Quickly respond to the last person who messaged you. |
| `/msgtoggle` | `/msgtoggle` | `None` | Toggle whether you can receive private messages. |
| `/ignore` | `/ignore <player>` | `None` | Block all messages and TPA requests from a player. |
| `/mail` | `/mail <send/read/clear>` | `None` | Offline messaging system. |
| `/report` | `/report <player> <reason>` | `None` | Send a formal report to staff. |
| `/emoji` | `/emoji` | `None` | View available chat emojis. |
| `/broadcast` | `/broadcast <msg>` | `bharatcore.broadcast` | Send a server-wide announcement. |
| `/alert` | `/alert <p> <warn/info/alert> <msg>` | `bharatcore.admin` | Send a targeted pop-up alert to a player. |

---

## 📊 9. Utilities & Info
General server info and player tracking.

| Command | Usage | Permission | Description |
| :--- | :--- | :--- | :--- |
| `/ping` | `/ping [player]` | `None` | View your latency (ms) or another player's. |
| `/playtime` | `/playtime [player]` | `None` | View total time spent on the server. |
| `/afk` | `/afk` | `None` | Toggle your AFK status manually. |
| `/heal` | `/heal [player]` | `bharatcore.perks.heal` | Restore health, food, and clear effects. |
| `/feed` | `/feed [player]` | `bharatcore.perks.feed` | Restore hunger and saturation. |
| `/ptime` | `/ptime <time/reset>` | `bharatcore.perks.ptime` | Set personal time (day/night/ticks). |
| `/pweather` | `/pweather <sun/rain>` | `bharatcore.perks.pweather` | Set personal weather status. |
| `/craft` | `/craft` | `bharatcore.perks.craft` | Open a virtual crafting table. |
| `/enderchest`| `/ec` | `bharatcore.perks.ec` | Open your enderchest anywhere. |
| `/anvil` | `/anvil` | `bharatcore.perks.anvil` | Open a virtual anvil. |
| `/grindstone` | `/grindstone` | `bharatcore.perks.grindstone` | Open a virtual grindstone. |
| `/stonecutter` | `/stonecutter` | `bharatcore.perks.stonecutter` | Open a virtual stonecutter. |
| `/loom` | `/loom` | `bharatcore.perks.loom` | Open a virtual loom. |
| `/cartography` | `/cartography` | `bharatcore.perks.cartography` | Open a virtual cartography table. |
| `/smithing` | `/smithing` | `bharatcore.perks.smithing` | Open a virtual smithing table. |
| `/enchant` | `/enchant` | `bharatcore.perks.enchant` | Open a virtual enchanting table. |
| `/hat` | `/hat` | `bharatcore.perks.hat` | Wear the held item as a hat. |
| `/condense` | `/condense` | `bharatcore.perks.condense` | Turn ingots into blocks automatically. |
| `/top` | `/top` | `bharatcore.perks.top` | Teleport to the highest safe block. |
| `/near` | `/near` | `bharatcore.perks.near` | List players within 200 blocks. |
| `/repair` | `/repair` | `bharatcore.perks.repair` | Fix the durability of your held item. |
| `/trash` | `/trash` | `bharatcore.perks.trash` | Open a menu to delete unwanted items. |
| `/ext` | `/ext [player]` | `bharatcore.perks.ext` | Extinguish fire on yourself or another player. |
| `/god` | `/god [player]` | `bharatcore.perks.god` | Toggle invincibility for yourself or another player. |
| `/back` | `/back` | `bharatcore.perks.back` | Teleport to your last death location (consumed on use). |
| `/ci` | `/ci [player]` | `bharatcore.perks.ci` | Clear your inventory (or another player's). |
| `/skull` | `/skull [player]` | `bharatcore.perks.skull` | Get a player head with your (or another's) skin. |
| `/suicide` | `/suicide` | `bharatcore.perks.suicide` | Kill yourself instantly. |

### ⏱️ Permission-Based Perk Cooldowns

Every perk command supports a **zero-config cooldown system** driven entirely by LuckPerms permission nodes. There is no config file to edit — the cooldown value is embedded directly in the permission node.

**Format:** `bharatcore.perks.<perkName>.<seconds>`

| LuckPerms Node | Effect |
| :--- | :--- |
| `bharatcore.perks.heal.60` | 60-second cooldown on `/heal` |
| `bharatcore.perks.feed.30` | 30-second cooldown on `/feed` |
| `bharatcore.perks.repair.120` | 2-minute cooldown on `/repair` |
| `bharatcore.perks.grindstone.60` | 60-second cooldown on `/grindstone` |
| `bharatcore.perks.ec.0` | No cooldown (explicit zero) |

**Key Behaviours:**
- 🏆 **Multiple groups?** If a player inherits `heal.60` from `vip` and `heal.30` from `elite`, the **lowest value (30s) wins** — always the most permissive.
- 🚫 **No node = no cooldown.** Perks work normally if no cooldown node is assigned.
- ✅ **Bypass:** Grant `bharatcore.perks.cooldown.bypass` (default: OP) to skip all cooldowns entirely.
- ⏳ **Remaining time** is shown in a human-readable format (e.g. `1m 30s`) when a player tries to use a perk early.

**Example LuckPerms commands:**
```
/lp group vip permission set bharatcore.perks.heal.60 true
/lp group elite permission set bharatcore.perks.heal.30 true
/lp group mvp permission set bharatcore.perks.repair.120 true
/lp group staff permission set bharatcore.perks.cooldown.bypass true
```

---

## 🧩 Placeholders
BharatCore provides extensive integration with **PlaceholderAPI (PAPI)**. Below are all available placeholders categorized by their identifier.

### 1. 🌌 Primary Expansion (`%bharatcore_<id>%`)
Used for detailed personal and team statistics.

| Placeholder | Description |
| :--- | :--- |
| `%bharatcore_colored_name%` | Player's display name with NameColor/Nick applied. |
| `%bharatcore_equipped_tag%` | Returns the player's active equipped tag (Prefix). |
| `%bharatcore_equipped_color%` | Returns the MiniMessage tag of the equipped ChatColor. |
| `%bharatcore_is_nicked%` | Returns `true` or `false` based on nick status. |
| `%bharatcore_money_formatted%` | Formatted credit balance (e.g., $1,234.50). |
| `%bharatcore_shards_formatted%` | Formatted shard balance with currency symbol. |
| `%bharatcore_playtime_formatted%` | Formatted total playtime (e.g., 12h 34m). |
| `%bharatcore_kills%` | Total player kills tracking. |
| `%bharatcore_deaths%` | Total player deaths tracking. |
| `%bharatcore_kd%` | Calculated Kill/Death ratio (e.g., 2.50). |
| `%bharatcore_homes_count%` | Current number of set homes. |
| `%bharatcore_homes_limit%` | Maximum homes allowed for the player. |
| `%bharatcore_afk_session%` | Shards earned in the current AFK session. |

### 2. 🛡️ Team Statistics (`%bharatcore_team_<id>%`)
Requires the player to be in a team to return valid data.

| Placeholder | Description |
| :--- | :--- |
| `%bharatcore_team_name%` | Name of the player's team. |
| `%bharatcore_team_prefix%` | Pre-formatted team prefix (e.g., `[TeamName]`). |
| `%bharatcore_team_leader%` | Name of the team's leader. |
| `%bharatcore_team_level%` | Current level of the team. |
| `%bharatcore_team_experience%` | Current team XP. |
| `%bharatcore_team_balance%` | Amount of Shards in the team bank. |
| `%bharatcore_team_count%` | Total number of members in the team. |
| `%bharatcore_team_kd%` | Overall team Kill/Death ratio. |
| `%bharatcore_team_role%` | Player's specific role (Leader, Admin, Mod, Member). |

### 3. ⚡ Shorthand Expansion (`%bc_<id>%`)
Optimized for frequent use in chat or scoreboards.

| Placeholder | Description |
| :--- | :--- |
| `%bc_player%` | Shorthand for colored player name/nick. |
| `%bc_player_name%` | Same as `%bc_player%`. |
| `%bc_colored_name%` | Same as `%bc_player%`. |

### 4. 💎 Shards Specific (`%shards_<id>%`)
Direct access to shard currency data.

| Placeholder | Description |
| :--- | :--- |
| `%shards_balance%` | Raw numeric shard balance. |
| `%shards_formatted%` | Pretty-printed shard balance. |
| `%shards_session%` | Current session earnings (formatted). |

---

## 🔑 Permissions
BharatCore uses a granular permission system. Use the following nodes to configure your player ranks and staff roles.

### 1. ⚙️ Administration & Core
| Permission | Description |
| :--- | :--- |
| `bharatcore.admin` | Access to core reload, version, and filter management. |
| `bharatcore.admin.filter` | Ability to add/remove words from the chat filter. |
| `bharatcore.bypass.warmup` | Skip the movement warmup timer for teleports. |
| `bharatcore.bypass.cooldown` | Skip command cooldowns (e.g., TPA, Homes). |
| `bharatcore.socialspy` | Ability to see all private messages on the server. |
| `bharatcore.alert.view` | Receive notifications for swear/spam filter violations. |

### 2. 🛡️ Staff Utilities
| Permission | Description |
| :--- | :--- |
| `bharatcore.vanish` | Access to `/vanish`. Staff with this see each other. |
| `bharatcore.fly` | Ability to use `/fly`. |
| `bharatcore.speed` | Access to `/speed`, `/flyspeed`, and `/walkspeed`. |
| `bharatcore.gamemode` | Ability to change own gamemode (`/gm`). |
| `bharatcore.gamemode.others` | Change other players' gamemodes. |
| `bharatcore.invsee.view` | View any player's inventory. |
| `bharatcore.invsee.edit` | Ability to take/add items in `/invsee`. |
| `bharatcore.endersee.view` | View any player's enderchest. |
| `bharatcore.endersee.edit` | Ability to edit enderchests in `/endersee`. |
| `bharatcore.freeze` | Access to `/freeze` and `/unfreeze`. |
| `bharatcore.killall` | Ability to clear entities using `/killall`. |
| `bharatcore.broadcast` | Access to the global `/broadcast` command. |
| `bharatcore.alert` | Ability to send targeted pop-up alerts via `/alert`. |
| `bharatcore.staff.rename`| Access to the staff item renamer. |
| `bharatcore.staff.lore` | Access to the staff lore editor. |
| `bharatcore.spectate` | Permission to use `/spectate`. |

### 3. 💸 Economy & Shards
| Permission | Description |
| :--- | :--- |
| `bharatcore.admin` | Full control over Credit economy (`/eco`). |
| `bharatcore.shards.admin` | Full control over Shard economy (`/shards`). |

### 4. 🚀 Teleportation
| Permission | Description |
| :--- | :--- |
| `bharatcore.teleport` | Use `/tp` to teleport to players/coordinates. |
| `bharatcore.teleport.others`| Teleport one player to another or use `/tphere`. |
| `bharatcore.teleport.all` | Access to `/tpall`. |
| `bharatcore.warp.use` | Permission to use public warps. |
| `bharatcore.warp.others` | Teleport other players to warps. |
| `bharatcore.home.others` | Ability to view and teleport to other players' homes. |

### 5. ✨ Cosmetics & Chat
| Permission | Description |
| :--- | :--- |
| `bharatcore.chatcolor` | Open the `/chatcolor` selection menu. |
| `chatcolor.solid.<id>` | Unlock a specific solid chat color. |
| `chatcolor.gradient.<id>`| Unlock a specific chat gradient. |
| `bharatcore.namecolor` | Open the `/namecolor` selection menu. |
| `bharatcore.namecolor.<id>`| Unlock a specific name color. |
| `bharatcore.tags` | Open the `/tags` (Prefix) selection menu. |
| `bharatcore.tag.<id>` | Unlock a specific prefix tag. |
| `bharatcore.nick` | Access to `/nick` and `/unnick`. |
| `bharatcore.nick.color` | Use MiniMessage/Hex in nicknames. |
| `bharatcore.glow` | Access to `/glow` toggle. |
| `bharatcore.glow.<color>` | Unlock specific glow colors (e.g., `glow.red`). |
| `bharatcore.nv` | Access to `/nv` (Night Vision). |

### 6. 🎮 Player Perks
| Permission | Description |
| :--- | :--- |
| `bharatcore.perks.heal` | Access to `/heal`. |
| `bharatcore.perks.feed` | Access to `/feed`. |
| `bharatcore.perks.ptime` | Access to `/ptime`. |
| `bharatcore.perks.pweather` | Access to `/pweather`. |
| `bharatcore.perks.craft` | Access to `/craft` (virtual workbench). |
| `bharatcore.perks.ec` | Access to `/ec` (virtual enderchest). |
| `bharatcore.perks.anvil` | Access to `/anvil`. |
| `bharatcore.perks.grindstone` | Access to `/grindstone`. |
| `bharatcore.perks.stonecutter` | Access to `/stonecutter`. |
| `bharatcore.perks.loom` | Access to `/loom`. |
| `bharatcore.perks.cartography` | Access to `/cartography`. |
| `bharatcore.perks.smithing` | Access to `/smithing`. |
| `bharatcore.perks.enchant` | Access to `/enchant` (virtual enchanting table). |
| `bharatcore.perks.hat` | Access to `/hat`. |
| `bharatcore.perks.condense` | Access to `/condense`. |
| `bharatcore.perks.top` | Access to `/top`. |
| `bharatcore.perks.near` | Access to `/near`. |
| `bharatcore.perks.repair` | Access to `/repair`. |
| `bharatcore.perks.trash` | Access to `/trash`. |
| `bharatcore.perks.ext` | Access to `/ext` (extinguish). |
| `bharatcore.perks.god` | Access to `/god` (invincibility toggle). |
| `bharatcore.perks.back` | Access to `/back` (last death location). |
| `bharatcore.perks.ci` | Access to `/ci` (clear inventory). |
| `bharatcore.perks.skull` | Access to `/skull` (player head). |
| `bharatcore.perks.suicide` | Access to `/suicide`. |
| `bharatcore.perks.heal.others` | Allow `/heal` to target other players. |
| `bharatcore.perks.feed.others` | Allow `/feed` to target other players. |
| `bharatcore.perks.ext.others` | Allow `/ext` to target other players. |
| `bharatcore.perks.god.others` | Allow `/god` to target other players. |
| `bharatcore.perks.ci.others` | Allow `/ci` to target other players. |
| `bharatcore.perks.skull.others` | Allow `/skull` to get other players' heads. |
| `bharatcore.perks.cooldown.bypass` | Skip all perk cooldowns (default: OP). |
| `bharatcore.perks.<name>.<seconds>` | **Dynamic cooldown node.** Sets the cooldown for the named perk (e.g. `bharatcore.perks.god.300`). |

### 7. 📊 Dynamic Limits
| Permission | Description |
| :--- | :--- |
| `bharatcore.homes.<N>` | Sets the maximum number of homes (e.g., `bharatcore.homes.5`). |

---

> [!IMPORTANT]
> If a player has `bharatcore.admin`, they are automatically granted access to all staff-related sub-permissions.
