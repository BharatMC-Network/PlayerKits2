# Node Description Batch 16 of 206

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

- "matchmaking_duelrequestmanager_duelrequestmanager": "DuelRequestManager" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/matchmaking/DuelRequestManager.java:L17 | neighbors=[DuelRequestManager.java, BharatPVP, DuelRequest, .acceptRequest(), .DuelRequestManager(), .receiveRemoteRequest()]
- "matchmaking_queuedplayer_queuedplayer": "QueuedPlayer" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/matchmaking/QueuedPlayer.java:L5 | neighbors=[QueuedPlayer.java, .getEloTolerance(), .getMode(), .getSecondsInQueue(), .getStartingElo(), .getTier()]
- "messages_messagemanager_messagemanager": "MessageManager" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageManager.java:L10 | neighbors=[MessageManager.java, .addMessage(), .clearMessages(), .formatMessageWithPlaceholderAPI(), .getAvailableKeys(), .getMessage()]
- "model_contract_contract": "Contract" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Contract.java:L5 | neighbors=[Contract.java, .Contract(), .getBonus(), .getExpiresAt(), .getHunterId(), .getId()]
- "model_playerdatakit_playerdatakit": "PlayerDataKit" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerDataKit.java:L3 | neighbors=[PlayerDataKit.java, .getCooldown(), .getName(), .isBought(), .isOneTime(), .PlayerDataKit()]
- "module_modulemanager": "ModuleManager.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/ModuleManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, ConfigType, CustomCommandHandler, DeluxeHubPlugin, FileConfiguration]
- "module_modulemanager_modulemanager": "ModuleManager" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/ModuleManager.java:L26 | neighbors=[ModuleManager.java, DeluxeHubPlugin, Module, .getDisabledWorlds(), .getModule(), .isEnabled()]
- "order": "Order" | kind=code-symbol | neighbors=[ConfirmCancelMenu.java, ConfirmCancelMenu, ConfirmDeliverMenu.java, ConfirmDeliverMenu, MyOrdersMenu.java, OrdersMenu.java]
- "placeholders_placeholdermanager": "PlaceholderManager.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, ApiException, BharatSync, BMCCoinApiClient, bukkit, JsonObject]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_writevarint": ".writeVarInt()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L499 | neighbors=[AbstractProtocolAdapter, .createChunkBatchFinished(), .createEmptyChunk(), .createHeldItemSlot(), .createOpenBook(), .createOpenScreen()]
- "pvp_bharatpvp": "BharatPVP.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/BharatPVP.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, CosmeticManager, DatabaseManager, JavaPlugin, KitManager]
- "ranking_playerprofile_playerprofile_getstats": ".getStats()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L114 | neighbors=[PlayerProfile, .getDeaths(), .getElo(), .getGlobalElo(), .getGlobalLosses(), .getGlobalWins()]
- "repository_databaserepository_databaserepository": "DatabaseRepository" | kind=code-symbol | source=Plugins/BMCCoinFlip/src/main/java/com/sryel/bmccoinflip/repository/DatabaseRepository.java:L15 | neighbors=[DatabaseRepository.java, BMCCoinFlip, .createTables(), .DatabaseRepository(), .getConnection(), .getHistory()]
- "service_coinflipmanager_coinflipmanager_saveactiveflips": ".saveActiveFlips()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L411 | neighbors=[CoinFlipManager, .cancel(), .cancelAllFor(), .create(), .finish(), .loadActiveFlips()]
- "service_trackingservice_trackingservice": "TrackingService" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/TrackingService.java:L19 | neighbors=[TrackingService.java, BmcBountyPlugin, BossBar, .removeBar(), .start(), .stop()]
- "store_storemessagemanager_storemessagemanager": "StoreMessageManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/StoreMessageManager.java:L20 | neighbors=[StoreMessageManager.java, BharatCore, FileConfiguration, .getPrefix(), .getRaw(), .getStringList()]
- "sync_storesyncmanager": "StoreSyncManager.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/sync/StoreSyncManager.java:L1 | neighbors=[2a33a33 feat: redesign status monitor a…, 2be366c feat(login): handle force_logou…, 8020bf4 feat(core): implement vanish pr…, BharatLogin, JsonObject, Player]
- "team": "Team" | kind=code-symbol | neighbors=[TeamCommands.java, PAPIExpansion.java, DeathListener.java, TeamListener.java, TeamStatsListener.java, GlowManager.java]
- "tickmanager": "TickManager" | kind=code-symbol | neighbors=[DeluxeHubPlugin.java, DeluxeHubPlugin, AbstractInventory.java, AbstractInventory, PvPMode.java, PvPMode]
- "tracking_expirationtracker": "ExpirationTracker.java" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/tracking/ExpirationTracker.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BMCToolsPlugin, bukkit, CustomItemService, Inventory, ItemStack]
- "ui_leaderboardmanager_leaderboardmanager": "LeaderboardManager" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/LeaderboardManager.java:L16 | neighbors=[LeaderboardManager.java, ArmorStand, BharatPVP, Location, .clearHolograms(), .LeaderboardManager()]
- "ui_scoreboardmanager": "ScoreboardManager.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/ScoreboardManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, ChatColor, FastBoard, FileConfiguration, Listener]
- "ui_settingsgui": "SettingsGui.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/SettingsGui.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, bukkit, Inventory, ItemMeta, ItemStack]
- "utility_itemstackbuilder": "ItemStackBuilder.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/ItemStackBuilder.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, ConfigurationSection, DeluxeHubPlugin, HeadHook, ItemMeta]
- "utils_actionutils_actionutils": "ActionUtils" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/ActionUtils.java:L20 | neighbors=[ActionUtils.java, .actionbar(), .closeInventory(), .consoleCommand(), .firework(), .getSoundByName()]
- "utils_bharatrtpextension_bharatrtpextension": "BharatRTPExtension" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/utils/BharatRTPExtension.java:L9 | neighbors=[BharatRTPExtension.java, BharatRTP, PlaceholderExpansion, .BharatRTPExtension(), .canRegister(), .getAuthor()]
- "utils_order_order": "Order" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/utils/Order.java:L10 | neighbors=[Order.java, ItemStack, Status, .getClaimableAmount(), .getPaidSoFar(), .getRemainingAmount()]
- "world_lobbyspawn": "LobbySpawn.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/LobbySpawn.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, ConfigType, DeluxeHubPlugin, FileConfiguration, Location]
- "world_lobbyspawn_lobbyspawn": "LobbySpawn" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/LobbySpawn.java:L16 | neighbors=[LobbySpawn.java, Location, Module, .getLocation(), .LobbySpawn(), .onDisable()]
- "api_bharatloginproviderimpl": "BharatLoginProviderImpl.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProviderImpl.java:L1 | neighbors=[BharatLoginProviderImpl, BharatLogin, DatabaseManager, Player, RedisManager, 8020bf4 feat(core): implement vanish pr…]
- "api_bharatmcapiimpl": "BharatMCAPIImpl.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/api/BharatMCAPIImpl.java:L1 | neighbors=[BharatMCAPIImpl, BharatSync, BMCCoinApiClient, JavaPlugin, JsonObject, Player]
- "arena_arenamanager": "ArenaManager.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/ArenaManager.java:L1 | neighbors=[ActiveMatch, ArenaManager, WorldCallback, BharatPVP, JsonObject, Location]
- "bmccoinflip_bmccoinflip": "BMCCoinFlip.java" | kind=code-symbol | source=Plugins/BMCCoinFlip/src/main/java/com/sryel/bmccoinflip/BMCCoinFlip.java:L1 | neighbors=[BMCCoinFlip, bukkit, CoinFlipApi, CoinFlipManager, DatabaseRepository, GuiManager]
- "coinflip_coinflipplugin": "CoinFlipPlugin.java" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/CoinFlipPlugin.java:L1 | neighbors=[CoinFlipPlugin, CoinFlipApi, CoinFlipManager, EconomyHook, GuiManager, JavaPlugin]
- "coinshop_coinshopcommand": "CoinShopCommand.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopCommand.java:L1 | neighbors=[BharatCore, CoinShopCommand, ItemStack, Material, Player, YamlConfiguration]
- "coinshop_coinshopmessagelistener": "CoinShopMessageListener.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopMessageListener.java:L1 | neighbors=[BharatCore, bukkit, CoinShopMessageListener, Player, PluginMessageListener, Sound]
- "command_authcommand_authcommand_resolveuuid": ".resolveUUID()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L1125 | neighbors=[AuthCommand, .handle2FAOff(), .handleAlts(), .handleForceAccountType(), .handleForceBlacklist(), .handleForceChangePassword()]
- "commands_arenacommand_arenacommand_savemeta": ".saveMeta()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/ArenaCommand.java:L114 | neighbors=[ArenaCommand, .createArena(), .linkKit(), .triggerSync(), .setAuthor(), .setDisplayName()]
- "commands_buildmodecommand": "BuildModeCommand.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/BuildModeCommand.java:L1 | neighbors=[bukkit, BuildModeCommand, ConfigType, DeluxeHubPlugin, FileConfiguration, JavaPlugin]
- "commands_economycommands": "EconomyCommands.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/EconomyCommands.java:L1 | neighbors=[BharatCore, bukkit, EconomyCommands, OfflinePlayer, Player, 166e706 Fix missing listener block for …]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-015.json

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
