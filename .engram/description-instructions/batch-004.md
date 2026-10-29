# Node Description Batch 5 of 206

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

- "manager_worldmanager_worldmanager": "WorldManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WorldManager.java:L23 | neighbors=[WorldManager.java, BharatCore, .createWorld(), .deleteWorld(), .getAllLoadedWorlds(), .getImportableWorlds()]
- "pinata_pinatamanager": "PinataManager.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L1 | neighbors=[166e706 Fix missing listener block for …, 67bc0ce feat: implement force_execute f…, 8020bf4 feat(core): implement vanish pr…, 85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…, BCTask]
- "proxyserver": "ProxyServer" | kind=code-symbol | neighbors=[ServerDetector.java, ServerDetector, EmbeddedAuthServer.java, EmbeddedAuthServer, BharatLogin.java, BharatLogin]
- "bharathub_deluxehubplugin": "DeluxeHubPlugin.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/DeluxeHubPlugin.java:L1 | neighbors=[ActionManager, DeluxeHubPlugin, bukkit, ChatColor, CommandManager, ConfigManager]
- "bharatpolice": "BharatPolice" | kind=code-symbol | neighbors=[BlackMarketCommand.java, BlackMarketCommand, FirCommand.java, FirCommand, PoliceCommand.java, PoliceCommand]
- "bmcorders_bmcorders_bmcorders": "BMCOrders" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/BMCOrders.java:L18 | neighbors=[BMCOrders.java, .getConfigManager(), .getDatabase(), .getEconomy(), .getGuiManager(), .getInstance()]
- "config_settings_settings": "Settings" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/Settings.java:L5 | neighbors=[Settings.java, .claimCooldownMillis(), .commandCooldownMillis(), .compassUnlockWantedLevel(), .dailyRequiredKills(), .dailyReward()]
- "configs_mainconfigmanager_mainconfigmanager": "MainConfigManager" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/MainConfigManager.java:L13 | neighbors=[MainConfigManager.java, CommonConfig, .checkUpdate(), .configure(), .getConfig(), .getFirstJoinKit()]
- "database_databasemanager": "DatabaseManager.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1 | neighbors=[101d30f Optimize reflection, fix concur…, 44f2d67 fix(login): resolve auth-limbo …, 8020bf4 feat(core): implement vanish pr…, 85d4ed9 Add Data Import/Export feature, 86a2a27 Update status and server activi…, 89322c9 fix(core): migrate to native pr…]
- "embedded_embeddedauthserver_embeddedauthserver": "EmbeddedAuthServer" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthServer.java:L23 | neighbors=[EmbeddedAuthServer.java, Channel, .EmbeddedAuthServer(), .getBoundPort(), .getCoordinator(), .getProxyServer()]
- "jobs_commandjobmanager": "CommandJobManager.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1 | neighbors=[166e706 Fix missing listener block for …, 2a33a33 feat: redesign status monitor a…, 67bc0ce feat: implement force_execute f…, 85d4ed9 Add Data Import/Export feature, 8fcf5af chore: cleanup scrap files, upd…, b228fc5 Sync: SEO improvements and vari…]
- "listeners_playerconnectionlistener_playerconnectionlistener": "PlayerConnectionListener" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/PlayerConnectionListener.java:L10 | neighbors=[PlayerConnectionListener.java, BharatMCSocial, BharatPVP, ECDHKeyManager, FriendManager, Listener]
- "manager_landsintegrationmanager_landsintegrationhandler": "LandsIntegrationHandler" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L249 | neighbors=[LandsIntegrationManager.java, LandsIntegration, .canBreak(), .canDeployStoreSpawner(), .canFly(), .canInteract()]
- "model_playerdata_playerdata": "PlayerData" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerData.java:L6 | neighbors=[PlayerData.java, .addKit(), .getKit(), .getKitCooldown(), .getKitHasBought(), .getKitOneTime()]
- "namedtextcolor": "NamedTextColor" | kind=code-symbol | neighbors=[CombatManager.java, ArenaCommand.java, BMCVCommand.java, DuelCommand.java, HelpCommand.java, HistoryCommand.java]
- "protocolversion": "ProtocolVersion" | kind=code-symbol | neighbors=[EmbeddedAuthChannelInitializer.java, EmbeddedAuthPacketCodec.java, EmbeddedAuthSession.java, EmbeddedAuthSession, AbstractProtocolAdapter.java, AbstractProtocolAdapter]
- "store_storemodule_storemodule": "StoreModule" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/StoreModule.java:L24 | neighbors=[StoreModule.java, BharatCore, BMCCoinApiClient, CommandExecutor, .disable(), .enable()]
- "broadcast_broadcastmanager_broadcastmanager": "BroadcastManager" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L17 | neighbors=[BroadcastManager.java, BharatSync, .broadcastCachedEvent(), .broadcastEvent(), .BroadcastManager(), .clearEventCache()]
- "chatcolor": "ChatColor" | kind=code-symbol | neighbors=[DeluxeHubPlugin.java, IridiumColorAPI.java, IridiumColorAPI, StaffProofCommand.java, PluginConfig.java, OrdersMenu.java]
- "cosmetics_cosmeticmanager_cosmeticmanager": "CosmeticManager" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/cosmetics/CosmeticManager.java:L14 | neighbors=[CosmeticManager.java, BharatPVP, .announceKill(), .CosmeticManager(), .getEffect(), .getMessage()]
- "gui_invseemenu_invseemenu": "InvSeeMenu" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/InvSeeMenu.java:L23 | neighbors=[InvSeeMenu.java, BaseMenu, .applyToGui(), .getFiller(), .getInventory(), .handleClose()]
- "http_apiclient_apiclient": "ApiClient" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/http/ApiClient.java:L25 | neighbors=[ApiClient.java, ConfigManager, ConnectionPoolManager, Gson, .ApiClient(), .fetchPendingCommands()]
- "listeners_expirationlistener_expirationlistener": "ExpirationListener" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ExpirationListener.java:L28 | neighbors=[ExpirationListener.java, BMCToolsPlugin, CustomItemService, ExpirationTracker, Listener, .ExpirationListener()]
- "manager_glowmanager_glowmanager": "GlowManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GlowManager.java:L31 | neighbors=[GlowManager.java, BharatCore, .applyGlow(), .disableGlow(), .enableGlow(), .getGlowColor()]
- "manager_keyallmanager_keyallmanager_checkmilestones": ".checkMilestones()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L342 | neighbors=[KeyallManager, .broadcastApproach(), .format(), .getNextAvailableTarget(), .getValidPlayers(), .isTierOnCooldown()]
- "manager_moderationmanager_moderationmanager": "ModerationManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ModerationManager.java:L16 | neighbors=[ModerationManager.java, BharatCore, .editDistance(), .generateSwearPattern(), .getOrCreateSwearPattern(), .getSimilarity()]
- "managers_messagesmanager_messagesmanager": "MessagesManager" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L12 | neighbors=[MessagesManager.java, .getCooldownPlaceholderReady(), .getLegacyColoredMessage(), .getPrefix(), .getRequirementsMessageStatusSymbolFals…, .getRequirementsMessageStatusSymbolTrue…]
- "pattern": "Pattern" | kind=code-symbol | neighbors=[IridiumColorAPI.java, IridiumColorAPI, BaseHead.java, ChatListener.java, ModerationManager.java, ModerationManager]
- "protocol_classicprotocoladapter_classicprotocoladapter": "ClassicProtocolAdapter" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ClassicProtocolAdapter.java:L10 | neighbors=[ClassicProtocolAdapter.java, AbstractProtocolAdapter, .ClassicProtocolAdapter(), .createJoinGame(), .fallbackJoinGamePacketId(), .getCenterChunkPacketId()]
- "redis_redissyncmanager_redissyncmanager": "RedisSyncManager" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/redis/RedisSyncManager.java:L17 | neighbors=[RedisSyncManager.java, BharatSync, BharatSyncVelocity, JedisPool, JedisPubSub, Logger]
- "social_bharatmcsocial": "BharatMCSocial.java" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L1 | neighbors=[57f7de0 Phase 2A: BharatMCSocial - Lett…, d4ba41e feat: pure redis social plugin,…, e77f6ba Permanent backup of BharatMC V5…, ECDHKeyManager, FriendManager, IgnoreManager]
- "world": "World" | kind=code-symbol | neighbors=[ArenaManager.java, ActiveMatch, MapManager.java, EntityCommands.java, FFACommand.java, WorldCommands.java]
- "cache": "Cache" | kind=code-symbol | neighbors=[RedisManager.java, RedisManager, BMCPlaceholderExpansion.java, BMCPlaceholderExpansion, BharatLogin.java, BharatLogin]
- "command_coinflipcommand_coinflipcommand": "CoinFlipCommand" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/command/CoinFlipCommand.java:L19 | neighbors=[CoinFlipCommand.java, BMCCoinFlip, CoinFlipManager, CoinFlipPlugin, .CoinFlipCommand(), .handleCancel()]
- "dependencies_metrics": "Metrics.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, AdvancedBarChart, AdvancedPie, CustomChart, DrilldownPie]
- "embedded_embeddedauthpacketcodec_embeddedauthpacketcodec_getadapter": ".getAdapter()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthPacketCodec.java:L38 | neighbors=[EmbeddedAuthPacketCodec, .createChunkBatchFinished(), .createChunkBatchStart(), .createJoinGame(), .createOpenScreen(), .createPlayerAbilities()]
- "gui_homesmenu": "HomesMenu.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/gui/HomesMenu.java:L1 | neighbors=[166e706 Fix missing listener block for …, 85d4ed9 Add Data Import/Export feature, b228fc5 Sync: SEO improvements and vari…, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore]
- "kit": "Kit" | kind=code-symbol | neighbors=[MainCommand.java, PlayerKitsAPI.java, KitsConfigManager.java, MainConfigManager.java, MainConfigManager, InventoryEditActionsEditManager.java]
- "kits_kitmanager_kitmanager": "KitManager" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/kits/KitManager.java:L13 | neighbors=[KitManager.java, BharatPVP, .applyAxePvp(), .applyClassic(), .applyDefaultArmor(), .applyFFA()]
- "listeners_pearlpedalhandler": "PearlPedalHandler.java" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Action, BMCToolsPlugin, CustomItemService, EquipmentSlot, GameMode]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-004.json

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
