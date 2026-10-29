# Graph Report - .  (2026-10-22)

## Corpus Check
- Large corpus: 930 files · ~916,937 words. Semantic extraction will be expensive (many Claude tokens). Consider running on a subfolder, or use --no-semantic to run AST-only.

## Summary
- 8211 nodes · 15759 edges · 505 communities detected
- Extraction: 100% EXTRACTED · 0% INFERRED · 0% AMBIGUOUS
- Token cost: 0 input · 0 output
- Edge kinds: method: 6190 · calls: 2940 · imports: 2871 · references: 1250 · MODIFIES: 1234 · contains: 782 · implements: 201 · ON_BRANCH: 100 · PARENT_OF: 99 · inherits: 89 · requires_env: 3


## Input Scope
- Requested: auto
- Resolved: committed (source: default-auto)
- Included files: 930 · Candidates: 1836
- Excluded: 12701 untracked · 25977 ignored · 7 sensitive · 28 missing committed
- Recommendation: Use --scope all or graphify.yaml inputs.corpus for a knowledge-base folder.

## Graph Freshness
- Built from Git commit: `3f741db`
- Compare this hash to `git rev-parse HEAD` before trusting freshness-sensitive graph output.
## God Nodes (most connected - your core abstractions)
1. `BharatCore` - 126 edges
2. `ConfigManager` - 123 edges
3. `DatabaseManager` - 115 edges
4. `PlayerProfile` - 87 edges
5. `Team` - 79 edges
6. `BharatLogin` - 67 edges
7. `KitItem` - 66 edges
8. `BharatSync` - 58 edges
9. `TeamCommands` - 56 edges
10. `TeamManager` - 56 edges

## Surprising Connections (you probably didn't know these)
- `ActionManager` --references--> `Action`  [EXTRACTED]
  Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/ActionManager.java →   _Bridges community 413 → community 20_
- `ActionManager` --references--> `DeluxeHubPlugin`  [EXTRACTED]
  Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/ActionManager.java →   _Bridges community 413 → community 2_
- `MainCommand` --implements--> `CommandExecutor`  [EXTRACTED]
  Plugins/PlayerKits2/src/main/java/pk/ajneb97/MainCommand.java →   _Bridges community 119 → community 5_
- `MainCommand` --references--> `PlayerKits2`  [EXTRACTED]
  Plugins/PlayerKits2/src/main/java/pk/ajneb97/MainCommand.java →   _Bridges community 119 → community 43_
- `PlayerKits2` --references--> `InventoryManager`  [EXTRACTED]
  Plugins/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java →   _Bridges community 39 → community 62_

## Communities

### Community 0 - "Community 0"
Cohesion: 0.02
Nodes (41): BaseComponent, encoded, BharatPVP, ChatColor, CombatManager, BuildCommand, KitSaveCommand, LeaveCommand (+33 more)

### Community 1 - "Community 1"
Cohesion: 0.04
Nodes (26): BaseAuthCommand, BaseMenu, BlackMarketItem, CoinShopEditorMainMenu, CoinShopMainMenu, CoinShopCategory, 85d4ed9 Add Data Import/Export feature, f18bed0 feat(ticketing): unified multi-server ticket engine driven by web admin panel (+18 more)

### Community 2 - "Community 2"
Cohesion: 0.03
Nodes (30): BaseCommand, Color, CommandManager, CustomCommandLoader, LobbyCommand, ParkourCommand, SetLobbyCommand, SetParkourSpawnCommand (+22 more)

### Community 3 - "Community 3"
Cohesion: 0.03
Nodes (28): ActionBarAPI, ActiveMatch, WorldCallback, BharatRTP, BMCOrders, bukkit, BukkitRunnable, EntityCommands (+20 more)

### Community 4 - "Community 4"
Cohesion: 0.03
Nodes (29): BCTask, BharatCore, https, AFKCommand, ChatCommands, MentionsCommand, NightVisionCommand, PingCommand (+21 more)

### Community 5 - "Community 5"
Cohesion: 0.03
Nodes (35): ApiException, BharatSync, BMCCoinApiClient, BMCCoinFlip, CoinFlip, CoinFlipManager, CoinFlipPlugin, CommandExecutor (+27 more)

### Community 6 - "Community 6"
Cohesion: 0.03
Nodes (21): BharatMCSocial, CoinShopEditorItemMenu, UserCommandRouter, DndCommand, EmoteCommand, IgnoreCommand, IgnoreListCommand, KitEditorCommand (+13 more)

### Community 7 - "Community 7"
Cohesion: 0.02
Nodes (35): AFKManager, AFKZoneManager, AuditManager, BharatCore, BungeeChannelListener, ChatColorManager, CoinShopManager, CoinShopMessageListener (+27 more)

### Community 8 - "Community 8"
Cohesion: 0.03
Nodes (20): EquipmentSlot, AnticheatManager, InventoryListener, Listener, AFKWandListener, ArenaAdminListener, ChatInputListener, ChunkFreezeListener (+12 more)

### Community 9 - "Community 9"
Cohesion: 0.02
Nodes (1): PlayerProfile

### Community 10 - "Community 10"
Cohesion: 0.07
Nodes (66): BharatLogin, BharatMC, 0bd9921 Fix RoleManagementPage UI sizing and performance lag, 101d30f Optimize reflection, fix concurrency starvation, and recursive CTE limits in bharatmc-login, 17b125f feat: timezone from config, 5s heartbeat, session DB persistence, per-player debug logs, 1b0cc3b Update bmc submodule, 26afc4f chore(submodule): update bmc reference to a8ef25b5, 2a33a33 feat: redesign status monitor and implement exact command tracking (+58 more)

### Community 11 - "Community 11"
Cohesion: 0.03
Nodes (1): Team

### Community 12 - "Community 12"
Cohesion: 0.03
Nodes (4): ConfigManager, ConfigHandler, ConfigMigrator, ServerDetector

### Community 13 - "Community 13"
Cohesion: 0.06
Nodes (6): CommandJob, CommandValidator, CommandJobManager, OfflinePlayerJob, OrderInfo, OfflinePlayerJob

### Community 14 - "Community 14"
Cohesion: 0.08
Nodes (10): AuthCommand, AuthPresentationManager, ConnectionContext, DiagnosticDisconnectListener, HeartbeatState, BharatLogin, PlayerTrackingListener, ServerAnalyticsTask (+2 more)

### Community 15 - "Community 15"
Cohesion: 0.07
Nodes (3): CachedData, ComprehensivePlaceholderExpansion, PlaceholderManager

### Community 17 - "Community 17"
Cohesion: 0.06
Nodes (15): CustomChart, AdvancedBarChart, AdvancedPie, CustomChart, DrilldownPie, JsonObject, JsonObjectBuilder, Metrics (+7 more)

### Community 18 - "Community 18"
Cohesion: 0.07
Nodes (7): FailedAttempt, JoinState, SecureRandom, FailedAttempt, SecurityManager, CoinFlipManager, JoinResult

### Community 19 - "Community 19"
Cohesion: 0.06
Nodes (1): TeamManager

### Community 20 - "Community 20"
Cohesion: 0.05
Nodes (13): Action, ActionbarAction, BroadcastMessageAction, CloseInventoryAction, CommandAction, ConsoleCommandAction, GamemodeAction, MenuAction (+5 more)

### Community 21 - "Community 21"
Cohesion: 0.04
Nodes (1): ProtocolAdapter

### Community 22 - "Community 22"
Cohesion: 0.08
Nodes (1): DebugLogger

### Community 23 - "Community 23"
Cohesion: 0.04
Nodes (1): TeamCommands

### Community 24 - "Community 24"
Cohesion: 0.07
Nodes (4): PluginConfig, DecimalFormat, EconomyManager, Text

### Community 25 - "Community 25"
Cohesion: 0.06
Nodes (1): AbstractProtocolAdapter

### Community 26 - "Community 26"
Cohesion: 0.05
Nodes (19): BountyManager, CombatTagManager, CosmeticManager, DuelRequestManager, FFAManager, KitEditorManager, KitManager, KnockbackManager (+11 more)

### Community 27 - "Community 27"
Cohesion: 0.12
Nodes (1): GuiManager

### Community 28 - "Community 28"
Cohesion: 0.05
Nodes (12): AsyncSaver, BackendMessageSender, BharatCoreHook, BroadcastManager, DonationManager, ExcellentCratesHook, FoliaLib, KitIntegrationManager (+4 more)

### Community 29 - "Community 29"
Cohesion: 0.06
Nodes (13): BharatPolice, BharatPolice, BlackMarketManager, BukkitCommandActor, BlackMarketCommand, FirCommand, WarrantCommand, FirManager (+5 more)

### Community 30 - "Community 30"
Cohesion: 0.12
Nodes (3): org, TeamGUI, TeamMenuHolder

### Community 31 - "Community 31"
Cohesion: 0.11
Nodes (2): ConfigManager, TeamLevel

### Community 32 - "Community 32"
Cohesion: 0.15
Nodes (18): BufferedImage, ByteBuf, 44f2d67 fix(login): resolve auth-limbo fail closed disconnection and add cloud CI/CD workflow, 5b9f34e Fix ItemFrame entity IDs, metadata field indices, and Slot serialization for versions below 1.21.10, 84960bb Fix 1.21.2-1.21.4 held_item_slot and packet IDs causing ViaVersion SET_BORDER_LERP_SIZE decoder crash, 89322c9 fix(core): migrate to native prisma transactions, resolve stuck queued commands, bedrock ign prefix matching, and vote pub/sub delivery, a848100 fix(login): add 400ms fail-safe fallback to prevent players getting stuck on joining world, b420254 Fix 1.21.11 Auth-Limbo visual presentation, chunks, and entity metadata (+10 more)

### Community 33 - "Community 33"
Cohesion: 0.08
Nodes (9): BmcBountyPlugin, BountyService, ConfigManager, ContractService, DatabaseManager, EconomyManager, BountyService, Settings (+1 more)

### Community 34 - "Community 34"
Cohesion: 0.06
Nodes (1): Kit

### Community 35 - "Community 35"
Cohesion: 0.11
Nodes (1): BMCCommand

### Community 36 - "Community 36"
Cohesion: 0.07
Nodes (3): ModeStats, ModeStats, PlayerProfile

### Community 37 - "Community 37"
Cohesion: 0.07
Nodes (9): AbstractInventory, CustomGUI, InventoryManager, InventoryTask, InventoryBuilder, TeleportManager, WarmupTask, Runnable (+1 more)

### Community 38 - "Community 38"
Cohesion: 0.05
Nodes (7): KitItem, KitItemBannerData, KitItemBookData, KitItemCustomModelComponentData, KitItemFireworkData, KitItemPotionData, KitItemTrimData

### Community 39 - "Community 39"
Cohesion: 0.08
Nodes (13): PlayerKits2, ConfigsManager, DependencyManager, InventoryEditManager, InventoryUpdateTaskManager, KitsManager, MigrationManager, MySQLConnection (+5 more)

### Community 40 - "Community 40"
Cohesion: 0.10
Nodes (1): DatabaseManager

### Community 41 - "Community 41"
Cohesion: 0.09
Nodes (10): Cache, 2a26f59 chore(submodule): update bmc pointer with auth permission fixes and chatbot security, 57f7de0 Phase 2A: BharatMCSocial - Lettuce Redis client, grp:velocity consumer, SocialEventEnvelope, SocialRedisManager, SocialStreamConsumer, config.yml redis block, SocialConfig redis getters, Logger, FriendManager, IgnoreManager, MailManager, PlayerCacheManager (+2 more)

### Community 42 - "Community 42"
Cohesion: 0.13
Nodes (3): FlightState, PearlPedalHandler, PendingThrow

### Community 43 - "Community 43"
Cohesion: 0.19
Nodes (14): CommonConfig, InventoryItem, InventoryPlayer, ItemKitInventory, Kit, KitAction, KitInventory, KitItem (+6 more)

### Community 44 - "Community 44"
Cohesion: 0.11
Nodes (1): PerkCommands

### Community 45 - "Community 45"
Cohesion: 0.11
Nodes (4): HikariConnection, HikariDataSource, DatabaseManager, OrderDatabase

### Community 46 - "Community 46"
Cohesion: 0.13
Nodes (1): RedisManager

### Community 47 - "Community 47"
Cohesion: 0.09
Nodes (4): JailMenu, Jail, JailedPlayer, JailManager

### Community 48 - "Community 48"
Cohesion: 0.14
Nodes (3): LandsHelper, FlyManager, LandsListener

### Community 49 - "Community 49"
Cohesion: 0.09
Nodes (6): BMCToolsPlugin, BMCToolsPlugin, BMCToolsCommand, CustomItemService, ExpirationTracker, ExpirationListener

### Community 50 - "Community 50"
Cohesion: 0.06
Nodes (1): ArenaMeta

### Community 51 - "Community 51"
Cohesion: 0.08
Nodes (7): JedisPool, JedisPubSub, RedisManager, RedisSyncManager, RedisPubSubAdapter, StatefulRedisPubSubConnection, StoreSyncManager

### Community 52 - "Community 52"
Cohesion: 0.08
Nodes (9): VerifyManager, PKBaseError, PKInvalidItem, PKInventoryDefaultNotExistsError, PKInventoryInvalidKitError, PKInventoryInvalidSlotError, PKInventoryNotExistsError, PKKitActionError (+1 more)

### Community 53 - "Community 53"
Cohesion: 0.07
Nodes (1): Modern1212ProtocolAdapter

### Community 54 - "Community 54"
Cohesion: 0.14
Nodes (1): AuthCommand

### Community 55 - "Community 55"
Cohesion: 0.08
Nodes (1): StaffCommands

### Community 56 - "Community 56"
Cohesion: 0.07
Nodes (1): SocialConfig

### Community 57 - "Community 57"
Cohesion: 0.10
Nodes (1): WorldProtect

### Community 58 - "Community 58"
Cohesion: 0.09
Nodes (7): BharatKeyall, ConfigHandler, JavaPlugin, KeyallManager, getKey(), NamespacedKeys, UpdateChecker

### Community 59 - "Community 59"
Cohesion: 0.09
Nodes (8): FriendManager, IgnoreManager, MailManager, PlayerCacheManager, BharatMCSocial, SocialRedisManager, SocialStreamConsumer, SocialWebSocketClient

### Community 60 - "Community 60"
Cohesion: 0.08
Nodes (1): CombatManager

### Community 61 - "Community 61"
Cohesion: 0.15
Nodes (1): PinataConfigManager

### Community 62 - "Community 62"
Cohesion: 0.12
Nodes (9): ActionManager, DeluxeHubPlugin, CommandManager, HooksManager, HotbarManager, InventoryManager, ModuleManager, PaperCommandManager (+1 more)

### Community 63 - "Community 63"
Cohesion: 0.09
Nodes (27): context7, docker, filesystem, github, memory-bank, playwright, postgres, puppeteer (+19 more)

### Community 64 - "Community 64"
Cohesion: 0.12
Nodes (3): BharatMCVoteVelocity, VoteCommand, WebSocketClient

### Community 65 - "Community 65"
Cohesion: 0.10
Nodes (12): BharatRTP, CacheManager, CooldownManager, MatchmakingManager, MessageUtil, MovementTracker, RtpGui, TeleportManager (+4 more)

### Community 66 - "Community 66"
Cohesion: 0.09
Nodes (1): ItemUtils

### Community 67 - "Community 67"
Cohesion: 0.11
Nodes (8): ArenaTemplate, CameraPath, MapManager, ArenaTemplate, CameraPath, SlimeLoader, SlimePlugin, SlimeWorld

### Community 68 - "Community 68"
Cohesion: 0.14
Nodes (4): KeyallMode, KeyallManager, MilestoneTier, TierProgress

### Community 69 - "Community 69"
Cohesion: 0.12
Nodes (1): MilestoneTier

### Community 70 - "Community 70"
Cohesion: 0.11
Nodes (1): Modern26xProtocolAdapter

### Community 71 - "Community 71"
Cohesion: 0.10
Nodes (8): BMCCoinFlip, CoinFlipPlugin, CoinFlipApi, EconomyHook, GuiManager, PluginScheduler, FoliaSchedulerImpl, SchedulerProvider

### Community 72 - "Community 72"
Cohesion: 0.22
Nodes (2): AntiExploitListener, messaging

### Community 73 - "Community 73"
Cohesion: 0.13
Nodes (2): RedisManager, RedisMessageListener

### Community 74 - "Community 74"
Cohesion: 0.11
Nodes (6): BharatMCVoteVelocity, VoteForwardConfig, VoteForwardConfig, VotePartyCache, VoteReminderManager, WebSocketClient

### Community 75 - "Community 75"
Cohesion: 0.15
Nodes (1): SocialApiClient

### Community 76 - "Community 76"
Cohesion: 0.13
Nodes (6): SocialWebSocketClient, MessageRouter, ScheduledTask, SocialConfig, CancellableTask, WebSocket

### Community 77 - "Community 77"
Cohesion: 0.11
Nodes (7): BmcBountyPlugin, Bounty, ContractService, Cooldowns, HunterStats, PlayerListener, BountyExpansion

### Community 78 - "Community 78"
Cohesion: 0.13
Nodes (3): CoinShopEditorCategoryMenu, CoinShopMenu, CoinShopItem

### Community 79 - "Community 79"
Cohesion: 0.13
Nodes (1): ArenaCommand

### Community 80 - "Community 80"
Cohesion: 0.08
Nodes (1): Zone

### Community 81 - "Community 81"
Cohesion: 0.08
Nodes (1): Modern12111ProtocolAdapter

### Community 82 - "Community 82"
Cohesion: 0.14
Nodes (3): Argon2, ThreadPoolExecutor, AuthUtils

### Community 83 - "Community 83"
Cohesion: 0.11
Nodes (5): ChannelIdentifier, DebugLogger, RedisSyncManager, ServiceLocator, BharatSyncVelocity

### Community 84 - "Community 84"
Cohesion: 0.17
Nodes (3): EmbeddedAuthCoordinator, EmbeddedAuthSession, PlayerLifecycleState

### Community 85 - "Community 85"
Cohesion: 0.16
Nodes (1): EmbeddedAuthPacketCodec

### Community 86 - "Community 86"
Cohesion: 0.13
Nodes (4): ErrorHandler, ErrorStats, getDescription(), ErrorStats

### Community 87 - "Community 87"
Cohesion: 0.10
Nodes (1): VaultEconomyProvider

### Community 88 - "Community 88"
Cohesion: 0.18
Nodes (1): HotbarItem

### Community 90 - "Community 90"
Cohesion: 0.14
Nodes (4): Llama, PinataManager, PinataConfigManager, ReentrantLock

### Community 91 - "Community 91"
Cohesion: 0.13
Nodes (2): BackendMessageSender, MessageSender

### Community 92 - "Community 92"
Cohesion: 0.08
Nodes (1): Config1202ProtocolAdapter

### Community 93 - "Community 93"
Cohesion: 0.08
Nodes (1): Config1205ProtocolAdapter

### Community 94 - "Community 94"
Cohesion: 0.12
Nodes (3): CombatManager, DuelMatch, InventorySnapshot

### Community 95 - "Community 95"
Cohesion: 0.13
Nodes (4): ServerDetector, ProxyServer, ReminderMessage, VoteReminderManager

### Community 96 - "Community 96"
Cohesion: 0.13
Nodes (6): InventoryEditManager, InventoryEditActionsManager, InventoryEditDisplayManager, InventoryEditKitItemsManager, InventoryEditPositionManager, InventoryEditRequirementsManager

### Community 97 - "Community 97"
Cohesion: 0.09
Nodes (3): PlayerResolution, Status, Order

### Community 98 - "Community 98"
Cohesion: 0.11
Nodes (1): PreConfigProtocolAdapter

### Community 99 - "Community 99"
Cohesion: 0.10
Nodes (4): AuthState, ChannelInboundHandlerAdapter, EmbeddedAuthSession, State

### Community 100 - "Community 100"
Cohesion: 0.10
Nodes (7): ConfigsManager, InventoryConfigManager, KitItemSkullData, KitsConfigManager, MigrationManager, MessagesConfigManager, PlayersConfigManager

### Community 101 - "Community 101"
Cohesion: 0.11
Nodes (1): CombatListener

### Community 102 - "Community 102"
Cohesion: 0.16
Nodes (1): PlayerDataManager

### Community 103 - "Community 103"
Cohesion: 0.15
Nodes (4): MessageManager, VelocityMessageSender, MinecraftChannelIdentifier, Scheduler

### Community 104 - "Community 104"
Cohesion: 0.14
Nodes (1): ItemStackBuilder

### Community 105 - "Community 105"
Cohesion: 0.22
Nodes (2): BlockFace, ToolAbilityListener

### Community 106 - "Community 106"
Cohesion: 0.16
Nodes (1): CoinShopCommand

### Community 107 - "Community 107"
Cohesion: 0.16
Nodes (1): BattleKitCommand

### Community 108 - "Community 108"
Cohesion: 0.18
Nodes (2): ECDHKeyManager, MessageRouter

### Community 109 - "Community 109"
Cohesion: 0.10
Nodes (1): CommandJob

### Community 110 - "Community 110"
Cohesion: 0.17
Nodes (2): LandsIntegrationHandler, LandsIntegrationManager

### Community 111 - "Community 111"
Cohesion: 0.13
Nodes (4): getSlot(), PvPMode, PvPItemType, PvPSwitcherState

### Community 112 - "Community 112"
Cohesion: 0.28
Nodes (1): MessageManager

### Community 113 - "Community 113"
Cohesion: 0.18
Nodes (1): MiniMessageUtil

### Community 114 - "Community 114"
Cohesion: 0.10
Nodes (1): Settings

### Community 115 - "Community 115"
Cohesion: 0.15
Nodes (2): InventoryRequirementsManager, InventoryManager

### Community 116 - "Community 116"
Cohesion: 0.18
Nodes (1): CustomItemService

### Community 117 - "Community 117"
Cohesion: 0.17
Nodes (1): OrderManager

### Community 118 - "Community 118"
Cohesion: 0.14
Nodes (1): PlayerData

### Community 119 - "Community 119"
Cohesion: 0.19
Nodes (1): MainCommand

### Community 120 - "Community 120"
Cohesion: 0.13
Nodes (3): KitsConfigManager, PlayersConfigManager, DataFolderConfigManager

### Community 121 - "Community 121"
Cohesion: 0.15
Nodes (6): ECDHKeyManager, EncryptedMessage, KeyFactory, KeyPair, KeyPairGenerator, PublicKey

### Community 122 - "Community 122"
Cohesion: 0.17
Nodes (2): KitSyncManager, KitScanner

### Community 123 - "Community 123"
Cohesion: 0.11
Nodes (3): LandsIntegration, LandsIntegrationHandler, RoleFlag

### Community 124 - "Community 124"
Cohesion: 0.22
Nodes (3): SpectateData, SpectateManager, SpectateData

### Community 125 - "Community 125"
Cohesion: 0.21
Nodes (1): WorldManager

### Community 126 - "Community 126"
Cohesion: 0.11
Nodes (1): MessagesManager

### Community 127 - "Community 127"
Cohesion: 0.11
Nodes (2): AbstractProtocolAdapter, LegacyProtocolAdapter

### Community 128 - "Community 128"
Cohesion: 0.18
Nodes (3): BroadcastManager, CachedEvent, WrappedTask

### Community 129 - "Community 129"
Cohesion: 0.14
Nodes (5): Channel, EmbeddedAuthServer, EmbeddedAuthCoordinator, EventLoopGroup, ServerInfo

### Community 130 - "Community 130"
Cohesion: 0.24
Nodes (1): BountyCommand

### Community 132 - "Community 132"
Cohesion: 0.16
Nodes (5): ConfigMigrator, MigrationFunction, VersionMigration, MigrationFunction, VersionMigration

### Community 133 - "Community 133"
Cohesion: 0.19
Nodes (1): CosmeticManager

### Community 134 - "Community 134"
Cohesion: 0.11
Nodes (3): CoinFlipHolder, GuiType, InventoryBuilder

### Community 135 - "Community 135"
Cohesion: 0.11
Nodes (1): HunterStats

### Community 136 - "Community 136"
Cohesion: 0.11
Nodes (1): ClassicProtocolAdapter

### Community 137 - "Community 137"
Cohesion: 0.13
Nodes (3): AFKRegion, AFKRegion, AFKZoneManager

### Community 138 - "Community 138"
Cohesion: 0.15
Nodes (7): ApiClient, BharatSyncVelocity, CommandJobManager, BMCVelocityCommand, ConnectionPoolManager, ServerSwitchListener, SecurityManager

### Community 139 - "Community 139"
Cohesion: 0.12
Nodes (2): CoinFlipStatus, CoinFlip

### Community 140 - "Community 140"
Cohesion: 0.15
Nodes (1): MainConfigManager

### Community 141 - "Community 141"
Cohesion: 0.24
Nodes (2): KitManager, ServerKitData

### Community 142 - "Community 142"
Cohesion: 0.25
Nodes (2): GlowManager, Scoreboard

### Community 143 - "Community 143"
Cohesion: 0.19
Nodes (2): ModerationManager, SpamEntry

### Community 144 - "Community 144"
Cohesion: 0.17
Nodes (3): MiniMessage, ThemeManager, CC

### Community 145 - "Community 145"
Cohesion: 0.14
Nodes (3): AuthPresentationManager, AuthState(), getFilename()

### Community 146 - "Community 146"
Cohesion: 0.13
Nodes (3): BharatLoginAPI, BharatLoginProviderImpl, BharatLoginProvider

### Community 147 - "Community 147"
Cohesion: 0.16
Nodes (4): BMCOrders, LangManager, OrderDatabase, OrderLogger

### Community 148 - "Community 148"
Cohesion: 0.15
Nodes (1): EconomyCommands

### Community 150 - "Community 150"
Cohesion: 0.17
Nodes (6): parse(), serialize(), GenericObjectPool, SocialRedisManager, RedisClient, StatefulRedisConnection

### Community 151 - "Community 151"
Cohesion: 0.17
Nodes (1): PacketWriter

### Community 152 - "Community 152"
Cohesion: 0.22
Nodes (1): InvSeeMenu

### Community 153 - "Community 153"
Cohesion: 0.20
Nodes (1): RedisManager

### Community 154 - "Community 154"
Cohesion: 0.14
Nodes (1): SocialManager

### Community 155 - "Community 155"
Cohesion: 0.13
Nodes (1): Bounty

### Community 156 - "Community 156"
Cohesion: 0.20
Nodes (1): StoreModule

### Community 157 - "Community 157"
Cohesion: 0.16
Nodes (2): SchedulerUtil, TeamHomeTask

### Community 158 - "Community 158"
Cohesion: 0.17
Nodes (6): BaseHead, DatabaseHead, HeadDatabaseAPI, HeadHook, HooksManager, PluginHook

### Community 159 - "Community 159"
Cohesion: 0.13
Nodes (1): ItemKitInventory

### Community 160 - "Community 160"
Cohesion: 0.21
Nodes (1): LangManager

### Community 161 - "Community 161"
Cohesion: 0.23
Nodes (1): NickManager

### Community 162 - "Community 162"
Cohesion: 0.14
Nodes (2): TpaManager, TpaRequest

### Community 163 - "Community 163"
Cohesion: 0.22
Nodes (1): KitsManager

### Community 164 - "Community 164"
Cohesion: 0.20
Nodes (3): QueueManager, QueuedPlayer, QueueEntry

### Community 165 - "Community 165"
Cohesion: 0.13
Nodes (1): TeamLevel

### Community 166 - "Community 166"
Cohesion: 0.19
Nodes (3): CacheEntry, PlaceholderCache, CacheEntry

### Community 167 - "Community 167"
Cohesion: 0.19
Nodes (3): HotbarManager, HotbarItem, CustomItem

### Community 168 - "Community 168"
Cohesion: 0.14
Nodes (1): KitItemPotionData

### Community 169 - "Community 169"
Cohesion: 0.18
Nodes (3): KitIntegrationManager, KitResult, PlayerKits2Hook

### Community 170 - "Community 170"
Cohesion: 0.21
Nodes (1): GodManager

### Community 171 - "Community 171"
Cohesion: 0.15
Nodes (2): HomesManager, PublicHome

### Community 172 - "Community 172"
Cohesion: 0.21
Nodes (1): LobbyHotbarManager

### Community 173 - "Community 173"
Cohesion: 0.21
Nodes (3): BharatMCAPIImpl, BharatMCAPI, BharatMCAPIImpl

### Community 174 - "Community 174"
Cohesion: 0.28
Nodes (1): BMCVCommand

### Community 175 - "Community 175"
Cohesion: 0.26
Nodes (1): FriendCommand

### Community 176 - "Community 176"
Cohesion: 0.17
Nodes (2): WorldCommands, WorldManager

### Community 177 - "Community 177"
Cohesion: 0.17
Nodes (3): Economy, EconomyHook, DependencyManager

### Community 178 - "Community 178"
Cohesion: 0.26
Nodes (1): NewOrderMenu

### Community 179 - "Community 179"
Cohesion: 0.19
Nodes (1): ApiClient

### Community 180 - "Community 180"
Cohesion: 0.19
Nodes (2): KitIntegrationManager, KitResult

### Community 181 - "Community 181"
Cohesion: 0.17
Nodes (1): KitInventory

### Community 182 - "Community 182"
Cohesion: 0.27
Nodes (1): ProfileManager

### Community 183 - "Community 183"
Cohesion: 0.37
Nodes (1): ZoneManager

### Community 184 - "Community 184"
Cohesion: 0.15
Nodes (1): MessageSender

### Community 185 - "Community 185"
Cohesion: 0.15
Nodes (1): BlackMarketItem

### Community 186 - "Community 186"
Cohesion: 0.15
Nodes (1): KitRequirements

### Community 187 - "Community 187"
Cohesion: 0.19
Nodes (1): BharatMCBanner

### Community 188 - "Community 188"
Cohesion: 0.15
Nodes (1): MiniMessageUtils

### Community 189 - "Community 189"
Cohesion: 0.21
Nodes (4): ArmorStand, BukkitTask, VisualManager, ArmorStandName

### Community 191 - "Community 191"
Cohesion: 0.24
Nodes (9): ChannelInitializer, 41123c8 fix(embedded): fix LoginStart buffer offset and write via full channel pipeline, 91e6163 fix(login): direct intercept LoginPluginResponse and LoginAcknowledged to prevent decoder failure, b70c954 fix(build): add missing ChannelHandlerContext import in EmbeddedAuthChannelInitializer, e3d3d1c fix(embedded-auth): drop unmapped LOGIN packets in pre-filter to prevent QuietDecoderException stall, e580535 fix(embedded-auth): directly parse and consume LoginStart packet to prevent decoder stalls, e973a36 fix(embedded): gracefully handle unknown packet decoder exceptions for modern protocols, EmbeddedAuthChannelInitializer (+1 more)

### Community 192 - "Community 192"
Cohesion: 0.20
Nodes (2): PartyCommand, PendingChallenge

### Community 193 - "Community 193"
Cohesion: 0.20
Nodes (1): PacketReader

### Community 194 - "Community 194"
Cohesion: 0.27
Nodes (2): FastBoard, ScoreboardManager

### Community 195 - "Community 195"
Cohesion: 0.36
Nodes (1): OrdersMenu

### Community 196 - "Community 196"
Cohesion: 0.24
Nodes (1): AbstractInventory

### Community 197 - "Community 197"
Cohesion: 0.17
Nodes (1): InventoryPlayer

### Community 198 - "Community 198"
Cohesion: 0.17
Nodes (1): KitItemBookData

### Community 199 - "Community 199"
Cohesion: 0.17
Nodes (1): KitItemCustomModelComponentData

### Community 200 - "Community 200"
Cohesion: 0.29
Nodes (1): LobbyListener

### Community 201 - "Community 201"
Cohesion: 0.18
Nodes (2): TierProgress, TierState

### Community 202 - "Community 202"
Cohesion: 0.29
Nodes (1): ShardsManager

### Community 203 - "Community 203"
Cohesion: 0.23
Nodes (1): WarpsManager

### Community 204 - "Community 204"
Cohesion: 0.17
Nodes (1): KitAction

### Community 205 - "Community 205"
Cohesion: 0.20
Nodes (1): Module

### Community 206 - "Community 206"
Cohesion: 0.17
Nodes (1): PluginStatus

### Community 207 - "Community 207"
Cohesion: 0.18
Nodes (1): BharatLoginProvider

### Community 208 - "Community 208"
Cohesion: 0.20
Nodes (3): BharatKeyall, KeyallCommand, PlayerJoinListener

### Community 209 - "Community 209"
Cohesion: 0.20
Nodes (4): CoinShopMessageListener, ProxyManager, PendingPurchase, PluginMessageListener

### Community 210 - "Community 210"
Cohesion: 0.35
Nodes (1): CoinFlipCommand

### Community 211 - "Community 211"
Cohesion: 0.25
Nodes (1): TpaCommands

### Community 212 - "Community 212"
Cohesion: 0.24
Nodes (2): MySQLConnection, HikariConnection

### Community 213 - "Community 213"
Cohesion: 0.33
Nodes (2): InventoryEditActionsManager, InventoryEditActionsEditManager

### Community 215 - "Community 215"
Cohesion: 0.33
Nodes (1): MyOrdersMenu

### Community 216 - "Community 216"
Cohesion: 0.42
Nodes (1): RtpGui

### Community 217 - "Community 217"
Cohesion: 0.20
Nodes (2): PAPIExpansion, Relational

### Community 218 - "Community 218"
Cohesion: 0.18
Nodes (1): GiveKitInstructions

### Community 219 - "Community 219"
Cohesion: 0.18
Nodes (1): PlayerKitsMessageResult

### Community 220 - "Community 220"
Cohesion: 0.18
Nodes (1): JailListener

### Community 221 - "Community 221"
Cohesion: 0.24
Nodes (1): PlayerConnectionListener

### Community 222 - "Community 222"
Cohesion: 0.29
Nodes (1): AFKManager

### Community 223 - "Community 223"
Cohesion: 0.31
Nodes (1): StaffManager

### Community 224 - "Community 224"
Cohesion: 0.18
Nodes (1): QueuedPlayer

### Community 225 - "Community 225"
Cohesion: 0.24
Nodes (1): MessageManager

### Community 226 - "Community 226"
Cohesion: 0.18
Nodes (1): Contract

### Community 227 - "Community 227"
Cohesion: 0.18
Nodes (1): PlayerDataKit

### Community 228 - "Community 228"
Cohesion: 0.25
Nodes (1): RankingManager

### Community 229 - "Community 229"
Cohesion: 0.22
Nodes (1): ExternalLimboRoutingTest

### Community 230 - "Community 230"
Cohesion: 0.18
Nodes (2): TickListener, TickManager

### Community 231 - "Community 231"
Cohesion: 0.35
Nodes (1): NMSManager

### Community 232 - "Community 232"
Cohesion: 0.24
Nodes (1): VoteModule

### Community 233 - "Community 233"
Cohesion: 0.22
Nodes (2): BountyEntry, BountyManager

### Community 234 - "Community 234"
Cohesion: 0.20
Nodes (1): AdminCommand

### Community 235 - "Community 235"
Cohesion: 0.27
Nodes (1): BharatCoreCommand

### Community 236 - "Community 236"
Cohesion: 0.31
Nodes (1): BroadcastCommands

### Community 237 - "Community 237"
Cohesion: 0.20
Nodes (1): DuelCommand

### Community 238 - "Community 238"
Cohesion: 0.22
Nodes (1): FlyCommand

### Community 239 - "Community 239"
Cohesion: 0.29
Nodes (2): Comparable, Version

### Community 240 - "Community 240"
Cohesion: 0.31
Nodes (1): ServiceLocator

### Community 241 - "Community 241"
Cohesion: 0.53
Nodes (1): InventoryEditActionsEditManager

### Community 242 - "Community 242"
Cohesion: 0.27
Nodes (2): Exception, ApiException

### Community 243 - "Community 243"
Cohesion: 0.24
Nodes (1): PAPIServerExpansion

### Community 244 - "Community 244"
Cohesion: 0.20
Nodes (1): KitItemFireworkData

### Community 245 - "Community 245"
Cohesion: 0.20
Nodes (1): KitItemSkullData

### Community 246 - "Community 246"
Cohesion: 0.20
Nodes (1): FreezeListener

### Community 247 - "Community 247"
Cohesion: 0.31
Nodes (1): JoinLeaveListener

### Community 248 - "Community 248"
Cohesion: 0.20
Nodes (1): CacheManager

### Community 249 - "Community 249"
Cohesion: 0.29
Nodes (1): FreezeManager

### Community 250 - "Community 250"
Cohesion: 0.20
Nodes (2): GUIManager, NewOrderMenu

### Community 251 - "Community 251"
Cohesion: 0.24
Nodes (1): CommonConfig

### Community 252 - "Community 252"
Cohesion: 0.33
Nodes (1): BharatNode

### Community 253 - "Community 253"
Cohesion: 0.27
Nodes (2): Party, PartyManager

### Community 254 - "Community 254"
Cohesion: 0.36
Nodes (1): MalwareScannerManager

### Community 255 - "Community 255"
Cohesion: 0.33
Nodes (1): ExpirationTracker

### Community 256 - "Community 256"
Cohesion: 0.22
Nodes (1): ActionUtils

### Community 257 - "Community 257"
Cohesion: 0.28
Nodes (2): BossBar, TrackingService

### Community 258 - "Community 258"
Cohesion: 0.39
Nodes (1): CoinShopManager

### Community 259 - "Community 259"
Cohesion: 0.39
Nodes (1): IridiumColorAPI

### Community 260 - "Community 260"
Cohesion: 0.33
Nodes (1): MailCommand

### Community 261 - "Community 261"
Cohesion: 0.22
Nodes (1): ReportCommand

### Community 262 - "Community 262"
Cohesion: 0.25
Nodes (2): ComprehensivePlaceholderExpansion, LegacyPlaceholderExpansion

### Community 263 - "Community 263"
Cohesion: 0.31
Nodes (1): DataFolderConfigManager

### Community 264 - "Community 264"
Cohesion: 0.47
Nodes (1): InventoryConfigManager

### Community 265 - "Community 265"
Cohesion: 0.25
Nodes (2): DuelRequest, DuelRequestManager

### Community 266 - "Community 266"
Cohesion: 0.33
Nodes (2): HomesMenu, HomeSlot

### Community 267 - "Community 267"
Cohesion: 0.39
Nodes (1): SettingsMenu

### Community 268 - "Community 268"
Cohesion: 0.28
Nodes (1): PlayerHider

### Community 269 - "Community 269"
Cohesion: 0.47
Nodes (1): BMCCoinApiClient

### Community 270 - "Community 270"
Cohesion: 0.25
Nodes (2): LeaderboardEntry, BharatPVPExpansion

### Community 271 - "Community 271"
Cohesion: 0.28
Nodes (1): GuiListener

### Community 272 - "Community 272"
Cohesion: 0.36
Nodes (1): ChatListener

### Community 273 - "Community 273"
Cohesion: 0.36
Nodes (1): BlackMarketManager

### Community 274 - "Community 274"
Cohesion: 0.28
Nodes (1): ChatColorManager

### Community 275 - "Community 275"
Cohesion: 0.28
Nodes (2): ReportManager, ReportData

### Community 276 - "Community 276"
Cohesion: 0.31
Nodes (1): MatchmakingManager

### Community 277 - "Community 277"
Cohesion: 0.28
Nodes (3): MethodHandle, ActionBar, Titles

### Community 278 - "Community 278"
Cohesion: 0.22
Nodes (1): DailyMission

### Community 279 - "Community 279"
Cohesion: 0.39
Nodes (1): DatabaseRepository

### Community 280 - "Community 280"
Cohesion: 0.25
Nodes (1): Scheduler

### Community 281 - "Community 281"
Cohesion: 0.33
Nodes (1): DialogManager

### Community 282 - "Community 282"
Cohesion: 0.22
Nodes (1): InventoryItem

### Community 283 - "Community 283"
Cohesion: 0.22
Nodes (1): ItemBuilder

### Community 284 - "Community 284"
Cohesion: 0.29
Nodes (2): ActivePrompt, ChatPromptManager

### Community 285 - "Community 285"
Cohesion: 0.25
Nodes (1): ExpansionPlayerKits

### Community 286 - "Community 286"
Cohesion: 0.32
Nodes (6): 23c57b5 build: set targetJavaVersion to 21 for cloud runner compatibility, 4a89de1 build: track gradle-wrapper.jar for CI/CD runners, 88d8c4f build: upgrade CI runner and build config to Java 25, c8cd2a2 feat: shortlink redirection system and admin manager for bmc.best, d1ffa97 chore: ignore build and gradle cache artifacts across repository, dc98594 build: configure repo.velocityctd.com repository and 4.1.2-SNAPSHOT

### Community 287 - "Community 287"
Cohesion: 0.25
Nodes (1): CustomCommand

### Community 288 - "Community 288"
Cohesion: 0.25
Nodes (1): FilterCommand

### Community 289 - "Community 289"
Cohesion: 0.29
Nodes (1): HomesCommands

### Community 290 - "Community 290"
Cohesion: 0.25
Nodes (1): JailCommands

### Community 291 - "Community 291"
Cohesion: 0.32
Nodes (1): MessageCommands

### Community 292 - "Community 292"
Cohesion: 0.36
Nodes (1): PoliceCommand

### Community 293 - "Community 293"
Cohesion: 0.25
Nodes (2): ConcurrentLinkedQueue, ServerAnalyticsTask

### Community 295 - "Community 295"
Cohesion: 0.43
Nodes (2): CooldownManager, Table

### Community 296 - "Community 296"
Cohesion: 0.46
Nodes (1): InventoryEditKitItemsManager

### Community 297 - "Community 297"
Cohesion: 0.32
Nodes (3): Event, PlayerAuthenticatedEvent, HandlerList

### Community 298 - "Community 298"
Cohesion: 0.29
Nodes (1): InsufficientBalanceException

### Community 299 - "Community 299"
Cohesion: 0.29
Nodes (1): FFAManager

### Community 300 - "Community 300"
Cohesion: 0.36
Nodes (1): ChatColorMenu

### Community 301 - "Community 301"
Cohesion: 0.39
Nodes (1): ConfirmCancelMenu

### Community 302 - "Community 302"
Cohesion: 0.39
Nodes (1): ConfirmDeliverMenu

### Community 303 - "Community 303"
Cohesion: 0.29
Nodes (1): EnderSeeMenu

### Community 304 - "Community 304"
Cohesion: 0.36
Nodes (1): GlowMenu

### Community 305 - "Community 305"
Cohesion: 0.46
Nodes (1): NameColorMenu

### Community 306 - "Community 306"
Cohesion: 0.46
Nodes (1): PerksMenu

### Community 307 - "Community 307"
Cohesion: 0.46
Nodes (1): TagsMenu

### Community 308 - "Community 308"
Cohesion: 0.36
Nodes (1): WarpsMenu

### Community 309 - "Community 309"
Cohesion: 0.29
Nodes (1): BMCPlaceholderExpansion

### Community 310 - "Community 310"
Cohesion: 0.25
Nodes (1): PAPIShortExpansion

### Community 311 - "Community 311"
Cohesion: 0.50
Nodes (1): PlayerKits2Hook

### Community 312 - "Community 312"
Cohesion: 0.25
Nodes (1): KitItemBannerData

### Community 313 - "Community 313"
Cohesion: 0.25
Nodes (1): KitItemTrimData

### Community 314 - "Community 314"
Cohesion: 0.25
Nodes (1): MenuListener

### Community 315 - "Community 315"
Cohesion: 0.25
Nodes (1): PlayerListener

### Community 316 - "Community 316"
Cohesion: 0.32
Nodes (1): FirManager

### Community 317 - "Community 317"
Cohesion: 0.36
Nodes (1): PoliceManager

### Community 318 - "Community 318"
Cohesion: 0.29
Nodes (2): ShardShopManager, ShopItem

### Community 319 - "Community 319"
Cohesion: 0.29
Nodes (1): ConfigManager

### Community 320 - "Community 320"
Cohesion: 0.25
Nodes (1): KitItemManager

### Community 321 - "Community 321"
Cohesion: 0.25
Nodes (1): RematchManager

### Community 322 - "Community 322"
Cohesion: 0.29
Nodes (2): Mail, Timestamp

### Community 323 - "Community 323"
Cohesion: 0.32
Nodes (2): PlaceholderCache, PlaceholderUtil

### Community 324 - "Community 324"
Cohesion: 0.32
Nodes (1): SocialStreamConsumer

### Community 325 - "Community 325"
Cohesion: 0.29
Nodes (1): ReflectionUtils

### Community 326 - "Community 326"
Cohesion: 0.39
Nodes (1): StoreMessageManager

### Community 327 - "Community 327"
Cohesion: 0.25
Nodes (1): AuthDebug

### Community 328 - "Community 328"
Cohesion: 0.25
Nodes (1): BharatRTPExtension

### Community 329 - "Community 329"
Cohesion: 0.25
Nodes (1): OtherUtils

### Community 330 - "Community 330"
Cohesion: 0.29
Nodes (1): TransactionResult

### Community 331 - "Community 331"
Cohesion: 0.33
Nodes (1): CombatTagManager

### Community 332 - "Community 332"
Cohesion: 0.43
Nodes (4): getPath(), replace(), send(), toString()

### Community 333 - "Community 333"
Cohesion: 0.52
Nodes (1): MessagesConfigManager

### Community 334 - "Community 334"
Cohesion: 0.52
Nodes (1): InventoryEditDisplayManager

### Community 335 - "Community 335"
Cohesion: 0.52
Nodes (1): InventoryEditRequirementsManager

### Community 337 - "Community 337"
Cohesion: 0.29
Nodes (2): BountyMenuHolder, MenuType

### Community 338 - "Community 338"
Cohesion: 0.38
Nodes (1): ConfirmPurchaseMenu

### Community 339 - "Community 339"
Cohesion: 0.43
Nodes (1): IgnoreListMenu

### Community 340 - "Community 340"
Cohesion: 0.43
Nodes (1): PlaytimeMenu

### Community 341 - "Community 341"
Cohesion: 0.38
Nodes (1): TpaAcceptMenu

### Community 342 - "Community 342"
Cohesion: 0.38
Nodes (1): TpaMenu

### Community 343 - "Community 343"
Cohesion: 0.43
Nodes (1): ExcellentCratesHook

### Community 344 - "Community 344"
Cohesion: 0.29
Nodes (1): PAPIShardsExpansion

### Community 345 - "Community 345"
Cohesion: 0.33
Nodes (1): ConnectionPoolManager

### Community 346 - "Community 346"
Cohesion: 0.29
Nodes (1): PlaceholderHook

### Community 347 - "Community 347"
Cohesion: 0.29
Nodes (1): KitPosition

### Community 348 - "Community 348"
Cohesion: 0.29
Nodes (1): KitVariable

### Community 349 - "Community 349"
Cohesion: 0.29
Nodes (1): UpdateCheckerResult

### Community 350 - "Community 350"
Cohesion: 0.29
Nodes (1): FFAListener

### Community 351 - "Community 351"
Cohesion: 0.48
Nodes (1): GuiListener

### Community 352 - "Community 352"
Cohesion: 0.29
Nodes (1): InventoryListener

### Community 353 - "Community 353"
Cohesion: 0.52
Nodes (1): PlayerTrackingListener

### Community 354 - "Community 354"
Cohesion: 0.29
Nodes (1): ProtectionListener

### Community 355 - "Community 355"
Cohesion: 0.29
Nodes (1): TeleportListener

### Community 356 - "Community 356"
Cohesion: 0.52
Nodes (1): VoidListener

### Community 357 - "Community 357"
Cohesion: 0.33
Nodes (1): CommandGuardManager

### Community 358 - "Community 358"
Cohesion: 0.38
Nodes (1): PerkCooldownManager

### Community 359 - "Community 359"
Cohesion: 0.38
Nodes (1): TeleportManager

### Community 360 - "Community 360"
Cohesion: 0.29
Nodes (1): WandManager

### Community 361 - "Community 361"
Cohesion: 0.38
Nodes (1): ZonePortalManager

### Community 362 - "Community 362"
Cohesion: 0.29
Nodes (1): CustomCommandMeta

### Community 363 - "Community 363"
Cohesion: 0.29
Nodes (1): SavedLocation

### Community 364 - "Community 364"
Cohesion: 0.29
Nodes (1): Party

### Community 365 - "Community 365"
Cohesion: 0.43
Nodes (1): PresentationPacketBuilder

### Community 366 - "Community 366"
Cohesion: 0.38
Nodes (1): ProtocolCompatibilityInspectionTest

### Community 367 - "Community 367"
Cohesion: 0.33
Nodes (2): SaveTask, AsyncSaver

### Community 368 - "Community 368"
Cohesion: 0.52
Nodes (1): LeaderboardManager

### Community 369 - "Community 369"
Cohesion: 0.33
Nodes (1): TextUtil

### Community 370 - "Community 370"
Cohesion: 0.29
Nodes (1): AnimationUtils

### Community 371 - "Community 371"
Cohesion: 0.29
Nodes (1): ItemSerializer

### Community 372 - "Community 372"
Cohesion: 0.29
Nodes (1): PlayerUtils

### Community 373 - "Community 373"
Cohesion: 0.57
Nodes (1): BMCCoinApiClient

### Community 374 - "Community 374"
Cohesion: 0.33
Nodes (2): ClickAction, InventoryItem

### Community 375 - "Community 375"
Cohesion: 0.33
Nodes (2): CustomCommandHandler, CustomCommand

### Community 376 - "Community 376"
Cohesion: 0.33
Nodes (1): AFKZoneCommand

### Community 377 - "Community 377"
Cohesion: 0.33
Nodes (1): GodAdminCommand

### Community 378 - "Community 378"
Cohesion: 0.33
Nodes (1): ShardsCommands

### Community 379 - "Community 379"
Cohesion: 0.40
Nodes (1): StatusCommand

### Community 380 - "Community 380"
Cohesion: 0.33
Nodes (1): WarpCommands

### Community 382 - "Community 382"
Cohesion: 0.33
Nodes (5): client, { Client, GatewayIntentBits, ActionRowBuilder, ButtonBuilder, ButtonStyle }, config, Redis, sub

### Community 383 - "Community 383"
Cohesion: 0.53
Nodes (1): InventoryEditPositionManager

### Community 385 - "Community 385"
Cohesion: 0.40
Nodes (1): LuckPermsSecurityHook

### Community 386 - "Community 386"
Cohesion: 0.47
Nodes (1): TwoFactorCommand

### Community 387 - "Community 387"
Cohesion: 0.33
Nodes (1): KitEditorManager

### Community 388 - "Community 388"
Cohesion: 0.60
Nodes (1): PlayerKits2Hook

### Community 389 - "Community 389"
Cohesion: 0.53
Nodes (1): CombatListener

### Community 390 - "Community 390"
Cohesion: 0.40
Nodes (1): NameColorManager

### Community 391 - "Community 391"
Cohesion: 0.33
Nodes (1): ReportData

### Community 392 - "Community 392"
Cohesion: 0.40
Nodes (1): TagsManager

### Community 393 - "Community 393"
Cohesion: 0.47
Nodes (1): CooldownManager

### Community 394 - "Community 394"
Cohesion: 0.47
Nodes (1): InventoryRequirementsManager

### Community 395 - "Community 395"
Cohesion: 0.33
Nodes (1): MovementTracker

### Community 396 - "Community 396"
Cohesion: 0.60
Nodes (1): GenerateAuthImages

### Community 397 - "Community 397"
Cohesion: 0.33
Nodes (1): SocialEventEnvelope

### Community 398 - "Community 398"
Cohesion: 0.40
Nodes (1): BukkitSchedulerImpl

### Community 399 - "Community 399"
Cohesion: 0.33
Nodes (1): PluginScheduler

### Community 400 - "Community 400"
Cohesion: 0.40
Nodes (1): SpectateManager

### Community 401 - "Community 401"
Cohesion: 0.33
Nodes (1): PlayerDataSaveTask

### Community 402 - "Community 402"
Cohesion: 0.73
Nodes (1): CosmeticsGui

### Community 403 - "Community 403"
Cohesion: 0.33
Nodes (1): Cooldowns

### Community 404 - "Community 404"
Cohesion: 0.53
Nodes (1): EnchantLoreFormatter

### Community 405 - "Community 405"
Cohesion: 0.47
Nodes (1): TimeUtil

### Community 406 - "Community 406"
Cohesion: 0.47
Nodes (4): getBoldLength(), getCharacter(), getDefaultFontInfo(), getLength()

### Community 407 - "Community 407"
Cohesion: 0.33
Nodes (1): JSONMessage

### Community 408 - "Community 408"
Cohesion: 0.67
Nodes (1): LocationUtil

### Community 409 - "Community 409"
Cohesion: 0.40
Nodes (1): MessageUtil

### Community 410 - "Community 410"
Cohesion: 0.33
Nodes (1): NativeDialog

### Community 411 - "Community 411"
Cohesion: 0.40
Nodes (1): CommandValidator

### Community 412 - "Community 412"
Cohesion: 0.33
Nodes (1): Version

### Community 413 - "Community 413"
Cohesion: 0.60
Nodes (1): ActionManager

### Community 414 - "Community 414"
Cohesion: 0.50
Nodes (2): ActiveMatch, ArenaManager

### Community 415 - "Community 415"
Cohesion: 0.40
Nodes (1): PlayerKitsAPI

### Community 416 - "Community 416"
Cohesion: 0.40
Nodes (1): DuelMatch

### Community 417 - "Community 417"
Cohesion: 0.60
Nodes (2): ByteToMessageDecoder, MinecraftFrameDecoder

### Community 418 - "Community 418"
Cohesion: 0.50
Nodes (1): BaseAuthCommand

### Community 419 - "Community 419"
Cohesion: 0.40
Nodes (1): ChatColorCommand

### Community 420 - "Community 420"
Cohesion: 0.50
Nodes (1): ChatManagementCommands

### Community 421 - "Community 421"
Cohesion: 0.40
Nodes (1): CoreCommands

### Community 422 - "Community 422"
Cohesion: 0.40
Nodes (1): GlowCommand

### Community 423 - "Community 423"
Cohesion: 0.40
Nodes (1): MailCommands

### Community 424 - "Community 424"
Cohesion: 0.40
Nodes (1): MiscCommand

### Community 425 - "Community 425"
Cohesion: 0.40
Nodes (1): NameColorCommand

### Community 426 - "Community 426"
Cohesion: 0.60
Nodes (1): SocialCommand

### Community 427 - "Community 427"
Cohesion: 0.40
Nodes (1): TagsCommand

### Community 428 - "Community 428"
Cohesion: 0.60
Nodes (1): TeleportCommands

### Community 430 - "Community 430"
Cohesion: 0.60
Nodes (1): DonationManager

### Community 431 - "Community 431"
Cohesion: 0.60
Nodes (2): MinecraftFrameEncoder, MessageToByteEncoder

### Community 432 - "Community 432"
Cohesion: 0.50
Nodes (1): GamemodeCommand

### Community 433 - "Community 433"
Cohesion: 0.50
Nodes (1): FreezeMenu

### Community 434 - "Community 434"
Cohesion: 0.60
Nodes (1): BharatCoreHook

### Community 436 - "Community 436"
Cohesion: 0.50
Nodes (2): KnockbackManager, KBProfile

### Community 437 - "Community 437"
Cohesion: 0.40
Nodes (1): InventoryEditListener

### Community 438 - "Community 438"
Cohesion: 0.60
Nodes (1): KillEffectListener

### Community 439 - "Community 439"
Cohesion: 0.50
Nodes (1): PearlCooldownListener

### Community 440 - "Community 440"
Cohesion: 0.40
Nodes (1): TeamStatsListener

### Community 441 - "Community 441"
Cohesion: 0.60
Nodes (1): DailyRewardManager

### Community 442 - "Community 442"
Cohesion: 0.50
Nodes (1): LangManager

### Community 443 - "Community 443"
Cohesion: 0.60
Nodes (1): ThemeManager

### Community 444 - "Community 444"
Cohesion: 0.40
Nodes (1): UpdateCheckerManager

### Community 446 - "Community 446"
Cohesion: 0.40
Nodes (1): AsyncHelper

### Community 447 - "Community 447"
Cohesion: 0.40
Nodes (1): ThreadManager

### Community 448 - "Community 448"
Cohesion: 0.40
Nodes (1): ValidationResult

### Community 449 - "Community 449"
Cohesion: 0.50
Nodes (1): BharatMCAPI

### Community 450 - "Community 450"
Cohesion: 0.50
Nodes (1): CoinFlipApi

### Community 451 - "Community 451"
Cohesion: 0.67
Nodes (1): BuildModeCommand

### Community 452 - "Community 452"
Cohesion: 0.50
Nodes (1): CosmeticsCommand

### Community 453 - "Community 453"
Cohesion: 0.50
Nodes (1): DeluxeHubCommand

### Community 454 - "Community 454"
Cohesion: 0.50
Nodes (1): EmojiCommands

### Community 455 - "Community 455"
Cohesion: 0.67
Nodes (1): FFACommand

### Community 456 - "Community 456"
Cohesion: 0.67
Nodes (1): HelpCommand

### Community 457 - "Community 457"
Cohesion: 0.67
Nodes (1): HistoryCommand

### Community 458 - "Community 458"
Cohesion: 0.50
Nodes (1): LobbyItemCommand

### Community 459 - "Community 459"
Cohesion: 0.50
Nodes (1): NickCommand

### Community 460 - "Community 460"
Cohesion: 0.50
Nodes (1): SpawnCommand

### Community 461 - "Community 461"
Cohesion: 0.50
Nodes (1): SpectateCommand

### Community 463 - "Community 463"
Cohesion: 0.67
Nodes (1): DonationManager

### Community 465 - "Community 465"
Cohesion: 1.00
Nodes (1): TabHook

### Community 466 - "Community 466"
Cohesion: 0.50
Nodes (1): WorldGuardHook

### Community 467 - "Community 467"
Cohesion: 0.50
Nodes (1): GlistCommand

### Community 468 - "Community 468"
Cohesion: 0.50
Nodes (1): PremiumCommand

### Community 469 - "Community 469"
Cohesion: 0.50
Nodes (1): SupportCommand

### Community 470 - "Community 470"
Cohesion: 0.50
Nodes (1): LuckPermsHook

### Community 471 - "Community 471"
Cohesion: 0.50
Nodes (1): DiagnosticDisconnectListener

### Community 472 - "Community 472"
Cohesion: 0.67
Nodes (1): KitEditorListener

### Community 473 - "Community 473"
Cohesion: 0.50
Nodes (1): UseResult

### Community 474 - "Community 474"
Cohesion: 0.67
Nodes (1): AuditManager

### Community 475 - "Community 475"
Cohesion: 0.83
Nodes (1): CustomCommandManager

### Community 476 - "Community 476"
Cohesion: 0.67
Nodes (1): NightVisionManager

### Community 477 - "Community 477"
Cohesion: 0.50
Nodes (1): DeliveryResult

### Community 478 - "Community 478"
Cohesion: 0.67
Nodes (1): StoreCommandManager

### Community 479 - "Community 479"
Cohesion: 0.50
Nodes (3): TeamSnapshot, MemberStats, TeamRole

### Community 480 - "Community 480"
Cohesion: 0.50
Nodes (2): TpaRequest, Type

### Community 481 - "Community 481"
Cohesion: 0.67
Nodes (1): CacheManager

### Community 482 - "Community 482"
Cohesion: 0.50
Nodes (2): DetectionHit, DetectionResult

### Community 483 - "Community 483"
Cohesion: 0.50
Nodes (1): InventoryUpdateTaskManager

### Community 484 - "Community 484"
Cohesion: 1.00
Nodes (1): TitleAPI

### Community 485 - "Community 485"
Cohesion: 0.83
Nodes (1): TrimEditorGui

### Community 486 - "Community 486"
Cohesion: 0.50
Nodes (1): Items

### Community 487 - "Community 487"
Cohesion: 0.50
Nodes (1): LoggerUtil

### Community 488 - "Community 488"
Cohesion: 0.50
Nodes (1): PlayerUtil

### Community 489 - "Community 489"
Cohesion: 0.83
Nodes (1): RedirectUtil

### Community 490 - "Community 490"
Cohesion: 0.67
Nodes (1): FloodgateUtil

### Community 491 - "Community 491"
Cohesion: 0.50
Nodes (1): PKBaseError

### Community 492 - "Community 492"
Cohesion: 0.67
Nodes (1): Action

### Community 495 - "Community 495"
Cohesion: 0.67
Nodes (1): ConfigKeys

### Community 499 - "Community 499"
Cohesion: 0.67
Nodes (1): AdventureCommand

### Community 500 - "Community 500"
Cohesion: 0.67
Nodes (1): CreativeCommand

### Community 501 - "Community 501"
Cohesion: 0.67
Nodes (1): SpectatorCommand

### Community 502 - "Community 502"
Cohesion: 0.67
Nodes (1): SurvivalCommand

### Community 503 - "Community 503"
Cohesion: 1.00
Nodes (1): PAPIHook

### Community 504 - "Community 504"
Cohesion: 0.67
Nodes (1): LoginCommand

### Community 505 - "Community 505"
Cohesion: 0.67
Nodes (1): RegisterCommand

### Community 506 - "Community 506"
Cohesion: 0.67
Nodes (1): GenericCallback

### Community 507 - "Community 507"
Cohesion: 0.67
Nodes (1): SimpleCallback

### Community 509 - "Community 509"
Cohesion: 1.00
Nodes (1): SettingsListener

### Community 510 - "Community 510"
Cohesion: 0.67
Nodes (1): LandsHelper

### Community 512 - "Community 512"
Cohesion: 0.67
Nodes (1): ArenaConfirmationPacket

### Community 513 - "Community 513"
Cohesion: 0.67
Nodes (1): MatchRequestPacket

### Community 514 - "Community 514"
Cohesion: 0.67
Nodes (1): MatchResultPacket

### Community 515 - "Community 515"
Cohesion: 0.67
Nodes (1): Pattern

### Community 516 - "Community 516"
Cohesion: 0.67
Nodes (1): MapPalette

### Community 517 - "Community 517"
Cohesion: 0.67
Nodes (1): JoinGameCompatibilityTest

### Community 518 - "Community 518"
Cohesion: 0.67
Nodes (1): TaskHandle

### Community 519 - "Community 519"
Cohesion: 1.00
Nodes (1): ArenaAdminGui

### Community 520 - "Community 520"
Cohesion: 1.00
Nodes (1): SettingsGui

### Community 521 - "Community 521"
Cohesion: 0.67
Nodes (1): Chat

### Community 522 - "Community 522"
Cohesion: 0.67
Nodes (1): Base64Util

### Community 523 - "Community 523"
Cohesion: 0.67
Nodes (1): BCTask

### Community 524 - "Community 524"
Cohesion: 0.67
Nodes (1): CommandUtil

### Community 525 - "Community 525"
Cohesion: 0.67
Nodes (1): TimeUtil

### Community 534 - "Community 534"
Cohesion: 1.00
Nodes (1): Constructor

## Knowledge Gaps
- **24 isolated node(s):** `mcp-remote`, `uvx`, `serena-mcp-server`, `@upstash/context7-mcp`, `CONTEXT7_API_KEY` (+19 more)
  These have ≤1 connection - possible missing edges or undocumented components.
- **Thin community `Community 9`** (1 nodes): `PlayerProfile`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 11`** (1 nodes): `Team`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 19`** (1 nodes): `TeamManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 21`** (1 nodes): `ProtocolAdapter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 22`** (1 nodes): `DebugLogger`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 23`** (1 nodes): `TeamCommands`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 25`** (1 nodes): `AbstractProtocolAdapter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 27`** (1 nodes): `GuiManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 31`** (2 nodes): `ConfigManager`, `TeamLevel`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 34`** (1 nodes): `Kit`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 35`** (1 nodes): `BMCCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 40`** (1 nodes): `DatabaseManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 44`** (1 nodes): `PerkCommands`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 46`** (1 nodes): `RedisManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 50`** (1 nodes): `ArenaMeta`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 53`** (1 nodes): `Modern1212ProtocolAdapter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 54`** (1 nodes): `AuthCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 55`** (1 nodes): `StaffCommands`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 56`** (1 nodes): `SocialConfig`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 57`** (1 nodes): `WorldProtect`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 60`** (1 nodes): `CombatManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 61`** (1 nodes): `PinataConfigManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 66`** (1 nodes): `ItemUtils`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 69`** (1 nodes): `MilestoneTier`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 70`** (1 nodes): `Modern26xProtocolAdapter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 72`** (2 nodes): `AntiExploitListener`, `messaging`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 73`** (2 nodes): `RedisManager`, `RedisMessageListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 75`** (1 nodes): `SocialApiClient`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 79`** (1 nodes): `ArenaCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 80`** (1 nodes): `Zone`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 81`** (1 nodes): `Modern12111ProtocolAdapter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 85`** (1 nodes): `EmbeddedAuthPacketCodec`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 87`** (1 nodes): `VaultEconomyProvider`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 88`** (1 nodes): `HotbarItem`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 91`** (2 nodes): `BackendMessageSender`, `MessageSender`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 92`** (1 nodes): `Config1202ProtocolAdapter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 93`** (1 nodes): `Config1205ProtocolAdapter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 98`** (1 nodes): `PreConfigProtocolAdapter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 101`** (1 nodes): `CombatListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 102`** (1 nodes): `PlayerDataManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 104`** (1 nodes): `ItemStackBuilder`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 105`** (2 nodes): `BlockFace`, `ToolAbilityListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 106`** (1 nodes): `CoinShopCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 107`** (1 nodes): `BattleKitCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 108`** (2 nodes): `ECDHKeyManager`, `MessageRouter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 109`** (1 nodes): `CommandJob`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 110`** (2 nodes): `LandsIntegrationHandler`, `LandsIntegrationManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 112`** (1 nodes): `MessageManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 113`** (1 nodes): `MiniMessageUtil`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 114`** (1 nodes): `Settings`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 115`** (2 nodes): `InventoryRequirementsManager`, `InventoryManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 116`** (1 nodes): `CustomItemService`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 117`** (1 nodes): `OrderManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 118`** (1 nodes): `PlayerData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 119`** (1 nodes): `MainCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 122`** (2 nodes): `KitSyncManager`, `KitScanner`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 125`** (1 nodes): `WorldManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 126`** (1 nodes): `MessagesManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 127`** (2 nodes): `AbstractProtocolAdapter`, `LegacyProtocolAdapter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 130`** (1 nodes): `BountyCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 133`** (1 nodes): `CosmeticManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 135`** (1 nodes): `HunterStats`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 136`** (1 nodes): `ClassicProtocolAdapter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 139`** (2 nodes): `CoinFlipStatus`, `CoinFlip`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 140`** (1 nodes): `MainConfigManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 141`** (2 nodes): `KitManager`, `ServerKitData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 142`** (2 nodes): `GlowManager`, `Scoreboard`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 143`** (2 nodes): `ModerationManager`, `SpamEntry`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 148`** (1 nodes): `EconomyCommands`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 151`** (1 nodes): `PacketWriter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 152`** (1 nodes): `InvSeeMenu`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 153`** (1 nodes): `RedisManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 154`** (1 nodes): `SocialManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 155`** (1 nodes): `Bounty`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 156`** (1 nodes): `StoreModule`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 157`** (2 nodes): `SchedulerUtil`, `TeamHomeTask`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 159`** (1 nodes): `ItemKitInventory`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 160`** (1 nodes): `LangManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 161`** (1 nodes): `NickManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 162`** (2 nodes): `TpaManager`, `TpaRequest`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 163`** (1 nodes): `KitsManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 165`** (1 nodes): `TeamLevel`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 168`** (1 nodes): `KitItemPotionData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 170`** (1 nodes): `GodManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 171`** (2 nodes): `HomesManager`, `PublicHome`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 172`** (1 nodes): `LobbyHotbarManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 174`** (1 nodes): `BMCVCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 175`** (1 nodes): `FriendCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 176`** (2 nodes): `WorldCommands`, `WorldManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 178`** (1 nodes): `NewOrderMenu`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 179`** (1 nodes): `ApiClient`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 180`** (2 nodes): `KitIntegrationManager`, `KitResult`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 181`** (1 nodes): `KitInventory`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 182`** (1 nodes): `ProfileManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 183`** (1 nodes): `ZoneManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 184`** (1 nodes): `MessageSender`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 185`** (1 nodes): `BlackMarketItem`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 186`** (1 nodes): `KitRequirements`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 187`** (1 nodes): `BharatMCBanner`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 188`** (1 nodes): `MiniMessageUtils`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 192`** (2 nodes): `PartyCommand`, `PendingChallenge`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 193`** (1 nodes): `PacketReader`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 194`** (2 nodes): `FastBoard`, `ScoreboardManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 195`** (1 nodes): `OrdersMenu`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 196`** (1 nodes): `AbstractInventory`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 197`** (1 nodes): `InventoryPlayer`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 198`** (1 nodes): `KitItemBookData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 199`** (1 nodes): `KitItemCustomModelComponentData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 200`** (1 nodes): `LobbyListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 201`** (2 nodes): `TierProgress`, `TierState`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 202`** (1 nodes): `ShardsManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 203`** (1 nodes): `WarpsManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 204`** (1 nodes): `KitAction`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 205`** (1 nodes): `Module`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 206`** (1 nodes): `PluginStatus`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 207`** (1 nodes): `BharatLoginProvider`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 210`** (1 nodes): `CoinFlipCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 211`** (1 nodes): `TpaCommands`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 212`** (2 nodes): `MySQLConnection`, `HikariConnection`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 213`** (2 nodes): `InventoryEditActionsManager`, `InventoryEditActionsEditManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 215`** (1 nodes): `MyOrdersMenu`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 216`** (1 nodes): `RtpGui`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 217`** (2 nodes): `PAPIExpansion`, `Relational`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 218`** (1 nodes): `GiveKitInstructions`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 219`** (1 nodes): `PlayerKitsMessageResult`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 220`** (1 nodes): `JailListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 221`** (1 nodes): `PlayerConnectionListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 222`** (1 nodes): `AFKManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 223`** (1 nodes): `StaffManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 224`** (1 nodes): `QueuedPlayer`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 225`** (1 nodes): `MessageManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 226`** (1 nodes): `Contract`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 227`** (1 nodes): `PlayerDataKit`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 228`** (1 nodes): `RankingManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 229`** (1 nodes): `ExternalLimboRoutingTest`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 230`** (2 nodes): `TickListener`, `TickManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 231`** (1 nodes): `NMSManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 232`** (1 nodes): `VoteModule`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 233`** (2 nodes): `BountyEntry`, `BountyManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 234`** (1 nodes): `AdminCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 235`** (1 nodes): `BharatCoreCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 236`** (1 nodes): `BroadcastCommands`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 237`** (1 nodes): `DuelCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 238`** (1 nodes): `FlyCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 239`** (2 nodes): `Comparable`, `Version`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 240`** (1 nodes): `ServiceLocator`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 241`** (1 nodes): `InventoryEditActionsEditManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 242`** (2 nodes): `Exception`, `ApiException`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 243`** (1 nodes): `PAPIServerExpansion`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 244`** (1 nodes): `KitItemFireworkData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 245`** (1 nodes): `KitItemSkullData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 246`** (1 nodes): `FreezeListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 247`** (1 nodes): `JoinLeaveListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 248`** (1 nodes): `CacheManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 249`** (1 nodes): `FreezeManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 250`** (2 nodes): `GUIManager`, `NewOrderMenu`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 251`** (1 nodes): `CommonConfig`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 252`** (1 nodes): `BharatNode`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 253`** (2 nodes): `Party`, `PartyManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 254`** (1 nodes): `MalwareScannerManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 255`** (1 nodes): `ExpirationTracker`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 256`** (1 nodes): `ActionUtils`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 257`** (2 nodes): `BossBar`, `TrackingService`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 258`** (1 nodes): `CoinShopManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 259`** (1 nodes): `IridiumColorAPI`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 260`** (1 nodes): `MailCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 261`** (1 nodes): `ReportCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 262`** (2 nodes): `ComprehensivePlaceholderExpansion`, `LegacyPlaceholderExpansion`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 263`** (1 nodes): `DataFolderConfigManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 264`** (1 nodes): `InventoryConfigManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 265`** (2 nodes): `DuelRequest`, `DuelRequestManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 266`** (2 nodes): `HomesMenu`, `HomeSlot`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 267`** (1 nodes): `SettingsMenu`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 268`** (1 nodes): `PlayerHider`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 269`** (1 nodes): `BMCCoinApiClient`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 270`** (2 nodes): `LeaderboardEntry`, `BharatPVPExpansion`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 271`** (1 nodes): `GuiListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 272`** (1 nodes): `ChatListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 273`** (1 nodes): `BlackMarketManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 274`** (1 nodes): `ChatColorManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 275`** (2 nodes): `ReportManager`, `ReportData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 276`** (1 nodes): `MatchmakingManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 278`** (1 nodes): `DailyMission`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 279`** (1 nodes): `DatabaseRepository`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 280`** (1 nodes): `Scheduler`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 281`** (1 nodes): `DialogManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 282`** (1 nodes): `InventoryItem`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 283`** (1 nodes): `ItemBuilder`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 284`** (2 nodes): `ActivePrompt`, `ChatPromptManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 285`** (1 nodes): `ExpansionPlayerKits`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 287`** (1 nodes): `CustomCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 288`** (1 nodes): `FilterCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 289`** (1 nodes): `HomesCommands`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 290`** (1 nodes): `JailCommands`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 291`** (1 nodes): `MessageCommands`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 292`** (1 nodes): `PoliceCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 293`** (2 nodes): `ConcurrentLinkedQueue`, `ServerAnalyticsTask`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 295`** (2 nodes): `CooldownManager`, `Table`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 296`** (1 nodes): `InventoryEditKitItemsManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 298`** (1 nodes): `InsufficientBalanceException`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 299`** (1 nodes): `FFAManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 300`** (1 nodes): `ChatColorMenu`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 301`** (1 nodes): `ConfirmCancelMenu`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 302`** (1 nodes): `ConfirmDeliverMenu`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 303`** (1 nodes): `EnderSeeMenu`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 304`** (1 nodes): `GlowMenu`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 305`** (1 nodes): `NameColorMenu`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 306`** (1 nodes): `PerksMenu`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 307`** (1 nodes): `TagsMenu`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 308`** (1 nodes): `WarpsMenu`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 309`** (1 nodes): `BMCPlaceholderExpansion`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 310`** (1 nodes): `PAPIShortExpansion`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 311`** (1 nodes): `PlayerKits2Hook`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 312`** (1 nodes): `KitItemBannerData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 313`** (1 nodes): `KitItemTrimData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 314`** (1 nodes): `MenuListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 315`** (1 nodes): `PlayerListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 316`** (1 nodes): `FirManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 317`** (1 nodes): `PoliceManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 318`** (2 nodes): `ShardShopManager`, `ShopItem`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 319`** (1 nodes): `ConfigManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 320`** (1 nodes): `KitItemManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 321`** (1 nodes): `RematchManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 322`** (2 nodes): `Mail`, `Timestamp`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 323`** (2 nodes): `PlaceholderCache`, `PlaceholderUtil`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 324`** (1 nodes): `SocialStreamConsumer`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 325`** (1 nodes): `ReflectionUtils`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 326`** (1 nodes): `StoreMessageManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 327`** (1 nodes): `AuthDebug`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 328`** (1 nodes): `BharatRTPExtension`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 329`** (1 nodes): `OtherUtils`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 330`** (1 nodes): `TransactionResult`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 331`** (1 nodes): `CombatTagManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 333`** (1 nodes): `MessagesConfigManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 334`** (1 nodes): `InventoryEditDisplayManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 335`** (1 nodes): `InventoryEditRequirementsManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 337`** (2 nodes): `BountyMenuHolder`, `MenuType`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 338`** (1 nodes): `ConfirmPurchaseMenu`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 339`** (1 nodes): `IgnoreListMenu`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 340`** (1 nodes): `PlaytimeMenu`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 341`** (1 nodes): `TpaAcceptMenu`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 342`** (1 nodes): `TpaMenu`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 343`** (1 nodes): `ExcellentCratesHook`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 344`** (1 nodes): `PAPIShardsExpansion`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 345`** (1 nodes): `ConnectionPoolManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 346`** (1 nodes): `PlaceholderHook`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 347`** (1 nodes): `KitPosition`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 348`** (1 nodes): `KitVariable`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 349`** (1 nodes): `UpdateCheckerResult`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 350`** (1 nodes): `FFAListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 351`** (1 nodes): `GuiListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 352`** (1 nodes): `InventoryListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 353`** (1 nodes): `PlayerTrackingListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 354`** (1 nodes): `ProtectionListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 355`** (1 nodes): `TeleportListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 356`** (1 nodes): `VoidListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 357`** (1 nodes): `CommandGuardManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 358`** (1 nodes): `PerkCooldownManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 359`** (1 nodes): `TeleportManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 360`** (1 nodes): `WandManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 361`** (1 nodes): `ZonePortalManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 362`** (1 nodes): `CustomCommandMeta`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 363`** (1 nodes): `SavedLocation`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 364`** (1 nodes): `Party`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 365`** (1 nodes): `PresentationPacketBuilder`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 366`** (1 nodes): `ProtocolCompatibilityInspectionTest`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 367`** (2 nodes): `SaveTask`, `AsyncSaver`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 368`** (1 nodes): `LeaderboardManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 369`** (1 nodes): `TextUtil`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 370`** (1 nodes): `AnimationUtils`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 371`** (1 nodes): `ItemSerializer`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 372`** (1 nodes): `PlayerUtils`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 373`** (1 nodes): `BMCCoinApiClient`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 374`** (2 nodes): `ClickAction`, `InventoryItem`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 375`** (2 nodes): `CustomCommandHandler`, `CustomCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 376`** (1 nodes): `AFKZoneCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 377`** (1 nodes): `GodAdminCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 378`** (1 nodes): `ShardsCommands`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 379`** (1 nodes): `StatusCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 380`** (1 nodes): `WarpCommands`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 383`** (1 nodes): `InventoryEditPositionManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 385`** (1 nodes): `LuckPermsSecurityHook`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 386`** (1 nodes): `TwoFactorCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 387`** (1 nodes): `KitEditorManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 388`** (1 nodes): `PlayerKits2Hook`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 389`** (1 nodes): `CombatListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 390`** (1 nodes): `NameColorManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 391`** (1 nodes): `ReportData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 392`** (1 nodes): `TagsManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 393`** (1 nodes): `CooldownManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 394`** (1 nodes): `InventoryRequirementsManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 395`** (1 nodes): `MovementTracker`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 396`** (1 nodes): `GenerateAuthImages`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 397`** (1 nodes): `SocialEventEnvelope`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 398`** (1 nodes): `BukkitSchedulerImpl`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 399`** (1 nodes): `PluginScheduler`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 400`** (1 nodes): `SpectateManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 401`** (1 nodes): `PlayerDataSaveTask`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 402`** (1 nodes): `CosmeticsGui`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 403`** (1 nodes): `Cooldowns`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 404`** (1 nodes): `EnchantLoreFormatter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 405`** (1 nodes): `TimeUtil`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 407`** (1 nodes): `JSONMessage`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 408`** (1 nodes): `LocationUtil`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 409`** (1 nodes): `MessageUtil`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 410`** (1 nodes): `NativeDialog`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 411`** (1 nodes): `CommandValidator`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 412`** (1 nodes): `Version`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 413`** (1 nodes): `ActionManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 414`** (2 nodes): `ActiveMatch`, `ArenaManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 415`** (1 nodes): `PlayerKitsAPI`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 416`** (1 nodes): `DuelMatch`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 417`** (2 nodes): `ByteToMessageDecoder`, `MinecraftFrameDecoder`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 418`** (1 nodes): `BaseAuthCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 419`** (1 nodes): `ChatColorCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 420`** (1 nodes): `ChatManagementCommands`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 421`** (1 nodes): `CoreCommands`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 422`** (1 nodes): `GlowCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 423`** (1 nodes): `MailCommands`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 424`** (1 nodes): `MiscCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 425`** (1 nodes): `NameColorCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 426`** (1 nodes): `SocialCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 427`** (1 nodes): `TagsCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 428`** (1 nodes): `TeleportCommands`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 430`** (1 nodes): `DonationManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 431`** (2 nodes): `MinecraftFrameEncoder`, `MessageToByteEncoder`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 432`** (1 nodes): `GamemodeCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 433`** (1 nodes): `FreezeMenu`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 434`** (1 nodes): `BharatCoreHook`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 436`** (2 nodes): `KnockbackManager`, `KBProfile`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 437`** (1 nodes): `InventoryEditListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 438`** (1 nodes): `KillEffectListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 439`** (1 nodes): `PearlCooldownListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 440`** (1 nodes): `TeamStatsListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 441`** (1 nodes): `DailyRewardManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 442`** (1 nodes): `LangManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 443`** (1 nodes): `ThemeManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 444`** (1 nodes): `UpdateCheckerManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 446`** (1 nodes): `AsyncHelper`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 447`** (1 nodes): `ThreadManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 448`** (1 nodes): `ValidationResult`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 449`** (1 nodes): `BharatMCAPI`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 450`** (1 nodes): `CoinFlipApi`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 451`** (1 nodes): `BuildModeCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 452`** (1 nodes): `CosmeticsCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 453`** (1 nodes): `DeluxeHubCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 454`** (1 nodes): `EmojiCommands`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 455`** (1 nodes): `FFACommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 456`** (1 nodes): `HelpCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 457`** (1 nodes): `HistoryCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 458`** (1 nodes): `LobbyItemCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 459`** (1 nodes): `NickCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 460`** (1 nodes): `SpawnCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 461`** (1 nodes): `SpectateCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 463`** (1 nodes): `DonationManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 465`** (1 nodes): `TabHook`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 466`** (1 nodes): `WorldGuardHook`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 467`** (1 nodes): `GlistCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 468`** (1 nodes): `PremiumCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 469`** (1 nodes): `SupportCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 470`** (1 nodes): `LuckPermsHook`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 471`** (1 nodes): `DiagnosticDisconnectListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 472`** (1 nodes): `KitEditorListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 473`** (1 nodes): `UseResult`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 474`** (1 nodes): `AuditManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 475`** (1 nodes): `CustomCommandManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 476`** (1 nodes): `NightVisionManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 477`** (1 nodes): `DeliveryResult`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 478`** (1 nodes): `StoreCommandManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 480`** (2 nodes): `TpaRequest`, `Type`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 481`** (1 nodes): `CacheManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 482`** (2 nodes): `DetectionHit`, `DetectionResult`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 483`** (1 nodes): `InventoryUpdateTaskManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 484`** (1 nodes): `TitleAPI`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 485`** (1 nodes): `TrimEditorGui`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 486`** (1 nodes): `Items`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 487`** (1 nodes): `LoggerUtil`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 488`** (1 nodes): `PlayerUtil`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 489`** (1 nodes): `RedirectUtil`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 490`** (1 nodes): `FloodgateUtil`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 491`** (1 nodes): `PKBaseError`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 492`** (1 nodes): `Action`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 495`** (1 nodes): `ConfigKeys`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 499`** (1 nodes): `AdventureCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 500`** (1 nodes): `CreativeCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 501`** (1 nodes): `SpectatorCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 502`** (1 nodes): `SurvivalCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 503`** (1 nodes): `PAPIHook`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 504`** (1 nodes): `LoginCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 505`** (1 nodes): `RegisterCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 506`** (1 nodes): `GenericCallback`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 507`** (1 nodes): `SimpleCallback`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 509`** (1 nodes): `SettingsListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 510`** (1 nodes): `LandsHelper`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 512`** (1 nodes): `ArenaConfirmationPacket`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 513`** (1 nodes): `MatchRequestPacket`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 514`** (1 nodes): `MatchResultPacket`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 515`** (1 nodes): `Pattern`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 516`** (1 nodes): `MapPalette`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 517`** (1 nodes): `JoinGameCompatibilityTest`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 518`** (1 nodes): `TaskHandle`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 519`** (1 nodes): `ArenaAdminGui`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 520`** (1 nodes): `SettingsGui`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 521`** (1 nodes): `Chat`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 522`** (1 nodes): `Base64Util`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 523`** (1 nodes): `BCTask`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 524`** (1 nodes): `CommandUtil`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 525`** (1 nodes): `TimeUtil`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 534`** (1 nodes): `Constructor`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `ConfigManager` connect `Community 12` to `Community 2`, `Community 5`, `Community 138`, `Community 131`, `Community 149`, `Community 429`, `Community 294`, `Community 528`, `Community 529`, `Community 58`, `Community 41`, `Community 33`?**
  _High betweenness centrality (0.030) - this node is a cross-community bridge._
- **Why does `DatabaseManager` connect `Community 40` to `Community 10`, `Community 0`, `Community 16`, `Community 462`, `Community 496`, `Community 497`, `Community 530`, `Community 381`, `Community 531`, `Community 45`, `Community 58`, `Community 41`?**
  _High betweenness centrality (0.029) - this node is a cross-community bridge._
- **Why does `BharatCore` connect `Community 7` to `Community 4`, `Community 190`, `Community 526`, `Community 29`, `Community 65`, `Community 0`, `Community 33`, `Community 28`, `Community 1`, `Community 5`, `Community 58`, `Community 26`, `Community 144`, `Community 176`?**
  _High betweenness centrality (0.026) - this node is a cross-community bridge._
- **What connects `mcp-remote`, `uvx`, `serena-mcp-server` to the rest of the system?**
  _24 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Community 0` be split into smaller, more focused modules?**
  _Cohesion score 0.01810926949048496 - nodes in this community are weakly interconnected._
- **Should `Community 1` be split into smaller, more focused modules?**
  _Cohesion score 0.042586897772807754 - nodes in this community are weakly interconnected._
- **Should `Community 2` be split into smaller, more focused modules?**
  _Cohesion score 0.025870646766169153 - nodes in this community are weakly interconnected._