# Node Description Batch 24 of 206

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

- "embedded_embeddedauthcoordinator_embeddedauthcoordinator_releaseandredirect": ".releaseAndRedirect()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthCoordinator.java:L436 | neighbors=[EmbeddedAuthCoordinator, .onPlayReady(), .cleanup(), .cleanupWaiting(), .isAuthenticated(), .sendMessage()]
- "embedded_embeddedauthserver": "EmbeddedAuthServer.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthServer.java:L1 | neighbors=[f05fa83 fix(protocol): resolve 1.21.11 …, Channel, EmbeddedAuthServer, EventLoopGroup, Logger, ProxyServer]
- "embedded_embeddedauthsession_embeddedauthsession_handleloginpluginresponsedirect": ".handleLoginPluginResponseDirect()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L487 | neighbors=[EmbeddedAuthSession, .handleLoginPluginResponse(), .advanceState(), .enterPlay(), .readString(), .readVarInt()]
- "ffa_bountymanager": "BountyManager.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ffa/BountyManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, bukkit, BountyEntry, BountyManager, NamedTextColor]
- "gui_freezemenu_freezemenu": "FreezeMenu" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/FreezeMenu.java:L10 | neighbors=[FreezeMenu.java, BaseMenu, .FreezeMenu(), .getInventory(), .onClick(), .populate()]
- "gui_genericconfirmmenu": "GenericConfirmMenu.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/GenericConfirmMenu.java:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…, f18bed0 feat(ticketing): unified multi-…, bukkit, GenericConfirmMenu, Inventory, Material]
- "gui_genericconfirmmenu_genericconfirmmenu": "GenericConfirmMenu" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/GenericConfirmMenu.java:L11 | neighbors=[GenericConfirmMenu.java, BaseMenu, .GenericConfirmMenu(), .getInventory(), .onClick(), Inventory]
- "gui_guimanager_guimanager_createanimationinventory": ".createAnimationInventory()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L204 | neighbors=[GuiManager, .fill(), .namedItem(), .replace(), .safeSet(), .updateAnimation()]
- "gui_guimanager_guimanager_openconfirm": ".openConfirm()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L83 | neighbors=[GuiManager, .coinFlipItem(), .fill(), .head(), .namedItem(), .replace()]
- "gui_guimanager_guimanager_opensearch": ".openSearch()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L103 | neighbors=[GuiManager, .decorate(), .formatTime(), .openBedrockSearch(), .sound(), .value()]
- "head_databasehead": "DatabaseHead.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/hook/hooks/head/DatabaseHead.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, DeluxeHubPlugin, DatabaseHead, HeadDatabaseAPI, ItemStack, Listener]
- "hooks_luckpermssecurityhook": "LuckPermsSecurityHook.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/LuckPermsSecurityHook.java:L1 | neighbors=[166e706 Fix missing listener block for …, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, LuckPermsSecurityHook]
- "hooks_luckpermssecurityhook_luckpermssecurityhook": "LuckPermsSecurityHook" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/LuckPermsSecurityHook.java:L17 | neighbors=[LuckPermsSecurityHook.java, BharatCore, .checkGroupOrPermission(), .isDangerousNode(), .LuckPermsSecurityHook(), .onNodeAdd()]
- "hooks_papiserverexpansion": "PAPIServerExpansion.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIServerExpansion.java:L1 | neighbors=[8020bf4 feat(core): implement vanish pr…, e77f6ba Permanent backup of BharatMC V5…, BharatCore, bukkit, PAPIServerExpansion, OfflinePlayer]
- "hotbar_hotbaritem_hotbaritem_getplugin": ".getPlugin()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarItem.java:L49 | neighbors=[HotbarItem, .hotbarPlayerJoin(), .hotbarPlayerRespawn(), .hotbarWorldChange(), .onInventoryClick(), .onPlayerDropItem()]
- "http_enhancedapiclient_enhancedapiclient": "EnhancedApiClient" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/http/EnhancedApiClient.java:L18 | neighbors=[EnhancedApiClient.java, Gson, .EnhancedApiClient(), .sendHeartbeat(), .sendStatusReport(), .testConnection()]
- "impl_twofactorcommand": "TwoFactorCommand.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/TwoFactorCommand.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, f18bed0 feat(ticketing): unified multi-…, BaseAuthCommand, BharatLogin, TwoFactorCommand, Player]
- "impl_twofactorcommand_twofactorcommand": "TwoFactorCommand" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/TwoFactorCommand.java:L17 | neighbors=[TwoFactorCommand.java, BaseAuthCommand, .executeCommand(), .resolveSecret(), .sendFallbackQR(), .suggest()]
- "integrations_kitintegrationmanager_kitintegrationmanager": "KitIntegrationManager" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitIntegrationManager.java:L13 | neighbors=[KitIntegrationManager.java, BharatSync, .getAvailableKits(), .giveKit(), .isInventoryFull(), .KitIntegrationManager()]
- "inventories_customgui_customgui": "CustomGUI" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/inventories/CustomGUI.java:L12 | neighbors=[CustomGUI.java, AbstractInventory, FileConfiguration, .CustomGUI(), .getInventory(), .onEnable()]
- "inventory_inventoryitem_inventoryitem": "InventoryItem" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/InventoryItem.java:L8 | neighbors=[InventoryItem.java, ClickAction, .addClickAction(), .getClickActions(), .getItemStack(), .InventoryItem()]
- "inventory_inventorylistener": "InventoryListener.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/InventoryListener.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, InventoryListener, ItemStack, Listener, Material, ModuleType]
- "item_kititembannerdata_kititembannerdata": "KitItemBannerData" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemBannerData.java:L6 | neighbors=[KitItemBannerData.java, .clone(), .getBaseColor(), .getPatterns(), .KitItemBannerData(), .setBaseColor()]
- "item_kititemtrimdata_kititemtrimdata": "KitItemTrimData" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemTrimData.java:L3 | neighbors=[KitItemTrimData.java, .clone(), .getMaterial(), .getPattern(), .KitItemTrimData(), .setMaterial()]
- "items_customitem": "CustomItem.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/items/CustomItem.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, ConfigType, HotbarItem, HotbarManager, CustomItem, ItemStack]
- "items_customitemservice_customitemservice_refreshlore": ".refreshLore()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/items/CustomItemService.java:L139 | neighbors=[CustomItemService, .consumeIfExpired(), .createTool(), .formatExpirationDate(), .getDurationText(), .getExpiration()]
- "jobs_commandjobmanager_commandjobmanager_onplayerjoin": ".onPlayerJoin()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L914 | neighbors=[CommandJobManager, .buildSuccessMessageKey(), .checkPendingCommandsForPlayer(), .isVoteCommand(), .processCommandJob(), .getJob()]
- "jobs_commandjobmanager_offlineplayerjob": "OfflinePlayerJob" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1015 | neighbors=[CommandJobManager.java, CommandJob, .getJob(), .getQueuedTime(), .getRetryCount(), .incrementRetry()]
- "jsonarray": "JsonArray" | kind=code-symbol | neighbors=[ApiClient.java, KitScanner.java, KitSyncManager.java, FriendManager.java, FriendManager, ServerAnalyticsTask.java]
- "kitinventory": "KitInventory" | kind=code-symbol | neighbors=[MainCommand.java, InventoryConfigManager.java, InventoryEditPositionManager.java, InventoryManager.java, InventoryManager, KitsManager.java]
- "kits_kitintegrationmanager_kitintegrationmanager": "KitIntegrationManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/kits/KitIntegrationManager.java:L9 | neighbors=[KitIntegrationManager.java, BharatCore, .getPlayerKitsHook(), .giveKit(), .isInventoryFull(), .KitIntegrationManager()]
- "kits_kitmanager": "KitManager.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/kits/KitManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, ItemMeta, ItemStack, KitManager, Material]
- "listeners_afkwandlistener": "AFKWandListener.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/AFKWandListener.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Action, BharatCore, ItemStack, Listener, AFKWandListener]
- "listeners_chatlistener_chatlistener_onasyncchat": ".onAsyncChat()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/ChatListener.java:L31 | neighbors=[ChatListener, .applyEmojisToString(), .applyItemLink(), .applyMentions(), .getChatColor(), applyEmojisToString()]
- "listeners_chunkfreezelistener": "ChunkFreezeListener.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/ChunkFreezeListener.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, Listener, ChunkFreezeListener, Location]
- "listeners_chunkfreezelistener_chunkfreezelistener": "ChunkFreezeListener" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/ChunkFreezeListener.java:L27 | neighbors=[ChunkFreezeListener.java, BharatCore, Listener, .ChunkFreezeListener(), .onMove(), .onQuit()]
- "listeners_freezelistener": "FreezeListener.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/FreezeListener.java:L1 | neighbors=[166e706 Fix missing listener block for …, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, Listener, FreezeListener]
- "listeners_guilistener": "GuiListener.java" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/listeners/GuiListener.java:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…, BharatRTP, ConfigurationSection, Listener, GuiListener, Player]
- "listeners_inventoryeditlistener_inventoryeditlistener": "InventoryEditListener" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/listeners/InventoryEditListener.java:L18 | neighbors=[InventoryEditListener.java, Listener, .clickInventory(), .closeInventory(), .InventoryEditListener(), .onChat()]
- "listeners_inventorylistener": "InventoryListener.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/InventoryListener.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatCore, Inventory, ItemStack, Listener, InventoryListener]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-023.json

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
