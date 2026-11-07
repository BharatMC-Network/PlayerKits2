# Node Description Batch 25 of 118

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

- "events_playerregisterevent": "PlayerRegisterEvent.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerRegisterEvent.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, PlayerRegisterEvent, Player, e77f6ba Permanent backup of BharatMC V5…]
- "events_playerregisterevent_playerregisterevent": "PlayerRegisterEvent" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerRegisterEvent.java:L8 | neighbors=[PlayerRegisterEvent.java, .getPlayer(), .PlayerRegisterEvent(), Player]
- "exceptions_apiexception": "ApiException.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/exceptions/ApiException.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ApiException, JsonObject, e77f6ba Permanent backup of BharatMC V5…]
- "exceptions_apiexception_apiexception_getuserfriendlymessage": ".getUserFriendlyMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/exceptions/ApiException.java:L70 | neighbors=[ApiException, .getCurrentBalance(), .getRequestedAmount(), .isInsufficientBalance()]
- "friendmanager": "FriendManager" | kind=code-symbol | neighbors=[PlayerConnectionListener.java, PlayerConnectionListener, BharatMCSocial.java, BharatMCSocial]
- "genericobjectpool": "GenericObjectPool" | kind=code-symbol | neighbors=[RedisManager.java, RedisManager, SocialRedisManager.java, SocialRedisManager]
- "gui_guimanager_guimanager_contentslots": ".contentSlots()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L292 | neighbors=[GuiManager, .openBounties(), .openHistory(), .openHunters()]
- "gui_guimanager_guimanager_fill": ".fill()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L272 | neighbors=[GuiManager, .createAnimationInventory(), .namedItem(), .openConfirm()]
- "gui_guimanager_guimanager_formattime": ".formatTime()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L319 | neighbors=[GuiManager, .openBounties(), .openHistory(), .openSearch()]
- "gui_guimanager_guimanager_head": ".head()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L246 | neighbors=[GuiManager, .coinFlipItem(), .updateAnimation(), .openConfirm()]
- "gui_guimanager_guimanager_openbedrocksearch": ".openBedrockSearch()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L397 | neighbors=[GuiManager, .value(), .wantedLabel(), .openSearch()]
- "gui_guimanager_guimanager_opennewestbounties": ".openNewestBounties()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L61 | neighbors=[GuiManager, .handleClick(), .openBounties(), .reopenPaged()]
- "gui_guimanager_guimanager_replace": ".replace()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L296 | neighbors=[GuiManager, .coinFlipItem(), .createAnimationInventory(), .openConfirm()]
- "gui_guimanager_guimanager_updateanimation": ".updateAnimation()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L218 | neighbors=[GuiManager, .createAnimationInventory(), .head(), .safeSet()]
- "gui_guimanager_guimanager_value": ".value()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L326 | neighbors=[GuiManager, .openBedrockSearch(), .openBounties(), .openSearch()]
- "hikaridatasource": "HikariDataSource" | kind=code-symbol | neighbors=[DatabaseManager.java, DatabaseManager, HikariConnection.java, HikariConnection]
- "hooks_playerkits2hook_playerkits2hook_getkititems": ".getKitItems()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/hooks/PlayerKits2Hook.java:L119 | neighbors=[PlayerKits2Hook, .getKitNames(), .isEnabled(), .reconstructFromKitItem()]
- "http_apiclient_apiclient_parsecommandjobs": ".parseCommandJobs()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/http/ApiClient.java:L326 | neighbors=[ApiClient, .fetchPendingCommands(), .fetchPendingCommandsSync(), .get()]
- "http_bmccoinapiclient_bmccoinapiclient_get": ".get()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/http/BMCCoinApiClient.java:L85 | neighbors=[BMCCoinApiClient, .handleErrorResponse(), .robustlyEncodeEndpoint(), .testConnection()]
- "http_connectionpoolmanager": "ConnectionPoolManager.java" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/http/ConnectionPoolManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ConnectionPoolManager, HttpClient, e77f6ba Permanent backup of BharatMC V5…]
- "impl_crackedcommand_crackedcommand": "CrackedCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/CrackedCommand.java:L8 | neighbors=[CrackedCommand.java, BaseAuthCommand, .CrackedCommand(), .executeCommand()]
- "impl_logincommand_logincommand": "LoginCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/LoginCommand.java:L9 | neighbors=[LoginCommand.java, BaseAuthCommand, .executeCommand(), .LoginCommand()]
- "impl_logoutcommand_logoutcommand": "LogoutCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/LogoutCommand.java:L8 | neighbors=[LogoutCommand.java, BaseAuthCommand, .executeCommand(), .LogoutCommand()]
- "impl_registercommand_registercommand": "RegisterCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/RegisterCommand.java:L10 | neighbors=[RegisterCommand.java, BaseAuthCommand, .executeCommand(), .RegisterCommand()]
- "impl_unregistercommand_unregistercommand": "UnregisterCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/UnregisterCommand.java:L9 | neighbors=[UnregisterCommand.java, BaseAuthCommand, .executeCommand(), .UnregisterCommand()]
- "integrations_kitsyncmanager_kitsyncmanager_kitsyncmanager": ".KitSyncManager()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitSyncManager.java:L34 | neighbors=[KitSyncManager, .fetchProducts(), .loadLinks(), .startAutoSyncTask()]
- "inventory_itemkitinventory": "ItemKitInventory.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/ItemKitInventory.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ItemKitInventory, KitItem, e77f6ba Permanent backup of BharatMC V5…]
- "inventoryholder": "InventoryHolder" | kind=code-symbol | neighbors=[BountyMenuHolder.java, BountyMenuHolder, CoinFlipHolder.java, CoinFlipHolder]
- "jedispool": "JedisPool" | kind=code-symbol | neighbors=[RedisManager.java, RedisManager, RedisSyncManager.java, RedisSyncManager]
- "jobs_commandjobmanager_commandjobmanager_buildsuccessmessagekey": ".buildSuccessMessageKey()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1201 | neighbors=[CommandJobManager, .extractVoteId(), .handleExecutionSuccess(), .onPlayerJoin()]
- "jobs_commandjobmanager_commandjobmanager_checkpendingcommandsforplayer": ".checkPendingCommandsForPlayer()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L894 | neighbors=[CommandJobManager, .processCommandJob(), .onPlayerJoin(), .onServerSwitch()]
- "jobs_commandjobmanager_commandjobmanager_fetchandprocessjobs": ".fetchAndProcessJobs()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L73 | neighbors=[CommandJobManager, .getOnlinePlayersData(), .performCleanupIfNeeded(), .processCommandJob()]
- "jobs_commandjobmanager_commandjobmanager_findplayerwithvariations": ".findPlayerWithVariations()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L332 | neighbors=[CommandJobManager, .executeCommand(), .onServerSwitch(), .processCommandJob()]
- "jobs_commandjobmanager_commandjobmanager_handleexecutionsuccess": ".handleExecutionSuccess()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L659 | neighbors=[CommandJobManager, .executeCommand(), .buildSuccessMessageKey(), .isVoteCommand()]
- "jobs_commandjobmanager_commandjobmanager_performcleanupifneeded": ".performCleanupIfNeeded()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1034 | neighbors=[CommandJobManager, .fetchAndProcessJobs(), .cleanupOldJobs(), .cleanupOldOfflineJobs()]
- "jobs_commandjobmanager_commandjobmanager_processbroadcastevent": ".processBroadcastEvent()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L589 | neighbors=[CommandJobManager, .processDonorAnnouncement(), .processPurchaseCompleted(), .routeBroadcastToRegisteredServers()]
- "jobs_commandjobmanager_commandjobmanager_routebroadcasttoregisteredservers": ".routeBroadcastToRegisteredServers()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L660 | neighbors=[CommandJobManager, .processBroadcastAnnouncement(), .processBroadcastEvent(), .sendBroadcastMessageToServer()]
- "kititemmanager": "KitItemManager" | kind=code-symbol | neighbors=[PlayerKits2, InventoryConfigManager.java, KitsConfigManager.java, InventoryEditKitItemsManager.java]
- "listeners_playertrackinglistener_playertrackinglistener_sendplayerupdate": ".sendPlayerUpdate()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/listeners/PlayerTrackingListener.java:L146 | neighbors=[PlayerTrackingListener, .onDisconnect(), .onServerConnected(), .generateSessionId()]
- "listeners_serverswitchlistener": "ServerSwitchListener.java" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/listeners/ServerSwitchListener.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, CommandJobManager, ServerSwitchListener, e77f6ba Permanent backup of BharatMC V5…]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-024.json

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
