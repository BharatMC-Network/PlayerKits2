# Node Description Batch 11 of 115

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
For an entity node (any other kind — e.g. a person, place, event, object),
describe what the entity is and its role, grounded in its type, its
relations (neighbors) and the provided citations/evidence — e.g.
"Lady Carfax, a wealthy heiress who disappears en route to Lausanne.".
Ground entity descriptions in the citations/evidence when present; do not
speculate beyond the context, so a node with no supporting context may be
left out of the reply.
Write every description in English (en). Do not switch languages.
No marketing language.
Respond ONLY with a JSON object mapping each node id (as a string) to its
one-sentence description — no prose, no markdown fences.

- "commands_reportcommand_reportcommand": "ReportCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ReportCommand.java:L14 | neighbors=[ReportCommand.java, BharatMCSocial, .execute(), .hasPermission(), .ReportCommand(), .suggest()]
- "commands_staffproofcommand_staffproofcommand": "StaffProofCommand" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/StaffProofCommand.java:L28 | neighbors=[StaffProofCommand.java, BharatSync, CommandExecutor, .onCommand(), .onTabComplete(), .StaffProofCommand()]
- "commands_statuscommand_statuscommand": "StatusCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/StatusCommand.java:L10 | neighbors=[StatusCommand.java, BharatMCSocial, .execute(), .hasPermission(), .sendHelp(), .StatusCommand()]
- "commit:repo:github.com/brdshado/BharatMC@86a2a27e832edbbfdfc901ad11ad78d98291d3b5": "86a2a27 Update status and server activity analytics with LIVE filter and fixed …" | kind=Commit | source=git | neighbors=[2a33a33 feat: redesign status monitor a…, BharatMC, 5513457 Fix proxy status clock desync, AuthCommand.java, DatabaseManager.java, PlayerTrackingListener.java]
- "commit:repo:github.com/brdshado/BharatMC@d4ba41ea20ba864270e6e29ef47489dcb5aa3c14": "d4ba41e feat: pure redis social plugin, remove websockets, direct link and gith…" | kind=Commit | source=git | neighbors=[37f8cfc style(ui): update bmc submodule…, BharatMC, 4efc42e fix: remove all remaining webso…, SocialApiClient.java, LinkCommand.java, SocialRedisManager.java]
- "contract_contractservice": "ContractService.java" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/contract/ContractService.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BmcBountyPlugin, Bounty, ContractService, Player, Scheduler]
- "database_databasemanager_databasemanager_getsafetimestamp": ".getSafeTimestamp()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L40 | neighbors=[DatabaseManager, .getAccountHistory(), .getAllIpWhitelisted(), .getAllVpnWhitelisted(), .getIpHistory(), .getIpWhitelistInfo()]
- "database_redismanager_redismanager_execute": ".execute()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L169 | neighbors=[RedisManager, .clear2FAPending(), .clearAllSessions(), .isClosed(), .refreshSessionExpiry(), .removePlayerServer()]
- "economy_economyhook_economyhook": "EconomyHook" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/economy/EconomyHook.java:L14 | neighbors=[EconomyHook.java, CoinFlipPlugin, Economy, .deposit(), .EconomyHook(), .has()]
- "edit_inventoryeditpositionmanager_inventoryeditpositionmanager": "InventoryEditPositionManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditPositionManager.java:L28 | neighbors=[InventoryEditPositionManager.java, .clickInventory(), .closeInventory(), .InventoryEditPositionManager(), .openInventory(), .setPosition()]
- "embedded_embeddedauthcoordinator_embeddedauthcoordinator_transitiontowaiting": ".transitionToWaiting()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthCoordinator.java:L343 | neighbors=[EmbeddedAuthCoordinator, .onPlayReady(), .cancelAuthTimeout(), .cleanupWaiting(), .getServer(), .isAuthenticated()]
- "embedded_embeddedauthserver": "EmbeddedAuthServer.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthServer.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Channel, EmbeddedAuthServer, EventLoopGroup, Logger, ProxyServer]
- "embedded_embeddedauthsession_embeddedauthsession_channelread": ".channelRead()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L188 | neighbors=[EmbeddedAuthSession, .handleFinishedUpdate(), .handleHandshake(), .handleKnownPacks(), .handleLoginAcknowledged(), .handleLoginPluginResponse()]
- "exceptions_insufficientbalanceexception_insufficientbalanceexception": "InsufficientBalanceException" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/exceptions/InsufficientBalanceException.java:L6 | neighbors=[InsufficientBalanceException.java, ApiException, .getCurrentBalance(), .getPlayerName(), .getRequestedAmount(), .getShortfall()]
- "hooks_bharatcorehook_bharatcorehook": "BharatCoreHook" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/hooks/BharatCoreHook.java:L11 | neighbors=[BharatCoreHook.java, BharatSync, .BharatCoreHook(), .giveItem(), .isEnabled(), .setup()]
- "http_connectionpoolmanager_connectionpoolmanager": "ConnectionPoolManager" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/http/ConnectionPoolManager.java:L14 | neighbors=[ConnectionPoolManager.java, .ConnectionPoolManager(), .getHttpClient(), .getInstance(), .getPoolStats(), .scheduleCleanupTasks()]
- "impl_twofactorcommand": "TwoFactorCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/TwoFactorCommand.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BaseAuthCommand, BharatLogin, TwoFactorCommand, Player, SimpleCommand]
- "integrations_kitintegrationmanager_kitresult": "KitResult" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitIntegrationManager.java:L62 | neighbors=[KitIntegrationManager.java, .fail(), .fallback(), .getMessage(), .isSuccess(), .KitResult()]
- "inventoryeditmanager": "InventoryEditManager" | kind=code-symbol | neighbors=[PlayerKits2.java, PlayerKits2, InventoryEditActionsManager, InventoryEditDisplayManager, InventoryEditKitItemsManager, InventoryEditPositionManager]
- "listener_combatlistener_combatlistener": "CombatListener" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/CombatListener.java:L16 | neighbors=[CombatListener.java, BmcBountyPlugin, Listener, .asPlayer(), .CombatListener(), .key()]
- "listeners_playertrackinglistener_playertrackinglistener": "PlayerTrackingListener" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/listeners/PlayerTrackingListener.java:L18 | neighbors=[PlayerTrackingListener.java, BharatLogin, .generateSessionId(), .getPlayerType(), .onDisconnect(), .onServerConnected()]
- "login_bharatlogin_bharatlogin_onkickedfromserver": ".onKickedFromServer()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1464 | neighbors=[BharatLogin, .cancelExternalLimboTimeout(), .debug(), .findInitialServer(), .getLimboServerName(), .getPlayer()]
- "managers_ignoremanager_ignoremanager": "IgnoreManager" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/IgnoreManager.java:L11 | neighbors=[IgnoreManager.java, Cache, Logger, .addToCache(), .IgnoreManager(), .isBlocked()]
- "managers_inventoryrequirementsmanager_inventoryrequirementsmanager": "InventoryRequirementsManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryRequirementsManager.java:L19 | neighbors=[InventoryRequirementsManager.java, InventoryManager, .configureRequirementsItem(), .InventoryRequirementsManager(), .replaceRequirementsMessageVariable(), .requirementsInventoryBuy()]
- "managers_messagerouter_messagerouter_routeprivatemessage": ".routePrivateMessage()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L67 | neighbors=[MessageRouter, .createFallbackEncryption(), .isPurged(), .isRateLimited(), .sendActionBar(), .sendChat()]
- "managers_playercachemanager": "PlayerCacheManager.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/PlayerCacheManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatMCSocial, Logger, PlayerCacheManager, Player, ProxyServer]
- "managers_playerdatamanager_playerdatamanager_getplayer": ".getPlayer()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L40 | neighbors=[PlayerDataManager, .addPlayer(), .manageJoin(), .manageLeave(), .resetKitForPlayer(), .setKitBought()]
- "managers_redismanager": "RedisManager.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/managers/RedisManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatSync, JedisPool, JedisPubSub, JsonObject, RedisManager]
- "managers_redismanager_redismanager": "RedisManager" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/managers/RedisManager.java:L17 | neighbors=[RedisManager.java, BharatSync, JedisPool, .connect(), .handleIncomingMessage(), .RedisManager()]
- "messages_backendmessagesender_backendmessagesender_sendmessage": ".sendMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L33 | neighbors=[BackendMessageSender, .broadcastMessage(), .sendDelayedMessage(), .sendDelayedMessages(), .sendMessages(), .sendMessagesWithDelay()]
- "messages_velocitymessagesender_velocitymessagesender_sendmessage": ".sendMessage()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L53 | neighbors=[VelocityMessageSender, .broadcastMessage(), .sendDelayedMessage(), .sendDelayedMessages(), .sendMessages(), .sendMessageToAllPlayersOnServer()]
- "model_dailymission_dailymission": "DailyMission" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/DailyMission.java:L6 | neighbors=[DailyMission.java, .DailyMission(), .getDay(), .getPlayerId(), .getProgress(), .isClaimed()]
- "model_playerdata_playerdata_getkit": ".getKit()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerData.java:L57 | neighbors=[PlayerData, .getName(), .getKitCooldown(), .getKitHasBought(), .getKitOneTime(), .setKitBought()]
- "pinata_pinatamanager_pinatamanager_processhit": ".processHit()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L334 | neighbors=[PinataManager, .onPinataDamage(), .createQuestScroll(), .despawnPinata(), .giveCash(), .giveCoins()]
- "pkbaseerror": "PKBaseError" | kind=code-symbol | neighbors=[VerifyManager, PKInvalidItem, PKInventoryDefaultNotExistsError, PKInventoryInvalidKitError, PKInventoryInvalidSlotError, PKInventoryNotExistsError]
- "placeholder_bountyexpansion": "BountyExpansion.java" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/placeholder/BountyExpansion.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BmcBountyPlugin, Bounty, HunterStats, BountyExpansion, PlaceholderExpansion]
- "placeholderexpansion": "PlaceholderExpansion" | kind=code-symbol | neighbors=[ExpansionPlayerKits.java, ExpansionPlayerKits, BountyExpansion.java, BountyExpansion, ComprehensivePlaceholderExpansion.java, ComprehensivePlaceholderExpansion]
- "protocol_presentationpacketbuilder": "PresentationPacketBuilder.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/PresentationPacketBuilder.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ByteBuf, PresentationPacketBuilder, ProtocolVersion, 44f2d67 fix(login): resolve auth-limbo …, 5b9f34e Fix ItemFrame entity IDs, metad…]
- "protocol_protocolcompatibilityinspectiontest": "ProtocolCompatibilityInspectionTest.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/embedded/protocol/ProtocolCompatibilityInspectionTest.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ByteBuf, ProtocolCompatibilityInspectionTest, ProtocolVersion, 44f2d67 fix(login): resolve auth-limbo …, 84960bb Fix 1.21.2-1.21.4 held_item_slo…]
- "scheduler": "Scheduler" | kind=code-symbol | neighbors=[BountyCommand.java, ContractService.java, GuiManager.java, PlayerListener.java, VelocityMessageSender.java, VelocityMessageSender]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-010.json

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
