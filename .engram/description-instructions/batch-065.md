# Node Description Batch 66 of 119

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

- "utils_itemutils_itemutils_setfireworkdata": ".setFireworkData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L471 | neighbors=[ItemUtils, .getFireworkEffect()]
- "validation_commandvalidator_commandvalidator_containssuspiciouscharacters": ".containsSuspiciousCharacters()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/validation/CommandValidator.java:L131 | neighbors=[CommandValidator, .validateCommand()]
- "validation_commandvalidator_commandvalidator_validatecommand": ".validateCommand()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/validation/CommandValidator.java:L52 | neighbors=[CommandValidator, .containsSuspiciousCharacters()]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_broadcastvote": ".broadcastVote()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L325 | neighbors=[BharatMCVoteVelocity, .handleVotifierEvent()]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_copydefaultconfigfromresources": ".copyDefaultConfigFromResources()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L532 | neighbors=[BharatMCVoteVelocity, .loadConfig()]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_initializeredis": ".initializeRedis()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L185 | neighbors=[BharatMCVoteVelocity, .onProxyInitialization()]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_loadsimpleyaml": ".loadSimpleYaml()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L546 | neighbors=[BharatMCVoteVelocity, .loadConfig()]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_parsecsvset": ".parseCsvSet()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L575 | neighbors=[BharatMCVoteVelocity, .loadConfig()]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_postvote": ".postVote()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L350 | neighbors=[BharatMCVoteVelocity, .handleVotifierEvent()]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_recordseenservice": ".recordSeenService()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L587 | neighbors=[BharatMCVoteVelocity, .handleVotifierEvent()]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_updatevotepartycache": ".updateVotePartyCache()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L176 | neighbors=[BharatMCVoteVelocity, .handleVotifierEvent()]
- "velocity_bharatmcvotevelocity_voteforwardconfig": "VoteForwardConfig" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L635 | neighbors=[BharatMCVoteVelocity.java, .defaultConfig()]
- "velocity_bharatmcvotevelocity_voteforwardconfig_defaultconfig": ".defaultConfig()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L651 | neighbors=[.loadConfig(), VoteForwardConfig]
- "velocity_bharatsyncvelocity_bharatsyncvelocity_registerserver": ".registerServer()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/BharatSyncVelocity.java:L162 | neighbors=[BharatSyncVelocity, .onProxyInitialization()]
- "velocity_bharatsyncvelocity_bharatsyncvelocity_startscheduledtask": ".startScheduledTask()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/BharatSyncVelocity.java:L213 | neighbors=[BharatSyncVelocity, .onProxyInitialization()]
- "velocity_voteremindermanager_voteremindermanager_broadcastreminder": ".broadcastReminder()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteReminderManager.java:L151 | neighbors=[VoteReminderManager, .sendReminderToPlayer()]
- "velocity_voteremindermanager_voteremindermanager_copydefaultconfig": ".copyDefaultConfig()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteReminderManager.java:L129 | neighbors=[VoteReminderManager, .loadConfig()]
- "velocity_voteremindermanager_voteremindermanager_sendremindertoplayer": ".sendReminderToPlayer()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteReminderManager.java:L163 | neighbors=[VoteReminderManager, .broadcastReminder()]
- "velocity_voteremindermanager_voteremindermanager_starttask": ".startTask()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteReminderManager.java:L138 | neighbors=[VoteReminderManager, .loadConfig()]
- "versions_nmsmanager_nmsmanager_nmsmanager": ".NMSManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/versions/NMSManager.java:L20 | neighbors=[NMSManager, .serverVersionGreaterEqualThan()]
- "versions_nmsmanager_nmsmanager_setattributes": ".setAttributes()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/versions/NMSManager.java:L354 | neighbors=[NMSManager, .getNBTCompound()]
- "versions_nmsmanager_nmsmanager_setnbt": ".setNBT()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/versions/NMSManager.java:L269 | neighbors=[NMSManager, .getNBTCompound()]
- "voteremindermanager": "VoteReminderManager" | kind=code-symbol | neighbors=[BharatSync, BharatMCVoteVelocity]
- "actionbar_actionbarapi_actionbarapi_sendactionbar": ".sendActionBar()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/libs/actionbar/ActionBarAPI.java:L21 | neighbors=[ActionBarAPI]
- "ajneb97_maincommand_maincommand_maincommand": ".MainCommand()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/MainCommand.java:L26 | neighbors=[MainCommand]
- "ajneb97_maincommand_maincommand_open": ".open()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/MainCommand.java:L191 | neighbors=[MainCommand]
- "ajneb97_playerkits2_playerkits2_getconfigsmanager": ".getConfigsManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L181 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getdependencymanager": ".getDependencyManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L185 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getinventoryeditmanager": ".getInventoryEditManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L197 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getinventorymanager": ".getInventoryManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L193 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getkititemmanager": ".getKitItemManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L165 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getkitsmanager": ".getKitsManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L169 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getmessagesmanager": ".getMessagesManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L173 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getmigrationmanager": ".getMigrationManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L217 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getmysqlconnection": ".getMySQLConnection()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L201 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getnmsmanager": ".getNmsManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L205 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getplayerdatamanager": ".getPlayerDataManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L189 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getupdatecheckermanager": ".getUpdateCheckerManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L209 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getverifymanager": ".getVerifyManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L213 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L91 | neighbors=[PlayerKits2]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-065.json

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
