# Node Description Batch 47 of 206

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

- "listeners_chatlistener_chatlistener_applymentions": ".applyMentions()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/ChatListener.java:L302 | neighbors=[ChatListener, .getChatColor(), .onAsyncChat(), getChatColor()]
- "listeners_diagnosticdisconnectlistener": "DiagnosticDisconnectListener.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/listeners/DiagnosticDisconnectListener.java:L1 | neighbors=[404265d feat(diagnostics): add Diagnost…, 8020bf4 feat(core): implement vanish pr…, BharatLogin, DiagnosticDisconnectListener]
- "listeners_joinleavelistener_joinleavelistener_getgroupmessage": ".getGroupMessage()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/JoinLeaveListener.java:L485 | neighbors=[JoinLeaveListener, .checkPlayerPermissionOrGroup(), .onJoin(), .onQuit()]
- "listeners_joinleavelistener_joinleavelistener_onjoin": ".onJoin()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/JoinLeaveListener.java:L53 | neighbors=[JoinLeaveListener, .getGroupMessage(), .sendHeadWelcome(), .updateTabName()]
- "listeners_nicklistener": "NickListener.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/NickListener.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatCore, Listener, NickListener]
- "listeners_otherlistener": "OtherListener.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/listeners/OtherListener.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Listener, OtherListener, Player]
- "listeners_pearlpedalhandler_pearlpedalhandler_ondrop": ".onDrop()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L189 | neighbors=[PearlPedalHandler, .isLocked(), .isPearlPedal(), .syncInventory()]
- "listeners_pearlpedalhandler_pearlpedalhandler_oninventoryclick": ".onInventoryClick()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L206 | neighbors=[PearlPedalHandler, .isLocked(), .isPearlPedal(), .syncInventory()]
- "listeners_pearlpedalhandler_pearlpedalhandler_oninventorydrag": ".onInventoryDrag()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L220 | neighbors=[PearlPedalHandler, .isLocked(), .isPearlPedal(), .syncInventory()]
- "listeners_pearlpedalhandler_pearlpedalhandler_onpearlteleport": ".onPearlTeleport()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L169 | neighbors=[PearlPedalHandler, .clearCooldown(), .refundUse(), .syncInventory()]
- "listeners_pearlpedalhandler_pearlpedalhandler_onswaphands": ".onSwapHands()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L197 | neighbors=[PearlPedalHandler, .isLocked(), .isPearlPedal(), .syncInventory()]
- "listeners_pearlpedalhandler_useresult": "UseResult" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L478 | neighbors=[PearlPedalHandler.java, .allowed(), .denied(), .UseResult()]
- "listeners_playerconnectionlistener_playerconnectionlistener_handleauthenticatedjoin": ".handleAuthenticatedJoin()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/PlayerConnectionListener.java:L82 | neighbors=[PlayerConnectionListener, .resetPlayerState(), .onPlayerAuthenticated(), .onPlayerJoin()]
- "listeners_playertrackinglistener_playertrackinglistener_sendplayerupdate": ".sendPlayerUpdate()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/listeners/PlayerTrackingListener.java:L146 | neighbors=[PlayerTrackingListener, .onDisconnect(), .onServerConnected(), .generateSessionId()]
- "listeners_settingslistener_settingslistener": "SettingsListener" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/SettingsListener.java:L12 | neighbors=[SettingsListener.java, Listener, .broadcastSync(), .onClick()]
- "listeners_toolabilitylistener_toolabilitylistener_canabilitybreak": ".canAbilityBreak()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ToolAbilityListener.java:L331 | neighbors=[ToolAbilityListener, .breakHyperBlocks(), .breakTree(), .breakWithProtection()]
- "listeners_toolabilitylistener_toolabilitylistener_cropforseed": ".cropForSeed()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ToolAbilityListener.java:L288 | neighbors=[ToolAbilityListener, .handleCultivate(), .isFullyGrownCrop(), .seedInHands()]
- "listeners_toolabilitylistener_toolabilitylistener_isfullygrowncrop": ".isFullyGrownCrop()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ToolAbilityListener.java:L238 | neighbors=[ToolAbilityListener, .handleCropHarvest(), .cropForSeed(), .seedForCrop()]
- "listeners_toolabilitylistener_toolabilitylistener_key": ".key()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ToolAbilityListener.java:L344 | neighbors=[ToolAbilityListener, .breakTree(), .breakWithProtection(), .onBlockBreak()]
- "listeners_toolabilitylistener_toolabilitylistener_replant": ".replant()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ToolAbilityListener.java:L246 | neighbors=[ToolAbilityListener, .handleCropHarvest(), .removeOne(), .seedForCrop()]
- "listeners_voidlistener_voidlistener_findsafelocation": ".findSafeLocation()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/VoidListener.java:L109 | neighbors=[VoidListener, .isSafeBlock(), .searchRadius(), .onVoidFall()]
- "login_bharatlogin_bharatlogin_getproxyid": ".getProxyId()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L95 | neighbors=[BharatLogin, .checkAlreadyOnline(), .onLogin(), .onProxyInitialize()]
- "login_bharatlogin_bharatlogin_isembeddedauthenabled": ".isEmbeddedAuthEnabled()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2170 | neighbors=[BharatLogin, .onPlayerChooseInitialServer(), .onProxyInitialize(), .onServerConnected()]
- "login_bharatlogin_bharatlogin_ongameprofilerequest": ".onGameProfileRequest()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1759 | neighbors=[BharatLogin, .debug(), .fetchPremiumUUID(), .getMap()]
- "login_bharatlogin_bharatlogin_startownerheartbeat": ".startOwnerHeartbeat()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1976 | neighbors=[BharatLogin, .onLogin(), .debug(), .stopOwnerHeartbeat()]
- "mailmanager": "MailManager" | kind=code-symbol | neighbors=[PlayerConnectionListener.java, PlayerConnectionListener, BharatMCSocial.java, BharatMCSocial]
- "manager_afkzonemanager_afkregion": "AFKRegion" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AFKZoneManager.java:L243 | neighbors=[AFKZoneManager.java, .AFKRegion(), .contains(), .getRewardAmount()]
- "manager_afkzonemanager_afkzonemanager_afkzonemanager": ".AFKZoneManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AFKZoneManager.java:L34 | neighbors=[AFKZoneManager, .contains(), .getRewardAmount(), .load()]
- "manager_blackmarketmanager_blackmarketmanager_blackmarketmanager": ".BlackMarketManager()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/BlackMarketManager.java:L27 | neighbors=[BlackMarketManager, .initTable(), .loadAuctions(), .startExpirationTask()]
- "manager_cachemanager": "CacheManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CacheManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatCore, Cache, CacheManager]
- "manager_configmanager_configmanager_loadantiexploitconfig": ".loadAntiExploitConfig()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ConfigManager.java:L453 | neighbors=[ConfigManager, .ConfigManager(), .autoMerge(), .reload()]
- "manager_configmanager_configmanager_loadchatcolormenuconfig": ".loadChatColorMenuConfig()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ConfigManager.java:L160 | neighbors=[ConfigManager, .ConfigManager(), .autoMerge(), .reload()]
- "manager_configmanager_configmanager_loadcoinshopmenuconfig": ".loadCoinShopMenuConfig()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ConfigManager.java:L247 | neighbors=[ConfigManager, .ConfigManager(), .autoMerge(), .reload()]
- "manager_configmanager_configmanager_loadflyperksmenuconfig": ".loadFlyPerksMenuConfig()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ConfigManager.java:L259 | neighbors=[ConfigManager, .ConfigManager(), .autoMerge(), .reload()]
- "manager_configmanager_configmanager_loadglowmenuconfig": ".loadGlowMenuConfig()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ConfigManager.java:L184 | neighbors=[ConfigManager, .ConfigManager(), .autoMerge(), .reload()]
- "manager_configmanager_configmanager_loadgodperksmenuconfig": ".loadGodPerksMenuConfig()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ConfigManager.java:L265 | neighbors=[ConfigManager, .ConfigManager(), .autoMerge(), .reload()]
- "manager_configmanager_configmanager_loadhomesmenuconfig": ".loadHomesMenuConfig()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ConfigManager.java:L154 | neighbors=[ConfigManager, .ConfigManager(), .autoMerge(), .reload()]
- "manager_configmanager_configmanager_loadnamecolormenuconfig": ".loadNameColorMenuConfig()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ConfigManager.java:L172 | neighbors=[ConfigManager, .ConfigManager(), .autoMerge(), .reload()]
- "manager_configmanager_configmanager_loadperksmenuconfig": ".loadPerksMenuConfig()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ConfigManager.java:L253 | neighbors=[ConfigManager, .ConfigManager(), .autoMerge(), .reload()]
- "manager_configmanager_configmanager_loadplaytimeconfig": ".loadPlaytimeConfig()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ConfigManager.java:L445 | neighbors=[ConfigManager, .ConfigManager(), .autoMerge(), .reload()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-046.json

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
