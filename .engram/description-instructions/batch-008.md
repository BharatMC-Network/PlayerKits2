# Node Description Batch 9 of 115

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

- "managers_migrationmanager": "MigrationManager.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MigrationManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, KitItem, KitItemSkullData, KitsConfigManager, MigrationManager, PlayerKits2]
- "messages_backendmessagesender": "BackendMessageSender.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, MessageManager, BackendMessageSender, Player, Plugin, 166e706 Fix missing listener block for …]
- "messages_messagemanager_messagemanager": "MessageManager" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageManager.java:L10 | neighbors=[MessageManager.java, .addMessage(), .clearMessages(), .formatMessageWithPlaceholderAPI(), .getAvailableKeys(), .getMessage()]
- "model_contract_contract": "Contract" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Contract.java:L5 | neighbors=[Contract.java, .Contract(), .getBonus(), .getExpiresAt(), .getHunterId(), .getId()]
- "model_playerdatakit_playerdatakit": "PlayerDataKit" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerDataKit.java:L3 | neighbors=[PlayerDataKit.java, .getCooldown(), .getName(), .isBought(), .isOneTime(), .PlayerDataKit()]
- "pluginconfig": "PluginConfig" | kind=code-symbol | neighbors=[CoinFlipPlugin.java, CoinFlipPlugin, CoinFlipCommand.java, CoinFlipCommand, GuiManager.java, GuiManager]
- "presentation_authpresentationmanager": "AuthPresentationManager.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/AuthPresentationManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatLogin, AuthPresentationManager, AuthState(), getFilename(), 67962b1 clean: completely purge present…]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_writevarint": ".writeVarInt()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L499 | neighbors=[AbstractProtocolAdapter, .createChunkBatchFinished(), .createEmptyChunk(), .createHeldItemSlot(), .createOpenBook(), .createOpenScreen()]
- "protocol_modern1212protocoladapter": "Modern1212ProtocolAdapter.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern1212ProtocolAdapter.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ByteBuf, Modern1212ProtocolAdapter, ProtocolVersion, 5b9f34e Fix ItemFrame entity IDs, metad…, 84960bb Fix 1.21.2-1.21.4 held_item_slo…]
- "protocol_preconfigprotocoladapter": "PreConfigProtocolAdapter.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/PreConfigProtocolAdapter.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ByteBuf, PreConfigProtocolAdapter, ProtocolVersion, 44f2d67 fix(login): resolve auth-limbo …, 5b9f34e Fix ItemFrame entity IDs, metad…]
- "scheduledtask": "ScheduledTask" | kind=code-symbol | neighbors=[EmbeddedAuthCoordinator.java, EmbeddedAuthCoordinator, BharatLogin, VelocityMessageSender.java, FoliaSchedulerImpl.java, ServerAnalyticsTask]
- "service_coinflipmanager_coinflipmanager_reserveforjoin": ".reserveForJoin()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L117 | neighbors=[CoinFlipManager, .isOnCooldown(), .play(), .saveActiveFlips(), .failed(), .insufficientFunds()]
- "service_coinflipmanager_coinflipmanager_saveactiveflips": ".saveActiveFlips()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L411 | neighbors=[CoinFlipManager, .cancel(), .cancelAllFor(), .create(), .finish(), .loadActiveFlips()]
- "service_trackingservice_trackingservice": "TrackingService" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/TrackingService.java:L19 | neighbors=[TrackingService.java, BmcBountyPlugin, BossBar, .removeBar(), .start(), .stop()]
- "tabcompleter": "TabCompleter" | kind=code-symbol | neighbors=[MainCommand.java, MainCommand, BountyCommand.java, BountyCommand, CoinFlipCommand.java, CoinFlipCommand]
- "tests_test_catalog_refresh_catalogrefreshtest_font_args": ".font_args()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_catalog_refresh.py:L35 | neighbors=[CatalogRefreshTest, .test_catalog_cross_check_uses_explicit…, .test_catalog_rejects_bool_rank_duplica…, .test_exclusion_sources_match_offline_v…, .test_explicit_license_exclusion_is_rep…, .test_font_refresh_fails_closed_on_conc…]
- "tests_test_native_desktop_stack_freshness_testnativedesktopstackfreshness": "TestNativeDesktopStackFreshness" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_native_desktop_stack_freshness.py:L30 | neighbors=[test_native_desktop_stack_freshness.py, .test_current_mobile_contracts(), .test_current_threejs_uses_supported_mo…, .test_deprecated_symbols_are_not_recomm…, .test_high_impact_rows_use_official_sou…, .test_migration_intent_returns_current_…]
- "tests_test_style_taxonomy_teststyletaxonomy": "TestStyleTaxonomy" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_style_taxonomy.py:L24 | neighbors=[test_style_taxonomy.py, .setUpClass(), .test_claim_fields_use_controlled_non_g…, .test_curated_state_distribution_is_exp…, .test_deprecated_rows_never_appear_in_g…, .test_every_style_name_and_alias_has_a_…]
- "utils_actionutils_actionutils": "ActionUtils" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ActionUtils.java:L20 | neighbors=[ActionUtils.java, .actionbar(), .closeInventory(), .consoleCommand(), .firework(), .getSoundByName()]
- "actionbar_actionbarapi": "ActionBarAPI.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/libs/actionbar/ActionBarAPI.java:L1 | neighbors=[ActionBarAPI, MessagesManager, Method, Player, PlayerKits2, 756b8cd docs: add comprehensive documen…]
- "broadcast_broadcastmanager": "BroadcastManager.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L1 | neighbors=[BharatSync, BroadcastManager, CachedEvent, FileConfiguration, MiniMessage, WrappedTask]
- "chatcolor": "ChatColor" | kind=code-symbol | neighbors=[StaffProofCommand.java, PluginConfig.java, InventoryEditListener.java, MessagesManager.java, PinataConfigManager.java, PinataManager.java]
- "command_authcommand_authcommand_resolveuuid": ".resolveUUID()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L1125 | neighbors=[AuthCommand, .handle2FAOff(), .handleAlts(), .handleForceAccountType(), .handleForceBlacklist(), .handleForceChangePassword()]
- "command_baseauthcommand": "BaseAuthCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/BaseAuthCommand.java:L1 | neighbors=[BharatLogin, BaseAuthCommand, Player, SimpleCommand, 756b8cd docs: add comprehensive documen…, 8020bf4 feat(core): implement vanish pr…]
- "commands_friendcommand_friendcommand_execute": ".execute()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/FriendCommand.java:L26 | neighbors=[FriendCommand, .handleAccept(), .handleAdd(), .handleDeny(), .handleList(), .handleOnline()]
- "commit:repo:github.com/brdshado/BharatMC@101d30fe56ba630211eb5c3f6874960b7b005b0e": "101d30f Optimize reflection, fix concurrency starvation, and recursive CTE limi…" | kind=Commit | source=git | neighbors=[BharatMC, 417f204 Fix NoClassDefFoundError by rem…, 2c42749 chore: purge remaining MySQL re…, DatabaseManager.java, LoginCommand.java, RegisterCommand.java]
- "commit:repo:github.com/brdshado/BharatMC@57f7de0f9de9a0a98b85968a3c45a42909f580b4": "57f7de0 Phase 2A: BharatMCSocial - Lettuce Redis client, grp:velocity consumer,…" | kind=Commit | source=git | neighbors=[BharatMC, 2a26f59 chore(submodule): update bmc po…, 8020bf4 feat(core): implement vanish pr…, SocialConfig.java, SocialEventEnvelope.java, SocialRedisManager.java]
- "commit:repo:github.com/brdshado/BharatMC@912c1f1726371c0ac750a4959feb05ec36779e92": "912c1f1 fix(login): link official geyser/floodgate api and fix cracked player l…" | kind=Commit | source=git | neighbors=[48af006 Update bmc submodule reference, BharatMC, b987de9 update(bmc): sync latest live t…, build.gradle, BaseAuthCommand.java, PlayerTrackingListener.java]
- "commit:repo:github.com/brdshado/BharatMC@e8bab6a7f6d4dfe97e7674f3f812a9ece0a93de4": "e8bab6a Update AuthUtils for multiple JPremium SHA256 formats" | kind=Commit | source=git | neighbors=[b228fc5 Sync: SEO improvements and vari…, BharatMC, c8edcde Fix VoteReminder async and use …, BharatLoginProviderImpl.java, build.gradle, AuthCommand.java]
- "commonconfig": "CommonConfig" | kind=code-symbol | neighbors=[DataFolderConfigManager.java, InventoryConfigManager.java, InventoryConfigManager, KitsConfigManager.java, MainConfigManager.java, MainConfigManager]
- "config_configmanager_configmanager_getverificationconfig": ".getVerificationConfig()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L801 | neighbors=[ConfigManager, .getVerificationCodeExpirationMinutes(), .getVerificationCodeLength(), .loadVerificationConfig(), .getVerificationMaxAttempts(), .getVerificationReminderInterval()]
- "config_configmanager_configmanager_loadconfig": ".loadConfig()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L94 | neighbors=[ConfigManager, .autoMerge(), .checkConfigVersion(), .copyDefaultConfigFromResources(), .loadCoinsConfig(), .loadConfigFile()]
- "configs_messagesconfigmanager_messagesconfigmanager": "MessagesConfigManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/MessagesConfigManager.java:L13 | neighbors=[MessagesConfigManager.java, CommonConfig, .checkUpdate(), .configure(), .getConfig(), .MessagesConfigManager()]
- "configs_playersconfigmanager": "PlayersConfigManager.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/PlayersConfigManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, CommonConfig, PlayersConfigManager, FileConfiguration, PlayerData, PlayerDataKit]
- "configs_playersconfigmanager_playersconfigmanager": "PlayersConfigManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/PlayersConfigManager.java:L16 | neighbors=[PlayersConfigManager.java, .createFiles(), .loadConfig(), .loadConfigs(), .PlayersConfigManager(), .resetKitForAllPlayers()]
- "core_servicelocator": "ServiceLocator.java" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/core/ServiceLocator.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ApiClient, BharatSyncVelocity, CommandJobManager, ConfigManager, ConnectionPoolManager]
- "dependencies_metrics_metrics": "Metrics" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L64 | neighbors=[Metrics.java, .addCustomChart(), .appendPlatformData(), .appendServiceData(), .getPlayerAmount(), .Metrics()]
- "edit_inventoryeditdisplaymanager_inventoryeditdisplaymanager": "InventoryEditDisplayManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditDisplayManager.java:L22 | neighbors=[InventoryEditDisplayManager.java, .clickInventory(), .getKitActionsFromType(), .getKitDisplayItemFromType(), .InventoryEditDisplayManager(), .openInventory()]
- "edit_inventoryeditrequirementsmanager_inventoryeditrequirementsmanager": "InventoryEditRequirementsManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditRequirementsManager.java:L19 | neighbors=[InventoryEditRequirementsManager.java, .clickInventory(), .clickPrice(), .InventoryEditRequirementsManager(), .openInventory(), .setOneTimeRequirements()]
- "embedded_embeddedauthpacketcodec": "EmbeddedAuthPacketCodec.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthPacketCodec.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ByteBuf, EmbeddedAuthPacketCodec, ProtocolAdapter, ProtocolVersion, 89322c9 fix(core): migrate to native pr…]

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
