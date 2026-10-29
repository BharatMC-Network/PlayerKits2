# Node Description Batch 15 of 206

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

- "core_servicelocator_servicelocator": "ServiceLocator" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/core/ServiceLocator.java:L21 | neighbors=[ServiceLocator.java, .clearServices(), .getInstance(), .getService(), .getServiceStats(), .hasService()]
- "edit_inventoryeditkititemsmanager_inventoryeditkititemsmanager": "InventoryEditKitItemsManager" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditKitItemsManager.java:L21 | neighbors=[InventoryEditKitItemsManager.java, .clickInventory(), .clickOffHand(), .InventoryEditKitItemsManager(), .openInventory(), .removeItemOffHand()]
- "embedded_embeddedauthcoordinator_embeddedauthcoordinator_onplayready": ".onPlayReady()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthCoordinator.java:L174 | neighbors=[EmbeddedAuthCoordinator, .cancelAuthTimeout(), .getServer(), .isAuthenticated(), .isInLimbo(), .releaseAndRedirect()]
- "gui_confirmcancelmenu_confirmcancelmenu": "ConfirmCancelMenu" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/ConfirmCancelMenu.java:L19 | neighbors=[ConfirmCancelMenu.java, BaseMenu, .buildGui(), .ConfirmCancelMenu(), .handleClick(), .makeButton()]
- "gui_guimanager_guimanager_handleclick": ".handleClick()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L226 | neighbors=[GuiManager, .isBountyPage(), .openBounties(), .openHistory(), .openHunters(), .openMain()]
- "gui_guimanager_guimanager_openhistory": ".openHistory()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L163 | neighbors=[GuiManager, .handleClick(), .openBedrockHistory(), .openBedrockMain(), .contentSlots(), .decorate()]
- "gui_ignorelistmenu": "IgnoreListMenu.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/IgnoreListMenu.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, IgnoreListMenu, Inventory]
- "gui_ignorelistmenu_ignorelistmenu": "IgnoreListMenu" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/IgnoreListMenu.java:L21 | neighbors=[IgnoreListMenu.java, BaseMenu, .getInventory(), .IgnoreListMenu(), .onClick(), .open()]
- "gui_invseemenu": "InvSeeMenu.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/InvSeeMenu.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, InvSeeMenu, Inventory]
- "gui_jailmenu": "JailMenu.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/JailMenu.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, JailMenu, Inventory]
- "gui_myordersmenu": "MyOrdersMenu.java" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/MyOrdersMenu.java:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…, e77f6ba Permanent backup of BharatMC V5…, BMCOrders, bukkit, MyOrdersMenu, ItemMeta]
- "gui_newordermenu": "NewOrderMenu.java" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/NewOrderMenu.java:L1 | neighbors=[8020bf4 feat(core): implement vanish pr…, b228fc5 Sync: SEO improvements and vari…, e77f6ba Permanent backup of BharatMC V5…, BMCOrders, bukkit, NewOrderMenu]
- "gui_tpaacceptmenu_tpaacceptmenu": "TpaAcceptMenu" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/TpaAcceptMenu.java:L15 | neighbors=[TpaAcceptMenu.java, BaseMenu, .getInventory(), .onClick(), .open(), .openBedrockForm()]
- "gui_tpamenu_tpamenu": "TpaMenu" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/TpaMenu.java:L18 | neighbors=[TpaMenu.java, BaseMenu, .getInventory(), .onClick(), .open(), .openBedrockForm()]
- "hooks_papishortexpansion_papishortexpansion": "PAPIShortExpansion" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIShortExpansion.java:L14 | neighbors=[PAPIShortExpansion.java, BharatCore, .canRegister(), .getAuthor(), .getIdentifier(), .getVersion()]
- "hotbar_hotbarmanager": "HotbarManager.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, ConfigType, DeluxeHubPlugin, FileConfiguration, HotbarManager]
- "impl_logincommand": "LoginCommand.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/LoginCommand.java:L1 | neighbors=[101d30f Optimize reflection, fix concur…, 6404f60 feat(core): implement robust li…, 8020bf4 feat(core): implement vanish pr…, 85d4ed9 Add Data Import/Export feature, 89322c9 fix(core): migrate to native pr…, d4183b8 Fix 1.20.2-1.21.4 LEVEL_CHUNK_W…]
- "internal_givekitinstructions_givekitinstructions": "GiveKitInstructions" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/internal/GiveKitInstructions.java:L3 | neighbors=[GiveKitInstructions.java, .GiveKitInstructions(), .isFromCommand(), .isIgnorePermission(), .isIgnoreRequirements(), .isRequirementsSatisfied()]
- "internal_playerkitsmessageresult_playerkitsmessageresult": "PlayerKitsMessageResult" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/internal/PlayerKitsMessageResult.java:L3 | neighbors=[PlayerKitsMessageResult.java, .error(), .getMessage(), .isError(), .isProceedToBuy(), .PlayerKitsMessageResult()]
- "inventory_inventorymanager_inventorymanager": "InventoryManager" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/InventoryManager.java:L14 | neighbors=[InventoryManager.java, AbstractInventory, DeluxeHubPlugin, .addInventory(), .getInventories(), .getInventory()]
- "inventoryholder": "InventoryHolder" | kind=code-symbol | neighbors=[BaseMenu.java, BaseMenu, BountyMenuHolder.java, BountyMenuHolder, CoinFlipHolder.java, CoinFlipHolder]
- "jobs_orderinfo_orderinfo": "OrderInfo" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/OrderInfo.java:L10 | neighbors=[OrderInfo.java, CommandJob, .getAmount(), .getCommands(), .getItemsDisplay(), .getOrderId()]
- "kits_kitmanager_kitmanager_applykit": ".applyKit()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/kits/KitManager.java:L57 | neighbors=[KitManager, .applyAxePvp(), .applyClassic(), .applyDefaultArmor(), .applyFFA(), .applyNodebuff()]
- "listeners_antiexploitlistener_antiexploitlistener_getconfig": ".getConfig()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/AntiExploitListener.java:L57 | neighbors=[AntiExploitListener, .handlePunishment(), .isCheckEnabled(), .isGlobalEnabled(), .onAsyncChat(), .onBlockBreak()]
- "listeners_expirationlistener": "ExpirationListener.java" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ExpirationListener.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Action, BMCToolsPlugin, CustomItemService, EquipmentSlot, ExpirationTracker]
- "listeners_fastmechanicslistener": "FastMechanicsListener.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/FastMechanicsListener.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Action, BharatCore, bukkit, ItemStack, Listener]
- "listeners_jaillistener": "JailListener.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/JailListener.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, f18bed0 feat(ticketing): unified multi-…, Action, BharatCore, ItemStack, JailManager]
- "listeners_menulistener_menulistener": "MenuListener" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/listeners/MenuListener.java:L14 | neighbors=[MenuListener.java, BMCOrders, Listener, .MenuListener(), .onClick(), .onClose()]
- "listeners_playerjoinlistener": "PlayerJoinListener.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/listeners/PlayerJoinListener.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatKeyall, BharatSync, BMCCoinApiClient, bukkit, CommandJobManager]
- "login_bharatlogin_bharatlogin_getlimboservername": ".getLimboServerName()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1950 | neighbors=[BharatLogin, .captureToLimbo(), .findInitialServer(), .findServer(), .getMap(), .isPlayerInLimbo()]
- "login_bharatlogin_bharatlogin_getmap": ".getMap()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1872 | neighbors=[BharatLogin, .applyGracePeriodIfEligible(), .doPreLogin(), .getAuthFallbackServers(), .getLimboServerName(), .isAuthFallbackEnabled()]
- "manager_chatcolormanager_chatcolormanager": "ChatColorManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ChatColorManager.java:L21 | neighbors=[ChatColorManager.java, BharatCore, .ChatColorManager(), .discoverPermissions(), .equip(), .getEquipped()]
- "manager_firmanager_firmanager": "FirManager" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/FirManager.java:L17 | neighbors=[FirManager.java, BharatPolice, Location, .fileFir(), .FirManager(), .getStationLocation()]
- "manager_moderationmanager": "ModerationManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ModerationManager.java:L1 | neighbors=[166e706 Fix missing listener block for …, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, ConfigurationSection]
- "manager_reportmanager_reportmanager": "ReportManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ReportManager.java:L19 | neighbors=[ReportManager.java, BharatCore, .clearHistory(), .getReportHistory(), .handleHelpOp(), .handleQuit()]
- "manager_teleportmanager": "TeleportManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeleportManager.java:L1 | neighbors=[166e706 Fix missing listener block for …, 4456bcf fix: add SchedulerUtil.BCTask n…, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BCTask, BharatCore]
- "managers_configmanager_configmanager": "ConfigManager" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/ConfigManager.java:L10 | neighbors=[ConfigManager.java, BharatRTP, FileConfiguration, .ConfigManager(), .getConfig(), .getGui()]
- "managers_matchmakingmanager_matchmakingmanager": "MatchmakingManager" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/MatchmakingManager.java:L20 | neighbors=[MatchmakingManager.java, BharatRTP, .getQueuePosition(), .getQueuePositionInZone(), .isInQueue(), .isInQueueOfZone()]
- "managers_playerdatamanager": "PlayerDataManager.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, BukkitRunnable, FileConfiguration, PlayerDataManager, MySQLConnection]
- "managers_verifymanager": "VerifyManager.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/VerifyManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, InventoryPlayer, ItemKitInventory, Kit, KitAction, KitInventory]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-014.json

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
