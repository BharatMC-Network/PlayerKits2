# Node Description Batch 10 of 127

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

- "commit:repo:github.com/brdshado/BharatMC@101d30fe56ba630211eb5c3f6874960b7b005b0e": "101d30f Optimize reflection, fix concurrency starvation, and recursive CTE limi…" | kind=Commit | source=git | neighbors=[BharatMC, 417f204 Fix NoClassDefFoundError by rem…, 2c42749 chore: purge remaining MySQL re…, DatabaseManager.java, LoginCommand.java, RegisterCommand.java]
- "commit:repo:github.com/brdshado/BharatMC@57f7de0f9de9a0a98b85968a3c45a42909f580b4": "57f7de0 Phase 2A: BharatMCSocial - Lettuce Redis client, grp:velocity consumer,…" | kind=Commit | source=git | neighbors=[BharatMC, 2a26f59 chore(submodule): update bmc po…, 8020bf4 feat(core): implement vanish pr…, SocialConfig.java, SocialEventEnvelope.java, SocialRedisManager.java]
- "commit:repo:github.com/brdshado/BharatMC@912c1f1726371c0ac750a4959feb05ec36779e92": "912c1f1 fix(login): link official geyser/floodgate api and fix cracked player l…" | kind=Commit | source=git | neighbors=[48af006 Update bmc submodule reference, BharatMC, b987de9 update(bmc): sync latest live t…, build.gradle, BaseAuthCommand.java, PlayerTrackingListener.java]
- "commit:repo:github.com/brdshado/BharatMC@e8bab6a7f6d4dfe97e7674f3f812a9ece0a93de4": "e8bab6a Update AuthUtils for multiple JPremium SHA256 formats" | kind=Commit | source=git | neighbors=[BharatMC, c8edcde Fix VoteReminder async and use …, b228fc5 Sync: SEO improvements and vari…, BharatLoginProviderImpl.java, build.gradle, AuthCommand.java]
- "commonconfig": "CommonConfig" | kind=code-symbol | neighbors=[DataFolderConfigManager.java, InventoryConfigManager.java, InventoryConfigManager, KitsConfigManager.java, MainConfigManager.java, MainConfigManager]
- "config_configmanager_configmanager_getverificationconfig": ".getVerificationConfig()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L801 | neighbors=[ConfigManager, .getVerificationCodeExpirationMinutes(), .getVerificationCodeLength(), .loadVerificationConfig(), .getVerificationMaxAttempts(), .getVerificationReminderInterval()]
- "config_configmanager_configmanager_loadconfig": ".loadConfig()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L94 | neighbors=[ConfigManager, .autoMerge(), .checkConfigVersion(), .copyDefaultConfigFromResources(), .loadCoinsConfig(), .loadConfigFile()]
- "configs_messagesconfigmanager_messagesconfigmanager": "MessagesConfigManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/MessagesConfigManager.java:L13 | neighbors=[MessagesConfigManager.java, CommonConfig, .checkUpdate(), .configure(), .getConfig(), .MessagesConfigManager()]
- "configs_playersconfigmanager": "PlayersConfigManager.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/PlayersConfigManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, CommonConfig, PlayersConfigManager, FileConfiguration, PlayerData, PlayerDataKit]
- "configs_playersconfigmanager_playersconfigmanager": "PlayersConfigManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/PlayersConfigManager.java:L16 | neighbors=[PlayersConfigManager.java, .createFiles(), .loadConfig(), .loadConfigs(), .PlayersConfigManager(), .resetKitForAllPlayers()]
- "core_servicelocator": "ServiceLocator.java" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/core/ServiceLocator.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ApiClient, BharatSyncVelocity, CommandJobManager, ConfigManager, ConnectionPoolManager]
- "database_redisconnectionpool_redisconnectionpool": "RedisConnectionPool" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisConnectionPool.java:L17 | neighbors=[RedisConnectionPool.java, AutoCloseable, .borrowObject(), .close(), .getMaxTotal(), .getNumActive()]
- "dependencies_metrics_metrics": "Metrics" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L64 | neighbors=[Metrics.java, .addCustomChart(), .appendPlatformData(), .appendServiceData(), .getPlayerAmount(), .Metrics()]
- "edit_inventoryeditdisplaymanager_inventoryeditdisplaymanager": "InventoryEditDisplayManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditDisplayManager.java:L22 | neighbors=[InventoryEditDisplayManager.java, .clickInventory(), .getKitActionsFromType(), .getKitDisplayItemFromType(), .InventoryEditDisplayManager(), .openInventory()]
- "edit_inventoryeditrequirementsmanager_inventoryeditrequirementsmanager": "InventoryEditRequirementsManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditRequirementsManager.java:L19 | neighbors=[InventoryEditRequirementsManager.java, .clickInventory(), .clickPrice(), .InventoryEditRequirementsManager(), .openInventory(), .setOneTimeRequirements()]
- "embedded_embeddedauthpacketcodec": "EmbeddedAuthPacketCodec.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthPacketCodec.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ByteBuf, EmbeddedAuthPacketCodec, ProtocolAdapter, ProtocolVersion, 89322c9 fix(core): migrate to native pr…]
- "gui_bountymenuholder_bountymenuholder": "BountyMenuHolder" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/BountyMenuHolder.java:L6 | neighbors=[BountyMenuHolder.java, .BountyMenuHolder(), .getInventory(), .page(), .setInventory(), .type()]
- "gui_guimanager_guimanager_openhunters": ".openHunters()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L133 | neighbors=[GuiManager, .handleClick(), .openBedrockHunters(), .openBedrockMain(), .contentSlots(), .decorate()]
- "gui_guimanager_guimanager_openmain": ".openMain()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L37 | neighbors=[GuiManager, .handleClick(), .coinFlipItem(), .decorate(), .namedItem(), .openBedrockMain()]
- "impl_glistcommand": "GlistCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/GlistCommand.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatLogin, GlistCommand, Player, RegisteredServer, SimpleCommand]
- "impl_logoutcommand": "LogoutCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/LogoutCommand.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BaseAuthCommand, BharatLogin, LogoutCommand, Player, 8020bf4 feat(core): implement vanish pr…]
- "integrations_kitscanner": "KitScanner.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitScanner.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, KitScanner, ItemMeta, ItemStack, JsonArray, JsonObject]
- "item_kititemfireworkdata_kititemfireworkdata": "KitItemFireworkData" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemFireworkData.java:L6 | neighbors=[KitItemFireworkData.java, .clone(), .getFireworkPower(), .getFireworkRocketEffects(), .getFireworkStarEffect(), .KitItemFireworkData()]
- "item_kititemskulldata_kititemskulldata": "KitItemSkullData" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemSkullData.java:L3 | neighbors=[KitItemSkullData.java, .clone(), .getId(), .getOwner(), .getTexture(), .KitItemSkullData()]
- "jobs_commandjobmanager_commandjobmanager_processbroadcastannouncement": ".processBroadcastAnnouncement()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L623 | neighbors=[CommandJobManager, .processAnnouncementNotification(), .processChangelogNotification(), .processDonorAnnouncement(), .processMilestone(), .processPackageReceived()]
- "jobs_commandjobmanager_commandjobmanager_processcommandjob": ".processCommandJob()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L167 | neighbors=[CommandJobManager, .checkPendingCommandsForPlayer(), .fetchAndProcessJobs(), .onPlayerJoin(), .onServerSwitch(), .executeCommand()]
- "kitaction": "KitAction" | kind=code-symbol | neighbors=[KitsConfigManager.java, InventoryEditActionsEditManager.java, InventoryEditActionsManager.java, InventoryEditDisplayManager.java, InventoryEditManager.java, InventoryManager.java]
- "listeners_playerlistener_playerlistener": "PlayerListener" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/listeners/PlayerListener.java:L17 | neighbors=[PlayerListener.java, Listener, .clickInventory(), .closeInventory(), .onJoin(), .onLeave()]
- "login_bharatlogin_bharatlogin_isplayerinlimbo": ".isPlayerInLimbo()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1468 | neighbors=[BharatLogin, .getLimboServerName(), .getPlayer(), .isAuthenticated(), .onChat(), .onCommandExecute()]
- "managers_friendmanager_friendmanager": "FriendManager" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/FriendManager.java:L12 | neighbors=[FriendManager.java, Cache, JsonArray, Logger, .FriendManager(), .getFriendCount()]
- "managers_kititemmanager_kititemmanager": "KitItemManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitItemManager.java:L26 | neighbors=[KitItemManager.java, .createItemFromKitItem(), .createKitItemFromItemStack(), .getKitItemFromConfig(), .getKitItemFromV1Config(), .KitItemManager()]
- "mcp_command_npx": "npx" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[context7, filesystem, github, memory-bank, playwright, postgres]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getcacheduration": ".getCacheDuration()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L28 | neighbors=[ComprehensivePlaceholderExpansion, .getCachedData(), .getGlobalVotes(), .getPlayerBalance(), .getPlayerPackages(), .getPlayerVotes()]
- "protocol_config1202protocoladapter": "Config1202ProtocolAdapter.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Config1202ProtocolAdapter.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ByteBuf, Config1202ProtocolAdapter, ProtocolVersion, 5b9f34e Fix ItemFrame entity IDs, metad…, 89322c9 fix(core): migrate to native pr…]
- "protocol_config1205protocoladapter": "Config1205ProtocolAdapter.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Config1205ProtocolAdapter.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ByteBuf, Config1205ProtocolAdapter, ProtocolVersion, 5b9f34e Fix ItemFrame entity IDs, metad…, 89322c9 fix(core): migrate to native pr…]
- "protocol_modern26xprotocoladapter": "Modern26xProtocolAdapter.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern26xProtocolAdapter.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ByteBuf, Modern26xProtocolAdapter, ProtocolVersion, 84960bb Fix 1.21.2-1.21.4 held_item_slo…, 89322c9 fix(core): migrate to native pr…]
- "protocol_protocoladapter": "ProtocolAdapter.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ByteBuf, ProtocolAdapter, ProtocolVersion, 44f2d67 fix(login): resolve auth-limbo …, 89322c9 fix(core): migrate to native pr…]
- "protocol_protocolcompatibilityinspectiontest": "ProtocolCompatibilityInspectionTest.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/embedded/protocol/ProtocolCompatibilityInspectionTest.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, 9265454 feat(store): debounce reward re…, ByteBuf, ProtocolCompatibilityInspectionTest, ProtocolVersion, 44f2d67 fix(login): resolve auth-limbo …]
- "scripts_core_bm25_tokenize": ".tokenize()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L296 | neighbors=[BM25, .fit(), .score(), _normalize(), _query_coverage(), Lowercase, normalize synonyms, split, r…]
- "service_trackingservice": "TrackingService.java" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/TrackingService.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BmcBountyPlugin, BossBar, Player, Scheduler, TrackingService]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-009.json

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
