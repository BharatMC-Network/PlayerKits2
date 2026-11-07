# Node Description Batch 56 of 118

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

- "listener_combatlistener_combatlistener_ondeath": ".onDeath()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/CombatListener.java:L34 | neighbors=[CombatListener, .key()]
- "listener_guilistener_guilistener_handleconfirmclick": ".handleConfirmClick()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/listener/GuiListener.java:L108 | neighbors=[GuiListener, .onInventoryClick()]
- "listener_guilistener_guilistener_handlemainclick": ".handleMainClick()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/listener/GuiListener.java:L61 | neighbors=[GuiListener, .onInventoryClick()]
- "listeners_donationwebhooklistener_donationwebhooklistener_onservercommand": ".onServerCommand()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/listeners/DonationWebhookListener.java:L25 | neighbors=[DonationWebhookListener, .processDonationWebhook()]
- "listeners_donationwebhooklistener_donationwebhooklistener_processdonationwebhook": ".processDonationWebhook()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/listeners/DonationWebhookListener.java:L47 | neighbors=[DonationWebhookListener, .onServerCommand()]
- "listeners_playertrackinglistener_playertrackinglistener_generatesessionid": ".generateSessionId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/listeners/PlayerTrackingListener.java:L273 | neighbors=[PlayerTrackingListener, .sendPlayerUpdate()]
- "llama": "Llama" | kind=code-symbol | neighbors=[PinataManager.java, PinataManager]
- "login_bharatlogin_bharatlogin_capturetolimbo": ".captureToLimbo()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1488 | neighbors=[BharatLogin, .getLimboServerName()]
- "login_bharatlogin_bharatlogin_oncommandexecute": ".onCommandExecute()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1722 | neighbors=[BharatLogin, .isPlayerInLimbo()]
- "login_bharatlogin_bharatlogin_onprelogin": ".onPreLogin()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L513 | neighbors=[BharatLogin, .doPreLogin()]
- "login_bharatlogin_bharatlogin_onproxyping": ".onProxyPing()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1126 | neighbors=[BharatLogin, .debug()]
- "login_bharatlogin_bharatlogin_publishimmediatedisconnect": ".publishImmediateDisconnect()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2408 | neighbors=[BharatLogin, .debug()]
- "login_bharatlogin_bharatlogin_queryashcon": ".queryAshcon()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L873 | neighbors=[BharatLogin, .fetchPremiumUUID()]
- "login_bharatlogin_bharatlogin_querymojangapi": ".queryMojangAPI()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L912 | neighbors=[BharatLogin, .fetchPremiumUUID()]
- "login_bharatlogin_bharatlogin_queryplayerdb": ".queryPlayerDB()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L954 | neighbors=[BharatLogin, .fetchPremiumUUID()]
- "login_bharatlogin_bharatlogin_setdebugmode": ".setDebugMode()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L468 | neighbors=[BharatLogin, .loadConfig()]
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

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-055.json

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
