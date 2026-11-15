# Node Description Batch 112 of 126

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

- "service_trackingservice_trackingservice_target": ".target()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/TrackingService.java:L48 | neighbors=[TrackingService]
- "service_trackingservice_trackingservice_track": ".track()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/TrackingService.java:L44 | neighbors=[TrackingService]
- "service_trackingservice_trackingservice_trackingservice": ".TrackingService()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/TrackingService.java:L25 | neighbors=[TrackingService]
- "social_bharatmcsocial_bharatmcsocial_bharatmcsocial": ".BharatMCSocial()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L75 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getapiclient": ".getApiClient()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L293 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getconfig": ".getConfig()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L292 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getdatadirectory": ".getDataDirectory()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L291 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getfriendmanager": ".getFriendManager()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L295 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getignoremanager": ".getIgnoreManager()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L296 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getinstance": ".getInstance()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L83 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getkeymanager": ".getKeyManager()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L294 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getlang": ".getLang()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L300 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getlogger": ".getLogger()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L290 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getmailmanager": ".getMailManager()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L297 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getmessagerouter": ".getMessageRouter()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L298 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getplayercachemanager": ".getPlayerCacheManager()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L299 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getredismanager": ".getRedisManager()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L302 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getserver": ".getServer()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L289 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getstreamconsumer": ".getStreamConsumer()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L303 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_onproxyshutdown": ".onProxyShutdown()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L172 | neighbors=[BharatMCSocial]
- "state": "State" | kind=code-symbol | neighbors=[EmbeddedAuthSession]
- "status_pluginstatus_pluginstatus_getonlineplayers": ".getOnlinePlayers()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/status/PluginStatus.java:L74 | neighbors=[PluginStatus]
- "status_pluginstatus_pluginstatus_getplayercount": ".getPlayerCount()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/status/PluginStatus.java:L62 | neighbors=[PluginStatus]
- "status_pluginstatus_pluginstatus_getplugintype": ".getPluginType()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/status/PluginStatus.java:L50 | neighbors=[PluginStatus]
- "status_pluginstatus_pluginstatus_getserverinfo": ".getServerInfo()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/status/PluginStatus.java:L66 | neighbors=[PluginStatus]
- "status_pluginstatus_pluginstatus_getservername": ".getServerName()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/status/PluginStatus.java:L46 | neighbors=[PluginStatus]
- "status_pluginstatus_pluginstatus_getstatus": ".getStatus()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/status/PluginStatus.java:L54 | neighbors=[PluginStatus]
- "status_pluginstatus_pluginstatus_gettimestamp": ".getTimestamp()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/status/PluginStatus.java:L70 | neighbors=[PluginStatus]
- "status_pluginstatus_pluginstatus_getuptime": ".getUptime()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/status/PluginStatus.java:L58 | neighbors=[PluginStatus]
- "status_pluginstatus_pluginstatus_pluginstatus": ".PluginStatus()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/status/PluginStatus.java:L21 | neighbors=[PluginStatus]
- "status_pluginstatus_pluginstatus_tostring": ".toString()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/status/PluginStatus.java:L78 | neighbors=[PluginStatus]
- "storesyncmanager": "StoreSyncManager" | kind=code-symbol | neighbors=[BharatLogin]
- "sync_bharatsync_bharatsync_extractdefaultmenus": ".extractDefaultMenus()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L467 | neighbors=[BharatSync]
- "sync_bharatsync_bharatsync_flagratelimit": ".flagRateLimit()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L309 | neighbors=[BharatSync]
- "sync_bharatsync_bharatsync_getapi": ".getAPI()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L414 | neighbors=[BharatSync]
- "sync_bharatsync_bharatsync_getapiclient": ".getApiClient()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L359 | neighbors=[BharatSync]
- "sync_bharatsync_bharatsync_getasyncsaver": ".getAsyncSaver()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L432 | neighbors=[BharatSync]
- "sync_bharatsync_bharatsync_getbharatcorehook": ".getBharatCoreHook()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L371 | neighbors=[BharatSync]
- "sync_bharatsync_bharatsync_getbroadcastmanager": ".getBroadcastManager()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L370 | neighbors=[BharatSync]
- "sync_bharatsync_bharatsync_getcomprehensiveplaceholderexpansion": ".getComprehensivePlaceholderExpansion()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L393 | neighbors=[BharatSync]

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
