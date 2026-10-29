# Node Description Batch 45 of 206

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

- "events_playerregisterevent_playerregisterevent": "PlayerRegisterEvent" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerRegisterEvent.java:L8 | neighbors=[PlayerRegisterEvent.java, .getPlayer(), .PlayerRegisterEvent(), Player]
- "exceptions_apiexception_apiexception_getuserfriendlymessage": ".getUserFriendlyMessage()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/exceptions/ApiException.java:L70 | neighbors=[ApiException, .getCurrentBalance(), .getRequestedAmount(), .isInsufficientBalance()]
- "firmanager": "FirManager" | kind=code-symbol | neighbors=[BharatPolice.java, BharatPolice, FirCommand.java, FirCommand]
- "friendmanager": "FriendManager" | kind=code-symbol | neighbors=[PlayerConnectionListener.java, PlayerConnectionListener, BharatMCSocial.java, BharatMCSocial]
- "genericobjectpool": "GenericObjectPool" | kind=code-symbol | neighbors=[RedisManager.java, RedisManager, SocialRedisManager.java, SocialRedisManager]
- "gui_bountymenuholder": "BountyMenuHolder.java" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/BountyMenuHolder.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, BountyMenuHolder, Inventory, InventoryHolder]
- "gui_confirmcancelmenu_confirmcancelmenu_buildgui": ".buildGui()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/ConfirmCancelMenu.java:L64 | neighbors=[ConfirmCancelMenu, .makeButton(), .makeGlass(), .ConfirmCancelMenu()]
- "gui_confirmdelivermenu_confirmdelivermenu_buildgui": ".buildGui()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/ConfirmDeliverMenu.java:L94 | neighbors=[ConfirmDeliverMenu, .makeButton(), .makeGlass(), .ConfirmDeliverMenu()]
- "gui_guimanager_guimanager_contentslots": ".contentSlots()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L292 | neighbors=[GuiManager, .openBounties(), .openHistory(), .openHunters()]
- "gui_guimanager_guimanager_fill": ".fill()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L272 | neighbors=[GuiManager, .createAnimationInventory(), .namedItem(), .openConfirm()]
- "gui_guimanager_guimanager_formattime": ".formatTime()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L319 | neighbors=[GuiManager, .openBounties(), .openHistory(), .openSearch()]
- "gui_guimanager_guimanager_head": ".head()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L246 | neighbors=[GuiManager, .coinFlipItem(), .openConfirm(), .updateAnimation()]
- "gui_guimanager_guimanager_openbedrocksearch": ".openBedrockSearch()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L397 | neighbors=[GuiManager, .value(), .wantedLabel(), .openSearch()]
- "gui_guimanager_guimanager_opennewestbounties": ".openNewestBounties()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L61 | neighbors=[GuiManager, .handleClick(), .openBounties(), .reopenPaged()]
- "gui_guimanager_guimanager_replace": ".replace()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L296 | neighbors=[GuiManager, .coinFlipItem(), .createAnimationInventory(), .openConfirm()]
- "gui_guimanager_guimanager_updateanimation": ".updateAnimation()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L218 | neighbors=[GuiManager, .createAnimationInventory(), .head(), .safeSet()]
- "gui_guimanager_guimanager_value": ".value()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L326 | neighbors=[GuiManager, .openBedrockSearch(), .openBounties(), .openSearch()]
- "gui_invseemenu_invseemenu_applytogui": ".applyToGui()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/InvSeeMenu.java:L114 | neighbors=[InvSeeMenu, .getFiller(), .updateFromOffline(), .updateFromOnline()]
- "gui_invseemenu_invseemenu_updatefromonline": ".updateFromOnline()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/InvSeeMenu.java:L68 | neighbors=[InvSeeMenu, .load(), .applyToGui(), .getInventory()]
- "gui_myordersmenu_myordersmenu_addbottomrow": ".addBottomRow()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/MyOrdersMenu.java:L161 | neighbors=[MyOrdersMenu, .makeButton(), .makeGlass(), .rebuild()]
- "gui_newordermenu_newordermenu_setamount": ".setAmount()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/NewOrderMenu.java:L38 | neighbors=[NewOrderMenu, .handleClick(), .openBedrockForm(), .rebuild()]
- "gui_ordersmenu_ordersmenu_addcontrolrow": ".addControlRow()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/OrdersMenu.java:L164 | neighbors=[OrdersMenu, .makeButton(), .makeGlass(), .rebuild()]
- "gui_ordersmenu_ordersmenu_getfiltered": ".getFiltered()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/OrdersMenu.java:L112 | neighbors=[OrdersMenu, .handleClick(), .openBedrockForm(), .rebuild()]
- "guiitem": "GuiItem" | kind=code-symbol | neighbors=[CosmeticsGui.java, KitEditorGui.java, GuiUtils.java, GuiUtils]
- "homesmanager": "HomesManager" | kind=code-symbol | neighbors=[BharatCore.java, BharatCore, HomesCommands.java, HomesMenu.java]
- "hook_hooksmanager": "HooksManager.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/hook/HooksManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, DeluxeHubPlugin, HooksManager]
- "hooks_papihook": "PAPIHook.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIHook.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, PAPIHook, Player]
- "hooks_playerkits2hook_playerkits2hook_getkititems": ".getKitItems()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/hooks/PlayerKits2Hook.java:L119 | neighbors=[PlayerKits2Hook, .getKitNames(), .isEnabled(), .reconstructFromKitItem()]
- "hooks_tabhook_tabhook": "TabHook" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/TabHook.java:L9 | neighbors=[TabHook.java, .clearTemporaryGroup(), .isTabEnabled(), .setTemporaryGroup()]
- "hooks_vaulteconomyprovider_vaulteconomyprovider_getbalance": ".getBalance()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/VaultEconomyProvider.java:L76 | neighbors=[VaultEconomyProvider, .depositPlayer(), .has(), .withdrawPlayer()]
- "hooks_worldguardhook_worldguardhook": "WorldGuardHook" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/WorldGuardHook.java:L11 | neighbors=[WorldGuardHook.java, .isEnabled(), .isPvpAllowed(), .WorldGuardHook()]
- "hotbar_hotbaritem_hotbaritem_getitem": ".getItem()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarItem.java:L57 | neighbors=[HotbarItem, .hotbarItemInteract(), .onInventoryClick(), .removeItem()]
- "hotbar_hotbaritem_hotbaritem_hotbariteminteract": ".hotbarItemInteract()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarItem.java:L171 | neighbors=[HotbarItem, .getHotbarManager(), .getItem(), .onInteract()]
- "hotbar_hotbaritem_hotbaritem_hotbarplayerjoin": ".hotbarPlayerJoin()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarItem.java:L191 | neighbors=[HotbarItem, .getHotbarManager(), .getPlugin(), .giveItem()]
- "hotbar_hotbaritem_hotbaritem_hotbarplayerrespawn": ".hotbarPlayerRespawn()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarItem.java:L219 | neighbors=[HotbarItem, .getHotbarManager(), .getPlugin(), .giveItem()]
- "hotbar_hotbaritem_hotbaritem_ishotbaritem": ".isHotbarItem()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarItem.java:L166 | neighbors=[HotbarItem, .onInventoryClick(), .onPlayerDropItem(), .onPlayerSwapHandItems()]
- "hotbar_hotbaritem_hotbaritem_onplayerdropitem": ".onPlayerDropItem()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarItem.java:L142 | neighbors=[HotbarItem, .getHotbarManager(), .getPlugin(), .isHotbarItem()]
- "hotbar_hotbaritem_hotbaritem_onplayerswaphanditems": ".onPlayerSwapHandItems()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarItem.java:L154 | neighbors=[HotbarItem, .getHotbarManager(), .getPlugin(), .isHotbarItem()]
- "hotbar_hotbaritem_hotbaritem_removeitem": ".removeItem()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarItem.java:L102 | neighbors=[HotbarItem, .hotbarPlayerQuit(), .hotbarWorldChange(), .getItem()]
- "http_apiclient_apiclient_parsecommandjobs": ".parseCommandJobs()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/http/ApiClient.java:L326 | neighbors=[ApiClient, .fetchPendingCommands(), .fetchPendingCommandsSync(), .get()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-044.json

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
