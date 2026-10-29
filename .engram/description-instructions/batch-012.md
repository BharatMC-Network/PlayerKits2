# Node Description Batch 13 of 206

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

- "hooks_excellentcrateshook": "ExcellentCratesHook.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/hooks/ExcellentCratesHook.java:L1 | neighbors=[8020bf4 feat(core): implement vanish pr…, 85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…, BharatCore, BharatSync, bukkit]
- "hooks_excellentcrateshook_excellentcrateshook": "ExcellentCratesHook" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/hooks/ExcellentCratesHook.java:L15 | neighbors=[ExcellentCratesHook.java, BharatCore, BharatSync, .ExcellentCratesHook(), .giveCrate(), .giveKey()]
- "hooks_playerkits2hook_playerkits2hook": "PlayerKits2Hook" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/hooks/PlayerKits2Hook.java:L22 | neighbors=[PlayerKits2Hook.java, BharatSync, .getKitItems(), .getKitNames(), .giveKit(), .initialize()]
- "hotbar_playerhider_playerhider": "PlayerHider" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/PlayerHider.java:L29 | neighbors=[PlayerHider.java, .giveItem(), .isHiding(), .onDisable(), .onEnable(), .onInteract()]
- "impl_registercommand": "RegisterCommand.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/RegisterCommand.java:L1 | neighbors=[101d30f Optimize reflection, fix concur…, 6404f60 feat(core): implement robust li…, 8020bf4 feat(core): implement vanish pr…, 85d4ed9 Add Data Import/Export feature, 89322c9 fix(core): migrate to native pr…, c3dabcb fix(protocol): remove redundant…]
- "inventory_abstractinventory": "AbstractInventory.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/AbstractInventory.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, DeluxeHubPlugin, Inventory, AbstractInventory, ItemMeta]
- "inventory_inventorybuilder_inventorybuilder": "InventoryBuilder" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/inventory/InventoryBuilder.java:L10 | neighbors=[InventoryBuilder.java, Inventory, .getIcon(), .getIcons(), .getInventory(), .getSize()]
- "item_kititembookdata_kititembookdata": "KitItemBookData" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemBookData.java:L6 | neighbors=[KitItemBookData.java, .clone(), .getAuthor(), .getGeneration(), .getPages(), .getTitle()]
- "item_kititemcustommodelcomponentdata_kititemcustommodelcomponentdata": "KitItemCustomModelComponentData" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemCustomModelComponentData.java:L6 | neighbors=[KitItemCustomModelComponentData.java, .clone(), .getColors(), .getFlags(), .getFloats(), .getStrings()]
- "items_customitemservice": "CustomItemService.java" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/items/CustomItemService.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BMCToolsPlugin, ConfigurationSection, ItemMeta, CustomItemService, ItemStack]
- "listener_guilistener": "GuiListener.java" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/listener/GuiListener.java:L1 | neighbors=[166e706 Fix missing listener block for …, 85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…, CoinFlip, CoinFlipManager, GuiManager]
- "listeners_menulistener": "MenuListener.java" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/listeners/MenuListener.java:L1 | neighbors=[4456bcf fix: add SchedulerUtil.BCTask n…, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BaseMenu, BharatCore, BMCOrders]
- "listeners_pearlpedalhandler_pearlpedalhandler_ispearlpedal": ".isPearlPedal()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L335 | neighbors=[PearlPedalHandler, .findPearl(), .onAnvil(), .onCraft(), .onDrop(), .onEntityInteract()]
- "listeners_playerjoinlistener_playerjoinlistener": "PlayerJoinListener" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/listeners/PlayerJoinListener.java:L22 | neighbors=[PlayerJoinListener.java, BharatKeyall, BharatSync, BMCCoinApiClient, CommandJobManager, Listener]
- "listeners_playerlistener": "PlayerListener.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/listeners/PlayerListener.java:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…, e77f6ba Permanent backup of BharatMC V5…, BharatRTP, InventoryManager, InventoryPlayer, Listener]
- "listeners_playerlistener_playerlistener": "PlayerListener" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/listeners/PlayerListener.java:L17 | neighbors=[PlayerListener.java, BharatRTP, Listener, .clickInventory(), .closeInventory(), .onJoin()]
- "listeners_teamlistener_teamlistener": "TeamListener" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/TeamListener.java:L30 | neighbors=[TeamListener.java, BharatCore, Listener, .onGuiClick(), .onInventoryClose(), .onPlayerQuit()]
- "lobby_lobbylistener": "LobbyListener.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/lobby/LobbyListener.java:L1 | neighbors=[8020bf4 feat(core): implement vanish pr…, 85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…, BharatPVP, ItemMeta, ItemStack]
- "login_bharatlogin_bharatlogin_getplayer": ".getPlayer()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2246 | neighbors=[BharatLogin, .checkAlreadyOnline(), .isPlayerInLimbo(), .onChat(), .onKickedFromServer(), .onLogin()]
- "manager_blackmarketmanager_blackmarketmanager": "BlackMarketManager" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/BlackMarketManager.java:L22 | neighbors=[BlackMarketManager.java, BharatPolice, BlackMarketItem, .BlackMarketManager(), .finalizeAuction(), .getActiveAuctions()]
- "manager_glowmanager": "GlowManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GlowManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatCore, bukkit, ChatColor, ConfigurationSection, GlowManager]
- "manager_guimanager_guimanager": "GUIManager" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/GUIManager.java:L12 | neighbors=[GUIManager.java, BMCOrders, .getNewOrderSession(), .GUIManager(), .openConfirmCancel(), .openConfirmDeliver()]
- "manager_homesmanager": "HomesManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/HomesManager.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…, BCTask, BharatCore, bukkit, ConfigurationSection]
- "manager_keyallmanager": "KeyallManager.java" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…, e77f6ba Permanent backup of BharatMC V5…, BharatCore, BharatKeyall, bukkit, ConfigurationSection]
- "manager_keyallmanager_keyallmanager_runcountdown": ".runCountdown()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L462 | neighbors=[KeyallManager, .checkMilestones(), .format(), .getValidPlayers(), .triggerKeyall(), .getCountdownBroadcast()]
- "manager_ordermanager": "OrderManager.java" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/OrderManager.java:L1 | neighbors=[8020bf4 feat(core): implement vanish pr…, 85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…, BMCOrders, bukkit, ItemStack]
- "manager_shardshopmanager": "ShardShopManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ShardShopManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, Inventory, ItemMeta]
- "manager_spectatemanager": "SpectateManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SpectateManager.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, GameMode, Listener]
- "managers_kititemmanager": "KitItemManager.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/KitItemManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Color, FileConfiguration, ItemMeta, ItemStack, Kit]
- "managers_messagerouter": "MessageRouter.java" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L1 | neighbors=[76592c3 fix: resolve [Missing: msg.sent…, e77f6ba Permanent backup of BharatMC V5…, BharatMCSocial, ECDHKeyManager, LegacyComponentSerializer, Logger]
- "managers_verifymanager_verifymanager": "VerifyManager" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/VerifyManager.java:L17 | neighbors=[VerifyManager.java, .isCriticalErrors(), .sendVerification(), .verify(), .verifyActions(), .verifyInventory()]
- "messagemanager": "MessageManager" | kind=code-symbol | neighbors=[BMCVCommand.java, BMCVCommand, VoteCommand.java, BackendMessageSender.java, BackendMessageSender, VelocityMessageSender.java]
- "messages_velocitymessagesender": "VelocityMessageSender.java" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, LegacyComponentSerializer, MessageManager, VelocityMessageSender, MinecraftChannelIdentifier, NamedTextColor]
- "module_module": "Module.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/Module.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, ConfigType, CooldownManager, CooldownType, DeluxeHubPlugin, FileConfiguration]
- "node_bharatnode": "BharatNode.java" | kind=code-symbol | source=Plugins/BharatNode/src/main/java/com/bharatmc/node/BharatNode.java:L1 | neighbors=[166e706 Fix missing listener block for …, 2a33a33 feat: redesign status monitor a…, 85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…, bukkit, FileConfiguration]
- "party_partymanager_partymanager": "PartyManager" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/party/PartyManager.java:L10 | neighbors=[PartyManager.java, BharatPVP, Party, .createParty(), .disbandParty(), .getParty()]
- "placeholder_bharatpvpexpansion_bharatpvpexpansion": "BharatPVPExpansion" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/placeholder/BharatPVPExpansion.java:L9 | neighbors=[BharatPVPExpansion.java, BharatPVP, LeaderboardEntry, .BharatPVPExpansion(), .checkCache(), .getAuthor()]
- "placeholders_legacyplaceholderexpansion_legacyplaceholderexpansion": "LegacyPlaceholderExpansion" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/LegacyPlaceholderExpansion.java:L7 | neighbors=[LegacyPlaceholderExpansion.java, BharatSync, ComprehensivePlaceholderExpansion, PlaceholderExpansion, .getAuthor(), .getIdentifier()]
- "player_playerlistener": "PlayerListener.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PlayerListener.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, Color, ConfigType, DeluxeHubPlugin, FileConfiguration]
- "player_playerlistener_playerlistener": "PlayerListener" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PlayerListener.java:L30 | neighbors=[PlayerListener.java, Color, Module, .onDisable(), .onEnable(), .onPlayerDeath()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-012.json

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
