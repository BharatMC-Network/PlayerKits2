# Node Description Batch 29 of 119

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

- "verify_pkinventorydefaultnotexistserror": "PKInventoryDefaultNotExistsError.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryDefaultNotExistsError.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Player, PKInventoryDefaultNotExistsError, e77f6ba Permanent backup of BharatMC V5…]
- "verify_pkinventorydefaultnotexistserror_pkinventorydefaultnotexistserror": "PKInventoryDefaultNotExistsError" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryDefaultNotExistsError.java:L9 | neighbors=[PKInventoryDefaultNotExistsError.java, PKBaseError, .PKInventoryDefaultNotExistsError(), .sendMessage()]
- "verify_pkinventoryinvalidkiterror": "PKInventoryInvalidKitError.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryInvalidKitError.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Player, PKInventoryInvalidKitError, e77f6ba Permanent backup of BharatMC V5…]
- "verify_pkinventoryinvalidkiterror_pkinventoryinvalidkiterror": "PKInventoryInvalidKitError" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryInvalidKitError.java:L9 | neighbors=[PKInventoryInvalidKitError.java, PKBaseError, .PKInventoryInvalidKitError(), .sendMessage()]
- "verify_pkinventoryinvalidsloterror": "PKInventoryInvalidSlotError.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryInvalidSlotError.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Player, PKInventoryInvalidSlotError, e77f6ba Permanent backup of BharatMC V5…]
- "verify_pkinventoryinvalidsloterror_pkinventoryinvalidsloterror": "PKInventoryInvalidSlotError" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryInvalidSlotError.java:L9 | neighbors=[PKInventoryInvalidSlotError.java, PKBaseError, .PKInventoryInvalidSlotError(), .sendMessage()]
- "verify_pkinventorynotexistserror": "PKInventoryNotExistsError.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryNotExistsError.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Player, PKInventoryNotExistsError, e77f6ba Permanent backup of BharatMC V5…]
- "verify_pkinventorynotexistserror_pkinventorynotexistserror": "PKInventoryNotExistsError" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryNotExistsError.java:L9 | neighbors=[PKInventoryNotExistsError.java, PKBaseError, .PKInventoryNotExistsError(), .sendMessage()]
- "verify_pkkitactionerror": "PKKitActionError.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKKitActionError.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Player, PKKitActionError, e77f6ba Permanent backup of BharatMC V5…]
- "verify_pkkitactionerror_pkkitactionerror": "PKKitActionError" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKKitActionError.java:L9 | neighbors=[PKKitActionError.java, PKBaseError, .PKKitActionError(), .sendMessage()]
- "verify_pkkitdisplayitemerror": "PKKitDisplayItemError.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKKitDisplayItemError.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Player, PKKitDisplayItemError, e77f6ba Permanent backup of BharatMC V5…]
- "verify_pkkitdisplayitemerror_pkkitdisplayitemerror": "PKKitDisplayItemError" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKKitDisplayItemError.java:L9 | neighbors=[PKKitDisplayItemError.java, PKBaseError, .PKKitDisplayItemError(), .sendMessage()]
- "versions_version": "Version.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/versions/Version.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Method, Version, e77f6ba Permanent backup of BharatMC V5…]
- "agents_mcp_mcp_server_filesystem": "filesystem" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[mcp.json, npx, @modelcontextprotocol/server-filesystem]
- "agents_mcp_mcp_server_playwright": "playwright" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[mcp.json, npx, @playwright/mcp]
- "agents_mcp_mcp_server_postgres": "postgres" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[mcp.json, npx, @modelcontextprotocol/server-postgres]
- "agents_mcp_mcp_server_puppeteer": "puppeteer" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[mcp.json, npx, @modelcontextprotocol/server-puppeteer]
- "agents_mcp_mcp_server_sequential_thinking": "sequential-thinking" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[mcp.json, npx, @modelcontextprotocol/server-sequential…]
- "agents_mcp_mcp_server_serena": "serena" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[mcp.json, uvx, serena-mcp-server]
- "agents_mcp_mcp_server_stitchmcp": "StitchMCP" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[mcp.json, npx, mcp-remote]
- "ajneb97_maincommand_maincommand_claim": ".claim()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/MainCommand.java:L252 | neighbors=[MainCommand, .claimKitShortCommand(), .onCommand()]
- "ajneb97_maincommand_maincommand_claimkitshortcommand": ".claimKitShortCommand()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/MainCommand.java:L322 | neighbors=[MainCommand, .claim(), .onCommand()]
- "ajneb97_maincommand_maincommand_ontabcomplete": ".onTabComplete()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/MainCommand.java:L406 | neighbors=[MainCommand, .getInventoryCompletions(), .getKitCompletions()]
- "antivpn_antivpnmanager_antivpnmanager_fetchcloudflarerangesasync": ".fetchCloudflareRangesAsync()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/antivpn/AntiVpnManager.java:L330 | neighbors=[AntiVpnManager, .downloadCidrs(), .load()]
- "antivpn_antivpnmanager_antivpnmanager_isregistrationvpnblocked": ".isRegistrationVpnBlocked()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/antivpn/AntiVpnManager.java:L243 | neighbors=[AntiVpnManager, .isVpnOrProxy(), .matches()]
- "antivpn_antivpnmanager_cidrrange_matches": ".matches()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/antivpn/AntiVpnManager.java:L406 | neighbors=[.isExempt(), .isRegistrationVpnBlocked(), CidrRange]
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
