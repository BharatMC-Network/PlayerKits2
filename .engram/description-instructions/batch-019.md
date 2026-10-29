# Node Description Batch 20 of 206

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

- "database_redismanager_redismanager_execute": ".execute()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L166 | neighbors=[RedisManager, .clear2FAPending(), .clearAllSessions(), .isClosed(), .refreshSessionExpiry(), .removePlayerServer()]
- "economy_economyhook_economyhook": "EconomyHook" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/economy/EconomyHook.java:L14 | neighbors=[EconomyHook.java, CoinFlipPlugin, Economy, .deposit(), .EconomyHook(), .has()]
- "edit_inventoryeditpositionmanager_inventoryeditpositionmanager": "InventoryEditPositionManager" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditPositionManager.java:L28 | neighbors=[InventoryEditPositionManager.java, .clickInventory(), .closeInventory(), .InventoryEditPositionManager(), .openInventory(), .setPosition()]
- "embedded_embeddedauthcoordinator_embeddedauthcoordinator_transitiontowaiting": ".transitionToWaiting()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthCoordinator.java:L343 | neighbors=[EmbeddedAuthCoordinator, .onPlayReady(), .cancelAuthTimeout(), .cleanupWaiting(), .getServer(), .isAuthenticated()]
- "embedded_embeddedauthpacketcodec": "EmbeddedAuthPacketCodec.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthPacketCodec.java:L1 | neighbors=[89322c9 fix(core): migrate to native pr…, be2031a Fix 1.20.2-1.20.4 RegistryData …, c3dabcb fix(protocol): remove redundant…, f05fa83 fix(protocol): resolve 1.21.11 …, ByteBuf, EmbeddedAuthPacketCodec]
- "embedded_embeddedauthsession_embeddedauthsession_channelread": ".channelRead()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L188 | neighbors=[EmbeddedAuthSession, .handleFinishedUpdate(), .handleHandshake(), .handleKnownPacks(), .handleLoginAcknowledged(), .handleLoginPluginResponse()]
- "events_playerauthenticatedevent_playerauthenticatedevent": "PlayerAuthenticatedEvent" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/events/PlayerAuthenticatedEvent.java:L7 | neighbors=[PlayerAuthenticatedEvent.java, Event, .getHandlerList(), .getHandlers(), .getPlayer(), .PlayerAuthenticatedEvent()]
- "exceptions_insufficientbalanceexception_insufficientbalanceexception": "InsufficientBalanceException" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/exceptions/InsufficientBalanceException.java:L6 | neighbors=[InsufficientBalanceException.java, ApiException, .getCurrentBalance(), .getPlayerName(), .getRequestedAmount(), .getShortfall()]
- "gui_basemenu_basemenu": "BaseMenu" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/BaseMenu.java:L8 | neighbors=[BaseMenu.java, BMCOrders, .BaseMenu(), .getInventory(), .handleClick(), .onClick()]
- "gui_enderseemenu": "EnderSeeMenu.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/EnderSeeMenu.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, EnderSeeMenu, Inventory]
- "gui_ordersmenu_ordersmenu_rebuild": ".rebuild()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/OrdersMenu.java:L85 | neighbors=[OrdersMenu, .handleClick(), .open(), .OrdersMenu(), .addControlRow(), .buildOrderItem()]
- "hikaridatasource": "HikariDataSource" | kind=code-symbol | neighbors=[DatabaseManager.java, DatabaseManager, HikariConnection.java, HikariConnection, DatabaseManager.java, DatabaseManager]
- "hooks_bharatcorehook_bharatcorehook": "BharatCoreHook" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/hooks/BharatCoreHook.java:L11 | neighbors=[BharatCoreHook.java, BharatSync, .BharatCoreHook(), .giveItem(), .isEnabled(), .setup()]
- "http_connectionpoolmanager_connectionpoolmanager": "ConnectionPoolManager" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/http/ConnectionPoolManager.java:L14 | neighbors=[ConnectionPoolManager.java, .ConnectionPoolManager(), .getHttpClient(), .getInstance(), .getPoolStats(), .scheduleCleanupTasks()]
- "impl_glistcommand": "GlistCommand.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/GlistCommand.java:L1 | neighbors=[6404f60 feat(core): implement robust li…, 8020bf4 feat(core): implement vanish pr…, b420254 Fix 1.21.11 Auth-Limbo visual p…, BharatLogin, GlistCommand, Player]
- "impl_logoutcommand": "LogoutCommand.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/LogoutCommand.java:L1 | neighbors=[8020bf4 feat(core): implement vanish pr…, 85d4ed9 Add Data Import/Export feature, b420254 Fix 1.21.11 Auth-Limbo visual p…, f18bed0 feat(ticketing): unified multi-…, BaseAuthCommand, BharatLogin]
- "integrations_kitintegrationmanager_kitresult": "KitResult" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitIntegrationManager.java:L62 | neighbors=[KitIntegrationManager.java, .fail(), .fallback(), .getMessage(), .isSuccess(), .KitResult()]
- "integrations_kitscanner": "KitScanner.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitScanner.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, KitScanner, ItemMeta, ItemStack, JsonArray, JsonObject]
- "inventories_customgui": "CustomGUI.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/inventories/CustomGUI.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, AbstractInventory, DeluxeHubPlugin, FileConfiguration, CustomGUI, Inventory]
- "inventoryeditmanager": "InventoryEditManager" | kind=code-symbol | neighbors=[PlayerKits2.java, PlayerKits2, InventoryEditActionsManager, InventoryEditDisplayManager, InventoryEditKitItemsManager, InventoryEditPositionManager]
- "inventoryitem": "InventoryItem" | kind=code-symbol | neighbors=[InventoryEditActionsEditManager.java, InventoryEditActionsManager.java, InventoryEditDisplayManager.java, InventoryEditManager.java, InventoryEditPositionManager.java, InventoryEditRequirementsManager.java]
- "jedispool": "JedisPool" | kind=code-symbol | neighbors=[RedisManager.java, RedisManager, RedisManager.java, RedisManager, BharatNode.java, BharatNode]
- "kits_kiteditormanager_kiteditormanager": "KitEditorManager" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/kits/KitEditorManager.java:L10 | neighbors=[KitEditorManager.java, BharatPVP, .enterEditor(), .isEditing(), .KitEditorManager(), .leaveEditor()]
- "kits_kitintegrationmanager_kitresult": "KitResult" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/kits/KitIntegrationManager.java:L43 | neighbors=[KitIntegrationManager.java, .fail(), .fallback(), .getMessage(), .isSuccess(), .KitResult()]
- "kits_playerkits2hook": "PlayerKits2Hook.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/kits/PlayerKits2Hook.java:L1 | neighbors=[8020bf4 feat(core): implement vanish pr…, BharatCore, bukkit, PlayerKits2Hook, Logger, Method]
- "listener_combatlistener_combatlistener": "CombatListener" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/CombatListener.java:L16 | neighbors=[CombatListener.java, BmcBountyPlugin, Listener, .asPlayer(), .CombatListener(), .key()]
- "listeners_antiexploitlistener_antiexploitlistener_handlepunishment": ".handlePunishment()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/AntiExploitListener.java:L73 | neighbors=[AntiExploitListener, .getConfig(), .kickPlayer(), .onBookEdit(), .onBowShoot(), .onEntityDamage()]
- "listeners_bungeechannellistener": "BungeeChannelListener.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/BungeeChannelListener.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, Listener, BungeeChannelListener]
- "listeners_bungeechannellistener_bungeechannellistener": "BungeeChannelListener" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/BungeeChannelListener.java:L18 | neighbors=[BungeeChannelListener.java, BharatCore, Listener, .addPendingTeleport(), .BungeeChannelListener(), .connectOther()]
- "listeners_pearlcooldownlistener": "PearlCooldownListener.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/PearlCooldownListener.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Action, BharatPVP, Listener, PearlCooldownListener, Material]
- "listeners_pearlpedalhandler_pearlpedalhandler_refunduse": ".refundUse()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L302 | neighbors=[PearlPedalHandler, .onPearlTeleport(), .onProjectileLaunch(), .findPearl(), .isPearlPedal(), .readHand()]
- "listeners_playertrackinglistener_playertrackinglistener": "PlayerTrackingListener" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/listeners/PlayerTrackingListener.java:L18 | neighbors=[PlayerTrackingListener.java, BharatLogin, .generateSessionId(), .getPlayerType(), .onDisconnect(), .onServerConnected()]
- "listeners_protectionlistener": "ProtectionListener.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/ProtectionListener.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, DuelMatch, Listener, ProtectionListener, MapManager]
- "listeners_voidlistener": "VoidListener.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/VoidListener.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, Listener, VoidListener, Location]
- "login_bharatlogin_bharatlogin_onkickedfromserver": ".onKickedFromServer()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1467 | neighbors=[BharatLogin, .cancelExternalLimboTimeout(), .debug(), .findInitialServer(), .getLimboServerName(), .getPlayer()]
- "manager_chatcolormanager": "ChatColorManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ChatColorManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatCore, bukkit, ConfigurationSection, FileConfiguration, ChatColorManager]
- "manager_combatmanager": "CombatManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CombatManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BCTask, BharatCore, bukkit, CombatManager]
- "manager_commandguardmanager": "CommandGuardManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CommandGuardManager.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, FileConfiguration, CommandGuardManager]
- "manager_keyallmanager_keyallmanager_format": ".format()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L649 | neighbors=[KeyallManager, .broadcastApproach(), .checkMilestones(), .runCountdown(), .runTimedCountdown(), .startPeriodicTask()]
- "manager_namecolormanager": "NameColorManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/NameColorManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatCore, bukkit, ConfigurationSection, FileConfiguration, NameColorManager]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-019.json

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
