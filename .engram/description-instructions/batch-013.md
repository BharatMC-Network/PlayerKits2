# Node Description Batch 14 of 127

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

- "impl_crackedcommand": "CrackedCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/CrackedCommand.java:L1 | neighbors=[BaseAuthCommand, BharatLogin, CrackedCommand, Player, 756b8cd docs: add comprehensive documen…, 85d4ed9 Add Data Import/Export feature]
- "impl_premiumcommand": "PremiumCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/PremiumCommand.java:L1 | neighbors=[BaseAuthCommand, BharatLogin, PremiumCommand, Player, 756b8cd docs: add comprehensive documen…, 85d4ed9 Add Data Import/Export feature]
- "impl_twofactorcommand_twofactorcommand": "TwoFactorCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/TwoFactorCommand.java:L17 | neighbors=[TwoFactorCommand.java, BaseAuthCommand, .executeCommand(), .resolveSecret(), .sendFallbackQR(), .suggest()]
- "impl_unregistercommand": "UnregisterCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/UnregisterCommand.java:L1 | neighbors=[BaseAuthCommand, BharatLogin, UnregisterCommand, Player, 756b8cd docs: add comprehensive documen…, 85d4ed9 Add Data Import/Export feature]
- "integrations_kitintegrationmanager": "KitIntegrationManager.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitIntegrationManager.java:L1 | neighbors=[BharatSync, KitIntegrationManager, KitResult, Logger, Player, 756b8cd docs: add comprehensive documen…]
- "integrations_kitintegrationmanager_kitintegrationmanager": "KitIntegrationManager" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitIntegrationManager.java:L13 | neighbors=[KitIntegrationManager.java, BharatSync, .getAvailableKits(), .giveKit(), .isInventoryFull(), .KitIntegrationManager()]
- "item_kititembannerdata_kititembannerdata": "KitItemBannerData" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemBannerData.java:L6 | neighbors=[KitItemBannerData.java, .clone(), .getBaseColor(), .getPatterns(), .KitItemBannerData(), .setBaseColor()]
- "item_kititemtrimdata_kititemtrimdata": "KitItemTrimData" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemTrimData.java:L3 | neighbors=[KitItemTrimData.java, .clone(), .getMaterial(), .getPattern(), .KitItemTrimData(), .setMaterial()]
- "jobs_commandjobmanager_commandjobmanager_onplayerjoin": ".onPlayerJoin()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L914 | neighbors=[CommandJobManager, .buildSuccessMessageKey(), .checkPendingCommandsForPlayer(), .isVoteCommand(), .processCommandJob(), .getJob()]
- "jobs_commandjobmanager_offlineplayerjob": "OfflinePlayerJob" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1015 | neighbors=[CommandJobManager.java, CommandJob, .getJob(), .getQueuedTime(), .getRetryCount(), .incrementRetry()]
- "kitinventory": "KitInventory" | kind=code-symbol | neighbors=[MainCommand.java, InventoryConfigManager.java, InventoryEditPositionManager.java, InventoryManager.java, InventoryManager, KitsManager.java]
- "listener_combatlistener": "CombatListener.java" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/CombatListener.java:L1 | neighbors=[BmcBountyPlugin, Listener, CombatListener, Player, 756b8cd docs: add comprehensive documen…, 85d4ed9 Add Data Import/Export feature]
- "listener_playerlistener": "PlayerListener.java" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/PlayerListener.java:L1 | neighbors=[BmcBountyPlugin, Listener, PlayerListener, Player, Scheduler, 756b8cd docs: add comprehensive documen…]
- "listeners_inventoryeditlistener_inventoryeditlistener": "InventoryEditListener" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/listeners/InventoryEditListener.java:L18 | neighbors=[InventoryEditListener.java, Listener, .clickInventory(), .closeInventory(), .InventoryEditListener(), .onChat()]
- "listeners_voteremindermanager": "VoteReminderManager.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/listeners/VoteReminderManager.java:L1 | neighbors=[BharatSync, JsonObject, Listener, VoteReminderManager, Player, 756b8cd docs: add comprehensive documen…]
- "login_bharatlogin_bharatlogin_fetchpremiumuuid": ".fetchPremiumUUID()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L798 | neighbors=[BharatLogin, .doPreLogin(), .debug(), .queryAshcon(), .queryMojangAPI(), .queryPlayerDB()]
- "login_bharatlogin_bharatlogin_onplayerchooseinitialserver": ".onPlayerChooseInitialServer()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1398 | neighbors=[BharatLogin, .debug(), .findInitialServer(), .getLimboServerName(), .getPlayer(), .isEmbeddedAuthEnabled()]
- "managers_dependencymanager_dependencymanager": "DependencyManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/DependencyManager.java:L8 | neighbors=[DependencyManager.java, Economy, .DependencyManager(), .getVaultEconomy(), .isPaper(), .isPlaceholderAPI()]
- "managers_friendmanager": "FriendManager.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/FriendManager.java:L1 | neighbors=[Cache, JsonArray, Logger, FriendManager, SocialApiClient, 756b8cd docs: add comprehensive documen…]
- "managers_inventorymanager_inventorymanager_openinventory": ".openInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L82 | neighbors=[InventoryManager, .clickOnKitItem(), .clickOnOpenInventoryItem(), .getInventory(), .setItemActions(), .setKit()]
- "managers_mailmanager_mailmanager": "MailManager" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MailManager.java:L11 | neighbors=[MailManager.java, Logger, .clearInbox(), .getInbox(), .MailManager(), .markAllRead()]
- "managers_migrationmanager_migrationmanager": "MigrationManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MigrationManager.java:L18 | neighbors=[MigrationManager.java, .getDisplayItem(), .migrate(), .migrateKits(), .migratePlayers(), .MigrationManager()]
- "offlineplayer": "OfflinePlayer" | kind=code-symbol | neighbors=[BountyCommand.java, EconomyHook.java, GuiManager.java, LegacyPlaceholderExpansion.java, BountyService.java, CoinFlipManager.java]
- "patch_checkout_wallet_ui": "patch_checkout_wallet_ui.js" | kind=code-symbol | source=patch_checkout_wallet_ui.js:L1 | neighbors=[9265454 feat(store): debounce reward re…, content, discountSpanIdx, fs, isCRLF, lines]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getleaderboardplaceholder": ".getLeaderboardPlaceholder()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L891 | neighbors=[ComprehensivePlaceholderExpansion, .getMonthlyDonator(), .getRecentDonor(), .getTopCoinHolder(), .getTopDonator(), .getTopVoter()]
- "placeholders_placeholdermanager_placeholdermanager_replacebmcplaceholders": ".replaceBMCPlaceholders()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L82 | neighbors=[PlaceholderManager, .getPlayerBalance(), .getPlayerPackages(), .getPlayerRank(), .getServerTotalCoins(), .getTotalPlayersWithCoins()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_createsetslotwrittenbook": ".createSetSlotWrittenBook()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L877 | neighbors=[AbstractProtocolAdapter, .getSetSlotPacketId(), .writeVarInt(), .writeWrittenBookContentComponent(), .writeWrittenBookNbt(), .writtenBookContentComponentTypeId()]
- "protocol_classicprotocoladapter": "ClassicProtocolAdapter.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ClassicProtocolAdapter.java:L1 | neighbors=[ByteBuf, ClassicProtocolAdapter, ProtocolVersion, 756b8cd docs: add comprehensive documen…, b420254 Fix 1.21.11 Auth-Limbo visual p…, c3dabcb fix(protocol): remove redundant…]
- "protocol_legacyprotocoladapter": "LegacyProtocolAdapter.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/LegacyProtocolAdapter.java:L1 | neighbors=[ByteBuf, LegacyProtocolAdapter, ProtocolVersion, 756b8cd docs: add comprehensive documen…, b420254 Fix 1.21.11 Auth-Limbo visual p…, c3dabcb fix(protocol): remove redundant…]
- "protocol_presentationpacketbuilder_presentationpacketbuilder": "PresentationPacketBuilder" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/PresentationPacketBuilder.java:L10 | neighbors=[PresentationPacketBuilder.java, .createItemFrameMetadataPacket(), .createItemFrameSpawnPacket(), .createMapDataPacket(), .getFilledMapItemId(), .getMapIdComponentType()]
- "protocol_protocolcompatibilityinspectiontest_protocolcompatibilityinspectiontest": "ProtocolCompatibilityInspectionTest" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/embedded/protocol/ProtocolCompatibilityInspectionTest.java:L16 | neighbors=[ProtocolCompatibilityInspectionTest.java, .inspect113PacketMappings(), .supportedVersions(), .testModern1212PacketIdIntegrity(), .testPacket(), .testPlayPacketsAgainstVelocityDecoder()]
- "routing_externallimboroutingtest": "ExternalLimboRoutingTest.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/routing/ExternalLimboRoutingTest.java:L1 | neighbors=[Method, Player, RegisteredServer, ExternalLimboRoutingTest, ServerInfo, 756b8cd docs: add comprehensive documen…]
- "scripts_core_suggest_terms": "_suggest_terms()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L483 | neighbors=[core.py, Nearest known vocabulary terms for a qu…, search(), search_stack(), .tokenize(), .vocabulary()]
- "scripts_design_system_format_ascii_box": "format_ascii_box()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L665 | neighbors=[design_system.py, ansi_ljust(), hex_to_ansi(), _mode_support_labels(), section_header(), generate_design_system()]
- "scripts_design_system_generate_design_system": "generate_design_system()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L944 | neighbors=[design_system.py, DesignSystemGenerator, .generate(), format_ascii_box(), format_markdown(), persist_design_system()]
- "scripts_design_system_persist_design_system": "persist_design_system()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L1020 | neighbors=[design_system.py, generate_design_system(), format_master_md(), format_page_override_md(), safe_slug(), _write_persisted_file()]
- "scripts_validate_data_check_font_catalog": "_check_font_catalog()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L529 | neighbors=[validate_data.py, _check_catalog_contract(), _catalog_date(), _font_families(), _imported_weights(), _split()]
- "scripts_validate_data_check_provenance": "_check_provenance()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L900 | neighbors=[validate_data.py, _valid_catalog_source_key(), _valid_confidence(), _valid_dataset_source_key(), _valid_date(), _valid_provenance_source()]
- "scripts_validate_data_check_typography_contract": "_check_typography_contract()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L468 | neighbors=[validate_data.py, _check_core_data_contract(), _configured_font_names(), _declared_weights(), _font_families(), _font_names()]
- "service_coinflipmanager_coinflipmanager_refund": ".refund()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L325 | neighbors=[CoinFlipManager, .cancel(), .cancelAllFor(), .create(), .loadActiveFlips(), .loadAndRefundPreviousFlips()]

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
