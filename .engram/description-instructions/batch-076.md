# Node Description Batch 77 of 206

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

- "commands_bmccommand_bmccommand_handlebroadcastcommand": ".handleBroadcastCommand()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1450 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_handlecheckbalance": ".handleCheckBalance()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1316 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_handleeventscommand": ".handleEventsCommand()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1387 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_handlelinkkitcommand": ".handleLinkKitCommand()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1677 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_handlelistkitscommand": ".handleListKitsCommand()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1713 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_handleoverridekitcommand": ".handleOverrideKitCommand()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1735 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_handlepinatacommand": ".handlePinataCommand()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L346 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_handlereloadcommand": ".handleReloadCommand()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1424 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_handlesetcoins": ".handleSetCoins()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1238 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_handlestoreroot": ".handleStoreRoot()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L429 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_handlesynckitcommand": ".handleSyncKitCommand()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1758 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_handlesyncproductscommand": ".handleSyncProductsCommand()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1779 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_handlesyncstatuscommand": ".handleSyncStatusCommand()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L303 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_handletestbroadcastcommand": ".handleTestBroadcastCommand()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1459 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_handletestcolorscommand": ".handleTestColorsCommand()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1473 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_handleunlinkkitcommand": ".handleUnlinkKitCommand()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1699 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_handlevotecommand": ".handleVoteCommand()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L711 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_ontabcomplete": ".onTabComplete()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1495 | neighbors=[BMCCommand, .hasAdminAccess()]
- "commands_bmccommand_bmccommand_parsebalancefromresponse": ".parseBalanceFromResponse()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L958 | neighbors=[BMCCommand, .notifyPlayerCoinChange()]
- "commands_bmccommand_bmccommand_sendmainhelp": ".sendMainHelp()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L273 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmctoolscommand_bmctoolscommand_match": ".match()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/commands/BMCToolsCommand.java:L110 | neighbors=[BMCToolsCommand, .onTabComplete()]
- "commands_bmctoolscommand_bmctoolscommand_ontabcomplete": ".onTabComplete()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/commands/BMCToolsCommand.java:L86 | neighbors=[BMCToolsCommand, .match()]
- "commands_bmcvcommand_bmcvcommand_handlecleanup": ".handleCleanup()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/commands/BMCVCommand.java:L125 | neighbors=[BMCVCommand, .createCommand()]
- "commands_bmcvcommand_bmcvcommand_handleerrors": ".handleErrors()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/commands/BMCVCommand.java:L153 | neighbors=[BMCVCommand, .createCommand()]
- "commands_bmcvcommand_bmcvcommand_handlefetch": ".handleFetch()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/commands/BMCVCommand.java:L112 | neighbors=[BMCVCommand, .createCommand()]
- "commands_bmcvcommand_bmcvcommand_handlehelp": ".handleHelp()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/commands/BMCVCommand.java:L186 | neighbors=[BMCVCommand, .createCommand()]
- "commands_bmcvcommand_bmcvcommand_handlereload": ".handleReload()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/commands/BMCVCommand.java:L63 | neighbors=[BMCVCommand, .createCommand()]
- "commands_bmcvcommand_bmcvcommand_handlesecurity": ".handleSecurity()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/commands/BMCVCommand.java:L164 | neighbors=[BMCVCommand, .createCommand()]
- "commands_bmcvcommand_bmcvcommand_handleservices": ".handleServices()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/commands/BMCVCommand.java:L175 | neighbors=[BMCVCommand, .createCommand()]
- "commands_bmcvcommand_bmcvcommand_handlestats": ".handleStats()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/commands/BMCVCommand.java:L138 | neighbors=[BMCVCommand, .createCommand()]
- "commands_bmcvcommand_bmcvcommand_handlestatus": ".handleStatus()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/commands/BMCVCommand.java:L80 | neighbors=[BMCVCommand, .createCommand()]
- "commands_bmcvcommand_bmcvcommand_handletest": ".handleTest()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/commands/BMCVCommand.java:L94 | neighbors=[BMCVCommand, .createCommand()]
- "commands_broadcastcommands_broadcastcommands_sendtargetedtitle": ".sendTargetedTitle()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/BroadcastCommands.java:L114 | neighbors=[BroadcastCommands, .handleTargeted()]
- "commands_buildmodecommand_buildmodecommand_buildmode": ".buildMode()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/BuildModeCommand.java:L27 | neighbors=[BuildModeCommand, .remove()]
- "commands_buildmodecommand_buildmodecommand_remove": ".remove()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/BuildModeCommand.java:L90 | neighbors=[BuildModeCommand, .buildMode()]
- "commands_chatmanagementcommands_chatmanagementcommands_clearchat": ".clearChat()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/ChatManagementCommands.java:L33 | neighbors=[ChatManagementCommands, .clearPlayerChat()]
- "commands_chatmanagementcommands_chatmanagementcommands_clearplayerchat": ".clearPlayerChat()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/ChatManagementCommands.java:L66 | neighbors=[ChatManagementCommands, .clearChat()]
- "commands_economycommands_economycommands_balance": ".balance()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/EconomyCommands.java:L21 | neighbors=[EconomyCommands, .baltop()]
- "commands_economycommands_economycommands_baltop": ".baltop()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/EconomyCommands.java:L58 | neighbors=[EconomyCommands, .balance()]
- "commands_economycommands_economycommands_ecoreset": ".ecoReset()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/EconomyCommands.java:L296 | neighbors=[EconomyCommands, .updateBalanceDirectly()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-076.json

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
