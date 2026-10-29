# Node Description Batch 122 of 206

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

- "bharatrtp_bharatrtp_bharatrtp_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/BharatRTP.java:L92 | neighbors=[BharatRTP]
- "bharatrtp_old_location_util_content": "old_location_util_content.java" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/old_location_util_content.java:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…]
- "bharatrtp_read_spark_https": "https" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/read_spark.js:L1 | neighbors=[read_spark.js]
- "bmccoinflip_bmccoinflip_bmccoinflip_getapi": ".getApi()" | kind=code-symbol | source=Plugins/BMCCoinFlip/src/main/java/com/sryel/bmccoinflip/BMCCoinFlip.java:L120 | neighbors=[BMCCoinFlip]
- "bmccoinflip_bmccoinflip_bmccoinflip_getdatabaserepository": ".getDatabaseRepository()" | kind=code-symbol | source=Plugins/BMCCoinFlip/src/main/java/com/sryel/bmccoinflip/BMCCoinFlip.java:L23 | neighbors=[BMCCoinFlip]
- "bmccoinflip_bmccoinflip_bmccoinflip_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/BMCCoinFlip/src/main/java/com/sryel/bmccoinflip/BMCCoinFlip.java:L105 | neighbors=[BMCCoinFlip]
- "bmccoinflip_bmccoinflip_bmccoinflip_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/BMCCoinFlip/src/main/java/com/sryel/bmccoinflip/BMCCoinFlip.java:L27 | neighbors=[BMCCoinFlip]
- "bmccoinflip_bmccoinflip_bmccoinflip_reloadcoinflip": ".reloadCoinFlip()" | kind=code-symbol | source=Plugins/BMCCoinFlip/src/main/java/com/sryel/bmccoinflip/BMCCoinFlip.java:L112 | neighbors=[BMCCoinFlip]
- "bmcorders_bmcorders_bmcorders_getconfigmanager": ".getConfigManager()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/BMCOrders.java:L84 | neighbors=[BMCOrders]
- "bmcorders_bmcorders_bmcorders_getdatabase": ".getDatabase()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/BMCOrders.java:L88 | neighbors=[BMCOrders]
- "bmcorders_bmcorders_bmcorders_geteconomy": ".getEconomy()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/BMCOrders.java:L83 | neighbors=[BMCOrders]
- "bmcorders_bmcorders_bmcorders_getguimanager": ".getGuiManager()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/BMCOrders.java:L87 | neighbors=[BMCOrders]
- "bmcorders_bmcorders_bmcorders_getinstance": ".getInstance()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/BMCOrders.java:L82 | neighbors=[BMCOrders]
- "bmcorders_bmcorders_bmcorders_getlangmanager": ".getLangManager()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/BMCOrders.java:L85 | neighbors=[BMCOrders]
- "bmcorders_bmcorders_bmcorders_getorderlogger": ".getOrderLogger()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/BMCOrders.java:L89 | neighbors=[BMCOrders]
- "bmcorders_bmcorders_bmcorders_getordermanager": ".getOrderManager()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/BMCOrders.java:L86 | neighbors=[BMCOrders]
- "bmcorders_bmcorders_bmcorders_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/BMCOrders.java:L67 | neighbors=[BMCOrders]
- "bmctools_bmctoolsplugin_bmctoolsplugin_getexpirationtracker": ".getExpirationTracker()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/BMCToolsPlugin.java:L47 | neighbors=[BMCToolsPlugin]
- "bmctools_bmctoolsplugin_bmctoolsplugin_getitemservice": ".getItemService()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/BMCToolsPlugin.java:L43 | neighbors=[BMCToolsPlugin]
- "bmctools_bmctoolsplugin_bmctoolsplugin_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/BMCToolsPlugin.java:L36 | neighbors=[BMCToolsPlugin]
- "bmctools_bmctoolsplugin_bmctoolsplugin_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/BMCToolsPlugin.java:L16 | neighbors=[BMCToolsPlugin]
- "bounty_bmcbountyplugin_bmcbountyplugin_bountyservice": ".bountyService()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L141 | neighbors=[BmcBountyPlugin]
- "bounty_bmcbountyplugin_bmcbountyplugin_configs": ".configs()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L129 | neighbors=[BmcBountyPlugin]
- "bounty_bmcbountyplugin_bmcbountyplugin_database": ".database()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L133 | neighbors=[BmcBountyPlugin]
- "bounty_bmcbountyplugin_bmcbountyplugin_databaseexecutor": ".databaseExecutor()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L137 | neighbors=[BmcBountyPlugin]
- "bounty_bmcbountyplugin_bmcbountyplugin_economy": ".economy()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L149 | neighbors=[BmcBountyPlugin]
- "bounty_bmcbountyplugin_bmcbountyplugin_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L77 | neighbors=[BmcBountyPlugin]
- "bounty_bmcbountyplugin_bmcbountyplugin_reloadall": ".reloadAll()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L94 | neighbors=[BmcBountyPlugin]
- "bounty_bmcbountyplugin_bmcbountyplugin_trackingservice": ".trackingService()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L145 | neighbors=[BmcBountyPlugin]
- "bountyentry": "BountyEntry" | kind=code-symbol | neighbors=[BountyManager]
- "bountymanager": "BountyManager" | kind=code-symbol | neighbors=[BharatPVP]
- "broadcast_broadcastmanager_broadcastmanager_getactiveevents": ".getActiveEvents()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L60 | neighbors=[BroadcastManager]
- "broadcast_broadcastmanager_broadcastmanager_loadeventsfromfile": ".loadEventsFromFile()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L82 | neighbors=[BroadcastManager]
- "broadcast_broadcastmanager_broadcastmanager_sendeventtoplayer": ".sendEventToPlayer()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L261 | neighbors=[BroadcastManager]
- "broadcast_broadcastmanager_broadcastmanager_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L110 | neighbors=[BroadcastManager]
- "broadcast_broadcastmanager_cachedevent_cachedevent": ".CachedEvent()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L38 | neighbors=[CachedEvent]
- "broadcastmanager": "BroadcastManager" | kind=code-symbol | neighbors=[BharatSync]
- "bungeechannellistener": "BungeeChannelListener" | kind=code-symbol | neighbors=[BharatCore]
- "cache_placeholdercache_cacheentry_cacheentry": ".CacheEntry()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/cache/PlaceholderCache.java:L104 | neighbors=[CacheEntry]
- "cache_placeholdercache_placeholdercache_clear": ".clear()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/cache/PlaceholderCache.java:L72 | neighbors=[PlaceholderCache]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-121.json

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
