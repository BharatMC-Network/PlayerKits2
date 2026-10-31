# Node Description Batch 29 of 115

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

- "api_bharatloginprovider": "BharatLoginProvider.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProvider.java:L1 | neighbors=[BharatLoginProvider, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "api_bharatloginproviderimpl_bharatloginproviderimpl_hasactivesession": ".hasActiveSession()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProviderImpl.java:L28 | neighbors=[BharatLoginProviderImpl, .isAuthenticated(), .isOnlineNetworkWide()]
- "api_bharatmcapiimpl_bharatmcapiimpl_checkaccess": ".checkAccess()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/api/BharatMCAPIImpl.java:L48 | neighbors=[BharatMCAPIImpl, .giveCoins(), .takeCoins()]
- "api_bharatmcapiimpl_bharatmcapiimpl_executetransaction": ".executeTransaction()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/api/BharatMCAPIImpl.java:L193 | neighbors=[BharatMCAPIImpl, .giveCoins(), .takeCoins()]
- "api_bharatmcapiimpl_bharatmcapiimpl_givecoins": ".giveCoins()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/api/BharatMCAPIImpl.java:L162 | neighbors=[BharatMCAPIImpl, .checkAccess(), .executeTransaction()]
- "api_bharatmcapiimpl_bharatmcapiimpl_takecoins": ".takeCoins()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/api/BharatMCAPIImpl.java:L178 | neighbors=[BharatMCAPIImpl, .checkAccess(), .executeTransaction()]
- "assets_graceful_server_test": "graceful-server.test.ts" | kind=code-symbol | source=.agents/skills/node/rules/assets/graceful-server.test.ts:L1 | neighbors=[createHandler(), getPort(), 756b8cd docs: add comprehensive documen…]
- "basecomponent": "BaseComponent" | kind=code-symbol | neighbors=[ItemUtils.java, JSONMessage.java, JSONMessage]
- "bctask": "BCTask" | kind=code-symbol | neighbors=[GuiManager.java, PinataManager.java, PinataManager]
- "bharatmcapi": "BharatMCAPI" | kind=code-symbol | neighbors=[BharatMCAPIImpl, BharatSync.java, BharatSync]
- "bharatmcsocial_encode": "encode.js" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/encode.js:L1 | neighbors=[encoded, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "bharatmcvotevelocity": "BharatMCVoteVelocity" | kind=code-symbol | neighbors=[VoteCommand, VoteRedisManager, VoteReminderManager]
- "broadcast_broadcastmanager_broadcastmanager_broadcastmanager": ".BroadcastManager()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L104 | neighbors=[BroadcastManager, .loadConfig(), .startAutoBroadcast()]
- "broadcast_broadcastmanager_broadcastmanager_loadconfig": ".loadConfig()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L122 | neighbors=[BroadcastManager, .BroadcastManager(), .reload()]
- "broadcast_broadcastmanager_broadcastmanager_reload": ".reload()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L206 | neighbors=[BroadcastManager, .loadConfig(), .startAutoBroadcast()]
- "broadcast_broadcastmanager_cachedevent": "CachedEvent" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L33 | neighbors=[BroadcastManager.java, BroadcastManager, .CachedEvent()]
- "bufferedimage": "BufferedImage" | kind=code-symbol | neighbors=[AuthPresentationManager.java, GenerateAuthImages.java, GenerateDiagnosticImage.java]
- "check_all_pending": "check_all_pending.js" | kind=code-symbol | source=check_all_pending.js:L1 | neighbors=[{ NodeSSH }, ssh, 756b8cd docs: add comprehensive documen…]
- "check_db_status": "check_db_status.js" | kind=code-symbol | source=check_db_status.js:L1 | neighbors=[checkDb(), { Client }, 756b8cd docs: add comprehensive documen…]
- "check_pending": "check_pending.js" | kind=code-symbol | source=check_pending.js:L1 | neighbors=[{ NodeSSH }, ssh, 756b8cd docs: add comprehensive documen…]
- "check_roiz": "check_roiz.js" | kind=code-symbol | source=check_roiz.js:L1 | neighbors=[{ NodeSSH }, ssh, 756b8cd docs: add comprehensive documen…]
- "check_roiz_fixed": "check_roiz_fixed.js" | kind=code-symbol | source=check_roiz_fixed.js:L1 | neighbors=[{ NodeSSH }, ssh, 756b8cd docs: add comprehensive documen…]
- "check_schema": "check_schema.js" | kind=code-symbol | source=check_schema.js:L1 | neighbors=[{ NodeSSH }, ssh, 756b8cd docs: add comprehensive documen…]
- "command_authcommand_authcommand_handle2faoff": ".handle2FAOff()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L469 | neighbors=[AuthCommand, .execute(), .resolveUUID()]
- "command_authcommand_authcommand_handlealts": ".handleAlts()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L635 | neighbors=[AuthCommand, .execute(), .resolveUUID()]
- "command_authcommand_authcommand_handleforceaccounttype": ".handleForceAccountType()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L511 | neighbors=[AuthCommand, .execute(), .resolveUUID()]
- "command_authcommand_authcommand_handleforceblacklist": ".handleForceBlacklist()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L1042 | neighbors=[AuthCommand, .execute(), .resolveUUID()]
- "command_authcommand_authcommand_handleforcechangepassword": ".handleForceChangePassword()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L482 | neighbors=[AuthCommand, .execute(), .resolveUUID()]
- "command_authcommand_authcommand_handleforcelogin": ".handleForceLogin()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L387 | neighbors=[AuthCommand, .execute(), .releaseAndRedirect()]
- "command_authcommand_authcommand_handleforcepurge": ".handleForcePurge()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L673 | neighbors=[AuthCommand, .execute(), .resolveUUID()]
- "command_authcommand_authcommand_handleforceregister": ".handleForceRegister()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L439 | neighbors=[AuthCommand, .execute(), .releaseAndRedirect()]
- "command_authcommand_authcommand_handleforceunblacklist": ".handleForceUnblacklist()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L1070 | neighbors=[AuthCommand, .execute(), .resolveUUID()]
- "command_authcommand_authcommand_handleunregister": ".handleUnregister()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L402 | neighbors=[AuthCommand, .execute(), .resolveUUID()]
- "command_authcommand_authcommand_releaseandredirect": ".releaseAndRedirect()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L1018 | neighbors=[AuthCommand, .handleForceLogin(), .handleForceRegister()]
- "command_bountycommand_bountycommand_inspect": ".inspect()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L173 | neighbors=[BountyCommand, .stats(), .onCommand()]
- "command_bountycommand_bountycommand_search": ".search()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L158 | neighbors=[BountyCommand, .onCommand(), .use()]
- "command_bountycommand_bountycommand_stats": ".stats()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L112 | neighbors=[BountyCommand, .inspect(), .onCommand()]
- "command_bountycommand_bountycommand_track": ".track()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L139 | neighbors=[BountyCommand, .onCommand(), .use()]
- "command_coinflipcommand_coinflipcommand_handlecreate": ".handleCreate()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/command/CoinFlipCommand.java:L128 | neighbors=[CoinFlipCommand, .parseAmount(), .onCommand()]
- "command_coinflipcommand_coinflipcommand_parseamount": ".parseAmount()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/command/CoinFlipCommand.java:L187 | neighbors=[CoinFlipCommand, .handleCreate(), .onCommand()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-028.json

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
