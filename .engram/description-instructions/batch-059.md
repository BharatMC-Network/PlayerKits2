# Node Description Batch 60 of 206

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

- "gui_rtpgui_rtpgui_createitem": ".createItem()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/gui/RtpGui.java:L262 | neighbors=[RtpGui, .openConfirmationGui(), .openSection()]
- "gui_rtpgui_rtpgui_open": ".open()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/gui/RtpGui.java:L24 | neighbors=[RtpGui, .openBedrockSection(), .openSection()]
- "gui_rtpgui_rtpgui_openbedrockconfirmation": ".openBedrockConfirmation()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/gui/RtpGui.java:L78 | neighbors=[RtpGui, .playSound(), .openConfirmationGui()]
- "gui_rtpgui_rtpgui_openqueuegui": ".openQueueGui()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/gui/RtpGui.java:L32 | neighbors=[RtpGui, .openBedrockSection(), .openSection()]
- "gui_settingsmenu_settingsmenu_executeclickcommands": ".executeClickCommands()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/SettingsMenu.java:L369 | neighbors=[SettingsMenu, .populate(), .onClick()]
- "gui_settingsmenu_settingsmenu_onclick": ".onClick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/SettingsMenu.java:L400 | neighbors=[SettingsMenu, .executeClickCommands(), .populate()]
- "gui_tagsmenu_tagsmenu_hasanyunlocks": ".hasAnyUnlocks()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/TagsMenu.java:L43 | neighbors=[TagsMenu, .hasPermission(), .TagsMenu()]
- "gui_tagsmenu_tagsmenu_open": ".open()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/TagsMenu.java:L77 | neighbors=[TagsMenu, .hasPermission(), .openBedrockForm()]
- "gui_tagsmenu_tagsmenu_openbedrockform": ".openBedrockForm()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/TagsMenu.java:L327 | neighbors=[TagsMenu, .open(), .hasPermission()]
- "gui_warpsmenu_warpsmenu_populate": ".populate()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/WarpsMenu.java:L42 | neighbors=[WarpsMenu, .placeWarpItem(), .WarpsMenu()]
- "head_headhook": "HeadHook.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/hook/hooks/head/HeadHook.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, HeadHook, ItemStack]
- "headhook": "HeadHook" | kind=code-symbol | neighbors=[BaseHead, DatabaseHead, ItemStackBuilder.java]
- "hook_pluginhook": "PluginHook.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/hook/PluginHook.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, DeluxeHubPlugin, PluginHook]
- "hooks_bharatcorehook_bharatcorehook_setup": ".setup()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/hooks/BharatCoreHook.java:L25 | neighbors=[BharatCoreHook, .BharatCoreHook(), .isEnabled()]
- "hooks_excellentcrateshook_excellentcrateshook_initialize": ".initialize()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/hooks/ExcellentCratesHook.java:L39 | neighbors=[ExcellentCratesHook, .ExcellentCratesHook(), .isEnabled()]
- "hooks_papihook_papihook": "PAPIHook" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIHook.java:L8 | neighbors=[PAPIHook.java, .isEnabled(), .parse()]
- "hooks_papiserverexpansion_papiserverexpansion_onrequest": ".onRequest()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIServerExpansion.java:L39 | neighbors=[PAPIServerExpansion, .getNetworkMax(), .getNetworkOnline()]
- "hooks_playerkits2hook_playerkits2hook_getkitnames": ".getKitNames()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/hooks/PlayerKits2Hook.java:L96 | neighbors=[PlayerKits2Hook, .getKitItems(), .isEnabled()]
- "hooks_playerkits2hook_playerkits2hook_initialize": ".initialize()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/hooks/PlayerKits2Hook.java:L45 | neighbors=[PlayerKits2Hook, .isEnabled(), .PlayerKits2Hook()]
- "hooks_tabhook": "TabHook.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/TabHook.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, TabHook]
- "hooks_tabhook_tabhook_cleartemporarygroup": ".clearTemporaryGroup()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/TabHook.java:L27 | neighbors=[TabHook, .isTabEnabled(), .setTemporaryGroup()]
- "hooks_tabhook_tabhook_istabenabled": ".isTabEnabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/TabHook.java:L11 | neighbors=[TabHook, .clearTemporaryGroup(), .setTemporaryGroup()]
- "hooks_tabhook_tabhook_settemporarygroup": ".setTemporaryGroup()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/TabHook.java:L15 | neighbors=[TabHook, .clearTemporaryGroup(), .isTabEnabled()]
- "hooks_vaulteconomyprovider_vaulteconomyprovider_has": ".has()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/VaultEconomyProvider.java:L97 | neighbors=[VaultEconomyProvider, .getBalance(), .withdrawPlayer()]
- "hooks_vaulteconomyprovider_vaulteconomyprovider_withdrawplayer": ".withdrawPlayer()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/VaultEconomyProvider.java:L117 | neighbors=[VaultEconomyProvider, .getBalance(), .has()]
- "hooks_worldguardhook": "WorldGuardHook.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/WorldGuardHook.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, WorldGuardHook, Location]
- "hotbar_hotbaritem_hotbaritem_hotbarplayerquit": ".hotbarPlayerQuit()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarItem.java:L201 | neighbors=[HotbarItem, .getHotbarManager(), .removeItem()]
- "hotbar_hotbarmanager_hotbarmanager_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarManager.java:L36 | neighbors=[HotbarManager, .giveItems(), .registerHotbarItem()]
- "http_bmccoinapiclient_bmccoinapiclient_getasync": ".getAsync()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/http/BMCCoinApiClient.java:L144 | neighbors=[BMCCoinApiClient, .handleErrorResponse(), .robustlyEncodeEndpoint()]
- "http_bmccoinapiclient_bmccoinapiclient_post": ".post()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/http/BMCCoinApiClient.java:L191 | neighbors=[BMCCoinApiClient, .handleErrorResponse(), .robustlyEncodeEndpoint()]
- "http_bmccoinapiclient_bmccoinapiclient_postasync": ".postAsync()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/http/BMCCoinApiClient.java:L235 | neighbors=[BMCCoinApiClient, .handleErrorResponse(), .robustlyEncodeEndpoint()]
- "http_connectionpoolmanager": "ConnectionPoolManager.java" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/http/ConnectionPoolManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, ConnectionPoolManager, HttpClient]
- "impl_twofactorcommand_twofactorcommand_executecommand": ".executeCommand()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/TwoFactorCommand.java:L40 | neighbors=[TwoFactorCommand, .resolveSecret(), .sendFallbackQR()]
- "integrations_kitsyncmanager_kitsyncmanager_fetchproducts": ".fetchProducts()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitSyncManager.java:L213 | neighbors=[KitSyncManager, .KitSyncManager(), .refreshProducts()]
- "integrations_kitsyncmanager_kitsyncmanager_sendtobackend": ".sendToBackend()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitSyncManager.java:L181 | neighbors=[KitSyncManager, .getProductName(), .syncKit()]
- "integrations_kitsyncmanager_kitsyncmanager_startautosynctask": ".startAutoSyncTask()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitSyncManager.java:L171 | neighbors=[KitSyncManager, .KitSyncManager(), .syncKit()]
- "integrations_kitsyncmanager_kitsyncmanager_synckit": ".syncKit()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitSyncManager.java:L115 | neighbors=[KitSyncManager, .startAutoSyncTask(), .sendToBackend()]
- "inventory_abstractinventory_abstractinventory_ontick": ".onTick()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/AbstractInventory.java:L62 | neighbors=[AbstractInventory, .getInventory(), .refreshInventory()]
- "inventory_abstractinventory_abstractinventory_openinventory": ".openInventory()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/AbstractInventory.java:L157 | neighbors=[AbstractInventory, .getInventory(), .refreshInventory()]
- "inventory_clickaction": "ClickAction.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/ClickAction.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, ClickAction, Player]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-059.json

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
