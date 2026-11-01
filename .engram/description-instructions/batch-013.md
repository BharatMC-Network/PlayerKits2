# Node Description Batch 14 of 119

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

- "listener_combatlistener": "CombatListener.java" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/CombatListener.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BmcBountyPlugin, Listener, CombatListener, Player, 85d4ed9 Add Data Import/Export feature]
- "listener_playerlistener": "PlayerListener.java" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/PlayerListener.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BmcBountyPlugin, Listener, PlayerListener, Player, Scheduler]
- "listeners_inventoryeditlistener_inventoryeditlistener": "InventoryEditListener" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/listeners/InventoryEditListener.java:L18 | neighbors=[InventoryEditListener.java, Listener, .clickInventory(), .closeInventory(), .InventoryEditListener(), .onChat()]
- "listeners_voteremindermanager": "VoteReminderManager.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/listeners/VoteReminderManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatSync, JsonObject, Listener, VoteReminderManager, Player]
- "login_bharatlogin_bharatlogin_fetchpremiumuuid": ".fetchPremiumUUID()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L781 | neighbors=[BharatLogin, .doPreLogin(), .debug(), .queryAshcon(), .queryMojangAPI(), .queryPlayerDB()]
- "login_bharatlogin_bharatlogin_onplayerchooseinitialserver": ".onPlayerChooseInitialServer()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1306 | neighbors=[BharatLogin, .debug(), .findInitialServer(), .getLimboServerName(), .getPlayer(), .isEmbeddedAuthEnabled()]
- "login_bharatlogin_bharatlogin_onplayerdisconnect": ".onPlayerDisconnect()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1142 | neighbors=[BharatLogin, .cancelExternalLimboTimeout(), .debug(), .getMap(), .getPlayer(), .isPlayerInLimbo()]
- "login_bharatlogin_bharatlogin_onserverconnected": ".onServerConnected()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1650 | neighbors=[BharatLogin, .cancelExternalLimboTimeout(), .getLimboServerName(), .getPlayer(), .isEmbeddedAuthEnabled(), .isPlayerInLimbo()]
- "managers_dependencymanager_dependencymanager": "DependencyManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/DependencyManager.java:L8 | neighbors=[DependencyManager.java, Economy, .DependencyManager(), .getVaultEconomy(), .isPaper(), .isPlaceholderAPI()]
- "managers_friendmanager": "FriendManager.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/FriendManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Cache, JsonArray, Logger, FriendManager, SocialApiClient]
- "managers_inventorymanager_inventorymanager_openinventory": ".openInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L82 | neighbors=[InventoryManager, .clickOnKitItem(), .clickOnOpenInventoryItem(), .getInventory(), .setItemActions(), .setKit()]
- "managers_mailmanager_mailmanager": "MailManager" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MailManager.java:L11 | neighbors=[MailManager.java, Logger, .clearInbox(), .getInbox(), .MailManager(), .markAllRead()]
- "managers_migrationmanager_migrationmanager": "MigrationManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MigrationManager.java:L18 | neighbors=[MigrationManager.java, .getDisplayItem(), .migrate(), .migrateKits(), .migratePlayers(), .MigrationManager()]
- "offlineplayer": "OfflinePlayer" | kind=code-symbol | neighbors=[BountyCommand.java, EconomyHook.java, GuiManager.java, LegacyPlaceholderExpansion.java, BountyService.java, CoinFlipManager.java]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getleaderboardplaceholder": ".getLeaderboardPlaceholder()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L891 | neighbors=[ComprehensivePlaceholderExpansion, .getMonthlyDonator(), .getRecentDonor(), .getTopCoinHolder(), .getTopDonator(), .getTopVoter()]
- "placeholders_placeholdermanager_placeholdermanager_replacebmcplaceholders": ".replaceBMCPlaceholders()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L82 | neighbors=[PlaceholderManager, .getPlayerBalance(), .getPlayerPackages(), .getPlayerRank(), .getServerTotalCoins(), .getTotalPlayersWithCoins()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_createsetslotwrittenbook": ".createSetSlotWrittenBook()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L877 | neighbors=[AbstractProtocolAdapter, .getSetSlotPacketId(), .writeVarInt(), .writeWrittenBookContentComponent(), .writeWrittenBookNbt(), .writtenBookContentComponentTypeId()]
- "protocol_classicprotocoladapter": "ClassicProtocolAdapter.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ClassicProtocolAdapter.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ByteBuf, ClassicProtocolAdapter, ProtocolVersion, b420254 Fix 1.21.11 Auth-Limbo visual p…, c3dabcb fix(protocol): remove redundant…]
- "protocol_legacyprotocoladapter": "LegacyProtocolAdapter.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/LegacyProtocolAdapter.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ByteBuf, LegacyProtocolAdapter, ProtocolVersion, b420254 Fix 1.21.11 Auth-Limbo visual p…, c3dabcb fix(protocol): remove redundant…]
- "protocol_presentationpacketbuilder_presentationpacketbuilder": "PresentationPacketBuilder" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/PresentationPacketBuilder.java:L10 | neighbors=[PresentationPacketBuilder.java, .createItemFrameMetadataPacket(), .createItemFrameSpawnPacket(), .createMapDataPacket(), .getFilledMapItemId(), .getMapIdComponentType()]
- "protocol_protocolcompatibilityinspectiontest_protocolcompatibilityinspectiontest": "ProtocolCompatibilityInspectionTest" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/embedded/protocol/ProtocolCompatibilityInspectionTest.java:L16 | neighbors=[ProtocolCompatibilityInspectionTest.java, .inspect113PacketMappings(), .supportedVersions(), .testModern1212PacketIdIntegrity(), .testPacket(), .testPlayPacketsAgainstVelocityDecoder()]
- "redis_socialstreamconsumer": "SocialStreamConsumer.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, f95cf5d feat(social): shared redis conn…, Logger, SocialStreamConsumer, SocialConfig, 57f7de0 Phase 2A: BharatMCSocial - Lett…]
- "routing_externallimboroutingtest": "ExternalLimboRoutingTest.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/routing/ExternalLimboRoutingTest.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Method, Player, RegisteredServer, ExternalLimboRoutingTest, ServerInfo]
- "scripts_core_suggest_terms": "_suggest_terms()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L483 | neighbors=[core.py, Nearest known vocabulary terms for a qu…, search(), search_stack(), .tokenize(), .vocabulary()]
- "scripts_design_system_format_ascii_box": "format_ascii_box()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L665 | neighbors=[design_system.py, ansi_ljust(), hex_to_ansi(), _mode_support_labels(), section_header(), generate_design_system()]
- "scripts_design_system_generate_design_system": "generate_design_system()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L944 | neighbors=[design_system.py, DesignSystemGenerator, .generate(), format_ascii_box(), format_markdown(), persist_design_system()]
- "scripts_design_system_persist_design_system": "persist_design_system()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L1020 | neighbors=[design_system.py, generate_design_system(), format_master_md(), format_page_override_md(), safe_slug(), _write_persisted_file()]
- "scripts_validate_data_check_font_catalog": "_check_font_catalog()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L529 | neighbors=[validate_data.py, _check_catalog_contract(), _catalog_date(), _font_families(), _imported_weights(), _split()]
- "scripts_validate_data_check_provenance": "_check_provenance()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L900 | neighbors=[validate_data.py, _valid_catalog_source_key(), _valid_confidence(), _valid_dataset_source_key(), _valid_date(), _valid_provenance_source()]
- "scripts_validate_data_check_typography_contract": "_check_typography_contract()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L468 | neighbors=[validate_data.py, _check_core_data_contract(), _configured_font_names(), _declared_weights(), _font_families(), _font_names()]
- "service_coinflipmanager_coinflipmanager_refund": ".refund()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L325 | neighbors=[CoinFlipManager, .cancel(), .cancelAllFor(), .create(), .loadActiveFlips(), .loadAndRefundPreviousFlips()]
- "tests_test_data_contracts_testgeneratedcatalogcontract": "TestGeneratedCatalogContract" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_data_contracts.py:L355 | neighbors=[test_data_contracts.py, DesignSystemGenerator, .load_json(), .test_canonical_catalogs_and_provenance…, .test_curated_icon_and_summary_drift_fa…, .test_font_license_and_typography_drift…]
- "tests_test_data_contracts_testlandingandstackcontract": "TestLandingAndStackContract" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_data_contracts.py:L261 | neighbors=[test_data_contracts.py, DesignSystemGenerator, .test_dataset_provenance_scope_binds_re…, .test_landing_sections_use_one_delimite…, .test_provenance_rejects_bad_shapes_enu…, .test_provenance_sidecar_has_stable_sha…]
- "tests_test_design_system_mode": "test_design_system_mode.py" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_design_system_mode.py:L1 | neighbors=[756b8cd docs: add comprehensive documen…, TestAntiPatternGating, TestEndToEndCoherence, TestLightResultOutputCoherence, TestLuminance, TestModeResolution]
- "tests_test_design_system_mode_testpaletteselection": "TestPaletteSelection" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_design_system_mode.py:L100 | neighbors=[test_design_system_mode.py, DesignSystemGenerator, .test_category_identity_wins_over_unrel…, .test_dark_mode_falls_back_to_top_hit_w…, .test_dark_mode_skips_light_palettes(), .test_empty_results()]
- "tests_test_relevance_evaluator_testthresholdgate": "TestThresholdGate" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_relevance_evaluator.py:L77 | neighbors=[test_relevance_evaluator.py, .test_manifest_binds_oracle_and_validat…, .test_manifest_rejects_missing_contract…, .test_manifest_rejects_non_finite_and_i…, .test_metric_sample_and_locked_case_fai…, .test_oracle_fingerprint_hashes_the_sel…]
- "util_items": "Items.java" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Items.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ItemMeta, ItemStack, Items, 85d4ed9 Add Data Import/Export feature, Material]
- "util_messagemanager_messagemanager_getbmcprefix": ".getBMCPrefix()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L640 | neighbors=[MessageManager, .getNestedValue(), .getMessage(), .getPrefixedMessage(), .getRawMessage(), .getRawMessageList()]
- "util_messagemanager_messagemanager_getnestedvalue": ".getNestedValue()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L670 | neighbors=[MessageManager, .getBMCPrefix(), .getMessage(), .getMessageList(), .getMessageNoPrefix(), .getRawMessage()]
- "util_messagemanager_messagemanager_replaceprefixplaceholders": ".replacePrefixPlaceholders()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L653 | neighbors=[MessageManager, .getMessage(), .getMessageList(), .getMessageNoPrefix(), .getRawMessage(), .getRawMessageList()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-013.json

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
