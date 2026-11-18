# Node Description Batch 16 of 127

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

- "config_configmanager_configmanager_automerge": ".autoMerge()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L943 | neighbors=[ConfigManager, .findEndOfSection(), .toYamlValueString(), .loadCoinsConfig(), .loadConfig(), .loadVerificationConfig()]
- "config_configmanager_configmanager_loadcoinsconfig": ".loadCoinsConfig()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L740 | neighbors=[ConfigManager, .getCoinsConfig(), .autoMerge(), .requireKey(), .loadConfig(), .reloadCoinsConfig()]
- "config_configmanager_configmanager_loadverificationconfig": ".loadVerificationConfig()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L703 | neighbors=[ConfigManager, .getVerificationConfig(), .loadConfig(), .autoMerge(), .requireKey(), .reloadVerificationConfig()]
- "config_serverdetector": "ServerDetector.java" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ServerDetector.java:L1 | neighbors=[ServerDetector, Logger, ProxyServer, RegisteredServer, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "configs_inventoryconfigmanager_inventoryconfigmanager_getconfig": ".getConfig()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/InventoryConfigManager.java:L157 | neighbors=[InventoryConfigManager, .checkAndFix(), .checkClickCommands(), .configure(), .save(), .saveKitItemOnConfig()]
- "contract_contractservice_contractservice": "ContractService" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/contract/ContractService.java:L17 | neighbors=[ContractService.java, BmcBountyPlugin, .assignContracts(), .ContractService(), .start(), .stop()]
- "crypto_ecdhkeymanager_ecdhkeymanager_getorgeneratekeypair": ".getOrGenerateKeyPair()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/crypto/ECDHKeyManager.java:L63 | neighbors=[ECDHKeyManager, .decrypt(), .encrypt(), .generateAndSaveKeyPair(), .loadKeyPair(), .getPublicKeyBase64()]
- "database_databasemanager_databasemanager_loghistoricalip": ".logHistoricalIp()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L582 | neighbors=[DatabaseManager, .initializeWebAccountPassword(), .err(), .getConnection(), .register(), .updateLogin()]
- "dependencies_metrics_jsonobject_tostring": ".toString()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L914 | neighbors=[JsonObject, .appendField(), .build(), .escape(), .Metrics(), .sendData()]
- "dependencies_metrics_metricsbase_submitdata": ".submitData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L336 | neighbors=[MetricsBase, .startSubmitting(), .getRequestJsonObject(), .appendField(), .build(), .sendData()]
- "donation_donationmanager": "DonationManager.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/donation/DonationManager.java:L1 | neighbors=[BharatSync, ComprehensivePlaceholderExpansion, DonationManager, JsonObject, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "donation_donationmanager_donationmanager": "DonationManager" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/donation/DonationManager.java:L15 | neighbors=[DonationManager.java, BharatSync, .DonationManager(), .processDonation(), .processDonationFromJson(), .processDonationFromJsonObject()]
- "ecdhkeymanager": "ECDHKeyManager" | kind=code-symbol | neighbors=[PlayerConnectionListener.java, PlayerConnectionListener, MessageRouter.java, MessageRouter, BharatMCSocial.java, BharatMCSocial]
- "economy_economyhook": "EconomyHook.java" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/economy/EconomyHook.java:L1 | neighbors=[CoinFlipPlugin, Economy, EconomyHook, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…, OfflinePlayer]
- "edit_inventoryeditmanager_inventoryeditmanager_clickinventory": ".clickInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditManager.java:L345 | neighbors=[InventoryEditManager, .clickCooldown(), .openInventory(), .setAutoArmor(), .setOneTime(), .setPermissionRequired()]
- "embedded_embeddedauthcoordinator_embeddedauthcoordinator_cleanupwaiting": ".cleanupWaiting()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthCoordinator.java:L571 | neighbors=[EmbeddedAuthCoordinator, .cleanup(), .cancelAuthTimeout(), .detachSession(), .releaseAndRedirect(), .transitionToWaiting()]
- "embedded_embeddedauthsession_embeddedauthsession_handleplayrawpacket": ".handlePlayRawPacket()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L251 | neighbors=[EmbeddedAuthSession, .channelRead(), .readVarIntFromBuf(), .triggerDiscordBook(), .triggerTutorialBook(), .triggerWebsiteBook()]
- "error_errorhandler_errorstats": "ErrorStats" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L184 | neighbors=[ErrorHandler.java, .getCount(), .getLastError(), .getLastErrorTime(), .incrementCount(), .setLastError()]
- "gui_coinflipholder": "CoinFlipHolder.java" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/CoinFlipHolder.java:L1 | neighbors=[CoinFlipHolder, Inventory, InventoryHolder, 756b8cd docs: add comprehensive documen…, 85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…]
- "gui_guimanager_guimanager_openstats": ".openStats()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L194 | neighbors=[GuiManager, .handleClick(), .openBedrockMain(), .decorate(), .openBedrockStats(), .sound()]
- "gui_guimanager_guimanager_reopenpaged": ".reopenPaged()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L293 | neighbors=[GuiManager, .handleClick(), .openBounties(), .openHistory(), .openHunters(), .openNewestBounties()]
- "http_enhancedapiclient": "EnhancedApiClient.java" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/http/EnhancedApiClient.java:L1 | neighbors=[Gson, EnhancedApiClient, HeartbeatRequest, HttpClient, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "hunterstats": "HunterStats" | kind=code-symbol | neighbors=[BountyCommand.java, DatabaseManager.java, GuiManager.java, BountyExpansion.java, BountyExpansion, BountyService.java]
- "impl_glistcommand_glistcommand": "GlistCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/GlistCommand.java:L16 | neighbors=[GlistCommand.java, BharatLogin, .execute(), .GlistCommand(), .hasPermission(), SimpleCommand]
- "internal_kitposition_kitposition": "KitPosition" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/KitPosition.java:L3 | neighbors=[KitPosition.java, .getInventoryName(), .getSlot(), .KitPosition(), .setInventoryName(), .setSlot()]
- "internal_kitvariable_kitvariable": "KitVariable" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/KitVariable.java:L3 | neighbors=[KitVariable.java, .getValue(), .getVariable(), .KitVariable(), .setValue(), .setVariable()]
- "internal_updatecheckerresult_updatecheckerresult": "UpdateCheckerResult" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/UpdateCheckerResult.java:L3 | neighbors=[UpdateCheckerResult.java, .error(), .getLatestVersion(), .isError(), .noErrors(), .UpdateCheckerResult()]
- "inventoryitem": "InventoryItem" | kind=code-symbol | neighbors=[InventoryEditActionsEditManager.java, InventoryEditActionsManager.java, InventoryEditDisplayManager.java, InventoryEditManager.java, InventoryEditPositionManager.java, InventoryEditRequirementsManager.java]
- "item_kititem": "KitItem.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L1 | neighbors=[KitItem, ItemMeta, ItemStack, PlayerKits2, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "jobs_commandjobmanager_commandjobmanager_isvotecommand": ".isVoteCommand()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L312 | neighbors=[CommandJobManager, .handleExecutionFailure(), .handleExecutionSuccess(), .handleOfflinePlayer(), .onPlayerJoin(), .processCommandJob()]
- "jobs_commandjobmanager_offlineplayerjob_getjob": ".getJob()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1025 | neighbors=[.cleanupOldOfflineJobs(), .getQueuedJobsCountForPlayer(), .onPlayerJoin(), .onServerSwitch(), .shutdown(), OfflinePlayerJob]
- "jsonarray": "JsonArray" | kind=code-symbol | neighbors=[ApiClient.java, KitScanner.java, KitSyncManager.java, FriendManager.java, FriendManager, ServerAnalyticsTask.java]
- "listener_playerlistener_playerlistener": "PlayerListener" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/PlayerListener.java:L11 | neighbors=[PlayerListener.java, BmcBountyPlugin, Listener, .onJoin(), .onQuit(), .PlayerListener()]
- "listeners_donationwebhooklistener": "DonationWebhookListener.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/listeners/DonationWebhookListener.java:L1 | neighbors=[BharatSync, Listener, DonationWebhookListener, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…, bukkit]
- "listeners_donationwebhooklistener_donationwebhooklistener": "DonationWebhookListener" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/listeners/DonationWebhookListener.java:L13 | neighbors=[DonationWebhookListener.java, BharatSync, Listener, .DonationWebhookListener(), .onServerCommand(), .processDonationWebhook()]
- "listeners_serverswitchlistener_serverswitchlistener": "ServerSwitchListener" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/listeners/ServerSwitchListener.java:L14 | neighbors=[ServerSwitchListener.java, BharatSyncVelocity, CommandJobManager, .onPluginMessage(), .onServerPostConnect(), .ServerSwitchListener()]
- "listeners_voteremindermanager_voteremindermanager": "VoteReminderManager" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/listeners/VoteReminderManager.java:L13 | neighbors=[VoteReminderManager.java, BharatSync, Listener, .onPlayerJoin(), .triggerReminder(), .VoteReminderManager()]
- "login_bharatlogin_bharatlogin_doprelogin": ".doPreLogin()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L535 | neighbors=[BharatLogin, .checkAlreadyOnline(), .debug(), .fetchPremiumUUID(), .getMap(), .onPreLogin()]
- "login_bharatlogin_bharatlogin_findinitialserver": ".findInitialServer()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2127 | neighbors=[BharatLogin, .findServer(), .getLimboServerName(), .isServerOnline(), .onKickedFromServer(), .onPlayerChooseInitialServer()]
- "login_bharatlogin_bharatlogin_findserver": ".findServer()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2101 | neighbors=[BharatLogin, .applyGracePeriodIfEligible(), .findAuthFallbackServer(), .findInitialServer(), .getLimboServerName(), .isServerOnline()]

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
