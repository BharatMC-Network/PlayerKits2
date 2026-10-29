# Node Description Batch 88 of 206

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

- "gui_invseemenu_invseemenu_onclick": ".onClick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/InvSeeMenu.java:L144 | neighbors=[InvSeeMenu, .isFiller()]
- "gui_invseemenu_invseemenu_synctoinventory": ".syncToInventory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/InvSeeMenu.java:L209 | neighbors=[InvSeeMenu, .sync()]
- "gui_invseemenu_invseemenu_updateall": ".updateAll()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/InvSeeMenu.java:L251 | neighbors=[InvSeeMenu, .load()]
- "gui_jailmenu_jailmenu_formattime": ".formatTime()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/JailMenu.java:L81 | neighbors=[JailMenu, .populate()]
- "gui_jailmenu_jailmenu_jailmenu": ".JailMenu()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/JailMenu.java:L25 | neighbors=[JailMenu, .populate()]
- "gui_myordersmenu_myordersmenu_formatexpiry": ".formatExpiry()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/MyOrdersMenu.java:L227 | neighbors=[MyOrdersMenu, .buildOrderItem()]
- "gui_myordersmenu_myordersmenu_handleclick": ".handleClick()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/MyOrdersMenu.java:L178 | neighbors=[MyOrdersMenu, .rebuild()]
- "gui_myordersmenu_myordersmenu_makebutton": ".makeButton()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/MyOrdersMenu.java:L212 | neighbors=[MyOrdersMenu, .addBottomRow()]
- "gui_myordersmenu_myordersmenu_makeglass": ".makeGlass()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/MyOrdersMenu.java:L221 | neighbors=[MyOrdersMenu, .addBottomRow()]
- "gui_myordersmenu_myordersmenu_openbedrockform": ".openBedrockForm()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/MyOrdersMenu.java:L37 | neighbors=[MyOrdersMenu, .open()]
- "gui_namecolormenu_namecolormenu_namecolormenu": ".NameColorMenu()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/NameColorMenu.java:L31 | neighbors=[NameColorMenu, .hasAnyUnlocks()]
- "gui_namecolormenu_namecolormenu_onclick": ".onClick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/NameColorMenu.java:L203 | neighbors=[NameColorMenu, .hasPermission()]
- "gui_newordermenu_newordermenu_makebutton": ".makeButton()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/NewOrderMenu.java:L210 | neighbors=[NewOrderMenu, .rebuild()]
- "gui_newordermenu_newordermenu_makeglass": ".makeGlass()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/NewOrderMenu.java:L219 | neighbors=[NewOrderMenu, .rebuild()]
- "gui_ordersmenu_ordersmenu_formatexpiry": ".formatExpiry()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/OrdersMenu.java:L273 | neighbors=[OrdersMenu, .buildOrderItem()]
- "gui_ordersmenu_ordersmenu_makeglass": ".makeGlass()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/OrdersMenu.java:L267 | neighbors=[OrdersMenu, .addControlRow()]
- "gui_ordersmenu_ordersmenu_ordersmenu": ".OrdersMenu()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/OrdersMenu.java:L31 | neighbors=[OrdersMenu, .rebuild()]
- "gui_perksmenu_perksmenu_onclick": ".onClick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/PerksMenu.java:L204 | neighbors=[PerksMenu, .hasPermission()]
- "gui_perksmenu_perksmenu_perksmenu": ".PerksMenu()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/PerksMenu.java:L31 | neighbors=[PerksMenu, .hasAnyUnlocks()]
- "gui_playtimemenu_playtimemenu_onclick": ".onClick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/PlaytimeMenu.java:L152 | neighbors=[PlaytimeMenu, .loadItems()]
- "gui_playtimemenu_playtimemenu_open": ".open()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/PlaytimeMenu.java:L224 | neighbors=[PlaytimeMenu, .openBedrockForm()]
- "gui_playtimemenu_playtimemenu_openbedrockform": ".openBedrockForm()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/PlaytimeMenu.java:L232 | neighbors=[PlaytimeMenu, .open()]
- "gui_playtimemenu_playtimemenu_playtimemenu": ".PlaytimeMenu()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/PlaytimeMenu.java:L31 | neighbors=[PlaytimeMenu, .loadItems()]
- "gui_rtpgui_rtpgui_processbedrockteleport": ".processBedrockTeleport()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/gui/RtpGui.java:L200 | neighbors=[RtpGui, .openBedrockSection()]
- "gui_settingsmenu_settingsmenu_open": ".open()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/SettingsMenu.java:L566 | neighbors=[SettingsMenu, .openBedrockForm()]
- "gui_settingsmenu_settingsmenu_openbedrockform": ".openBedrockForm()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/SettingsMenu.java:L574 | neighbors=[SettingsMenu, .open()]
- "gui_settingsmenu_settingsmenu_processcustomitems": ".processCustomItems()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/SettingsMenu.java:L325 | neighbors=[SettingsMenu, .populate()]
- "gui_settingsmenu_settingsmenu_settingsmenu": ".SettingsMenu()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/SettingsMenu.java:L24 | neighbors=[SettingsMenu, .populate()]
- "gui_shardshopmenu_shardshopmenu_open": ".open()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/ShardShopMenu.java:L157 | neighbors=[ShardShopMenu, .openBedrockForm()]
- "gui_shardshopmenu_shardshopmenu_openbedrockform": ".openBedrockForm()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/ShardShopMenu.java:L165 | neighbors=[ShardShopMenu, .open()]
- "gui_shardshopmenu_shardshopmenu_populate": ".populate()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/ShardShopMenu.java:L41 | neighbors=[ShardShopMenu, .ShardShopMenu()]
- "gui_shardshopmenu_shardshopmenu_shardshopmenu": ".ShardShopMenu()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/ShardShopMenu.java:L29 | neighbors=[ShardShopMenu, .populate()]
- "gui_tagsmenu_tagsmenu_onclick": ".onClick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/TagsMenu.java:L218 | neighbors=[TagsMenu, .hasPermission()]
- "gui_tagsmenu_tagsmenu_tagsmenu": ".TagsMenu()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/TagsMenu.java:L31 | neighbors=[TagsMenu, .hasAnyUnlocks()]
- "gui_tpaacceptmenu_tpaacceptmenu_open": ".open()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/TpaAcceptMenu.java:L31 | neighbors=[TpaAcceptMenu, .openBedrockForm()]
- "gui_tpaacceptmenu_tpaacceptmenu_openbedrockform": ".openBedrockForm()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/TpaAcceptMenu.java:L39 | neighbors=[TpaAcceptMenu, .open()]
- "gui_tpaacceptmenu_tpaacceptmenu_populate": ".populate()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/TpaAcceptMenu.java:L65 | neighbors=[TpaAcceptMenu, .TpaAcceptMenu()]
- "gui_tpaacceptmenu_tpaacceptmenu_tpaacceptmenu": ".TpaAcceptMenu()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/TpaAcceptMenu.java:L21 | neighbors=[TpaAcceptMenu, .populate()]
- "gui_tpamenu_tpamenu_open": ".open()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/TpaMenu.java:L38 | neighbors=[TpaMenu, .openBedrockForm()]
- "gui_tpamenu_tpamenu_openbedrockform": ".openBedrockForm()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/TpaMenu.java:L46 | neighbors=[TpaMenu, .open()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-087.json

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
