# Node Description Batch 48 of 206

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

- "manager_configmanager_configmanager_loadshardshopmenuconfig": ".loadShardShopMenuConfig()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ConfigManager.java:L241 | neighbors=[ConfigManager, .ConfigManager(), .autoMerge(), .reload()]
- "manager_configmanager_configmanager_loadtagsmenuconfig": ".loadTagsMenuConfig()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ConfigManager.java:L166 | neighbors=[ConfigManager, .ConfigManager(), .autoMerge(), .reload()]
- "manager_configmanager_configmanager_loadteamlevelsconfig": ".loadTeamLevelsConfig()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ConfigManager.java:L271 | neighbors=[ConfigManager, .ConfigManager(), .autoMerge(), .reload()]
- "manager_configmanager_configmanager_loadtpamenuconfig": ".loadTpaMenuConfig()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ConfigManager.java:L147 | neighbors=[ConfigManager, .ConfigManager(), .autoMerge(), .reload()]
- "manager_configmanager_configmanager_loadwarpsmenuconfig": ".loadWarpsMenuConfig()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ConfigManager.java:L178 | neighbors=[ConfigManager, .ConfigManager(), .autoMerge(), .reload()]
- "manager_databasemanager_databasemanager_createtables": ".createTables()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/DatabaseManager.java:L140 | neighbors=[DatabaseManager, .executeAlter(), .getConnection(), .initializeStorage()]
- "manager_databasemanager_databasemanager_initializestorage": ".initializeStorage()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/DatabaseManager.java:L64 | neighbors=[DatabaseManager, .DatabaseManager(), .createTables(), .setupSql()]
- "manager_economymanager_economymanager_logtransaction": ".logTransaction()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/EconomyManager.java:L138 | neighbors=[EconomyManager, .deposit(), .reverseLastTransactions(), .withdraw()]
- "manager_flymanager_flymanager_buildflyactionbar": ".buildFlyActionBar()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L232 | neighbors=[FlyManager, .formatTime(), .getPermissionDailyLimit(), .startTasks()]
- "manager_flymanager_flymanager_cancelcountdown": ".cancelCountdown()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L427 | neighbors=[FlyManager, .actionBar(), .checkFly(), .onQuit()]
- "manager_flymanager_flymanager_canflyat": ".canFlyAt()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L454 | neighbors=[FlyManager, .checkFly(), .onMove(), .toggleFly()]
- "manager_flymanager_flymanager_isincombat": ".isInCombat()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L477 | neighbors=[FlyManager, .checkFly(), .startTasks(), .toggleFly()]
- "manager_flymanager_flymanager_performdailyreset": ".performDailyReset()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L290 | neighbors=[FlyManager, .getPermissionDailyLimit(), .resetAll(), .scheduleDailyReset()]
- "manager_freezemanager_freezemanager_setfrozen": ".setFrozen()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FreezeManager.java:L44 | neighbors=[FreezeManager, .sendFreezeAlert(), .teleportToSafeGround(), .toggleFreeze()]
- "manager_glowmanager_glowmanager_disableglow": ".disableGlow()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GlowManager.java:L91 | neighbors=[GlowManager, .removeMirrorTeam(), .updateTabGlow(), .stopGlow()]
- "manager_glowmanager_glowmanager_removemirrorteam": ".removeMirrorTeam()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GlowManager.java:L169 | neighbors=[GlowManager, .disableGlow(), .GlowManager(), .handleQuit()]
- "manager_glowmanager_glowmanager_updatetabglow": ".updateTabGlow()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GlowManager.java:L208 | neighbors=[GlowManager, .disableGlow(), .enableGlow(), .GlowManager()]
- "manager_godmanager_godmanager_starttimer": ".startTimer()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GodManager.java:L35 | neighbors=[GodManager, .GodManager(), .disableGodMode(), .formatTime()]
- "manager_godmanager_godmanager_togglegodmode": ".toggleGodMode()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GodManager.java:L104 | neighbors=[GodManager, .disableGodMode(), .enableGodMode(), .isGod()]
- "manager_jailmanager_jail": "Jail" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/JailManager.java:L420 | neighbors=[JailManager.java, Location, .contains(), .Jail()]
- "manager_jailmanager_jailmanager_jailmanager": ".JailManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/JailManager.java:L31 | neighbors=[JailManager, .loadJailedPlayers(), .loadJails(), .startJailTicker()]
- "manager_jailmanager_jailmanager_startjailticker": ".startJailTicker()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/JailManager.java:L324 | neighbors=[JailManager, .JailManager(), .sendActionbar(), .unjailPlayer()]
- "manager_jailmanager_jailmanager_unjailplayer": ".unjailPlayer()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/JailManager.java:L221 | neighbors=[JailManager, .reduceTime(), .startJailTicker(), .restoreInventory()]
- "manager_keyallmanager_keyallmanager_getchasingtarget": ".getChasingTarget()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L618 | neighbors=[KeyallManager, .getValidPlayerCount(), .isTierOnCooldown(), .getNextAvailableTarget()]
- "manager_keyallmanager_keyallmanager_loadconfig": ".loadConfig()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L71 | neighbors=[KeyallManager, .KeyallManager(), .parseSound(), .startPeriodicTask()]
- "manager_keyallmanager_keyallmanager_starttimedkeyalllogic": ".startTimedKeyallLogic()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L203 | neighbors=[KeyallManager, .startPeriodicTask(), .runTimedCountdown(), .triggerTimedKeyall()]
- "manager_keyallmanager_tierprogress": "TierProgress" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L763 | neighbors=[KeyallManager.java, .isTimerExpired(), .setState(), TierState]
- "manager_moderationmanager_moderationmanager_handlespam": ".handleSpam()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ModerationManager.java:L108 | neighbors=[ModerationManager, .getSimilarity(), .normalize(), .notifyStaff()]
- "manager_moderationmanager_moderationmanager_handleswear": ".handleSwear()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ModerationManager.java:L211 | neighbors=[ModerationManager, .getOrCreateSwearPattern(), .isWhitelisted(), .notifyStaffSimple()]
- "manager_moderationmanager_moderationmanager_notifystaff": ".notifyStaff()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ModerationManager.java:L312 | neighbors=[ModerationManager, .handleCaps(), .handleFlood(), .handleSpam()]
- "manager_nickmanager_nickmanager_setnick": ".setNick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/NickManager.java:L161 | neighbors=[NickManager, .applyNickOnJoin(), .nick(), .refreshPlayer()]
- "manager_orderlogger": "OrderLogger.java" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/OrderLogger.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BMCOrders, OrderLogger, SimpleDateFormat]
- "manager_ordermanager_deliveryresult": "DeliveryResult" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/OrderManager.java:L458 | neighbors=[OrderManager.java, .DeliveryResult(), .isError(), .isSuccess()]
- "manager_ordermanager_ordermanager_deliver": ".deliver()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/OrderManager.java:L158 | neighbors=[OrderManager, .countMatchingItems(), .formatItemName(), .removeItems()]
- "manager_ordermanager_ordermanager_formatitemname": ".formatItemName()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/OrderManager.java:L443 | neighbors=[OrderManager, .claimItems(), .createOrder(), .deliver()]
- "manager_redismanager_redismanager_setupredis": ".setupRedis()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/RedisManager.java:L26 | neighbors=[RedisManager, .RedisManager(), .isEnabled(), .publishEventSyncRequest()]
- "manager_shardshopmanager_shopitem": "ShopItem" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ShardShopManager.java:L87 | neighbors=[ShardShopManager.java, .getDisplayItem(), .ShopItem(), Material]
- "manager_spectatemanager_spectatedata_isflying": ".isFlying()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SpectateManager.java:L237 | neighbors=[SpectateData, .saveToDisk(), .startSpectating(), .stopSpectating()]
- "manager_spectatemanager_spectatemanager_startspectating": ".startSpectating()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SpectateManager.java:L148 | neighbors=[SpectateManager, .isFlying(), .saveToDisk(), .toggleSpectate()]
- "manager_spectatemanager_spectatemanager_togglespectate": ".toggleSpectate()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SpectateManager.java:L123 | neighbors=[SpectateManager, .isSpectating(), .startSpectating(), .stopSpectating()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-047.json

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
