# Node Description Batch 9 of 206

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

- "ajneb97_maincommand": "MainCommand.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/MainCommand.java:L1 | neighbors=[MainCommand, bukkit, CommandExecutor, FileConfiguration, InventoryPlayer, Kit]
- "ajneb97_maincommand_maincommand_oncommand": ".onCommand()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/MainCommand.java:L30 | neighbors=[MainCommand, .claim(), .claimKitShortCommand(), .create(), .delete(), .edit()]
- "api_bharatloginproviderimpl_bharatloginproviderimpl": "BharatLoginProviderImpl" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProviderImpl.java:L11 | neighbors=[BharatLoginProviderImpl.java, .BharatLoginProviderImpl(), .forceEndSession(), .forceStartSession(), .getOfflineUUID(), .getRole()]
- "coinflip_coinflipplugin_coinflipplugin": "CoinFlipPlugin" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/CoinFlipPlugin.java:L17 | neighbors=[CoinFlipPlugin.java, .getApi(), .getScheduler(), .onDisable(), .onEnable(), .reloadCoinFlip()]
- "coinshop_coinshopeditorcategorymenu": "CoinShopEditorCategoryMenu.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopEditorCategoryMenu.java:L1 | neighbors=[BaseMenu, BharatCore, bukkit, CoinShopEditorCategoryMenu, ConfigurationSection, Inventory]
- "coinshop_coinshopeditormainmenu": "CoinShopEditorMainMenu.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopEditorMainMenu.java:L1 | neighbors=[BaseMenu, BharatCore, bukkit, CoinShopEditorMainMenu, ConfigurationSection, Inventory]
- "coinshop_coinshopmainmenu_coinshopmainmenu": "CoinShopMainMenu" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopMainMenu.java:L27 | neighbors=[CoinShopMainMenu.java, BaseMenu, .CoinShopMainMenu(), .getInventory(), .loadCategories(), .onClick()]
- "command_authcommand": "AuthCommand.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L1 | neighbors=[BharatLogin, AuthCommand, Player, RegisteredServer, SimpleCommand, 2a33a33 feat: redesign status monitor a…]
- "command_bountycommand_bountycommand_oncommand": ".onCommand()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L37 | neighbors=[BountyCommand, .add(), .admin(), .help(), .inspect(), .reload()]
- "command_coinflipcommand": "CoinFlipCommand.java" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/command/CoinFlipCommand.java:L1 | neighbors=[BMCCoinFlip, bukkit, CoinFlipManager, CoinFlipPlugin, CoinFlipCommand, CommandExecutor]
- "commands_broadcastcommands_broadcastcommands": "BroadcastCommands" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/BroadcastCommands.java:L21 | neighbors=[BroadcastCommands.java, BharatCore, CommandExecutor, .BroadcastCommands(), .getMessage(), .handleGlobal()]
- "commands_flycommand": "FlyCommand.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/FlyCommand.java:L1 | neighbors=[BaseCommand, BharatCore, bukkit, FlyCommand, DeluxeHubPlugin, FlyManager]
- "commands_flycommand_flycommand": "FlyCommand" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/FlyCommand.java:L24 | neighbors=[FlyCommand.java, BaseCommand, BharatCore, .addTime(), .fly(), .FlyCommand()]
- "commands_partycommand_partycommand": "PartyCommand" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/PartyCommand.java:L17 | neighbors=[PartyCommand.java, BharatPVP, .announce(), .broadcastToParty(), .create(), .disband()]
- "commands_teamcommands": "TeamCommands.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L1 | neighbors=[BharatCore, bukkit, TeamCommands, Location, OfflinePlayer, Player]
- "commands_tpacommands_tpacommands": "TpaCommands" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TpaCommands.java:L18 | neighbors=[TpaCommands.java, BharatCore, .handleRequest(), .handleResponse(), .tpa(), .tpaCancel()]
- "config_serverdetector_serverdetector": "ServerDetector" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ServerDetector.java:L16 | neighbors=[ServerDetector.java, .detectCurrentServer(), .getAvailableServerNames(), .getDetectedServerName(), .getServerAddress(), .initialize()]
- "databasemanager": "DatabaseManager" | kind=code-symbol | neighbors=[BharatLoginProviderImpl.java, BharatCore, BmcBountyPlugin.java, BmcBountyPlugin, BharatLogin.java, BharatLogin]
- "edit_inventoryeditactionsmanager_inventoryeditactionsmanager": "InventoryEditActionsManager" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsManager.java:L21 | neighbors=[InventoryEditActionsManager.java, .addAction(), .clickAddAction(), .clickInventory(), .getInventoryEditActionsEditManager(), .getInventoryEditManager()]
- "edit_inventoryeditdisplaymanager": "InventoryEditDisplayManager.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditDisplayManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, InventoryEditDisplayManager, Inventory, InventoryItem, InventoryPlayer]
- "edit_inventoryeditkititemsmanager": "InventoryEditKitItemsManager.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditKitItemsManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, InventoryEditKitItemsManager, Inventory, InventoryPlayer, ItemMeta]
- "edit_inventoryeditrequirementsmanager": "InventoryEditRequirementsManager.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditRequirementsManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, InventoryEditRequirementsManager, Inventory, InventoryItem, InventoryPlayer]
- "embedded_embeddedauthchannelinitializer": "EmbeddedAuthChannelInitializer.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthChannelInitializer.java:L1 | neighbors=[41123c8 fix(embedded): fix LoginStart b…, 89322c9 fix(core): migrate to native pr…, 91e6163 fix(login): direct intercept Lo…, b70c954 fix(build): add missing Channel…, e3d3d1c fix(embedded-auth): drop unmapp…, e580535 fix(embedded-auth): directly pa…]
- "embedded_embeddedauthcoordinator": "EmbeddedAuthCoordinator.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthCoordinator.java:L1 | neighbors=[b420254 Fix 1.21.11 Auth-Limbo visual p…, c3dabcb fix(protocol): remove redundant…, c6913ab fix(login): remove waiting limb…, d4183b8 Fix 1.20.2-1.21.4 LEVEL_CHUNK_W…, f05fa83 fix(protocol): resolve 1.21.11 …, BharatLogin]
- "embedded_packetreader_packetreader": "PacketReader" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/PacketReader.java:L10 | neighbors=[PacketReader.java, ByteBuf, .getBuf(), .PacketReader(), .readBoolean(), .readFloat()]
- "gamemode": "GameMode" | kind=code-symbol | neighbors=[GamemodeAction.java, CommandManager.java, StaffCommands.java, AdventureCommand.java, CreativeCommand.java, GamemodeCommand.java]
- "gui_blackmarketgui": "BlackMarketGUI.java" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/gui/BlackMarketGUI.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, BharatCore, BharatPolice, BlackMarketItem, bukkit, BlackMarketGUI]
- "gui_confirmpurchasemenu": "ConfirmPurchaseMenu.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/ConfirmPurchaseMenu.java:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, ConfigurationSection]
- "gui_glowmenu_glowmenu": "GlowMenu" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/GlowMenu.java:L19 | neighbors=[GlowMenu.java, BaseMenu, .getInventory(), .GlowMenu(), .hasAnyUnlocks(), .onClick()]
- "gui_guimanager_guimanager_openbounties": ".openBounties()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L57 | neighbors=[GuiManager, .handleClick(), .openBedrockBounties(), .openBedrockMain(), .contentSlots(), .decorate()]
- "gui_homesmenu_homesmenu": "HomesMenu" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/HomesMenu.java:L21 | neighbors=[HomesMenu.java, BaseMenu, .getInventory(), .HomesMenu(), .onClick(), .open()]
- "gui_namecolormenu_namecolormenu": "NameColorMenu" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/NameColorMenu.java:L23 | neighbors=[NameColorMenu.java, BaseMenu, .getInventory(), .hasAnyUnlocks(), .hasPermission(), .NameColorMenu()]
- "gui_ordersmenu_ordersmenu": "OrdersMenu" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/OrdersMenu.java:L18 | neighbors=[OrdersMenu.java, BaseMenu, .addControlRow(), .buildOrderItem(), .formatExpiry(), .getFiltered()]
- "gui_perksmenu_perksmenu": "PerksMenu" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/PerksMenu.java:L23 | neighbors=[PerksMenu.java, BaseMenu, .getInventory(), .hasAnyUnlocks(), .hasPermission(), .onClick()]
- "gui_tagsmenu_tagsmenu": "TagsMenu" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/TagsMenu.java:L23 | neighbors=[TagsMenu.java, BaseMenu, .getInventory(), .hasAnyUnlocks(), .hasPermission(), .onClick()]
- "gui_warpsmenu": "WarpsMenu.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/WarpsMenu.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, WarpsMenu, Inventory]
- "hooks_playerkits2hook": "PlayerKits2Hook.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/hooks/PlayerKits2Hook.java:L1 | neighbors=[166e706 Fix missing listener block for …, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatSync, bukkit, PlayerKits2Hook]
- "http_bmccoinapiclient_bmccoinapiclient": "BMCCoinApiClient" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/http/BMCCoinApiClient.java:L25 | neighbors=[BMCCoinApiClient.java, ConfigManager, Gson, .BMCCoinApiClient(), .get(), .getAsync()]
- "integrations_kitsyncmanager": "KitSyncManager.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitSyncManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatSync, bukkit, FileConfiguration, HttpClient]
- "inventory_kitinventory_kitinventory": "KitInventory" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/KitInventory.java:L6 | neighbors=[KitInventory.java, .addKitItemOnFirstEmptySlot(), .addKitItemOnSlot(), .getItems(), .getName(), .getSlots()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-008.json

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
