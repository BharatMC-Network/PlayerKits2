# Node Description Batch 115 of 206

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

- "utils_teamgui_teammenuholder_gettype": ".getType()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L32 | neighbors=[.openBedrockMailbox(), TeamMenuHolder]
- "utils_timeutil": "TimeUtil.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TimeUtil.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, TimeUtil]
- "utils_timeutil_timeutil": "TimeUtil" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TimeUtil.java:L3 | neighbors=[TimeUtil.java, .parseTime()]
- "validation_commandvalidator_commandvalidator_containssuspiciouscharacters": ".containsSuspiciousCharacters()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/validation/CommandValidator.java:L131 | neighbors=[CommandValidator, .validateCommand()]
- "validation_commandvalidator_commandvalidator_validatecommand": ".validateCommand()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/validation/CommandValidator.java:L52 | neighbors=[CommandValidator, .containsSuspiciousCharacters()]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_broadcastvote": ".broadcastVote()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L316 | neighbors=[BharatMCVoteVelocity, .handleVotifierEvent()]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_copydefaultconfigfromresources": ".copyDefaultConfigFromResources()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L515 | neighbors=[BharatMCVoteVelocity, .loadConfig()]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_initializewebsocket": ".initializeWebSocket()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L178 | neighbors=[BharatMCVoteVelocity, .onProxyInitialization()]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_loadsimpleyaml": ".loadSimpleYaml()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L529 | neighbors=[BharatMCVoteVelocity, .loadConfig()]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_parsecsvset": ".parseCsvSet()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L558 | neighbors=[BharatMCVoteVelocity, .loadConfig()]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_postvote": ".postVote()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L341 | neighbors=[BharatMCVoteVelocity, .handleVotifierEvent()]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_recordseenservice": ".recordSeenService()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L570 | neighbors=[BharatMCVoteVelocity, .handleVotifierEvent()]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_updatevotepartycache": ".updateVotePartyCache()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L169 | neighbors=[BharatMCVoteVelocity, .handleVotifierEvent()]
- "velocity_bharatmcvotevelocity_voteforwardconfig": "VoteForwardConfig" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L618 | neighbors=[BharatMCVoteVelocity.java, .defaultConfig()]
- "velocity_bharatmcvotevelocity_voteforwardconfig_defaultconfig": ".defaultConfig()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L630 | neighbors=[.loadConfig(), VoteForwardConfig]
- "velocity_bharatsyncvelocity_bharatsyncvelocity_registerserver": ".registerServer()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/BharatSyncVelocity.java:L162 | neighbors=[BharatSyncVelocity, .onProxyInitialization()]
- "velocity_bharatsyncvelocity_bharatsyncvelocity_startscheduledtask": ".startScheduledTask()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/BharatSyncVelocity.java:L213 | neighbors=[BharatSyncVelocity, .onProxyInitialization()]
- "velocity_voteremindermanager_voteremindermanager_broadcastreminder": ".broadcastReminder()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteReminderManager.java:L151 | neighbors=[VoteReminderManager, .sendReminderToPlayer()]
- "velocity_voteremindermanager_voteremindermanager_copydefaultconfig": ".copyDefaultConfig()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteReminderManager.java:L129 | neighbors=[VoteReminderManager, .loadConfig()]
- "velocity_voteremindermanager_voteremindermanager_sendremindertoplayer": ".sendReminderToPlayer()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteReminderManager.java:L163 | neighbors=[VoteReminderManager, .broadcastReminder()]
- "velocity_voteremindermanager_voteremindermanager_starttask": ".startTask()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteReminderManager.java:L138 | neighbors=[VoteReminderManager, .loadConfig()]
- "velocity_websocketclient_websocketclient_broadcastactionbar": ".broadcastActionBar()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/WebSocketClient.java:L402 | neighbors=[WebSocketClient, .handleVotePartyReached()]
- "velocity_websocketclient_websocketclient_broadcasttitle": ".broadcastTitle()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/WebSocketClient.java:L386 | neighbors=[WebSocketClient, .handleVotePartyReached()]
- "velocity_websocketclient_websocketclient_onclose": ".onClose()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/WebSocketClient.java:L251 | neighbors=[WebSocketClient, .scheduleReconnect()]
- "velocity_websocketclient_websocketclient_onerror": ".onError()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/WebSocketClient.java:L263 | neighbors=[WebSocketClient, .scheduleReconnect()]
- "velocity_websocketclient_websocketclient_ontext": ".onText()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/WebSocketClient.java:L230 | neighbors=[WebSocketClient, .handleMessage()]
- "versions_nmsmanager_nmsmanager_nmsmanager": ".NMSManager()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/versions/NMSManager.java:L20 | neighbors=[NMSManager, .serverVersionGreaterEqualThan()]
- "versions_nmsmanager_nmsmanager_setattributes": ".setAttributes()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/versions/NMSManager.java:L354 | neighbors=[NMSManager, .getNBTCompound()]
- "versions_nmsmanager_nmsmanager_setnbt": ".setNBT()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/versions/NMSManager.java:L269 | neighbors=[NMSManager, .getNBTCompound()]
- "visualmanager": "VisualManager" | kind=code-symbol | neighbors=[BharatRTP.java, BharatRTP]
- "vote_votemodule_votemodule_handlevotestatusresponse": ".handleVoteStatusResponse()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/vote/VoteModule.java:L149 | neighbors=[VoteModule, .sendReminderMessage()]
- "vote_votemodule_votemodule_oncommand": ".onCommand()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/vote/VoteModule.java:L70 | neighbors=[VoteModule, .sendReminderMessage()]
- "vote_votemodule_votemodule_reload": ".reload()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/vote/VoteModule.java:L39 | neighbors=[VoteModule, .VoteModule()]
- "vote_votemodule_votemodule_votemodule": ".VoteModule()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/vote/VoteModule.java:L34 | neighbors=[VoteModule, .reload()]
- "voteremindermanager": "VoteReminderManager" | kind=code-symbol | neighbors=[BharatSync, BharatMCVoteVelocity]
- "wandmanager": "WandManager" | kind=code-symbol | neighbors=[BharatRTP.java, BharatRTP]
- "websocket": "WebSocket" | kind=code-symbol | neighbors=[WebSocketClient.java, WebSocketClient]
- "world_buildmode_buildmode_isinpermittedworld": ".isInPermittedWorld()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/BuildMode.java:L147 | neighbors=[BuildMode, .onTick()]
- "world_buildmode_buildmode_ispresent": ".isPresent()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/BuildMode.java:L143 | neighbors=[BuildMode, .PlayerQuit()]
- "world_buildmode_buildmode_ontick": ".onTick()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/BuildMode.java:L62 | neighbors=[BuildMode, .isInPermittedWorld()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-114.json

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
