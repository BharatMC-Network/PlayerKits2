# BharatCore PlaceholderAPI Documentation

Here is a complete list of all the PlaceholderAPI (PAPI) placeholders available in BharatCore.

*Note: All placeholders use the `%bharatcore_<placeholder>%` format.*

## 🎨 Cosmetics & Chat
These placeholders are used for the ChatColor, NameColor, and Tags modules.

* `%bharatcore_equipped_color%` - Returns the raw MiniMessage string of the equipped chat color (e.g. `<red>` or `<gradient:#ff0000:#ffff00>`).
* `%bharatcore_equipped_color_id%` - Returns the internal ID of the equipped chat color (or "None").
* `%bharatcore_equipped_namecolor%` - Returns the equipped name color tag string.
* `%bharatcore_equipped_tag%` - Returns the formatted string of the equipped chat tag.
* `%bharatcore_tag%` - Returns the internal ID of the active tag.
* `%bharatcore_colored_name%` - Returns the player's name combined with their nickname and/or namecolor.
* `%bharatcore_player_name%` - Alias for `colored_name`.
* `%bharatcore_player%` - Alias for `colored_name`.

## 👤 Player Profile & Combat
Statistics stored within the player's BharatCore profile.

* `%bharatcore_kills%` - Player's total kills.
* `%bharatcore_deaths%` - Player's total deaths.
* `%bharatcore_kd%` or `%bharatcore_kdr%` - Player's Kill/Death ratio (e.g. `1.50`).
* `%bharatcore_playtime%` - Player's total playtime in raw seconds.
* `%bharatcore_playtime_formatted%` - Player's formatted playtime (e.g. `12h 30m`).

## 💰 Economy & Shards
Balances for the internal vault and shard systems.

* `%bharatcore_money%` or `%bharatcore_balance%` - Player's money balance (raw number, e.g., `1500.50`).
* `%bharatcore_money_formatted%` or `%bharatcore_balance_formatted%` - Formatted money balance (e.g., `$1.5k`).
* `%bharatcore_shards_raw%` or `%bharatcore_shards_balance%` - Player's shards balance (raw number).
* `%bharatcore_shards%` or `%bharatcore_shards_formatted%` - Formatted shards balance.

## 🛡️ Teams & Clans
Placeholders for the player's currently joined team.

* `%bharatcore_team_name%` - Name of the player's team (returns "No Team" if none).
* `%bharatcore_team_prefix%` - Formatted team prefix ready for chat (e.g. `&8[&bTeamName&8] `).
* `%bharatcore_team_leader%` - Name of the team's leader.
* `%bharatcore_team_count%` - Current number of members in the team.
* `%bharatcore_team_level%` - Team's level.
* `%bharatcore_team_experience%` - Team's current experience points.
* `%bharatcore_team_balance%` - Team's bank balance.
* `%bharatcore_team_kills%` - Team's total combined kills.
* `%bharatcore_team_deaths%` - Team's total combined deaths.
* `%bharatcore_team_kd%` - Team's Kill/Death ratio.
* `%bharatcore_team_role%` - Player's role in the team (e.g. LEADER, CO_LEADER, MEMBER).
* `%bharatcore_team_score%` - Team's calculated leaderboard score.
* `%bharatcore_team_rank%` - Team's position on the global leaderboard.

## 🏆 Team Top Leaderboards
Dynamic placeholders for the Top-N teams. Replace `<rank>` with a number (e.g. `1`, `2`, `3`).

* `%bharatcore_team_top_<rank>_name%` - Name of the team.
* `%bharatcore_team_top_<rank>_score%` - Score of the team.
* `%bharatcore_team_top_<rank>_kills%` - Total kills of the team.
* `%bharatcore_team_top_<rank>_deaths%` - Total deaths of the team.
* `%bharatcore_team_top_<rank>_level%` - Level of the team.
* `%bharatcore_team_top_<rank>_members%` - Number of members in the team.
* `%bharatcore_team_top_<rank>_bank%` - Bank balance of the team.
* `%bharatcore_team_top_<rank>_leader%` - Name of the team leader.

## 🏠 Homes & AFK Zones
* `%bharatcore_homes_count%` - The number of homes the player has set.
* `%bharatcore_homes_limit%` - The maximum number of homes the player is allowed to have (based on permissions).
* `%bharatcore_afk_session%` - Player's raw shard earnings from their current AFK zone session.
* `%bharatcore_afk_session_formatted%` - Player's formatted shard earnings from their current AFK session.

## ⚙️ Staff & Utilities
* `%bharatcore_is_nicked%` - Returns `true` or `false` if the player is currently nicked.
* `%bharatcore_nick%` - Returns the player's nickname (or their real name if not nicked).
* `%bharatcore_is_vanished%` - Returns `true` or `false` if the player is currently vanished via the staff module.

## 💾 Custom Metadata
Advanced placeholders to retrieve custom key-value data stored on a player.

* `%bharatcore_meta_<key>%` - Retrieves the value of the custom metadata `<key>`.
* `%bharatcore_has_meta_<key>_<value>%` - Returns `true` or `false` if the player's metadata `<key>` equals `<value>`.
