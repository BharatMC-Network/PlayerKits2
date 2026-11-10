# Node Description Batch 5 of 120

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

- "edit_inventoryeditactionseditmanager": "InventoryEditActionsEditManager.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsEditManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, InventoryEditActionsEditManager, Inventory, InventoryPlayer, ItemMeta, ItemStack]
- "edit_inventoryeditactionsmanager": "InventoryEditActionsManager.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, InventoryEditActionsManager, Inventory, InventoryPlayer, ItemMeta, ItemStack]
- "edit_inventoryeditmanager": "InventoryEditManager.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, InventoryEditManager, Inventory, InventoryPlayer, ItemStack, Kit]
- "inventory_itemkitinventory_itemkitinventory": "ItemKitInventory" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/ItemKitInventory.java:L8 | neighbors=[ItemKitInventory.java, .getClickActions(), .getItem(), .getOpenInventory(), .getSlots(), .getSlotsString()]
- "javaplugin": "JavaPlugin" | kind=code-symbol | neighbors=[PlayerKits2.java, PlayerKits2, BharatMCAPIImpl.java, BmcBountyPlugin.java, BmcBountyPlugin, CoinFlipPlugin.java]
- "legacycomponentserializer": "LegacyComponentSerializer" | kind=code-symbol | neighbors=[ClusterCoordinator.java, FriendCommand.java, LastSeenCommand.java, ProfileCommand.java, LangManager.java, PlayerConnectionListener.java]
- "managers_messagerouter": "MessageRouter.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L1 | neighbors=[51b5c06 feat(social): bridge in-game /m…, 756b8cd docs: add comprehensive documen…, cb11ae4 feat(social): sync web online p…, f95cf5d feat(social): shared redis conn…, BharatMCSocial, ECDHKeyManager]
- "model_bounty_bounty": "Bounty" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L5 | neighbors=[Bounty.java, .Bounty(), .getAmount(), .getCreatedAt(), .getCreatorName(), .getTargetId()]
- "plugin": "Plugin" | kind=code-symbol | neighbors=[Metrics.java, Metrics, BharatCoreHook.java, ExcellentCratesHook.java, PlayerKits2Hook.java, BharatLogin.java]
- "service_bountyservice": "BountyService.java" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BmcBountyPlugin, Bounty, ConfigManager, DatabaseManager, EconomyManager]
- "tests_test_catalog_refresh_catalogrefreshtest": "CatalogRefreshTest" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_catalog_refresh.py:L24 | neighbors=[test_catalog_refresh.py, .font_args(), .icon_args(), .run_command(), .test_catalog_cross_check_uses_explicit…, .test_catalog_rejects_bool_rank_duplica…]
- "tests_test_core_testdomaindetection": "TestDomainDetection" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_core.py:L202 | neighbors=[test_core.py, BM25, DesignSystemGenerator, .test_accessibility_keywords_route_to_u…, .test_ambiguous_query_returns_runner_up…, .test_empty_query_falls_back_to_style()]
- "tests_test_core_testsearchdomains": "TestSearchDomains" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_core.py:L113 | neighbors=[test_core.py, BM25, DesignSystemGenerator, .test_accessibility_query_hits_ux(), .test_chart_output_keeps_legacy_grade_d…, .test_every_configured_domain_file_exis…]
- "tests_test_data_contracts_read_rows": "read_rows()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_data_contracts.py:L25 | neighbors=[test_data_contracts.py, .test_curated_icon_and_summary_drift_fa…, .test_font_license_and_typography_drift…, .test_font_source_revision_and_exclusio…, .test_landing_sections_use_one_delimite…, .test_provenance_rejects_bad_shapes_enu…]
- "tests_test_data_contracts_testreasoningcontract": "TestReasoningContract" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_data_contracts.py:L87 | neighbors=[test_data_contracts.py, DesignSystemGenerator, .test_canonical_style_priority_is_not_l…, .test_constraints_reach_domain_queries(), .test_decision_rules_use_closed_array_g…, .test_duplicate_semantic_reasoning_labe…]
- "velocity_bharatmcvotevelocity": "BharatMCVoteVelocity.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, b24248b chore(BharatMC V5.0): automated…, f95cf5d feat(social): shared redis conn…, Gson, HttpClient, JsonObject]
- "velocity_bharatsyncvelocity": "BharatSyncVelocity.java" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/BharatSyncVelocity.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ApiClient, ChannelIdentifier, CommandJobManager, ConfigManager, DebugLogger]
- "ajneb97_maincommand": "MainCommand.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/MainCommand.java:L1 | neighbors=[MainCommand, CommandExecutor, FileConfiguration, InventoryPlayer, Kit, KitInventory]
- "branch:repo:github.com/brdshado/BharatMC#core-split": "core-split" | kind=Branch | source=git | neighbors=[042e133 Add Data Import/Export feature, 20388cb fix: add SchedulerUtil.BCTask n…, 2bd990c revert: remove SchedulerUtil BC…, 3110073 fix: team getBaseLimit uses cor…, 6907bc2 feat: shortlink redirection sys…, 9b76097 fix: all staff/perk commands ac…]
- "command_authcommand": "AuthCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L1 | neighbors=[BharatLogin, AuthCommand, Player, RegisteredServer, SimpleCommand, 756b8cd docs: add comprehensive documen…]
- "command_bountycommand_bountycommand_oncommand": ".onCommand()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L37 | neighbors=[BountyCommand, .add(), .admin(), .help(), .inspect(), .reload()]
- "command_coinflipcommand": "CoinFlipCommand.java" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/command/CoinFlipCommand.java:L1 | neighbors=[CoinFlipManager, CoinFlipPlugin, CoinFlipCommand, CommandExecutor, GuiManager, Player]
- "command_coinflipcommand_coinflipcommand": "CoinFlipCommand" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/command/CoinFlipCommand.java:L19 | neighbors=[CoinFlipCommand.java, CoinFlipManager, CoinFlipPlugin, .CoinFlipCommand(), .handleCancel(), .handleCreate()]
- "edit_inventoryeditdisplaymanager": "InventoryEditDisplayManager.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditDisplayManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, InventoryEditDisplayManager, Inventory, InventoryPlayer, ItemStack, Kit]
- "edit_inventoryeditkititemsmanager": "InventoryEditKitItemsManager.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditKitItemsManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, InventoryEditKitItemsManager, Inventory, InventoryPlayer, ItemMeta, ItemStack]
- "edit_inventoryeditrequirementsmanager": "InventoryEditRequirementsManager.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditRequirementsManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, InventoryEditRequirementsManager, Inventory, InventoryPlayer, ItemStack, Kit]
- "embedded_embeddedauthchannelinitializer": "EmbeddedAuthChannelInitializer.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthChannelInitializer.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ByteBuf, Channel, ChannelInitializer, EmbeddedAuthChannelInitializer, ProtocolVersion]
- "embedded_embeddedauthcoordinator": "EmbeddedAuthCoordinator.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthCoordinator.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatLogin, ByteBuf, ConnectionContext, EmbeddedAuthCoordinator, Logger]
- "error_errorhandler_errorhandler": "ErrorHandler" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L11 | neighbors=[ErrorHandler.java, .clearErrorStats(), .ErrorHandler(), .getErrorStats(), .getInstance(), .getStackTrace()]
- "hooks_playerkits2hook": "PlayerKits2Hook.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/hooks/PlayerKits2Hook.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatSync, PlayerKits2Hook, ItemMeta, ItemStack, Logger]
- "integrations_kitsyncmanager": "KitSyncManager.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitSyncManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatSync, FileConfiguration, HttpClient, KitSyncManager, ItemStack]
- "inventory_inventoryplayer_inventoryplayer": "InventoryPlayer" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/InventoryPlayer.java:L6 | neighbors=[InventoryPlayer.java, .getInventoryName(), .getKitName(), .getPlayer(), .getPreviousInventoryName(), .InventoryPlayer()]
- "listeners_playerconnectionlistener_playerconnectionlistener": "PlayerConnectionListener" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/listeners/PlayerConnectionListener.java:L38 | neighbors=[PlayerConnectionListener.java, BharatMCSocial, ECDHKeyManager, FriendManager, .onDisconnect(), .onPostLogin()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_onrequest": ".onRequest()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L76 | neighbors=[ComprehensivePlaceholderExpansion, .onPlaceholderRequest(), .getGlobalVotes(), .getLeaderboardPlaceholder(), .getPlayerBalance(), .getPlayerPackages()]
- "protocol_abstractprotocoladapter": "AbstractProtocolAdapter.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ByteBuf, LegacyComponentSerializer, AbstractProtocolAdapter, ProtocolVersion, 44f2d67 fix(login): resolve auth-limbo …]
- "socialapiclient": "SocialApiClient" | kind=code-symbol | neighbors=[PlayerConnectionListener.java, PlayerConnectionListener, FriendManager.java, FriendManager, IgnoreManager.java, IgnoreManager]
- "versions_nmsmanager_nmsmanager": "NMSManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/versions/NMSManager.java:L13 | neighbors=[NMSManager.java, PlayerKits2, ServerVersion, Version, .getAttributes(), .getNBT()]
- "ajneb97_maincommand_maincommand_oncommand": ".onCommand()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/MainCommand.java:L30 | neighbors=[MainCommand, .claim(), .claimKitShortCommand(), .create(), .delete(), .edit()]
- "api_socialapiclient_socialapiclient_post": ".post()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L407 | neighbors=[SocialApiClient, .acceptFriendRequest(), .blockPlayer(), .declineFriendRequest(), .generateLinkCode(), .signRequest()]
- "cluster_clustercoordinator_clustercoordinator": "ClusterCoordinator" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/cluster/ClusterCoordinator.java:L24 | neighbors=[ClusterCoordinator.java, BharatLogin, .acquireLease(), .broadcastDisconnect(), .ClusterCoordinator(), .handleClusterMessage()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-004.json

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
