# Node Description Batch 99 of 206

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

- "manager_profilemanager_profilemanager_saveallsync": ".saveAllSync()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ProfileManager.java:L225 | neighbors=[ProfileManager, .getInsertSql()]
- "manager_profilemanager_profilemanager_saveprofile": ".saveProfile()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ProfileManager.java:L142 | neighbors=[ProfileManager, .saveProfileSync()]
- "manager_profilemanager_profilemanager_unloadprofile": ".unloadProfile()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ProfileManager.java:L299 | neighbors=[ProfileManager, .saveProfileSync()]
- "manager_redismanager_redismanager_handlebroadcastlocally": ".handleBroadcastLocally()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/RedisManager.java:L330 | neighbors=[RedisManager, .handleMessage()]
- "manager_redismanager_redismanager_handleglobalbroadcastmessage": ".handleGlobalBroadcastMessage()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/RedisManager.java:L373 | neighbors=[RedisManager, .get()]
- "manager_redismanager_redismanager_handlemessage": ".handleMessage()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/RedisManager.java:L131 | neighbors=[RedisManager, .handleBroadcastLocally()]
- "manager_redismanager_redismanager_handlepersonalmessage": ".handlePersonalMessage()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/RedisManager.java:L456 | neighbors=[RedisManager, .get()]
- "manager_redismanager_redismanager_isenabled": ".isEnabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/RedisManager.java:L551 | neighbors=[RedisManager, .setupRedis()]
- "manager_redismanager_redismanager_publisheventsyncrequest": ".publishEventSyncRequest()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/RedisManager.java:L506 | neighbors=[RedisManager, .setupRedis()]
- "manager_redismanager_redismanager_publishraw": ".publishRaw()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/RedisManager.java:L318 | neighbors=[RedisManager, .handleLoginEvent()]
- "manager_redismanager_redismanager_redismanager": ".RedisManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/RedisManager.java:L17 | neighbors=[RedisManager, .setupRedis()]
- "manager_redismanager_redismanager_validatesession": ".validateSession()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/RedisManager.java:L524 | neighbors=[RedisManager, .get()]
- "manager_reportmanager_reportmanager_handlehelpop": ".handleHelpOp()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ReportManager.java:L79 | neighbors=[ReportManager, .sendToDiscord()]
- "manager_reportmanager_reportmanager_handlereport": ".handleReport()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ReportManager.java:L30 | neighbors=[ReportManager, .sendToDiscord()]
- "manager_shardshopmanager_shardshopmanager_loadshopdata": ".loadShopData()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ShardShopManager.java:L26 | neighbors=[ShardShopManager, .ShardShopManager()]
- "manager_shardshopmanager_shardshopmanager_openshop": ".openShop()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ShardShopManager.java:L51 | neighbors=[ShardShopManager, .getDisplayItem()]
- "manager_shardshopmanager_shardshopmanager_shardshopmanager": ".ShardShopManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ShardShopManager.java:L21 | neighbors=[ShardShopManager, .loadShopData()]
- "manager_shardshopmanager_shopitem_getdisplayitem": ".getDisplayItem()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ShardShopManager.java:L102 | neighbors=[.openShop(), ShopItem]
- "manager_shardsmanager_shardsmanager_addshards": ".addShards()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ShardsManager.java:L37 | neighbors=[ShardsManager, .updateShardsInDb()]
- "manager_shardsmanager_shardsmanager_hasshards": ".hasShards()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ShardsManager.java:L67 | neighbors=[ShardsManager, .getShards()]
- "manager_shardsmanager_shardsmanager_setshards": ".setShards()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ShardsManager.java:L58 | neighbors=[ShardsManager, .setShardsInDb()]
- "manager_shardsmanager_shardsmanager_setshardsindb": ".setShardsInDb()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ShardsManager.java:L103 | neighbors=[ShardsManager, .setShards()]
- "manager_socialmanager_socialmanager_deleteignorefromdb": ".deleteIgnoreFromDb()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SocialManager.java:L102 | neighbors=[SocialManager, .toggleIgnore()]
- "manager_socialmanager_socialmanager_saveignoretodb": ".saveIgnoreToDb()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SocialManager.java:L89 | neighbors=[SocialManager, .toggleIgnore()]
- "manager_spectatemanager_spectatemanager_loadsavedspectators": ".loadSavedSpectators()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SpectateManager.java:L45 | neighbors=[SpectateManager, .SpectateManager()]
- "manager_spectatemanager_spectatemanager_ongamemodechange": ".onGameModeChange()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SpectateManager.java:L97 | neighbors=[SpectateManager, .isSpectating()]
- "manager_spectatemanager_spectatemanager_onjoin": ".onJoin()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SpectateManager.java:L76 | neighbors=[SpectateManager, .isSpectating()]
- "manager_spectatemanager_spectatemanager_onworldchange": ".onWorldChange()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SpectateManager.java:L86 | neighbors=[SpectateManager, .isSpectating()]
- "manager_spectatemanager_spectatemanager_spectatemanager": ".SpectateManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SpectateManager.java:L31 | neighbors=[SpectateManager, .loadSavedSpectators()]
- "manager_staffmanager_staffmanager_hasautovanishdisabled": ".hasAutoVanishDisabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/StaffManager.java:L102 | neighbors=[StaffManager, .handleJoin()]
- "manager_staffmanager_staffmanager_isvanished": ".isVanished()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/StaffManager.java:L214 | neighbors=[StaffManager, .toggleVanish()]
- "manager_staffmanager_staffmanager_loaddata": ".loadData()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/StaffManager.java:L43 | neighbors=[StaffManager, .StaffManager()]
- "manager_staffmanager_staffmanager_setautovanishpreference": ".setAutoVanishPreference()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/StaffManager.java:L108 | neighbors=[StaffManager, .toggleAutoVanishPreference()]
- "manager_staffmanager_staffmanager_startvanishtask": ".startVanishTask()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/StaffManager.java:L31 | neighbors=[StaffManager, .StaffManager()]
- "manager_storecommandmanager_storecommandmanager_handlecommandpayload": ".handleCommandPayload()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/StoreCommandManager.java:L31 | neighbors=[StoreCommandManager, .sendResult()]
- "manager_storecommandmanager_storecommandmanager_sendresult": ".sendResult()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/StoreCommandManager.java:L216 | neighbors=[StoreCommandManager, .handleCommandPayload()]
- "manager_tagsmanager_tagsmanager_discoverpermissions": ".discoverPermissions()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TagsManager.java:L48 | neighbors=[TagsManager, .TagsManager()]
- "manager_tagsmanager_tagsmanager_tagsmanager": ".TagsManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TagsManager.java:L23 | neighbors=[TagsManager, .discoverPermissions()]
- "manager_teammanager_teammanager_areallied": ".areAllied()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L630 | neighbors=[TeamManager, .getTeam()]
- "manager_teammanager_teammanager_calculateteamscore": ".calculateTeamScore()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L492 | neighbors=[TeamManager, .getTopTeams()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-098.json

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
