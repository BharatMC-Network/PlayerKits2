# Node Description Batch 195 of 206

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

- "service_trackingservice_trackingservice_target": ".target()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/TrackingService.java:L48 | neighbors=[TrackingService]
- "service_trackingservice_trackingservice_track": ".track()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/TrackingService.java:L44 | neighbors=[TrackingService]
- "service_trackingservice_trackingservice_trackingservice": ".TrackingService()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/TrackingService.java:L25 | neighbors=[TrackingService]
- "shardsmanager": "ShardsManager" | kind=code-symbol | neighbors=[BharatCore]
- "shopitem": "ShopItem" | kind=code-symbol | neighbors=[ShardShopManager]
- "social_bharatmcsocial_bharatmcsocial_bharatmcsocial": ".BharatMCSocial()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L71 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getapiclient": ".getApiClient()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L284 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getconfig": ".getConfig()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L283 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getdatadirectory": ".getDataDirectory()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L282 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getfriendmanager": ".getFriendManager()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L286 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getignoremanager": ".getIgnoreManager()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L287 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getinstance": ".getInstance()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L79 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getkeymanager": ".getKeyManager()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L285 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getlang": ".getLang()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L291 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getlogger": ".getLogger()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L281 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getmailmanager": ".getMailManager()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L288 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getmessagerouter": ".getMessageRouter()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L289 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getplayercachemanager": ".getPlayerCacheManager()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L290 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getredismanager": ".getRedisManager()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L293 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getserver": ".getServer()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L280 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getstreamconsumer": ".getStreamConsumer()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L294 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getwebsocket": ".getWebSocket()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L291 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getwebsocketclient": ".getWebSocketClient()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L283 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_onproxyshutdown": ".onProxyShutdown()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L169 | neighbors=[BharatMCSocial]
- "socialmanager": "SocialManager" | kind=code-symbol | neighbors=[BharatCore]
- "spamentry": "SpamEntry" | kind=code-symbol | neighbors=[ModerationManager]
- "spectate_spectatemanager_spectatemanager_isspectating": ".isSpectating()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/spectate/SpectateManager.java:L77 | neighbors=[SpectateManager]
- "spectate_spectatemanager_spectatemanager_spectatemanager": ".SpectateManager()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/spectate/SpectateManager.java:L17 | neighbors=[SpectateManager]
- "spectate_spectatemanager_spectatemanager_startspectating": ".startSpectating()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/spectate/SpectateManager.java:L25 | neighbors=[SpectateManager]
- "spectatedata": "SpectateData" | kind=code-symbol | neighbors=[SpectateManager]
- "staffmanager": "StaffManager" | kind=code-symbol | neighbors=[BharatCore]
- "state": "State" | kind=code-symbol | neighbors=[EmbeddedAuthSession]
- "status_pluginstatus_pluginstatus_getonlineplayers": ".getOnlinePlayers()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/status/PluginStatus.java:L74 | neighbors=[PluginStatus]
- "status_pluginstatus_pluginstatus_getplayercount": ".getPlayerCount()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/status/PluginStatus.java:L62 | neighbors=[PluginStatus]
- "status_pluginstatus_pluginstatus_getplugintype": ".getPluginType()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/status/PluginStatus.java:L50 | neighbors=[PluginStatus]
- "status_pluginstatus_pluginstatus_getserverinfo": ".getServerInfo()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/status/PluginStatus.java:L66 | neighbors=[PluginStatus]
- "status_pluginstatus_pluginstatus_getservername": ".getServerName()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/status/PluginStatus.java:L46 | neighbors=[PluginStatus]
- "status_pluginstatus_pluginstatus_getstatus": ".getStatus()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/status/PluginStatus.java:L54 | neighbors=[PluginStatus]
- "status_pluginstatus_pluginstatus_gettimestamp": ".getTimestamp()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/status/PluginStatus.java:L70 | neighbors=[PluginStatus]
- "status_pluginstatus_pluginstatus_getuptime": ".getUptime()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/status/PluginStatus.java:L58 | neighbors=[PluginStatus]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-194.json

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
