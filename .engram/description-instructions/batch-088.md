# Node Description Batch 89 of 206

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

- "gui_tpamenu_tpamenu_populate": ".populate()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/TpaMenu.java:L93 | neighbors=[TpaMenu, .TpaMenu()]
- "gui_tpamenu_tpamenu_tpamenu": ".TpaMenu()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/TpaMenu.java:L26 | neighbors=[TpaMenu, .populate()]
- "gui_warpsmenu_warpsmenu_open": ".open()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/WarpsMenu.java:L200 | neighbors=[WarpsMenu, .openBedrockForm()]
- "gui_warpsmenu_warpsmenu_openbedrockform": ".openBedrockForm()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/WarpsMenu.java:L208 | neighbors=[WarpsMenu, .open()]
- "gui_warpsmenu_warpsmenu_placewarpitem": ".placeWarpItem()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/WarpsMenu.java:L150 | neighbors=[WarpsMenu, .populate()]
- "gui_warpsmenu_warpsmenu_warpsmenu": ".WarpsMenu()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/WarpsMenu.java:L27 | neighbors=[WarpsMenu, .populate()]
- "guitype": "GuiType" | kind=code-symbol | neighbors=[CoinFlipHolder, GuiListener.java]
- "head_databasehead_databasehead_ondatabaseload": ".onDatabaseLoad()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/hook/hooks/head/DatabaseHead.java:L28 | neighbors=[DatabaseHead, .onEnable()]
- "head_databasehead_databasehead_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/hook/hooks/head/DatabaseHead.java:L16 | neighbors=[DatabaseHead, .onDatabaseLoad()]
- "head_headhook_headhook": "HeadHook" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/hook/hooks/head/HeadHook.java:L5 | neighbors=[HeadHook.java, .getHead()]
- "headdatabaseapi": "HeadDatabaseAPI" | kind=code-symbol | neighbors=[DatabaseHead.java, DatabaseHead]
- "hook_pluginhook_pluginhook": "PluginHook" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/hook/PluginHook.java:L5 | neighbors=[PluginHook.java, .onEnable()]
- "hooks_bharatcorehook_bharatcorehook_bharatcorehook": ".BharatCoreHook()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/hooks/BharatCoreHook.java:L19 | neighbors=[BharatCoreHook, .setup()]
- "hooks_bharatcorehook_bharatcorehook_isenabled": ".isEnabled()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/hooks/BharatCoreHook.java:L47 | neighbors=[BharatCoreHook, .setup()]
- "hooks_bmcplaceholderexpansion_bmcplaceholderexpansion_onrequest": ".onRequest()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/BMCPlaceholderExpansion.java:L86 | neighbors=[BMCPlaceholderExpansion, .warmCache()]
- "hooks_bmcplaceholderexpansion_bmcplaceholderexpansion_warmcache": ".warmCache()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/BMCPlaceholderExpansion.java:L33 | neighbors=[BMCPlaceholderExpansion, .onRequest()]
- "hooks_excellentcrateshook_excellentcrateshook_excellentcrateshook": ".ExcellentCratesHook()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/hooks/ExcellentCratesHook.java:L33 | neighbors=[ExcellentCratesHook, .initialize()]
- "hooks_excellentcrateshook_excellentcrateshook_givekey": ".giveKey()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/hooks/ExcellentCratesHook.java:L120 | neighbors=[ExcellentCratesHook, .giveKeyOffline()]
- "hooks_excellentcrateshook_excellentcrateshook_givekeyoffline": ".giveKeyOffline()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/hooks/ExcellentCratesHook.java:L141 | neighbors=[ExcellentCratesHook, .giveKey()]
- "hooks_excellentcrateshook_excellentcrateshook_isenabled": ".isEnabled()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/hooks/ExcellentCratesHook.java:L89 | neighbors=[ExcellentCratesHook, .initialize()]
- "hooks_luckpermssecurityhook_luckpermssecurityhook_isdangerousnode": ".isDangerousNode()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/LuckPermsSecurityHook.java:L90 | neighbors=[LuckPermsSecurityHook, .onNodeAdd()]
- "hooks_luckpermssecurityhook_luckpermssecurityhook_onnodeadd": ".onNodeAdd()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/LuckPermsSecurityHook.java:L37 | neighbors=[LuckPermsSecurityHook, .isDangerousNode()]
- "hooks_papiexpansion_papiexpansion_formatshorttime": ".formatShortTime()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIExpansion.java:L19 | neighbors=[PAPIExpansion, .onRequest()]
- "hooks_papiexpansion_papiexpansion_onrequest": ".onRequest()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/hooks/PAPIExpansion.java:L35 | neighbors=[PAPIExpansion, .formatShortTime()]
- "hooks_papihook_papihook_isenabled": ".isEnabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIHook.java:L10 | neighbors=[PAPIHook, .parse()]
- "hooks_papihook_papihook_parse": ".parse()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIHook.java:L14 | neighbors=[PAPIHook, .isEnabled()]
- "hooks_papiserverexpansion_papiserverexpansion_getnetworkmax": ".getNetworkMax()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIServerExpansion.java:L117 | neighbors=[PAPIServerExpansion, .onRequest()]
- "hooks_papiserverexpansion_papiserverexpansion_getnetworkonline": ".getNetworkOnline()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIServerExpansion.java:L90 | neighbors=[PAPIServerExpansion, .onRequest()]
- "hooks_playerkits2hook_playerkits2hook_givekit": ".giveKit()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/hooks/PlayerKits2Hook.java:L262 | neighbors=[PlayerKits2Hook, .isEnabled()]
- "hooks_playerkits2hook_playerkits2hook_playerkits2hook": ".PlayerKits2Hook()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/hooks/PlayerKits2Hook.java:L39 | neighbors=[PlayerKits2Hook, .initialize()]
- "hooks_playerkits2hook_playerkits2hook_reconstructfromkititem": ".reconstructFromKitItem()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/hooks/PlayerKits2Hook.java:L209 | neighbors=[PlayerKits2Hook, .getKitItems()]
- "hooks_vaulteconomyprovider_vaulteconomyprovider_depositplayer": ".depositPlayer()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/VaultEconomyProvider.java:L142 | neighbors=[VaultEconomyProvider, .getBalance()]
- "hooksmanager": "HooksManager" | kind=code-symbol | neighbors=[DeluxeHubPlugin.java, DeluxeHubPlugin]
- "hotbar_hotbaritem_hotbaritem_getconfigurationsection": ".getConfigurationSection()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarItem.java:L83 | neighbors=[HotbarItem, .giveItem()]
- "hotbar_hotbaritem_hotbaritem_getslot": ".getSlot()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarItem.java:L67 | neighbors=[HotbarItem, .onInventoryClick()]
- "hotbar_hotbaritem_hotbaritem_oninteract": ".onInteract()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarItem.java:L61 | neighbors=[HotbarItem, .hotbarItemInteract()]
- "hotbar_hotbarmanager_hotbarmanager_changetojoinslot": ".changeToJoinSlot()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarManager.java:L77 | neighbors=[HotbarManager, .onPlayerJoin()]
- "hotbar_hotbarmanager_hotbarmanager_giveitems": ".giveItems()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarManager.java:L83 | neighbors=[HotbarManager, .onEnable()]
- "hotbar_hotbarmanager_hotbarmanager_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarManager.java:L63 | neighbors=[HotbarManager, .removeItems()]
- "hotbar_hotbarmanager_hotbarmanager_onplayerjoin": ".onPlayerJoin()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarManager.java:L31 | neighbors=[HotbarManager, .changeToJoinSlot()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-088.json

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
