# Graph Report - .  (2026-11-17)

## Corpus Check
- Large corpus: 2980 files · ~3,932,234 words. Semantic extraction will be expensive (many Claude tokens). Consider running on a subfolder, or use --no-semantic to run AST-only.

## Summary
- 5059 nodes · 9130 edges · 465 communities detected
- Extraction: 100% EXTRACTED · 0% INFERRED · 0% AMBIGUOUS · INFERRED: 26 edges (avg confidence: 0.5)
- Token cost: 0 input · 0 output
- Edge kinds: method: 3171 · calls: 1832 · imports: 1054 · MODIFIES: 973 · contains: 649 · references: 546 · ON_BRANCH: 354 · PARENT_OF: 352 · rationale_for: 71 · implements: 54 · inherits: 45 · uses: 26 · requires_env: 3


## Input Scope
- Requested: auto
- Resolved: committed (source: default-auto)
- Included files: 2980 · Candidates: 27948
- Excluded: 70 untracked · 7712 ignored · 9 sensitive · 32 missing committed
- Recommendation: Use --scope all or graphify.yaml inputs.corpus for a knowledge-base folder.

## Graph Freshness
- Built from Git commit: `5595271`
- Compare this hash to `git rev-parse HEAD` before trusting freshness-sensitive graph output.
## God Nodes (most connected - your core abstractions)
1. `ConfigManager` - 116 edges
2. `DatabaseManager` - 98 edges
3. `BharatLogin` - 72 edges
4. `KitItem` - 66 edges
5. `BharatSync` - 58 edges
6. `EmbeddedAuthSession` - 56 edges
7. `GuiManager` - 54 edges
8. `DebugLogger` - 53 edges
9. `CommandJobManager` - 51 edges
10. `AbstractProtocolAdapter` - 50 edges

## Surprising Connections (you probably didn't know these)
- `The exact reproduction from issue #428.` --uses--> `DesignSystemGenerator`  [INFERRED]
  .agents/skills/ui-ux-pro-max/scripts/tests/test_design_system_mode.py → .agents/skills/ui-ux-pro-max/scripts/design_system.py
- `A light result that avoids dark mode must not also call dark "supported".` --uses--> `DesignSystemGenerator`  [INFERRED]
  .agents/skills/ui-ux-pro-max/scripts/tests/test_design_system_mode.py → .agents/skills/ui-ux-pro-max/scripts/design_system.py
- `TestBm25CoreBehavior` --uses--> `DesignSystemGenerator`  [INFERRED]
  .agents/skills/ui-ux-pro-max/scripts/tests/test_core.py → .agents/skills/ui-ux-pro-max/scripts/design_system.py
- `TestDiagnosticsContracts` --uses--> `DesignSystemGenerator`  [INFERRED]
  .agents/skills/ui-ux-pro-max/scripts/tests/test_core.py → .agents/skills/ui-ux-pro-max/scripts/design_system.py
- `TestDomainDetection` --uses--> `BM25`  [INFERRED]
  .agents/skills/ui-ux-pro-max/scripts/tests/test_core.py → .agents/skills/ui-ux-pro-max/scripts/core.py

## Communities

### Community 0 - "Community 0"
Cohesion: 0.03
Nodes (140): BharatMC, 001b661 chore: update root repository with uncapped creator commission specs and submodule, 01912da Update bmc submodule: Generate Redeem Code title, 0907cde chore: update bmc submodule for 3-tier social notification system, 0bd9921 Fix RoleManagementPage UI sizing and performance lag, 0cf9f08 Update bmc submodule: unlinked topup orders on purchase, 0d9e022 fix(payment-status): update bmc submodule with polling and aligned failure state, 0e32948 revert: remove SchedulerUtil BCTask shim (not needed) (+132 more)

### Community 1 - "Community 1"
Cohesion: 0.03
Nodes (19): encoded, BukkitTask, 756b8cd docs: add comprehensive documentation, architecture specs, and commands, e77f6ba Permanent backup of BharatMC V5.0, ConfigKeys, EncryptedMessage, Gson, EnhancedApiClient (+11 more)

### Community 2 - "Community 2"
Cohesion: 0.05
Nodes (3): DatabaseManager, HikariConnection, HikariDataSource

### Community 3 - "Community 3"
Cohesion: 0.05
Nodes (48): BaseAuthCommand, BharatLogin, 101d30f Optimize reflection, fix concurrency starvation, and recursive CTE limits in bharatmc-login, 17b125f feat: timezone from config, 5s heartbeat, session DB persistence, per-player debug logs, 2a33a33 feat: redesign status monitor and implement exact command tracking, 2be366c feat(login): handle force_logout event and disconnect user immediately, 356cf71 Add purple ANSI colors to debug logs and debug box, 404265d feat(diagnostics): add DiagnosticDisconnectListener and activate Phase 24 (+40 more)

### Community 4 - "Community 4"
Cohesion: 0.04
Nodes (19): BharatMCSocial, DndCommand, EmoteCommand, IgnoreCommand, IgnoreListCommand, LastSeenCommand, MsgCommand, ProfileCommand (+11 more)

### Community 5 - "Community 5"
Cohesion: 0.09
Nodes (29): ActionBarAPI, PlayerKitsAPI, bukkit, Color, EquipmentSlot, KitScanner, Inventory, InventoryItem (+21 more)

### Community 6 - "Community 6"
Cohesion: 0.08
Nodes (13): AntiVpnManager, AuthCommand, AuthPresentationManager, ClusterCoordinator, ConnectionContext, DiagnosticDisconnectListener, HeartbeatState, BharatLogin (+5 more)

### Community 7 - "Community 7"
Cohesion: 0.03
Nodes (6): ConfigManager, ConfigHandler, ConfigMigrator, ConfigType, ServerDetector, Settings

### Community 8 - "Community 8"
Cohesion: 0.10
Nodes (30): BufferedImage, ByteBuf, 41123c8 fix(embedded): fix LoginStart buffer offset and write via full channel pipeline, 44ad086 fix(core): remove terrain wait freeze, remove 250ms position spam, remove ping delays, and fallback to cracked on mojang failure, 44f2d67 fix(login): resolve auth-limbo fail closed disconnection and add cloud CI/CD workflow, 5b9f34e Fix ItemFrame entity IDs, metadata field indices, and Slot serialization for versions below 1.21.10, 67962b1 clean: completely purge presentation, require-ping, and heavy password dictionaries, 81a9df8 clean: remove bloated 1.13 check, forbidden passwords, extra commands and presentation overhead (+22 more)

### Community 9 - "Community 9"
Cohesion: 0.07
Nodes (3): CachedData, ComprehensivePlaceholderExpansion, PlaceholderManager

### Community 10 - "Community 10"
Cohesion: 0.07
Nodes (10): parse(), RedisManager, serialize(), GenericObjectPool, LinkCodeResult, SocialRedisManager, RedisClient, RedisConnectionPool (+2 more)

### Community 11 - "Community 11"
Cohesion: 0.06
Nodes (15): CustomChart, AdvancedBarChart, AdvancedPie, CustomChart, DrilldownPie, JsonObject, JsonObjectBuilder, Metrics (+7 more)

### Community 12 - "Community 12"
Cohesion: 0.06
Nodes (8): DatabaseRepository, FailedAttempt, JoinState, SecureRandom, FailedAttempt, SecurityManager, CoinFlipManager, JoinResult

### Community 13 - "Community 13"
Cohesion: 0.08
Nodes (4): CommandValidator, CommandJobManager, OfflinePlayerJob, OfflinePlayerJob

### Community 14 - "Community 14"
Cohesion: 0.06
Nodes (21): ApiException, BharatKeyall, BharatSync, BMCCoinApiClient, CommandExecutor, CommandJob, StaffProofCommand, VoteCommand (+13 more)

### Community 15 - "Community 15"
Cohesion: 0.07
Nodes (4): AuthState, ChannelInboundHandlerAdapter, EmbeddedAuthSession, State

### Community 16 - "Community 16"
Cohesion: 0.04
Nodes (1): ProtocolAdapter

### Community 17 - "Community 17"
Cohesion: 0.08
Nodes (1): DebugLogger

### Community 18 - "Community 18"
Cohesion: 0.11
Nodes (1): GuiManager

### Community 19 - "Community 19"
Cohesion: 0.06
Nodes (1): AbstractProtocolAdapter

### Community 20 - "Community 20"
Cohesion: 0.09
Nodes (17): BmcBountyPlugin, BMCCoinFlip, Bounty, CoinFlip, CoinFlipPlugin, 166e706 Fix missing listener block for VOTE_STATUS_RESPONSE in RedisSyncManager, 85d4ed9 Add Data Import/Export feature, ConfigurationSection (+9 more)

### Community 21 - "Community 21"
Cohesion: 0.06
Nodes (13): BukkitRunnable, CommonConfig, MainConfigManager, DeluxeHubPlugin, FileConfiguration, KitItemSkullData, PlayerData, PlayerDataKit (+5 more)

### Community 22 - "Community 22"
Cohesion: 0.07
Nodes (4): BackendMessageSender, VelocityMessageSender, MessageSender, MinecraftChannelIdentifier

### Community 23 - "Community 23"
Cohesion: 0.10
Nodes (41): _catalog_date(), _check_app_interface_contract(), _check_catalog_contract(), _check_catalog_summary(), _check_chart_contract(), _check_color_contract(), _check_core_data_contract(), _check_file() (+33 more)

### Community 24 - "Community 24"
Cohesion: 0.05
Nodes (21): p, { PrismaClient }, 13fe33d chore: update bharatmc-docs and submodule pointers, fs, path, { NodeSSH }, path, { NodeSSH } (+13 more)

### Community 25 - "Community 25"
Cohesion: 0.07
Nodes (40): ansi_ljust(), _button_outline_text_color(), _contrast_ratio(), _derive_dark_palette(), _detect_page_type(), format_ascii_box(), format_markdown(), format_master_md() (+32 more)

### Community 26 - "Community 26"
Cohesion: 0.07
Nodes (1): Kit

### Community 27 - "Community 27"
Cohesion: 0.06
Nodes (7): BharatCoreHook, BroadcastManager, ExcellentCratesHook, FoliaLib, KitSyncManager, PinataManager, BharatSync

### Community 28 - "Community 28"
Cohesion: 0.11
Nodes (1): BMCCommand

### Community 29 - "Community 29"
Cohesion: 0.05
Nodes (7): KitItem, KitItemBannerData, KitItemBookData, KitItemCustomModelComponentData, KitItemFireworkData, KitItemPotionData, KitItemTrimData

### Community 30 - "Community 30"
Cohesion: 0.08
Nodes (11): PlayerKits2, ConfigsManager, DependencyManager, InventoryUpdateTaskManager, KitsManager, MigrationManager, MySQLConnection, NMSManager (+3 more)

### Community 31 - "Community 31"
Cohesion: 0.10
Nodes (7): read_rows(), split_values(), style_identities(), TestGeneratedCatalogContract, TestLandingAndStackContract, TestReasoningContract, TestStyleIdentityContract

### Community 32 - "Community 32"
Cohesion: 0.08
Nodes (12): BaseComponent, BCTask, BharatCore, ChatColor, ReportCommand, 67bc0ce feat: implement force_execute flag to bypass offline player and server checks for manual execution, DecimalFormat, ExcellentCratesHook (+4 more)

### Community 33 - "Community 33"
Cohesion: 0.11
Nodes (7): InventoryEditActionsEditManager, InventoryEditManager, InventoryEditActionsManager, InventoryEditDisplayManager, InventoryEditKitItemsManager, InventoryEditPositionManager, InventoryEditRequirementsManager

### Community 34 - "Community 34"
Cohesion: 0.14
Nodes (1): AuthCommand

### Community 35 - "Community 35"
Cohesion: 0.09
Nodes (12): ECDHKeyManager, FriendManager, IgnoreManager, LangManager, MailManager, MessageRouter, PlayerCacheManager, BharatMCSocial (+4 more)

### Community 36 - "Community 36"
Cohesion: 0.08
Nodes (9): VerifyManager, PKBaseError, PKInvalidItem, PKInventoryDefaultNotExistsError, PKInventoryInvalidKitError, PKInventoryInvalidSlotError, PKInventoryNotExistsError, PKKitActionError (+1 more)

### Community 37 - "Community 37"
Cohesion: 0.07
Nodes (1): Modern1212ProtocolAdapter

### Community 38 - "Community 38"
Cohesion: 0.07
Nodes (1): SocialConfig

### Community 39 - "Community 39"
Cohesion: 0.13
Nodes (6): ChannelInitializer, EmbeddedAuthChannelInitializer, EmbeddedAuthCoordinator, EmbeddedAuthServer, EmbeddedAuthSession, PlayerLifecycleState

### Community 40 - "Community 40"
Cohesion: 0.15
Nodes (1): PinataConfigManager

### Community 41 - "Community 41"
Cohesion: 0.14
Nodes (28): _contains_phrase(), detect_domain(), _exact_match_diagnostic(), _exact_stack_identifier(), _legacy_successor_guidance(), _load_rows_or_empty(), _normalize(), _project_row() (+20 more)

### Community 42 - "Community 42"
Cohesion: 0.09
Nodes (27): context7, docker, filesystem, github, memory-bank, playwright, postgres, puppeteer (+19 more)

### Community 43 - "Community 43"
Cohesion: 0.14
Nodes (1): SocialApiClient

### Community 44 - "Community 44"
Cohesion: 0.09
Nodes (7): BharatRTP, Listener, PlayerListener, DonationWebhookListener, InventoryEditListener, OtherListener, PlayerListener

### Community 45 - "Community 45"
Cohesion: 0.17
Nodes (25): args, collectBlockstateModels(), collectCustomModelDataSelectCases(), collectItemDefinitionModels(), collectModelTextureEntries(), collectNestedFeatureRefs(), collectRecursiveProperty(), collectSoundEntries() (+17 more)

### Community 46 - "Community 46"
Cohesion: 0.10
Nodes (7): BharatMCVoteVelocity, VoteForwardConfig, VoteForwardConfig, VotePartyCache, VoteRedisManager, VoteReminderManager, WebSocketClient

### Community 47 - "Community 47"
Cohesion: 0.08
Nodes (1): Settings

### Community 48 - "Community 48"
Cohesion: 0.11
Nodes (1): Modern26xProtocolAdapter

### Community 49 - "Community 49"
Cohesion: 0.09
Nodes (1): ItemUtils

### Community 50 - "Community 50"
Cohesion: 0.08
Nodes (26): 0454170 chore(submodule): update Bharat-core submodule pointer, 0b67c5a chore(submodule): update bmc pointer with 27-slot full chest GUI, 0d280e4 chore(submodule): bump Bharat-core with interactive /showitem, /showinv, /showender chat system, 0ec74bf chore(submodule): update bmc pointer with ultra-fast OG generator, 322bc43 chore(graph): update engram for instant TicketWebBridge startup, 371ca47 chore(submodule): update bmc pointer with topup.png endpoint, 40efca3 chore(graph): update engram & bmc submodule for phase 2 real-time ticketing UX, 4a2c580 chore(submodule): update bmc pointer with universal dynamic og engine (+18 more)

### Community 51 - "Community 51"
Cohesion: 0.12
Nodes (1): BountyService

### Community 52 - "Community 52"
Cohesion: 0.10
Nodes (6): ApiClient, ChannelIdentifier, DebugLogger, RedisSyncManager, ServiceLocator, BharatSyncVelocity

### Community 53 - "Community 53"
Cohesion: 0.08
Nodes (1): Modern12111ProtocolAdapter

### Community 54 - "Community 54"
Cohesion: 0.12
Nodes (13): DesignSystemGenerator, _filter_anti_patterns_for_mode(), Drop "avoid dark mode" advice once dark mode is the resolved answer., Generates design system recommendations from aggregated searches., Load reasoning rules from CSV., Execute searches across multiple domains., Find matching reasoning rule for a category., Apply reasoning rules to search results. (+5 more)

### Community 55 - "Community 55"
Cohesion: 0.14
Nodes (3): Argon2, ThreadPoolExecutor, AuthUtils

### Community 56 - "Community 56"
Cohesion: 0.08
Nodes (24): 06ab01c chore(submodule): bump bmc submodule to include heap limit build fix, 0a3c249 chore: update bmc submodule for store order automated fulfillment steps, 184eb02 docs(rules): enforce continuous remote git sync after every task and deploy, 1f06dea fix: update bmc submodule pointer for real ign and .net store domain, 1f8650a chore(submodule): bump bmc submodule to include device-encrypted order receipt page and checkout fixes, 200286a chore(submodule): update bmc pointer to 4c22eedd (separate game & web activity tabs), 20cb3a4 chore: update bmc submodule for purchase history order details and receipt, 511406b fix: topup order initiation response and PayU auto-dispatch (+16 more)

### Community 57 - "Community 57"
Cohesion: 0.16
Nodes (1): EmbeddedAuthPacketCodec

### Community 58 - "Community 58"
Cohesion: 0.13
Nodes (4): ErrorHandler, ErrorStats, getDescription(), ErrorStats

### Community 60 - "Community 60"
Cohesion: 0.08
Nodes (1): Config1202ProtocolAdapter

### Community 61 - "Community 61"
Cohesion: 0.08
Nodes (1): Config1205ProtocolAdapter

### Community 62 - "Community 62"
Cohesion: 0.10
Nodes (7): BM25, BM25 ranking algorithm for text search, TestBm25CoreBehavior, TestDiagnosticsContracts, TestPersistence, TestReasoningMatch, TestTokenizer

### Community 63 - "Community 63"
Cohesion: 0.11
Nodes (1): PreConfigProtocolAdapter

### Community 64 - "Community 64"
Cohesion: 0.09
Nodes (5): The exact reproduction from issue #428., TestAntiPatternGating, TestEndToEndCoherence, TestLuminance, TestModeResolution

### Community 65 - "Community 65"
Cohesion: 0.12
Nodes (5): BharatSyncVelocity, BMCVelocityCommand, ConnectionPoolManager, ApiClient, SecurityManager

### Community 66 - "Community 66"
Cohesion: 0.11
Nodes (7): Cache, JsonArray, FriendManager, IgnoreManager, MailManager, SocialApiClient, RateLimiter

### Community 67 - "Community 67"
Cohesion: 0.09
Nodes (20): 0656f0a chore(submodule): update bmc pointer with og whitelist fix, 109e09f chore(submodule): bump bmc pointer to ac6efadc (Minecraft chest GUI), 29a7478 chore(submodule): bump Bharat-core with /dailyrewards command alias, 3165132 chore(submodule): bump bmc pointer to 529eddea, 7464fb0 chore(submodule): bump Bharat-core with Location import fix, 771d2cf chore(submodule): bump Bharat-core with H2 SQL syntax fix for getUUIDFromName, 86ea2ca chore(submodule): bump bmc pointer to 80e7c59f and update Caddyfile, 87af702 chore(submodule): bump bmc submodule to c5ec6b33 (global quick chat) (+12 more)

### Community 68 - "Community 68"
Cohesion: 0.16
Nodes (1): PlayerDataManager

### Community 69 - "Community 69"
Cohesion: 0.13
Nodes (4): AntiVpnManager, CidrRange, CidrRange, InetAddress

### Community 70 - "Community 70"
Cohesion: 0.11
Nodes (3): BharatLoginAPI, BharatLoginProviderImpl, BharatLoginProvider

### Community 71 - "Community 71"
Cohesion: 0.15
Nodes (1): PluginConfig

### Community 72 - "Community 72"
Cohesion: 0.10
Nodes (1): CommandJob

### Community 73 - "Community 73"
Cohesion: 0.16
Nodes (4): Llama, PinataManager, PinataConfigManager, ReentrantLock

### Community 74 - "Community 74"
Cohesion: 0.28
Nodes (1): MessageManager

### Community 75 - "Community 75"
Cohesion: 0.18
Nodes (1): MiniMessageUtil

### Community 76 - "Community 76"
Cohesion: 0.15
Nodes (7): BmcBountyPlugin, BountyService, ConfigManager, ContractService, DatabaseManager, EconomyManager, TrackingService

### Community 77 - "Community 77"
Cohesion: 0.22
Nodes (2): BountyCommand, Cooldowns

### Community 78 - "Community 78"
Cohesion: 0.10
Nodes (16): 0eec5ba chore: update bmc submodule (lightweight forum pages), 0f3e0d7 chore: update bmc submodule with wallet history credit/debit sign fix, 139eb4e fix(voteparty): update submodules for unified vote party handling, 210c25a ci: pre-install in-house bharatmc-login dependency into local maven repo before building BharatMCSocial, 4fbd2f4 refactor(antiexploit): update Bharat-core submodule pointer, 570be60 chore: update bmc submodule with LuckPerms forum ranks and sync graphify, 6041193 fix(build): run entire pipeline on Java 25 required by velocityctd 4.1.2 snapshots, 6b66196 chore(submodules): update Bharat-core submodule pointer to b6a6646 (+8 more)

### Community 79 - "Community 79"
Cohesion: 0.10
Nodes (20): 1262510 chore(submodules): update Bharat-core submodule pointer to 39aab5e, 1dccd5f chore(submodule): update bmc pointer to 2353d4d4 and add performance engineering skill, 464c847 feat: integrate blinkit-grade sales analytics dashboard into BharatMC, 4a083ee chore(submodules): update Bharat-core submodule pointer to d1521f5, 5661f82 chore(submodule): update bmc pointer to 4e53f1e3, 5c8c813 fix: resolve lower-resolution horizontal scrolling and mobile toast overflow, 8489201 fix(notifications): update bmc submodule with streamlined notifications UI and 30-day retention, 90ed06e feat(notifications): update bmc submodule with notification redesign and smart navigation (+12 more)

### Community 80 - "Community 80"
Cohesion: 0.15
Nodes (2): InventoryRequirementsManager, InventoryManager

### Community 81 - "Community 81"
Cohesion: 0.11
Nodes (6): content, fs, 9265454 feat(store): debounce reward reminders, add interactive cross-server card, and live waiting badge, { NodeSSH }, { NodeSSH }, { NodeSSH }

### Community 82 - "Community 82"
Cohesion: 0.19
Nodes (1): MainCommand

### Community 83 - "Community 83"
Cohesion: 0.17
Nodes (4): BroadcastManager, CachedEvent, MiniMessage, WrappedTask

### Community 84 - "Community 84"
Cohesion: 0.13
Nodes (6): Channel, EmbeddedAuthServer, EmbeddedAuthCoordinator, EventLoopGroup, ProxyServer, ServerInfo

### Community 85 - "Community 85"
Cohesion: 0.13
Nodes (3): KitsConfigManager, PlayersConfigManager, DataFolderConfigManager

### Community 86 - "Community 86"
Cohesion: 0.17
Nodes (2): KitSyncManager, KitScanner

### Community 87 - "Community 87"
Cohesion: 0.20
Nodes (1): MessageRouter

### Community 88 - "Community 88"
Cohesion: 0.11
Nodes (1): MessagesManager

### Community 89 - "Community 89"
Cohesion: 0.15
Nodes (1): PlayerData

### Community 90 - "Community 90"
Cohesion: 0.11
Nodes (2): AbstractProtocolAdapter, LegacyProtocolAdapter

### Community 91 - "Community 91"
Cohesion: 0.11
Nodes (17): 26afc4f chore(submodule): update bmc reference to a8ef25b5, 2a26f59 chore(submodule): update bmc pointer with auth permission fixes and chatbot security, 37f8cfc style(ui): update bmc submodule with redesigned UserProfile drawer, 3f741db docs(architecture): archive completed prisma migration and resilience refactor spec, 460b631 chore(submodule): update bmc reference for strict dot bedrock prefix, 4d9220e chore(submodule): update bmc reference for db indexes, 4efc42e fix: remove all remaining websocket calls from PlayerConnectionListener and delete unused websocket client, 522d2ca chore(submodule): update bmc reference for distributed lock and health probes (+9 more)

### Community 93 - "Community 93"
Cohesion: 0.11
Nodes (1): ClassicProtocolAdapter

### Community 94 - "Community 94"
Cohesion: 0.14
Nodes (14): _get_bm25(), _passes_threshold(), _query_coverage(), Lowercase, normalize synonyms, split, remove punctuation, filter stopwords, Build BM25 index from documents, Score all documents against query, All indexed terms, for suggestion/typo-recovery purposes., Fitted index with cache identity covering fields and scorer version. (+6 more)

### Community 95 - "Community 95"
Cohesion: 0.18
Nodes (9): CoinFlipPlugin, CoinFlipApi, CoinFlipManager, EconomyHook, GuiManager, JavaPlugin, PluginConfig, PluginScheduler (+1 more)

### Community 96 - "Community 96"
Cohesion: 0.18
Nodes (5): ECDHKeyManager, KeyFactory, KeyPair, KeyPairGenerator, PublicKey

### Community 97 - "Community 97"
Cohesion: 0.12
Nodes (1): HunterStats

### Community 98 - "Community 98"
Cohesion: 0.19
Nodes (5): read_rows(), TestAccessibilityGuidance, TestChartsTypographyAndIcons, TestCurrentReactGuidance, TestSemanticColors

### Community 99 - "Community 99"
Cohesion: 0.13
Nodes (3): TestFixtureValidation, TestMetricMath, TestThresholdGate

### Community 101 - "Community 101"
Cohesion: 0.17
Nodes (1): PacketWriter

### Community 102 - "Community 102"
Cohesion: 0.13
Nodes (3): AuthPresentationManager, AuthState(), getFilename()

### Community 103 - "Community 103"
Cohesion: 0.31
Nodes (1): CatalogRefreshTest

### Community 104 - "Community 104"
Cohesion: 0.13
Nodes (1): BharatLoginProvider

### Community 105 - "Community 105"
Cohesion: 0.26
Nodes (15): core-split, 042e133 Add Data Import/Export feature, 20388cb fix: add SchedulerUtil.BCTask nested shim for binary compat with BMCAuction, 2bd990c revert: remove SchedulerUtil BCTask shim (not needed), 3110073 fix: team getBaseLimit uses correct config key 'default-max-members' (was 'max-members' which didnt exist), 6907bc2 feat: shortlink redirection system and admin manager for bmc.best, 9b76097 fix: all staff/perk commands accept CommandSender - console can now run heal,feed,fly,vanish,flyspeed,walkspeed,freeze,unfreeze,burn,ext,god,ci, a3d4290 Sync: SEO improvements and various plugin updates (+7 more)

### Community 106 - "Community 106"
Cohesion: 0.21
Nodes (1): LangManager

### Community 107 - "Community 107"
Cohesion: 0.22
Nodes (1): KitsManager

### Community 108 - "Community 108"
Cohesion: 0.13
Nodes (1): Bounty

### Community 109 - "Community 109"
Cohesion: 0.17
Nodes (2): _rows(), TestWebStackFreshness

### Community 110 - "Community 110"
Cohesion: 0.14
Nodes (1): ItemKitInventory

### Community 111 - "Community 111"
Cohesion: 0.20
Nodes (1): SocialStreamConsumer

### Community 112 - "Community 112"
Cohesion: 0.15
Nodes (2): CoinFlipStatus, CoinFlip

### Community 113 - "Community 113"
Cohesion: 0.28
Nodes (1): BMCVCommand

### Community 114 - "Community 114"
Cohesion: 0.26
Nodes (1): FriendCommand

### Community 115 - "Community 115"
Cohesion: 0.17
Nodes (3): Economy, EconomyHook, DependencyManager

### Community 116 - "Community 116"
Cohesion: 0.19
Nodes (2): KitIntegrationManager, KitResult

### Community 117 - "Community 117"
Cohesion: 0.15
Nodes (1): KitItemPotionData

### Community 118 - "Community 118"
Cohesion: 0.18
Nodes (1): RedisSyncManager

### Community 119 - "Community 119"
Cohesion: 0.27
Nodes (3): ServerVersion, Version, NMSManager

### Community 120 - "Community 120"
Cohesion: 0.15
Nodes (1): TestDomainDetection

### Community 121 - "Community 121"
Cohesion: 0.15
Nodes (1): TestSearchDomains

### Community 122 - "Community 122"
Cohesion: 0.15
Nodes (1): MiniMessageUtils

### Community 123 - "Community 123"
Cohesion: 0.23
Nodes (3): ClusterCoordinator, ScheduledTask, StatefulRedisPubSubConnection

### Community 124 - "Community 124"
Cohesion: 0.17
Nodes (6): cff486a feat(perks): add zero-lag /getpos, /kittycannon, /fireball, /beezooka, and /smithtable alias, { NodeSSH }, path, { NodeSSH }, { NodeSSH }, path

### Community 125 - "Community 125"
Cohesion: 0.17
Nodes (4): ConfigsManager, InventoryConfigManager, KitsConfigManager, MessagesConfigManager

### Community 126 - "Community 126"
Cohesion: 0.20
Nodes (1): PacketReader

### Community 127 - "Community 127"
Cohesion: 0.17
Nodes (1): InventoryPlayer

### Community 128 - "Community 128"
Cohesion: 0.18
Nodes (1): KitInventory

### Community 129 - "Community 129"
Cohesion: 0.17
Nodes (1): MessageSender

### Community 130 - "Community 130"
Cohesion: 0.17
Nodes (1): KitRequirements

### Community 131 - "Community 131"
Cohesion: 0.17
Nodes (11): checkStartIdx, content, deductStartIdx, fs, isCRLF, lines, lockLineIdx, refundPvIdx (+3 more)

### Community 132 - "Community 132"
Cohesion: 0.21
Nodes (2): _rows(), TestNativeDesktopStackFreshness

### Community 133 - "Community 133"
Cohesion: 0.18
Nodes (2): read_rows(), TestStyleTaxonomy

### Community 134 - "Community 134"
Cohesion: 0.21
Nodes (1): BharatMCBanner

### Community 135 - "Community 135"
Cohesion: 0.29
Nodes (1): ServerDetector

### Community 136 - "Community 136"
Cohesion: 0.24
Nodes (2): MySQLConnection, HikariConnection

### Community 137 - "Community 137"
Cohesion: 0.33
Nodes (2): InventoryEditActionsManager, InventoryEditActionsEditManager

### Community 138 - "Community 138"
Cohesion: 0.18
Nodes (1): KitItemBookData

### Community 139 - "Community 139"
Cohesion: 0.18
Nodes (1): KitItemCustomModelComponentData

### Community 140 - "Community 140"
Cohesion: 0.18
Nodes (1): KitAction

### Community 141 - "Community 141"
Cohesion: 0.18
Nodes (1): PluginStatus

### Community 142 - "Community 142"
Cohesion: 0.27
Nodes (2): AutoCloseable, RedisConnectionPool

### Community 143 - "Community 143"
Cohesion: 0.20
Nodes (10): 347fb9e chore: update bmc submodule reference with store fix and view on store button, 56d68d5 chore: update bmc submodule with numeric product_id fixes, 7d33071 fix(sync): include connected player details per server in Velocity telemetry, 8aa821c Fix ServerPreConnectEvent bypassing auth-limbo-dummy, b404a0a chore: update bmc submodule with LoginPage fix, b987de9 update(bmc): sync latest live telemetry and websocket analytics updates, c348095 update(bmc): sync live player count real-time graph feature, cfe2dc1 chore: update bmc submodule to include cart and checkout fixes (+2 more)

### Community 144 - "Community 144"
Cohesion: 0.31
Nodes (1): ServiceLocator

### Community 145 - "Community 145"
Cohesion: 0.27
Nodes (2): Exception, ApiException

### Community 146 - "Community 146"
Cohesion: 0.22
Nodes (3): BountyMenuHolder, InventoryHolder, MenuType

### Community 147 - "Community 147"
Cohesion: 0.20
Nodes (2): CoinFlipHolder, GuiType

### Community 148 - "Community 148"
Cohesion: 0.20
Nodes (1): GiveKitInstructions

### Community 149 - "Community 149"
Cohesion: 0.20
Nodes (1): PlayerKitsMessageResult

### Community 150 - "Community 150"
Cohesion: 0.27
Nodes (1): MessageManager

### Community 151 - "Community 151"
Cohesion: 0.24
Nodes (1): CommonConfig

### Community 152 - "Community 152"
Cohesion: 0.20
Nodes (1): Contract

### Community 153 - "Community 153"
Cohesion: 0.20
Nodes (1): PlayerDataKit

### Community 154 - "Community 154"
Cohesion: 0.20
Nodes (9): catchOrderIdx, catchPayUIdx, content, effectIdx, fs, handleIdx, isCRLF, lines (+1 more)

### Community 155 - "Community 155"
Cohesion: 0.24
Nodes (1): ExternalLimboRoutingTest

### Community 156 - "Community 156"
Cohesion: 0.22
Nodes (3): read_rows(), TestTextLayoutDataContracts, TestTextLayoutRetrieval

### Community 157 - "Community 157"
Cohesion: 0.22
Nodes (1): ActionUtils

### Community 158 - "Community 158"
Cohesion: 0.29
Nodes (2): ReminderMessage, VoteReminderManager

### Community 159 - "Community 159"
Cohesion: 0.28
Nodes (2): BossBar, TrackingService

### Community 160 - "Community 160"
Cohesion: 0.33
Nodes (1): MailCommand

### Community 161 - "Community 161"
Cohesion: 0.25
Nodes (2): ComprehensivePlaceholderExpansion, LegacyPlaceholderExpansion

### Community 162 - "Community 162"
Cohesion: 0.31
Nodes (1): DataFolderConfigManager

### Community 163 - "Community 163"
Cohesion: 0.47
Nodes (1): InventoryConfigManager

### Community 164 - "Community 164"
Cohesion: 0.47
Nodes (1): BMCCoinApiClient

### Community 165 - "Community 165"
Cohesion: 0.22
Nodes (1): KitItemFireworkData

### Community 166 - "Community 166"
Cohesion: 0.22
Nodes (1): KitItemSkullData

### Community 167 - "Community 167"
Cohesion: 0.22
Nodes (1): OrderInfo

### Community 168 - "Community 168"
Cohesion: 0.28
Nodes (1): GuiListener

### Community 169 - "Community 169"
Cohesion: 0.28
Nodes (1): BountyExpansion

### Community 170 - "Community 170"
Cohesion: 0.25
Nodes (1): Scheduler

### Community 171 - "Community 171"
Cohesion: 0.22
Nodes (1): InventoryItem

### Community 172 - "Community 172"
Cohesion: 0.39
Nodes (2): BharatMCAPIImpl, BharatMCAPI

### Community 173 - "Community 173"
Cohesion: 0.25
Nodes (1): ExpansionPlayerKits

### Community 174 - "Community 174"
Cohesion: 0.25
Nodes (7): AsyncSaver, BackendMessageSender, DonationManager, KitIntegrationManager, PlayerKits2Hook, PluginMessageListener, ThreadManager

### Community 175 - "Community 175"
Cohesion: 0.25
Nodes (2): ConcurrentLinkedQueue, ServerAnalyticsTask

### Community 177 - "Community 177"
Cohesion: 0.46
Nodes (1): InventoryEditKitItemsManager

### Community 178 - "Community 178"
Cohesion: 0.50
Nodes (1): PlayerKits2Hook

### Community 179 - "Community 179"
Cohesion: 0.25
Nodes (1): KitItemManager

### Community 180 - "Community 180"
Cohesion: 0.25
Nodes (1): DailyMission

### Community 181 - "Community 181"
Cohesion: 0.29
Nodes (8): _domain_keywords(), _file_signature(), _load_csv(), _load_csv_snapshot(), _load_product_keywords(), Return rows and the verified signature of the bytes they came from., Load CSV rows from a stable, signature-verified snapshot., Return high-signal product labels/aliases, never every corpus keyword.

### Community 182 - "Community 182"
Cohesion: 0.25
Nodes (1): OtherUtils

### Community 183 - "Community 183"
Cohesion: 0.29
Nodes (1): TransactionResult

### Community 184 - "Community 184"
Cohesion: 0.29
Nodes (2): BharatMCVoteVelocity, VoteRedisManager

### Community 185 - "Community 185"
Cohesion: 0.48
Nodes (1): CoinFlipCommand

### Community 186 - "Community 186"
Cohesion: 0.52
Nodes (1): LinkCommand

### Community 187 - "Community 187"
Cohesion: 0.52
Nodes (1): MessagesConfigManager

### Community 188 - "Community 188"
Cohesion: 0.52
Nodes (1): InventoryEditDisplayManager

### Community 189 - "Community 189"
Cohesion: 0.43
Nodes (2): InventoryEditPositionManager, InventoryEditManager

### Community 190 - "Community 190"
Cohesion: 0.52
Nodes (1): InventoryEditRequirementsManager

### Community 191 - "Community 191"
Cohesion: 0.33
Nodes (1): InsufficientBalanceException

### Community 192 - "Community 192"
Cohesion: 0.33
Nodes (1): ConnectionPoolManager

### Community 193 - "Community 193"
Cohesion: 0.38
Nodes (2): InventoryManager, InventoryRequirementsManager

### Community 194 - "Community 194"
Cohesion: 0.29
Nodes (1): KitItemBannerData

### Community 195 - "Community 195"
Cohesion: 0.29
Nodes (1): KitItemTrimData

### Community 196 - "Community 196"
Cohesion: 0.52
Nodes (1): PlayerTrackingListener

### Community 197 - "Community 197"
Cohesion: 0.29
Nodes (6): content, discountSpanIdx, fs, isCRLF, lines, payBtnIconsIdx

### Community 198 - "Community 198"
Cohesion: 0.43
Nodes (1): PresentationPacketBuilder

### Community 199 - "Community 199"
Cohesion: 0.38
Nodes (1): ProtocolCompatibilityInspectionTest

### Community 200 - "Community 200"
Cohesion: 0.33
Nodes (5): apply_decision_rules(), parse_decision_rules(), Return deterministic mutations and an audit trail; never execute data., Parse the canonical condition -> action-array representation., _validate_action()

### Community 201 - "Community 201"
Cohesion: 0.38
Nodes (3): CatalogSummaryLineEndingsTest, _load_generator(), Simulate a Windows checkout: the recorded hashes must still validate.

### Community 202 - "Community 202"
Cohesion: 0.29
Nodes (2): A light result that avoids dark mode must not also call dark "supported"., TestLightResultOutputCoherence

### Community 203 - "Community 203"
Cohesion: 0.38
Nodes (5): Every script invocation in the shipped skill markdown resolves from the skill di, Return (target, None) for a skill-relative path, or (None, reason)., resolve(), shipped_invocations(), SkillScriptPathsTest

### Community 204 - "Community 204"
Cohesion: 0.29
Nodes (1): AuthDebug

### Community 205 - "Community 205"
Cohesion: 0.29
Nodes (1): PlayerUtils

### Community 206 - "Community 206"
Cohesion: 0.33
Nodes (2): BharatPVP, PlayerConnectionListener

### Community 207 - "Community 207"
Cohesion: 0.40
Nodes (2): CommandJobManager, ServerSwitchListener

### Community 208 - "Community 208"
Cohesion: 0.40
Nodes (1): StatusCommand

### Community 209 - "Community 209"
Cohesion: 0.33
Nodes (5): client, { Client, GatewayIntentBits, ActionRowBuilder, ButtonBuilder, ButtonStyle }, config, Redis, sub

### Community 210 - "Community 210"
Cohesion: 0.47
Nodes (1): TwoFactorCommand

### Community 211 - "Community 211"
Cohesion: 0.33
Nodes (1): KitPosition

### Community 212 - "Community 212"
Cohesion: 0.33
Nodes (1): KitVariable

### Community 213 - "Community 213"
Cohesion: 0.33
Nodes (1): UpdateCheckerResult

### Community 214 - "Community 214"
Cohesion: 0.53
Nodes (1): CombatListener

### Community 215 - "Community 215"
Cohesion: 0.40
Nodes (1): MigrationManager

### Community 216 - "Community 216"
Cohesion: 0.53
Nodes (1): PlayerCacheManager

### Community 217 - "Community 217"
Cohesion: 0.40
Nodes (1): RedisManager

### Community 218 - "Community 218"
Cohesion: 0.33
Nodes (5): content, fs, idx, isCRLF, lines

### Community 219 - "Community 219"
Cohesion: 0.60
Nodes (1): GenerateAuthImages

### Community 220 - "Community 220"
Cohesion: 0.33
Nodes (1): SocialEventEnvelope

### Community 221 - "Community 221"
Cohesion: 0.40
Nodes (1): BukkitSchedulerImpl

### Community 222 - "Community 222"
Cohesion: 0.33
Nodes (1): FoliaSchedulerImpl

### Community 223 - "Community 223"
Cohesion: 0.33
Nodes (4): emblemB64, fs, path, slotItems

### Community 224 - "Community 224"
Cohesion: 0.33
Nodes (6): _exact_row_identity(), Suggest complete public identities so a retry can bypass score thresholds., Return non-empty public identities from ordinary and alias fields., Return one row whose stable public identity exactly matches the query., _row_identities(), _suggest_identities()

### Community 225 - "Community 225"
Cohesion: 0.33
Nodes (6): _query_wants_dark(), True when a styles.csv row describes itself as dark-first., True when the query explicitly asks for a dark theme., Resolve the mode the rest of the output has to agree with., _resolve_color_mode(), _style_is_dark_primary()

### Community 226 - "Community 226"
Cohesion: 0.33
Nodes (5): args, changesDir, fs, openspecDir, path

### Community 227 - "Community 227"
Cohesion: 0.33
Nodes (1): StoreSyncManager

### Community 228 - "Community 228"
Cohesion: 0.33
Nodes (1): TestPaletteSelection

### Community 229 - "Community 229"
Cohesion: 0.53
Nodes (1): TestStackFlagWithDesignSystem

### Community 230 - "Community 230"
Cohesion: 0.40
Nodes (1): Text

### Community 231 - "Community 231"
Cohesion: 0.40
Nodes (1): CommandValidator

### Community 232 - "Community 232"
Cohesion: 0.33
Nodes (1): VoteCommand

### Community 233 - "Community 233"
Cohesion: 0.33
Nodes (1): Version

### Community 234 - "Community 234"
Cohesion: 0.60
Nodes (2): ByteToMessageDecoder, MinecraftFrameDecoder

### Community 235 - "Community 235"
Cohesion: 0.40
Nodes (3): { chromium }, fs, path

### Community 236 - "Community 236"
Cohesion: 0.50
Nodes (1): BaseAuthCommand

### Community 237 - "Community 237"
Cohesion: 0.40
Nodes (1): UserCommandRouter

### Community 238 - "Community 238"
Cohesion: 0.50
Nodes (1): ContractService

### Community 239 - "Community 239"
Cohesion: 0.60
Nodes (1): DonationManager

### Community 240 - "Community 240"
Cohesion: 0.60
Nodes (2): MinecraftFrameEncoder, MessageToByteEncoder

### Community 241 - "Community 241"
Cohesion: 0.40
Nodes (4): content, fs, isCRLF, lines

### Community 242 - "Community 242"
Cohesion: 0.40
Nodes (1): PluginScheduler

### Community 243 - "Community 243"
Cohesion: 0.40
Nodes (1): PlayerDataSaveTask

### Community 244 - "Community 244"
Cohesion: 0.40
Nodes (1): Cooldowns

### Community 245 - "Community 245"
Cohesion: 0.40
Nodes (1): ThreadManager

### Community 246 - "Community 246"
Cohesion: 0.40
Nodes (1): ValidationResult

### Community 247 - "Community 247"
Cohesion: 0.50
Nodes (1): BharatMCAPI

### Community 248 - "Community 248"
Cohesion: 0.50
Nodes (1): CoinFlipApi

### Community 249 - "Community 249"
Cohesion: 0.67
Nodes (2): createHandler(), main()

### Community 250 - "Community 250"
Cohesion: 0.50
Nodes (3): checkoutIdx, content, fs

### Community 251 - "Community 251"
Cohesion: 0.50
Nodes (1): UpdateCheckerManager

### Community 252 - "Community 252"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 253 - "Community 253"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 254 - "Community 254"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 255 - "Community 255"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 256 - "Community 256"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 257 - "Community 257"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 258 - "Community 258"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 259 - "Community 259"
Cohesion: 1.00
Nodes (1): TitleAPI

### Community 260 - "Community 260"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 261 - "Community 261"
Cohesion: 0.50
Nodes (1): AsyncHelper

### Community 262 - "Community 262"
Cohesion: 0.50
Nodes (1): CancellableTask

### Community 263 - "Community 263"
Cohesion: 0.50
Nodes (1): Items

### Community 264 - "Community 264"
Cohesion: 0.50
Nodes (1): PlayerUtil

### Community 265 - "Community 265"
Cohesion: 0.83
Nodes (1): RedirectUtil

### Community 266 - "Community 266"
Cohesion: 0.50
Nodes (1): PKBaseError

### Community 268 - "Community 268"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 269 - "Community 269"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 270 - "Community 270"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 271 - "Community 271"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 273 - "Community 273"
Cohesion: 0.67
Nodes (2): content, fs

### Community 274 - "Community 274"
Cohesion: 0.67
Nodes (1): MapPalette

### Community 275 - "Community 275"
Cohesion: 0.67
Nodes (1): { Client }

### Community 276 - "Community 276"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 277 - "Community 277"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 278 - "Community 278"
Cohesion: 0.67
Nodes (2): format_output(), Format results for Claude consumption (token-optimized)

### Community 279 - "Community 279"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 280 - "Community 280"
Cohesion: 0.67
Nodes (2): content, fs

### Community 281 - "Community 281"
Cohesion: 0.67
Nodes (2): content, fs

### Community 282 - "Community 282"
Cohesion: 0.67
Nodes (1): LoggerUtil

### Community 283 - "Community 283"
Cohesion: 0.67
Nodes (1): RedisNumberUtils

### Community 286 - "Community 286"
Cohesion: 1.00
Nodes (1): AbstractInventory

### Community 287 - "Community 287"
Cohesion: 1.00
Nodes (1): Action

### Community 288 - "Community 288"
Cohesion: 1.00
Nodes (1): ActionManager

### Community 289 - "Community 289"
Cohesion: 1.00
Nodes (1): ActiveMatch

### Community 290 - "Community 290"
Cohesion: 1.00
Nodes (1): ActivePrompt

### Community 291 - "Community 291"
Cohesion: 1.00
Nodes (1): AFKManager

### Community 292 - "Community 292"
Cohesion: 1.00
Nodes (1): AFKRegion

### Community 293 - "Community 293"
Cohesion: 1.00
Nodes (1): AFKZoneManager

### Community 294 - "Community 294"
Cohesion: 1.00
Nodes (1): ArenaTemplate

### Community 295 - "Community 295"
Cohesion: 1.00
Nodes (1): ArmorStand

### Community 296 - "Community 296"
Cohesion: 1.00
Nodes (1): AuditManager

### Community 297 - "Community 297"
Cohesion: 1.00
Nodes (1): BaseCommand

### Community 298 - "Community 298"
Cohesion: 1.00
Nodes (1): BaseMenu

### Community 299 - "Community 299"
Cohesion: 1.00
Nodes (1): BharatPolice

### Community 300 - "Community 300"
Cohesion: 1.00
Nodes (1): BlackMarketItem

### Community 301 - "Community 301"
Cohesion: 1.00
Nodes (1): BlackMarketManager

### Community 302 - "Community 302"
Cohesion: 1.00
Nodes (1): BlockFace

### Community 303 - "Community 303"
Cohesion: 1.00
Nodes (1): BMCOrders

### Community 304 - "Community 304"
Cohesion: 1.00
Nodes (1): BMCToolsPlugin

### Community 305 - "Community 305"
Cohesion: 1.00
Nodes (1): BountyEntry

### Community 306 - "Community 306"
Cohesion: 1.00
Nodes (1): BountyManager

### Community 307 - "Community 307"
Cohesion: 1.00
Nodes (1): BukkitCommandActor

### Community 308 - "Community 308"
Cohesion: 1.00
Nodes (1): BungeeChannelListener

### Community 309 - "Community 309"
Cohesion: 1.00
Nodes (1): CacheEntry

### Community 310 - "Community 310"
Cohesion: 1.00
Nodes (1): CacheManager

### Community 311 - "Community 311"
Cohesion: 1.00
Nodes (1): CameraPath

### Community 312 - "Community 312"
Cohesion: 1.00
Nodes (1): ChatColorManager

### Community 313 - "Community 313"
Cohesion: 1.00
Nodes (1): ClickAction

### Community 314 - "Community 314"
Cohesion: 1.00
Nodes (1): CoinShopCategory

### Community 315 - "Community 315"
Cohesion: 1.00
Nodes (1): CoinShopItem

### Community 316 - "Community 316"
Cohesion: 1.00
Nodes (1): CoinShopManager

### Community 317 - "Community 317"
Cohesion: 1.00
Nodes (1): CoinShopMessageListener

### Community 318 - "Community 318"
Cohesion: 1.00
Nodes (1): CombatManager

### Community 319 - "Community 319"
Cohesion: 1.00
Nodes (1): CombatTagManager

### Community 320 - "Community 320"
Cohesion: 1.00
Nodes (1): CommandGuardManager

### Community 321 - "Community 321"
Cohesion: 1.00
Nodes (1): CommandManager

### Community 322 - "Community 322"
Cohesion: 1.00
Nodes (1): CommandsManager

### Community 323 - "Community 323"
Cohesion: 1.00
Nodes (1): CommandsManagerRegistration

### Community 324 - "Community 324"
Cohesion: 1.00
Nodes (1): Comparable

### Community 325 - "Community 325"
Cohesion: 1.00
Nodes (1): Constructor

### Community 326 - "Community 326"
Cohesion: 1.00
Nodes (1): CooldownManager

### Community 327 - "Community 327"
Cohesion: 1.00
Nodes (1): CooldownType

### Community 328 - "Community 328"
Cohesion: 1.00
Nodes (1): CosmeticManager

### Community 329 - "Community 329"
Cohesion: 1.00
Nodes (1): CustomCommand

### Community 330 - "Community 330"
Cohesion: 1.00
Nodes (1): CustomCommandHandler

### Community 331 - "Community 331"
Cohesion: 1.00
Nodes (1): CustomCommandManager

### Community 332 - "Community 332"
Cohesion: 1.00
Nodes (1): CustomItemService

### Community 333 - "Community 333"
Cohesion: 1.00
Nodes (1): DailyRewardManager

### Community 334 - "Community 334"
Cohesion: 1.00
Nodes (1): RFC-5903

### Community 335 - "Community 335"
Cohesion: 1.00
Nodes (1): DuelMatch

### Community 336 - "Community 336"
Cohesion: 1.00
Nodes (1): DuelRequest

### Community 337 - "Community 337"
Cohesion: 1.00
Nodes (1): DuelRequestManager

### Community 338 - "Community 338"
Cohesion: 1.00
Nodes (1): Event

### Community 339 - "Community 339"
Cohesion: 1.00
Nodes (1): ExpirationTracker

### Community 340 - "Community 340"
Cohesion: 1.00
Nodes (1): FastBoard

### Community 341 - "Community 341"
Cohesion: 1.00
Nodes (1): FFAManager

### Community 342 - "Community 342"
Cohesion: 1.00
Nodes (1): FirManager

### Community 343 - "Community 343"
Cohesion: 1.00
Nodes (1): FlightState

### Community 344 - "Community 344"
Cohesion: 1.00
Nodes (1): FlyManager

### Community 345 - "Community 345"
Cohesion: 1.00
Nodes (1): FreezeManager

### Community 346 - "Community 346"
Cohesion: 1.00
Nodes (1): GameMode

### Community 347 - "Community 347"
Cohesion: 1.00
Nodes (1): GlowManager

### Community 348 - "Community 348"
Cohesion: 1.00
Nodes (1): GodManager

### Community 349 - "Community 349"
Cohesion: 1.00
Nodes (1): GuiItem

### Community 350 - "Community 350"
Cohesion: 1.00
Nodes (1): HandlerList

### Community 351 - "Community 351"
Cohesion: 1.00
Nodes (1): HeadDatabaseAPI

### Community 352 - "Community 352"
Cohesion: 1.00
Nodes (1): HeadHook

### Community 353 - "Community 353"
Cohesion: 1.00
Nodes (1): HomeSlot

### Community 354 - "Community 354"
Cohesion: 1.00
Nodes (1): HomesManager

### Community 355 - "Community 355"
Cohesion: 1.00
Nodes (1): HooksManager

### Community 356 - "Community 356"
Cohesion: 1.00
Nodes (1): HotbarItem

### Community 357 - "Community 357"
Cohesion: 1.00
Nodes (1): HotbarManager

### Community 358 - "Community 358"
Cohesion: 1.00
Nodes (1): InventoryBuilder

### Community 359 - "Community 359"
Cohesion: 1.00
Nodes (1): InventorySnapshot

### Community 360 - "Community 360"
Cohesion: 1.00
Nodes (1): Jail

### Community 361 - "Community 361"
Cohesion: 1.00
Nodes (1): JailedPlayer

### Community 362 - "Community 362"
Cohesion: 1.00
Nodes (1): JailManager

### Community 363 - "Community 363"
Cohesion: 1.00
Nodes (1): KBProfile

### Community 364 - "Community 364"
Cohesion: 1.00
Nodes (1): KeyallManager

### Community 365 - "Community 365"
Cohesion: 1.00
Nodes (1): KeyallMode

### Community 366 - "Community 366"
Cohesion: 1.00
Nodes (1): KitEditorManager

### Community 367 - "Community 367"
Cohesion: 1.00
Nodes (1): KitManager

### Community 368 - "Community 368"
Cohesion: 1.00
Nodes (1): KnockbackManager

### Community 369 - "Community 369"
Cohesion: 1.00
Nodes (1): Lamp

### Community 370 - "Community 370"
Cohesion: 1.00
Nodes (1): LandsHelper

### Community 371 - "Community 371"
Cohesion: 1.00
Nodes (1): LandsIntegration

### Community 372 - "Community 372"
Cohesion: 1.00
Nodes (1): LandsIntegrationHandler

### Community 373 - "Community 373"
Cohesion: 1.00
Nodes (1): LeaderboardEntry

### Community 374 - "Community 374"
Cohesion: 1.00
Nodes (1): LeaderboardManager

### Community 375 - "Community 375"
Cohesion: 1.00
Nodes (1): LobbyHotbarManager

### Community 376 - "Community 376"
Cohesion: 1.00
Nodes (1): LuckPermsHook

### Community 377 - "Community 377"
Cohesion: 1.00
Nodes (1): MalwareScannerManager

### Community 378 - "Community 378"
Cohesion: 1.00
Nodes (1): MapManager

### Community 379 - "Community 379"
Cohesion: 1.00
Nodes (1): MatchmakingManager

### Community 380 - "Community 380"
Cohesion: 1.00
Nodes (1): MemberStats

### Community 381 - "Community 381"
Cohesion: 1.00
Nodes (1): MessageUtil

### Community 382 - "Community 382"
Cohesion: 1.00
Nodes (1): messaging

### Community 383 - "Community 383"
Cohesion: 1.00
Nodes (1): MigrationFunction

### Community 384 - "Community 384"
Cohesion: 1.00
Nodes (1): MilestoneTier

### Community 385 - "Community 385"
Cohesion: 1.00
Nodes (1): ModerationManager

### Community 386 - "Community 386"
Cohesion: 1.00
Nodes (1): ModeStats

### Community 387 - "Community 387"
Cohesion: 1.00
Nodes (1): Module

### Community 388 - "Community 388"
Cohesion: 1.00
Nodes (1): ModuleManager

### Community 389 - "Community 389"
Cohesion: 1.00
Nodes (1): ModuleType

### Community 390 - "Community 390"
Cohesion: 1.00
Nodes (1): MovementTracker

### Community 391 - "Community 391"
Cohesion: 1.00
Nodes (1): NameColorManager

### Community 392 - "Community 392"
Cohesion: 1.00
Nodes (1): NewOrderMenu

### Community 393 - "Community 393"
Cohesion: 1.00
Nodes (1): NickManager

### Community 394 - "Community 394"
Cohesion: 1.00
Nodes (1): NightVisionManager

### Community 395 - "Community 395"
Cohesion: 1.00
Nodes (1): Order

### Community 396 - "Community 396"
Cohesion: 1.00
Nodes (1): OrderDatabase

### Community 397 - "Community 397"
Cohesion: 1.00
Nodes (1): OrderLogger

### Community 398 - "Community 398"
Cohesion: 1.00
Nodes (1): OrderManager

### Community 399 - "Community 399"
Cohesion: 1.00
Nodes (1): org

### Community 400 - "Community 400"
Cohesion: 1.00
Nodes (1): PaperCommandManager

### Community 401 - "Community 401"
Cohesion: 1.00
Nodes (1): Party

### Community 402 - "Community 402"
Cohesion: 1.00
Nodes (1): PartyManager

### Community 403 - "Community 403"
Cohesion: 1.00
Nodes (1): PendingChallenge

### Community 404 - "Community 404"
Cohesion: 1.00
Nodes (1): PendingPurchase

### Community 405 - "Community 405"
Cohesion: 1.00
Nodes (1): PendingThrow

### Community 406 - "Community 406"
Cohesion: 1.00
Nodes (1): PerkCommands

### Community 407 - "Community 407"
Cohesion: 1.00
Nodes (1): PerkCooldownManager

### Community 408 - "Community 408"
Cohesion: 1.00
Nodes (1): Permission

### Community 409 - "Community 409"
Cohesion: 1.00
Nodes (1): PlaceholderCache

### Community 410 - "Community 410"
Cohesion: 1.00
Nodes (1): PluginHook

### Community 411 - "Community 411"
Cohesion: 1.00
Nodes (1): PoliceManager

### Community 412 - "Community 412"
Cohesion: 1.00
Nodes (1): ProfileManager

### Community 413 - "Community 413"
Cohesion: 1.00
Nodes (1): ProxyManager

### Community 414 - "Community 414"
Cohesion: 1.00
Nodes (1): PublicHome

### Community 415 - "Community 415"
Cohesion: 1.00
Nodes (1): PvPItemType

### Community 416 - "Community 416"
Cohesion: 1.00
Nodes (1): PvPSwitcherState

### Community 417 - "Community 417"
Cohesion: 1.00
Nodes (1): QueuedPlayer

### Community 418 - "Community 418"
Cohesion: 1.00
Nodes (1): QueueEntry

### Community 419 - "Community 419"
Cohesion: 1.00
Nodes (1): QueueManager

### Community 420 - "Community 420"
Cohesion: 1.00
Nodes (1): RankingManager

### Community 421 - "Community 421"
Cohesion: 1.00
Nodes (1): Relational

### Community 422 - "Community 422"
Cohesion: 1.00
Nodes (1): RematchManager

### Community 423 - "Community 423"
Cohesion: 1.00
Nodes (1): ReportData

### Community 424 - "Community 424"
Cohesion: 1.00
Nodes (1): return

### Community 425 - "Community 425"
Cohesion: 1.00
Nodes (1): RoleFlag

### Community 426 - "Community 426"
Cohesion: 1.00
Nodes (1): RtpGui

### Community 427 - "Community 427"
Cohesion: 1.00
Nodes (1): Runnable

### Community 428 - "Community 428"
Cohesion: 1.00
Nodes (1): SavedLocation

### Community 429 - "Community 429"
Cohesion: 1.00
Nodes (1): Scoreboard

### Community 430 - "Community 430"
Cohesion: 1.00
Nodes (1): ServerKitData

### Community 431 - "Community 431"
Cohesion: 1.00
Nodes (1): ShardShopManager

### Community 432 - "Community 432"
Cohesion: 1.00
Nodes (1): ShardsManager

### Community 433 - "Community 433"
Cohesion: 1.00
Nodes (1): ShopItem

### Community 434 - "Community 434"
Cohesion: 1.00
Nodes (1): SlimeLoader

### Community 435 - "Community 435"
Cohesion: 1.00
Nodes (1): SlimePlugin

### Community 436 - "Community 436"
Cohesion: 1.00
Nodes (1): SlimeWorld

### Community 437 - "Community 437"
Cohesion: 1.00
Nodes (1): SocialManager

### Community 438 - "Community 438"
Cohesion: 1.00
Nodes (1): SpamEntry

### Community 439 - "Community 439"
Cohesion: 1.00
Nodes (1): SpectateData

### Community 440 - "Community 440"
Cohesion: 1.00
Nodes (1): SpectateManager

### Community 441 - "Community 441"
Cohesion: 1.00
Nodes (1): StaffManager

### Community 442 - "Community 442"
Cohesion: 1.00
Nodes (1): Status

### Community 443 - "Community 443"
Cohesion: 1.00
Nodes (1): StoreCommandManager

### Community 444 - "Community 444"
Cohesion: 1.00
Nodes (1): StoreMessageManager

### Community 445 - "Community 445"
Cohesion: 1.00
Nodes (1): StoreModule

### Community 446 - "Community 446"
Cohesion: 1.00
Nodes (1): Table

### Community 447 - "Community 447"
Cohesion: 1.00
Nodes (1): TagsManager

### Community 448 - "Community 448"
Cohesion: 1.00
Nodes (1): Team

### Community 449 - "Community 449"
Cohesion: 1.00
Nodes (1): TeamLevel

### Community 450 - "Community 450"
Cohesion: 1.00
Nodes (1): TeamManager

### Community 451 - "Community 451"
Cohesion: 1.00
Nodes (1): TeamRole

### Community 452 - "Community 452"
Cohesion: 1.00
Nodes (1): TeleportManager

### Community 453 - "Community 453"
Cohesion: 1.00
Nodes (1): ThemeManager

### Community 454 - "Community 454"
Cohesion: 1.00
Nodes (1): TickListener

### Community 455 - "Community 455"
Cohesion: 1.00
Nodes (1): TickManager

### Community 456 - "Community 456"
Cohesion: 1.00
Nodes (1): TierProgress

### Community 457 - "Community 457"
Cohesion: 1.00
Nodes (1): TierState

### Community 458 - "Community 458"
Cohesion: 1.00
Nodes (1): Timestamp

### Community 459 - "Community 459"
Cohesion: 1.00
Nodes (1): TpaManager

### Community 460 - "Community 460"
Cohesion: 1.00
Nodes (1): TpaRequest

### Community 461 - "Community 461"
Cohesion: 1.00
Nodes (1): VersionMigration

### Community 462 - "Community 462"
Cohesion: 1.00
Nodes (1): VisualManager

### Community 463 - "Community 463"
Cohesion: 1.00
Nodes (1): VoteModule

### Community 464 - "Community 464"
Cohesion: 1.00
Nodes (1): WandManager

### Community 465 - "Community 465"
Cohesion: 1.00
Nodes (1): WarpsManager

### Community 466 - "Community 466"
Cohesion: 1.00
Nodes (1): WarrantManager

### Community 467 - "Community 467"
Cohesion: 1.00
Nodes (1): WebSocket

### Community 468 - "Community 468"
Cohesion: 1.00
Nodes (1): WorldGuardHook

### Community 469 - "Community 469"
Cohesion: 1.00
Nodes (1): WorldManager

### Community 470 - "Community 470"
Cohesion: 1.00
Nodes (1): Zone

### Community 471 - "Community 471"
Cohesion: 1.00
Nodes (1): ZoneManager

### Community 472 - "Community 472"
Cohesion: 1.00
Nodes (1): ZonePortalManager

## Knowledge Gaps
- **208 isolated node(s):** `mcp-remote`, `uvx`, `serena-mcp-server`, `@upstash/context7-mcp`, `CONTEXT7_API_KEY` (+203 more)
  These have ≤1 connection - possible missing edges or undocumented components.
- **Thin community `Community 16`** (1 nodes): `ProtocolAdapter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 17`** (1 nodes): `DebugLogger`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 18`** (1 nodes): `GuiManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 19`** (1 nodes): `AbstractProtocolAdapter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 26`** (1 nodes): `Kit`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 28`** (1 nodes): `BMCCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 34`** (1 nodes): `AuthCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 37`** (1 nodes): `Modern1212ProtocolAdapter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 38`** (1 nodes): `SocialConfig`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 40`** (1 nodes): `PinataConfigManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 43`** (1 nodes): `SocialApiClient`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 47`** (1 nodes): `Settings`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 48`** (1 nodes): `Modern26xProtocolAdapter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 49`** (1 nodes): `ItemUtils`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 51`** (1 nodes): `BountyService`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 53`** (1 nodes): `Modern12111ProtocolAdapter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 57`** (1 nodes): `EmbeddedAuthPacketCodec`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 60`** (1 nodes): `Config1202ProtocolAdapter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 61`** (1 nodes): `Config1205ProtocolAdapter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 63`** (1 nodes): `PreConfigProtocolAdapter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 68`** (1 nodes): `PlayerDataManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 71`** (1 nodes): `PluginConfig`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 72`** (1 nodes): `CommandJob`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 74`** (1 nodes): `MessageManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 75`** (1 nodes): `MiniMessageUtil`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 77`** (2 nodes): `BountyCommand`, `Cooldowns`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 80`** (2 nodes): `InventoryRequirementsManager`, `InventoryManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 82`** (1 nodes): `MainCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 86`** (2 nodes): `KitSyncManager`, `KitScanner`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 87`** (1 nodes): `MessageRouter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 88`** (1 nodes): `MessagesManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 89`** (1 nodes): `PlayerData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 90`** (2 nodes): `AbstractProtocolAdapter`, `LegacyProtocolAdapter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 93`** (1 nodes): `ClassicProtocolAdapter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 97`** (1 nodes): `HunterStats`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 101`** (1 nodes): `PacketWriter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 103`** (1 nodes): `CatalogRefreshTest`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 104`** (1 nodes): `BharatLoginProvider`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 106`** (1 nodes): `LangManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 107`** (1 nodes): `KitsManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 108`** (1 nodes): `Bounty`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 109`** (2 nodes): `_rows()`, `TestWebStackFreshness`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 110`** (1 nodes): `ItemKitInventory`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 111`** (1 nodes): `SocialStreamConsumer`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 112`** (2 nodes): `CoinFlipStatus`, `CoinFlip`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 113`** (1 nodes): `BMCVCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 114`** (1 nodes): `FriendCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 116`** (2 nodes): `KitIntegrationManager`, `KitResult`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 117`** (1 nodes): `KitItemPotionData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 118`** (1 nodes): `RedisSyncManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 120`** (1 nodes): `TestDomainDetection`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 121`** (1 nodes): `TestSearchDomains`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 122`** (1 nodes): `MiniMessageUtils`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 126`** (1 nodes): `PacketReader`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 127`** (1 nodes): `InventoryPlayer`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 128`** (1 nodes): `KitInventory`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 129`** (1 nodes): `MessageSender`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 130`** (1 nodes): `KitRequirements`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 132`** (2 nodes): `_rows()`, `TestNativeDesktopStackFreshness`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 133`** (2 nodes): `read_rows()`, `TestStyleTaxonomy`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 134`** (1 nodes): `BharatMCBanner`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 135`** (1 nodes): `ServerDetector`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 136`** (2 nodes): `MySQLConnection`, `HikariConnection`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 137`** (2 nodes): `InventoryEditActionsManager`, `InventoryEditActionsEditManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 138`** (1 nodes): `KitItemBookData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 139`** (1 nodes): `KitItemCustomModelComponentData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 140`** (1 nodes): `KitAction`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 141`** (1 nodes): `PluginStatus`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 142`** (2 nodes): `AutoCloseable`, `RedisConnectionPool`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 144`** (1 nodes): `ServiceLocator`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 145`** (2 nodes): `Exception`, `ApiException`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 147`** (2 nodes): `CoinFlipHolder`, `GuiType`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 148`** (1 nodes): `GiveKitInstructions`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 149`** (1 nodes): `PlayerKitsMessageResult`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 150`** (1 nodes): `MessageManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 151`** (1 nodes): `CommonConfig`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 152`** (1 nodes): `Contract`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 153`** (1 nodes): `PlayerDataKit`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 155`** (1 nodes): `ExternalLimboRoutingTest`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 157`** (1 nodes): `ActionUtils`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 158`** (2 nodes): `ReminderMessage`, `VoteReminderManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 159`** (2 nodes): `BossBar`, `TrackingService`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 160`** (1 nodes): `MailCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 161`** (2 nodes): `ComprehensivePlaceholderExpansion`, `LegacyPlaceholderExpansion`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 162`** (1 nodes): `DataFolderConfigManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 163`** (1 nodes): `InventoryConfigManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 164`** (1 nodes): `BMCCoinApiClient`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 165`** (1 nodes): `KitItemFireworkData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 166`** (1 nodes): `KitItemSkullData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 167`** (1 nodes): `OrderInfo`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 168`** (1 nodes): `GuiListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 169`** (1 nodes): `BountyExpansion`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 170`** (1 nodes): `Scheduler`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 171`** (1 nodes): `InventoryItem`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 172`** (2 nodes): `BharatMCAPIImpl`, `BharatMCAPI`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 173`** (1 nodes): `ExpansionPlayerKits`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 175`** (2 nodes): `ConcurrentLinkedQueue`, `ServerAnalyticsTask`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 177`** (1 nodes): `InventoryEditKitItemsManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 178`** (1 nodes): `PlayerKits2Hook`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 179`** (1 nodes): `KitItemManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 180`** (1 nodes): `DailyMission`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 182`** (1 nodes): `OtherUtils`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 183`** (1 nodes): `TransactionResult`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 184`** (2 nodes): `BharatMCVoteVelocity`, `VoteRedisManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 185`** (1 nodes): `CoinFlipCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 186`** (1 nodes): `LinkCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 187`** (1 nodes): `MessagesConfigManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 188`** (1 nodes): `InventoryEditDisplayManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 189`** (2 nodes): `InventoryEditPositionManager`, `InventoryEditManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 190`** (1 nodes): `InventoryEditRequirementsManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 191`** (1 nodes): `InsufficientBalanceException`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 192`** (1 nodes): `ConnectionPoolManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 193`** (2 nodes): `InventoryManager`, `InventoryRequirementsManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 194`** (1 nodes): `KitItemBannerData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 195`** (1 nodes): `KitItemTrimData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 196`** (1 nodes): `PlayerTrackingListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 198`** (1 nodes): `PresentationPacketBuilder`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 199`** (1 nodes): `ProtocolCompatibilityInspectionTest`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 202`** (2 nodes): `A light result that avoids dark mode must not also call dark "supported".`, `TestLightResultOutputCoherence`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 204`** (1 nodes): `AuthDebug`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 205`** (1 nodes): `PlayerUtils`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 206`** (2 nodes): `BharatPVP`, `PlayerConnectionListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 207`** (2 nodes): `CommandJobManager`, `ServerSwitchListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 208`** (1 nodes): `StatusCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 210`** (1 nodes): `TwoFactorCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 211`** (1 nodes): `KitPosition`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 212`** (1 nodes): `KitVariable`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 213`** (1 nodes): `UpdateCheckerResult`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 214`** (1 nodes): `CombatListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 215`** (1 nodes): `MigrationManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 216`** (1 nodes): `PlayerCacheManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 217`** (1 nodes): `RedisManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 219`** (1 nodes): `GenerateAuthImages`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 220`** (1 nodes): `SocialEventEnvelope`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 221`** (1 nodes): `BukkitSchedulerImpl`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 222`** (1 nodes): `FoliaSchedulerImpl`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 227`** (1 nodes): `StoreSyncManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 228`** (1 nodes): `TestPaletteSelection`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 229`** (1 nodes): `TestStackFlagWithDesignSystem`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 230`** (1 nodes): `Text`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 231`** (1 nodes): `CommandValidator`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 232`** (1 nodes): `VoteCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 233`** (1 nodes): `Version`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 234`** (2 nodes): `ByteToMessageDecoder`, `MinecraftFrameDecoder`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 236`** (1 nodes): `BaseAuthCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 237`** (1 nodes): `UserCommandRouter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 238`** (1 nodes): `ContractService`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 239`** (1 nodes): `DonationManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 240`** (2 nodes): `MinecraftFrameEncoder`, `MessageToByteEncoder`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 242`** (1 nodes): `PluginScheduler`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 243`** (1 nodes): `PlayerDataSaveTask`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 244`** (1 nodes): `Cooldowns`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 245`** (1 nodes): `ThreadManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 246`** (1 nodes): `ValidationResult`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 247`** (1 nodes): `BharatMCAPI`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 248`** (1 nodes): `CoinFlipApi`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 249`** (2 nodes): `createHandler()`, `main()`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 251`** (1 nodes): `UpdateCheckerManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 252`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 253`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 254`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 255`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 256`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 257`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 258`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 259`** (1 nodes): `TitleAPI`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 260`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 261`** (1 nodes): `AsyncHelper`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 262`** (1 nodes): `CancellableTask`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 263`** (1 nodes): `Items`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 264`** (1 nodes): `PlayerUtil`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 265`** (1 nodes): `RedirectUtil`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 266`** (1 nodes): `PKBaseError`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 268`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 269`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 270`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 271`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 273`** (2 nodes): `content`, `fs`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 274`** (1 nodes): `MapPalette`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 275`** (1 nodes): `{ Client }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 276`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 277`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 278`** (2 nodes): `format_output()`, `Format results for Claude consumption (token-optimized)`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 279`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 280`** (2 nodes): `content`, `fs`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 281`** (2 nodes): `content`, `fs`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 282`** (1 nodes): `LoggerUtil`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 283`** (1 nodes): `RedisNumberUtils`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 286`** (1 nodes): `AbstractInventory`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 287`** (1 nodes): `Action`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 288`** (1 nodes): `ActionManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 289`** (1 nodes): `ActiveMatch`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 290`** (1 nodes): `ActivePrompt`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 291`** (1 nodes): `AFKManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 292`** (1 nodes): `AFKRegion`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 293`** (1 nodes): `AFKZoneManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 294`** (1 nodes): `ArenaTemplate`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 295`** (1 nodes): `ArmorStand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 296`** (1 nodes): `AuditManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 297`** (1 nodes): `BaseCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 298`** (1 nodes): `BaseMenu`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 299`** (1 nodes): `BharatPolice`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 300`** (1 nodes): `BlackMarketItem`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 301`** (1 nodes): `BlackMarketManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 302`** (1 nodes): `BlockFace`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 303`** (1 nodes): `BMCOrders`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 304`** (1 nodes): `BMCToolsPlugin`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 305`** (1 nodes): `BountyEntry`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 306`** (1 nodes): `BountyManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 307`** (1 nodes): `BukkitCommandActor`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 308`** (1 nodes): `BungeeChannelListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 309`** (1 nodes): `CacheEntry`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 310`** (1 nodes): `CacheManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 311`** (1 nodes): `CameraPath`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 312`** (1 nodes): `ChatColorManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 313`** (1 nodes): `ClickAction`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 314`** (1 nodes): `CoinShopCategory`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 315`** (1 nodes): `CoinShopItem`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 316`** (1 nodes): `CoinShopManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 317`** (1 nodes): `CoinShopMessageListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 318`** (1 nodes): `CombatManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 319`** (1 nodes): `CombatTagManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 320`** (1 nodes): `CommandGuardManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 321`** (1 nodes): `CommandManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 322`** (1 nodes): `CommandsManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 323`** (1 nodes): `CommandsManagerRegistration`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 324`** (1 nodes): `Comparable`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 325`** (1 nodes): `Constructor`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 326`** (1 nodes): `CooldownManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 327`** (1 nodes): `CooldownType`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 328`** (1 nodes): `CosmeticManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 329`** (1 nodes): `CustomCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 330`** (1 nodes): `CustomCommandHandler`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 331`** (1 nodes): `CustomCommandManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 332`** (1 nodes): `CustomItemService`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 333`** (1 nodes): `DailyRewardManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 334`** (1 nodes): `RFC-5903`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 335`** (1 nodes): `DuelMatch`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 336`** (1 nodes): `DuelRequest`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 337`** (1 nodes): `DuelRequestManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 338`** (1 nodes): `Event`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 339`** (1 nodes): `ExpirationTracker`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 340`** (1 nodes): `FastBoard`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 341`** (1 nodes): `FFAManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 342`** (1 nodes): `FirManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 343`** (1 nodes): `FlightState`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 344`** (1 nodes): `FlyManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 345`** (1 nodes): `FreezeManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 346`** (1 nodes): `GameMode`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 347`** (1 nodes): `GlowManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 348`** (1 nodes): `GodManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 349`** (1 nodes): `GuiItem`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 350`** (1 nodes): `HandlerList`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 351`** (1 nodes): `HeadDatabaseAPI`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 352`** (1 nodes): `HeadHook`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 353`** (1 nodes): `HomeSlot`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 354`** (1 nodes): `HomesManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 355`** (1 nodes): `HooksManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 356`** (1 nodes): `HotbarItem`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 357`** (1 nodes): `HotbarManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 358`** (1 nodes): `InventoryBuilder`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 359`** (1 nodes): `InventorySnapshot`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 360`** (1 nodes): `Jail`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 361`** (1 nodes): `JailedPlayer`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 362`** (1 nodes): `JailManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 363`** (1 nodes): `KBProfile`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 364`** (1 nodes): `KeyallManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 365`** (1 nodes): `KeyallMode`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 366`** (1 nodes): `KitEditorManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 367`** (1 nodes): `KitManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 368`** (1 nodes): `KnockbackManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 369`** (1 nodes): `Lamp`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 370`** (1 nodes): `LandsHelper`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 371`** (1 nodes): `LandsIntegration`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 372`** (1 nodes): `LandsIntegrationHandler`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 373`** (1 nodes): `LeaderboardEntry`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 374`** (1 nodes): `LeaderboardManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 375`** (1 nodes): `LobbyHotbarManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 376`** (1 nodes): `LuckPermsHook`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 377`** (1 nodes): `MalwareScannerManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 378`** (1 nodes): `MapManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 379`** (1 nodes): `MatchmakingManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 380`** (1 nodes): `MemberStats`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 381`** (1 nodes): `MessageUtil`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 382`** (1 nodes): `messaging`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 383`** (1 nodes): `MigrationFunction`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 384`** (1 nodes): `MilestoneTier`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 385`** (1 nodes): `ModerationManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 386`** (1 nodes): `ModeStats`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 387`** (1 nodes): `Module`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 388`** (1 nodes): `ModuleManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 389`** (1 nodes): `ModuleType`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 390`** (1 nodes): `MovementTracker`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 391`** (1 nodes): `NameColorManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 392`** (1 nodes): `NewOrderMenu`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 393`** (1 nodes): `NickManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 394`** (1 nodes): `NightVisionManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 395`** (1 nodes): `Order`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 396`** (1 nodes): `OrderDatabase`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 397`** (1 nodes): `OrderLogger`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 398`** (1 nodes): `OrderManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 399`** (1 nodes): `org`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 400`** (1 nodes): `PaperCommandManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 401`** (1 nodes): `Party`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 402`** (1 nodes): `PartyManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 403`** (1 nodes): `PendingChallenge`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 404`** (1 nodes): `PendingPurchase`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 405`** (1 nodes): `PendingThrow`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 406`** (1 nodes): `PerkCommands`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 407`** (1 nodes): `PerkCooldownManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 408`** (1 nodes): `Permission`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 409`** (1 nodes): `PlaceholderCache`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 410`** (1 nodes): `PluginHook`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 411`** (1 nodes): `PoliceManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 412`** (1 nodes): `ProfileManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 413`** (1 nodes): `ProxyManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 414`** (1 nodes): `PublicHome`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 415`** (1 nodes): `PvPItemType`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 416`** (1 nodes): `PvPSwitcherState`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 417`** (1 nodes): `QueuedPlayer`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 418`** (1 nodes): `QueueEntry`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 419`** (1 nodes): `QueueManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 420`** (1 nodes): `RankingManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 421`** (1 nodes): `Relational`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 422`** (1 nodes): `RematchManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 423`** (1 nodes): `ReportData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 424`** (1 nodes): `return`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 425`** (1 nodes): `RoleFlag`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 426`** (1 nodes): `RtpGui`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 427`** (1 nodes): `Runnable`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 428`** (1 nodes): `SavedLocation`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 429`** (1 nodes): `Scoreboard`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 430`** (1 nodes): `ServerKitData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 431`** (1 nodes): `ShardShopManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 432`** (1 nodes): `ShardsManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 433`** (1 nodes): `ShopItem`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 434`** (1 nodes): `SlimeLoader`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 435`** (1 nodes): `SlimePlugin`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 436`** (1 nodes): `SlimeWorld`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 437`** (1 nodes): `SocialManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 438`** (1 nodes): `SpamEntry`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 439`** (1 nodes): `SpectateData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 440`** (1 nodes): `SpectateManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 441`** (1 nodes): `StaffManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 442`** (1 nodes): `Status`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 443`** (1 nodes): `StoreCommandManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 444`** (1 nodes): `StoreMessageManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 445`** (1 nodes): `StoreModule`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 446`** (1 nodes): `Table`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 447`** (1 nodes): `TagsManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 448`** (1 nodes): `Team`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 449`** (1 nodes): `TeamLevel`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 450`** (1 nodes): `TeamManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 451`** (1 nodes): `TeamRole`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 452`** (1 nodes): `TeleportManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 453`** (1 nodes): `ThemeManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 454`** (1 nodes): `TickListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 455`** (1 nodes): `TickManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 456`** (1 nodes): `TierProgress`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 457`** (1 nodes): `TierState`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 458`** (1 nodes): `Timestamp`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 459`** (1 nodes): `TpaManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 460`** (1 nodes): `TpaRequest`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 461`** (1 nodes): `VersionMigration`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 462`** (1 nodes): `VisualManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 463`** (1 nodes): `VoteModule`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 464`** (1 nodes): `WandManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 465`** (1 nodes): `WarpsManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 466`** (1 nodes): `WarrantManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 467`** (1 nodes): `WebSocket`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 468`** (1 nodes): `WorldGuardHook`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 469`** (1 nodes): `WorldManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 470`** (1 nodes): `Zone`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 471`** (1 nodes): `ZoneManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 472`** (1 nodes): `ZonePortalManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `ConfigManager` connect `Community 7` to `Community 21`, `Community 14`, `Community 65`, `Community 92`, `Community 100`, `Community 176`, `Community 284`, `Community 285`, `Community 95`, `Community 1`?**
  _High betweenness centrality (0.043) - this node is a cross-community bridge._
- **Why does `DatabaseManager` connect `Community 2` to `Community 3`, `Community 95`, `Community 1`, `Community 206`?**
  _High betweenness centrality (0.035) - this node is a cross-community bridge._
- **Why does `BharatLogin` connect `Community 6` to `Community 3`, `Community 66`, `Community 76`, `Community 39`, `Community 1`, `Community 22`, `Community 84`, `Community 123`?**
  _High betweenness centrality (0.024) - this node is a cross-community bridge._
- **What connects `mcp-remote`, `uvx`, `serena-mcp-server` to the rest of the system?**
  _208 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Community 0` be split into smaller, more focused modules?**
  _Cohesion score 0.027440904419321687 - nodes in this community are weakly interconnected._
- **Should `Community 1` be split into smaller, more focused modules?**
  _Cohesion score 0.033438237608182535 - nodes in this community are weakly interconnected._
- **Should `Community 2` be split into smaller, more focused modules?**
  _Cohesion score 0.05318491032776747 - nodes in this community are weakly interconnected._