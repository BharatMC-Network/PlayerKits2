# Node Description Batch 16 of 115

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

- "gui_coinflipholder": "CoinFlipHolder.java" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/CoinFlipHolder.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, CoinFlipHolder, Inventory, InventoryHolder, 85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…]
- "gui_guimanager_guimanager_openbedrockmain": ".openBedrockMain()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L336 | neighbors=[GuiManager, .openBounties(), .openHistory(), .openHunters(), .openStats(), .openMain()]
- "gui_guimanager_guimanager_openstats": ".openStats()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L193 | neighbors=[GuiManager, .handleClick(), .openBedrockMain(), .decorate(), .openBedrockStats(), .sound()]
- "gui_guimanager_guimanager_reopenpaged": ".reopenPaged()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L255 | neighbors=[GuiManager, .handleClick(), .openBounties(), .openHistory(), .openHunters(), .openNewestBounties()]
- "http_enhancedapiclient": "EnhancedApiClient.java" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/http/EnhancedApiClient.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Gson, EnhancedApiClient, HeartbeatRequest, HttpClient, e77f6ba Permanent backup of BharatMC V5…]
- "hunterstats": "HunterStats" | kind=code-symbol | neighbors=[BountyCommand.java, DatabaseManager.java, GuiManager.java, BountyExpansion.java, BountyExpansion, BountyService.java]
- "impl_glistcommand_glistcommand": "GlistCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/GlistCommand.java:L16 | neighbors=[GlistCommand.java, BharatLogin, .execute(), .GlistCommand(), .hasPermission(), SimpleCommand]
- "internal_kitposition_kitposition": "KitPosition" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/KitPosition.java:L3 | neighbors=[KitPosition.java, .getInventoryName(), .getSlot(), .KitPosition(), .setInventoryName(), .setSlot()]
- "internal_kitvariable_kitvariable": "KitVariable" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/KitVariable.java:L3 | neighbors=[KitVariable.java, .getValue(), .getVariable(), .KitVariable(), .setValue(), .setVariable()]
- "internal_updatecheckerresult_updatecheckerresult": "UpdateCheckerResult" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/UpdateCheckerResult.java:L3 | neighbors=[UpdateCheckerResult.java, .error(), .getLatestVersion(), .isError(), .noErrors(), .UpdateCheckerResult()]
- "inventoryitem": "InventoryItem" | kind=code-symbol | neighbors=[InventoryEditActionsEditManager.java, InventoryEditActionsManager.java, InventoryEditDisplayManager.java, InventoryEditManager.java, InventoryEditPositionManager.java, InventoryEditRequirementsManager.java]
- "item_kititem": "KitItem.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, KitItem, ItemMeta, ItemStack, PlayerKits2, e77f6ba Permanent backup of BharatMC V5…]
- "jobs_commandjobmanager_commandjobmanager_isvotecommand": ".isVoteCommand()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L312 | neighbors=[CommandJobManager, .handleExecutionFailure(), .handleExecutionSuccess(), .handleOfflinePlayer(), .onPlayerJoin(), .processCommandJob()]
- "jobs_commandjobmanager_offlineplayerjob_getjob": ".getJob()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1025 | neighbors=[.cleanupOldOfflineJobs(), .getQueuedJobsCountForPlayer(), .onPlayerJoin(), .onServerSwitch(), .shutdown(), OfflinePlayerJob]
- "jsonarray": "JsonArray" | kind=code-symbol | neighbors=[ApiClient.java, KitScanner.java, KitSyncManager.java, FriendManager.java, FriendManager, ServerAnalyticsTask.java]
- "listener_playerlistener_playerlistener": "PlayerListener" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/PlayerListener.java:L11 | neighbors=[PlayerListener.java, BmcBountyPlugin, Listener, .onJoin(), .onQuit(), .PlayerListener()]
- "listeners_donationwebhooklistener": "DonationWebhookListener.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/listeners/DonationWebhookListener.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatSync, Listener, DonationWebhookListener, e77f6ba Permanent backup of BharatMC V5…, bukkit]
- "listeners_donationwebhooklistener_donationwebhooklistener": "DonationWebhookListener" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/listeners/DonationWebhookListener.java:L13 | neighbors=[DonationWebhookListener.java, BharatSync, Listener, .DonationWebhookListener(), .onServerCommand(), .processDonationWebhook()]
- "listeners_serverswitchlistener_serverswitchlistener": "ServerSwitchListener" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/listeners/ServerSwitchListener.java:L14 | neighbors=[ServerSwitchListener.java, BharatSyncVelocity, CommandJobManager, .onPluginMessage(), .onServerPostConnect(), .ServerSwitchListener()]
- "listeners_voteremindermanager_voteremindermanager": "VoteReminderManager" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/listeners/VoteReminderManager.java:L13 | neighbors=[VoteReminderManager.java, BharatSync, Listener, .onPlayerJoin(), .triggerReminder(), .VoteReminderManager()]
- "login_bharatlogin_bharatlogin_doprelogin": ".doPreLogin()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L472 | neighbors=[BharatLogin, .checkAlreadyOnline(), .debug(), .fetchPremiumUUID(), .getMap(), .onPreLogin()]
- "login_bharatlogin_bharatlogin_findinitialserver": ".findInitialServer()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1921 | neighbors=[BharatLogin, .findServer(), .getLimboServerName(), .isServerOnline(), .onKickedFromServer(), .onPlayerChooseInitialServer()]
- "login_bharatlogin_bharatlogin_findserver": ".findServer()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1895 | neighbors=[BharatLogin, .applyGracePeriodIfEligible(), .findAuthFallbackServer(), .findInitialServer(), .getLimboServerName(), .isServerOnline()]
- "login_bharatlogin_bharatlogin_isserveronline": ".isServerOnline()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1883 | neighbors=[BharatLogin, .findAuthFallbackServer(), .findInitialServer(), .findServer(), .onKickedFromServer(), .onPlayerChooseInitialServer()]
- "login_bharatlogin_bharatlogin_onproxyinitialize": ".onProxyInitialize()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L158 | neighbors=[BharatLogin, .getMap(), .getProxyId(), .isDebugEnabled(), .isEmbeddedAuthEnabled(), .loadConfig()]
- "managers_dependencymanager": "DependencyManager.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/DependencyManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Economy, DependencyManager, PlayerKits2, e77f6ba Permanent backup of BharatMC V5…, bukkit]
- "managers_ignoremanager": "IgnoreManager.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/IgnoreManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Cache, Logger, IgnoreManager, SocialApiClient, e77f6ba Permanent backup of BharatMC V5…]
- "managers_kitsmanager_kitsmanager_givekit": ".giveKit()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitsManager.java:L153 | neighbors=[KitsManager, .giveFirstJoinKit(), .executeAction(), .getKitByName(), .passPrice(), .sendKitActions()]
- "managers_mailmanager": "MailManager.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MailManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Gson, Logger, MailManager, SocialApiClient, e77f6ba Permanent backup of BharatMC V5…]
- "managers_messagerouter_messagerouter_sendchat": ".sendChat()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L333 | neighbors=[MessageRouter, .deliverDecryptedMessageToPlayer(), .deliverUnencryptedMessage(), .routePrivateMessage(), .routeReply(), .sendActionBarAndChat()]
- "minimessage": "MiniMessage" | kind=code-symbol | neighbors=[BroadcastManager.java, BroadcastManager, AuthUtils, MiniMessageUtil.java, MiniMessageUtil, MiniMessageUtils.java]
- "model_commonconfig": "CommonConfig.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/model/CommonConfig.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, FileConfiguration, CommonConfig, PlayerKits2, e77f6ba Permanent backup of BharatMC V5…, YamlConfiguration]
- "pinata_pinataconfigmanager_pinataconfigmanager_saveconfig": ".saveConfig()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataConfigManager.java:L108 | neighbors=[PinataConfigManager, .getConfig(), .setPos1(), .setPos2(), .setRadius(), .toggleEnabled()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getvotepartystatus": ".getVotePartyStatus()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L786 | neighbors=[ComprehensivePlaceholderExpansion, .getVotePartyProgressBar(), .extractVotePartyField(), .getCacheDuration(), .triggerBackgroundVotePartyRefresh(), .onRequest()]
- "placeholders_legacyplaceholderexpansion": "LegacyPlaceholderExpansion.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/LegacyPlaceholderExpansion.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatSync, PlaceholderExpansion, LegacyPlaceholderExpansion, e77f6ba Permanent backup of BharatMC V5…, OfflinePlayer]
- "presentation_generateauthimages": "GenerateAuthImages.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/GenerateAuthImages.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, AuthScene, GenerateAuthImages, c3dabcb fix(protocol): remove redundant…, d4183b8 Fix 1.20.2-1.21.4 LEVEL_CHUNK_W…, BufferedImage]
- "presentation_generateauthimages_generateauthimages": "GenerateAuthImages" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/GenerateAuthImages.java:L9 | neighbors=[GenerateAuthImages.java, .createAuthImage(), .drawCommandBox(), .drawCompactKeybind(), .drawInfoBadge(), .main()]
- "redis_socialstreamconsumer": "SocialStreamConsumer.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Logger, SocialStreamConsumer, SocialConfig, 57f7de0 Phase 2A: BharatMCSocial - Lett…, d4ba41e feat: pure redis social plugin,…]
- "scheduler_bukkitschedulerimpl": "BukkitSchedulerImpl.java" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/BukkitSchedulerImpl.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Plugin, BukkitSchedulerImpl, e77f6ba Permanent backup of BharatMC V5…, bukkit, BukkitTask]
- "scheduler_foliaschedulerimpl": "FoliaSchedulerImpl.java" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/FoliaSchedulerImpl.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Plugin, ScheduledTask, FoliaSchedulerImpl, e77f6ba Permanent backup of BharatMC V5…, bukkit]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-015.json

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
