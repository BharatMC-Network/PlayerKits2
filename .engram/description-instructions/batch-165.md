# Node Description Batch 166 of 206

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

- "manager_ordermanager_ordermanager_ordermanager": ".OrderManager()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/OrderManager.java:L26 | neighbors=[OrderManager]
- "manager_perkcooldownmanager_perkcooldownmanager_clearplayer": ".clearPlayer()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/PerkCooldownManager.java:L134 | neighbors=[PerkCooldownManager]
- "manager_perkcooldownmanager_perkcooldownmanager_perkcooldownmanager": ".PerkCooldownManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/PerkCooldownManager.java:L43 | neighbors=[PerkCooldownManager]
- "manager_perkcooldownmanager_perkcooldownmanager_resetcooldown": ".resetCooldown()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/PerkCooldownManager.java:L124 | neighbors=[PerkCooldownManager]
- "manager_policemanager_policemanager_policemanager": ".PoliceManager()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/PoliceManager.java:L26 | neighbors=[PoliceManager]
- "manager_profilemanager_profilemanager_saveall": ".saveAll()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ProfileManager.java:L201 | neighbors=[ProfileManager]
- "manager_pvpstate": "PvPState.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/PvPState.java:L1 | neighbors=[c8cd2a2 feat: shortlink redirection sys…]
- "manager_redismanager_redismanager_getjedispool": ".getJedisPool()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/RedisManager.java:L547 | neighbors=[RedisManager]
- "manager_redismanager_redismanager_publishmessage": ".publishMessage()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/RedisManager.java:L306 | neighbors=[RedisManager]
- "manager_redismanager_redismanager_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/RedisManager.java:L572 | neighbors=[RedisManager]
- "manager_reportmanager_reportdata_getreason": ".getReason()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ReportManager.java:L200 | neighbors=[ReportData]
- "manager_reportmanager_reportdata_getreporter": ".getReporter()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ReportManager.java:L198 | neighbors=[ReportData]
- "manager_reportmanager_reportdata_gettarget": ".getTarget()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ReportManager.java:L199 | neighbors=[ReportData]
- "manager_reportmanager_reportdata_gettimestamp": ".getTimestamp()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ReportManager.java:L201 | neighbors=[ReportData]
- "manager_reportmanager_reportdata_reportdata": ".ReportData()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ReportManager.java:L191 | neighbors=[ReportData]
- "manager_reportmanager_reportmanager_clearhistory": ".clearHistory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ReportManager.java:L121 | neighbors=[ReportManager]
- "manager_reportmanager_reportmanager_getreporthistory": ".getReportHistory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ReportManager.java:L117 | neighbors=[ReportManager]
- "manager_reportmanager_reportmanager_handlequit": ".handleQuit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ReportManager.java:L203 | neighbors=[ReportManager]
- "manager_reportmanager_reportmanager_reportmanager": ".ReportManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ReportManager.java:L26 | neighbors=[ReportManager]
- "manager_shardshopmanager_shardshopmanager_getshopitems": ".getShopItems()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ShardShopManager.java:L47 | neighbors=[ShardShopManager]
- "manager_shardshopmanager_shardshopmanager_handlepurchase": ".handlePurchase()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ShardShopManager.java:L65 | neighbors=[ShardShopManager]
- "manager_shardshopmanager_shopitem_shopitem": ".ShopItem()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ShardShopManager.java:L94 | neighbors=[ShopItem]
- "manager_shardsmanager_shardsmanager_format": ".format()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ShardsManager.java:L118 | neighbors=[ShardsManager]
- "manager_shardsmanager_shardsmanager_shardsmanager": ".ShardsManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ShardsManager.java:L17 | neighbors=[ShardsManager]
- "manager_socialmanager_socialmanager_clearmail": ".clearMail()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SocialManager.java:L153 | neighbors=[SocialManager]
- "manager_socialmanager_socialmanager_getignorelist": ".getIgnoreList()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SocialManager.java:L51 | neighbors=[SocialManager]
- "manager_socialmanager_socialmanager_getmailasync": ".getMailAsync()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SocialManager.java:L131 | neighbors=[SocialManager]
- "manager_socialmanager_socialmanager_getreplytarget": ".getReplyTarget()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SocialManager.java:L30 | neighbors=[SocialManager]
- "manager_socialmanager_socialmanager_hassocialspy": ".hasSocialSpy()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SocialManager.java:L41 | neighbors=[SocialManager]
- "manager_socialmanager_socialmanager_isignored": ".isIgnored()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SocialManager.java:L46 | neighbors=[SocialManager]
- "manager_socialmanager_socialmanager_loadignores": ".loadIgnores()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SocialManager.java:L70 | neighbors=[SocialManager]
- "manager_socialmanager_socialmanager_removeplayer": ".removePlayer()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SocialManager.java:L165 | neighbors=[SocialManager]
- "manager_socialmanager_socialmanager_sendmail": ".sendMail()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SocialManager.java:L117 | neighbors=[SocialManager]
- "manager_socialmanager_socialmanager_setreplytarget": ".setReplyTarget()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SocialManager.java:L26 | neighbors=[SocialManager]
- "manager_socialmanager_socialmanager_socialmanager": ".SocialManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SocialManager.java:L22 | neighbors=[SocialManager]
- "manager_socialmanager_socialmanager_togglesocialspy": ".toggleSocialSpy()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SocialManager.java:L34 | neighbors=[SocialManager]
- "manager_spectatemanager_spectatedata_spectatedata": ".SpectateData()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SpectateManager.java:L227 | neighbors=[SpectateData]
- "manager_staffmanager_staffmanager_savedatasync": ".saveDataSync()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/StaffManager.java:L79 | neighbors=[StaffManager]
- "manager_storecommandmanager_storecommandmanager_storecommandmanager": ".StoreCommandManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/StoreCommandManager.java:L23 | neighbors=[StoreCommandManager]
- "manager_tagsmanager_tagsmanager_equip": ".equip()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TagsManager.java:L29 | neighbors=[TagsManager]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-165.json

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
