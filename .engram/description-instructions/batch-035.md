# Node Description Batch 36 of 206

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

- "gui_rtpgui_rtpgui_openconfirmationgui": ".openConfirmationGui()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/gui/RtpGui.java:L40 | neighbors=[RtpGui, .openBedrockSection(), .createItem(), .openBedrockConfirmation(), .playSound()]
- "gui_rtpgui_rtpgui_opensection": ".openSection()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/gui/RtpGui.java:L110 | neighbors=[RtpGui, .open(), .openQueueGui(), .createItem(), .playSound()]
- "gui_rtpgui_rtpgui_playsound": ".playSound()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/gui/RtpGui.java:L255 | neighbors=[RtpGui, .openBedrockConfirmation(), .openBedrockSection(), .openConfirmationGui(), .openSection()]
- "gui_settingsmenu_settingsmenu_populate": ".populate()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/SettingsMenu.java:L35 | neighbors=[SettingsMenu, .executeClickCommands(), .onClick(), .processCustomItems(), .SettingsMenu()]
- "gui_tagsmenu_tagsmenu_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/TagsMenu.java:L69 | neighbors=[TagsMenu, .hasAnyUnlocks(), .onClick(), .open(), .openBedrockForm()]
- "hook_hooksmanager_hooksmanager": "HooksManager" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/hook/HooksManager.java:L13 | neighbors=[HooksManager.java, .getPluginHook(), .HooksManager(), .isHookEnabled(), PluginHook]
- "hooks_playerkits2hook_playerkits2hook_isenabled": ".isEnabled()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/hooks/PlayerKits2Hook.java:L89 | neighbors=[PlayerKits2Hook, .getKitItems(), .getKitNames(), .giveKit(), .initialize()]
- "hotbar_hotbaritem_hotbaritem_giveitem": ".giveItem()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarItem.java:L91 | neighbors=[HotbarItem, .getConfigurationSection(), .hotbarPlayerJoin(), .hotbarPlayerRespawn(), .hotbarWorldChange()]
- "hotbar_hotbaritem_hotbaritem_hotbarworldchange": ".hotbarWorldChange()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarItem.java:L207 | neighbors=[HotbarItem, .getHotbarManager(), .getPlugin(), .giveItem(), .removeItem()]
- "hotbaritem": "HotbarItem" | kind=code-symbol | neighbors=[DeluxeHubCommand.java, HotbarManager, CustomItem.java, CustomItem, PvPMode.java]
- "http_bmccoinapiclient_bmccoinapiclient_handleerrorresponse": ".handleErrorResponse()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/http/BMCCoinApiClient.java:L295 | neighbors=[BMCCoinApiClient, .get(), .getAsync(), .post(), .postAsync()]
- "http_bmccoinapiclient_bmccoinapiclient_robustlyencodeendpoint": ".robustlyEncodeEndpoint()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/http/BMCCoinApiClient.java:L43 | neighbors=[BMCCoinApiClient, .get(), .getAsync(), .post(), .postAsync()]
- "http_enhancedapiclient": "EnhancedApiClient.java" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/http/EnhancedApiClient.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Gson, EnhancedApiClient, HeartbeatRequest, HttpClient]
- "impl_premiumcommand_premiumcommand": "PremiumCommand" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/PremiumCommand.java:L11 | neighbors=[PremiumCommand.java, BaseAuthCommand, .checkMojang(), .executeCommand(), .PremiumCommand()]
- "impl_supportcommand_supportcommand": "SupportCommand" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/SupportCommand.java:L10 | neighbors=[SupportCommand.java, .execute(), .hasPermission(), .suggest(), SimpleCommand]
- "integration_anticheatmanager_anticheatmanager": "AnticheatManager" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/integration/AnticheatManager.java:L9 | neighbors=[AnticheatManager.java, BharatPVP, .AnticheatManager(), .reportFlag(), Listener]
- "integration_luckpermshook_luckpermshook": "LuckPermsHook" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/integration/LuckPermsHook.java:L12 | neighbors=[LuckPermsHook.java, BharatPVP, .getPrefix(), .hasRank(), .LuckPermsHook()]
- "integrations_kitintegrationmanager_kitintegrationmanager_givekit": ".giveKit()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitIntegrationManager.java:L31 | neighbors=[KitIntegrationManager, .isInventoryFull(), .fail(), .fallback(), .success()]
- "integrations_kitsyncmanager_kitsyncmanager_savelinks": ".saveLinks()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitSyncManager.java:L60 | neighbors=[KitSyncManager, .linkKit(), .removeSlotOverride(), .setSlotOverride(), .unlinkKit()]
- "inventory_inventorybuilder": "InventoryBuilder.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/InventoryBuilder.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, Inventory, InventoryBuilder, InventoryHolder]
- "inventory_inventorytask_inventorytask": "InventoryTask" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/InventoryTask.java:L8 | neighbors=[InventoryTask.java, AbstractInventory, .InventoryTask(), .run(), Runnable]
- "item_kititem": "KitItem.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, KitItem, ItemMeta, ItemStack, PlayerKits2]
- "itemkitinventory": "ItemKitInventory" | kind=code-symbol | neighbors=[InventoryConfigManager.java, InventoryEditPositionManager.java, KitInventory, InventoryManager.java, VerifyManager.java]
- "items_customitemservice_customitemservice_consumeifexpired": ".consumeIfExpired()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/items/CustomItemService.java:L184 | neighbors=[CustomItemService, .expireEffects(), .isExpired(), .refreshLore(), .removeExactFromInventory()]
- "items_tooltype": "ToolType.java" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/items/ToolType.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, fromArgument(), getArgument(), getConfigPath(), ToolType()]
- "jobs_commandjobmanager_commandjobmanager_cleanupoldofflinejobs": ".cleanupOldOfflineJobs()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1070 | neighbors=[CommandJobManager, .getJob(), .getQueuedTime(), .forceCleanup(), .performCleanupIfNeeded()]
- "jobs_commandjobmanager_commandjobmanager_onserverswitch": ".onServerSwitch()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L532 | neighbors=[CommandJobManager, .checkPendingCommandsForPlayer(), .findPlayerWithVariations(), .processCommandJob(), .getJob()]
- "kitrequirements": "KitRequirements" | kind=code-symbol | neighbors=[KitsConfigManager.java, InventoryEditRequirementsManager.java, InventoryRequirementsManager.java, KitsManager.java, Kit]
- "kits_kiteditormanager": "KitEditorManager.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/kits/KitEditorManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, KitEditorManager, Location, Player]
- "kits_kitintegrationmanager": "KitIntegrationManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/kits/KitIntegrationManager.java:L1 | neighbors=[8020bf4 feat(core): implement vanish pr…, BharatCore, KitIntegrationManager, KitResult, Player]
- "kits_kitintegrationmanager_kitintegrationmanager_givekit": ".giveKit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/kits/KitIntegrationManager.java:L24 | neighbors=[KitIntegrationManager, .isInventoryFull(), .fail(), .fallback(), .success()]
- "lang_langmanager_langmanager_load": ".load()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L54 | neighbors=[LangManager, .exportResource(), .flatten(), .reload(), .setLanguage()]
- "listeners_afkwandlistener_afkwandlistener": "AFKWandListener" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/AFKWandListener.java:L12 | neighbors=[AFKWandListener.java, BharatCore, Listener, .AFKWandListener(), .onInteract()]
- "listeners_antiexploitlistener_antiexploitlistener_onbowshoot": ".onBowShoot()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/AntiExploitListener.java:L423 | neighbors=[AntiExploitListener, .getConfig(), .handlePunishment(), .isCheckEnabled(), .isGlobalEnabled()]
- "listeners_antiexploitlistener_antiexploitlistener_onchannelregister": ".onChannelRegister()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/AntiExploitListener.java:L186 | neighbors=[AntiExploitListener, .getConfig(), .isCheckEnabled(), .isGlobalEnabled(), .kickPlayer()]
- "listeners_antiexploitlistener_antiexploitlistener_onplayerswaphands": ".onPlayerSwapHands()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/AntiExploitListener.java:L344 | neighbors=[AntiExploitListener, .getConfig(), .isCheckEnabled(), .isGlobalEnabled(), .kickPlayer()]
- "listeners_antiexploitlistener_antiexploitlistener_onpluginmessagereceived": ".onPluginMessageReceived()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/AntiExploitListener.java:L553 | neighbors=[AntiExploitListener, .getConfig(), .isCheckEnabled(), .isGlobalEnabled(), .kickPlayer()]
- "listeners_deathlistener_deathlistener": "DeathListener" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/DeathListener.java:L13 | neighbors=[DeathListener.java, BharatCore, Listener, .DeathListener(), .onPlayerDeath()]
- "listeners_diagnosticdisconnectlistener_diagnosticdisconnectlistener": "DiagnosticDisconnectListener" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/listeners/DiagnosticDisconnectListener.java:L8 | neighbors=[DiagnosticDisconnectListener.java, BharatLogin, .DiagnosticDisconnectListener(), .onDisconnectEarly(), .onDisconnectLate()]
- "listeners_donationwebhooklistener": "DonationWebhookListener.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/listeners/DonationWebhookListener.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatSync, bukkit, Listener, DonationWebhookListener]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-035.json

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
