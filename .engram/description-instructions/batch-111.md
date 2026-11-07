# Node Description Batch 112 of 118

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

- "velocity_bharatsyncvelocity_bharatsyncvelocity_getapiclient": ".getApiClient()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/BharatSyncVelocity.java:L274 | neighbors=[BharatSyncVelocity]
- "velocity_bharatsyncvelocity_bharatsyncvelocity_getchannelidentifier": ".getChannelIdentifier()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/BharatSyncVelocity.java:L291 | neighbors=[BharatSyncVelocity]
- "velocity_bharatsyncvelocity_bharatsyncvelocity_getconfigmanager": ".getConfigManager()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/BharatSyncVelocity.java:L270 | neighbors=[BharatSyncVelocity]
- "velocity_bharatsyncvelocity_bharatsyncvelocity_getdatadirectory": ".getDataDirectory()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/BharatSyncVelocity.java:L266 | neighbors=[BharatSyncVelocity]
- "velocity_bharatsyncvelocity_bharatsyncvelocity_getdebuglogger": ".getDebugLogger()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/BharatSyncVelocity.java:L295 | neighbors=[BharatSyncVelocity]
- "velocity_bharatsyncvelocity_bharatsyncvelocity_getjobmanager": ".getJobManager()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/BharatSyncVelocity.java:L278 | neighbors=[BharatSyncVelocity]
- "velocity_bharatsyncvelocity_bharatsyncvelocity_getlogger": ".getLogger()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/BharatSyncVelocity.java:L262 | neighbors=[BharatSyncVelocity]
- "velocity_bharatsyncvelocity_bharatsyncvelocity_getmessagemanager": ".getMessageManager()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/BharatSyncVelocity.java:L299 | neighbors=[BharatSyncVelocity]
- "velocity_bharatsyncvelocity_bharatsyncvelocity_getmessagesender": ".getMessageSender()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/BharatSyncVelocity.java:L283 | neighbors=[BharatSyncVelocity]
- "velocity_bharatsyncvelocity_bharatsyncvelocity_getredissyncmanager": ".getRedisSyncManager()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/BharatSyncVelocity.java:L303 | neighbors=[BharatSyncVelocity]
- "velocity_bharatsyncvelocity_bharatsyncvelocity_getserver": ".getServer()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/BharatSyncVelocity.java:L258 | neighbors=[BharatSyncVelocity]
- "velocity_bharatsyncvelocity_bharatsyncvelocity_getservicelocator": ".getServiceLocator()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/BharatSyncVelocity.java:L287 | neighbors=[BharatSyncVelocity]
- "velocity_bharatsyncvelocity_bharatsyncvelocity_onproxyshutdown": ".onProxyShutdown()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/BharatSyncVelocity.java:L141 | neighbors=[BharatSyncVelocity]
- "velocity_bharatsyncvelocity_bharatsyncvelocity_reloadconfig": ".reloadConfig()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/BharatSyncVelocity.java:L233 | neighbors=[BharatSyncVelocity]
- "velocity_votecommand_votecommand_execute": ".execute()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteCommand.java:L23 | neighbors=[VoteCommand]
- "velocity_votecommand_votecommand_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteCommand.java:L64 | neighbors=[VoteCommand]
- "velocity_votecommand_votecommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteCommand.java:L69 | neighbors=[VoteCommand]
- "velocity_votecommand_votecommand_suggestasync": ".suggestAsync()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteCommand.java:L74 | neighbors=[VoteCommand]
- "velocity_votecommand_votecommand_votecommand": ".VoteCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteCommand.java:L19 | neighbors=[VoteCommand]
- "velocity_voteredismanager_voteredismanager_connect": ".connect()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteRedisManager.java:L20 | neighbors=[VoteRedisManager]
- "velocity_voteredismanager_voteredismanager_isconnected": ".isConnected()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteRedisManager.java:L24 | neighbors=[VoteRedisManager]
- "velocity_voteredismanager_voteredismanager_publishvote": ".publishVote()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteRedisManager.java:L28 | neighbors=[VoteRedisManager]
- "velocity_voteredismanager_voteredismanager_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteRedisManager.java:L44 | neighbors=[VoteRedisManager]
- "velocity_voteredismanager_voteredismanager_voteredismanager": ".VoteRedisManager()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteRedisManager.java:L15 | neighbors=[VoteRedisManager]
- "velocity_voteremindermanager_remindermessage_remindermessage": ".ReminderMessage()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteReminderManager.java:L23 | neighbors=[ReminderMessage]
- "velocity_voteremindermanager_voteremindermanager_voteremindermanager": ".VoteReminderManager()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteReminderManager.java:L40 | neighbors=[VoteReminderManager]
- "verify_pkbaseerror_pkbaseerror_getfixederrortext": ".getFixedErrorText()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKBaseError.java:L25 | neighbors=[PKBaseError]
- "verify_pkbaseerror_pkbaseerror_pkbaseerror": ".PKBaseError()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKBaseError.java:L15 | neighbors=[PKBaseError]
- "verify_pkbaseerror_pkbaseerror_sendmessage": ".sendMessage()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKBaseError.java:L44 | neighbors=[PKBaseError]
- "verify_pkinvaliditem_pkinvaliditem_pkinvaliditem": ".PKInvalidItem()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInvalidItem.java:L13 | neighbors=[PKInvalidItem]
- "verify_pkinvaliditem_pkinvaliditem_sendmessage": ".sendMessage()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInvalidItem.java:L18 | neighbors=[PKInvalidItem]
- "verify_pkinventorydefaultnotexistserror_pkinventorydefaultnotexistserror_pkinventorydefaultnotexistserror": ".PKInventoryDefaultNotExistsError()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryDefaultNotExistsError.java:L13 | neighbors=[PKInventoryDefaultNotExistsError]
- "verify_pkinventorydefaultnotexistserror_pkinventorydefaultnotexistserror_sendmessage": ".sendMessage()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryDefaultNotExistsError.java:L18 | neighbors=[PKInventoryDefaultNotExistsError]
- "verify_pkinventoryinvalidkiterror_pkinventoryinvalidkiterror_pkinventoryinvalidkiterror": ".PKInventoryInvalidKitError()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryInvalidKitError.java:L15 | neighbors=[PKInventoryInvalidKitError]
- "verify_pkinventoryinvalidkiterror_pkinventoryinvalidkiterror_sendmessage": ".sendMessage()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryInvalidKitError.java:L22 | neighbors=[PKInventoryInvalidKitError]
- "verify_pkinventoryinvalidsloterror_pkinventoryinvalidsloterror_pkinventoryinvalidsloterror": ".PKInventoryInvalidSlotError()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryInvalidSlotError.java:L15 | neighbors=[PKInventoryInvalidSlotError]
- "verify_pkinventoryinvalidsloterror_pkinventoryinvalidsloterror_sendmessage": ".sendMessage()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryInvalidSlotError.java:L22 | neighbors=[PKInventoryInvalidSlotError]
- "verify_pkinventorynotexistserror_pkinventorynotexistserror_pkinventorynotexistserror": ".PKInventoryNotExistsError()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryNotExistsError.java:L15 | neighbors=[PKInventoryNotExistsError]
- "verify_pkinventorynotexistserror_pkinventorynotexistserror_sendmessage": ".sendMessage()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryNotExistsError.java:L22 | neighbors=[PKInventoryNotExistsError]
- "verify_pkkitactionerror_pkkitactionerror_pkkitactionerror": ".PKKitActionError()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKKitActionError.java:L15 | neighbors=[PKKitActionError]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-111.json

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
