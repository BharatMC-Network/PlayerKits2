# Node Description Batch 26 of 121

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
- "login_bharatlogin_bharatlogin_getproxyid": ".getProxyId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L105 | neighbors=[BharatLogin, .checkAlreadyOnline(), .onLogin(), .onProxyInitialize()]
- "login_bharatlogin_bharatlogin_loadconfig": ".loadConfig()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L415 | neighbors=[BharatLogin, .isDebugEnabled(), .onProxyInitialize(), .setDebugMode()]
- "login_bharatlogin_bharatlogin_ongameprofilerequest": ".onGameProfileRequest()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1805 | neighbors=[BharatLogin, .debug(), .fetchPremiumUUID(), .getMap()]
- "login_bharatlogin_bharatlogin_startownerheartbeat": ".startOwnerHeartbeat()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2013 | neighbors=[BharatLogin, .onLogin(), .debug(), .stopOwnerHeartbeat()]
- "mailmanager": "MailManager" | kind=code-symbol | neighbors=[PlayerConnectionListener.java, PlayerConnectionListener, BharatMCSocial.java, BharatMCSocial]
- "managers_inventorymanager_inventorymanager_clickinventory": ".clickInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L192 | neighbors=[InventoryManager, .clickOnActionItem(), .clickOnKitItem(), .clickOnOpenInventoryItem()]
- "managers_kitsmanager_kitsmanager_getkitbyname": ".getKitByName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitsManager.java:L50 | neighbors=[KitsManager, .createKit(), .deleteKit(), .giveKit()]
- "managers_messagerouter_messagerouter_deliverdecryptedmessagetoplayer": ".deliverDecryptedMessageToPlayer()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L327 | neighbors=[MessageRouter, .isPurged(), .sendActionBar(), .sendChat()]
- "managers_messagerouter_messagerouter_ispurged": ".isPurged()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L382 | neighbors=[MessageRouter, .deliverDecryptedMessageToPlayer(), .deliverUnencryptedMessage(), .routePrivateMessage()]
- "managers_playerdatamanager_playerdatamanager_getplayerbyuuid": ".getPlayerByUUID()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L56 | neighbors=[PlayerDataManager, .getKitCooldown(), .isKitBought(), .isKitOneTime()]
- "managers_playerdatamanager_playerdatamanager_managejoin": ".manageJoin()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L186 | neighbors=[PlayerDataManager, .addPlayer(), .getPlayer(), .updatePlayerName()]
- "managers_updatecheckermanager_updatecheckermanager": "UpdateCheckerManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/UpdateCheckerManager.java:L11 | neighbors=[UpdateCheckerManager.java, .check(), .getLatestVersion(), .UpdateCheckerManager()]
- "managers_verifymanager_verifymanager_verifykit": ".verifyKit()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/VerifyManager.java:L72 | neighbors=[VerifyManager, .verify(), .verifyActions(), .verifyItem()]
- "messages_velocitymessagesender_velocitymessagesender_broadcastmessage": ".broadcastMessage()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L108 | neighbors=[VelocityMessageSender, .replaceDonorPlaceholders(), .sendMessage(), .broadcastMessages()]
- "messages_velocitymessagesender_velocitymessagesender_sendmessagetoallplayersonserver": ".sendMessageToAllPlayersOnServer()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L295 | neighbors=[VelocityMessageSender, .sendMessagesToAllPlayersOnServerDelaye…, .sendMessage(), .sendMessageToAllPlayersOnServerDelayed…]
- "minecraftchannelidentifier": "MinecraftChannelIdentifier" | kind=code-symbol | neighbors=[BharatLogin, VelocityMessageSender.java, VelocityMessageSender, BharatSyncVelocity.java]
- "model_coinflip": "CoinFlip.java" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/model/CoinFlip.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, CoinFlip, 85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…]
- "model_kit": "Kit.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/Kit.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, KitItem, Kit, e77f6ba Permanent backup of BharatMC V5…]
- "model_kitaction": "KitAction.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/KitAction.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, KitItem, KitAction, e77f6ba Permanent backup of BharatMC V5…]
- "namedtextcolor": "NamedTextColor" | kind=code-symbol | neighbors=[BMCVCommand.java, LinkCommand.java, VelocityMessageSender.java, VoteCommand.java]
- "namespacedkey": "NamespacedKey" | kind=code-symbol | neighbors=[KitItemManager.java, PinataManager.java, PinataManager, NMSManager.java]
- "pinata_pinataconfigmanager_pinataconfigmanager_toggleenabled": ".toggleEnabled()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataConfigManager.java:L53 | neighbors=[PinataConfigManager, .getConfig(), .isEnabled(), .saveConfig()]
- "pinata_pinatamanager_pinatamanager_despawnpinata": ".despawnPinata()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L187 | neighbors=[PinataManager, .processHit(), .spawnPinata(), .onPinataDamage()]
- "placeholdermanager": "PlaceholderManager" | kind=code-symbol | neighbors=[BMCCommand.java, BMCCommand, MessageManager.java, MessageManager]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getglobalvotes": ".getGlobalVotes()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L512 | neighbors=[ComprehensivePlaceholderExpansion, .getCacheDuration(), .triggerBackgroundGlobalVotesRefresh(), .onRequest()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getplayerpackages": ".getPlayerPackages()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L622 | neighbors=[ComprehensivePlaceholderExpansion, .getCacheDuration(), .triggerBackgroundPackagesRefresh(), .onRequest()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getplayervotes": ".getPlayerVotes()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L448 | neighbors=[ComprehensivePlaceholderExpansion, .getCacheDuration(), .triggerBackgroundVotesRefresh(), .onRequest()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_gettopvoter": ".getTopVoter()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L900 | neighbors=[ComprehensivePlaceholderExpansion, .getLeaderboardPlaceholder(), .getCacheDuration(), .triggerBackgroundLeaderboardVotersRefr…]
- "playerdata": "PlayerData" | kind=code-symbol | neighbors=[PlayersConfigManager.java, MySQLConnection.java, PlayerDataManager.java, PlayerDataManager]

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
