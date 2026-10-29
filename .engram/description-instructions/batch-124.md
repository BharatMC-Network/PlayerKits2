# Node Description Batch 125 of 206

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

- "commands_admincommand_admincommand_togglebuild": ".toggleBuild()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/AdminCommand.java:L73 | neighbors=[AdminCommand]
- "commands_afkcommand_afkcommand_afk": ".afk()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/AFKCommand.java:L18 | neighbors=[AFKCommand]
- "commands_afkcommand_afkcommand_afkcommand": ".AFKCommand()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/AFKCommand.java:L14 | neighbors=[AFKCommand]
- "commands_afkzonecommand_afkzonecommand_afkzonecommand": ".AFKZoneCommand()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/AFKZoneCommand.java:L16 | neighbors=[AFKZoneCommand]
- "commands_afkzonecommand_afkzonecommand_create": ".create()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/AFKZoneCommand.java:L28 | neighbors=[AFKZoneCommand]
- "commands_afkzonecommand_afkzonecommand_list": ".list()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/AFKZoneCommand.java:L51 | neighbors=[AFKZoneCommand]
- "commands_afkzonecommand_afkzonecommand_reload": ".reload()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/AFKZoneCommand.java:L43 | neighbors=[AFKZoneCommand]
- "commands_afkzonecommand_afkzonecommand_wand": ".wand()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/AFKZoneCommand.java:L20 | neighbors=[AFKZoneCommand]
- "commands_arenacommand_arenacommand_arenacommand": ".ArenaCommand()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/ArenaCommand.java:L23 | neighbors=[ArenaCommand]
- "commands_arenacommand_arenacommand_deletearena": ".deleteArena()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/ArenaCommand.java:L46 | neighbors=[ArenaCommand]
- "commands_arenacommand_arenacommand_help": ".help()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/ArenaCommand.java:L27 | neighbors=[ArenaCommand]
- "commands_arenacommand_arenacommand_listarenas": ".listArenas()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/ArenaCommand.java:L72 | neighbors=[ArenaCommand]
- "commands_arenacommand_arenacommand_opengui": ".openGui()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/ArenaCommand.java:L59 | neighbors=[ArenaCommand]
- "commands_arenacommand_arenacommand_reload": ".reload()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/ArenaCommand.java:L328 | neighbors=[ArenaCommand]
- "commands_arenacommand_arenacommand_tparena": ".tpArena()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/ArenaCommand.java:L150 | neighbors=[ArenaCommand]
- "commands_battlekitcommand_battlekitcommand_battlekitcommand": ".BattleKitCommand()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/BattleKitCommand.java:L20 | neighbors=[BattleKitCommand]
- "commands_battlekitcommand_battlekitcommand_editkit": ".editKit()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/BattleKitCommand.java:L111 | neighbors=[BattleKitCommand]
- "commands_battlekitcommand_battlekitcommand_help": ".help()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/BattleKitCommand.java:L24 | neighbors=[BattleKitCommand]
- "commands_battlekitcommand_battlekitcommand_infokit": ".infoKit()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/BattleKitCommand.java:L308 | neighbors=[BattleKitCommand]
- "commands_battlekitcommand_battlekitcommand_listkits": ".listKits()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/BattleKitCommand.java:L294 | neighbors=[BattleKitCommand]
- "commands_bharatcorecommand_bharatcorecommand_bharatcorecommand": ".BharatCoreCommand()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/BharatCoreCommand.java:L15 | neighbors=[BharatCoreCommand]
- "commands_bharatcorecommand_bharatcorecommand_filterlist": ".filterList()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/BharatCoreCommand.java:L92 | neighbors=[BharatCoreCommand]
- "commands_bharatcorecommand_bharatcorecommand_reload": ".reload()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/BharatCoreCommand.java:L33 | neighbors=[BharatCoreCommand]
- "commands_bharatcorecommand_bharatcorecommand_sendhelp": ".sendHelp()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/BharatCoreCommand.java:L19 | neighbors=[BharatCoreCommand]
- "commands_blackmarketcommand_blackmarketcommand_blackmarketcommand": ".BlackMarketCommand()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/commands/BlackMarketCommand.java:L32 | neighbors=[BlackMarketCommand]
- "commands_blackmarketcommand_blackmarketcommand_listblackmarketitem": ".listBlackMarketItem()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/commands/BlackMarketCommand.java:L58 | neighbors=[BlackMarketCommand]
- "commands_blackmarketcommand_blackmarketcommand_openblackmarket": ".openBlackMarket()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/commands/BlackMarketCommand.java:L39 | neighbors=[BlackMarketCommand]
- "commands_bmccommand_bmccommand_bmccommand": ".BMCCommand()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L33 | neighbors=[BMCCommand]
- "commands_bmctoolscommand_bmctoolscommand_bmctoolscommand": ".BMCToolsCommand()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/commands/BMCToolsCommand.java:L26 | neighbors=[BMCToolsCommand]
- "commands_bmctoolscommand_bmctoolscommand_oncommand": ".onCommand()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/commands/BMCToolsCommand.java:L32 | neighbors=[BMCToolsCommand]
- "commands_bmcvcommand_bmcvcommand_bmcvcommand": ".BMCVCommand()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/commands/BMCVCommand.java:L29 | neighbors=[BMCVCommand]
- "commands_bmcvelocitycommand_bmcvelocitycommand_bmcvelocitycommand": ".BMCVelocityCommand()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/commands/BMCVelocityCommand.java:L21 | neighbors=[BMCVelocityCommand]
- "commands_bmcvelocitycommand_bmcvelocitycommand_createcommand": ".createCommand()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/commands/BMCVelocityCommand.java:L29 | neighbors=[BMCVelocityCommand]
- "commands_broadcastcommands_broadcastcommands_broadcastcommands": ".BroadcastCommands()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/BroadcastCommands.java:L25 | neighbors=[BroadcastCommands]
- "commands_broadcastcommands_broadcastcommands_ontabcomplete": ".onTabComplete()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/BroadcastCommands.java:L141 | neighbors=[BroadcastCommands]
- "commands_broadcastcommands_broadcastcommands_playbroadcastsounds": ".playBroadcastSounds()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/BroadcastCommands.java:L135 | neighbors=[BroadcastCommands]
- "commands_broadcastcommands_broadcastcommands_sendglobaltitle": ".sendGlobalTitle()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/BroadcastCommands.java:L101 | neighbors=[BroadcastCommands]
- "commands_buildcommand_buildcommand_buildcommand": ".BuildCommand()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/BuildCommand.java:L13 | neighbors=[BuildCommand]
- "commands_buildcommand_buildcommand_togglebuild": ".toggleBuild()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/BuildCommand.java:L17 | neighbors=[BuildCommand]
- "commands_buildmodecommand_buildmodecommand_buildmodecommand": ".BuildModeCommand()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/BuildModeCommand.java:L23 | neighbors=[BuildModeCommand]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-124.json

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
