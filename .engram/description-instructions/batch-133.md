# Node Description Batch 134 of 206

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

- "commands_warpcommands_warpcommands_setwarp": ".setWarp()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/WarpCommands.java:L43 | neighbors=[WarpCommands]
- "commands_warpcommands_warpcommands_warp": ".warp()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/WarpCommands.java:L20 | neighbors=[WarpCommands]
- "commands_warpcommands_warpcommands_warpcommands": ".WarpCommands()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/WarpCommands.java:L16 | neighbors=[WarpCommands]
- "commands_warpcommands_warpcommands_warps": ".warps()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/WarpCommands.java:L71 | neighbors=[WarpCommands]
- "commands_warrantcommand_warrantcommand_issuewarrant": ".issueWarrant()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/commands/WarrantCommand.java:L23 | neighbors=[WarrantCommand]
- "commands_warrantcommand_warrantcommand_revokewarrant": ".revokeWarrant()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/commands/WarrantCommand.java:L45 | neighbors=[WarrantCommand]
- "commands_warrantcommand_warrantcommand_warrantcommand": ".WarrantCommand()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/commands/WarrantCommand.java:L18 | neighbors=[WarrantCommand]
- "commands_wildcommand_wildcommand_oncommand": ".onCommand()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/commands/WildCommand.java:L23 | neighbors=[WildCommand]
- "commands_wildcommand_wildcommand_ontabcomplete": ".onTabComplete()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/commands/WildCommand.java:L116 | neighbors=[WildCommand]
- "commands_wildcommand_wildcommand_wildcommand": ".WildCommand()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/commands/WildCommand.java:L19 | neighbors=[WildCommand]
- "commands_worldcommands_worldcommands_createworld": ".createWorld()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/WorldCommands.java:L114 | neighbors=[WorldCommands]
- "commands_worldcommands_worldcommands_help": ".help()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/WorldCommands.java:L25 | neighbors=[WorldCommands]
- "commands_worldcommands_worldcommands_importworld": ".importWorld()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/WorldCommands.java:L89 | neighbors=[WorldCommands]
- "commands_worldcommands_worldcommands_listworlds": ".listWorlds()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/WorldCommands.java:L44 | neighbors=[WorldCommands]
- "commands_worldcommands_worldcommands_loadworld": ".loadWorld()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/WorldCommands.java:L135 | neighbors=[WorldCommands]
- "commands_worldcommands_worldcommands_teleporttoworld": ".teleportToWorld()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/WorldCommands.java:L197 | neighbors=[WorldCommands]
- "commands_worldcommands_worldcommands_unloadworld": ".unloadWorld()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/WorldCommands.java:L155 | neighbors=[WorldCommands]
- "commands_worldcommands_worldcommands_worldcommands": ".WorldCommands()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/WorldCommands.java:L18 | neighbors=[WorldCommands]
- "commands_worldcommands_worldcommands_worldinfo": ".worldInfo()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/WorldCommands.java:L211 | neighbors=[WorldCommands]
- "commands_zonecommand_zonecommand_oncommand": ".onCommand()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/commands/ZoneCommand.java:L25 | neighbors=[ZoneCommand]
- "commands_zonecommand_zonecommand_ontabcomplete": ".onTabComplete()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/commands/ZoneCommand.java:L247 | neighbors=[ZoneCommand]
- "commands_zonecommand_zonecommand_zonecommand": ".ZoneCommand()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/commands/ZoneCommand.java:L21 | neighbors=[ZoneCommand]
- "comparable": "Comparable" | kind=code-symbol | neighbors=[Version]
- "concurrentlinkedqueue": "ConcurrentLinkedQueue" | kind=code-symbol | neighbors=[ServerAnalyticsTask]
- "config_confighandler_confighandler_confighandler": ".ConfigHandler()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/ConfigHandler.java:L19 | neighbors=[ConfigHandler]
- "config_confighandler_confighandler_getfile": ".getFile()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/ConfigHandler.java:L82 | neighbors=[ConfigHandler]
- "config_confighandler_confighandler_needsmigration": ".needsMigration()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/ConfigHandler.java:L89 | neighbors=[ConfigHandler]
- "config_confighandler_confighandler_setmigrated": ".setMigrated()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/ConfigHandler.java:L96 | neighbors=[ConfigHandler]
- "config_configkeys_configkeys_configkeys": ".ConfigKeys()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigKeys.java:L5 | neighbors=[ConfigKeys]
- "config_configmanager_configmanager_configmanager": ".ConfigManager()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/ConfigManager.java:L18 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_getadditionaladminuuids": ".getAdditionalAdminUuids()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ConfigManager.java:L549 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_getallowedplugins": ".getAllowedPlugins()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L617 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_getapikey": ".getApiKey()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L524 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_getapisecret": ".getApiSecret()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ConfigManager.java:L447 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_getapiurl": ".getApiUrl()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L520 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_getcommandtimeout": ".getCommandTimeout()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L545 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_getconnectiontimeout": ".getConnectionTimeout()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L573 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_getcurrencysymbol": ".getCurrencySymbol()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L613 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_getfileconfiguration": ".getFileConfiguration()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/ConfigManager.java:L73 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_gethttptimeout": ".getHttpTimeout()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L569 | neighbors=[ConfigManager]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-133.json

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
