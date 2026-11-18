# Node Description Batch 73 of 127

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

- "api_expansionplayerkits_expansionplayerkits_canregister": ".canRegister()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/api/ExpansionPlayerKits.java:L21 | neighbors=[ExpansionPlayerKits]
- "api_expansionplayerkits_expansionplayerkits_expansionplayerkits": ".ExpansionPlayerKits()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/api/ExpansionPlayerKits.java:L12 | neighbors=[ExpansionPlayerKits]
- "api_expansionplayerkits_expansionplayerkits_getauthor": ".getAuthor()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/api/ExpansionPlayerKits.java:L26 | neighbors=[ExpansionPlayerKits]
- "api_expansionplayerkits_expansionplayerkits_getidentifier": ".getIdentifier()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/api/ExpansionPlayerKits.java:L31 | neighbors=[ExpansionPlayerKits]
- "api_expansionplayerkits_expansionplayerkits_getversion": ".getVersion()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/api/ExpansionPlayerKits.java:L36 | neighbors=[ExpansionPlayerKits]
- "api_expansionplayerkits_expansionplayerkits_onplaceholderrequest": ".onPlaceholderRequest()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/api/ExpansionPlayerKits.java:L41 | neighbors=[ExpansionPlayerKits]
- "api_expansionplayerkits_expansionplayerkits_persist": ".persist()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/api/ExpansionPlayerKits.java:L16 | neighbors=[ExpansionPlayerKits]
- "api_playerkitsapi_playerkitsapi_getkitcooldown": ".getKitCooldown()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/api/PlayerKitsAPI.java:L21 | neighbors=[PlayerKitsAPI]
- "api_playerkitsapi_playerkitsapi_getonetimeready": ".getOneTimeReady()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/api/PlayerKitsAPI.java:L41 | neighbors=[PlayerKitsAPI]
- "api_playerkitsapi_playerkitsapi_getplugin": ".getPlugin()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/api/PlayerKitsAPI.java:L17 | neighbors=[PlayerKitsAPI]
- "api_playerkitsapi_playerkitsapi_playerkitsapi": ".PlayerKitsAPI()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/api/PlayerKitsAPI.java:L13 | neighbors=[PlayerKitsAPI]
- "api_socialapiclient_socialapiclient_socialapiclient": ".SocialApiClient()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L30 | neighbors=[SocialApiClient]
- "api_transactionresult_transactionresult_getamount": ".getAmount()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/api/TransactionResult.java:L35 | neighbors=[TransactionResult]
- "api_transactionresult_transactionresult_getmessage": ".getMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/api/TransactionResult.java:L27 | neighbors=[TransactionResult]
- "api_transactionresult_transactionresult_getnewbalance": ".getNewBalance()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/api/TransactionResult.java:L31 | neighbors=[TransactionResult]
- "api_transactionresult_transactionresult_gettransactionid": ".getTransactionId()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/api/TransactionResult.java:L39 | neighbors=[TransactionResult]
- "api_transactionresult_transactionresult_issuccess": ".isSuccess()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/api/TransactionResult.java:L23 | neighbors=[TransactionResult]
- "api_transactionresult_transactionresult_transactionresult": ".TransactionResult()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/api/TransactionResult.java:L15 | neighbors=[TransactionResult]
- "assets_eslint_template": "eslint-template.js" | kind=code-symbol | source=.agents/skills/mastering-typescript/assets/eslint-template.js:L1 | neighbors=[756b8cd docs: add comprehensive documen…]
- "assets_graceful_server_closeserver": "closeServer()" | kind=code-symbol | source=.agents/skills/node/rules/assets/graceful-server.ts:L36 | neighbors=[graceful-server.ts]
- "assets_graceful_server_test_createhandler": "createHandler()" | kind=code-symbol | source=.agents/skills/node/rules/assets/graceful-server.test.ts:L9 | neighbors=[graceful-server.test.ts]
- "assets_graceful_server_test_getport": "getPort()" | kind=code-symbol | source=.agents/skills/node/rules/assets/graceful-server.test.ts:L40 | neighbors=[graceful-server.test.ts]
- "authpresentationmanager": "AuthPresentationManager" | kind=code-symbol | neighbors=[BharatLogin]
- "authstate": "AuthState" | kind=code-symbol | neighbors=[EmbeddedAuthSession]
- "autocloseable": "AutoCloseable" | kind=code-symbol | neighbors=[RedisConnectionPool]
- "bharatcorehook": "BharatCoreHook" | kind=code-symbol | neighbors=[BharatSync]
- "bharatmcsocial_encode_encoded": "encoded" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/encode.js:L14 | neighbors=[encode.js]
- "bounty_bmcbountyplugin_bmcbountyplugin_bountyservice": ".bountyService()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L146 | neighbors=[BmcBountyPlugin]
- "bounty_bmcbountyplugin_bmcbountyplugin_configs": ".configs()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L134 | neighbors=[BmcBountyPlugin]
- "bounty_bmcbountyplugin_bmcbountyplugin_database": ".database()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L138 | neighbors=[BmcBountyPlugin]
- "bounty_bmcbountyplugin_bmcbountyplugin_databaseexecutor": ".databaseExecutor()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L142 | neighbors=[BmcBountyPlugin]
- "bounty_bmcbountyplugin_bmcbountyplugin_economy": ".economy()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L154 | neighbors=[BmcBountyPlugin]
- "bounty_bmcbountyplugin_bmcbountyplugin_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L78 | neighbors=[BmcBountyPlugin]
- "bounty_bmcbountyplugin_bmcbountyplugin_reloadall": ".reloadAll()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L98 | neighbors=[BmcBountyPlugin]
- "bounty_bmcbountyplugin_bmcbountyplugin_trackingservice": ".trackingService()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L150 | neighbors=[BmcBountyPlugin]
- "broadcast_broadcastmanager_broadcastmanager_getactiveevents": ".getActiveEvents()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L60 | neighbors=[BroadcastManager]
- "broadcast_broadcastmanager_broadcastmanager_loadeventsfromfile": ".loadEventsFromFile()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L82 | neighbors=[BroadcastManager]
- "broadcast_broadcastmanager_broadcastmanager_sendeventtoplayer": ".sendEventToPlayer()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L261 | neighbors=[BroadcastManager]
- "broadcast_broadcastmanager_broadcastmanager_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L110 | neighbors=[BroadcastManager]
- "broadcast_broadcastmanager_cachedevent_cachedevent": ".CachedEvent()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L38 | neighbors=[CachedEvent]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-072.json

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
