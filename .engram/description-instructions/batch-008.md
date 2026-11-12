# Node Description Batch 9 of 127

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

- "hooks_bharatcorehook": "BharatCoreHook.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/hooks/BharatCoreHook.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatSync, BharatCoreHook, ItemStack, Method, Player]
- "http_bmccoinapiclient": "BMCCoinApiClient.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/http/BMCCoinApiClient.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ApiException, ConfigManager, Gson, BMCCoinApiClient, HttpClient]
- "internal_givekitinstructions_givekitinstructions": "GiveKitInstructions" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/GiveKitInstructions.java:L3 | neighbors=[GiveKitInstructions.java, .GiveKitInstructions(), .isFromCommand(), .isIgnorePermission(), .isIgnoreRequirements(), .isRequirementsSatisfied()]
- "internal_playerkitsmessageresult_playerkitsmessageresult": "PlayerKitsMessageResult" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/internal/PlayerKitsMessageResult.java:L3 | neighbors=[PlayerKitsMessageResult.java, .error(), .getMessage(), .isError(), .isProceedToBuy(), .PlayerKitsMessageResult()]
- "jobs_orderinfo_orderinfo": "OrderInfo" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/OrderInfo.java:L10 | neighbors=[OrderInfo.java, CommandJob, .getAmount(), .getCommands(), .getItemsDisplay(), .getOrderId()]
- "listeners_inventoryeditlistener": "InventoryEditListener.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/listeners/InventoryEditListener.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, InventoryEditManager, InventoryPlayer, Listener, InventoryEditListener, Player]
- "listeners_playerjoinlistener_playerjoinlistener": "PlayerJoinListener" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/listeners/PlayerJoinListener.java:L22 | neighbors=[PlayerJoinListener.java, BharatSync, BMCCoinApiClient, CommandJobManager, Listener, .isApiCallAllowed()]
- "login_bharatlogin_bharatlogin_getlimboservername": ".getLimboServerName()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1996 | neighbors=[BharatLogin, .captureToLimbo(), .findInitialServer(), .findServer(), .isPlayerInLimbo(), .onKickedFromServer()]
- "managers_inventoryrequirementsmanager": "InventoryRequirementsManager.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryRequirementsManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, InventoryPlayer, ItemMeta, ItemStack, Kit, KitRequirements]
- "managers_migrationmanager": "MigrationManager.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MigrationManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, KitItem, KitItemSkullData, KitsConfigManager, MigrationManager, PlayerKits2]
- "managers_playercachemanager": "PlayerCacheManager.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/PlayerCacheManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, cff486a feat(perks): add zero-lag /getp…, efb57cb feat(social): tier-prioritized …, BharatMCSocial, Logger, PlayerCacheManager]
- "managers_playercachemanager_playercachemanager": "PlayerCacheManager" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/PlayerCacheManager.java:L25 | neighbors=[PlayerCacheManager.java, BharatMCSocial, Logger, .getPrioritizedSuggestions(), .getSuggestions(), .PlayerCacheManager()]
- "messages_backendmessagesender": "BackendMessageSender.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, MessageManager, BackendMessageSender, Player, Plugin, 166e706 Fix missing listener block for …]
- "messages_messagemanager_messagemanager": "MessageManager" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageManager.java:L10 | neighbors=[MessageManager.java, .addMessage(), .clearMessages(), .formatMessageWithPlaceholderAPI(), .getAvailableKeys(), .getMessage()]
- "model_contract_contract": "Contract" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Contract.java:L5 | neighbors=[Contract.java, .Contract(), .getBonus(), .getExpiresAt(), .getHunterId(), .getId()]
- "model_playerdatakit_playerdatakit": "PlayerDataKit" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerDataKit.java:L3 | neighbors=[PlayerDataKit.java, .getCooldown(), .getName(), .isBought(), .isOneTime(), .PlayerDataKit()]
- "patch_checkout_lines": "patch_checkout_lines.js" | kind=code-symbol | source=patch_checkout_lines.js:L1 | neighbors=[9265454 feat(store): debounce reward re…, catchOrderIdx, catchPayUIdx, content, effectIdx, fs]
- "pluginconfig": "PluginConfig" | kind=code-symbol | neighbors=[CoinFlipPlugin.java, CoinFlipPlugin, CoinFlipCommand.java, CoinFlipCommand, GuiManager.java, GuiManager]
- "presentation_authpresentationmanager": "AuthPresentationManager.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/AuthPresentationManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatLogin, AuthPresentationManager, AuthState(), getFilename(), 67962b1 clean: completely purge present…]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_writevarint": ".writeVarInt()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L499 | neighbors=[AbstractProtocolAdapter, .createChunkBatchFinished(), .createEmptyChunk(), .createHeldItemSlot(), .createOpenBook(), .createOpenScreen()]
- "protocol_modern12111protocoladapter": "Modern12111ProtocolAdapter.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern12111ProtocolAdapter.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, 9265454 feat(store): debounce reward re…, ByteBuf, Modern12111ProtocolAdapter, ProtocolVersion, 5b9f34e Fix ItemFrame entity IDs, metad…]
- "protocol_preconfigprotocoladapter": "PreConfigProtocolAdapter.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/PreConfigProtocolAdapter.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ByteBuf, PreConfigProtocolAdapter, ProtocolVersion, 44f2d67 fix(login): resolve auth-limbo …, 5b9f34e Fix ItemFrame entity IDs, metad…]
- "service_coinflipmanager_coinflipmanager_reserveforjoin": ".reserveForJoin()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L117 | neighbors=[CoinFlipManager, .isOnCooldown(), .play(), .saveActiveFlips(), .failed(), .insufficientFunds()]
- "service_coinflipmanager_coinflipmanager_saveactiveflips": ".saveActiveFlips()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L411 | neighbors=[CoinFlipManager, .cancel(), .cancelAllFor(), .create(), .finish(), .loadActiveFlips()]
- "service_trackingservice_trackingservice": "TrackingService" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/TrackingService.java:L19 | neighbors=[TrackingService.java, BmcBountyPlugin, BossBar, .removeBar(), .start(), .stop()]
- "tabcompleter": "TabCompleter" | kind=code-symbol | neighbors=[MainCommand.java, MainCommand, BountyCommand.java, BountyCommand, CoinFlipCommand.java, CoinFlipCommand]
- "tests_test_catalog_refresh_catalogrefreshtest_font_args": ".font_args()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_catalog_refresh.py:L35 | neighbors=[CatalogRefreshTest, .test_catalog_cross_check_uses_explicit…, .test_catalog_rejects_bool_rank_duplica…, .test_exclusion_sources_match_offline_v…, .test_explicit_license_exclusion_is_rep…, .test_font_refresh_fails_closed_on_conc…]
- "tests_test_native_desktop_stack_freshness_testnativedesktopstackfreshness": "TestNativeDesktopStackFreshness" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_native_desktop_stack_freshness.py:L30 | neighbors=[test_native_desktop_stack_freshness.py, .test_current_mobile_contracts(), .test_current_threejs_uses_supported_mo…, .test_deprecated_symbols_are_not_recomm…, .test_high_impact_rows_use_official_sou…, .test_migration_intent_returns_current_…]
- "tests_test_style_taxonomy_teststyletaxonomy": "TestStyleTaxonomy" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_style_taxonomy.py:L24 | neighbors=[test_style_taxonomy.py, .setUpClass(), .test_claim_fields_use_controlled_non_g…, .test_curated_state_distribution_is_exp…, .test_deprecated_rows_never_appear_in_g…, .test_every_style_name_and_alias_has_a_…]
- "utils_actionutils_actionutils": "ActionUtils" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ActionUtils.java:L20 | neighbors=[ActionUtils.java, .actionbar(), .closeInventory(), .consoleCommand(), .firework(), .getSoundByName()]
- "actionbar_actionbarapi": "ActionBarAPI.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/libs/actionbar/ActionBarAPI.java:L1 | neighbors=[ActionBarAPI, MessagesManager, Method, Player, PlayerKits2, 756b8cd docs: add comprehensive documen…]
- "api_socialapiclient": "SocialApiClient.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L1 | neighbors=[SocialApiClient, Gson, Logger, SocialConfig, 756b8cd docs: add comprehensive documen…, 9265454 feat(store): debounce reward re…]
- "broadcast_broadcastmanager": "BroadcastManager.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L1 | neighbors=[BharatSync, BroadcastManager, CachedEvent, FileConfiguration, MiniMessage, WrappedTask]
- "chatcolor": "ChatColor" | kind=code-symbol | neighbors=[StaffProofCommand.java, PluginConfig.java, InventoryEditListener.java, MessagesManager.java, PinataConfigManager.java, PinataManager.java]
- "cluster_clustercoordinator": "ClusterCoordinator.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/cluster/ClusterCoordinator.java:L1 | neighbors=[BharatLogin, ClusterCoordinator, JsonObject, LegacyComponentSerializer, Logger, Player]
- "command_authcommand_authcommand_resolveuuid": ".resolveUUID()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L1125 | neighbors=[AuthCommand, .handle2FAOff(), .handleAlts(), .handleForceAccountType(), .handleForceBlacklist(), .handleForceChangePassword()]
- "command_baseauthcommand": "BaseAuthCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/BaseAuthCommand.java:L1 | neighbors=[BharatLogin, BaseAuthCommand, Player, SimpleCommand, 756b8cd docs: add comprehensive documen…, 8020bf4 feat(core): implement vanish pr…]
- "commands_friendcommand_friendcommand_execute": ".execute()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/FriendCommand.java:L26 | neighbors=[FriendCommand, .handleAccept(), .handleAdd(), .handleDeny(), .handleList(), .handleOnline()]
- "commands_linkcommand": "LinkCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/LinkCommand.java:L1 | neighbors=[BharatMCSocial, LinkCommand, Player, SimpleCommand, 756b8cd docs: add comprehensive documen…, 9265454 feat(store): debounce reward re…]
- "commands_linkcommand_linkcommand": "LinkCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/LinkCommand.java:L16 | neighbors=[LinkCommand.java, BharatMCSocial, .execute(), .fallbackToRedis(), .hasPermission(), .LinkCommand()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-008.json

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
