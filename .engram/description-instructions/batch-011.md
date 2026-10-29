# Node Description Batch 12 of 206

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

- "utils_minimessageutils": "MiniMessageUtils.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/MiniMessageUtils.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, Inventory, InventoryRequirementsManager, ItemMeta, KitItem]
- "utils_teamgui_teamgui_openbedrockteaminfo": ".openBedrockTeamInfo()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L296 | neighbors=[TeamGUI, .openBedrockMemberList(), .openDisbandConfirmation(), .openMailbox(), .openTeamAllies(), .openTeamColor()]
- "velocity_bharatmcvotevelocity": "BharatMCVoteVelocity.java" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L1 | neighbors=[57f7de0 Phase 2A: BharatMCSocial - Lett…, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, Gson, HttpClient, JsonObject]
- "velocity_voteremindermanager_voteremindermanager": "VoteReminderManager" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteReminderManager.java:L15 | neighbors=[VoteReminderManager.java, BharatMCVoteVelocity, Logger, ProxyServer, ScheduledTask, ReminderMessage]
- "ajneb97_playerkits2": "PlayerKits2.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L1 | neighbors=[PlayerKits2, bukkit, ConfigsManager, InventoryEditManager, InventoryUpdateTaskManager, JavaPlugin]
- "bmcorders_bmcorders": "BMCOrders.java" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/BMCOrders.java:L1 | neighbors=[BMCOrders, bukkit, ConfigManager, Economy, GuiManager, JavaPlugin]
- "bounty_bmcbountyplugin": "BmcBountyPlugin.java" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L1 | neighbors=[BharatCore, BmcBountyPlugin, BountyService, ConfigManager, ContractService, DatabaseManager]
- "coinshop_coinshopeditorcategorymenu_coinshopeditorcategorymenu": "CoinShopEditorCategoryMenu" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopEditorCategoryMenu.java:L22 | neighbors=[CoinShopEditorCategoryMenu.java, BaseMenu, .CoinShopEditorCategoryMenu(), .getInventory(), .loadItems(), .onClick()]
- "color": "Color" | kind=code-symbol | neighbors=[IridiumColorAPI, PoliceCommand.java, JoinLeaveListener.java, KitItemManager.java, PlayerListener.java, PlayerListener]
- "commands_admincommand_admincommand": "AdminCommand" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/AdminCommand.java:L11 | neighbors=[AdminCommand.java, BharatPVP, .AdminCommand(), .help(), .openCosmetics(), .openRanked()]
- "commands_battlekitcommand_battlekitcommand_updatemeta": ".updateMeta()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/BattleKitCommand.java:L327 | neighbors=[BattleKitCommand, .setAutoPots(), .setDisplayName(), .setIcon(), .setRanked(), .setSlot()]
- "commands_bharatcorecommand_bharatcorecommand": "BharatCoreCommand" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/BharatCoreCommand.java:L11 | neighbors=[BharatCoreCommand.java, BharatCore, .BharatCoreCommand(), .filterAdd(), .filterList(), .filterRemove()]
- "commands_bmcvcommand_bmcvcommand_createcommand": ".createCommand()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/commands/BMCVCommand.java:L34 | neighbors=[BMCVCommand, .handleCleanup(), .handleErrors(), .handleFetch(), .handleHelp(), .handleReload()]
- "commands_duelcommand_duelcommand": "DuelCommand" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/DuelCommand.java:L14 | neighbors=[DuelCommand.java, BharatPVP, .acceptDuel(), .challengePlayer(), .DuelCommand(), .help()]
- "commands_mailcommand_mailcommand": "MailCommand" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/MailCommand.java:L15 | neighbors=[MailCommand.java, BharatMCSocial, .execute(), .handleClear(), .handleInbox(), .handleSend()]
- "commands_policecommand": "PoliceCommand.java" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/commands/PoliceCommand.java:L1 | neighbors=[BharatCore, BharatPolice, Color, PoliceCommand, ItemMeta, ItemStack]
- "commands_tpacommands": "TpaCommands.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TpaCommands.java:L1 | neighbors=[BCTask, BharatCore, bukkit, TpaCommands, Location, Player]
- "commit:repo:github.com/brdshado/BharatMC@4456bcffa80392d9eccb37aaca6a5f4f50973a74": "4456bcf fix: add SchedulerUtil.BCTask nested shim for binary compat with BMCAuc…" | kind=Commit | source=git | neighbors=[BharatCore.java, BharatMC, TeamCommands.java, TeleportCommands.java, 0e32948 revert: remove SchedulerUtil BC…, MenuListener.java]
- "config_configmanager": "ConfigManager.java" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/ConfigManager.java:L1 | neighbors=[2a33a33 feat: redesign status monitor a…, 85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…, BharatSync, BharatSyncVelocity, ConfigManager]
- "config_configmigrator_configmigrator": "ConfigMigrator" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/ConfigMigrator.java:L15 | neighbors=[ConfigMigrator.java, .addMissingEntries(), .ConfigMigrator(), .getFileNameForType(), .migrateConfig(), .migrateFrom1_0_0To1_1_0()]
- "config_version_version": "Version" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/Version.java:L7 | neighbors=[Version.java, Comparable, Version, .compareTo(), .isNewerThan(), .isOlderThan()]
- "configs_inventoryconfigmanager_inventoryconfigmanager": "InventoryConfigManager" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/InventoryConfigManager.java:L14 | neighbors=[InventoryConfigManager.java, CommonConfig, .checkAndFix(), .checkClickCommands(), .configure(), .getConfig()]
- "configs_kitsconfigmanager_kitsconfigmanager": "KitsConfigManager" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/KitsConfigManager.java:L15 | neighbors=[KitsConfigManager.java, .createFiles(), .getActions(), .getKitFromConfig(), .KitsConfigManager(), .loadConfigs()]
- "database_redismanager_redismanager_withcommands": ".withCommands()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L80 | neighbors=[RedisManager, .canSwitchMode(), .claimOwnership(), .deleteSessionIfOwner(), .getOwner(), .getSessionData()]
- "dependencies_metrics_customchart": "CustomChart" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L435 | neighbors=[Metrics.java, AdvancedBarChart, AdvancedPie, .CustomChart(), .getChartData(), .getRequestJsonObject()]
- "dependencies_metrics_jsonobjectbuilder_build": ".build()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L862 | neighbors=[.getChartData(), .getChartData(), .getRequestJsonObject(), .getChartData(), JsonObjectBuilder, .toString()]
- "dependencies_metrics_metricsbase": "MetricsBase" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L188 | neighbors=[Metrics.java, CustomChart, .addCustomChart(), .checkRelocation(), .compress(), .MetricsBase()]
- "error_errorhandler_errorhandler_handleerror": ".handleError()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L73 | neighbors=[ErrorHandler, .handleConfigurationError(), .getStackTrace(), .incrementCount(), .setLastError(), getDescription()]
- "exceptions_apiexception_apiexception": "ApiException" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/exceptions/ApiException.java:L8 | neighbors=[ApiException.java, Exception, .ApiException(), .getCurrentBalance(), .getErrorData(), .getErrorMessage()]
- "ffa_bountymanager_bountymanager": "BountyManager" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ffa/BountyManager.java:L18 | neighbors=[BountyManager.java, BharatPVP, BountyEntry, .BountyManager(), .calcReward(), .checkAndPlaceBounty()]
- "gui_blackmarketgui_blackmarketgui": "BlackMarketGUI" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/gui/BlackMarketGUI.java:L24 | neighbors=[BlackMarketGUI.java, BharatPolice, BlackMarketItem, .BlackMarketGUI(), .onClick(), .onClose()]
- "gui_confirmcancelmenu": "ConfirmCancelMenu.java" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/ConfirmCancelMenu.java:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…, e77f6ba Permanent backup of BharatMC V5…, BMCOrders, bukkit, ConfirmCancelMenu, ItemMeta]
- "gui_confirmdelivermenu": "ConfirmDeliverMenu.java" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/ConfirmDeliverMenu.java:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…, e77f6ba Permanent backup of BharatMC V5…, BMCOrders, bukkit, ConfirmDeliverMenu, ItemMeta]
- "gui_confirmdelivermenu_confirmdelivermenu": "ConfirmDeliverMenu" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/ConfirmDeliverMenu.java:L22 | neighbors=[ConfirmDeliverMenu.java, BaseMenu, .buildGui(), .ConfirmDeliverMenu(), .handleClick(), .makeButton()]
- "gui_confirmpurchasemenu_confirmpurchasemenu": "ConfirmPurchaseMenu" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/ConfirmPurchaseMenu.java:L18 | neighbors=[ConfirmPurchaseMenu.java, BaseMenu, .ConfirmPurchaseMenu(), .getInventory(), .onClick(), .open()]
- "gui_enderseemenu_enderseemenu": "EnderSeeMenu" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/EnderSeeMenu.java:L16 | neighbors=[EnderSeeMenu.java, BaseMenu, .EnderSeeMenu(), .getInventory(), .handleClose(), .load()]
- "gui_rtpgui": "RtpGui.java" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/gui/RtpGui.java:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…, BharatRTP, bukkit, ConfigurationSection, RtpGui, Inventory]
- "gui_settingsmenu": "SettingsMenu.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/SettingsMenu.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, SettingsMenu, Inventory]
- "gui_shardshopmenu_shardshopmenu": "ShardShopMenu" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/ShardShopMenu.java:L23 | neighbors=[ShardShopMenu.java, BaseMenu, .getInventory(), .onClick(), .open(), .openBedrockForm()]
- "hooks_bmcplaceholderexpansion_bmcplaceholderexpansion": "BMCPlaceholderExpansion" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/BMCPlaceholderExpansion.java:L16 | neighbors=[BMCPlaceholderExpansion.java, BharatCore, Cache, .BMCPlaceholderExpansion(), .getAuthor(), .getIdentifier()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-011.json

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
