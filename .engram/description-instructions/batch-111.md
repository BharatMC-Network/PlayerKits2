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

- "utils_serverversion_serverversiongreaterequalthan": "serverVersionGreaterEqualThan()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ServerVersion.java:L38 | neighbors=[ServerVersion.java]
- "validation_commandvalidator_commandvalidator_getallowedcommandprefixes": ".getAllowedCommandPrefixes()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/validation/CommandValidator.java:L156 | neighbors=[CommandValidator]
- "validation_commandvalidator_commandvalidator_iscommandallowed": ".isCommandAllowed()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/validation/CommandValidator.java:L163 | neighbors=[CommandValidator]
- "validation_commandvalidator_commandvalidator_sanitizecommand": ".sanitizeCommand()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/validation/CommandValidator.java:L103 | neighbors=[CommandValidator]
- "validation_commandvalidator_validationresult_getmessage": ".getMessage()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/validation/CommandValidator.java:L192 | neighbors=[ValidationResult]
- "validation_commandvalidator_validationresult_isvalid": ".isValid()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/validation/CommandValidator.java:L188 | neighbors=[ValidationResult]
- "validation_commandvalidator_validationresult_tostring": ".toString()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/validation/CommandValidator.java:L196 | neighbors=[ValidationResult]
- "validation_commandvalidator_validationresult_validationresult": ".ValidationResult()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/validation/CommandValidator.java:L183 | neighbors=[ValidationResult]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_bharatmcvotevelocity": ".BharatMCVoteVelocity()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L47 | neighbors=[BharatMCVoteVelocity]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_getconfig": ".getConfig()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L74 | neighbors=[BharatMCVoteVelocity]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_getdatadirectory": ".getDataDirectory()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L63 | neighbors=[BharatMCVoteVelocity]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_getlogger": ".getLogger()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L59 | neighbors=[BharatMCVoteVelocity]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_getproxy": ".getProxy()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L55 | neighbors=[BharatMCVoteVelocity]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_onproxyshutdown": ".onProxyShutdown()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L67 | neighbors=[BharatMCVoteVelocity]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_sendvotepartyreached": ".sendVotePartyReached()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L426 | neighbors=[BharatMCVoteVelocity]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_updatevotepartystatus": ".updateVotePartyStatus()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L129 | neighbors=[BharatMCVoteVelocity]
- "velocity_bharatmcvotevelocity_votepartycache": "VotePartyCache" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L170 | neighbors=[BharatMCVoteVelocity.java]
- "velocity_bharatsyncvelocity_bharatsyncvelocity_bharatsyncvelocity": ".BharatSyncVelocity()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/BharatSyncVelocity.java:L62 | neighbors=[BharatSyncVelocity]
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
