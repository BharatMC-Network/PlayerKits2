# Node Description Batch 145 of 206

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

- "gui_guimanager_guimanager_closeall": ".closeAll()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L171 | neighbors=[GuiManager]
- "gui_guimanager_guimanager_currentviewers": ".currentViewers()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L227 | neighbors=[GuiManager]
- "gui_guimanager_guimanager_guimanager": ".GuiManager()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L31 | neighbors=[GuiManager]
- "gui_guimanager_guimanager_isacceptslot": ".isAcceptSlot()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L196 | neighbors=[GuiManager]
- "gui_guimanager_guimanager_iscloseslot": ".isCloseSlot()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L192 | neighbors=[GuiManager]
- "gui_guimanager_guimanager_isdeclineslot": ".isDeclineSlot()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L200 | neighbors=[GuiManager]
- "gui_guimanager_guimanager_isnextslot": ".isNextSlot()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L188 | neighbors=[GuiManager]
- "gui_guimanager_guimanager_ispreviousslot": ".isPreviousSlot()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L184 | neighbors=[GuiManager]
- "gui_homesmenu_homeslot_homeslot": ".HomeSlot()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/HomesMenu.java:L34 | neighbors=[HomeSlot]
- "gui_ignorelistmenu_ignorelistmenu_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/IgnoreListMenu.java:L78 | neighbors=[IgnoreListMenu]
- "gui_invseemenu_invseemenu_handleclose": ".handleClose()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/InvSeeMenu.java:L233 | neighbors=[InvSeeMenu]
- "gui_invseemenu_invseemenu_isbeingviewed": ".isBeingViewed()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/InvSeeMenu.java:L263 | neighbors=[InvSeeMenu]
- "gui_invseemenu_invseemenu_updatefor": ".updateFor()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/InvSeeMenu.java:L257 | neighbors=[InvSeeMenu]
- "gui_jailmenu_jailmenu_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/JailMenu.java:L94 | neighbors=[JailMenu]
- "gui_jailmenu_jailmenu_onclick": ".onClick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/JailMenu.java:L99 | neighbors=[JailMenu]
- "gui_jailmenu_jailmenu_open": ".open()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/JailMenu.java:L90 | neighbors=[JailMenu]
- "gui_menutype": "MenuType.java" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/MenuType.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature]
- "gui_myordersmenu_myordersmenu_myordersmenu": ".MyOrdersMenu()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/MyOrdersMenu.java:L24 | neighbors=[MyOrdersMenu]
- "gui_namecolormenu_namecolormenu_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/NameColorMenu.java:L58 | neighbors=[NameColorMenu]
- "gui_newordermenu_newordermenu_clearawaitinginput": ".clearAwaitingInput()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/NewOrderMenu.java:L36 | neighbors=[NewOrderMenu]
- "gui_newordermenu_newordermenu_getawaitinginput": ".getAwaitingInput()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/NewOrderMenu.java:L35 | neighbors=[NewOrderMenu]
- "gui_newordermenu_newordermenu_newordermenu": ".NewOrderMenu()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/NewOrderMenu.java:L31 | neighbors=[NewOrderMenu]
- "gui_newordermenu_newordermenu_setpriceperitem": ".setPricePerItem()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/NewOrderMenu.java:L39 | neighbors=[NewOrderMenu]
- "gui_newordermenu_newordermenu_setselecteditem": ".setSelectedItem()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/NewOrderMenu.java:L40 | neighbors=[NewOrderMenu]
- "gui_perksmenu_perksmenu_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/PerksMenu.java:L64 | neighbors=[PerksMenu]
- "gui_playtimemenu_playtimemenu_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/PlaytimeMenu.java:L147 | neighbors=[PlaytimeMenu]
- "gui_rtpgui_rtpgui_rtpgui": ".RtpGui()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/gui/RtpGui.java:L20 | neighbors=[RtpGui]
- "gui_settingsmenu_settingsmenu_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/SettingsMenu.java:L395 | neighbors=[SettingsMenu]
- "gui_shardshopmenu_shardshopmenu_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/ShardShopMenu.java:L123 | neighbors=[ShardShopMenu]
- "gui_shardshopmenu_shardshopmenu_onclick": ".onClick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/ShardShopMenu.java:L128 | neighbors=[ShardShopMenu]
- "gui_tagsmenu_tagsmenu_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/TagsMenu.java:L64 | neighbors=[TagsMenu]
- "gui_tpaacceptmenu_tpaacceptmenu_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/TpaAcceptMenu.java:L112 | neighbors=[TpaAcceptMenu]
- "gui_tpaacceptmenu_tpaacceptmenu_onclick": ".onClick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/TpaAcceptMenu.java:L117 | neighbors=[TpaAcceptMenu]
- "gui_tpamenu_tpamenu_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/TpaMenu.java:L175 | neighbors=[TpaMenu]
- "gui_tpamenu_tpamenu_onclick": ".onClick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/TpaMenu.java:L180 | neighbors=[TpaMenu]
- "gui_warpsmenu_warpsmenu_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/WarpsMenu.java:L177 | neighbors=[WarpsMenu]
- "gui_warpsmenu_warpsmenu_onclick": ".onClick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/WarpsMenu.java:L182 | neighbors=[WarpsMenu]
- "head_basehead_basehead_gethead": ".getHead()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/hook/hooks/head/BaseHead.java:L31 | neighbors=[BaseHead]
- "head_basehead_basehead_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/hook/hooks/head/BaseHead.java:L26 | neighbors=[BaseHead]
- "head_databasehead_databasehead_gethead": ".getHead()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/hook/hooks/head/DatabaseHead.java:L23 | neighbors=[DatabaseHead]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-144.json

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
