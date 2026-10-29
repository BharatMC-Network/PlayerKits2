# Node Description Batch 87 of 206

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

- "gui_confirmcancelmenu_confirmcancelmenu_openbedrockform": ".openBedrockForm()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/ConfirmCancelMenu.java:L37 | neighbors=[ConfirmCancelMenu, .open()]
- "gui_confirmdelivermenu_confirmdelivermenu_confirmdelivermenu": ".ConfirmDeliverMenu()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/ConfirmDeliverMenu.java:L27 | neighbors=[ConfirmDeliverMenu, .buildGui()]
- "gui_confirmdelivermenu_confirmdelivermenu_makebutton": ".makeButton()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/ConfirmDeliverMenu.java:L183 | neighbors=[ConfirmDeliverMenu, .buildGui()]
- "gui_confirmdelivermenu_confirmdelivermenu_makeglass": ".makeGlass()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/ConfirmDeliverMenu.java:L192 | neighbors=[ConfirmDeliverMenu, .buildGui()]
- "gui_confirmdelivermenu_confirmdelivermenu_open": ".open()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/ConfirmDeliverMenu.java:L34 | neighbors=[ConfirmDeliverMenu, .openBedrockForm()]
- "gui_confirmdelivermenu_confirmdelivermenu_openbedrockform": ".openBedrockForm()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/ConfirmDeliverMenu.java:L42 | neighbors=[ConfirmDeliverMenu, .open()]
- "gui_confirmpurchasemenu_confirmpurchasemenu_confirmpurchasemenu": ".ConfirmPurchaseMenu()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/ConfirmPurchaseMenu.java:L25 | neighbors=[ConfirmPurchaseMenu, .populate()]
- "gui_confirmpurchasemenu_confirmpurchasemenu_open": ".open()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/ConfirmPurchaseMenu.java:L111 | neighbors=[ConfirmPurchaseMenu, .openBedrockForm()]
- "gui_confirmpurchasemenu_confirmpurchasemenu_openbedrockform": ".openBedrockForm()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/ConfirmPurchaseMenu.java:L119 | neighbors=[ConfirmPurchaseMenu, .open()]
- "gui_confirmpurchasemenu_confirmpurchasemenu_populate": ".populate()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/ConfirmPurchaseMenu.java:L34 | neighbors=[ConfirmPurchaseMenu, .ConfirmPurchaseMenu()]
- "gui_enderseemenu_enderseemenu_enderseemenu": ".EnderSeeMenu()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/EnderSeeMenu.java:L25 | neighbors=[EnderSeeMenu, .load()]
- "gui_enderseemenu_enderseemenu_load": ".load()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/EnderSeeMenu.java:L41 | neighbors=[EnderSeeMenu, .EnderSeeMenu()]
- "gui_freezemenu_freezemenu_freezemenu": ".FreezeMenu()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/FreezeMenu.java:L14 | neighbors=[FreezeMenu, .populate()]
- "gui_freezemenu_freezemenu_populate": ".populate()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/FreezeMenu.java:L19 | neighbors=[FreezeMenu, .FreezeMenu()]
- "gui_glowmenu_glowmenu_hasanyunlocks": ".hasAnyUnlocks()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/GlowMenu.java:L236 | neighbors=[GlowMenu, .GlowMenu()]
- "gui_glowmenu_glowmenu_open": ".open()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/GlowMenu.java:L127 | neighbors=[GlowMenu, .openBedrockForm()]
- "gui_glowmenu_glowmenu_openbedrockform": ".openBedrockForm()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/GlowMenu.java:L135 | neighbors=[GlowMenu, .open()]
- "gui_glowmenu_glowmenu_setup": ".setup()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/GlowMenu.java:L43 | neighbors=[GlowMenu, .GlowMenu()]
- "gui_guimanager_guimanager_material": ".material()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L302 | neighbors=[GuiManager, .decorate()]
- "gui_guimanager_guimanager_openbedrockbounties": ".openBedrockBounties()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L363 | neighbors=[GuiManager, .openBounties()]
- "gui_guimanager_guimanager_openbedrockhistory": ".openBedrockHistory()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L453 | neighbors=[GuiManager, .openHistory()]
- "gui_guimanager_guimanager_openbedrockhunters": ".openBedrockHunters()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L423 | neighbors=[GuiManager, .openHunters()]
- "gui_guimanager_guimanager_openbedrockstats": ".openBedrockStats()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L483 | neighbors=[GuiManager, .openStats()]
- "gui_guimanager_guimanager_sendactionbar": ".sendActionBar()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L285 | neighbors=[GuiManager, .openMain()]
- "gui_guimanager_guimanager_startanimation": ".startAnimation()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L114 | neighbors=[GuiManager, .createAnimationInventory()]
- "gui_guimanager_guimanager_wantedstars": ".wantedStars()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L307 | neighbors=[GuiManager, .wantedLabel()]
- "gui_guitype": "GuiType.java" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiType.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…]
- "gui_homesmenu_homesmenu_getinventory": ".getInventory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/HomesMenu.java:L171 | neighbors=[HomesMenu, .onClick()]
- "gui_homesmenu_homesmenu_homesmenu": ".HomesMenu()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/HomesMenu.java:L42 | neighbors=[HomesMenu, .populate()]
- "gui_homesmenu_homesmenu_onclick": ".onClick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/HomesMenu.java:L174 | neighbors=[HomesMenu, .getInventory()]
- "gui_homesmenu_homesmenu_openbedrockform": ".openBedrockForm()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/HomesMenu.java:L364 | neighbors=[HomesMenu, .open()]
- "gui_homesmenu_homesmenu_opennativedialog": ".openNativeDialog()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/HomesMenu.java:L282 | neighbors=[HomesMenu, .open()]
- "gui_homesmenu_homesmenu_populate": ".populate()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/HomesMenu.java:L75 | neighbors=[HomesMenu, .HomesMenu()]
- "gui_ignorelistmenu_ignorelistmenu_ignorelistmenu": ".IgnoreListMenu()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/IgnoreListMenu.java:L27 | neighbors=[IgnoreListMenu, .populate()]
- "gui_ignorelistmenu_ignorelistmenu_onclick": ".onClick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/IgnoreListMenu.java:L83 | neighbors=[IgnoreListMenu, .populate()]
- "gui_ignorelistmenu_ignorelistmenu_open": ".open()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/IgnoreListMenu.java:L104 | neighbors=[IgnoreListMenu, .openBedrockForm()]
- "gui_ignorelistmenu_ignorelistmenu_openbedrockform": ".openBedrockForm()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/IgnoreListMenu.java:L112 | neighbors=[IgnoreListMenu, .open()]
- "gui_invseemenu_invseemenu_getfiller": ".getFiller()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/InvSeeMenu.java:L185 | neighbors=[InvSeeMenu, .applyToGui()]
- "gui_invseemenu_invseemenu_invseemenu": ".InvSeeMenu()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/InvSeeMenu.java:L42 | neighbors=[InvSeeMenu, .load()]
- "gui_invseemenu_invseemenu_isfiller": ".isFiller()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/InvSeeMenu.java:L179 | neighbors=[InvSeeMenu, .onClick()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-086.json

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
