# Node Description Batch 8 of 206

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

- "manager_afkzonemanager_afkzonemanager": "AFKZoneManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AFKZoneManager.java:L22 | neighbors=[AFKZoneManager.java, AFKRegion, BharatCore, Location, .AFKZoneManager(), .createRegion()]
- "manager_flymanager": "FlyManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L1 | neighbors=[166e706 Fix missing listener block for …, 85d4ed9 Add Data Import/Export feature, 8fcf5af chore: cleanup scrap files, upd…, b228fc5 Sync: SEO improvements and vari…, c8cd2a2 feat: shortlink redirection sys…, f18bed0 feat(ticketing): unified multi-…]
- "manager_flymanager_flymanager_checkfly": ".checkFly()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L357 | neighbors=[FlyManager, .cancelCountdown(), .canFlyAt(), .disableFly(), .enableFly(), .getPermissionDailyLimit()]
- "manager_profilemanager_profilemanager": "ProfileManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ProfileManager.java:L19 | neighbors=[ProfileManager.java, BharatCore, .getInsertSql(), .getProfile(), .loadProfile(), .migratedBank()]
- "managers_kitsmanager": "KitsManager.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/KitsManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, Economy, FileConfiguration, ItemStack, Kit]
- "managers_zonemanager_zonemanager": "ZoneManager" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/ZoneManager.java:L16 | neighbors=[ZoneManager.java, BharatRTP, .addTriggerBlock(), .clearTriggerBlocks(), .createZone(), .deleteZone()]
- "model_bounty_bounty": "Bounty" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L5 | neighbors=[Bounty.java, .Bounty(), .getAmount(), .getCreatedAt(), .getCreatorName(), .getTargetId()]
- "redis_socialredismanager_socialredismanager": "SocialRedisManager" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialRedisManager.java:L27 | neighbors=[SocialRedisManager.java, GenericObjectPool, Logger, .connect(), .ensureConsumerGroupExists(), .getClient()]
- "ui_scoreboardmanager_scoreboardmanager": "ScoreboardManager" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/ScoreboardManager.java:L22 | neighbors=[ScoreboardManager.java, BharatPVP, FastBoard, FileConfiguration, Listener, .loadConfig()]
- "util_authutils": "AuthUtils.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthUtils.java:L1 | neighbors=[101d30f Optimize reflection, fix concur…, 44f2d67 fix(login): resolve auth-limbo …, 8020bf4 feat(core): implement vanish pr…, 85d4ed9 Add Data Import/Export feature, 8fcf5af chore: cleanup scrap files, upd…, 912c1f1 fix(login): link official geyse…]
- "utils_teamgui_teamgui_createitem": ".createItem()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L955 | neighbors=[TeamGUI, .openAdminInspect(), .openDisbandConfirmation(), .openMemberManager(), .openMemberStats(), .openNoTeamGUI()]
- "vote_votemodule_votemodule": "VoteModule" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/vote/VoteModule.java:L26 | neighbors=[VoteModule.java, BharatCore, CommandExecutor, Listener, TabCompleter, .disable()]
- "world_buildmode_buildmode": "BuildMode" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/BuildMode.java:L31 | neighbors=[BuildMode.java, ItemStack, Module, TickListener, TickManager, .addPlayer()]
- "world_worldprotect": "WorldProtect.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/WorldProtect.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, ConfigType, CooldownType, DeluxeHubPlugin, FileConfiguration]
- "bmccoinapiclient": "BMCCoinApiClient" | kind=code-symbol | neighbors=[BharatMCAPIImpl.java, BharatMCAPIImpl, BMCCommand.java, BMCCommand, PlayerJoinListener.java, PlayerJoinListener]
- "coinshop_coinshopmainmenu": "CoinShopMainMenu.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopMainMenu.java:L1 | neighbors=[BaseMenu, BharatCore, bukkit, CoinShopMainMenu, ConfigurationSection, Inventory]
- "command_bountycommand": "BountyCommand.java" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L1 | neighbors=[BmcBountyPlugin, Bounty, BountyService, bukkit, BountyCommand, CommandExecutor]
- "commands_worldcommands_worldcommands": "WorldCommands" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/WorldCommands.java:L13 | neighbors=[WorldCommands.java, BharatCore, .createWorld(), .deleteWorld(), .help(), .importWorld()]
- "edit_inventoryeditactionseditmanager": "InventoryEditActionsEditManager.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsEditManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, InventoryEditActionsEditManager, Inventory, InventoryItem, InventoryPlayer]
- "edit_inventoryeditactionsmanager": "InventoryEditActionsManager.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, InventoryEditActionsManager, Inventory, InventoryItem, InventoryPlayer]
- "edit_inventoryeditmanager": "InventoryEditManager.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, InventoryEditManager, Inventory, InventoryItem, InventoryPlayer]
- "error_errorhandler_errorhandler": "ErrorHandler" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L11 | neighbors=[ErrorHandler.java, .clearErrorStats(), .ErrorHandler(), .getErrorStats(), .getInstance(), .getStackTrace()]
- "gui_chatcolormenu": "ChatColorMenu.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/ChatColorMenu.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, ConfigurationSection]
- "gui_playtimemenu": "PlaytimeMenu.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/PlaytimeMenu.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, ConfigurationSection, PlaytimeMenu]
- "guimanager": "GuiManager" | kind=code-symbol | neighbors=[BMCCoinFlip.java, BMCCoinFlip, BMCOrders.java, BMCOrders, BmcBountyPlugin.java, BmcBountyPlugin]
- "hooks_papiexpansion_papiexpansion": "PAPIExpansion" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/hooks/PAPIExpansion.java:L7 | neighbors=[PAPIExpansion.java, BharatCore, BharatKeyall, .canRegister(), .formatShortTime(), .getAuthor()]
- "inventory_inventoryplayer_inventoryplayer": "InventoryPlayer" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/InventoryPlayer.java:L6 | neighbors=[InventoryPlayer.java, .getInventoryName(), .getKitName(), .getPlayer(), .getPreviousInventoryName(), .InventoryPlayer()]
- "listeners_teamlistener": "TeamListener.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/TeamListener.java:L1 | neighbors=[166e706 Fix missing listener block for …, 4456bcf fix: add SchedulerUtil.BCTask n…, b228fc5 Sync: SEO improvements and vari…, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore]
- "listeners_toolabilitylistener": "ToolAbilityListener.java" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ToolAbilityListener.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Action, BlockFace, BMCToolsPlugin, bukkit, CustomItemService]
- "lobby_lobbylistener_lobbylistener": "LobbyListener" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/lobby/LobbyListener.java:L19 | neighbors=[LobbyListener.java, BharatPVP, Listener, .createItem(), .handleAuthenticatedJoin(), .isLobby()]
- "manager_keyallmanager_keyallmanager_triggerkeyall": ".triggerKeyall()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L489 | neighbors=[KeyallManager, .checkMilestones(), .runCountdown(), .executeCommandsStaggered(), .format(), .getNextAvailableTarget()]
- "manager_landsintegrationmanager_landsintegrationmanager_islandsactive": ".isLandsActive()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L96 | neighbors=[LandsIntegrationManager, .canBreak(), .canDeployStoreSpawner(), .canFly(), .canInteract(), .canPlace()]
- "model_blackmarketitem_blackmarketitem": "BlackMarketItem" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/model/BlackMarketItem.java:L6 | neighbors=[BlackMarketItem.java, ItemStack, .BlackMarketItem(), .getBuyNowPrice(), .getCurrentBid(), .getExpiresAt()]
- "model_teamlevel_teamlevel": "TeamLevel" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/TeamLevel.java:L3 | neighbors=[TeamLevel.java, .getCostEco(), .getCostShards(), .getEcoBoostMultiplier(), .getLevel(), .getMaxAlliesBonus()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_onrequest": ".onRequest()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L76 | neighbors=[ComprehensivePlaceholderExpansion, .onPlaceholderRequest(), .getGlobalVotes(), .getLeaderboardPlaceholder(), .getPlayerBalance(), .getPlayerPackages()]
- "ranking_rankingmanager_rankingmanager": "RankingManager" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/RankingManager.java:L16 | neighbors=[RankingManager.java, Cache, DatabaseManager, PlayerProfile, .checkPlacement(), .evictProfile()]
- "service_bountyservice": "BountyService.java" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, BmcBountyPlugin, Bounty, bukkit, ConfigManager, DatabaseManager]
- "socialapiclient": "SocialApiClient" | kind=code-symbol | neighbors=[PlayerConnectionListener.java, PlayerConnectionListener, FriendManager.java, FriendManager, IgnoreManager.java, IgnoreManager]
- "velocity_bharatsyncvelocity": "BharatSyncVelocity.java" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/BharatSyncVelocity.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, ApiClient, ChannelIdentifier, CommandJobManager, ConfigManager, DebugLogger]
- "versions_nmsmanager_nmsmanager": "NMSManager" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/versions/NMSManager.java:L13 | neighbors=[NMSManager.java, PlayerKits2, ServerVersion, Version, .getAttributes(), .getNBT()]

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
