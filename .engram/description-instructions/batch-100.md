# Node Description Batch 101 of 206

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

- "manager_worldmanager_worldmanager_worldmanager": ".WorldManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WorldManager.java:L30 | neighbors=[WorldManager, .load()]
- "managers_cachemanager_cachemanager_cachemanager": ".CacheManager()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/CacheManager.java:L33 | neighbors=[CacheManager, .startCaching()]
- "managers_cachemanager_cachemanager_startcaching": ".startCaching()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/CacheManager.java:L38 | neighbors=[CacheManager, .CacheManager()]
- "managers_configmanager_configmanager_configmanager": ".ConfigManager()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/ConfigManager.java:L15 | neighbors=[ConfigManager, .loadConfigs()]
- "managers_configmanager_configmanager_loadconfigs": ".loadConfigs()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/ConfigManager.java:L20 | neighbors=[ConfigManager, .ConfigManager()]
- "managers_cooldownmanager_cooldownmanager_getplayercooldown": ".getPlayerCooldown()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/CooldownManager.java:L40 | neighbors=[CooldownManager, .setCooldown()]
- "managers_cooldownmanager_cooldownmanager_getremainingcooldown": ".getRemainingCooldown()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/CooldownManager.java:L35 | neighbors=[CooldownManager, .isOnCooldown()]
- "managers_cooldownmanager_cooldownmanager_isoncooldown": ".isOnCooldown()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/CooldownManager.java:L26 | neighbors=[CooldownManager, .getRemainingCooldown()]
- "managers_cooldownmanager_cooldownmanager_setcooldown": ".setCooldown()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/CooldownManager.java:L19 | neighbors=[CooldownManager, .getPlayerCooldown()]
- "managers_inventorymanager_inventorymanager_clickonactionitem": ".clickOnActionItem()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L286 | neighbors=[InventoryManager, .clickInventory()]
- "managers_inventorymanager_inventorymanager_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L56 | neighbors=[InventoryManager, .openInventory()]
- "managers_inventorymanager_inventorymanager_setitemactions": ".setItemActions()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L141 | neighbors=[InventoryManager, .openInventory()]
- "managers_inventorymanager_inventorymanager_setkit": ".setKit()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L296 | neighbors=[InventoryManager, .openInventory()]
- "managers_inventorymanager_inventorymanager_setkitpreviewitems": ".setKitPreviewItems()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L157 | neighbors=[InventoryManager, .openInventory()]
- "managers_inventoryrequirementsmanager_inventoryrequirementsmanager_configurerequirementsitem": ".configureRequirementsItem()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryRequirementsManager.java:L28 | neighbors=[InventoryRequirementsManager, .replaceRequirementsMessageVariable()]
- "managers_inventoryrequirementsmanager_inventoryrequirementsmanager_replacerequirementsmessagevariable": ".replaceRequirementsMessageVariable()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryRequirementsManager.java:L55 | neighbors=[InventoryRequirementsManager, .configureRequirementsItem()]
- "managers_inventoryrequirementsmanager_inventoryrequirementsmanager_requirementsinventorybuy": ".requirementsInventoryBuy()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryRequirementsManager.java:L106 | neighbors=[InventoryRequirementsManager, .requirementsInventoryCancel()]
- "managers_inventoryrequirementsmanager_inventoryrequirementsmanager_requirementsinventorycancel": ".requirementsInventoryCancel()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryRequirementsManager.java:L128 | neighbors=[InventoryRequirementsManager, .requirementsInventoryBuy()]
- "managers_kitsmanager_kitsmanager_createkit": ".createKit()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/KitsManager.java:L68 | neighbors=[KitsManager, .getKitByName()]
- "managers_kitsmanager_kitsmanager_givefirstjoinkit": ".giveFirstJoinKit()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/KitsManager.java:L374 | neighbors=[KitsManager, .giveKit()]
- "managers_kitsmanager_kitsmanager_passprice": ".passPrice()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/KitsManager.java:L429 | neighbors=[KitsManager, .giveKit()]
- "managers_kitsmanager_kitsmanager_removekit": ".removeKit()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/KitsManager.java:L59 | neighbors=[KitsManager, .deleteKit()]
- "managers_matchmakingmanager_matchmakingmanager_getqueuepositioninzone": ".getQueuePositionInZone()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/MatchmakingManager.java:L76 | neighbors=[MatchmakingManager, .joinQueue()]
- "managers_matchmakingmanager_matchmakingmanager_isinqueue": ".isInQueue()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/MatchmakingManager.java:L61 | neighbors=[MatchmakingManager, .joinQueue()]
- "managers_matchmakingmanager_matchmakingmanager_matchmakingmanager": ".MatchmakingManager()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/MatchmakingManager.java:L27 | neighbors=[MatchmakingManager, .startMatcher()]
- "managers_matchmakingmanager_matchmakingmanager_startmatcher": ".startMatcher()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/MatchmakingManager.java:L92 | neighbors=[MatchmakingManager, .MatchmakingManager()]
- "managers_messagerouter_messagerouter_createfallbackencryption": ".createFallbackEncryption()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L339 | neighbors=[MessageRouter, .routePrivateMessage()]
- "managers_messagerouter_messagerouter_isratelimited": ".isRateLimited()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L315 | neighbors=[MessageRouter, .routePrivateMessage()]
- "managers_messagesmanager_messagesmanager_getlegacycoloredmessage": ".getLegacyColoredMessage()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L102 | neighbors=[MessagesManager, .sendMessage()]
- "managers_messagesmanager_messagesmanager_sendmessage": ".sendMessage()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L88 | neighbors=[MessagesManager, .getLegacyColoredMessage()]
- "managers_migrationmanager_migrationmanager_getdisplayitem": ".getDisplayItem()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/MigrationManager.java:L160 | neighbors=[MigrationManager, .migrateKits()]
- "managers_migrationmanager_migrationmanager_migratekits": ".migrateKits()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/MigrationManager.java:L37 | neighbors=[MigrationManager, .getDisplayItem()]
- "managers_playercachemanager_playercachemanager_playercachemanager": ".PlayerCacheManager()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/PlayerCacheManager.java:L28 | neighbors=[PlayerCacheManager, .startTask()]
- "managers_playercachemanager_playercachemanager_updatecache": ".updateCache()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/PlayerCacheManager.java:L48 | neighbors=[PlayerCacheManager, .startTask()]
- "managers_playerdatamanager_playerdatamanager_getkitcooldown": ".getKitCooldown()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L87 | neighbors=[PlayerDataManager, .getPlayerByUUID()]
- "managers_playerdatamanager_playerdatamanager_getplayeruuid": ".getPlayerUUID()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L60 | neighbors=[PlayerDataManager, .getPlayerByName()]
- "managers_playerdatamanager_playerdatamanager_iskitbought": ".isKitBought()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L130 | neighbors=[PlayerDataManager, .getPlayerByUUID()]
- "managers_playerdatamanager_playerdatamanager_iskitonetime": ".isKitOneTime()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L112 | neighbors=[PlayerDataManager, .getPlayerByUUID()]
- "managers_playerdatamanager_playerdatamanager_removeplayer": ".removePlayer()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L69 | neighbors=[PlayerDataManager, .manageLeave()]
- "managers_playerdatamanager_playerdatamanager_setkitbought": ".setKitBought()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L121 | neighbors=[PlayerDataManager, .getPlayer()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-100.json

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
