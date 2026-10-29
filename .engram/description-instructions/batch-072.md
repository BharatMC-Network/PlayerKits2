# Node Description Batch 73 of 206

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

- "arena_mapmanager_camerapath": "CameraPath" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/MapManager.java:L36 | neighbors=[MapManager.java, Location]
- "arena_mapmanager_mapmanager_deserializecinematicloc": ".deserializeCinematicLoc()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/MapManager.java:L133 | neighbors=[MapManager, .loadTemplatesFromDatabase()]
- "arena_mapmanager_mapmanager_generatearena": ".generateArena()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/MapManager.java:L201 | neighbors=[MapManager, .loadWorld()]
- "arena_mapmanager_mapmanager_loadworld": ".loadWorld()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/MapManager.java:L181 | neighbors=[MapManager, .generateArena()]
- "arena_mapmanager_mapmanager_setupslimeworld": ".setupSlimeWorld()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/MapManager.java:L155 | neighbors=[MapManager, .MapManager()]
- "arena_mapmanager_mapmanager_unloadarena": ".unloadArena()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/MapManager.java:L240 | neighbors=[MapManager, .deleteDirectory()]
- "argon2": "Argon2" | kind=code-symbol | neighbors=[AuthUtils.java, AuthUtils]
- "asyncsaver": "AsyncSaver" | kind=code-symbol | neighbors=[BharatSync.java, BharatSync]
- "authcommand": "AuthCommand" | kind=code-symbol | neighbors=[BharatLogin.java, BharatLogin]
- "backendmessagesender": "BackendMessageSender" | kind=code-symbol | neighbors=[BharatSync.java, BharatSync]
- "bharatcore_bharatcore_bharatcore_getlandsmanager": ".getLandsManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L92 | neighbors=[BharatCore, .getInstance()]
- "bharatcore_bharatcore_bharatcore_isfolia": ".isFolia()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L848 | neighbors=[BharatCore, .onDisable()]
- "bharatcore_bharatcore_bharatcore_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L516 | neighbors=[BharatCore, .isFolia()]
- "bharatcore_bharatcore_bharatcore_onload": ".onLoad()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L119 | neighbors=[BharatCore, .getInstance()]
- "bharatcore_bharatcore_bharatcore_registercommand": ".registerCommand()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L571 | neighbors=[BharatCore, .registerAllCommands()]
- "bharatcore_bharatcore_bharatcore_registermodule": ".registerModule()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L1220 | neighbors=[BharatCore, .registerAllCommands()]
- "bharatcore_bharatcore_bharatcore_verifyclassintegrity": ".verifyClassIntegrity()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L1231 | neighbors=[BharatCore, .onEnable()]
- "bharathub_deluxehubplugin_deluxehubplugin_getconfigmanager": ".getConfigManager()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/DeluxeHubPlugin.java:L286 | neighbors=[DeluxeHubPlugin, .onEnable()]
- "bharathub_deluxehubplugin_deluxehubplugin_iscompatible": ".IsCompatible()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/DeluxeHubPlugin.java:L252 | neighbors=[DeluxeHubPlugin, .onEnable()]
- "bharathub_deluxehubplugin_deluxehubplugin_oncommand": ".onCommand()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/DeluxeHubPlugin.java:L221 | neighbors=[DeluxeHubPlugin, .getCommandManager()]
- "bharathub_deluxehubplugin_deluxehubplugin_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/DeluxeHubPlugin.java:L175 | neighbors=[DeluxeHubPlugin, .reload()]
- "bharathub_deluxehubplugin_deluxehubplugin_ontabcomplete": ".onTabComplete()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/DeluxeHubPlugin.java:L246 | neighbors=[DeluxeHubPlugin, .getCommandManager()]
- "bharathub_deluxehubplugin_deluxehubplugin_printbharathubbanner": ".printBharatHubBanner()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/DeluxeHubPlugin.java:L59 | neighbors=[DeluxeHubPlugin, .onEnable()]
- "bharatloginprovider": "BharatLoginProvider" | kind=code-symbol | neighbors=[BharatLoginAPI, BharatLoginProviderImpl]
- "bharatmcsocial_encode": "encode.js" | kind=code-symbol | source=Plugins/BharatMCSocial/encode.js:L1 | neighbors=[encoded, e77f6ba Permanent backup of BharatMC V5…]
- "bharatrtp_bharatrtp_bharatrtp_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/BharatRTP.java:L38 | neighbors=[BharatRTP, .printWatermark()]
- "bharatrtp_bharatrtp_bharatrtp_printwatermark": ".printWatermark()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/BharatRTP.java:L103 | neighbors=[BharatRTP, .onEnable()]
- "bharatrtp_read_spark": "read_spark.js" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/read_spark.js:L1 | neighbors=[https, b228fc5 Sync: SEO improvements and vari…]
- "blockface": "BlockFace" | kind=code-symbol | neighbors=[ToolAbilityListener.java, ToolAbilityListener]
- "bmcorders_bmcorders_bmcorders_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/BMCOrders.java:L29 | neighbors=[BMCOrders, .setupEconomy()]
- "bmcorders_bmcorders_bmcorders_setupeconomy": ".setupEconomy()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/BMCOrders.java:L73 | neighbors=[BMCOrders, .onEnable()]
- "bossbar": "BossBar" | kind=code-symbol | neighbors=[TrackingService.java, TrackingService]
- "bounty_bmcbountyplugin_bmcbountyplugin_registercommands": ".registerCommands()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L100 | neighbors=[BmcBountyPlugin, .onEnable()]
- "bounty_bmcbountyplugin_bmcbountyplugin_registerlisteners": ".registerListeners()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L111 | neighbors=[BmcBountyPlugin, .onEnable()]
- "bounty_bmcbountyplugin_bmcbountyplugin_registerplaceholderapi": ".registerPlaceholderApi()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L117 | neighbors=[BmcBountyPlugin, .onEnable()]
- "broadcast_broadcastmanager_broadcastmanager_broadcastcachedevent": ".broadcastCachedEvent()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L242 | neighbors=[BroadcastManager, .startAutoBroadcast()]
- "broadcast_broadcastmanager_broadcastmanager_broadcastevent": ".broadcastEvent()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L211 | neighbors=[BroadcastManager, .saveEventsToFile()]
- "broadcast_broadcastmanager_broadcastmanager_cleareventcache": ".clearEventCache()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L55 | neighbors=[BroadcastManager, .saveEventsToFile()]
- "broadcast_broadcastmanager_broadcastmanager_syncevent": ".syncEvent()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L44 | neighbors=[BroadcastManager, .saveEventsToFile()]
- "bytetomessagedecoder": "ByteToMessageDecoder" | kind=code-symbol | neighbors=[MinecraftFrameDecoder.java, MinecraftFrameDecoder]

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
