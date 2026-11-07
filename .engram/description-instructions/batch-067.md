# Node Description Batch 68 of 118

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
- "bounty_bmcbountyplugin_bmcbountyplugin_bountyservice": ".bountyService()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L141 | neighbors=[BmcBountyPlugin]
- "bounty_bmcbountyplugin_bmcbountyplugin_configs": ".configs()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L129 | neighbors=[BmcBountyPlugin]
- "bounty_bmcbountyplugin_bmcbountyplugin_database": ".database()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L133 | neighbors=[BmcBountyPlugin]
- "bounty_bmcbountyplugin_bmcbountyplugin_databaseexecutor": ".databaseExecutor()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L137 | neighbors=[BmcBountyPlugin]
- "bounty_bmcbountyplugin_bmcbountyplugin_economy": ".economy()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L149 | neighbors=[BmcBountyPlugin]
- "bounty_bmcbountyplugin_bmcbountyplugin_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L77 | neighbors=[BmcBountyPlugin]
- "bounty_bmcbountyplugin_bmcbountyplugin_reloadall": ".reloadAll()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L94 | neighbors=[BmcBountyPlugin]
- "bounty_bmcbountyplugin_bmcbountyplugin_trackingservice": ".trackingService()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L145 | neighbors=[BmcBountyPlugin]
- "broadcast_broadcastmanager_broadcastmanager_getactiveevents": ".getActiveEvents()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L60 | neighbors=[BroadcastManager]
- "broadcast_broadcastmanager_broadcastmanager_loadeventsfromfile": ".loadEventsFromFile()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L82 | neighbors=[BroadcastManager]
- "broadcast_broadcastmanager_broadcastmanager_sendeventtoplayer": ".sendEventToPlayer()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L261 | neighbors=[BroadcastManager]
- "broadcast_broadcastmanager_broadcastmanager_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L110 | neighbors=[BroadcastManager]
- "broadcast_broadcastmanager_cachedevent_cachedevent": ".CachedEvent()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L38 | neighbors=[CachedEvent]
- "broadcastmanager": "BroadcastManager" | kind=code-symbol | neighbors=[BharatSync]
- "bukkittask": "BukkitTask" | kind=code-symbol | neighbors=[BukkitSchedulerImpl.java]
- "check_vps_order75_check": "check()" | kind=code-symbol | source=check_vps_order75.js:L4 | neighbors=[check_vps_order75.js]
- "check_vps_order75_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_vps_order75.js:L1 | neighbors=[check_vps_order75.js]
- "check_vps_order75_ssh": "ssh" | kind=code-symbol | source=check_vps_order75.js:L2 | neighbors=[check_vps_order75.js]
- "cidrrange": "CidrRange" | kind=code-symbol | neighbors=[AntiVpnManager]
- "cluster_clustercoordinator_clustercoordinator_acquirelease": ".acquireLease()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/cluster/ClusterCoordinator.java:L48 | neighbors=[ClusterCoordinator]
- "cluster_clustercoordinator_clustercoordinator_broadcastdisconnect": ".broadcastDisconnect()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/cluster/ClusterCoordinator.java:L185 | neighbors=[ClusterCoordinator]
- "cluster_clustercoordinator_clustercoordinator_clustercoordinator": ".ClusterCoordinator()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/cluster/ClusterCoordinator.java:L38 | neighbors=[ClusterCoordinator]
- "cluster_clustercoordinator_clustercoordinator_handleclustermessage": ".handleClusterMessage()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/cluster/ClusterCoordinator.java:L138 | neighbors=[ClusterCoordinator]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-067.json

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
