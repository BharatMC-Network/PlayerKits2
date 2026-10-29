# Node Description Batch 144 of 206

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

- "gamemode_survivalcommand_survivalcommand_survivalcommand": ".SurvivalCommand()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/gamemode/SurvivalCommand.java:L16 | neighbors=[SurvivalCommand]
- "glowmanager": "GlowManager" | kind=code-symbol | neighbors=[BharatCore]
- "godmanager": "GodManager" | kind=code-symbol | neighbors=[BharatCore]
- "gui_basemenu_basemenu_basemenu": ".BaseMenu()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/BaseMenu.java:L13 | neighbors=[BaseMenu]
- "gui_basemenu_basemenu_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/BaseMenu.java:L17 | neighbors=[BaseMenu]
- "gui_basemenu_basemenu_handleclick": ".handleClick()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/BaseMenu.java:L22 | neighbors=[BaseMenu]
- "gui_basemenu_basemenu_onclick": ".onClick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/BaseMenu.java:L7 | neighbors=[BaseMenu]
- "gui_blackmarketgui_blackmarketgui_onclose": ".onClose()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/gui/BlackMarketGUI.java:L196 | neighbors=[BlackMarketGUI]
- "gui_blackmarketgui_blackmarketgui_open": ".open()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/gui/BlackMarketGUI.java:L42 | neighbors=[BlackMarketGUI]
- "gui_bountymenuholder_bountymenuholder_bountymenuholder": ".BountyMenuHolder()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/BountyMenuHolder.java:L11 | neighbors=[BountyMenuHolder]
- "gui_bountymenuholder_bountymenuholder_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/BountyMenuHolder.java:L28 | neighbors=[BountyMenuHolder]
- "gui_bountymenuholder_bountymenuholder_page": ".page()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/BountyMenuHolder.java:L20 | neighbors=[BountyMenuHolder]
- "gui_bountymenuholder_bountymenuholder_setinventory": ".setInventory()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/BountyMenuHolder.java:L24 | neighbors=[BountyMenuHolder]
- "gui_bountymenuholder_bountymenuholder_type": ".type()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/BountyMenuHolder.java:L16 | neighbors=[BountyMenuHolder]
- "gui_chatcolormenu_chatcolormenu_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/ChatColorMenu.java:L46 | neighbors=[ChatColorMenu]
- "gui_chatcolormenu_chatcolormenu_onclick": ".onClick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/ChatColorMenu.java:L256 | neighbors=[ChatColorMenu]
- "gui_coinflipholder_coinflipholder_bind": ".bind()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/CoinFlipHolder.java:L44 | neighbors=[CoinFlipHolder]
- "gui_coinflipholder_coinflipholder_coinflipholder": ".CoinFlipHolder()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/CoinFlipHolder.java:L17 | neighbors=[CoinFlipHolder]
- "gui_coinflipholder_coinflipholder_getboundcoinflip": ".getBoundCoinFlip()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/CoinFlipHolder.java:L48 | neighbors=[CoinFlipHolder]
- "gui_coinflipholder_coinflipholder_getcoinflipid": ".getCoinFlipId()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/CoinFlipHolder.java:L40 | neighbors=[CoinFlipHolder]
- "gui_coinflipholder_coinflipholder_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/CoinFlipHolder.java:L23 | neighbors=[CoinFlipHolder]
- "gui_coinflipholder_coinflipholder_getpage": ".getPage()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/CoinFlipHolder.java:L36 | neighbors=[CoinFlipHolder]
- "gui_coinflipholder_coinflipholder_gettype": ".getType()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/CoinFlipHolder.java:L32 | neighbors=[CoinFlipHolder]
- "gui_coinflipholder_coinflipholder_setinventory": ".setInventory()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/CoinFlipHolder.java:L28 | neighbors=[CoinFlipHolder]
- "gui_confirmcancelmenu_confirmcancelmenu_handleclick": ".handleClick()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/ConfirmCancelMenu.java:L104 | neighbors=[ConfirmCancelMenu]
- "gui_confirmdelivermenu_confirmdelivermenu_handleclick": ".handleClick()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/ConfirmDeliverMenu.java:L140 | neighbors=[ConfirmDeliverMenu]
- "gui_confirmpurchasemenu_confirmpurchasemenu_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/ConfirmPurchaseMenu.java:L55 | neighbors=[ConfirmPurchaseMenu]
- "gui_confirmpurchasemenu_confirmpurchasemenu_onclick": ".onClick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/ConfirmPurchaseMenu.java:L60 | neighbors=[ConfirmPurchaseMenu]
- "gui_enderseemenu_enderseemenu_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/EnderSeeMenu.java:L57 | neighbors=[EnderSeeMenu]
- "gui_enderseemenu_enderseemenu_handleclose": ".handleClose()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/EnderSeeMenu.java:L88 | neighbors=[EnderSeeMenu]
- "gui_enderseemenu_enderseemenu_onclick": ".onClick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/EnderSeeMenu.java:L62 | neighbors=[EnderSeeMenu]
- "gui_enderseemenu_enderseemenu_open": ".open()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/EnderSeeMenu.java:L97 | neighbors=[EnderSeeMenu]
- "gui_enderseemenu_enderseemenu_sync": ".sync()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/EnderSeeMenu.java:L72 | neighbors=[EnderSeeMenu]
- "gui_freezemenu_freezemenu_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/FreezeMenu.java:L55 | neighbors=[FreezeMenu]
- "gui_freezemenu_freezemenu_onclick": ".onClick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/FreezeMenu.java:L60 | neighbors=[FreezeMenu]
- "gui_genericconfirmmenu_genericconfirmmenu_genericconfirmmenu": ".GenericConfirmMenu()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/GenericConfirmMenu.java:L18 | neighbors=[GenericConfirmMenu]
- "gui_genericconfirmmenu_genericconfirmmenu_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/GenericConfirmMenu.java:L28 | neighbors=[GenericConfirmMenu]
- "gui_genericconfirmmenu_genericconfirmmenu_onclick": ".onClick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/GenericConfirmMenu.java:L33 | neighbors=[GenericConfirmMenu]
- "gui_glowmenu_glowmenu_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/GlowMenu.java:L231 | neighbors=[GlowMenu]
- "gui_glowmenu_glowmenu_onclick": ".onClick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/GlowMenu.java:L251 | neighbors=[GlowMenu]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-143.json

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
