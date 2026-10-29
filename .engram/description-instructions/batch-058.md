# Node Description Batch 59 of 206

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

- "embedded_packetwriter_packetwriter_writebyte": ".writeByte()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/PacketWriter.java:L68 | neighbors=[PacketWriter, .writeVarInt(), .writeVarLong()]
- "embedded_packetwriter_packetwriter_writestring": ".writeString()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/PacketWriter.java:L51 | neighbors=[PacketWriter, .writeBytes(), .writeVarInt()]
- "error_errorhandler_errorhandler_geterrorstats": ".getErrorStats()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L149 | neighbors=[ErrorHandler, .getCount(), .getLastErrorTime()]
- "events_playerauthsuccessevent": "PlayerAuthSuccessEvent.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerAuthSuccessEvent.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, PlayerAuthSuccessEvent, Player]
- "events_playerlogoutevent": "PlayerLogoutEvent.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerLogoutEvent.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, PlayerLogoutEvent, Player]
- "events_playerregisterevent": "PlayerRegisterEvent.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerRegisterEvent.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, PlayerRegisterEvent, Player]
- "exceptions_apiexception": "ApiException.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/exceptions/ApiException.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, ApiException, JsonObject]
- "gamemode_adventurecommand_adventurecommand": "AdventureCommand" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/gamemode/AdventureCommand.java:L14 | neighbors=[AdventureCommand.java, .adventure(), .AdventureCommand()]
- "gamemode_creativecommand_creativecommand": "CreativeCommand" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/gamemode/CreativeCommand.java:L14 | neighbors=[CreativeCommand.java, .creative(), .CreativeCommand()]
- "gamemode_spectatorcommand_spectatorcommand": "SpectatorCommand" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/gamemode/SpectatorCommand.java:L14 | neighbors=[SpectatorCommand.java, .spectator(), .SpectatorCommand()]
- "gamemode_survivalcommand_survivalcommand": "SurvivalCommand" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/gamemode/SurvivalCommand.java:L14 | neighbors=[SurvivalCommand.java, .survival(), .SurvivalCommand()]
- "gui_blackmarketgui_blackmarketgui_render": ".render()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/gui/BlackMarketGUI.java:L46 | neighbors=[BlackMarketGUI, .BlackMarketGUI(), .onClick()]
- "gui_chatcolormenu_chatcolormenu_chatcolormenu": ".ChatColorMenu()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/ChatColorMenu.java:L28 | neighbors=[ChatColorMenu, .hasAnyUnlocks(), .populateItems()]
- "gui_glowmenu_glowmenu_glowmenu": ".GlowMenu()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/GlowMenu.java:L26 | neighbors=[GlowMenu, .hasAnyUnlocks(), .setup()]
- "gui_guimanager_guimanager_isbountypage": ".isBountyPage()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L311 | neighbors=[GuiManager, .handleClick(), .navigation()]
- "gui_guimanager_guimanager_openadmin": ".openAdmin()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L214 | neighbors=[GuiManager, .decorate(), .sound()]
- "gui_homesmenu_homeslot": "HomeSlot" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/HomesMenu.java:L28 | neighbors=[HomesMenu.java, .HomeSlot(), Location]
- "gui_homesmenu_homesmenu_open": ".open()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/HomesMenu.java:L270 | neighbors=[HomesMenu, .openBedrockForm(), .openNativeDialog()]
- "gui_ignorelistmenu_ignorelistmenu_populate": ".populate()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/IgnoreListMenu.java:L35 | neighbors=[IgnoreListMenu, .IgnoreListMenu(), .onClick()]
- "gui_invseemenu_invseemenu_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/InvSeeMenu.java:L139 | neighbors=[InvSeeMenu, .sync(), .updateFromOnline()]
- "gui_invseemenu_invseemenu_sync": ".sync()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/InvSeeMenu.java:L192 | neighbors=[InvSeeMenu, .getInventory(), .syncToInventory()]
- "gui_invseemenu_invseemenu_updatefromoffline": ".updateFromOffline()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/InvSeeMenu.java:L87 | neighbors=[InvSeeMenu, .load(), .applyToGui()]
- "gui_jailmenu_jailmenu_populate": ".populate()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/JailMenu.java:L33 | neighbors=[JailMenu, .JailMenu(), .formatTime()]
- "gui_myordersmenu_myordersmenu_buildorderitem": ".buildOrderItem()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/MyOrdersMenu.java:L114 | neighbors=[MyOrdersMenu, .formatExpiry(), .rebuild()]
- "gui_myordersmenu_myordersmenu_open": ".open()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/MyOrdersMenu.java:L28 | neighbors=[MyOrdersMenu, .openBedrockForm(), .rebuild()]
- "gui_namecolormenu_namecolormenu_hasanyunlocks": ".hasAnyUnlocks()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/NameColorMenu.java:L43 | neighbors=[NameColorMenu, .hasPermission(), .NameColorMenu()]
- "gui_namecolormenu_namecolormenu_open": ".open()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/NameColorMenu.java:L70 | neighbors=[NameColorMenu, .hasPermission(), .openBedrockForm()]
- "gui_namecolormenu_namecolormenu_openbedrockform": ".openBedrockForm()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/NameColorMenu.java:L305 | neighbors=[NameColorMenu, .open(), .hasPermission()]
- "gui_newordermenu_newordermenu_handleclick": ".handleClick()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/NewOrderMenu.java:L157 | neighbors=[NewOrderMenu, .rebuild(), .setAmount()]
- "gui_newordermenu_newordermenu_open": ".open()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/NewOrderMenu.java:L42 | neighbors=[NewOrderMenu, .openBedrockForm(), .rebuild()]
- "gui_newordermenu_newordermenu_openbedrockform": ".openBedrockForm()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/NewOrderMenu.java:L51 | neighbors=[NewOrderMenu, .open(), .setAmount()]
- "gui_ordersmenu_ordersmenu_buildorderitem": ".buildOrderItem()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/OrdersMenu.java:L133 | neighbors=[OrdersMenu, .formatExpiry(), .rebuild()]
- "gui_ordersmenu_ordersmenu_handleclick": ".handleClick()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/OrdersMenu.java:L217 | neighbors=[OrdersMenu, .getFiltered(), .rebuild()]
- "gui_ordersmenu_ordersmenu_makebutton": ".makeButton()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/OrdersMenu.java:L258 | neighbors=[OrdersMenu, .addControlRow(), .rebuild()]
- "gui_ordersmenu_ordersmenu_open": ".open()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/OrdersMenu.java:L36 | neighbors=[OrdersMenu, .openBedrockForm(), .rebuild()]
- "gui_ordersmenu_ordersmenu_openbedrockform": ".openBedrockForm()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/OrdersMenu.java:L45 | neighbors=[OrdersMenu, .open(), .getFiltered()]
- "gui_perksmenu_perksmenu_hasanyunlocks": ".hasAnyUnlocks()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/PerksMenu.java:L43 | neighbors=[PerksMenu, .hasPermission(), .PerksMenu()]
- "gui_perksmenu_perksmenu_open": ".open()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/PerksMenu.java:L77 | neighbors=[PerksMenu, .hasPermission(), .openBedrockForm()]
- "gui_perksmenu_perksmenu_openbedrockform": ".openBedrockForm()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/PerksMenu.java:L311 | neighbors=[PerksMenu, .open(), .hasPermission()]
- "gui_playtimemenu_playtimemenu_loaditems": ".loadItems()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/PlaytimeMenu.java:L49 | neighbors=[PlaytimeMenu, .onClick(), .PlaytimeMenu()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-058.json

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
