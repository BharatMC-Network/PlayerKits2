# Node Description Batch 11 of 206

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

- "gui_coinflipholder_coinflipholder": "CoinFlipHolder" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/CoinFlipHolder.java:L10 | neighbors=[CoinFlipHolder.java, .bind(), .CoinFlipHolder(), .getBoundCoinFlip(), .getCoinFlipId(), .getInventory()]
- "gui_jailmenu_jailmenu": "JailMenu" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/JailMenu.java:L18 | neighbors=[JailMenu.java, BaseMenu, BharatCore, .formatTime(), .getInventory(), .JailMenu()]
- "gui_myordersmenu_myordersmenu": "MyOrdersMenu" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/MyOrdersMenu.java:L18 | neighbors=[MyOrdersMenu.java, BaseMenu, .addBottomRow(), .buildOrderItem(), .formatExpiry(), .handleClick()]
- "gui_ordersmenu": "OrdersMenu.java" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/gui/OrdersMenu.java:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…, e77f6ba Permanent backup of BharatMC V5…, BMCOrders, bukkit, ChatColor, OrdersMenu]
- "gui_playtimemenu_playtimemenu": "PlaytimeMenu" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/PlaytimeMenu.java:L24 | neighbors=[PlaytimeMenu.java, BaseMenu, .getInventory(), .loadItems(), .onClick(), .open()]
- "gui_rtpgui_rtpgui": "RtpGui" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/gui/RtpGui.java:L17 | neighbors=[RtpGui.java, BharatRTP, .createItem(), .open(), .openBedrockConfirmation(), .openBedrockSection()]
- "gui_settingsmenu_settingsmenu": "SettingsMenu" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/SettingsMenu.java:L19 | neighbors=[SettingsMenu.java, BaseMenu, .executeClickCommands(), .getInventory(), .onClick(), .open()]
- "gui_tpaacceptmenu": "TpaAcceptMenu.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/TpaAcceptMenu.java:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, TpaAcceptMenu]
- "gui_tpamenu": "TpaMenu.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/TpaMenu.java:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, ConfigManager]
- "gui_warpsmenu_warpsmenu": "WarpsMenu" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/WarpsMenu.java:L21 | neighbors=[WarpsMenu.java, BaseMenu, .getInventory(), .onClick(), .open(), .openBedrockForm()]
- "hooks_papiserverexpansion_papiserverexpansion": "PAPIServerExpansion" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIServerExpansion.java:L24 | neighbors=[PAPIServerExpansion.java, BharatCore, .canRegister(), .getAuthor(), .getIdentifier(), .getNetworkMax()]
- "hotbar_hotbarmanager_hotbarmanager": "HotbarManager" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarManager.java:L22 | neighbors=[HotbarManager.java, .changeToJoinSlot(), .getHotbarItems(), .giveItems(), .HotbarManager(), .onDisable()]
- "hotbar_playerhider": "PlayerHider.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/PlayerHider.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, ConfigType, ConfigurationSection, DeluxeHubPlugin, PlayerHider]
- "http_apiclient": "ApiClient.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/http/ApiClient.java:L1 | neighbors=[166e706 Fix missing listener block for …, 85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…, CommandJob, ConfigManager, Gson]
- "jobs_commandjobmanager_commandjobmanager_executecommand": ".executeCommand()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L370 | neighbors=[CommandJobManager, .executeCommandOnServer(), .findPlayerWithVariations(), .handleBroadcastCommand(), .handleDonorAnnouncementCommand(), .handleExecutionFailure()]
- "listeners_antiexploitlistener": "AntiExploitListener.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/AntiExploitListener.java:L1 | neighbors=[8020bf4 feat(core): implement vanish pr…, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, ItemStack]
- "listeners_antiexploitlistener_antiexploitlistener_ischeckenabled": ".isCheckEnabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/AntiExploitListener.java:L67 | neighbors=[AntiExploitListener, .getConfig(), .onAsyncChat(), .onBlockBreak(), .onBookEdit(), .onBowShoot()]
- "listeners_chatlistener_chatlistener": "ChatListener" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/ChatListener.java:L22 | neighbors=[ChatListener.java, BharatCore, Listener, .applyEmojisToString(), .applyItemLink(), .applyMentions()]
- "listeners_freezelistener_freezelistener": "FreezeListener" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/FreezeListener.java:L18 | neighbors=[FreezeListener.java, BharatCore, Listener, .FreezeListener(), .onAttack(), .onBreak()]
- "listeners_joinleavelistener": "JoinLeaveListener.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/JoinLeaveListener.java:L1 | neighbors=[166e706 Fix missing listener block for …, 8020bf4 feat(core): implement vanish pr…, 85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore]
- "listeners_joinleavelistener_joinleavelistener": "JoinLeaveListener" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/JoinLeaveListener.java:L27 | neighbors=[JoinLeaveListener.java, BharatCore, Listener, .checkPlayerPermissionOrGroup(), .getGroupMessage(), .JoinLeaveListener()]
- "manager_freezemanager_freezemanager": "FreezeManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FreezeManager.java:L10 | neighbors=[FreezeManager.java, BharatCore, .FreezeManager(), .grantTempMenuBypass(), .isFrozen(), .isScreenShareFrozen()]
- "manager_jailmanager": "JailManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/JailManager.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, ItemStack, Location]
- "manager_landsintegrationmanager": "LandsIntegrationManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L1 | neighbors=[8fcf5af chore: cleanup scrap files, upd…, BharatCore, bukkit, Listener, Location, LandsEventListener]
- "manager_teammanager": "TeamManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L1 | neighbors=[166e706 Fix missing listener block for …, 85d4ed9 Add Data Import/Export feature, b3ebde2 fix: team getBaseLimit uses cor…, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore]
- "messages_messagesender_messagesender": "MessageSender" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageSender.java:L8 | neighbors=[MessageSender.java, .broadcastMessage(), .broadcastMessages(), .getServerName(), .isPlayerOnline(), .sendActionBar()]
- "model_commonconfig_commonconfig": "CommonConfig" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/model/CommonConfig.java:L11 | neighbors=[CommonConfig.java, FileConfiguration, .CommonConfig(), .getConfig(), .getPath(), .getRoute()]
- "model_kitaction_kitaction": "KitAction" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/KitAction.java:L5 | neighbors=[KitAction.java, KitItem, .clone(), .getAction(), .getDisplayItem(), .isCountAsItem()]
- "model_kitrequirements_kitrequirements": "KitRequirements" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/KitRequirements.java:L6 | neighbors=[KitRequirements.java, .getActionsOnBuy(), .getExtraRequirements(), .getMessage(), .getPrice(), .isOneTimeRequirements()]
- "pinata_pinataconfigmanager": "PinataConfigManager.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataConfigManager.java:L1 | neighbors=[67bc0ce feat: implement force_execute f…, 8020bf4 feat(core): implement vanish pr…, e77f6ba Permanent backup of BharatMC V5…, BharatCore, BharatSync, bukkit]
- "placeholders_comprehensiveplaceholderexpansion": "ComprehensivePlaceholderExpansion.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L1 | neighbors=[166e706 Fix missing listener block for …, e77f6ba Permanent backup of BharatMC V5…, BharatSync, BMCCoinApiClient, bukkit, Cache]
- "pluginconfig": "PluginConfig" | kind=code-symbol | neighbors=[BMCCoinFlip.java, BMCCoinFlip, CoinFlipPlugin.java, CoinFlipPlugin, CoinFlipCommand.java, CoinFlipCommand]
- "redis_socialstreamconsumer_socialstreamconsumer": "SocialStreamConsumer" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L43 | neighbors=[SocialStreamConsumer.java, BharatMCSocial, Logger, .ack(), .consumeLoop(), .getMetrics()]
- "routing_externallimboroutingtest_externallimboroutingtest": "ExternalLimboRoutingTest" | kind=code-symbol | source=Plugins/bharatmc-login/src/test/java/com/bharatmc/login/routing/ExternalLimboRoutingTest.java:L22 | neighbors=[ExternalLimboRoutingTest.java, Player, RegisteredServer, .createMockPlayer(), .createMockServer(), .setUp()]
- "scheduledtask": "ScheduledTask" | kind=code-symbol | neighbors=[EmbeddedAuthCoordinator.java, EmbeddedAuthCoordinator, BharatLogin, VelocityMessageSender.java, FoliaSchedulerImpl.java, ServerAnalyticsTask]
- "service_coinflipmanager_joinresult": "JoinResult" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L460 | neighbors=[CoinFlipManager.java, CoinFlip, JoinState, .coinFlip(), .failed(), .insufficientFunds()]
- "socialconfig": "SocialConfig" | kind=code-symbol | neighbors=[SocialApiClient.java, SocialApiClient, PlayerConnectionListener.java, PlayerConnectionListener, MessageRouter.java, MessageRouter]
- "util_redirectutil": "RedirectUtil.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/util/RedirectUtil.java:L1 | neighbors=[2a33a33 feat: redesign status monitor a…, 417f204 Fix NoClassDefFoundError by rem…, 44ad086 fix(core): remove terrain wait …, 6404f60 feat(core): implement robust li…, 85d4ed9 Add Data Import/Export feature, 89322c9 fix(core): migrate to native pr…]
- "utils_bharatmcbanner_bharatmcbanner": "BharatMCBanner" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/utils/BharatMCBanner.java:L10 | neighbors=[BharatMCBanner.java, .BharatMCBanner(), .displayCompletionBanner(), .displayErrorBanner(), .displayFullStartupSequence(), .displayMainBanner()]
- "utils_inventoryitem_inventoryitem": "InventoryItem" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/InventoryItem.java:L14 | neighbors=[InventoryItem.java, Inventory, ItemMeta, ItemStack, .amount(), .dataValue()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-010.json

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
