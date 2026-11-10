# Node Description Batch 10 of 120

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
- "managers_playercachemanager": "PlayerCacheManager.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/PlayerCacheManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, efb57cb feat(social): tier-prioritized …, BharatMCSocial, Logger, PlayerCacheManager, Player]
- "mcp_command_npx": "npx" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[context7, filesystem, github, memory-bank, playwright, postgres]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getcacheduration": ".getCacheDuration()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L28 | neighbors=[ComprehensivePlaceholderExpansion, .getCachedData(), .getGlobalVotes(), .getPlayerBalance(), .getPlayerPackages(), .getPlayerVotes()]
- "protocol_config1202protocoladapter": "Config1202ProtocolAdapter.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Config1202ProtocolAdapter.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ByteBuf, Config1202ProtocolAdapter, ProtocolVersion, 5b9f34e Fix ItemFrame entity IDs, metad…, 89322c9 fix(core): migrate to native pr…]
- "protocol_config1205protocoladapter": "Config1205ProtocolAdapter.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Config1205ProtocolAdapter.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ByteBuf, Config1205ProtocolAdapter, ProtocolVersion, 5b9f34e Fix ItemFrame entity IDs, metad…, 89322c9 fix(core): migrate to native pr…]
- "protocol_modern12111protocoladapter": "Modern12111ProtocolAdapter.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern12111ProtocolAdapter.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ByteBuf, Modern12111ProtocolAdapter, ProtocolVersion, 5b9f34e Fix ItemFrame entity IDs, metad…, 89322c9 fix(core): migrate to native pr…]
- "protocol_modern26xprotocoladapter": "Modern26xProtocolAdapter.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern26xProtocolAdapter.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ByteBuf, Modern26xProtocolAdapter, ProtocolVersion, 84960bb Fix 1.21.2-1.21.4 held_item_slo…, 89322c9 fix(core): migrate to native pr…]
- "protocol_protocoladapter": "ProtocolAdapter.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ByteBuf, ProtocolAdapter, ProtocolVersion, 44f2d67 fix(login): resolve auth-limbo …, 89322c9 fix(core): migrate to native pr…]
- "scripts_core_bm25_tokenize": ".tokenize()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L296 | neighbors=[BM25, .fit(), .score(), _normalize(), _query_coverage(), Lowercase, normalize synonyms, split, r…]
- "service_trackingservice": "TrackingService.java" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/TrackingService.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BmcBountyPlugin, BossBar, Player, Scheduler, TrackingService]
- "tasks_inventoryupdatetaskmanager": "InventoryUpdateTaskManager.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/tasks/InventoryUpdateTaskManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Inventory, InventoryPlayer, ItemStack, PlayerKits2, InventoryUpdateTaskManager]
- "util_minimessageutil": "MiniMessageUtil.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MiniMessageUtil.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatSync, LegacyComponentSerializer, MiniMessage, Player, MiniMessageUtil]
- "util_scheduler_scheduler": "Scheduler" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Scheduler.java:L13 | neighbors=[Scheduler.java, .cancelTask(), .isClassPresent(), .isFolia(), .runTask(), .runTaskAsync()]
- "utils_inventoryitem": "InventoryItem.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/InventoryItem.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Inventory, ItemMeta, ItemStack, KitItemSkullData, MessagesManager]
- "abstractprotocoladapter": "AbstractProtocolAdapter" | kind=code-symbol | neighbors=[ClassicProtocolAdapter, Config1202ProtocolAdapter, Config1205ProtocolAdapter, LegacyProtocolAdapter, Modern12111ProtocolAdapter, Modern1212ProtocolAdapter]
- "antivpn_antivpnmanager": "AntiVpnManager.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/antivpn/AntiVpnManager.java:L1 | neighbors=[AntiVpnManager, CidrRange, BharatLogin, InetAddress, Logger, Pattern]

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
