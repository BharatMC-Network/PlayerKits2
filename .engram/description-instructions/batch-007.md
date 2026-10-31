# Node Description Batch 8 of 115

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

- "scripts_design_system_designsystemgenerator_generate": ".generate()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L474 | neighbors=[DesignSystemGenerator, ._apply_reasoning(), ._extract_results(), ._multi_domain_search(), ._select_best_match(), _filter_anti_patterns_for_mode()]
- "scripts_validate_data_check_core_data_contract": "_check_core_data_contract()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L769 | neighbors=[validate_data.py, _check_app_interface_contract(), _check_chart_contract(), _check_color_contract(), _check_icon_contract(), _check_landing_claims()]
- "status_pluginstatus_pluginstatus": "PluginStatus" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/status/PluginStatus.java:L10 | neighbors=[PluginStatus.java, .getOnlinePlayers(), .getPlayerCount(), .getPluginType(), .getServerInfo(), .getServerName()]
- "sync_serveranalyticstask_serveranalyticstask": "ServerAnalyticsTask" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/sync/ServerAnalyticsTask.java:L16 | neighbors=[ServerAnalyticsTask.java, BharatLogin, ConcurrentLinkedQueue, JsonObject, ScheduledTask, .pushAnalytics()]
- "sync_storesyncmanager": "StoreSyncManager.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/sync/StoreSyncManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatLogin, JsonObject, Player, RegisteredServer, StatefulRedisPubSubConnection]
- "tests_test_core_data_quality_read_rows": "read_rows()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_core_data_quality.py:L34 | neighbors=[test_core_data_quality.py, .test_motion_recipes_offer_reduced_moti…, .test_native_and_web_target_sizes_remai…, .test_wcag_22_topics_have_explicit_rows…, .test_chart_risk_is_not_a_conformance_g…, .test_icon_semantics_are_explicit_and_i…]
- "util_messagemanager_messagemanager_getmessage": ".getMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L61 | neighbors=[MessageManager, .broadcastMessage(), .copyDefaultMessages(), .getBMCPrefix(), .getNestedValue(), .getPrefixedMessage()]
- "api_bharatloginproviderimpl": "BharatLoginProviderImpl.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProviderImpl.java:L1 | neighbors=[BharatLoginProviderImpl, BharatLogin, DatabaseManager, Player, RedisManager, 756b8cd docs: add comprehensive documen…]
- "api_bharatmcapiimpl": "BharatMCAPIImpl.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/api/BharatMCAPIImpl.java:L1 | neighbors=[BharatMCAPIImpl, BharatSync, BMCCoinApiClient, JavaPlugin, JsonObject, Player]
- "api_bharatmcapiimpl_bharatmcapiimpl": "BharatMCAPIImpl" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/api/BharatMCAPIImpl.java:L13 | neighbors=[BharatMCAPIImpl.java, .BharatMCAPIImpl(), .checkAccess(), .executeTransaction(), .getBalance(), .giveCoins()]
- "api_expansionplayerkits_expansionplayerkits": "ExpansionPlayerKits" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/api/ExpansionPlayerKits.java:L7 | neighbors=[ExpansionPlayerKits.java, .canRegister(), .ExpansionPlayerKits(), .getAuthor(), .getIdentifier(), .getVersion()]
- "api_socialapiclient_socialapiclient_get": ".get()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L325 | neighbors=[SocialApiClient, .fetchPublicKeys(), .signRequest(), .getAllPlayerNames(), .getBlockList(), .getFriendList()]
- "bharatcore": "BharatCore" | kind=code-symbol | neighbors=[BmcBountyPlugin.java, ReportCommand.java, ReportCommand, ExcellentCratesHook.java, ExcellentCratesHook, PinataConfigManager.java]
- "bmccoinapiclient": "BMCCoinApiClient" | kind=code-symbol | neighbors=[BharatMCAPIImpl.java, BharatMCAPIImpl, BMCCommand.java, BMCCommand, PlayerJoinListener.java, PlayerJoinListener]
- "coinflip_coinflipplugin": "CoinFlipPlugin.java" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/CoinFlipPlugin.java:L1 | neighbors=[CoinFlipPlugin, CoinFlipApi, CoinFlipManager, EconomyHook, GuiManager, JavaPlugin]
- "coinflipmanager": "CoinFlipManager" | kind=code-symbol | neighbors=[CoinFlipApi.java, CoinFlipApi, CoinFlipPlugin.java, CoinFlipPlugin, CoinFlipCommand.java, CoinFlipCommand]
- "commands_staffproofcommand": "StaffProofCommand.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/StaffProofCommand.java:L1 | neighbors=[BharatSync, CommandExecutor, StaffProofCommand, HttpClient, JsonObject, Player]
- "commit:repo:github.com/brdshado/BharatMC@5b9f34e4e4c1ce4502646f42d754885a54b3a4ae": "5b9f34e Fix ItemFrame entity IDs, metadata field indices, and Slot serializatio…" | kind=Commit | source=git | neighbors=[BharatMC, be2031a Fix 1.20.2-1.20.4 RegistryData …, d4183b8 Fix 1.20.2-1.21.4 LEVEL_CHUNK_W…, AbstractProtocolAdapter.java, Config1202ProtocolAdapter.java, Config1205ProtocolAdapter.java]
- "commit:repo:github.com/brdshado/BharatMC@6404f60f345f3a24d0d28484cc75c12dbfb0111d": "6404f60 feat(core): implement robust limbo failover, redis telemetry and glist …" | kind=Commit | source=git | neighbors=[47211af fix(analytics): accurately clas…, BharatMC, f18bed0 feat(ticketing): unified multi-…, GlistCommand.java, LoginCommand.java, RegisterCommand.java]
- "commit:repo:github.com/brdshado/BharatMC@d4183b81baea23a1f2a9f0071be6b689bab0bd9c": "d4183b8 Fix 1.20.2-1.21.4 LEVEL_CHUNK_WITH_LIGHT NBT decoding and add dynamic m…" | kind=Commit | source=git | neighbors=[c3dabcb fix(protocol): remove redundant…, BharatMC, 5b9f34e Fix ItemFrame entity IDs, metad…, EmbeddedAuthCoordinator.java, EmbeddedAuthSession.java, LoginCommand.java]
- "config_pluginconfig": "PluginConfig.java" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/config/PluginConfig.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, PluginConfig, DecimalFormat, FileConfiguration, JavaPlugin, 85d4ed9 Add Data Import/Export feature]
- "configs_datafolderconfigmanager_datafolderconfigmanager": "DataFolderConfigManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/DataFolderConfigManager.java:L10 | neighbors=[DataFolderConfigManager.java, .configure(), .createFiles(), .createFolder(), .DataFolderConfigManager(), .getConfigFile()]
- "configs_inventoryconfigmanager": "InventoryConfigManager.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/InventoryConfigManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, CommonConfig, InventoryConfigManager, FileConfiguration, ItemKitInventory, KitInventory]
- "core_servicelocator_servicelocator": "ServiceLocator" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/core/ServiceLocator.java:L21 | neighbors=[ServiceLocator.java, .clearServices(), .getInstance(), .getService(), .getServiceStats(), .hasService()]
- "database_mysqlconnection": "MySQLConnection.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/database/MySQLConnection.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, MySQLConnection, FileConfiguration, MessagesManager, PlayerData, PlayerDataKit]
- "edit_inventoryeditkititemsmanager_inventoryeditkititemsmanager": "InventoryEditKitItemsManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditKitItemsManager.java:L21 | neighbors=[InventoryEditKitItemsManager.java, .clickInventory(), .clickOffHand(), .InventoryEditKitItemsManager(), .openInventory(), .removeItemOffHand()]
- "embedded_embeddedauthcoordinator_embeddedauthcoordinator_onplayready": ".onPlayReady()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthCoordinator.java:L174 | neighbors=[EmbeddedAuthCoordinator, .cancelAuthTimeout(), .getServer(), .isAuthenticated(), .isInLimbo(), .releaseAndRedirect()]
- "gui_guimanager_guimanager_handleclick": ".handleClick()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L226 | neighbors=[GuiManager, .isBountyPage(), .openBounties(), .openHistory(), .openHunters(), .openMain()]
- "gui_guimanager_guimanager_openhistory": ".openHistory()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L163 | neighbors=[GuiManager, .handleClick(), .openBedrockHistory(), .openBedrockMain(), .contentSlots(), .decorate()]
- "guimanager": "GuiManager" | kind=code-symbol | neighbors=[BmcBountyPlugin.java, BmcBountyPlugin, CoinFlipPlugin.java, CoinFlipPlugin, BountyCommand.java, BountyCommand]
- "hooks_bharatcorehook": "BharatCoreHook.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/hooks/BharatCoreHook.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatSync, BharatCoreHook, ItemStack, Method, Player]
- "http_bmccoinapiclient": "BMCCoinApiClient.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/http/BMCCoinApiClient.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ApiException, ConfigManager, Gson, BMCCoinApiClient, HttpClient]
- "internal_givekitinstructions_givekitinstructions": "GiveKitInstructions" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/GiveKitInstructions.java:L3 | neighbors=[GiveKitInstructions.java, .GiveKitInstructions(), .isFromCommand(), .isIgnorePermission(), .isIgnoreRequirements(), .isRequirementsSatisfied()]
- "internal_playerkitsmessageresult_playerkitsmessageresult": "PlayerKitsMessageResult" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/PlayerKitsMessageResult.java:L3 | neighbors=[PlayerKitsMessageResult.java, .error(), .getMessage(), .isError(), .isProceedToBuy(), .PlayerKitsMessageResult()]
- "jobs_orderinfo_orderinfo": "OrderInfo" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/OrderInfo.java:L10 | neighbors=[OrderInfo.java, CommandJob, .getAmount(), .getCommands(), .getItemsDisplay(), .getOrderId()]
- "listeners_inventoryeditlistener": "InventoryEditListener.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/listeners/InventoryEditListener.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, InventoryEditManager, InventoryPlayer, Listener, InventoryEditListener, Player]
- "listeners_playerjoinlistener_playerjoinlistener": "PlayerJoinListener" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/listeners/PlayerJoinListener.java:L22 | neighbors=[PlayerJoinListener.java, BharatSync, BMCCoinApiClient, CommandJobManager, Listener, .isApiCallAllowed()]
- "login_bharatlogin_bharatlogin_getlimboservername": ".getLimboServerName()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1947 | neighbors=[BharatLogin, .captureToLimbo(), .findInitialServer(), .findServer(), .getMap(), .isPlayerInLimbo()]
- "login_bharatlogin_bharatlogin_getmap": ".getMap()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1869 | neighbors=[BharatLogin, .applyGracePeriodIfEligible(), .doPreLogin(), .getAuthFallbackServers(), .getLimboServerName(), .isAuthFallbackEnabled()]
- "managers_inventoryrequirementsmanager": "InventoryRequirementsManager.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryRequirementsManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, InventoryPlayer, ItemMeta, ItemStack, Kit, KitRequirements]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-007.json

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
