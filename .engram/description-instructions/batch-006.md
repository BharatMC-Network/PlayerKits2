# Node Description Batch 7 of 121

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

- "messages_velocitymessagesender": "VelocityMessageSender.java" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, LegacyComponentSerializer, MessageManager, VelocityMessageSender, MinecraftChannelIdentifier, Player]
- "model_commonconfig_commonconfig": "CommonConfig" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/model/CommonConfig.java:L11 | neighbors=[CommonConfig.java, FileConfiguration, .CommonConfig(), .getConfig(), .getPath(), .getRoute()]
- "model_kitaction_kitaction": "KitAction" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/KitAction.java:L5 | neighbors=[KitAction.java, KitItem, .clone(), .getAction(), .getDisplayItem(), .isCountAsItem()]
- "model_kitrequirements_kitrequirements": "KitRequirements" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/KitRequirements.java:L6 | neighbors=[KitRequirements.java, .getActionsOnBuy(), .getExtraRequirements(), .getMessage(), .getPrice(), .isOneTimeRequirements()]
- "redis_socialredismanager": "SocialRedisManager.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialRedisManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, cb11ae4 feat(social): sync web online p…, f95cf5d feat(social): shared redis conn…, Logger, LinkCodeResult, SocialRedisManager]
- "routing_externallimboroutingtest_externallimboroutingtest": "ExternalLimboRoutingTest" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/routing/ExternalLimboRoutingTest.java:L22 | neighbors=[ExternalLimboRoutingTest.java, Player, RegisteredServer, .createMockPlayer(), .createMockServer(), .setUp()]
- "scheduledtask": "ScheduledTask" | kind=code-symbol | neighbors=[ClusterCoordinator.java, ClusterCoordinator, EmbeddedAuthCoordinator.java, EmbeddedAuthCoordinator, BharatLogin, VelocityMessageSender.java]
- "scripts_core_normalize": "_normalize()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L273 | neighbors=[core.py, .tokenize(), detect_domain(), _exact_match_diagnostic(), _legacy_successor_guidance(), Apply longest-first synonym substitutio…]
- "scripts_validate_data_validate": "validate()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L1003 | neighbors=[validate_data.py, main(), Return every semantic data problem with…, _check_catalog_contract(), _check_core_data_contract(), _check_file()]
- "service_coinflipmanager_joinresult": "JoinResult" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L460 | neighbors=[CoinFlipManager.java, CoinFlip, JoinState, .coinFlip(), .failed(), .insufficientFunds()]
- "socialconfig": "SocialConfig" | kind=code-symbol | neighbors=[SocialApiClient.java, SocialApiClient, PlayerConnectionListener.java, PlayerConnectionListener, MessageRouter.java, MessageRouter]
- "tests_test_catalog_refresh_catalogrefreshtest_run_command": ".run_command()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_catalog_refresh.py:L25 | neighbors=[CatalogRefreshTest, .test_catalog_cross_check_uses_explicit…, .test_catalog_rejects_bool_rank_duplica…, .test_exclusion_sources_match_offline_v…, .test_explicit_license_exclusion_is_rep…, .test_font_refresh_fails_closed_on_conc…]
- "utils_bharatmcbanner_bharatmcbanner": "BharatMCBanner" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/utils/BharatMCBanner.java:L10 | neighbors=[BharatMCBanner.java, .BharatMCBanner(), .displayCompletionBanner(), .displayErrorBanner(), .displayFullStartupSequence(), .displayMainBanner()]
- "utils_inventoryitem_inventoryitem": "InventoryItem" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/InventoryItem.java:L14 | neighbors=[InventoryItem.java, Inventory, ItemMeta, ItemStack, .amount(), .dataValue()]
- "velocity_voteremindermanager_voteremindermanager": "VoteReminderManager" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteReminderManager.java:L15 | neighbors=[VoteReminderManager.java, BharatMCVoteVelocity, Logger, ProxyServer, ScheduledTask, ReminderMessage]
- "api_bharatloginproviderimpl": "BharatLoginProviderImpl.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProviderImpl.java:L1 | neighbors=[BharatLoginProviderImpl, BharatLogin, DatabaseManager, Player, RedisManager, 756b8cd docs: add comprehensive documen…]
- "api_socialapiclient_socialapiclient_get": ".get()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L336 | neighbors=[SocialApiClient, .fetchPublicKeys(), .signRequest(), .getAllPlayerNames(), .getBlockList(), .getFriendList()]
- "bukkitrunnable": "BukkitRunnable" | kind=code-symbol | neighbors=[ActionBarAPI.java, PlayersConfigManager.java, MySQLConnection.java, InventoryEditPositionManager.java, CommandJobManager.java, InventoryEditListener.java]
- "commands_bmcvcommand_bmcvcommand_createcommand": ".createCommand()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/commands/BMCVCommand.java:L34 | neighbors=[BMCVCommand, .handleCleanup(), .handleErrors(), .handleFetch(), .handleHelp(), .handleReload()]
- "commands_mailcommand_mailcommand": "MailCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/MailCommand.java:L15 | neighbors=[MailCommand.java, BharatMCSocial, .execute(), .handleClear(), .handleInbox(), .handleSend()]
- "commands_reportcommand": "ReportCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ReportCommand.java:L1 | neighbors=[BharatMCSocial, ReportCommand, Player, SimpleCommand, 756b8cd docs: add comprehensive documen…, BharatCore]
- "configs_inventoryconfigmanager_inventoryconfigmanager": "InventoryConfigManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/InventoryConfigManager.java:L14 | neighbors=[InventoryConfigManager.java, CommonConfig, .checkAndFix(), .checkClickCommands(), .configure(), .getConfig()]
- "configs_kitsconfigmanager": "KitsConfigManager.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/KitsConfigManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, CommonConfig, KitsConfigManager, FileConfiguration, Kit, KitAction]
- "configs_kitsconfigmanager_kitsconfigmanager": "KitsConfigManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/KitsConfigManager.java:L15 | neighbors=[KitsConfigManager.java, .createFiles(), .getActions(), .getKitFromConfig(), .KitsConfigManager(), .loadConfigs()]
- "database_redismanager_redismanager_withcommands": ".withCommands()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L68 | neighbors=[RedisManager, .canSwitchMode(), .claimOwnership(), .deleteSessionIfOwner(), .getOwner(), .getSessionData()]
- "dependencies_metrics_customchart": "CustomChart" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L435 | neighbors=[Metrics.java, AdvancedBarChart, AdvancedPie, .CustomChart(), .getChartData(), .getRequestJsonObject()]
- "dependencies_metrics_jsonobjectbuilder_build": ".build()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L862 | neighbors=[.getChartData(), .getChartData(), .getRequestJsonObject(), .getChartData(), JsonObjectBuilder, .toString()]
- "dependencies_metrics_metricsbase": "MetricsBase" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L188 | neighbors=[Metrics.java, CustomChart, .addCustomChart(), .checkRelocation(), .compress(), .MetricsBase()]
- "error_errorhandler_errorhandler_handleerror": ".handleError()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L73 | neighbors=[ErrorHandler, .handleConfigurationError(), .getStackTrace(), .incrementCount(), .setLastError(), getDescription()]
- "exceptions_apiexception_apiexception": "ApiException" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/exceptions/ApiException.java:L8 | neighbors=[ApiException.java, Exception, .ApiException(), .getCurrentBalance(), .getErrorData(), .getErrorMessage()]
- "gui_guimanager_guimanager_handleclick": ".handleClick()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L246 | neighbors=[GuiManager, .isBountyPage(), .openBounties(), .openHistory(), .openHunters(), .openMain()]
- "hooks_excellentcrateshook_excellentcrateshook": "ExcellentCratesHook" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/hooks/ExcellentCratesHook.java:L15 | neighbors=[ExcellentCratesHook.java, BharatSync, .ExcellentCratesHook(), .giveCrate(), .giveKey(), .giveKeyOffline()]
- "hooks_playerkits2hook_playerkits2hook": "PlayerKits2Hook" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/hooks/PlayerKits2Hook.java:L22 | neighbors=[PlayerKits2Hook.java, BharatSync, .getKitItems(), .getKitNames(), .giveKit(), .initialize()]
- "impl_logincommand": "LoginCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/LoginCommand.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BaseAuthCommand, BharatLogin, LoginCommand, Player, 101d30f Optimize reflection, fix concur…]
- "item_kititembookdata_kititembookdata": "KitItemBookData" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemBookData.java:L6 | neighbors=[KitItemBookData.java, .clone(), .getAuthor(), .getGeneration(), .getPages(), .getTitle()]
- "item_kititemcustommodelcomponentdata_kititemcustommodelcomponentdata": "KitItemCustomModelComponentData" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemCustomModelComponentData.java:L6 | neighbors=[KitItemCustomModelComponentData.java, .clone(), .getColors(), .getFlags(), .getFloats(), .getStrings()]
- "listeners_playerjoinlistener": "PlayerJoinListener.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/listeners/PlayerJoinListener.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatSync, BMCCoinApiClient, CommandJobManager, JsonObject, Listener]
- "login_bharatlogin_bharatlogin_getmap": ".getMap()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1918 | neighbors=[BharatLogin, .applyGracePeriodIfEligible(), .doPreLogin(), .getAuthFallbackServers(), .isAuthFallbackEnabled(), .isEmbeddedAuthEnabled()]
- "login_bharatlogin_bharatlogin_getplayer": ".getPlayer()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2283 | neighbors=[BharatLogin, .checkAlreadyOnline(), .isPlayerInLimbo(), .onChat(), .onKickedFromServer(), .onLogin()]
- "managers_playerdatamanager": "PlayerDataManager.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, FileConfiguration, PlayerDataManager, MySQLConnection, Player, PlayerData]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-006.json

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
