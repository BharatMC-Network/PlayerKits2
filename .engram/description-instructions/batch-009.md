# Node Description Batch 10 of 206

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
For an entity node (any other kind — e.g. a person, place, event, object),
describe what the entity is and its role, grounded in its type, its
relations (neighbors) and the provided citations/evidence — e.g.
"Lady Carfax, a wealthy heiress who disappears en route to Lausanne.".
Ground entity descriptions in the citations/evidence when present; do not
speculate beyond the context, so a node with no supporting context may be
left out of the reply.
Write every description in English (en). Do not switch languages.
No marketing language.
Respond ONLY with a JSON object mapping each node id (as a string) to its
one-sentence description — no prose, no markdown fences.

- "item_kititempotiondata_kititempotiondata": "KitItemPotionData" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemPotionData.java:L6 | neighbors=[KitItemPotionData.java, .clone(), .getPotionColor(), .getPotionEffects(), .getPotionType(), .isExtended()]
- "listener_guilistener_guilistener": "GuiListener" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/listener/GuiListener.java:L21 | neighbors=[GuiListener.java, CoinFlipManager, GuiManager, Listener, .GuiListener(), .handleConfirmClick()]
- "listeners_combatlistener": "CombatListener.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/CombatListener.java:L1 | neighbors=[8fcf5af chore: cleanup scrap files, upd…, b228fc5 Sync: SEO improvements and vari…, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, BharatPVP]
- "listeners_jaillistener_jaillistener": "JailListener" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/JailListener.java:L27 | neighbors=[JailListener.java, BharatCore, Listener, .JailListener(), .onBlockBreak(), .onBlockPlace()]
- "listeners_pearlpedalhandler_pearlpedalhandler_syncinventory": ".syncInventory()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L426 | neighbors=[PearlPedalHandler, .onAnvil(), .onCraft(), .onDrop(), .onEntityInteract(), .onInteract()]
- "manager_afkmanager_afkmanager": "AFKManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AFKManager.java:L16 | neighbors=[AFKManager.java, BharatCore, Listener, .AFKManager(), .isAFK(), .onBreak()]
- "manager_afkzonemanager": "AFKZoneManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AFKZoneManager.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, ItemMeta]
- "manager_configmanager": "ConfigManager.java" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/ConfigManager.java:L1 | neighbors=[166e706 Fix missing listener block for …, 8020bf4 feat(core): implement vanish pr…, 85d4ed9 Add Data Import/Export feature, b228fc5 Sync: SEO improvements and vari…, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…]
- "manager_shardsmanager_shardsmanager": "ShardsManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ShardsManager.java:L13 | neighbors=[ShardsManager.java, BharatCore, .addShards(), .format(), .getShards(), .getShardsAsync()]
- "model_kit_kit_setdefaults": ".setDefaults()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/Kit.java:L195 | neighbors=[Kit, .getClaimActions(), .getCooldown(), .getDisplayItemCooldown(), .getDisplayItemDefault(), .getDisplayItemNoPermission()]
- "node_bharatnode_bharatnode": "BharatNode" | kind=code-symbol | source=Plugins/BharatNode/src/main/java/com/bharatmc/node/BharatNode.java:L21 | neighbors=[BharatNode.java, JavaPlugin, JedisPool, Listener, .autoConfigureServer(), .fetchPublicIp()]
- "placeholder_bountyexpansion_bountyexpansion": "BountyExpansion" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/placeholder/BountyExpansion.java:L17 | neighbors=[BountyExpansion.java, BmcBountyPlugin, Bounty, HunterStats, .BountyExpansion(), .getAuthor()]
- "protocol_abstractprotocoladapter": "AbstractProtocolAdapter.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L1 | neighbors=[44f2d67 fix(login): resolve auth-limbo …, 5b9f34e Fix ItemFrame entity IDs, metad…, 84960bb Fix 1.21.2-1.21.4 held_item_slo…, 89322c9 fix(core): migrate to native pr…, b420254 Fix 1.21.11 Auth-Limbo visual p…, be2031a Fix 1.20.2-1.20.4 RegistryData …]
- "protocol_modern26xprotocoladapter_modern26xprotocoladapter_shift": ".shift()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern26xProtocolAdapter.java:L21 | neighbors=[Modern26xProtocolAdapter, .getCenterChunkPacketId(), .getEntityMetadataPacketId(), .getHeldItemSlotPacketId(), .getInitializeWorldBorderPacketId(), .getLevelChunkPacketId()]
- "tracking_expirationtracker_expirationtracker": "ExpirationTracker" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/tracking/ExpirationTracker.java:L14 | neighbors=[ExpirationTracker.java, BMCToolsPlugin, CustomItemService, ScheduledTask, .ExpirationTracker(), .scanDroppedItem()]
- "ui_lobbyhotbarmanager": "LobbyHotbarManager.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/LobbyHotbarManager.java:L1 | neighbors=[166e706 Fix missing listener block for …, 8020bf4 feat(core): implement vanish pr…, 85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…, Action, BharatPVP]
- "utils_minimessageutils_minimessageutils": "MiniMessageUtils" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/MiniMessageUtils.java:L24 | neighbors=[MiniMessageUtils.java, .actionbar(), .createInventory(), .message(), .messagePrefix(), .setCommonItemLore()]
- "world_buildmode": "BuildMode.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/BuildMode.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, ConfigType, DeluxeHubPlugin, FileConfiguration, GameMode]
- "world_launchpad": "Launchpad.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/Launchpad.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, ConfigType, CooldownType, DeluxeHubPlugin, FileConfiguration]
- "world_parkour": "Parkour.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/Parkour.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, ConfigType, DeluxeHubPlugin, FileConfiguration, Location]
- "agents_mcp": "mcp.json" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[context7, docker, filesystem, github, memory-bank, playwright]
- "api_socialapiclient_socialapiclient_post": ".post()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L371 | neighbors=[SocialApiClient, .acceptFriendRequest(), .blockPlayer(), .declineFriendRequest(), .generateLinkCode(), .signRequest()]
- "arena_combatmanager": "CombatManager.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatManager.java:L1 | neighbors=[CombatManager, DuelMatch, BharatPVP, bukkit, BukkitRunnable, Listener]
- "bharatmc_login_build": "build.gradle" | kind=code-symbol | source=Plugins/bharatmc-login/build.gradle:L1 | neighbors=[23c57b5 build: set targetJavaVersion to…, 2a33a33 feat: redesign status monitor a…, 8020bf4 feat(core): implement vanish pr…, 85d4ed9 Add Data Import/Export feature, 88d8c4f build: upgrade CI runner and bu…, 89322c9 fix(core): migrate to native pr…]
- "bmccoinflip_bmccoinflip_bmccoinflip": "BMCCoinFlip" | kind=code-symbol | source=Plugins/BMCCoinFlip/src/main/java/com/sryel/bmccoinflip/BMCCoinFlip.java:L16 | neighbors=[BMCCoinFlip.java, .getApi(), .getDatabaseRepository(), .onDisable(), .onEnable(), .reloadCoinFlip()]
- "bmctoolsplugin": "BMCToolsPlugin" | kind=code-symbol | neighbors=[BMCToolsCommand.java, BMCToolsCommand, CustomItemService.java, CustomItemService, ExpirationListener.java, ExpirationListener]
- "coinflipmanager": "CoinFlipManager" | kind=code-symbol | neighbors=[CoinFlipApi.java, CoinFlipApi, BMCCoinFlip.java, BMCCoinFlip, CoinFlipPlugin.java, CoinFlipPlugin]
- "coinshop_coinshopeditormainmenu_coinshopeditormainmenu": "CoinShopEditorMainMenu" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopEditorMainMenu.java:L22 | neighbors=[CoinShopEditorMainMenu.java, BaseMenu, .CoinShopEditorMainMenu(), .getInventory(), .loadCategories(), .onClick()]
- "color_iridiumcolorapi_iridiumcolorapi": "IridiumColorAPI" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/color/IridiumColorAPI.java:L16 | neighbors=[IridiumColorAPI.java, ChatColor, Color, .color(), .createGradient(), .createRainbow()]
- "commands_bmccommand": "BMCCommand.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1 | neighbors=[ApiException, BharatSync, BMCCoinApiClient, CommandExecutor, BMCCommand, JsonObject]
- "commands_deluxehubcommand": "DeluxeHubCommand.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/DeluxeHubCommand.java:L1 | neighbors=[AbstractInventory, CommandManager, DeluxeHubCommand, DeluxeHubPlugin, HotbarItem, HotbarManager]
- "commands_reportcommand_reportcommand": "ReportCommand" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ReportCommand.java:L14 | neighbors=[ReportCommand.java, BharatCore, BharatMCSocial, .clearReports(), .execute(), .hasPermission()]
- "commands_staffcommands": "StaffCommands.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/StaffCommands.java:L1 | neighbors=[BharatCore, bukkit, StaffCommands, GameMode, Player, Sound]
- "commit:repo:github.com/brdshado/BharatMC@44f2d67a5b21a8cbcd903548d5dc8df062a135d6": "44f2d67 fix(login): resolve auth-limbo fail closed disconnection and add cloud …" | kind=Commit | source=git | neighbors=[BharatMC, d1ffa97 chore: ignore build and gradle …, DatabaseManager.java, EmbeddedAuthSession.java, BharatLogin.java, AbstractProtocolAdapter.java]
- "config_confighandler_confighandler": "ConfigHandler" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/ConfigHandler.java:L11 | neighbors=[ConfigHandler.java, .ConfigHandler(), .getConfig(), .getFile(), .handleConfigError(), .needsMigration()]
- "cosmetics_cosmeticmanager_cosmeticmanager_playkilleffect": ".playKillEffect()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/cosmetics/CosmeticManager.java:L33 | neighbors=[CosmeticManager, .getEffect(), .playBlood(), .playBubbles(), .playCloud(), .playExplosion()]
- "customitemservice": "CustomItemService" | kind=code-symbol | neighbors=[BMCToolsPlugin.java, BMCToolsPlugin, BMCToolsCommand.java, BMCToolsCommand, ExpirationListener.java, ExpirationListener]
- "database_mysqlconnection_mysqlconnection": "MySQLConnection" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/database/MySQLConnection.java:L19 | neighbors=[MySQLConnection.java, .createPlayer(), .createTables(), .getConnection(), .getPlayer(), .MySQLConnection()]
- "edit_inventoryeditactionseditmanager_inventoryeditactionseditmanager": "InventoryEditActionsEditManager" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsEditManager.java:L21 | neighbors=[InventoryEditActionsEditManager.java, .alternateCountAsItem(), .alternateExecutionBeforeGivingItems(), .clickEditAction(), .clickInventory(), .editAction()]
- "gui_chatcolormenu_chatcolormenu": "ChatColorMenu" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/ChatColorMenu.java:L21 | neighbors=[ChatColorMenu.java, BaseMenu, .ChatColorMenu(), .getInventory(), .hasAnyUnlocks(), .onClick()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-009.json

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
