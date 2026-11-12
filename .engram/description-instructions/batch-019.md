# Node Description Batch 20 of 127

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

- "inventory_inventoryplayer": "InventoryPlayer.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/InventoryPlayer.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, InventoryPlayer, ItemStack, Player, e77f6ba Permanent backup of BharatMC V5…]
- "itemkitinventory": "ItemKitInventory" | kind=code-symbol | neighbors=[InventoryConfigManager.java, InventoryEditPositionManager.java, KitInventory, InventoryManager.java, VerifyManager.java]
- "jobs_commandjob": "CommandJob.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJob.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, CommandJob, JsonObject, 67bc0ce feat: implement force_execute f…, e77f6ba Permanent backup of BharatMC V5…]
- "jobs_commandjobmanager_commandjobmanager_cleanupoldofflinejobs": ".cleanupOldOfflineJobs()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1070 | neighbors=[CommandJobManager, .getJob(), .getQueuedTime(), .forceCleanup(), .performCleanupIfNeeded()]
- "jobs_commandjobmanager_commandjobmanager_onserverswitch": ".onServerSwitch()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L532 | neighbors=[CommandJobManager, .checkPendingCommandsForPlayer(), .findPlayerWithVariations(), .processCommandJob(), .getJob()]
- "kitrequirements": "KitRequirements" | kind=code-symbol | neighbors=[KitsConfigManager.java, InventoryEditRequirementsManager.java, InventoryRequirementsManager.java, KitsManager.java, Kit]
- "lang_langmanager": "LangManager.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, LangManager, LegacyComponentSerializer, Logger, e77f6ba Permanent backup of BharatMC V5…]
- "lang_langmanager_langmanager_load": ".load()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L54 | neighbors=[LangManager, .exportResource(), .flatten(), .reload(), .setLanguage()]
- "listeners_diagnosticdisconnectlistener": "DiagnosticDisconnectListener.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/listeners/DiagnosticDisconnectListener.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatLogin, DiagnosticDisconnectListener, 404265d feat(diagnostics): add Diagnost…, 8020bf4 feat(core): implement vanish pr…]
- "listeners_diagnosticdisconnectlistener_diagnosticdisconnectlistener": "DiagnosticDisconnectListener" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/listeners/DiagnosticDisconnectListener.java:L8 | neighbors=[DiagnosticDisconnectListener.java, BharatLogin, .DiagnosticDisconnectListener(), .onDisconnectEarly(), .onDisconnectLate()]
- "listeners_otherlistener": "OtherListener.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/listeners/OtherListener.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Listener, OtherListener, Player, e77f6ba Permanent backup of BharatMC V5…]
- "location": "Location" | kind=code-symbol | neighbors=[DatabaseManager.java, PlayerListener.java, PinataConfigManager.java, PinataManager.java, TrackingService.java]
- "login_bharatlogin_bharatlogin_applygraceperiodifeligible": ".applyGracePeriodIfEligible()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1601 | neighbors=[BharatLogin, .debug(), .findServer(), .getMap(), .onServerPreConnect()]
- "login_bharatlogin_bharatlogin_cancelexternallimbotimeout": ".cancelExternalLimboTimeout()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2000 | neighbors=[BharatLogin, .onKickedFromServer(), .onPlayerDisconnect(), .onServerConnected(), .startExternalLimboAuthPrompt()]
- "login_bharatlogin_bharatlogin_checkalreadyonline": ".checkAlreadyOnline()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2288 | neighbors=[BharatLogin, .debug(), .getPlayer(), .getProxyId(), .doPreLogin()]
- "login_bharatlogin_bharatlogin_findauthfallbackserver": ".findAuthFallbackServer()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2240 | neighbors=[BharatLogin, .findServer(), .getAuthFallbackServers(), .isAuthFallbackEnabled(), .isServerOnline()]
- "login_bharatlogin_bharatlogin_isauthenticated": ".isAuthenticated()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L759 | neighbors=[BharatLogin, .debug(), .isPlayerInLimbo(), .onKickedFromServer(), .startExternalLimboAuthPrompt()]
- "login_bharatlogin_bharatlogin_isdebugenabled": ".isDebugEnabled()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2260 | neighbors=[BharatLogin, .debug(), .loadConfig(), .onProxyInitialize(), .reloadConfig()]
- "login_bharatlogin_bharatlogin_isembeddedauthenabled": ".isEmbeddedAuthEnabled()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2207 | neighbors=[BharatLogin, .getMap(), .onPlayerChooseInitialServer(), .onProxyInitialize(), .onServerConnected()]
- "login_bharatlogin_bharatlogin_onlogin": ".onLogin()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L997 | neighbors=[BharatLogin, .debug(), .getPlayer(), .getProxyId(), .startOwnerHeartbeat()]
- "login_bharatlogin_bharatlogin_onserverpreconnect": ".onServerPreConnect()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1391 | neighbors=[BharatLogin, .applyGracePeriodIfEligible(), .debug(), .getLimboServerName(), .getPlayer()]
- "login_bharatlogin_bharatlogin_startexternallimboauthprompt": ".startExternalLimboAuthPrompt()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2134 | neighbors=[BharatLogin, .onServerConnected(), .cancelExternalLimboTimeout(), .getMap(), .isAuthenticated()]
- "mainconfigmanager": "MainConfigManager" | kind=code-symbol | neighbors=[MainCommand.java, ConfigsManager, InventoryEditPositionManager.java, InventoryManager.java, KitsManager.java]
- "managers_messagerouter_messagerouter_deliverunencryptedmessage": ".deliverUnencryptedMessage()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L409 | neighbors=[MessageRouter, .isPurged(), .sendActionBar(), .sendChat(), .routePrivateMessage()]
- "managers_messagerouter_messagerouter_sendactionbar": ".sendActionBar()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L366 | neighbors=[MessageRouter, .deliverDecryptedMessageToPlayer(), .deliverUnencryptedMessage(), .routePrivateMessage(), .sendActionBarAndChat()]
- "managers_messagesmanager": "MessagesManager.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, MessagesManager, Pattern, e77f6ba Permanent backup of BharatMC V5…, ChatColor]
- "messages_backendmessagesender_backendmessagesender_sendmessagetoallonlineplayers": ".sendMessageToAllOnlinePlayers()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L159 | neighbors=[BackendMessageSender, .sendMessagesToAllOnlinePlayers(), .sendMessagesToAllOnlinePlayersDelayed(), .sendMessage(), .sendMessageToAllOnlinePlayersDelayed()]
- "patch_order_wallet_security": "patch_order_wallet_security.js" | kind=code-symbol | source=patch_order_wallet_security.js:L1 | neighbors=[9265454 feat(store): debounce reward re…, content, fs, isCRLF, lines]
- "pattern": "Pattern" | kind=code-symbol | neighbors=[AntiVpnManager.java, MessagesManager.java, ItemUtils.java, CommandValidator.java, CommandValidator]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getplayerbalance": ".getPlayerBalance()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L417 | neighbors=[ComprehensivePlaceholderExpansion, .formatCoins(), .getCacheDuration(), .triggerBackgroundBalanceRefresh(), .onRequest()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_gettopcoinholder": ".getTopCoinHolder()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L984 | neighbors=[ComprehensivePlaceholderExpansion, .getLeaderboardPlaceholder(), .formatCoins(), .getCacheDuration(), .triggerBackgroundLeaderboardCoinsRefre…]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_syncnpcs": ".syncNpcs()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L1280 | neighbors=[ComprehensivePlaceholderExpansion, .triggerBackgroundLeaderboardCoinsRefre…, .triggerBackgroundLeaderboardDonatorsRe…, .triggerBackgroundLeaderboardVotersRefr…, .triggerBackgroundMonthlyDonatorsRefres…]
- "placeholders_placeholdermanager_placeholdermanager_getcacheddata": ".getCachedData()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L344 | neighbors=[PlaceholderManager, .getPlayerPackages(), .getPlayerRank(), .getServerTotalCoins(), .getTotalPlayersWithCoins()]
- "pluginscheduler": "PluginScheduler" | kind=code-symbol | neighbors=[CoinFlipPlugin.java, CoinFlipPlugin, BukkitSchedulerImpl, FoliaSchedulerImpl, SchedulerProvider]
- "presentation_generateauthimages_generateauthimages_createauthimage": ".createAuthImage()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/GenerateAuthImages.java:L157 | neighbors=[GenerateAuthImages, .drawCommandBox(), .drawCompactKeybind(), .drawInfoBadge(), .main()]
- "presentation_generatediagnosticimage": "GenerateDiagnosticImage.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/GenerateDiagnosticImage.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Color, GenerateDiagnosticImage, c3dabcb fix(protocol): remove redundant…, BufferedImage]
- "protocol_joingamecompatibilitytest": "JoinGameCompatibilityTest.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/embedded/protocol/JoinGameCompatibilityTest.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ByteBuf, JoinGameCompatibilityTest, ProtocolVersion, c3dabcb fix(protocol): remove redundant…]
- "protocol_protocoladapterregistry_protocoladapterregistry": "ProtocolAdapterRegistry" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapterRegistry.java:L15 | neighbors=[ProtocolAdapterRegistry.java, .get(), .ProtocolAdapterRegistry(), ProtocolAdapter, ProtocolVersion]
- "redis_socialeventenvelope_socialeventenvelope": "SocialEventEnvelope" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialEventEnvelope.java:L14 | neighbors=[SocialEventEnvelope.java, .isTargetedToProxy(), .parse(), .SocialEventEnvelope(), .toString()]
- "redis_socialredismanager_socialredismanager_withconnection": ".withConnection()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialRedisManager.java:L64 | neighbors=[SocialRedisManager, .bufferSocialMessage(), .ensureConsumerGroupExists(), .generateLinkCodeDirect(), .isPlayerWebOnline()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-019.json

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
