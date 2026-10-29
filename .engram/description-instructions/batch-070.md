# Node Description Batch 71 of 206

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

- "velocity_websocketclient_websocketclient_handlevotepartyupdate": ".handleVotePartyUpdate()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/WebSocketClient.java:L329 | neighbors=[WebSocketClient, .handleMessage(), .broadcastMessage()]
- "velocity_websocketclient_websocketclient_handlevotereceived": ".handleVoteReceived()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/WebSocketClient.java:L368 | neighbors=[WebSocketClient, .handleMessage(), .broadcastMessage()]
- "velocity_websocketclient_websocketclient_initialize": ".initialize()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/WebSocketClient.java:L62 | neighbors=[WebSocketClient, .connect(), .startHeartbeat()]
- "velocity_websocketclient_websocketclient_startheartbeat": ".startHeartbeat()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/WebSocketClient.java:L141 | neighbors=[WebSocketClient, .initialize(), .sendMessage()]
- "verify_pkbaseerror": "PKBaseError.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKBaseError.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Player, PKBaseError]
- "verify_pkinvaliditem": "PKInvalidItem.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInvalidItem.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Player, PKInvalidItem]
- "verify_pkinventorydefaultnotexistserror": "PKInventoryDefaultNotExistsError.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryDefaultNotExistsError.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Player, PKInventoryDefaultNotExistsError]
- "verify_pkinventoryinvalidkiterror": "PKInventoryInvalidKitError.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryInvalidKitError.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Player, PKInventoryInvalidKitError]
- "verify_pkinventoryinvalidsloterror": "PKInventoryInvalidSlotError.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryInvalidSlotError.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Player, PKInventoryInvalidSlotError]
- "verify_pkinventorynotexistserror": "PKInventoryNotExistsError.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryNotExistsError.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Player, PKInventoryNotExistsError]
- "verify_pkkitactionerror": "PKKitActionError.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKKitActionError.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Player, PKKitActionError]
- "verify_pkkitdisplayitemerror": "PKKitDisplayItemError.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKKitDisplayItemError.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Player, PKKitDisplayItemError]
- "versions_nmsmanager_nmsmanager_gettagstringitem": ".getTagStringItem()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/versions/NMSManager.java:L169 | neighbors=[NMSManager, .getNBTCompound(), .serverVersionGreaterEqualThan()]
- "versions_nmsmanager_nmsmanager_removetagitem": ".removeTagItem()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/versions/NMSManager.java:L192 | neighbors=[NMSManager, .getNBTCompound(), .serverVersionGreaterEqualThan()]
- "versions_nmsmanager_nmsmanager_settagstringitem": ".setTagStringItem()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/versions/NMSManager.java:L147 | neighbors=[NMSManager, .getNBTCompound(), .serverVersionGreaterEqualThan()]
- "versions_version": "Version.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/versions/Version.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Method, Version]
- "vote_votemodule_votemodule_sendremindermessage": ".sendReminderMessage()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/vote/VoteModule.java:L155 | neighbors=[VoteModule, .handleVoteStatusResponse(), .onCommand()]
- "wallet_bmccoinapiclient_bmccoinapiclient_getplayerbalance": ".getPlayerBalance()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/wallet/BMCCoinApiClient.java:L41 | neighbors=[BMCCoinApiClient, .getApiKey(), .getBaseUrl()]
- "wallet_bmccoinapiclient_bmccoinapiclient_modifycoins": ".modifyCoins()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/wallet/BMCCoinApiClient.java:L89 | neighbors=[BMCCoinApiClient, .getApiKey(), .getBaseUrl()]
- "wallet_bmccoinapiclient_bmccoinapiclient_transfercoins": ".transferCoins()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/wallet/BMCCoinApiClient.java:L63 | neighbors=[BMCCoinApiClient, .getApiKey(), .getBaseUrl()]
- "world_buildmode_buildmode_playerquit": ".PlayerQuit()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/BuildMode.java:L108 | neighbors=[BuildMode, .isPresent(), .removePlayer()]
- "worldmanager": "WorldManager" | kind=code-symbol | neighbors=[BharatCore, WorldCommands.java, WorldCommands]
- "action_actionmanager_actionmanager_actionmanager": ".ActionManager()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/ActionManager.java:L19 | neighbors=[ActionManager, .load()]
- "action_actionmanager_actionmanager_registeraction": ".registerAction()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/ActionManager.java:L42 | neighbors=[ActionManager, .load()]
- "actionbar_actionbarapi_actionbarapi": "ActionBarAPI" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/libs/actionbar/ActionBarAPI.java:L17 | neighbors=[ActionBarAPI.java, .sendActionBar()]
- "actionmanager": "ActionManager" | kind=code-symbol | neighbors=[DeluxeHubPlugin.java, DeluxeHubPlugin]
- "agents_mcp_mcp_server_docker": "docker" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[mcp.json, docker]
- "ajneb97_maincommand_maincommand_create": ".create()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/MainCommand.java:L340 | neighbors=[MainCommand, .onCommand()]
- "ajneb97_maincommand_maincommand_delete": ".delete()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/MainCommand.java:L367 | neighbors=[MainCommand, .onCommand()]
- "ajneb97_maincommand_maincommand_edit": ".edit()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/MainCommand.java:L382 | neighbors=[MainCommand, .onCommand()]
- "ajneb97_maincommand_maincommand_getinventorycompletions": ".getInventoryCompletions()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/MainCommand.java:L506 | neighbors=[MainCommand, .onTabComplete()]
- "ajneb97_maincommand_maincommand_getkitcompletions": ".getKitCompletions()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/MainCommand.java:L487 | neighbors=[MainCommand, .onTabComplete()]
- "ajneb97_maincommand_maincommand_give": ".give()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/MainCommand.java:L222 | neighbors=[MainCommand, .onCommand()]
- "ajneb97_maincommand_maincommand_help": ".help()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/MainCommand.java:L107 | neighbors=[MainCommand, .onCommand()]
- "ajneb97_maincommand_maincommand_migrate": ".migrate()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/MainCommand.java:L129 | neighbors=[MainCommand, .onCommand()]
- "ajneb97_maincommand_maincommand_preview": ".preview()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/MainCommand.java:L263 | neighbors=[MainCommand, .onCommand()]
- "ajneb97_maincommand_maincommand_reload": ".reload()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/MainCommand.java:L146 | neighbors=[MainCommand, .onCommand()]
- "ajneb97_maincommand_maincommand_reset": ".reset()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/MainCommand.java:L159 | neighbors=[MainCommand, .onCommand()]
- "ajneb97_maincommand_maincommand_verify": ".verify()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/MainCommand.java:L138 | neighbors=[MainCommand, .onCommand()]
- "ajneb97_playerkits2_playerkits2_registercommands": ".registerCommands()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L96 | neighbors=[PlayerKits2, .onEnable()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-070.json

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
