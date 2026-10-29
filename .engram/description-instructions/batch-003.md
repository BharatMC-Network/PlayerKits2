# Node Description Batch 4 of 206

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

- "util_authutils_authutils": "AuthUtils" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthUtils.java:L11 | neighbors=[AuthUtils.java, Argon2, MiniMessage, ThreadPoolExecutor, .checkBedrockDetailed(), .color()]
- "util_messagemanager_messagemanager": "MessageManager" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L19 | neighbors=[MessageManager.java, BharatSync, BharatSyncVelocity, LegacyComponentSerializer, PlaceholderManager, .broadcastMessage()]
- "coinshop_coinshopmenu_coinshopmenu": "CoinShopMenu" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopMenu.java:L39 | neighbors=[CoinShopMenu.java, BaseMenu, .buildItem(), .CoinShopMenu(), .getInventory(), .isOwned()]
- "command_bountycommand_bountycommand": "BountyCommand" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L25 | neighbors=[BountyCommand.java, BmcBountyPlugin, BountyService, .add(), .admin(), .BountyCommand()]
- "config_pluginconfig_pluginconfig": "PluginConfig" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/config/PluginConfig.java:L14 | neighbors=[PluginConfig.java, .animationSize(), .applyPlaceholders(), .color(), .confirmSize(), .getBoolean()]
- "embedded_embeddedauthpacketcodec_embeddedauthpacketcodec": "EmbeddedAuthPacketCodec" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthPacketCodec.java:L34 | neighbors=[EmbeddedAuthPacketCodec.java, .createActionBarPacket(), .createChunkBatchFinished(), .createChunkBatchStart(), .createJoinGame(), .createKnownPacks()]
- "embedded_embeddedauthsession": "EmbeddedAuthSession.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L1 | neighbors=[41123c8 fix(embedded): fix LoginStart b…, 44ad086 fix(core): remove terrain wait …, 44f2d67 fix(login): resolve auth-limbo …, 67962b1 clean: completely purge present…, 81a9df8 clean: remove bloated 1.13 chec…, 89322c9 fix(core): migrate to native pr…]
- "httpclient": "HttpClient" | kind=code-symbol | neighbors=[SocialApiClient, BharatCore, StaffProofCommand.java, StaffProofCommand, ApiClient.java, ApiClient]
- "listeners_toolabilitylistener_toolabilitylistener": "ToolAbilityListener" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ToolAbilityListener.java:L33 | neighbors=[ToolAbilityListener.java, BlockFace, BMCToolsPlugin, CustomItemService, Listener, .breakHyperBlocks()]
- "managers_playerdatamanager_playerdatamanager": "PlayerDataManager" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L19 | neighbors=[PlayerDataManager.java, .addPlayer(), .getKitCooldown(), .getKitCooldownString(), .getPlayer(), .getPlayerByName()]
- "placeholderexpansion": "PlaceholderExpansion" | kind=code-symbol | neighbors=[ExpansionPlayerKits.java, ExpansionPlayerKits, BMCPlaceholderExpansion.java, BMCPlaceholderExpansion, PAPIExpansion.java, PAPIExpansion]
- "player_pvpmode_pvpmode": "PvPMode" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PvPMode.java:L40 | neighbors=[PvPMode.java, ItemStack, Module, .disablePvP(), .enablePvP(), .giveSwitcher()]
- "protocol_preconfigprotocoladapter_preconfigprotocoladapter": "PreConfigProtocolAdapter" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/PreConfigProtocolAdapter.java:L18 | neighbors=[PreConfigProtocolAdapter.java, AbstractProtocolAdapter, .createJoinGame(), .fallbackJoinGamePacketId(), .getCenterChunkPacketId(), .getChangeGameStatePacketId()]
- "sync_bharatsync": "BharatSync.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L1 | neighbors=[166e706 Fix missing listener block for …, 2a33a33 feat: redesign status monitor a…, 4b8bdbb Fix: Add active players to anal…, 85d4ed9 Add Data Import/Export feature, 8fcf5af chore: cleanup scrap files, upd…, e77f6ba Permanent backup of BharatMC V5…]
- "utility_itemstackbuilder_itemstackbuilder": "ItemStackBuilder" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/ItemStackBuilder.java:L23 | neighbors=[ItemStackBuilder.java, DeluxeHubPlugin, ItemStack, .addNamespacedKey(), .addPartialData(), .build()]
- "bytebuf": "ByteBuf" | kind=code-symbol | neighbors=[EmbeddedAuthChannelInitializer.java, EmbeddedAuthCoordinator.java, EmbeddedAuthPacketCodec.java, EmbeddedAuthSession.java, MinecraftFrameDecoder.java, MinecraftFrameEncoder.java]
- "commit:repo:github.com/brdshado/BharatMC@f05fa8371de53ffd3e0de0e4be182dc655295c90": "f05fa83 fix(protocol): resolve 1.21.11 open_screen DecoderException and impleme…" | kind=Commit | source=git | neighbors=[2a26f59 chore(submodule): update bmc po…, BharatMC, b420254 Fix 1.21.11 Auth-Limbo visual p…, EmbeddedAuthChannelInitializer.java, EmbeddedAuthCoordinator.java, EmbeddedAuthPacketCodec.java]
- "integrations_kitsyncmanager_kitsyncmanager": "KitSyncManager" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitSyncManager.java:L24 | neighbors=[KitSyncManager.java, BharatSync, FileConfiguration, HttpClient, .fetchProducts(), .getLinkedKits()]
- "managers_inventorymanager_inventorymanager": "InventoryManager" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L28 | neighbors=[InventoryManager.java, InventoryPlayer, InventoryRequirementsManager, KitInventory, .clickInventory(), .clickOnActionItem()]
- "messages_velocitymessagesender_velocitymessagesender": "VelocityMessageSender" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L32 | neighbors=[VelocityMessageSender.java, MessageManager, .broadcastMessage(), .broadcastMessages(), .getServerName(), .isPlayerOnline()]
- "moduletype": "ModuleType" | kind=code-symbol | neighbors=[CommandManager.java, CustomCommandHandler.java, BuildModeCommand.java, DeluxeHubCommand.java, FlyCommand.java, LobbyCommand.java]
- "service_bountyservice_bountyservice": "BountyService" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L31 | neighbors=[BountyService.java, BmcBountyPlugin, ConfigManager, DatabaseManager, EconomyManager, .acquireClaimLock()]
- "util_minimessageutil_minimessageutil": "MiniMessageUtil" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/MiniMessageUtil.java:L19 | neighbors=[MiniMessageUtil.java, BharatSync, MiniMessage, .broadcast(), .convertLegacyToMiniMessage(), .createActionBarPacket()]
- "ajneb97_maincommand_maincommand": "MainCommand" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/MainCommand.java:L23 | neighbors=[MainCommand.java, .claim(), .claimKitShortCommand(), .create(), .delete(), .edit()]
- "arena_mapmanager_mapmanager": "MapManager" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/MapManager.java:L12 | neighbors=[MapManager.java, .cleanupOrphanedMaps(), .deleteDirectory(), .deserializeCinematicLoc(), .generateArena(), .getRandomArena()]
- "coinshop_coinshopcommand_coinshopcommand": "CoinShopCommand" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/coinshop/CoinShopCommand.java:L27 | neighbors=[CoinShopCommand.java, BharatCore, .CoinShopCommand(), .onAddItem(), .onCategoryCreate(), .onCategoryDelete()]
- "commands_battlekitcommand_battlekitcommand": "BattleKitCommand" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/BattleKitCommand.java:L14 | neighbors=[BattleKitCommand.java, BharatPVP, .BattleKitCommand(), .createKit(), .createUnbreakable(), .deleteKit()]
- "gui_guimanager": "GuiManager.java" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…, BCTask, BmcBountyPlugin, BMCCoinFlip, Bounty]
- "items_customitemservice_customitemservice": "CustomItemService" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/items/CustomItemService.java:L30 | neighbors=[CustomItemService.java, BMCToolsPlugin, .applyConfiguredEnchantments(), .configuredEnchantments(), .consumeIfExpired(), .createTool()]
- "manager_economymanager_economymanager": "EconomyManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/EconomyManager.java:L18 | neighbors=[EconomyManager.java, BharatCore, DecimalFormat, .deposit(), .EconomyManager(), .format()]
- "manager_ordermanager_ordermanager": "OrderManager" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/OrderManager.java:L20 | neighbors=[OrderManager.java, BMCOrders, .cancelOrder(), .checkExpiry(), .claimItems(), .countMatchingItems()]
- "service_coinflipmanager": "CoinFlipManager.java" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L1 | neighbors=[166e706 Fix missing listener block for …, 85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…, BharatCore, BMCCoinFlip, bukkit]
- "bounty_bmcbountyplugin_bmcbountyplugin": "BmcBountyPlugin" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L23 | neighbors=[BmcBountyPlugin.java, .bountyService(), .configs(), .database(), .databaseExecutor(), .economy()]
- "bukkitrunnable": "BukkitRunnable" | kind=code-symbol | neighbors=[ActionBarAPI.java, CombatManager.java, PlayersConfigManager.java, MySQLConnection.java, InventoryEditPositionManager.java, CommandJobManager.java]
- "commit:repo:github.com/brdshado/BharatMC@8fcf5afb46ae47d2d53feae44902755fd13f0df9": "8fcf5af chore: cleanup scrap files, update bmc submodule pointer and sync core …" | kind=Commit | source=git | neighbors=[2be366c feat(login): handle force_logou…, BharatCore.java, BharatMC, PerkCommands.java, StaffProofCommand.java, 8020bf4 feat(core): implement vanish pr…]
- "database_databasemanager_databasemanager_connection": ".connection()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L67 | neighbors=[DatabaseManager, .activeContract(), .addContribution(), .completeContract(), .countClaims(), .countRecentKillerClaims()]
- "gson": "Gson" | kind=code-symbol | neighbors=[SocialApiClient.java, SocialApiClient, NetworkCommand.java, NetworkCommand, ApiClient.java, ApiClient]
- "jobs_commandjob_commandjob": "CommandJob" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJob.java:L9 | neighbors=[CommandJob.java, .CommandJob(), .getCommand(), .getExecuteCommand(), .getId(), .getMetadata()]
- "listeners_playertrackinglistener": "PlayerTrackingListener.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/listeners/PlayerTrackingListener.java:L1 | neighbors=[17b125f feat: timezone from config, 5s …, 2a33a33 feat: redesign status monitor a…, 47211af fix(analytics): accurately clas…, 5287c3b fix(telemetry): re-add Disconne…, 61c8f57 fix(telemetry): publish disconn…, 6404f60 feat(core): implement robust li…]
- "manager_landsintegrationmanager_landsintegrationmanager": "LandsIntegrationManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L24 | neighbors=[LandsIntegrationManager.java, LandsIntegrationHandler, .canBreak(), .canDeployStoreSpawner(), .canFly(), .canInteract()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-003.json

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
