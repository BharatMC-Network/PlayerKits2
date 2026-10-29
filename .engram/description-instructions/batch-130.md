# Node Description Batch 131 of 206

Engram is running in assistant/skill mode (no API key). You are the host
assistant (Claude Code / Codex / Gemini CLI). Read the prompt below and write
your JSON answer to the answer file.

## Prompt

You are documenting nodes in a knowledge graph.
For each entry below, write ONE concise factual plain-language sentence
describing what it is or does. Use only the provided context.
For a code symbol (kind=code-symbol — a function, class, or constant),
describe what the function/symbol does based on its name, source location
and neighbors — e.g. "Resolves the configured ontology profile from graphify.yaml.".
Write every description in English (en). Do not switch languages.
No marketing language.
Respond ONLY with a JSON object mapping each node id (as a string) to its
one-sentence description — no prose, no markdown fences.

- "commands_reportcommand_reportcommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ReportCommand.java:L70 | neighbors=[ReportCommand]
- "commands_reportcommand_reportcommand_viewreports": ".viewReports()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/ReportCommand.java:L49 | neighbors=[ReportCommand]
- "commands_rtpcommand_rtpcommand_oncommand": ".onCommand()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/commands/RtpCommand.java:L23 | neighbors=[RtpCommand]
- "commands_rtpcommand_rtpcommand_ontabcomplete": ".onTabComplete()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/commands/RtpCommand.java:L240 | neighbors=[RtpCommand]
- "commands_rtpcommand_rtpcommand_rtpcommand": ".RtpCommand()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/commands/RtpCommand.java:L19 | neighbors=[RtpCommand]
- "commands_rtpqueuecommand_rtpqueuecommand_oncommand": ".onCommand()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/commands/RtpQueueCommand.java:L17 | neighbors=[RtpQueueCommand]
- "commands_rtpqueuecommand_rtpqueuecommand_rtpqueuecommand": ".RtpQueueCommand()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/commands/RtpQueueCommand.java:L13 | neighbors=[RtpQueueCommand]
- "commands_setlobbycommand_setlobbycommand_setlobby": ".setlobby()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/SetLobbyCommand.java:L23 | neighbors=[SetLobbyCommand]
- "commands_setlobbycommand_setlobbycommand_setlobbycommand": ".SetLobbyCommand()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/SetLobbyCommand.java:L19 | neighbors=[SetLobbyCommand]
- "commands_setparkourspawncommand_setparkourspawncommand_ondefault": ".onDefault()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/SetParkourSpawnCommand.java:L26 | neighbors=[SetParkourSpawnCommand]
- "commands_setparkourspawncommand_setparkourspawncommand_setparkourspawncommand": ".SetParkourSpawnCommand()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/SetParkourSpawnCommand.java:L22 | neighbors=[SetParkourSpawnCommand]
- "commands_settingscommand_settingscommand_settings": ".settings()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/SettingsCommand.java:L9 | neighbors=[SettingsCommand]
- "commands_shardscommands_shardscommands_claim": ".claim()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/ShardsCommands.java:L90 | neighbors=[ShardsCommands]
- "commands_shardscommands_shardscommands_shards": ".shards()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/ShardsCommands.java:L20 | neighbors=[ShardsCommands]
- "commands_shardscommands_shardscommands_shardsadmin": ".shardsAdmin()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/ShardsCommands.java:L48 | neighbors=[ShardsCommands]
- "commands_shardscommands_shardscommands_shardscommands": ".ShardsCommands()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/ShardsCommands.java:L16 | neighbors=[ShardsCommands]
- "commands_shardscommands_shardscommands_shardshop": ".shardShop()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/ShardsCommands.java:L80 | neighbors=[ShardsCommands]
- "commands_socialcommand_socialcommand_socialcommand": ".SocialCommand()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/SocialCommand.java:L13 | neighbors=[SocialCommand]
- "commands_spawncommand_spawncommand_setspawn": ".setSpawn()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/SpawnCommand.java:L19 | neighbors=[SpawnCommand]
- "commands_spawncommand_spawncommand_spawn": ".spawn()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/SpawnCommand.java:L40 | neighbors=[SpawnCommand]
- "commands_spawncommand_spawncommand_spawncommand": ".SpawnCommand()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/SpawnCommand.java:L15 | neighbors=[SpawnCommand]
- "commands_spectatecommand_spectatecommand_spectate": ".spectate()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/SpectateCommand.java:L17 | neighbors=[SpectateCommand]
- "commands_spectatecommand_spectatecommand_spectatecommand": ".SpectateCommand()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/SpectateCommand.java:L13 | neighbors=[SpectateCommand]
- "commands_spectatecommand_spectatecommand_stopspectate": ".stopSpectate()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/SpectateCommand.java:L49 | neighbors=[SpectateCommand]
- "commands_staffcommands_staffcommands_announce": ".announce()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/StaffCommands.java:L27 | neighbors=[StaffCommands]
- "commands_staffcommands_staffcommands_autovanish": ".autoVanish()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/StaffCommands.java:L71 | neighbors=[StaffCommands]
- "commands_staffcommands_staffcommands_burn": ".burn()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/StaffCommands.java:L625 | neighbors=[StaffCommands]
- "commands_staffcommands_staffcommands_endersee": ".endersee()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/StaffCommands.java:L351 | neighbors=[StaffCommands]
- "commands_staffcommands_staffcommands_flyspeed": ".flySpeed()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/StaffCommands.java:L88 | neighbors=[StaffCommands]
- "commands_staffcommands_staffcommands_freeze": ".freeze()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/StaffCommands.java:L374 | neighbors=[StaffCommands]
- "commands_staffcommands_staffcommands_give": ".give()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/StaffCommands.java:L639 | neighbors=[StaffCommands]
- "commands_staffcommands_staffcommands_invsee": ".invsee()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/StaffCommands.java:L328 | neighbors=[StaffCommands]
- "commands_staffcommands_staffcommands_list": ".list()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/StaffCommands.java:L498 | neighbors=[StaffCommands]
- "commands_staffcommands_staffcommands_lore": ".lore()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/StaffCommands.java:L455 | neighbors=[StaffCommands]
- "commands_staffcommands_staffcommands_rename": ".rename()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/StaffCommands.java:L440 | neighbors=[StaffCommands]
- "commands_staffcommands_staffcommands_screenshare": ".screenShare()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/StaffCommands.java:L399 | neighbors=[StaffCommands]
- "commands_staffcommands_staffcommands_spectate": ".spectate()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/StaffCommands.java:L433 | neighbors=[StaffCommands]
- "commands_staffcommands_staffcommands_staffcommands": ".StaffCommands()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/StaffCommands.java:L23 | neighbors=[StaffCommands]
- "commands_staffcommands_staffcommands_sudo": ".sudo()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/StaffCommands.java:L605 | neighbors=[StaffCommands]
- "commands_staffcommands_staffcommands_toggleaudit": ".toggleAudit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/StaffCommands.java:L419 | neighbors=[StaffCommands]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-130.json

Keep each description factual and concise (one sentence). No markdown, no prose
outside the JSON object. It is acceptable to omit a node if context is
insufficient — but include every node you can ground confidently.

Example answer format:
```json
{
  "node_id_1": "Resolves the configured ontology profile from graphify.yaml.",
  "node_id_2": "Colonel James Barclay, an antagonist in The Crooked Man."
}
```
