# Node Description Batch 7 of 206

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

- "listeners_antiexploitlistener_antiexploitlistener_isglobalenabled": ".isGlobalEnabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/AntiExploitListener.java:L61 | neighbors=[AntiExploitListener, .getConfig(), .onAsyncChat(), .onAsyncTabComplete(), .onBlockBreak(), .onBookEdit()]
- "listeners_chatlistener": "ChatListener.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/ChatListener.java:L1 | neighbors=[8020bf4 feat(core): implement vanish pr…, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, ConfigurationSection]
- "listeners_playerconnectionlistener": "PlayerConnectionListener.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/PlayerConnectionListener.java:L1 | neighbors=[4efc42e fix: remove all remaining webso…, 8020bf4 feat(core): implement vanish pr…, 85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…, BharatMCSocial, BharatPVP]
- "login_bharatlogin_bharatlogin_debug": ".debug()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2238 | neighbors=[BharatLogin, .applyGracePeriodIfEligible(), .checkAlreadyOnline(), .isDebugEnabled(), .doPreLogin(), .fetchPremiumUUID()]
- "manager_cachemanager_cachemanager": "CacheManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CacheManager.java:L14 | neighbors=[CacheManager.java, BharatCore, BufferedImage, Cache, .cacheAutoVanishPref(), .CacheManager()]
- "manager_databasemanager_databasemanager": "DatabaseManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/DatabaseManager.java:L16 | neighbors=[DatabaseManager.java, BharatCore, HikariDataSource, .createTables(), .DatabaseManager(), .executeAlter()]
- "manager_godmanager_godmanager": "GodManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GodManager.java:L15 | neighbors=[GodManager.java, BCTask, BharatCore, .addTime(), .clearHitTime(), .disableGodMode()]
- "manager_homesmanager_homesmanager": "HomesManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/HomesManager.java:L21 | neighbors=[HomesManager.java, BharatCore, Location, .deleteHome(), .getHome(), .getHomes()]
- "manager_spectatemanager_spectatemanager": "SpectateManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SpectateManager.java:L24 | neighbors=[SpectateManager.java, BharatCore, Listener, .isSpectating(), .loadSavedSpectators(), .onGameModeChange()]
- "manager_staffmanager_staffmanager": "StaffManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/StaffManager.java:L16 | neighbors=[StaffManager.java, BharatCore, .handleJoin(), .isAutoVanishEnabled(), .isVanished(), .loadData()]
- "manager_tpamanager_tpamanager": "TpaManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TpaManager.java:L11 | neighbors=[TpaManager.java, BharatCore, .addRequest(), .cleanup(), .getRequest(), .handleQuit()]
- "manager_warpsmanager_warpsmanager": "WarpsManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WarpsManager.java:L20 | neighbors=[WarpsManager.java, BharatCore, Listener, Location, .deleteWarp(), .getAllWarps()]
- "managers_inventorymanager": "InventoryManager.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, FileConfiguration, Inventory, InventoryPlayer, ItemKitInventory]
- "matchmaking_queuemanager_queuemanager": "QueueManager" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/matchmaking/QueueManager.java:L17 | neighbors=[QueueManager.java, BharatPVP, .addPlayerToQueue(), .createMatch(), .dispatchDirectMatch(), .getEntry()]
- "module_module_module": "Module" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/Module.java:L17 | neighbors=[Module.java, CooldownManager, DeluxeHubPlugin, Listener, .executeActions(), .getConfig()]
- "player_pvpmode": "PvPMode.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PvPMode.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, ConfigType, ConfigurationSection, DeluxeHubPlugin, HotbarItem, HotbarManager]
- "presentation_authpresentationmanager_authpresentationmanager": "AuthPresentationManager" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/AuthPresentationManager.java:L18 | neighbors=[AuthPresentationManager.java, BharatLogin, .AuthPresentationManager(), .copyDefaultResourceIfMissing(), .createInstructions(), .getDebugDelayMs()]
- "security_securitymanager_securitymanager": "SecurityManager" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L15 | neighbors=[SecurityManager.java, FailedAttempt, SecureRandom, .clearFailedAttempts(), .clearSecurityData(), .generateApiKey()]
- "storage_orderdatabase_orderdatabase": "OrderDatabase" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/storage/OrderDatabase.java:L16 | neighbors=[OrderDatabase.java, BMCOrders, DatabaseManager, HikariDataSource, .close(), .createTables()]
- "sync_serveranalyticstask": "ServerAnalyticsTask.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/sync/ServerAnalyticsTask.java:L1 | neighbors=[17b125f feat: timezone from config, 5s …, 2a33a33 feat: redesign status monitor a…, 4b8bdbb Fix: Add active players to anal…, 6404f60 feat(core): implement robust li…, 7d33071 fix(sync): include connected pl…, 8020bf4 feat(core): implement vanish pr…]
- "ui_lobbyhotbarmanager_lobbyhotbarmanager": "LobbyHotbarManager" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/LobbyHotbarManager.java:L15 | neighbors=[LobbyHotbarManager.java, BharatPVP, Listener, .handleAuthenticatedJoin(), .loadDefaultHotbar(), .LobbyHotbarManager()]
- "utils_teamgui_teamgui_openteaminfo": ".openTeamInfo()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L108 | neighbors=[TeamGUI, .openBedrockAdminInspect(), .openBedrockDisbandConfirmation(), .openBedrockMailbox(), .openBedrockMemberList(), .openBedrockMemberStats()]
- "world_parkour_parkour": "Parkour" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/Parkour.java:L33 | neighbors=[Parkour.java, Location, Material, Module, TickListener, TickManager]
- "world_worldprotect_worldprotect_canbypass": ".canBypass()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/WorldProtect.java:L140 | neighbors=[WorldProtect, .onArmorStandInteract(), .onBlockBreak(), .onBlockInteract(), .onBlockPlace(), .onBoatInteract()]
- "baseauthcommand": "BaseAuthCommand" | kind=code-symbol | neighbors=[UserCommandRouter, CrackedCommand.java, CrackedCommand, LoginCommand.java, LoginCommand, LogoutCommand.java]
- "bctask": "BCTask" | kind=code-symbol | neighbors=[BharatCore, TpaCommands.java, GuiManager.java, CombatManager.java, CombatManager, FlyManager.java]
- "bharatrtp_bharatrtp": "BharatRTP.java" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/BharatRTP.java:L1 | neighbors=[BharatRTP, bukkit, CacheManager, ConfigManager, CooldownManager, JavaPlugin]
- "coinshop_coinshopcommand_coinshopcommand_saveconfig": ".saveConfig()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopCommand.java:L341 | neighbors=[CoinShopCommand, .onAddItem(), .onCategoryCreate(), .onCategoryDelete(), .onCategorySetIcon(), .onCategorySetName()]
- "commands_bmcvcommand_bmcvcommand": "BMCVCommand" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/commands/BMCVCommand.java:L24 | neighbors=[BMCVCommand.java, BharatSyncVelocity, .BMCVCommand(), .createCommand(), .handleCleanup(), .handleErrors()]
- "commands_friendcommand_friendcommand": "FriendCommand" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/FriendCommand.java:L18 | neighbors=[FriendCommand.java, BharatMCSocial, .execute(), .FriendCommand(), .handleAccept(), .handleAdd()]
- "configs_configsmanager_configsmanager": "ConfigsManager" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/ConfigsManager.java:L5 | neighbors=[ConfigsManager.java, .ConfigsManager(), .configure(), .getInventoryConfigManager(), .getKitsConfigManager(), .getMainConfigManager()]
- "dependencies_metrics_jsonobjectbuilder_appendfield": ".appendField()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L749 | neighbors=[.getChartData(), .getChartData(), .getRequestJsonObject(), .getChartData(), JsonObjectBuilder, .toString()]
- "gui_glowmenu": "GlowMenu.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/GlowMenu.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, ConfigurationSection]
- "gui_namecolormenu": "NameColorMenu.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/NameColorMenu.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, ConfigurationSection]
- "gui_newordermenu_newordermenu": "NewOrderMenu" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/NewOrderMenu.java:L22 | neighbors=[NewOrderMenu.java, BaseMenu, .clearAwaitingInput(), .getAwaitingInput(), .handleClick(), .makeButton()]
- "gui_perksmenu": "PerksMenu.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/PerksMenu.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, ConfigurationSection]
- "gui_shardshopmenu": "ShardShopMenu.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/ShardShopMenu.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, ConfigurationSection, ShardShopMenu]
- "gui_tagsmenu": "TagsMenu.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/TagsMenu.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, ConfigurationSection]
- "hotbar_hotbaritem": "HotbarItem.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarItem.java:L1 | neighbors=[166e706 Fix missing listener block for …, 4b8bdbb Fix: Add active players to anal…, e77f6ba Permanent backup of BharatMC V5…, Action, bukkit, ConfigurationSection]
- "inventory_itemkitinventory_itemkitinventory": "ItemKitInventory" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/ItemKitInventory.java:L8 | neighbors=[ItemKitInventory.java, .getClickActions(), .getItem(), .getOpenInventory(), .getSlots(), .getSlotsString()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-006.json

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
