# Node Description Batch 52 of 206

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

- "verify_pkkitdisplayitemerror_pkkitdisplayitemerror": "PKKitDisplayItemError" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKKitDisplayItemError.java:L9 | neighbors=[PKKitDisplayItemError.java, PKBaseError, .PKKitDisplayItemError(), .sendMessage()]
- "wallet_bmccoinapiclient_bmccoinapiclient_getapikey": ".getApiKey()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/wallet/BMCCoinApiClient.java:L37 | neighbors=[BMCCoinApiClient, .getPlayerBalance(), .modifyCoins(), .transferCoins()]
- "wallet_bmccoinapiclient_bmccoinapiclient_getbaseurl": ".getBaseUrl()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/wallet/BMCCoinApiClient.java:L29 | neighbors=[BMCCoinApiClient, .getPlayerBalance(), .modifyCoins(), .transferCoins()]
- "warrantmanager": "WarrantManager" | kind=code-symbol | neighbors=[BharatPolice.java, BharatPolice, WarrantCommand.java, WarrantCommand]
- "action_action_action": "Action" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/Action.java:L6 | neighbors=[Action.java, .execute(), .getIdentifier()]
- "action_actionmanager_actionmanager_load": ".load()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/ActionManager.java:L25 | neighbors=[ActionManager, .ActionManager(), .registerAction()]
- "agents_mcp_mcp_server_filesystem": "filesystem" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[mcp.json, npx, @modelcontextprotocol/server-filesystem]
- "agents_mcp_mcp_server_playwright": "playwright" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[mcp.json, npx, @playwright/mcp]
- "agents_mcp_mcp_server_postgres": "postgres" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[mcp.json, npx, @modelcontextprotocol/server-postgres]
- "agents_mcp_mcp_server_puppeteer": "puppeteer" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[mcp.json, npx, @modelcontextprotocol/server-puppeteer]
- "agents_mcp_mcp_server_sequential_thinking": "sequential-thinking" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[mcp.json, npx, @modelcontextprotocol/server-sequential…]
- "agents_mcp_mcp_server_serena": "serena" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[mcp.json, uvx, serena-mcp-server]
- "agents_mcp_mcp_server_stitchmcp": "StitchMCP" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[mcp.json, npx, mcp-remote]
- "ajneb97_maincommand_maincommand_claim": ".claim()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/MainCommand.java:L252 | neighbors=[MainCommand, .claimKitShortCommand(), .onCommand()]
- "ajneb97_maincommand_maincommand_claimkitshortcommand": ".claimKitShortCommand()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/MainCommand.java:L322 | neighbors=[MainCommand, .claim(), .onCommand()]
- "ajneb97_maincommand_maincommand_ontabcomplete": ".onTabComplete()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/MainCommand.java:L406 | neighbors=[MainCommand, .getInventoryCompletions(), .getKitCompletions()]
- "api_bharatmcapiimpl_bharatmcapiimpl_checkaccess": ".checkAccess()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/api/BharatMCAPIImpl.java:L48 | neighbors=[BharatMCAPIImpl, .giveCoins(), .takeCoins()]
- "api_bharatmcapiimpl_bharatmcapiimpl_executetransaction": ".executeTransaction()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/api/BharatMCAPIImpl.java:L193 | neighbors=[BharatMCAPIImpl, .giveCoins(), .takeCoins()]
- "api_bharatmcapiimpl_bharatmcapiimpl_givecoins": ".giveCoins()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/api/BharatMCAPIImpl.java:L162 | neighbors=[BharatMCAPIImpl, .checkAccess(), .executeTransaction()]
- "api_bharatmcapiimpl_bharatmcapiimpl_takecoins": ".takeCoins()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/api/BharatMCAPIImpl.java:L178 | neighbors=[BharatMCAPIImpl, .checkAccess(), .executeTransaction()]
- "api_transactionresult": "TransactionResult.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/api/TransactionResult.java:L1 | neighbors=[TransactionResult, 8020bf4 feat(core): implement vanish pr…, e77f6ba Permanent backup of BharatMC V5…]
- "arena_combatmanager_combatmanager_replaceworld": ".replaceWorld()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatManager.java:L746 | neighbors=[CombatManager, .handleOOB(), .startMatch()]
- "arena_combatmanager_combatmanager_startmatch": ".startMatch()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatManager.java:L191 | neighbors=[CombatManager, .handleJoin(), .replaceWorld()]
- "arena_mapmanager_mapmanager_cleanuporphanedmaps": ".cleanupOrphanedMaps()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/MapManager.java:L71 | neighbors=[MapManager, .deleteDirectory(), .MapManager()]
- "arena_mapmanager_mapmanager_deletedirectory": ".deleteDirectory()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/MapManager.java:L86 | neighbors=[MapManager, .cleanupOrphanedMaps(), .unloadArena()]
- "arena_mapmanager_mapmanager_gettemplate": ".getTemplate()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/MapManager.java:L169 | neighbors=[MapManager, .saveCorner(), .saveSpawn()]
- "arena_mapmanager_mapmanager_loadtemplatesfromdatabase": ".loadTemplatesFromDatabase()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/MapManager.java:L96 | neighbors=[MapManager, .deserializeCinematicLoc(), .MapManager()]
- "arena_mapmanager_mapmanager_savecorner": ".saveCorner()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/MapManager.java:L252 | neighbors=[MapManager, .getTemplate(), .serializeLoc()]
- "arena_mapmanager_mapmanager_savespawn": ".saveSpawn()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/MapManager.java:L261 | neighbors=[MapManager, .getTemplate(), .serializeLoc()]
- "arena_mapmanager_mapmanager_serializeloc": ".serializeLoc()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/MapManager.java:L270 | neighbors=[MapManager, .saveCorner(), .saveSpawn()]
- "basecomponent": "BaseComponent" | kind=code-symbol | neighbors=[ItemUtils.java, JSONMessage.java, JSONMessage]
- "bharatcore_bharatcore_bharatcore_registerperm": ".registerPerm()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L1193 | neighbors=[BharatCore, .registerDynamicPermissions(), .registerPermissions()]
- "bharathub_permissions": "Permissions.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/Permissions.java:L1 | neighbors=[getPermission(), Permissions(), e77f6ba Permanent backup of BharatMC V5…]
- "bharatmcvotevelocity": "BharatMCVoteVelocity" | kind=code-symbol | neighbors=[VoteCommand, VoteReminderManager, WebSocketClient]
- "blackmarketmanager": "BlackMarketManager" | kind=code-symbol | neighbors=[BharatPolice.java, BharatPolice, BlackMarketCommand]
- "broadcast_broadcastmanager_broadcastmanager_broadcastmanager": ".BroadcastManager()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L104 | neighbors=[BroadcastManager, .loadConfig(), .startAutoBroadcast()]
- "broadcast_broadcastmanager_broadcastmanager_loadconfig": ".loadConfig()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L122 | neighbors=[BroadcastManager, .BroadcastManager(), .reload()]
- "broadcast_broadcastmanager_broadcastmanager_reload": ".reload()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L206 | neighbors=[BroadcastManager, .loadConfig(), .startAutoBroadcast()]
- "broadcast_broadcastmanager_cachedevent": "CachedEvent" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L33 | neighbors=[BroadcastManager.java, BroadcastManager, .CachedEvent()]
- "cache_placeholdercache": "PlaceholderCache.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/cache/PlaceholderCache.java:L1 | neighbors=[CacheEntry, PlaceholderCache, e77f6ba Permanent backup of BharatMC V5…]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-051.json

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
