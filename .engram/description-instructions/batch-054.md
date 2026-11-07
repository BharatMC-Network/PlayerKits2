# Node Description Batch 55 of 118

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

- "jobs_commandjobmanager_commandjobmanager_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1189 | neighbors=[CommandJobManager, .getJob()]
- "jobs_commandjobmanager_offlineplayerjob_getqueuedtime": ".getQueuedTime()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1026 | neighbors=[.cleanupOldOfflineJobs(), OfflinePlayerJob]
- "jobs_commandjobmanager_offlineplayerjob_incrementretry": ".incrementRetry()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1028 | neighbors=[.onPlayerJoin(), OfflinePlayerJob]
- "jobs_commandjobmanager_playerdata": "PlayerData" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L921 | neighbors=[CommandJobManager.java, .PlayerData()]
- "kitintegrationmanager": "KitIntegrationManager" | kind=code-symbol | neighbors=[BharatSync.java, BharatSync]
- "kitsconfigmanager": "KitsConfigManager" | kind=code-symbol | neighbors=[ConfigsManager, MigrationManager.java]
- "lang_langmanager_langmanager_exportresource": ".exportResource()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L167 | neighbors=[LangManager, .load()]
- "lang_langmanager_langmanager_flatten": ".flatten()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L151 | neighbors=[LangManager, .load()]
- "lang_langmanager_langmanager_get": ".get()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L101 | neighbors=[LangManager, .leg()]
- "lang_langmanager_langmanager_langmanager": ".LangManager()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L38 | neighbors=[LangManager, .resolveLang()]
- "lang_langmanager_langmanager_raw": ".raw()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L111 | neighbors=[LangManager, .leg()]
- "lang_langmanager_langmanager_reload": ".reload()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L83 | neighbors=[LangManager, .load()]
- "langmanager": "LangManager" | kind=code-symbol | neighbors=[BharatMCSocial.java, BharatMCSocial]
- "listener_combatlistener_combatlistener_asplayer": ".asPlayer()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/CombatListener.java:L59 | neighbors=[CombatListener, .onDamage()]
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

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-054.json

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
