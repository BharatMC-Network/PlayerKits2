# Node Description Batch 26 of 127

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

- "gui_guimanager_guimanager_replace": ".replace()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L296 | neighbors=[GuiManager, .coinFlipItem(), .createAnimationInventory(), .openConfirm()]
- "gui_guimanager_guimanager_updateanimation": ".updateAnimation()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L218 | neighbors=[GuiManager, .createAnimationInventory(), .head(), .safeSet()]
- "gui_guimanager_guimanager_value": ".value()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L364 | neighbors=[GuiManager, .openBedrockSearch(), .openBounties(), .openSearch()]
- "hikaridatasource": "HikariDataSource" | kind=code-symbol | neighbors=[DatabaseManager.java, DatabaseManager, HikariConnection.java, HikariConnection]
- "hooks_playerkits2hook_playerkits2hook_getkititems": ".getKitItems()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/hooks/PlayerKits2Hook.java:L119 | neighbors=[PlayerKits2Hook, .getKitNames(), .isEnabled(), .reconstructFromKitItem()]
- "http_apiclient_apiclient_parsecommandjobs": ".parseCommandJobs()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/http/ApiClient.java:L326 | neighbors=[ApiClient, .fetchPendingCommands(), .fetchPendingCommandsSync(), .get()]
- "http_bmccoinapiclient_bmccoinapiclient_get": ".get()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/http/BMCCoinApiClient.java:L85 | neighbors=[BMCCoinApiClient, .handleErrorResponse(), .robustlyEncodeEndpoint(), .testConnection()]
- "http_connectionpoolmanager": "ConnectionPoolManager.java" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/http/ConnectionPoolManager.java:L1 | neighbors=[ConnectionPoolManager, HttpClient, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "impl_crackedcommand_crackedcommand": "CrackedCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/CrackedCommand.java:L8 | neighbors=[CrackedCommand.java, BaseAuthCommand, .CrackedCommand(), .executeCommand()]
- "impl_logincommand_logincommand": "LoginCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/LoginCommand.java:L9 | neighbors=[LoginCommand.java, BaseAuthCommand, .executeCommand(), .LoginCommand()]
- "impl_logoutcommand_logoutcommand": "LogoutCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/LogoutCommand.java:L8 | neighbors=[LogoutCommand.java, BaseAuthCommand, .executeCommand(), .LogoutCommand()]
- "impl_registercommand_registercommand": "RegisterCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/RegisterCommand.java:L10 | neighbors=[RegisterCommand.java, BaseAuthCommand, .executeCommand(), .RegisterCommand()]
- "impl_unregistercommand_unregistercommand": "UnregisterCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/UnregisterCommand.java:L9 | neighbors=[UnregisterCommand.java, BaseAuthCommand, .executeCommand(), .UnregisterCommand()]
- "integrations_kitsyncmanager_kitsyncmanager_kitsyncmanager": ".KitSyncManager()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitSyncManager.java:L34 | neighbors=[KitSyncManager, .fetchProducts(), .loadLinks(), .startAutoSyncTask()]
- "inventory_itemkitinventory": "ItemKitInventory.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/ItemKitInventory.java:L1 | neighbors=[ItemKitInventory, KitItem, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "inventoryholder": "InventoryHolder" | kind=code-symbol | neighbors=[BountyMenuHolder.java, BountyMenuHolder, CoinFlipHolder.java, CoinFlipHolder]
- "jedispool": "JedisPool" | kind=code-symbol | neighbors=[RedisManager.java, RedisManager, RedisSyncManager.java, RedisSyncManager]
- "jobs_commandjobmanager_commandjobmanager_buildsuccessmessagekey": ".buildSuccessMessageKey()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1201 | neighbors=[CommandJobManager, .extractVoteId(), .handleExecutionSuccess(), .onPlayerJoin()]
- "jobs_commandjobmanager_commandjobmanager_checkpendingcommandsforplayer": ".checkPendingCommandsForPlayer()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L894 | neighbors=[CommandJobManager, .processCommandJob(), .onPlayerJoin(), .onServerSwitch()]
- "jobs_commandjobmanager_commandjobmanager_fetchandprocessjobs": ".fetchAndProcessJobs()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L73 | neighbors=[CommandJobManager, .getOnlinePlayersData(), .performCleanupIfNeeded(), .processCommandJob()]
- "jobs_commandjobmanager_commandjobmanager_findplayerwithvariations": ".findPlayerWithVariations()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L332 | neighbors=[CommandJobManager, .executeCommand(), .onServerSwitch(), .processCommandJob()]
- "jobs_commandjobmanager_commandjobmanager_handleexecutionsuccess": ".handleExecutionSuccess()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L659 | neighbors=[CommandJobManager, .executeCommand(), .buildSuccessMessageKey(), .isVoteCommand()]
- "jobs_commandjobmanager_commandjobmanager_performcleanupifneeded": ".performCleanupIfNeeded()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1034 | neighbors=[CommandJobManager, .fetchAndProcessJobs(), .cleanupOldJobs(), .cleanupOldOfflineJobs()]
- "jobs_commandjobmanager_commandjobmanager_processbroadcastevent": ".processBroadcastEvent()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L589 | neighbors=[CommandJobManager, .processDonorAnnouncement(), .processPurchaseCompleted(), .routeBroadcastToRegisteredServers()]
- "jobs_commandjobmanager_commandjobmanager_routebroadcasttoregisteredservers": ".routeBroadcastToRegisteredServers()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L666 | neighbors=[CommandJobManager, .processBroadcastAnnouncement(), .processBroadcastEvent(), .sendBroadcastMessageToServer()]
- "kititemmanager": "KitItemManager" | kind=code-symbol | neighbors=[PlayerKits2, InventoryConfigManager.java, KitsConfigManager.java, InventoryEditKitItemsManager.java]
- "listeners_playertrackinglistener_playertrackinglistener_sendplayerupdate": ".sendPlayerUpdate()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/listeners/PlayerTrackingListener.java:L153 | neighbors=[PlayerTrackingListener, .onDisconnect(), .onServerConnected(), .generateSessionId()]
- "listeners_serverswitchlistener": "ServerSwitchListener.java" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/listeners/ServerSwitchListener.java:L1 | neighbors=[CommandJobManager, ServerSwitchListener, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "login_bharatlogin_bharatlogin_getgracecfg": ".getGraceCfg()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1690 | neighbors=[BharatLogin, .getMap(), .isGraceEligibleServer(), .onPlayerDisconnect()]
- "login_bharatlogin_bharatlogin_getproxyid": ".getProxyId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L105 | neighbors=[BharatLogin, .checkAlreadyOnline(), .onLogin(), .onProxyInitialize()]
- "login_bharatlogin_bharatlogin_isgraceeligibleserver": ".isGraceEligibleServer()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1705 | neighbors=[BharatLogin, .getGraceCfg(), .onPlayerDisconnect(), .updateCurrentGameplayServer()]
- "login_bharatlogin_bharatlogin_loadconfig": ".loadConfig()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L429 | neighbors=[BharatLogin, .isDebugEnabled(), .onProxyInitialize(), .setDebugMode()]
- "login_bharatlogin_bharatlogin_ongameprofilerequest": ".onGameProfileRequest()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1962 | neighbors=[BharatLogin, .debug(), .fetchPremiumUUID(), .getMap()]
- "login_bharatlogin_bharatlogin_startownerheartbeat": ".startOwnerHeartbeat()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2170 | neighbors=[BharatLogin, .onLogin(), .debug(), .stopOwnerHeartbeat()]
- "mailmanager": "MailManager" | kind=code-symbol | neighbors=[PlayerConnectionListener.java, PlayerConnectionListener, BharatMCSocial.java, BharatMCSocial]
- "managers_inventorymanager_inventorymanager_clickinventory": ".clickInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L192 | neighbors=[InventoryManager, .clickOnActionItem(), .clickOnKitItem(), .clickOnOpenInventoryItem()]
- "managers_kitsmanager_kitsmanager_getkitbyname": ".getKitByName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitsManager.java:L50 | neighbors=[KitsManager, .createKit(), .deleteKit(), .giveKit()]
- "managers_messagerouter_messagerouter_deliverdecryptedmessagetoplayer": ".deliverDecryptedMessageToPlayer()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L327 | neighbors=[MessageRouter, .isPurged(), .sendActionBar(), .sendChat()]
- "managers_messagerouter_messagerouter_ispurged": ".isPurged()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L382 | neighbors=[MessageRouter, .deliverDecryptedMessageToPlayer(), .deliverUnencryptedMessage(), .routePrivateMessage()]
- "managers_playerdatamanager_playerdatamanager_getplayerbyuuid": ".getPlayerByUUID()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L56 | neighbors=[PlayerDataManager, .getKitCooldown(), .isKitBought(), .isKitOneTime()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-025.json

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
