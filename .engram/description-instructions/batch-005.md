# Node Description Batch 6 of 127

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

- "bounty_bmcbountyplugin": "BmcBountyPlugin.java" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L1 | neighbors=[BmcBountyPlugin, BountyService, ConfigManager, ContractService, DatabaseManager, EconomyManager]
- "cluster_clustercoordinator_clustercoordinator": "ClusterCoordinator" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/cluster/ClusterCoordinator.java:L24 | neighbors=[ClusterCoordinator.java, BharatLogin, .acquireLease(), .broadcastDisconnect(), .ClusterCoordinator(), .handleClusterMessage()]
- "coinflip_coinflipplugin_coinflipplugin": "CoinFlipPlugin" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/CoinFlipPlugin.java:L17 | neighbors=[CoinFlipPlugin.java, .getApi(), .getScheduler(), .onDisable(), .onEnable(), .reloadCoinFlip()]
- "commands_bmccommand": "BMCCommand.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1 | neighbors=[ApiException, BharatSync, BMCCoinApiClient, CommandExecutor, BMCCommand, JsonObject]
- "config_serverdetector_serverdetector": "ServerDetector" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ServerDetector.java:L16 | neighbors=[ServerDetector.java, .detectCurrentServer(), .getAvailableServerNames(), .getDetectedServerName(), .getServerAddress(), .initialize()]
- "edit_inventoryeditactionsmanager_inventoryeditactionsmanager": "InventoryEditActionsManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsManager.java:L21 | neighbors=[InventoryEditActionsManager.java, .addAction(), .clickAddAction(), .clickInventory(), .getInventoryEditActionsEditManager(), .getInventoryEditManager()]
- "embedded_packetreader_packetreader": "PacketReader" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/PacketReader.java:L10 | neighbors=[PacketReader.java, ByteBuf, .getBuf(), .PacketReader(), .readBoolean(), .readFloat()]
- "gui_guimanager_guimanager_openbounties": ".openBounties()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L58 | neighbors=[GuiManager, .handleClick(), .openBedrockBounties(), .openBedrockMain(), .contentSlots(), .decorate()]
- "http_apiclient": "ApiClient.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/http/ApiClient.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, CommandJob, ConfigManager, Gson, ApiClient, HttpClient]
- "http_bmccoinapiclient_bmccoinapiclient": "BMCCoinApiClient" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/http/BMCCoinApiClient.java:L25 | neighbors=[BMCCoinApiClient.java, ConfigManager, Gson, .BMCCoinApiClient(), .get(), .getAsync()]
- "inventory_kitinventory_kitinventory": "KitInventory" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/KitInventory.java:L6 | neighbors=[KitInventory.java, .addKitItemOnFirstEmptySlot(), .addKitItemOnSlot(), .getItems(), .getName(), .getSlots()]
- "item_kititempotiondata_kititempotiondata": "KitItemPotionData" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemPotionData.java:L6 | neighbors=[KitItemPotionData.java, .clone(), .getPotionColor(), .getPotionEffects(), .getPotionType(), .isExtended()]
- "listener_guilistener_guilistener": "GuiListener" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/GuiListener.java:L12 | neighbors=[GuiListener.java, CoinFlipManager, GuiManager, Listener, .GuiListener(), .handleConfirmClick()]
- "model_coinflip_coinflip": "CoinFlip" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/model/CoinFlip.java:L6 | neighbors=[CoinFlip.java, CoinFlipStatus, .CoinFlip(), .getAmount(), .getCreatedAt(), .getCreatorName()]
- "model_kit_kit_setdefaults": ".setDefaults()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/Kit.java:L195 | neighbors=[Kit, .getClaimActions(), .getCooldown(), .getDisplayItemCooldown(), .getDisplayItemDefault(), .getDisplayItemNoPermission()]
- "pinata_pinataconfigmanager": "PinataConfigManager.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataConfigManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatSync, FileConfiguration, PinataConfigManager, 67bc0ce feat: implement force_execute f…, 8020bf4 feat(core): implement vanish pr…]
- "placeholder_bountyexpansion_bountyexpansion": "BountyExpansion" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/placeholder/BountyExpansion.java:L17 | neighbors=[BountyExpansion.java, BmcBountyPlugin, Bounty, HunterStats, .BountyExpansion(), .getAuthor()]
- "placeholders_comprehensiveplaceholderexpansion": "ComprehensivePlaceholderExpansion.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatSync, BMCCoinApiClient, Cache, JsonObject, PlaceholderExpansion]
- "protocol_modern26xprotocoladapter_modern26xprotocoladapter_shift": ".shift()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern26xProtocolAdapter.java:L21 | neighbors=[Modern26xProtocolAdapter, .getCenterChunkPacketId(), .getEntityMetadataPacketId(), .getHeldItemSlotPacketId(), .getInitializeWorldBorderPacketId(), .getLevelChunkPacketId()]
- "redis_socialredismanager": "SocialRedisManager.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialRedisManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, 9265454 feat(store): debounce reward re…, cb11ae4 feat(social): sync web online p…, f95cf5d feat(social): shared redis conn…, Logger, LinkCodeResult]
- "tests_test_web_stack_freshness_testwebstackfreshness": "TestWebStackFreshness" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_web_stack_freshness.py:L37 | neighbors=[test_web_stack_freshness.py, .test_active_rows_use_the_verified_curr…, .test_common_old_major_syntaxes_select_…, .test_current_high_drift_queries_return…, .test_current_major_migration_query_sta…, .test_explicit_old_major_uses_only_cura…]
- "util_redirectutil": "RedirectUtil.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/RedirectUtil.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatLogin, Player, RegisteredServer, RedirectUtil, 2a33a33 feat: redesign status monitor a…]
- "utils_minimessageutils": "MiniMessageUtils.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/MiniMessageUtils.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Inventory, InventoryRequirementsManager, ItemMeta, KitItem, LegacyComponentSerializer]
- "utils_minimessageutils_minimessageutils": "MiniMessageUtils" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/MiniMessageUtils.java:L24 | neighbors=[MiniMessageUtils.java, .actionbar(), .createInventory(), .message(), .messagePrefix(), .setCommonItemLore()]
- "agents_mcp": "mcp.json" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[context7, docker, filesystem, github, memory-bank, playwright]
- "ajneb97_playerkits2": "PlayerKits2.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L1 | neighbors=[PlayerKits2, ConfigsManager, InventoryEditManager, InventoryUpdateTaskManager, JavaPlugin, MySQLConnection]
- "cache": "Cache" | kind=code-symbol | neighbors=[RedisManager.java, RedisManager, BharatLogin.java, BharatLogin, FriendManager.java, FriendManager]
- "commandexecutor": "CommandExecutor" | kind=code-symbol | neighbors=[MainCommand.java, MainCommand, BountyCommand.java, BountyCommand, CoinFlipCommand.java, CoinFlipCommand]
- "commit:repo:github.com/brdshado/BharatMC@44f2d67a5b21a8cbcd903548d5dc8df062a135d6": "44f2d67 fix(login): resolve auth-limbo fail closed disconnection and add cloud …" | kind=Commit | source=git | neighbors=[BharatMC, d1ffa97 chore: ignore build and gradle …, c8cd2a2 feat: shortlink redirection sys…, DatabaseManager.java, EmbeddedAuthSession.java, BharatLogin.java]
- "config_configmanager": "ConfigManager.java" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/ConfigManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatSync, BharatSyncVelocity, ConfigManager, FileConfiguration, JavaPlugin]
- "configmanager": "ConfigManager" | kind=code-symbol | neighbors=[BmcBountyPlugin.java, BmcBountyPlugin, ServiceLocator.java, ApiClient.java, ApiClient, BMCCoinApiClient.java]
- "database_mysqlconnection_mysqlconnection": "MySQLConnection" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/database/MySQLConnection.java:L19 | neighbors=[MySQLConnection.java, .createPlayer(), .createTables(), .getConnection(), .getPlayer(), .MySQLConnection()]
- "edit_inventoryeditactionseditmanager_inventoryeditactionseditmanager": "InventoryEditActionsEditManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsEditManager.java:L21 | neighbors=[InventoryEditActionsEditManager.java, .alternateCountAsItem(), .alternateExecutionBeforeGivingItems(), .clickEditAction(), .clickInventory(), .editAction()]
- "gson": "Gson" | kind=code-symbol | neighbors=[SocialApiClient.java, SocialApiClient, ApiClient.java, ApiClient, BMCCoinApiClient.java, BMCCoinApiClient]
- "gui_coinflipholder_coinflipholder": "CoinFlipHolder" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/CoinFlipHolder.java:L10 | neighbors=[CoinFlipHolder.java, .bind(), .CoinFlipHolder(), .getBoundCoinFlip(), .getCoinFlipId(), .getInventory()]
- "hooks_excellentcrateshook": "ExcellentCratesHook.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/hooks/ExcellentCratesHook.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatSync, ExcellentCratesHook, Logger, Method, Player]
- "impl_registercommand": "RegisterCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/RegisterCommand.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BaseAuthCommand, BharatLogin, RegisterCommand, Player, 101d30f Optimize reflection, fix concur…]
- "jobs_commandjobmanager_commandjobmanager_executecommand": ".executeCommand()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L370 | neighbors=[CommandJobManager, .executeCommandOnServer(), .findPlayerWithVariations(), .handleBroadcastCommand(), .handleDonorAnnouncementCommand(), .handleExecutionFailure()]
- "listener_guilistener": "GuiListener.java" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/GuiListener.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, CoinFlip, CoinFlipManager, GuiManager, GuiType, Listener]
- "listeners_playerlistener": "PlayerListener.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/listeners/PlayerListener.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, InventoryManager, InventoryPlayer, Listener, PlayerListener, MessagesManager]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-005.json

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
