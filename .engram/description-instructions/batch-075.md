# Node Description Batch 76 of 206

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

- "command_coinflipcommand_coinflipcommand_handlestats": ".handleStats()" | kind=code-symbol | source=Plugins/BMCCoinFlip/src/main/java/com/sryel/bmccoinflip/command/CoinFlipCommand.java:L171 | neighbors=[CoinFlipCommand, .onCommand()]
- "command_coinflipcommand_coinflipcommand_handletop": ".handleTop()" | kind=code-symbol | source=Plugins/BMCCoinFlip/src/main/java/com/sryel/bmccoinflip/command/CoinFlipCommand.java:L182 | neighbors=[CoinFlipCommand, .onCommand()]
- "command_commandmanager_commandmanager_registercommand": ".registerCommand()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/CommandManager.java:L101 | neighbors=[CommandManager, .onEnable()]
- "command_commandmanager_commandmanager_reload": ".reload()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/CommandManager.java:L144 | neighbors=[CommandManager, .onEnable()]
- "command_commandmanager_commandmanager_reloadcustomcommands": ".reloadCustomCommands()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/CommandManager.java:L80 | neighbors=[CommandManager, .onEnable()]
- "command_customcommand": "CustomCommand.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/CustomCommand.java:L1 | neighbors=[CustomCommand, e77f6ba Permanent backup of BharatMC V5…]
- "commands_arenacommand_arenacommand_createarena": ".createArena()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/ArenaCommand.java:L64 | neighbors=[ArenaCommand, .saveMeta()]
- "commands_arenacommand_arenacommand_linkkit": ".linkKit()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/ArenaCommand.java:L227 | neighbors=[ArenaCommand, .saveMeta()]
- "commands_arenacommand_arenacommand_setauthor": ".setAuthor()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/ArenaCommand.java:L81 | neighbors=[ArenaCommand, .saveMeta()]
- "commands_arenacommand_arenacommand_setcam": ".setCam()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/ArenaCommand.java:L277 | neighbors=[ArenaCommand, .triggerSync()]
- "commands_arenacommand_arenacommand_setcenter": ".setCenter()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/ArenaCommand.java:L198 | neighbors=[ArenaCommand, .savePart()]
- "commands_arenacommand_arenacommand_setcorner1": ".setCorner1()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/ArenaCommand.java:L184 | neighbors=[ArenaCommand, .savePart()]
- "commands_arenacommand_arenacommand_setcorner2": ".setCorner2()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/ArenaCommand.java:L191 | neighbors=[ArenaCommand, .savePart()]
- "commands_arenacommand_arenacommand_setdisplayname": ".setDisplayName()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/ArenaCommand.java:L88 | neighbors=[ArenaCommand, .saveMeta()]
- "commands_arenacommand_arenacommand_seticon": ".setIcon()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/ArenaCommand.java:L102 | neighbors=[ArenaCommand, .saveMeta()]
- "commands_arenacommand_arenacommand_setsafezone": ".setSafezone()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/ArenaCommand.java:L205 | neighbors=[ArenaCommand, .triggerSync()]
- "commands_arenacommand_arenacommand_setspawn1": ".setSpawn1()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/ArenaCommand.java:L169 | neighbors=[ArenaCommand, .savePart()]
- "commands_arenacommand_arenacommand_setspawn2": ".setSpawn2()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/ArenaCommand.java:L176 | neighbors=[ArenaCommand, .savePart()]
- "commands_arenacommand_arenacommand_settype": ".setType()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/ArenaCommand.java:L95 | neighbors=[ArenaCommand, .saveMeta()]
- "commands_arenacommand_arenacommand_unlinkkit": ".unlinkKit()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/ArenaCommand.java:L255 | neighbors=[ArenaCommand, .saveMeta()]
- "commands_battlekitcommand_battlekitcommand_createunbreakable": ".createUnbreakable()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/BattleKitCommand.java:L101 | neighbors=[BattleKitCommand, .createKit()]
- "commands_battlekitcommand_battlekitcommand_deletekit": ".deleteKit()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/BattleKitCommand.java:L132 | neighbors=[BattleKitCommand, .triggerSync()]
- "commands_battlekitcommand_battlekitcommand_setautopots": ".setAutoPots()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/BattleKitCommand.java:L240 | neighbors=[BattleKitCommand, .updateMeta()]
- "commands_battlekitcommand_battlekitcommand_setdisplayname": ".setDisplayName()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/BattleKitCommand.java:L166 | neighbors=[BattleKitCommand, .updateMeta()]
- "commands_battlekitcommand_battlekitcommand_seticon": ".setIcon()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/BattleKitCommand.java:L145 | neighbors=[BattleKitCommand, .updateMeta()]
- "commands_battlekitcommand_battlekitcommand_setinv": ".setInv()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/BattleKitCommand.java:L178 | neighbors=[BattleKitCommand, .triggerSync()]
- "commands_battlekitcommand_battlekitcommand_setranked": ".setRanked()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/BattleKitCommand.java:L247 | neighbors=[BattleKitCommand, .updateMeta()]
- "commands_battlekitcommand_battlekitcommand_setslot": ".setSlot()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/BattleKitCommand.java:L204 | neighbors=[BattleKitCommand, .updateMeta()]
- "commands_battlekitcommand_battlekitcommand_settrims": ".setTrims()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/BattleKitCommand.java:L233 | neighbors=[BattleKitCommand, .updateMeta()]
- "commands_battlekitcommand_battlekitcommand_settype": ".setType()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/BattleKitCommand.java:L172 | neighbors=[BattleKitCommand, .updateMeta()]
- "commands_battlekitcommand_battlekitcommand_togglebuild": ".toggleBuild()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/BattleKitCommand.java:L227 | neighbors=[BattleKitCommand, .updateMeta()]
- "commands_battlekitcommand_battlekitcommand_toggledestroyarena": ".toggleDestroyArena()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/BattleKitCommand.java:L274 | neighbors=[BattleKitCommand, .updateMeta()]
- "commands_bharatcorecommand_bharatcorecommand_filteradd": ".filterAdd()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/BharatCoreCommand.java:L67 | neighbors=[BharatCoreCommand, .saveBlockedWords()]
- "commands_bharatcorecommand_bharatcorecommand_filterremove": ".filterRemove()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/BharatCoreCommand.java:L80 | neighbors=[BharatCoreCommand, .saveBlockedWords()]
- "commands_bharatcorecommand_bharatcorecommand_sendmodulestatus": ".sendModuleStatus()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/BharatCoreCommand.java:L110 | neighbors=[BharatCoreCommand, .version()]
- "commands_bharatcorecommand_bharatcorecommand_version": ".version()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/BharatCoreCommand.java:L46 | neighbors=[BharatCoreCommand, .sendModuleStatus()]
- "commands_bmccommand_bmccommand_clearallplaceholdercaches": ".clearAllPlaceholderCaches()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1655 | neighbors=[BMCCommand, .updatePlayerDataAndTab()]
- "commands_bmccommand_bmccommand_generatelinkingcode": ".generateLinkingCode()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L825 | neighbors=[BMCCommand, .handleLinkCommand()]
- "commands_bmccommand_bmccommand_handleaddvotecommand": ".handleAddVoteCommand()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L725 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_handlebalancecommand": ".handleBalanceCommand()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L452 | neighbors=[BMCCommand, .onCommand()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-075.json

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
