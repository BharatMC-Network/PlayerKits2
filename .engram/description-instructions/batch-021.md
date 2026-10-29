# Node Description Batch 22 of 206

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

- "scheduler": "Scheduler" | kind=code-symbol | neighbors=[BountyCommand.java, ContractService.java, GuiManager.java, PlayerListener.java, VelocityMessageSender.java, VelocityMessageSender]
- "scheduler_bukkitschedulerimpl_bukkitschedulerimpl": "BukkitSchedulerImpl" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/BukkitSchedulerImpl.java:L10 | neighbors=[BukkitSchedulerImpl.java, Plugin, PluginScheduler, .BukkitSchedulerImpl(), .runTask(), .runTaskForEntity()]
- "scheduler_foliaschedulerimpl_foliaschedulerimpl": "FoliaSchedulerImpl" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/FoliaSchedulerImpl.java:L10 | neighbors=[FoliaSchedulerImpl.java, Plugin, PluginScheduler, .FoliaSchedulerImpl(), .runTask(), .runTaskForEntity()]
- "service_coinflipmanager_coinflipmanager_refund": ".refund()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L325 | neighbors=[CoinFlipManager, .cancel(), .cancelAllFor(), .create(), .loadActiveFlips(), .loadAndRefundPreviousFlips()]
- "service_trackingservice": "TrackingService.java" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/TrackingService.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, BmcBountyPlugin, BossBar, bukkit, Location, Player]
- "statefulredispubsubconnection": "StatefulRedisPubSubConnection" | kind=code-symbol | neighbors=[RedisManager.java, RedisManager.java, RedisManager, RedisSyncManager.java, RedisSyncManager, SocialRedisManager]
- "storage_orderdatabase": "OrderDatabase.java" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/storage/OrderDatabase.java:L1 | neighbors=[166e706 Fix missing listener block for …, e77f6ba Permanent backup of BharatMC V5…, BMCOrders, bukkit, FileConfiguration, HikariDataSource]
- "storage_orderdatabase_orderdatabase_getconnection": ".getConnection()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/storage/OrderDatabase.java:L103 | neighbors=[OrderDatabase, .createTables(), .deleteOrder(), .initializeConnection(), .loadByOwner(), .loadWithQuery()]
- "store_bharatmcapiimpl_bharatmcapiimpl": "BharatMCAPIImpl" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/BharatMCAPIImpl.java:L13 | neighbors=[BharatMCAPIImpl.java, BharatCore, BharatMCAPI, BMCCoinApiClient, .BharatMCAPIImpl(), .getBalance()]
- "store_storemodule": "StoreModule.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/StoreModule.java:L1 | neighbors=[8020bf4 feat(core): implement vanish pr…, BharatCore, BMCCoinApiClient, CommandExecutor, JsonObject, Player]
- "sync_storesyncmanager_storesyncmanager": "StoreSyncManager" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/sync/StoreSyncManager.java:L17 | neighbors=[StoreSyncManager.java, BharatLogin, StatefulRedisPubSubConnection, .handleAuthEvent(), .onPluginMessage(), .start()]
- "tasks_inventoryupdatetaskmanager": "InventoryUpdateTaskManager.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/tasks/InventoryUpdateTaskManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BukkitRunnable, Inventory, InventoryPlayer, ItemStack, Material]
- "ui_cosmeticsgui": "CosmeticsGui.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/CosmeticsGui.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, GuiItem, Material, Player, PlayerProfile]
- "ui_kiteditorgui": "KitEditorGui.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/KitEditorGui.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, GuiItem, ItemStack, LegacyComponentSerializer, Material]
- "ui_leaderboardgui": "LeaderboardGui.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/LeaderboardGui.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, bukkit, Material, NamedTextColor, Player]
- "util_authdebug_authdebug": "AuthDebug" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthDebug.java:L9 | neighbors=[AuthDebug.java, Logger, .AuthDebug(), .invariantViolation(), .isDebugEnabled(), .log()]
- "util_minimessageutil": "MiniMessageUtil.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MiniMessageUtil.java:L1 | neighbors=[166e706 Fix missing listener block for …, 8fcf5af chore: cleanup scrap files, upd…, e77f6ba Permanent backup of BharatMC V5…, BharatSync, LegacyComponentSerializer, MiniMessage]
- "utility_namespacedkeys": "NamespacedKeys.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/NamespacedKeys.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, DeluxeHubPlugin, JavaPlugin, NamespacedKey, get(), getKey()]
- "utility_placeholderutil_placeholderutil": "PlaceholderUtil" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/PlaceholderUtil.java:L17 | neighbors=[PlaceholderUtil.java, PlaceholderCache, .cleanupCache(), .clearCache(), .clearPlayerCache(), .replaceLuckPermsPlaceholders()]
- "utils_inventoryitem": "InventoryItem.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/InventoryItem.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Inventory, ItemMeta, ItemStack, KitItemSkullData, Material]
- "utils_jsonmessage_jsonmessage": "JSONMessage" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/JSONMessage.java:L12 | neighbors=[JSONMessage.java, BaseComponent, Player, .hover(), .JSONMessage(), .send()]
- "utils_nativedialog_nativedialog": "NativeDialog" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/NativeDialog.java:L25 | neighbors=[NativeDialog.java, Listener, Plugin, .NativeDialog(), .onClick(), .showButtonList()]
- "utils_otherutils_otherutils": "OtherUtils" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/OtherUtils.java:L12 | neighbors=[OtherUtils.java, .addRangeToList(), .getFireworkColorFromName(), .getTime(), .isLegacy(), .isNew()]
- "utils_schedulerutil_teamhometask": "TeamHomeTask" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/SchedulerUtil.java:L127 | neighbors=[SchedulerUtil.java, BCTask, Location, Player, .cancel(), .start()]
- "utils_teamgui_teammenuholder": "TeamMenuHolder" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L28 | neighbors=[TeamGUI.java, bukkit, Inventory, InventoryHolder, org, .getInventory()]
- "velocity_votecommand_votecommand": "VoteCommand" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteCommand.java:L15 | neighbors=[VoteCommand.java, BharatMCVoteVelocity, SimpleCommand, .execute(), .hasPermission(), .suggest()]
- "zone": "Zone" | kind=code-symbol | neighbors=[QueueCommand.java, RtpCommand.java, WildCommand.java, ZoneCommand.java, RtpGui.java, GuiListener.java]
- "action_actionmanager_actionmanager": "ActionManager" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/ActionManager.java:L14 | neighbors=[ActionManager.java, Action, .ActionManager(), .executeActions(), .load(), .registerAction()]
- "actions_gamemodeaction": "GamemodeAction.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/GamemodeAction.java:L1 | neighbors=[Action, GamemodeAction, bukkit, DeluxeHubPlugin, GameMode, Player]
- "actions_soundaction": "SoundAction.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/SoundAction.java:L1 | neighbors=[Action, SoundAction, bukkit, DeluxeHubPlugin, NamespacedKey, Player]
- "ajneb97_playerkits2_playerkits2_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L46 | neighbors=[PlayerKits2, .registerCommands(), .registerEvents(), .reloadPlayerDataSaveTask(), .setPrefix(), .setVersion()]
- "api_playerkitsapi": "PlayerKitsAPI.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/api/PlayerKitsAPI.java:L1 | neighbors=[PlayerKitsAPI, Kit, MessagesManager, Player, PlayerDataManager, PlayerKits2]
- "api_transactionresult_transactionresult": "TransactionResult" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/api/TransactionResult.java:L8 | neighbors=[TransactionResult.java, .getAmount(), .getMessage(), .getNewBalance(), .getTransactionId(), .isSuccess()]
- "bounty": "Bounty" | kind=code-symbol | neighbors=[BountyCommand.java, ContractService.java, DatabaseManager.java, GuiManager.java, BountyExpansion.java, BountyExpansion]
- "coinshop_chatpromptmanager": "ChatPromptManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/ChatPromptManager.java:L1 | neighbors=[BharatCore, ChatPromptManager, Listener, Player, YamlConfiguration, 85d4ed9 Add Data Import/Export feature]
- "coinshop_coinshopmessagelistener_coinshopmessagelistener": "CoinShopMessageListener" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopMessageListener.java:L27 | neighbors=[CoinShopMessageListener.java, BharatCore, .CoinShopMessageListener(), .onPluginMessageReceived(), .registerPending(), PendingPurchase]
- "command_baseauthcommand_baseauthcommand": "BaseAuthCommand" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/BaseAuthCommand.java:L11 | neighbors=[BaseAuthCommand.java, BharatLogin, .BaseAuthCommand(), .execute(), .executeCommand(), .suggest()]
- "command_customcommand_customcommand": "CustomCommand" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/CustomCommand.java:L6 | neighbors=[CustomCommand.java, .addAliases(), .CustomCommand(), .getActions(), .getAliases(), .getPermission()]
- "command_customcommandhandler_customcommandhandler": "CustomCommandHandler" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/CustomCommandHandler.java:L11 | neighbors=[CustomCommandHandler.java, .CustomCommandHandler(), .getCommands(), .onDisable(), .onEnable(), CustomCommand]
- "command_usercommandrouter_usercommandrouter": "UserCommandRouter" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/UserCommandRouter.java:L11 | neighbors=[UserCommandRouter.java, BaseAuthCommand, .execute(), .hasPermission(), .suggest(), .UserCommandRouter()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-021.json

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
