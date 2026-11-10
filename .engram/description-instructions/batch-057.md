# Node Description Batch 58 of 120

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

- "login_bharatlogin_bharatlogin_publishimmediatedisconnect": ".publishImmediateDisconnect()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2411 | neighbors=[BharatLogin, .debug()]
- "login_bharatlogin_bharatlogin_queryashcon": ".queryAshcon()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L876 | neighbors=[BharatLogin, .fetchPremiumUUID()]
- "login_bharatlogin_bharatlogin_querymojangapi": ".queryMojangAPI()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L915 | neighbors=[BharatLogin, .fetchPremiumUUID()]
- "login_bharatlogin_bharatlogin_queryplayerdb": ".queryPlayerDB()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L957 | neighbors=[BharatLogin, .fetchPremiumUUID()]
- "login_bharatlogin_bharatlogin_reloadconfig": ".reloadConfig()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L444 | neighbors=[BharatLogin, .isDebugEnabled()]
- "login_bharatlogin_bharatlogin_setdebugmode": ".setDebugMode()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L470 | neighbors=[BharatLogin, .loadConfig()]
- "managers_inventorymanager_inventorymanager_clickonactionitem": ".clickOnActionItem()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L286 | neighbors=[InventoryManager, .clickInventory()]
- "managers_inventorymanager_inventorymanager_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L56 | neighbors=[InventoryManager, .openInventory()]
- "managers_inventorymanager_inventorymanager_setitemactions": ".setItemActions()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L141 | neighbors=[InventoryManager, .openInventory()]
- "managers_inventorymanager_inventorymanager_setkit": ".setKit()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L296 | neighbors=[InventoryManager, .openInventory()]
- "managers_inventorymanager_inventorymanager_setkitpreviewitems": ".setKitPreviewItems()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L157 | neighbors=[InventoryManager, .openInventory()]
- "managers_inventoryrequirementsmanager_inventoryrequirementsmanager_configurerequirementsitem": ".configureRequirementsItem()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryRequirementsManager.java:L28 | neighbors=[InventoryRequirementsManager, .replaceRequirementsMessageVariable()]
- "managers_inventoryrequirementsmanager_inventoryrequirementsmanager_replacerequirementsmessagevariable": ".replaceRequirementsMessageVariable()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryRequirementsManager.java:L55 | neighbors=[InventoryRequirementsManager, .configureRequirementsItem()]
- "managers_inventoryrequirementsmanager_inventoryrequirementsmanager_requirementsinventorybuy": ".requirementsInventoryBuy()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryRequirementsManager.java:L106 | neighbors=[InventoryRequirementsManager, .requirementsInventoryCancel()]
- "managers_inventoryrequirementsmanager_inventoryrequirementsmanager_requirementsinventorycancel": ".requirementsInventoryCancel()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryRequirementsManager.java:L128 | neighbors=[InventoryRequirementsManager, .requirementsInventoryBuy()]
- "managers_kitsmanager_kitsmanager_createkit": ".createKit()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitsManager.java:L68 | neighbors=[KitsManager, .getKitByName()]
- "managers_kitsmanager_kitsmanager_givefirstjoinkit": ".giveFirstJoinKit()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitsManager.java:L374 | neighbors=[KitsManager, .giveKit()]
- "managers_kitsmanager_kitsmanager_passprice": ".passPrice()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitsManager.java:L429 | neighbors=[KitsManager, .giveKit()]
- "managers_kitsmanager_kitsmanager_removekit": ".removeKit()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitsManager.java:L59 | neighbors=[KitsManager, .deleteKit()]
- "managers_messagerouter_messagerouter_createfallbackencryption": ".createFallbackEncryption()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L452 | neighbors=[MessageRouter, .routePrivateMessage()]
- "managers_messagerouter_messagerouter_isratelimited": ".isRateLimited()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L428 | neighbors=[MessageRouter, .routePrivateMessage()]
- "managers_messagesmanager_messagesmanager_getlegacycoloredmessage": ".getLegacyColoredMessage()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L102 | neighbors=[MessagesManager, .sendMessage()]
- "managers_messagesmanager_messagesmanager_sendmessage": ".sendMessage()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L88 | neighbors=[MessagesManager, .getLegacyColoredMessage()]
- "managers_migrationmanager_migrationmanager_getdisplayitem": ".getDisplayItem()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MigrationManager.java:L160 | neighbors=[MigrationManager, .migrateKits()]
- "managers_migrationmanager_migrationmanager_migratekits": ".migrateKits()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MigrationManager.java:L37 | neighbors=[MigrationManager, .getDisplayItem()]
- "managers_playercachemanager_playercachemanager_getprioritizedsuggestions": ".getPrioritizedSuggestions()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/PlayerCacheManager.java:L84 | neighbors=[PlayerCacheManager, .getSuggestions()]
- "managers_playercachemanager_playercachemanager_getsuggestions": ".getSuggestions()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/PlayerCacheManager.java:L73 | neighbors=[PlayerCacheManager, .getPrioritizedSuggestions()]
- "managers_playercachemanager_playercachemanager_playercachemanager": ".PlayerCacheManager()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/PlayerCacheManager.java:L38 | neighbors=[PlayerCacheManager, .startTask()]
- "managers_playercachemanager_playercachemanager_updatecache": ".updateCache()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/PlayerCacheManager.java:L58 | neighbors=[PlayerCacheManager, .startTask()]
- "managers_playerdatamanager_playerdatamanager_getkitcooldown": ".getKitCooldown()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L87 | neighbors=[PlayerDataManager, .getPlayerByUUID()]
- "managers_playerdatamanager_playerdatamanager_getplayeruuid": ".getPlayerUUID()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L60 | neighbors=[PlayerDataManager, .getPlayerByName()]
- "managers_playerdatamanager_playerdatamanager_iskitbought": ".isKitBought()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L130 | neighbors=[PlayerDataManager, .getPlayerByUUID()]
- "managers_playerdatamanager_playerdatamanager_iskitonetime": ".isKitOneTime()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L112 | neighbors=[PlayerDataManager, .getPlayerByUUID()]
- "managers_playerdatamanager_playerdatamanager_removeplayer": ".removePlayer()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L69 | neighbors=[PlayerDataManager, .manageLeave()]
- "managers_playerdatamanager_playerdatamanager_setkitbought": ".setKitBought()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L121 | neighbors=[PlayerDataManager, .getPlayer()]
- "managers_playerdatamanager_playerdatamanager_setkitcooldown": ".setKitCooldown()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L78 | neighbors=[PlayerDataManager, .getPlayer()]
- "managers_playerdatamanager_playerdatamanager_setkitonetime": ".setKitOneTime()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L103 | neighbors=[PlayerDataManager, .getPlayer()]
- "managers_playerdatamanager_playerdatamanager_updateplayername": ".updatePlayerName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L49 | neighbors=[PlayerDataManager, .manageJoin()]
- "managers_redismanager_redismanager_connect": ".connect()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/managers/RedisManager.java:L34 | neighbors=[RedisManager, .startSubscriber()]
- "managers_redismanager_redismanager_startsubscriber": ".startSubscriber()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/managers/RedisManager.java:L68 | neighbors=[RedisManager, .connect()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-057.json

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
