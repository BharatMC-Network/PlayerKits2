# Graph Report - .  (2026-11-12)

## Corpus Check
- Large corpus: 3025 files · ~3,937,497 words. Semantic extraction will be expensive (many Claude tokens). Consider running on a subfolder, or use --no-semantic to run AST-only.

## Summary
- 5182 nodes · 9212 edges · 512 communities detected
- Extraction: 100% EXTRACTED · 0% INFERRED · 0% AMBIGUOUS · INFERRED: 26 edges (avg confidence: 0.5)
- Token cost: 0 input · 0 output
- Edge kinds: method: 3166 · calls: 1818 · imports: 1054 · MODIFIES: 1015 · contains: 758 · references: 546 · ON_BRANCH: 329 · PARENT_OF: 327 · rationale_for: 71 · implements: 54 · inherits: 45 · uses: 26 · requires_env: 3


## Input Scope
- Requested: auto
- Resolved: committed (source: default-auto)
- Included files: 3025 · Candidates: 27992
- Excluded: 43 untracked · 7411 ignored · 9 sensitive · 31 missing committed
- Recommendation: Use --scope all or graphify.yaml inputs.corpus for a knowledge-base folder.

## Graph Freshness
- Built from Git commit: `a9ff00c`
- Compare this hash to `git rev-parse HEAD` before trusting freshness-sensitive graph output.
## God Nodes (most connected - your core abstractions)
1. `ConfigManager` - 116 edges
2. `DatabaseManager` - 96 edges
3. `BharatLogin` - 69 edges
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

### Community 41 - "Community 41"
Cohesion: 0.09
Nodes (27): StitchMCP, npx, mcp-remote, serena, uvx, serena-mcp-server, context7, @upstash/context7-mcp (+19 more)

### Community 1 - "Community 1"
Cohesion: 0.03
Nodes (19): EnhancedApiClient, HttpClient, Gson, HeartbeatRequest, Logger, Pattern, ConfigKeys, JsonObject (+11 more)

### Community 43 - "Community 43"
Cohesion: 0.17
Nodes (25): isObject(), present(), walk(), collectRecursiveProperty(), collectBlockstateModels(), collectSounds(), flattenOptionalField(), collectNestedFeatureRefs() (+17 more)

### Community 249 - "Community 249"
Cohesion: 0.67
Nodes (2): createHandler(), main()

### Community 40 - "Community 40"
Cohesion: 0.14
Nodes (28): _normalize(), _suggest_terms(), _contains_phrase(), detect_domain(), _style_identity(), _load_rows_or_empty(), _project_row(), _valid_max_results() (+20 more)

### Community 61 - "Community 61"
Cohesion: 0.10
Nodes (7): BM25, BM25 ranking algorithm for text search, TestTokenizer, TestBm25CoreBehavior, TestPersistence, TestReasoningMatch, TestDiagnosticsContracts

### Community 90 - "Community 90"
Cohesion: 0.14
Nodes (14): _get_bm25(), _query_coverage(), _search_csv_detailed(), _search_csv(), _passes_threshold(), _rewrite_query_for_domain(), Lowercase, normalize synonyms, split, remove punctuation, filter stopwords, Build BM25 index from documents (+6 more)

### Community 177 - "Community 177"
Cohesion: 0.29
Nodes (8): _file_signature(), _load_csv_snapshot(), _load_csv(), _load_product_keywords(), _domain_keywords(), Return rows and the verified signature of the bytes they came from., Load CSV rows from a stable, signature-verified snapshot., Return high-signal product labels/aliases, never every corpus keyword.

### Community 222 - "Community 222"
Cohesion: 0.33
Nodes (6): _suggest_identities(), _row_identities(), _exact_row_identity(), Suggest complete public identities so a retry can bypass score thresholds., Return non-empty public identities from ordinary and alias fields., Return one row whose stable public identity exactly matches the query.

### Community 25 - "Community 25"
Cohesion: 0.07
Nodes (40): _relative_luminance(), _palette_is_dark(), _contrast_ratio(), _derive_dark_palette(), _select_palette_for_mode(), _mode_support_labels(), _button_outline_text_color(), hex_to_ansi() (+32 more)

### Community 54 - "Community 54"
Cohesion: 0.12
Nodes (13): _resolve_dial(), _filter_anti_patterns_for_mode(), DesignSystemGenerator, Bucket a 1-10 dial value into its tier config. Returns None if value is None., Drop "avoid dark mode" advice once dark mode is the resolved answer., Generates design system recommendations from aggregated searches., Load reasoning rules from CSV., Execute searches across multiple domains. (+5 more)

### Community 223 - "Community 223"
Cohesion: 0.33
Nodes (6): _style_is_dark_primary(), _query_wants_dark(), _resolve_color_mode(), True when a styles.csv row describes itself as dark-first., True when the query explicitly asks for a dark theme., Resolve the mode the rest of the output has to agree with.

### Community 197 - "Community 197"
Cohesion: 0.33
Nodes (5): parse_decision_rules(), _validate_action(), apply_decision_rules(), Parse the canonical condition -> action-array representation., Return deterministic mutations and an audit trail; never execute data.

### Community 323 - "Community 323"
Cohesion: 0.67
Nodes (2): format_output(), Format results for Claude consumption (token-optimized)

### Community 99 - "Community 99"
Cohesion: 0.31
Nodes (1): CatalogRefreshTest

### Community 198 - "Community 198"
Cohesion: 0.38
Nodes (3): _load_generator(), CatalogSummaryLineEndingsTest, Simulate a Windows checkout: the recorded hashes must still validate.

### Community 117 - "Community 117"
Cohesion: 0.15
Nodes (1): TestSearchDomains

### Community 116 - "Community 116"
Cohesion: 0.15
Nodes (1): TestDomainDetection

### Community 94 - "Community 94"
Cohesion: 0.19
Nodes (5): read_rows(), TestSemanticColors, TestAccessibilityGuidance, TestChartsTypographyAndIcons, TestCurrentReactGuidance

### Community 31 - "Community 31"
Cohesion: 0.10
Nodes (7): read_rows(), split_values(), style_identities(), TestStyleIdentityContract, TestReasoningContract, TestLandingAndStackContract, TestGeneratedCatalogContract

### Community 63 - "Community 63"
Cohesion: 0.09
Nodes (5): TestLuminance, TestModeResolution, TestAntiPatternGating, TestEndToEndCoherence, The exact reproduction from issue #428.

### Community 226 - "Community 226"
Cohesion: 0.33
Nodes (1): TestPaletteSelection

### Community 199 - "Community 199"
Cohesion: 0.29
Nodes (2): TestLightResultOutputCoherence, A light result that avoids dark mode must not also call dark "supported".

### Community 227 - "Community 227"
Cohesion: 0.53
Nodes (1): TestStackFlagWithDesignSystem

### Community 128 - "Community 128"
Cohesion: 0.21
Nodes (2): _rows(), TestNativeDesktopStackFreshness

### Community 95 - "Community 95"
Cohesion: 0.13
Nodes (3): TestMetricMath, TestFixtureValidation, TestThresholdGate

### Community 200 - "Community 200"
Cohesion: 0.38
Nodes (5): shipped_invocations(), resolve(), SkillScriptPathsTest, Every script invocation in the shipped skill markdown resolves from the skill di, Return (target, None) for a skill-relative path, or (None, reason).

### Community 129 - "Community 129"
Cohesion: 0.18
Nodes (2): read_rows(), TestStyleTaxonomy

### Community 152 - "Community 152"
Cohesion: 0.22
Nodes (3): read_rows(), TestTextLayoutRetrieval, TestTextLayoutDataContracts

### Community 105 - "Community 105"
Cohesion: 0.17
Nodes (2): _rows(), TestWebStackFreshness

### Community 24 - "Community 24"
Cohesion: 0.10
Nodes (41): _relative_luminance(), contrast_ratio(), _read_rows(), _check_file(), _split(), _valid_date(), _valid_confidence(), _check_style_contract() (+33 more)

### Community 146 - "Community 146"
Cohesion: 0.27
Nodes (1): MessageManager

### Community 137 - "Community 137"
Cohesion: 0.18
Nodes (1): PluginStatus

### Community 52 - "Community 52"
Cohesion: 0.10
Nodes (6): BharatSyncVelocity, ServiceLocator, DebugLogger, RedisSyncManager, ChannelIdentifier, ApiClient

### Community 80 - "Community 80"
Cohesion: 0.13
Nodes (6): ProxyServer, EmbeddedAuthServer, EventLoopGroup, Channel, ServerInfo, EmbeddedAuthCoordinator

### Community 20 - "Community 20"
Cohesion: 0.09
Nodes (17): MessageManager, Scheduler, CoinFlipPlugin, CoinFlip, PlayerAuthSuccessEvent, Player, PlayerLogoutEvent, PlayerRegisterEvent (+9 more)

### Community 64 - "Community 64"
Cohesion: 0.12
Nodes (5): BharatSyncVelocity, BMCVelocityCommand, ApiClient, ConnectionPoolManager, SecurityManager

### Community 109 - "Community 109"
Cohesion: 0.28
Nodes (1): BMCVCommand

### Community 22 - "Community 22"
Cohesion: 0.06
Nodes (13): FileConfiguration, AsyncSaver, SaveTask, SaveTask, PlayersConfigManager, CommonConfig, MainConfigManager, PlayerData (+5 more)

### Community 6 - "Community 6"
Cohesion: 0.03
Nodes (6): ConfigManager, ServerDetector, Settings, ConfigType, ConfigHandler, ConfigMigrator

### Community 131 - "Community 131"
Cohesion: 0.29
Nodes (1): ServerDetector

### Community 140 - "Community 140"
Cohesion: 0.31
Nodes (1): ServiceLocator

### Community 57 - "Community 57"
Cohesion: 0.13
Nodes (4): ErrorHandler, ErrorStats, getDescription(), ErrorStats

### Community 75 - "Community 75"
Cohesion: 0.15
Nodes (7): ConfigManager, DatabaseManager, BmcBountyPlugin, EconomyManager, BountyService, TrackingService, ContractService

### Community 189 - "Community 189"
Cohesion: 0.33
Nodes (1): ConnectionPoolManager

### Community 71 - "Community 71"
Cohesion: 0.10
Nodes (1): CommandJob

### Community 10 - "Community 10"
Cohesion: 0.04
Nodes (20): PlayerData, DonationWebhookListener, Listener, DecimalFormat, ReportCommand, PlayerListener, InventoryEditListener, OtherListener (+12 more)

### Community 14 - "Community 14"
Cohesion: 0.08
Nodes (4): CommandJobManager, CommandValidator, OfflinePlayerJob, OfflinePlayerJob

### Community 21 - "Community 21"
Cohesion: 0.07
Nodes (18): CommandJob, BharatSync, BMCCoinApiClient, CommandExecutor, TabCompleter, StaffProofCommand, VoteCommand, ApiException (+10 more)

### Community 205 - "Community 205"
Cohesion: 0.40
Nodes (2): ServerSwitchListener, CommandJobManager

### Community 125 - "Community 125"
Cohesion: 0.17
Nodes (1): MessageSender

### Community 23 - "Community 23"
Cohesion: 0.07
Nodes (4): VelocityMessageSender, MessageSender, MinecraftChannelIdentifier, BackendMessageSender

### Community 114 - "Community 114"
Cohesion: 0.18
Nodes (1): RedisSyncManager

### Community 119 - "Community 119"
Cohesion: 0.23
Nodes (3): StatefulRedisPubSubConnection, ScheduledTask, ClusterCoordinator

### Community 13 - "Community 13"
Cohesion: 0.06
Nodes (8): SecurityManager, SecureRandom, FailedAttempt, FailedAttempt, CoinFlipManager, JoinResult, JoinState, DatabaseRepository

### Community 17 - "Community 17"
Cohesion: 0.08
Nodes (1): DebugLogger

### Community 4 - "Community 4"
Cohesion: 0.04
Nodes (19): LegacyComponentSerializer, PlaceholderManager, DndCommand, SimpleCommand, BharatMCSocial, EmoteCommand, IgnoreCommand, IgnoreListCommand (+11 more)

### Community 73 - "Community 73"
Cohesion: 0.28
Nodes (1): MessageManager

### Community 130 - "Community 130"
Cohesion: 0.21
Nodes (1): BharatMCBanner

### Community 229 - "Community 229"
Cohesion: 0.40
Nodes (1): CommandValidator

### Community 245 - "Community 245"
Cohesion: 0.40
Nodes (1): ValidationResult

### Community 170 - "Community 170"
Cohesion: 0.25
Nodes (7): BackendMessageSender, DonationManager, KitIntegrationManager, ThreadManager, AsyncSaver, PlayerKits2Hook, PluginMessageListener

### Community 27 - "Community 27"
Cohesion: 0.06
Nodes (7): BharatSync, KitSyncManager, PinataManager, FoliaLib, BroadcastManager, BharatCoreHook, ExcellentCratesHook

### Community 91 - "Community 91"
Cohesion: 0.18
Nodes (9): JavaPlugin, CoinFlipPlugin, PluginConfig, EconomyHook, CoinFlipManager, GuiManager, CoinFlipApi, PluginScheduler (+1 more)

### Community 157 - "Community 157"
Cohesion: 0.25
Nodes (2): ComprehensivePlaceholderExpansion, LegacyPlaceholderExpansion

### Community 168 - "Community 168"
Cohesion: 0.39
Nodes (2): BharatMCAPI, BharatMCAPIImpl

### Community 44 - "Community 44"
Cohesion: 0.10
Nodes (7): VoteReminderManager, BharatMCVoteVelocity, VoteForwardConfig, VoteRedisManager, VotePartyCache, VoteForwardConfig, WebSocketClient

### Community 79 - "Community 79"
Cohesion: 0.17
Nodes (4): WrappedTask, BroadcastManager, MiniMessage, CachedEvent

### Community 247 - "Community 247"
Cohesion: 0.50
Nodes (1): BharatMCAPI

### Community 179 - "Community 179"
Cohesion: 0.29
Nodes (1): TransactionResult

### Community 28 - "Community 28"
Cohesion: 0.11
Nodes (1): BMCCommand

### Community 238 - "Community 238"
Cohesion: 0.60
Nodes (1): DonationManager

### Community 141 - "Community 141"
Cohesion: 0.27
Nodes (2): ApiException, Exception

### Community 187 - "Community 187"
Cohesion: 0.33
Nodes (1): InsufficientBalanceException

### Community 5 - "Community 5"
Cohesion: 0.09
Nodes (29): Method, KitScanner, NamespacedKey, ItemStack, Inventory, Color, PlayerKits2, KitItemManager (+21 more)

### Community 188 - "Community 188"
Cohesion: 0.43
Nodes (1): ExcellentCratesHook

### Community 174 - "Community 174"
Cohesion: 0.50
Nodes (1): PlayerKits2Hook

### Community 372 - "Community 372"
Cohesion: 1.00
Nodes (1): Constructor

### Community 160 - "Community 160"
Cohesion: 0.47
Nodes (1): BMCCoinApiClient

### Community 112 - "Community 112"
Cohesion: 0.19
Nodes (2): KitIntegrationManager, KitResult

### Community 82 - "Community 82"
Cohesion: 0.17
Nodes (2): KitSyncManager, KitScanner

### Community 163 - "Community 163"
Cohesion: 0.22
Nodes (1): OrderInfo

### Community 215 - "Community 215"
Cohesion: 0.40
Nodes (1): RedisManager

### Community 39 - "Community 39"
Cohesion: 0.15
Nodes (1): PinataConfigManager

### Community 72 - "Community 72"
Cohesion: 0.16
Nodes (4): PinataManager, PinataConfigManager, Llama, ReentrantLock

### Community 9 - "Community 9"
Cohesion: 0.07
Nodes (3): ComprehensivePlaceholderExpansion, CachedData, PlaceholderManager

### Community 65 - "Community 65"
Cohesion: 0.11
Nodes (7): Cache, SocialApiClient, FriendManager, JsonArray, IgnoreManager, MailManager, RateLimiter

### Community 289 - "Community 289"
Cohesion: 0.50
Nodes (1): AsyncHelper

### Community 329 - "Community 329"
Cohesion: 0.67
Nodes (1): LoggerUtil

### Community 74 - "Community 74"
Cohesion: 0.18
Nodes (1): MiniMessageUtil

### Community 292 - "Community 292"
Cohesion: 0.50
Nodes (1): PlayerUtil

### Community 244 - "Community 244"
Cohesion: 0.40
Nodes (1): ThreadManager

### Community 248 - "Community 248"
Cohesion: 0.50
Nodes (1): CoinFlipApi

### Community 181 - "Community 181"
Cohesion: 0.48
Nodes (1): CoinFlipCommand

### Community 70 - "Community 70"
Cohesion: 0.15
Nodes (1): PluginConfig

### Community 111 - "Community 111"
Cohesion: 0.17
Nodes (3): EconomyHook, Economy, DependencyManager

### Community 142 - "Community 142"
Cohesion: 0.22
Nodes (3): InventoryHolder, BountyMenuHolder, MenuType

### Community 143 - "Community 143"
Cohesion: 0.20
Nodes (2): CoinFlipHolder, GuiType

### Community 18 - "Community 18"
Cohesion: 0.11
Nodes (1): GuiManager

### Community 164 - "Community 164"
Cohesion: 0.28
Nodes (1): GuiListener

### Community 108 - "Community 108"
Cohesion: 0.15
Nodes (2): CoinFlip, CoinFlipStatus

### Community 219 - "Community 219"
Cohesion: 0.40
Nodes (1): BukkitSchedulerImpl

### Community 220 - "Community 220"
Cohesion: 0.33
Nodes (1): FoliaSchedulerImpl

### Community 241 - "Community 241"
Cohesion: 0.40
Nodes (1): PluginScheduler

### Community 34 - "Community 34"
Cohesion: 0.09
Nodes (12): BharatMCSocial, SocialConfig, ECDHKeyManager, FriendManager, IgnoreManager, MailManager, MessageRouter, PlayerCacheManager (+4 more)

### Community 42 - "Community 42"
Cohesion: 0.14
Nodes (1): SocialApiClient

### Community 110 - "Community 110"
Cohesion: 0.26
Nodes (1): FriendCommand

### Community 182 - "Community 182"
Cohesion: 0.52
Nodes (1): LinkCommand

### Community 156 - "Community 156"
Cohesion: 0.33
Nodes (1): MailCommand

### Community 206 - "Community 206"
Cohesion: 0.40
Nodes (1): StatusCommand

### Community 37 - "Community 37"
Cohesion: 0.07
Nodes (1): SocialConfig

### Community 92 - "Community 92"
Cohesion: 0.18
Nodes (5): ECDHKeyManager, KeyPairGenerator, KeyFactory, KeyPair, PublicKey

### Community 102 - "Community 102"
Cohesion: 0.21
Nodes (1): LangManager

### Community 203 - "Community 203"
Cohesion: 0.33
Nodes (2): PlayerConnectionListener, BharatPVP

### Community 83 - "Community 83"
Cohesion: 0.20
Nodes (1): MessageRouter

### Community 214 - "Community 214"
Cohesion: 0.53
Nodes (1): PlayerCacheManager

### Community 218 - "Community 218"
Cohesion: 0.33
Nodes (1): SocialEventEnvelope

### Community 11 - "Community 11"
Cohesion: 0.07
Nodes (10): SocialRedisManager, LinkCodeResult, RedisManager, RedisClient, RedisConnectionPool, StatefulRedisConnection, parse(), serialize() (+2 more)

### Community 0 - "Community 0"
Cohesion: 0.02
Nodes (155): 001b661 chore: update root repository with uncapped creator commission specs and submodule, 01912da Update bmc submodule: Generate Redeem Code title, 06ab01c chore(submodule): bump bmc submodule to include heap limit build fix, 0907cde chore: update bmc submodule for 3-tier social notification system, 0a3c249 chore: update bmc submodule for store order automated fulfillment steps, 0cf9f08 Update bmc submodule: unlinked topup orders on purchase, 0d9e022 fix(payment-status): update bmc submodule with polling and aligned failure state, 0e4edad chore(submodule): update bmc with simplified PayU topup and quick links (+147 more)

### Community 107 - "Community 107"
Cohesion: 0.20
Nodes (1): SocialStreamConsumer

### Community 230 - "Community 230"
Cohesion: 0.33
Nodes (1): VoteCommand

### Community 180 - "Community 180"
Cohesion: 0.29
Nodes (2): BharatMCVoteVelocity, VoteRedisManager

### Community 154 - "Community 154"
Cohesion: 0.29
Nodes (2): VoteReminderManager, ReminderMessage

### Community 3 - "Community 3"
Cohesion: 0.05
Nodes (50): BharatLogin, BaseAuthCommand, CrackedCommand, GlistCommand, LoginCommand, LogoutCommand, PremiumCommand, RegisterCommand (+42 more)

### Community 207 - "Community 207"
Cohesion: 0.33
Nodes (5): { Client, GatewayIntentBits, ActionRowBuilder, ButtonBuilder, ButtonStyle }, Redis, config, client, sub

### Community 7 - "Community 7"
Cohesion: 0.08
Nodes (13): BharatLogin, RedisManager, UserCommandRouter, AuthCommand, ServerAnalyticsTask, StoreSyncManager, PlayerTrackingListener, DiagnosticDisconnectListener (+5 more)

### Community 38 - "Community 38"
Cohesion: 0.13
Nodes (6): EmbeddedAuthServer, EmbeddedAuthChannelInitializer, ChannelInitializer, EmbeddedAuthCoordinator, PlayerLifecycleState, EmbeddedAuthSession

### Community 68 - "Community 68"
Cohesion: 0.13
Nodes (4): AntiVpnManager, CidrRange, CidrRange, InetAddress

### Community 69 - "Community 69"
Cohesion: 0.11
Nodes (3): BharatLoginAPI, BharatLoginProvider, BharatLoginProviderImpl

### Community 100 - "Community 100"
Cohesion: 0.13
Nodes (1): BharatLoginProvider

### Community 33 - "Community 33"
Cohesion: 0.13
Nodes (1): AuthCommand

### Community 234 - "Community 234"
Cohesion: 0.50
Nodes (1): BaseAuthCommand

### Community 235 - "Community 235"
Cohesion: 0.40
Nodes (1): UserCommandRouter

### Community 208 - "Community 208"
Cohesion: 0.47
Nodes (1): TwoFactorCommand

### Community 2 - "Community 2"
Cohesion: 0.05
Nodes (3): DatabaseManager, HikariDataSource, HikariConnection

### Community 138 - "Community 138"
Cohesion: 0.27
Nodes (2): RedisConnectionPool, AutoCloseable

### Community 8 - "Community 8"
Cohesion: 0.10
Nodes (30): ProtocolVersion, ScheduledFuture, MethodHandle, ByteBuf, AuthScene, GenerateDiagnosticImage, ProtocolAdapter, ProtocolAdapterRegistry (+22 more)

### Community 56 - "Community 56"
Cohesion: 0.16
Nodes (1): EmbeddedAuthPacketCodec

### Community 15 - "Community 15"
Cohesion: 0.07
Nodes (4): EmbeddedAuthSession, ChannelInboundHandlerAdapter, State, AuthState

### Community 232 - "Community 232"
Cohesion: 0.60
Nodes (2): MinecraftFrameDecoder, ByteToMessageDecoder

### Community 239 - "Community 239"
Cohesion: 0.60
Nodes (2): MinecraftFrameEncoder, MessageToByteEncoder

### Community 122 - "Community 122"
Cohesion: 0.20
Nodes (1): PacketReader

### Community 97 - "Community 97"
Cohesion: 0.17
Nodes (1): PacketWriter

### Community 98 - "Community 98"
Cohesion: 0.13
Nodes (3): AuthPresentationManager, AuthState(), getFilename()

### Community 217 - "Community 217"
Cohesion: 0.60
Nodes (1): GenerateAuthImages

### Community 319 - "Community 319"
Cohesion: 0.67
Nodes (1): MapPalette

### Community 19 - "Community 19"
Cohesion: 0.06
Nodes (1): AbstractProtocolAdapter

### Community 89 - "Community 89"
Cohesion: 0.11
Nodes (1): ClassicProtocolAdapter

### Community 86 - "Community 86"
Cohesion: 0.11
Nodes (2): AbstractProtocolAdapter, LegacyProtocolAdapter

### Community 59 - "Community 59"
Cohesion: 0.08
Nodes (1): Config1202ProtocolAdapter

### Community 60 - "Community 60"
Cohesion: 0.08
Nodes (1): Config1205ProtocolAdapter

### Community 53 - "Community 53"
Cohesion: 0.08
Nodes (1): Modern12111ProtocolAdapter

### Community 36 - "Community 36"
Cohesion: 0.07
Nodes (1): Modern1212ProtocolAdapter

### Community 46 - "Community 46"
Cohesion: 0.11
Nodes (1): Modern26xProtocolAdapter

### Community 62 - "Community 62"
Cohesion: 0.11
Nodes (1): PreConfigProtocolAdapter

### Community 195 - "Community 195"
Cohesion: 0.43
Nodes (1): PresentationPacketBuilder

### Community 16 - "Community 16"
Cohesion: 0.04
Nodes (1): ProtocolAdapter

### Community 193 - "Community 193"
Cohesion: 0.52
Nodes (1): PlayerTrackingListener

### Community 171 - "Community 171"
Cohesion: 0.25
Nodes (2): ServerAnalyticsTask, ConcurrentLinkedQueue

### Community 225 - "Community 225"
Cohesion: 0.33
Nodes (1): StoreSyncManager

### Community 201 - "Community 201"
Cohesion: 0.29
Nodes (1): AuthDebug

### Community 55 - "Community 55"
Cohesion: 0.14
Nodes (3): AuthUtils, Argon2, ThreadPoolExecutor

### Community 290 - "Community 290"
Cohesion: 0.50
Nodes (1): CancellableTask

### Community 293 - "Community 293"
Cohesion: 0.83
Nodes (1): RedirectUtil

### Community 330 - "Community 330"
Cohesion: 0.67
Nodes (1): RedisNumberUtils

### Community 196 - "Community 196"
Cohesion: 0.38
Nodes (1): ProtocolCompatibilityInspectionTest

### Community 151 - "Community 151"
Cohesion: 0.24
Nodes (1): ExternalLimboRoutingTest

### Community 76 - "Community 76"
Cohesion: 0.22
Nodes (2): BountyCommand, Cooldowns

### Community 45 - "Community 45"
Cohesion: 0.08
Nodes (1): Settings

### Community 237 - "Community 237"
Cohesion: 0.50
Nodes (1): ContractService

### Community 212 - "Community 212"
Cohesion: 0.53
Nodes (1): CombatListener

### Community 104 - "Community 104"
Cohesion: 0.13
Nodes (1): Bounty

### Community 148 - "Community 148"
Cohesion: 0.20
Nodes (1): Contract

### Community 176 - "Community 176"
Cohesion: 0.25
Nodes (1): DailyMission

### Community 93 - "Community 93"
Cohesion: 0.12
Nodes (1): HunterStats

### Community 165 - "Community 165"
Cohesion: 0.28
Nodes (1): BountyExpansion

### Community 50 - "Community 50"
Cohesion: 0.12
Nodes (1): BountyService

### Community 155 - "Community 155"
Cohesion: 0.28
Nodes (2): TrackingService, BossBar

### Community 243 - "Community 243"
Cohesion: 0.40
Nodes (1): Cooldowns

### Community 291 - "Community 291"
Cohesion: 0.50
Nodes (1): Items

### Community 166 - "Community 166"
Cohesion: 0.25
Nodes (1): Scheduler

### Community 228 - "Community 228"
Cohesion: 0.40
Nodes (1): Text

### Community 78 - "Community 78"
Cohesion: 0.19
Nodes (1): MainCommand

### Community 30 - "Community 30"
Cohesion: 0.08
Nodes (11): PlayerKits2, KitsManager, DependencyManager, ConfigsManager, NMSManager, UpdateCheckerManager, VerifyManager, MigrationManager (+3 more)

### Community 115 - "Community 115"
Cohesion: 0.27
Nodes (3): ServerVersion, NMSManager, Version

### Community 190 - "Community 190"
Cohesion: 0.38
Nodes (2): InventoryManager, InventoryRequirementsManager

### Community 185 - "Community 185"
Cohesion: 0.43
Nodes (2): InventoryEditManager, InventoryEditPositionManager

### Community 169 - "Community 169"
Cohesion: 0.25
Nodes (1): ExpansionPlayerKits

### Community 121 - "Community 121"
Cohesion: 0.17
Nodes (4): ConfigsManager, KitsConfigManager, MessagesConfigManager, InventoryConfigManager

### Community 158 - "Community 158"
Cohesion: 0.31
Nodes (1): DataFolderConfigManager

### Community 159 - "Community 159"
Cohesion: 0.47
Nodes (1): InventoryConfigManager

### Community 81 - "Community 81"
Cohesion: 0.13
Nodes (3): KitsConfigManager, DataFolderConfigManager, PlayersConfigManager

### Community 183 - "Community 183"
Cohesion: 0.52
Nodes (1): MessagesConfigManager

### Community 147 - "Community 147"
Cohesion: 0.24
Nodes (1): CommonConfig

### Community 132 - "Community 132"
Cohesion: 0.24
Nodes (2): MySQLConnection, HikariConnection

### Community 287 - "Community 287"
Cohesion: 1.00
Nodes (1): TitleAPI

### Community 77 - "Community 77"
Cohesion: 0.15
Nodes (2): InventoryManager, InventoryRequirementsManager

### Community 175 - "Community 175"
Cohesion: 0.25
Nodes (1): KitItemManager

### Community 103 - "Community 103"
Cohesion: 0.22
Nodes (1): KitsManager

### Community 84 - "Community 84"
Cohesion: 0.11
Nodes (1): MessagesManager

### Community 213 - "Community 213"
Cohesion: 0.40
Nodes (1): MigrationManager

### Community 67 - "Community 67"
Cohesion: 0.16
Nodes (1): PlayerDataManager

### Community 267 - "Community 267"
Cohesion: 0.50
Nodes (1): UpdateCheckerManager

### Community 35 - "Community 35"
Cohesion: 0.08
Nodes (9): VerifyManager, PKBaseError, PKInvalidItem, PKInventoryDefaultNotExistsError, PKInventoryInvalidKitError, PKInventoryInvalidSlotError, PKInventoryNotExistsError, PKKitActionError (+1 more)

### Community 12 - "Community 12"
Cohesion: 0.06
Nodes (15): Metrics, MetricsBase, MetricsBase, JsonObjectBuilder, CustomChart, CustomChart, SingleLineChart, DrilldownPie (+7 more)

### Community 32 - "Community 32"
Cohesion: 0.11
Nodes (7): InventoryEditActionsEditManager, InventoryEditActionsManager, InventoryEditManager, InventoryEditDisplayManager, InventoryEditKitItemsManager, InventoryEditPositionManager, InventoryEditRequirementsManager

### Community 133 - "Community 133"
Cohesion: 0.33
Nodes (2): InventoryEditActionsManager, InventoryEditActionsEditManager

### Community 184 - "Community 184"
Cohesion: 0.52
Nodes (1): InventoryEditDisplayManager

### Community 173 - "Community 173"
Cohesion: 0.46
Nodes (1): InventoryEditKitItemsManager

### Community 186 - "Community 186"
Cohesion: 0.52
Nodes (1): InventoryEditRequirementsManager

### Community 26 - "Community 26"
Cohesion: 0.07
Nodes (1): Kit

### Community 136 - "Community 136"
Cohesion: 0.18
Nodes (1): KitAction

### Community 126 - "Community 126"
Cohesion: 0.17
Nodes (1): KitRequirements

### Community 85 - "Community 85"
Cohesion: 0.15
Nodes (1): PlayerData

### Community 149 - "Community 149"
Cohesion: 0.20
Nodes (1): PlayerDataKit

### Community 144 - "Community 144"
Cohesion: 0.20
Nodes (1): GiveKitInstructions

### Community 209 - "Community 209"
Cohesion: 0.33
Nodes (1): KitPosition

### Community 210 - "Community 210"
Cohesion: 0.33
Nodes (1): KitVariable

### Community 145 - "Community 145"
Cohesion: 0.20
Nodes (1): PlayerKitsMessageResult

### Community 211 - "Community 211"
Cohesion: 0.33
Nodes (1): UpdateCheckerResult

### Community 123 - "Community 123"
Cohesion: 0.17
Nodes (1): InventoryPlayer

### Community 106 - "Community 106"
Cohesion: 0.14
Nodes (1): ItemKitInventory

### Community 124 - "Community 124"
Cohesion: 0.18
Nodes (1): KitInventory

### Community 29 - "Community 29"
Cohesion: 0.05
Nodes (7): KitItem, KitItemPotionData, KitItemFireworkData, KitItemBannerData, KitItemBookData, KitItemTrimData, KitItemCustomModelComponentData

### Community 191 - "Community 191"
Cohesion: 0.29
Nodes (1): KitItemBannerData

### Community 134 - "Community 134"
Cohesion: 0.18
Nodes (1): KitItemBookData

### Community 135 - "Community 135"
Cohesion: 0.18
Nodes (1): KitItemCustomModelComponentData

### Community 161 - "Community 161"
Cohesion: 0.22
Nodes (1): KitItemFireworkData

### Community 113 - "Community 113"
Cohesion: 0.15
Nodes (1): KitItemPotionData

### Community 162 - "Community 162"
Cohesion: 0.22
Nodes (1): KitItemSkullData

### Community 192 - "Community 192"
Cohesion: 0.29
Nodes (1): KitItemTrimData

### Community 294 - "Community 294"
Cohesion: 0.50
Nodes (1): PKBaseError

### Community 242 - "Community 242"
Cohesion: 0.40
Nodes (1): PlayerDataSaveTask

### Community 153 - "Community 153"
Cohesion: 0.22
Nodes (1): ActionUtils

### Community 167 - "Community 167"
Cohesion: 0.22
Nodes (1): InventoryItem

### Community 47 - "Community 47"
Cohesion: 0.09
Nodes (1): ItemUtils

### Community 118 - "Community 118"
Cohesion: 0.15
Nodes (1): MiniMessageUtils

### Community 178 - "Community 178"
Cohesion: 0.25
Nodes (1): OtherUtils

### Community 202 - "Community 202"
Cohesion: 0.29
Nodes (1): PlayerUtils

### Community 231 - "Community 231"
Cohesion: 0.33
Nodes (1): Version

### Community 87 - "Community 87"
Cohesion: 0.11
Nodes (12): { NodeSSH }, ssh, { NodeSSH }, 0eec5ba chore: update bmc submodule (lightweight forum pages), 0f3e0d7 chore: update bmc submodule with wallet history credit/debit sign fix, 210c25a ci: pre-install in-house bharatmc-login dependency into local maven repo before building BharatMCSocial, 570be60 chore: update bmc submodule with LuckPerms forum ranks and sync graphify, 6041193 fix(build): run entire pipeline on Java 25 required by velocityctd 4.1.2 snapshots (+4 more)

### Community 51 - "Community 51"
Cohesion: 0.08
Nodes (8): fs, content, { NodeSSH }, { NodeSSH }, { NodeSSH }, { NodeSSH }, sharp, 9265454 feat(store): debounce reward reminders, add interactive cross-server card, and live waiting badge

### Community 246 - "Community 246"
Cohesion: 0.50
Nodes (2): { PrismaClient }, p

### Community 233 - "Community 233"
Cohesion: 0.40
Nodes (3): { chromium }, path, fs

### Community 250 - "Community 250"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 251 - "Community 251"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 252 - "Community 252"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 253 - "Community 253"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 254 - "Community 254"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 296 - "Community 296"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 297 - "Community 297"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 298 - "Community 298"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 255 - "Community 255"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 204 - "Community 204"
Cohesion: 0.33
Nodes (4): fs, path, allFiles, problematic

### Community 299 - "Community 299"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 300 - "Community 300"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 301 - "Community 301"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 256 - "Community 256"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 302 - "Community 302"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 303 - "Community 303"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 257 - "Community 257"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 258 - "Community 258"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 259 - "Community 259"
Cohesion: 0.50
Nodes (2): { PrismaClient }, p

### Community 260 - "Community 260"
Cohesion: 0.50
Nodes (2): { PrismaClient }, p

### Community 304 - "Community 304"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 262 - "Community 262"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 261 - "Community 261"
Cohesion: 0.50
Nodes (3): { Client }, fs, conn

### Community 305 - "Community 305"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 309 - "Community 309"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 306 - "Community 306"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 307 - "Community 307"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 308 - "Community 308"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 310 - "Community 310"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 263 - "Community 263"
Cohesion: 0.50
Nodes (3): fs, content, checkoutIdx

### Community 311 - "Community 311"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 312 - "Community 312"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 66 - "Community 66"
Cohesion: 0.09
Nodes (20): { NodeSSH }, path, 0656f0a chore(submodule): update bmc pointer with og whitelist fix, 109e09f chore(submodule): bump bmc pointer to ac6efadc (Minecraft chest GUI), 29a7478 chore(submodule): bump Bharat-core with /dailyrewards command alias, 3165132 chore(submodule): bump bmc pointer to 529eddea, 7464fb0 chore(submodule): bump Bharat-core with Location import fix, 771d2cf chore(submodule): bump Bharat-core with H2 SQL syntax fix for getUUIDFromName (+12 more)

### Community 313 - "Community 313"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 264 - "Community 264"
Cohesion: 0.50
Nodes (2): fs, path

### Community 314 - "Community 314"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 265 - "Community 265"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 315 - "Community 315"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 266 - "Community 266"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 316 - "Community 316"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 318 - "Community 318"
Cohesion: 0.67
Nodes (2): fs, content

### Community 150 - "Community 150"
Cohesion: 0.20
Nodes (9): fs, content, isCRLF, lines, refIdx, effectIdx, handleIdx, catchOrderIdx (+1 more)

### Community 194 - "Community 194"
Cohesion: 0.29
Nodes (6): fs, content, isCRLF, lines, discountSpanIdx, payBtnIconsIdx

### Community 127 - "Community 127"
Cohesion: 0.17
Nodes (11): fs, content, isCRLF, lines, checkStartIdx, deductStartIdx, lockLineIdx, updateResIdx (+3 more)

### Community 240 - "Community 240"
Cohesion: 0.40
Nodes (4): fs, content, isCRLF, lines

### Community 216 - "Community 216"
Cohesion: 0.33
Nodes (5): fs, content, isCRLF, lines, idx

### Community 268 - "Community 268"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 320 - "Community 320"
Cohesion: 0.67
Nodes (1): { Client }

### Community 269 - "Community 269"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 321 - "Community 321"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 322 - "Community 322"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 270 - "Community 270"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 271 - "Community 271"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 272 - "Community 272"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 273 - "Community 273"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 274 - "Community 274"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 275 - "Community 275"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 276 - "Community 276"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 277 - "Community 277"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 278 - "Community 278"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 279 - "Community 279"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 120 - "Community 120"
Cohesion: 0.17
Nodes (6): { NodeSSH }, path, { NodeSSH }, { NodeSSH }, path, cff486a feat(perks): add zero-lag /getpos, /kittycannon, /fireball, /beezooka, and /smithtable alias

### Community 280 - "Community 280"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 221 - "Community 221"
Cohesion: 0.33
Nodes (4): fs, path, emblemB64, slotItems

### Community 281 - "Community 281"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 282 - "Community 282"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 224 - "Community 224"
Cohesion: 0.33
Nodes (5): fs, path, args, openspecDir, changesDir

### Community 324 - "Community 324"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 325 - "Community 325"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 283 - "Community 283"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 284 - "Community 284"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 285 - "Community 285"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 286 - "Community 286"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 326 - "Community 326"
Cohesion: 0.67
Nodes (1): { NodeSSH }

### Community 327 - "Community 327"
Cohesion: 0.67
Nodes (2): fs, content

### Community 328 - "Community 328"
Cohesion: 0.67
Nodes (2): fs, content

### Community 288 - "Community 288"
Cohesion: 0.50
Nodes (2): { NodeSSH }, path

### Community 236 - "Community 236"
Cohesion: 0.40
Nodes (3): { NodeSSH }, path, 13fe33d chore: update bharatmc-docs and submodule pointers

### Community 101 - "Community 101"
Cohesion: 0.26
Nodes (15): 042e133 Add Data Import/Export feature, 20388cb fix: add SchedulerUtil.BCTask nested shim for binary compat with BMCAuction, 2bd990c revert: remove SchedulerUtil BCTask shim (not needed), 3110073 fix: team getBaseLimit uses correct config key 'default-max-members' (was 'max-members' which didnt exist), 6907bc2 feat: shortlink redirection system and admin manager for bmc.best, 9b76097 fix: all staff/perk commands accept CommandSender - console can now run heal,feed,fly,vanish,flyspeed,walkspeed,freeze,unfreeze,burn,ext,god,ci, a3d4290 Sync: SEO improvements and various plugin updates, a7f86cd Permanent backup of BharatMC V5.0 (+7 more)

### Community 48 - "Community 48"
Cohesion: 0.08
Nodes (26): 0454170 chore(submodule): update Bharat-core submodule pointer, 0b67c5a chore(submodule): update bmc pointer with 27-slot full chest GUI, 0d280e4 chore(submodule): bump Bharat-core with interactive /showitem, /showinv, /showender chat system, 0ec74bf chore(submodule): update bmc pointer with ultra-fast OG generator, 322bc43 chore(graph): update engram for instant TicketWebBridge startup, 371ca47 chore(submodule): update bmc pointer with topup.png endpoint, 40efca3 chore(graph): update engram & bmc submodule for phase 2 real-time ticketing UX, 4a2c580 chore(submodule): update bmc pointer with universal dynamic og engine (+18 more)

### Community 49 - "Community 49"
Cohesion: 0.08
Nodes (26): 1262510 chore(submodules): update Bharat-core submodule pointer to 39aab5e, 139eb4e fix(voteparty): update submodules for unified vote party handling, 1dccd5f chore(submodule): update bmc pointer to 2353d4d4 and add performance engineering skill, 464c847 feat: integrate blinkit-grade sales analytics dashboard into BharatMC, 4a083ee chore(submodules): update Bharat-core submodule pointer to d1521f5, 4fbd2f4 refactor(antiexploit): update Bharat-core submodule pointer, 5661f82 chore(submodule): update bmc pointer to 4e53f1e3, 5c8c813 fix: resolve lower-resolution horizontal scrolling and mobile toast overflow (+18 more)

### Community 139 - "Community 139"
Cohesion: 0.20
Nodes (10): 56d68d5 chore: update bmc submodule with numeric product_id fixes, b404a0a chore: update bmc submodule with LoginPage fix, fbbca45 chore: update bmc submodule with logged-in cart fixes, 347fb9e chore: update bmc submodule reference with store fix and view on store button, cfe2dc1 chore: update bmc submodule to include cart and checkout fixes, 7d33071 fix(sync): include connected player details per server in Velocity telemetry, 8aa821c Fix ServerPreConnectEvent bypassing auth-limbo-dummy, c348095 update(bmc): sync live player count real-time graph feature (+2 more)

### Community 381 - "Community 381"
Cohesion: 1.00
Nodes (1): RFC-5903

### Community 379 - "Community 379"
Cohesion: 1.00
Nodes (1): CustomItemService

### Community 386 - "Community 386"
Cohesion: 1.00
Nodes (1): ExpirationTracker

### Community 351 - "Community 351"
Cohesion: 1.00
Nodes (1): BMCToolsPlugin

### Community 452 - "Community 452"
Cohesion: 1.00
Nodes (1): PendingThrow

### Community 390 - "Community 390"
Cohesion: 1.00
Nodes (1): FlightState

### Community 349 - "Community 349"
Cohesion: 1.00
Nodes (1): BlockFace

### Community 424 - "Community 424"
Cohesion: 1.00
Nodes (1): MalwareScannerManager

### Community 506 - "Community 506"
Cohesion: 1.00
Nodes (1): TpaManager

### Community 401 - "Community 401"
Cohesion: 1.00
Nodes (1): HomesManager

### Community 516 - "Community 516"
Cohesion: 1.00
Nodes (1): WorldManager

### Community 512 - "Community 512"
Cohesion: 1.00
Nodes (1): WarpsManager

### Community 359 - "Community 359"
Cohesion: 1.00
Nodes (1): ChatColorManager

### Community 478 - "Community 478"
Cohesion: 1.00
Nodes (1): ShardShopManager

### Community 380 - "Community 380"
Cohesion: 1.00
Nodes (1): DailyRewardManager

### Community 497 - "Community 497"
Cohesion: 1.00
Nodes (1): TeamManager

### Community 494 - "Community 494"
Cohesion: 1.00
Nodes (1): TagsManager

### Community 438 - "Community 438"
Cohesion: 1.00
Nodes (1): NameColorManager

### Community 394 - "Community 394"
Cohesion: 1.00
Nodes (1): GlowManager

### Community 409 - "Community 409"
Cohesion: 1.00
Nodes (1): JailManager

### Community 355 - "Community 355"
Cohesion: 1.00
Nodes (1): BungeeChannelListener

### Community 357 - "Community 357"
Cohesion: 1.00
Nodes (1): CacheManager

### Community 459 - "Community 459"
Cohesion: 1.00
Nodes (1): ProfileManager

### Community 343 - "Community 343"
Cohesion: 1.00
Nodes (1): AuditManager

### Community 432 - "Community 432"
Cohesion: 1.00
Nodes (1): ModerationManager

### Community 367 - "Community 367"
Cohesion: 1.00
Nodes (1): CommandGuardManager

### Community 488 - "Community 488"
Cohesion: 1.00
Nodes (1): StaffManager

### Community 378 - "Community 378"
Cohesion: 1.00
Nodes (1): CustomCommandManager

### Community 338 - "Community 338"
Cohesion: 1.00
Nodes (1): AFKManager

### Community 484 - "Community 484"
Cohesion: 1.00
Nodes (1): SocialManager

### Community 392 - "Community 392"
Cohesion: 1.00
Nodes (1): FreezeManager

### Community 479 - "Community 479"
Cohesion: 1.00
Nodes (1): ShardsManager

### Community 340 - "Community 340"
Cohesion: 1.00
Nodes (1): AFKZoneManager

### Community 440 - "Community 440"
Cohesion: 1.00
Nodes (1): NickManager

### Community 499 - "Community 499"
Cohesion: 1.00
Nodes (1): TeleportManager

### Community 441 - "Community 441"
Cohesion: 1.00
Nodes (1): NightVisionManager

### Community 487 - "Community 487"
Cohesion: 1.00
Nodes (1): SpectateManager

### Community 454 - "Community 454"
Cohesion: 1.00
Nodes (1): PerkCooldownManager

### Community 365 - "Community 365"
Cohesion: 1.00
Nodes (1): CombatManager

### Community 515 - "Community 515"
Cohesion: 1.00
Nodes (1): WorldGuardHook

### Community 395 - "Community 395"
Cohesion: 1.00
Nodes (1): GodManager

### Community 391 - "Community 391"
Cohesion: 1.00
Nodes (1): FlyManager

### Community 500 - "Community 500"
Cohesion: 1.00
Nodes (1): ThemeManager

### Community 490 - "Community 490"
Cohesion: 1.00
Nodes (1): StoreCommandManager

### Community 453 - "Community 453"
Cohesion: 1.00
Nodes (1): PerkCommands

### Community 363 - "Community 363"
Cohesion: 1.00
Nodes (1): CoinShopManager

### Community 364 - "Community 364"
Cohesion: 1.00
Nodes (1): CoinShopMessageListener

### Community 416 - "Community 416"
Cohesion: 1.00
Nodes (1): Lamp

### Community 354 - "Community 354"
Cohesion: 1.00
Nodes (1): BukkitCommandActor

### Community 492 - "Community 492"
Cohesion: 1.00
Nodes (1): StoreModule

### Community 510 - "Community 510"
Cohesion: 1.00
Nodes (1): VoteModule

### Community 491 - "Community 491"
Cohesion: 1.00
Nodes (1): StoreMessageManager

### Community 337 - "Community 337"
Cohesion: 1.00
Nodes (1): ActivePrompt

### Community 345 - "Community 345"
Cohesion: 1.00
Nodes (1): BaseMenu

### Community 362 - "Community 362"
Cohesion: 1.00
Nodes (1): CoinShopItem

### Community 361 - "Community 361"
Cohesion: 1.00
Nodes (1): CoinShopCategory

### Community 451 - "Community 451"
Cohesion: 1.00
Nodes (1): PendingPurchase

### Community 400 - "Community 400"
Cohesion: 1.00
Nodes (1): HomeSlot

### Community 408 - "Community 408"
Cohesion: 1.00
Nodes (1): JailedPlayer

### Community 468 - "Community 468"
Cohesion: 1.00
Nodes (1): Relational

### Community 446 - "Community 446"
Cohesion: 1.00
Nodes (1): org

### Community 429 - "Community 429"
Cohesion: 1.00
Nodes (1): messaging

### Community 339 - "Community 339"
Cohesion: 1.00
Nodes (1): AFKRegion

### Community 496 - "Community 496"
Cohesion: 1.00
Nodes (1): TeamLevel

### Community 417 - "Community 417"
Cohesion: 1.00
Nodes (1): LandsHelper

### Community 476 - "Community 476"
Cohesion: 1.00
Nodes (1): Scoreboard

### Community 461 - "Community 461"
Cohesion: 1.00
Nodes (1): PublicHome

### Community 407 - "Community 407"
Cohesion: 1.00
Nodes (1): Jail

### Community 419 - "Community 419"
Cohesion: 1.00
Nodes (1): LandsIntegrationHandler

### Community 418 - "Community 418"
Cohesion: 1.00
Nodes (1): LandsIntegration

### Community 472 - "Community 472"
Cohesion: 1.00
Nodes (1): RoleFlag

### Community 485 - "Community 485"
Cohesion: 1.00
Nodes (1): SpamEntry

### Community 470 - "Community 470"
Cohesion: 1.00
Nodes (1): ReportData

### Community 480 - "Community 480"
Cohesion: 1.00
Nodes (1): ShopItem

### Community 486 - "Community 486"
Cohesion: 1.00
Nodes (1): SpectateData

### Community 393 - "Community 393"
Cohesion: 1.00
Nodes (1): GameMode

### Community 495 - "Community 495"
Cohesion: 1.00
Nodes (1): Team

### Community 498 - "Community 498"
Cohesion: 1.00
Nodes (1): TeamRole

### Community 427 - "Community 427"
Cohesion: 1.00
Nodes (1): MemberStats

### Community 475 - "Community 475"
Cohesion: 1.00
Nodes (1): SavedLocation

### Community 474 - "Community 474"
Cohesion: 1.00
Nodes (1): Runnable

### Community 507 - "Community 507"
Cohesion: 1.00
Nodes (1): TpaRequest

### Community 505 - "Community 505"
Cohesion: 1.00
Nodes (1): Timestamp

### Community 489 - "Community 489"
Cohesion: 1.00
Nodes (1): Status

### Community 502 - "Community 502"
Cohesion: 1.00
Nodes (1): TickManager

### Community 335 - "Community 335"
Cohesion: 1.00
Nodes (1): ActionManager

### Community 402 - "Community 402"
Cohesion: 1.00
Nodes (1): HooksManager

### Community 368 - "Community 368"
Cohesion: 1.00
Nodes (1): CommandManager

### Community 447 - "Community 447"
Cohesion: 1.00
Nodes (1): PaperCommandManager

### Community 373 - "Community 373"
Cohesion: 1.00
Nodes (1): CooldownManager

### Community 435 - "Community 435"
Cohesion: 1.00
Nodes (1): ModuleManager

### Community 334 - "Community 334"
Cohesion: 1.00
Nodes (1): Action

### Community 434 - "Community 434"
Cohesion: 1.00
Nodes (1): Module

### Community 376 - "Community 376"
Cohesion: 1.00
Nodes (1): CustomCommand

### Community 369 - "Community 369"
Cohesion: 1.00
Nodes (1): CommandsManager

### Community 370 - "Community 370"
Cohesion: 1.00
Nodes (1): CommandsManagerRegistration

### Community 344 - "Community 344"
Cohesion: 1.00
Nodes (1): BaseCommand

### Community 377 - "Community 377"
Cohesion: 1.00
Nodes (1): CustomCommandHandler

### Community 508 - "Community 508"
Cohesion: 1.00
Nodes (1): VersionMigration

### Community 430 - "Community 430"
Cohesion: 1.00
Nodes (1): MigrationFunction

### Community 371 - "Community 371"
Cohesion: 1.00
Nodes (1): Comparable

### Community 493 - "Community 493"
Cohesion: 1.00
Nodes (1): Table

### Community 374 - "Community 374"
Cohesion: 1.00
Nodes (1): CooldownType

### Community 457 - "Community 457"
Cohesion: 1.00
Nodes (1): PluginHook

### Community 399 - "Community 399"
Cohesion: 1.00
Nodes (1): HeadHook

### Community 398 - "Community 398"
Cohesion: 1.00
Nodes (1): HeadDatabaseAPI

### Community 501 - "Community 501"
Cohesion: 1.00
Nodes (1): TickListener

### Community 360 - "Community 360"
Cohesion: 1.00
Nodes (1): ClickAction

### Community 333 - "Community 333"
Cohesion: 1.00
Nodes (1): AbstractInventory

### Community 405 - "Community 405"
Cohesion: 1.00
Nodes (1): InventoryBuilder

### Community 436 - "Community 436"
Cohesion: 1.00
Nodes (1): ModuleType

### Community 404 - "Community 404"
Cohesion: 1.00
Nodes (1): HotbarManager

### Community 403 - "Community 403"
Cohesion: 1.00
Nodes (1): HotbarItem

### Community 463 - "Community 463"
Cohesion: 1.00
Nodes (1): PvPSwitcherState

### Community 462 - "Community 462"
Cohesion: 1.00
Nodes (1): PvPItemType

### Community 456 - "Community 456"
Cohesion: 1.00
Nodes (1): PlaceholderCache

### Community 455 - "Community 455"
Cohesion: 1.00
Nodes (1): Permission

### Community 356 - "Community 356"
Cohesion: 1.00
Nodes (1): CacheEntry

### Community 411 - "Community 411"
Cohesion: 1.00
Nodes (1): KeyallManager

### Community 503 - "Community 503"
Cohesion: 1.00
Nodes (1): TierProgress

### Community 431 - "Community 431"
Cohesion: 1.00
Nodes (1): MilestoneTier

### Community 412 - "Community 412"
Cohesion: 1.00
Nodes (1): KeyallMode

### Community 504 - "Community 504"
Cohesion: 1.00
Nodes (1): TierState

### Community 514 - "Community 514"
Cohesion: 1.00
Nodes (1): WebSocket

### Community 375 - "Community 375"
Cohesion: 1.00
Nodes (1): CosmeticManager

### Community 413 - "Community 413"
Cohesion: 1.00
Nodes (1): KitEditorManager

### Community 467 - "Community 467"
Cohesion: 1.00
Nodes (1): RankingManager

### Community 466 - "Community 466"
Cohesion: 1.00
Nodes (1): QueueManager

### Community 460 - "Community 460"
Cohesion: 1.00
Nodes (1): ProxyManager

### Community 414 - "Community 414"
Cohesion: 1.00
Nodes (1): KitManager

### Community 425 - "Community 425"
Cohesion: 1.00
Nodes (1): MapManager

### Community 449 - "Community 449"
Cohesion: 1.00
Nodes (1): PartyManager

### Community 388 - "Community 388"
Cohesion: 1.00
Nodes (1): FFAManager

### Community 422 - "Community 422"
Cohesion: 1.00
Nodes (1): LobbyHotbarManager

### Community 366 - "Community 366"
Cohesion: 1.00
Nodes (1): CombatTagManager

### Community 415 - "Community 415"
Cohesion: 1.00
Nodes (1): KnockbackManager

### Community 469 - "Community 469"
Cohesion: 1.00
Nodes (1): RematchManager

### Community 353 - "Community 353"
Cohesion: 1.00
Nodes (1): BountyManager

### Community 384 - "Community 384"
Cohesion: 1.00
Nodes (1): DuelRequestManager

### Community 423 - "Community 423"
Cohesion: 1.00
Nodes (1): LuckPermsHook

### Community 421 - "Community 421"
Cohesion: 1.00
Nodes (1): LeaderboardManager

### Community 336 - "Community 336"
Cohesion: 1.00
Nodes (1): ActiveMatch

### Community 382 - "Community 382"
Cohesion: 1.00
Nodes (1): DuelMatch

### Community 406 - "Community 406"
Cohesion: 1.00
Nodes (1): InventorySnapshot

### Community 482 - "Community 482"
Cohesion: 1.00
Nodes (1): SlimePlugin

### Community 481 - "Community 481"
Cohesion: 1.00
Nodes (1): SlimeLoader

### Community 341 - "Community 341"
Cohesion: 1.00
Nodes (1): ArenaTemplate

### Community 358 - "Community 358"
Cohesion: 1.00
Nodes (1): CameraPath

### Community 483 - "Community 483"
Cohesion: 1.00
Nodes (1): SlimeWorld

### Community 450 - "Community 450"
Cohesion: 1.00
Nodes (1): PendingChallenge

### Community 385 - "Community 385"
Cohesion: 1.00
Nodes (1): Event

### Community 397 - "Community 397"
Cohesion: 1.00
Nodes (1): HandlerList

### Community 352 - "Community 352"
Cohesion: 1.00
Nodes (1): BountyEntry

### Community 410 - "Community 410"
Cohesion: 1.00
Nodes (1): KBProfile

### Community 477 - "Community 477"
Cohesion: 1.00
Nodes (1): ServerKitData

### Community 383 - "Community 383"
Cohesion: 1.00
Nodes (1): DuelRequest

### Community 464 - "Community 464"
Cohesion: 1.00
Nodes (1): QueuedPlayer

### Community 465 - "Community 465"
Cohesion: 1.00
Nodes (1): QueueEntry

### Community 448 - "Community 448"
Cohesion: 1.00
Nodes (1): Party

### Community 420 - "Community 420"
Cohesion: 1.00
Nodes (1): LeaderboardEntry

### Community 433 - "Community 433"
Cohesion: 1.00
Nodes (1): ModeStats

### Community 342 - "Community 342"
Cohesion: 1.00
Nodes (1): ArmorStand

### Community 387 - "Community 387"
Cohesion: 1.00
Nodes (1): FastBoard

### Community 396 - "Community 396"
Cohesion: 1.00
Nodes (1): GuiItem

### Community 458 - "Community 458"
Cohesion: 1.00
Nodes (1): PoliceManager

### Community 389 - "Community 389"
Cohesion: 1.00
Nodes (1): FirManager

### Community 513 - "Community 513"
Cohesion: 1.00
Nodes (1): WarrantManager

### Community 348 - "Community 348"
Cohesion: 1.00
Nodes (1): BlackMarketManager

### Community 346 - "Community 346"
Cohesion: 1.00
Nodes (1): BharatPolice

### Community 347 - "Community 347"
Cohesion: 1.00
Nodes (1): BlackMarketItem

### Community 509 - "Community 509"
Cohesion: 1.00
Nodes (1): VisualManager

### Community 518 - "Community 518"
Cohesion: 1.00
Nodes (1): ZoneManager

### Community 428 - "Community 428"
Cohesion: 1.00
Nodes (1): MessageUtil

### Community 426 - "Community 426"
Cohesion: 1.00
Nodes (1): MatchmakingManager

### Community 519 - "Community 519"
Cohesion: 1.00
Nodes (1): ZonePortalManager

### Community 473 - "Community 473"
Cohesion: 1.00
Nodes (1): RtpGui

### Community 511 - "Community 511"
Cohesion: 1.00
Nodes (1): WandManager

### Community 437 - "Community 437"
Cohesion: 1.00
Nodes (1): MovementTracker

### Community 517 - "Community 517"
Cohesion: 1.00
Nodes (1): Zone

### Community 445 - "Community 445"
Cohesion: 1.00
Nodes (1): OrderManager

### Community 443 - "Community 443"
Cohesion: 1.00
Nodes (1): OrderDatabase

### Community 444 - "Community 444"
Cohesion: 1.00
Nodes (1): OrderLogger

### Community 350 - "Community 350"
Cohesion: 1.00
Nodes (1): BMCOrders

### Community 442 - "Community 442"
Cohesion: 1.00
Nodes (1): Order

### Community 439 - "Community 439"
Cohesion: 1.00
Nodes (1): NewOrderMenu

### Community 471 - "Community 471"
Cohesion: 1.00
Nodes (1): return

## Knowledge Gaps
- **276 isolated node(s):** `mcp-remote`, `uvx`, `serena-mcp-server`, `@upstash/context7-mcp`, `CONTEXT7_API_KEY` (+271 more)
  These have ≤1 connection - possible missing edges or undocumented components.
- **Thin community `Community 249`** (2 nodes): `createHandler()`, `main()`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 323`** (2 nodes): `format_output()`, `Format results for Claude consumption (token-optimized)`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 99`** (1 nodes): `CatalogRefreshTest`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 117`** (1 nodes): `TestSearchDomains`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 116`** (1 nodes): `TestDomainDetection`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 226`** (1 nodes): `TestPaletteSelection`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 199`** (2 nodes): `TestLightResultOutputCoherence`, `A light result that avoids dark mode must not also call dark "supported".`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 227`** (1 nodes): `TestStackFlagWithDesignSystem`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 128`** (2 nodes): `_rows()`, `TestNativeDesktopStackFreshness`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 129`** (2 nodes): `read_rows()`, `TestStyleTaxonomy`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 105`** (2 nodes): `_rows()`, `TestWebStackFreshness`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 146`** (1 nodes): `MessageManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 137`** (1 nodes): `PluginStatus`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 109`** (1 nodes): `BMCVCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 131`** (1 nodes): `ServerDetector`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 140`** (1 nodes): `ServiceLocator`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 189`** (1 nodes): `ConnectionPoolManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 71`** (1 nodes): `CommandJob`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 205`** (2 nodes): `ServerSwitchListener`, `CommandJobManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 125`** (1 nodes): `MessageSender`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 114`** (1 nodes): `RedisSyncManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 17`** (1 nodes): `DebugLogger`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 73`** (1 nodes): `MessageManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 130`** (1 nodes): `BharatMCBanner`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 229`** (1 nodes): `CommandValidator`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 245`** (1 nodes): `ValidationResult`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 157`** (2 nodes): `ComprehensivePlaceholderExpansion`, `LegacyPlaceholderExpansion`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 168`** (2 nodes): `BharatMCAPI`, `BharatMCAPIImpl`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 247`** (1 nodes): `BharatMCAPI`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 179`** (1 nodes): `TransactionResult`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 28`** (1 nodes): `BMCCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 238`** (1 nodes): `DonationManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 141`** (2 nodes): `ApiException`, `Exception`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 187`** (1 nodes): `InsufficientBalanceException`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 188`** (1 nodes): `ExcellentCratesHook`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 174`** (1 nodes): `PlayerKits2Hook`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 372`** (1 nodes): `Constructor`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 160`** (1 nodes): `BMCCoinApiClient`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 112`** (2 nodes): `KitIntegrationManager`, `KitResult`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 82`** (2 nodes): `KitSyncManager`, `KitScanner`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 163`** (1 nodes): `OrderInfo`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 215`** (1 nodes): `RedisManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 39`** (1 nodes): `PinataConfigManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 289`** (1 nodes): `AsyncHelper`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 329`** (1 nodes): `LoggerUtil`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 74`** (1 nodes): `MiniMessageUtil`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 292`** (1 nodes): `PlayerUtil`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 244`** (1 nodes): `ThreadManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 248`** (1 nodes): `CoinFlipApi`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 181`** (1 nodes): `CoinFlipCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 70`** (1 nodes): `PluginConfig`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 143`** (2 nodes): `CoinFlipHolder`, `GuiType`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 18`** (1 nodes): `GuiManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 164`** (1 nodes): `GuiListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 108`** (2 nodes): `CoinFlip`, `CoinFlipStatus`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 219`** (1 nodes): `BukkitSchedulerImpl`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 220`** (1 nodes): `FoliaSchedulerImpl`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 241`** (1 nodes): `PluginScheduler`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 42`** (1 nodes): `SocialApiClient`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 110`** (1 nodes): `FriendCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 182`** (1 nodes): `LinkCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 156`** (1 nodes): `MailCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 206`** (1 nodes): `StatusCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 37`** (1 nodes): `SocialConfig`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 102`** (1 nodes): `LangManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 203`** (2 nodes): `PlayerConnectionListener`, `BharatPVP`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 83`** (1 nodes): `MessageRouter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 214`** (1 nodes): `PlayerCacheManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 218`** (1 nodes): `SocialEventEnvelope`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 107`** (1 nodes): `SocialStreamConsumer`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 230`** (1 nodes): `VoteCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 180`** (2 nodes): `BharatMCVoteVelocity`, `VoteRedisManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 154`** (2 nodes): `VoteReminderManager`, `ReminderMessage`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 100`** (1 nodes): `BharatLoginProvider`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 33`** (1 nodes): `AuthCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 234`** (1 nodes): `BaseAuthCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 235`** (1 nodes): `UserCommandRouter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 208`** (1 nodes): `TwoFactorCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 138`** (2 nodes): `RedisConnectionPool`, `AutoCloseable`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 56`** (1 nodes): `EmbeddedAuthPacketCodec`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 232`** (2 nodes): `MinecraftFrameDecoder`, `ByteToMessageDecoder`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 239`** (2 nodes): `MinecraftFrameEncoder`, `MessageToByteEncoder`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 122`** (1 nodes): `PacketReader`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 97`** (1 nodes): `PacketWriter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 217`** (1 nodes): `GenerateAuthImages`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 319`** (1 nodes): `MapPalette`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 19`** (1 nodes): `AbstractProtocolAdapter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 89`** (1 nodes): `ClassicProtocolAdapter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 86`** (2 nodes): `AbstractProtocolAdapter`, `LegacyProtocolAdapter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 59`** (1 nodes): `Config1202ProtocolAdapter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 60`** (1 nodes): `Config1205ProtocolAdapter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 53`** (1 nodes): `Modern12111ProtocolAdapter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 36`** (1 nodes): `Modern1212ProtocolAdapter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 46`** (1 nodes): `Modern26xProtocolAdapter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 62`** (1 nodes): `PreConfigProtocolAdapter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 195`** (1 nodes): `PresentationPacketBuilder`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 16`** (1 nodes): `ProtocolAdapter`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 193`** (1 nodes): `PlayerTrackingListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 171`** (2 nodes): `ServerAnalyticsTask`, `ConcurrentLinkedQueue`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 225`** (1 nodes): `StoreSyncManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 201`** (1 nodes): `AuthDebug`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 290`** (1 nodes): `CancellableTask`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 293`** (1 nodes): `RedirectUtil`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 330`** (1 nodes): `RedisNumberUtils`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 196`** (1 nodes): `ProtocolCompatibilityInspectionTest`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 151`** (1 nodes): `ExternalLimboRoutingTest`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 76`** (2 nodes): `BountyCommand`, `Cooldowns`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 45`** (1 nodes): `Settings`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 237`** (1 nodes): `ContractService`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 212`** (1 nodes): `CombatListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 104`** (1 nodes): `Bounty`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 148`** (1 nodes): `Contract`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 176`** (1 nodes): `DailyMission`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 93`** (1 nodes): `HunterStats`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 165`** (1 nodes): `BountyExpansion`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 50`** (1 nodes): `BountyService`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 155`** (2 nodes): `TrackingService`, `BossBar`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 243`** (1 nodes): `Cooldowns`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 291`** (1 nodes): `Items`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 166`** (1 nodes): `Scheduler`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 228`** (1 nodes): `Text`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 78`** (1 nodes): `MainCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 190`** (2 nodes): `InventoryManager`, `InventoryRequirementsManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 185`** (2 nodes): `InventoryEditManager`, `InventoryEditPositionManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 169`** (1 nodes): `ExpansionPlayerKits`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 158`** (1 nodes): `DataFolderConfigManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 159`** (1 nodes): `InventoryConfigManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 183`** (1 nodes): `MessagesConfigManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 147`** (1 nodes): `CommonConfig`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 132`** (2 nodes): `MySQLConnection`, `HikariConnection`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 287`** (1 nodes): `TitleAPI`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 77`** (2 nodes): `InventoryManager`, `InventoryRequirementsManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 175`** (1 nodes): `KitItemManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 103`** (1 nodes): `KitsManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 84`** (1 nodes): `MessagesManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 213`** (1 nodes): `MigrationManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 67`** (1 nodes): `PlayerDataManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 267`** (1 nodes): `UpdateCheckerManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 133`** (2 nodes): `InventoryEditActionsManager`, `InventoryEditActionsEditManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 184`** (1 nodes): `InventoryEditDisplayManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 173`** (1 nodes): `InventoryEditKitItemsManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 186`** (1 nodes): `InventoryEditRequirementsManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 26`** (1 nodes): `Kit`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 136`** (1 nodes): `KitAction`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 126`** (1 nodes): `KitRequirements`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 85`** (1 nodes): `PlayerData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 149`** (1 nodes): `PlayerDataKit`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 144`** (1 nodes): `GiveKitInstructions`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 209`** (1 nodes): `KitPosition`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 210`** (1 nodes): `KitVariable`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 145`** (1 nodes): `PlayerKitsMessageResult`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 211`** (1 nodes): `UpdateCheckerResult`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 123`** (1 nodes): `InventoryPlayer`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 106`** (1 nodes): `ItemKitInventory`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 124`** (1 nodes): `KitInventory`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 191`** (1 nodes): `KitItemBannerData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 134`** (1 nodes): `KitItemBookData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 135`** (1 nodes): `KitItemCustomModelComponentData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 161`** (1 nodes): `KitItemFireworkData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 113`** (1 nodes): `KitItemPotionData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 162`** (1 nodes): `KitItemSkullData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 192`** (1 nodes): `KitItemTrimData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 294`** (1 nodes): `PKBaseError`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 242`** (1 nodes): `PlayerDataSaveTask`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 153`** (1 nodes): `ActionUtils`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 167`** (1 nodes): `InventoryItem`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 47`** (1 nodes): `ItemUtils`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 118`** (1 nodes): `MiniMessageUtils`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 178`** (1 nodes): `OtherUtils`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 202`** (1 nodes): `PlayerUtils`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 231`** (1 nodes): `Version`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 246`** (2 nodes): `{ PrismaClient }`, `p`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 250`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 251`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 252`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 253`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 254`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 296`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 297`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 298`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 255`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 299`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 300`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 301`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 256`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 302`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 303`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 257`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 258`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 259`** (2 nodes): `{ PrismaClient }`, `p`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 260`** (2 nodes): `{ PrismaClient }`, `p`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 304`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 262`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 305`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 309`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 306`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 307`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 308`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 310`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 311`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 312`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 313`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 264`** (2 nodes): `fs`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 314`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 265`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 315`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 266`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 316`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 318`** (2 nodes): `fs`, `content`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 268`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 320`** (1 nodes): `{ Client }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 269`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 321`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 322`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 270`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 271`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 272`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 273`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 274`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 275`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 276`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 277`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 278`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 279`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 280`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 281`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 282`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 324`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 325`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 283`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 284`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 285`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 286`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 326`** (1 nodes): `{ NodeSSH }`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 327`** (2 nodes): `fs`, `content`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 328`** (2 nodes): `fs`, `content`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 288`** (2 nodes): `{ NodeSSH }`, `path`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 381`** (1 nodes): `RFC-5903`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 379`** (1 nodes): `CustomItemService`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 386`** (1 nodes): `ExpirationTracker`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 351`** (1 nodes): `BMCToolsPlugin`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 452`** (1 nodes): `PendingThrow`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 390`** (1 nodes): `FlightState`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 349`** (1 nodes): `BlockFace`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 424`** (1 nodes): `MalwareScannerManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 506`** (1 nodes): `TpaManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 401`** (1 nodes): `HomesManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 516`** (1 nodes): `WorldManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 512`** (1 nodes): `WarpsManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 359`** (1 nodes): `ChatColorManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 478`** (1 nodes): `ShardShopManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 380`** (1 nodes): `DailyRewardManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 497`** (1 nodes): `TeamManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 494`** (1 nodes): `TagsManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 438`** (1 nodes): `NameColorManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 394`** (1 nodes): `GlowManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 409`** (1 nodes): `JailManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 355`** (1 nodes): `BungeeChannelListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 357`** (1 nodes): `CacheManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 459`** (1 nodes): `ProfileManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 343`** (1 nodes): `AuditManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 432`** (1 nodes): `ModerationManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 367`** (1 nodes): `CommandGuardManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 488`** (1 nodes): `StaffManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 378`** (1 nodes): `CustomCommandManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 338`** (1 nodes): `AFKManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 484`** (1 nodes): `SocialManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 392`** (1 nodes): `FreezeManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 479`** (1 nodes): `ShardsManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 340`** (1 nodes): `AFKZoneManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 440`** (1 nodes): `NickManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 499`** (1 nodes): `TeleportManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 441`** (1 nodes): `NightVisionManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 487`** (1 nodes): `SpectateManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 454`** (1 nodes): `PerkCooldownManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 365`** (1 nodes): `CombatManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 515`** (1 nodes): `WorldGuardHook`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 395`** (1 nodes): `GodManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 391`** (1 nodes): `FlyManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 500`** (1 nodes): `ThemeManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 490`** (1 nodes): `StoreCommandManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 453`** (1 nodes): `PerkCommands`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 363`** (1 nodes): `CoinShopManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 364`** (1 nodes): `CoinShopMessageListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 416`** (1 nodes): `Lamp`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 354`** (1 nodes): `BukkitCommandActor`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 492`** (1 nodes): `StoreModule`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 510`** (1 nodes): `VoteModule`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 491`** (1 nodes): `StoreMessageManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 337`** (1 nodes): `ActivePrompt`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 345`** (1 nodes): `BaseMenu`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 362`** (1 nodes): `CoinShopItem`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 361`** (1 nodes): `CoinShopCategory`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 451`** (1 nodes): `PendingPurchase`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 400`** (1 nodes): `HomeSlot`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 408`** (1 nodes): `JailedPlayer`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 468`** (1 nodes): `Relational`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 446`** (1 nodes): `org`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 429`** (1 nodes): `messaging`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 339`** (1 nodes): `AFKRegion`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 496`** (1 nodes): `TeamLevel`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 417`** (1 nodes): `LandsHelper`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 476`** (1 nodes): `Scoreboard`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 461`** (1 nodes): `PublicHome`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 407`** (1 nodes): `Jail`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 419`** (1 nodes): `LandsIntegrationHandler`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 418`** (1 nodes): `LandsIntegration`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 472`** (1 nodes): `RoleFlag`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 485`** (1 nodes): `SpamEntry`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 470`** (1 nodes): `ReportData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 480`** (1 nodes): `ShopItem`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 486`** (1 nodes): `SpectateData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 393`** (1 nodes): `GameMode`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 495`** (1 nodes): `Team`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 498`** (1 nodes): `TeamRole`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 427`** (1 nodes): `MemberStats`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 475`** (1 nodes): `SavedLocation`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 474`** (1 nodes): `Runnable`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 507`** (1 nodes): `TpaRequest`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 505`** (1 nodes): `Timestamp`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 489`** (1 nodes): `Status`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 502`** (1 nodes): `TickManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 335`** (1 nodes): `ActionManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 402`** (1 nodes): `HooksManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 368`** (1 nodes): `CommandManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 447`** (1 nodes): `PaperCommandManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 373`** (1 nodes): `CooldownManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 435`** (1 nodes): `ModuleManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 334`** (1 nodes): `Action`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 434`** (1 nodes): `Module`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 376`** (1 nodes): `CustomCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 369`** (1 nodes): `CommandsManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 370`** (1 nodes): `CommandsManagerRegistration`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 344`** (1 nodes): `BaseCommand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 377`** (1 nodes): `CustomCommandHandler`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 508`** (1 nodes): `VersionMigration`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 430`** (1 nodes): `MigrationFunction`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 371`** (1 nodes): `Comparable`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 493`** (1 nodes): `Table`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 374`** (1 nodes): `CooldownType`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 457`** (1 nodes): `PluginHook`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 399`** (1 nodes): `HeadHook`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 398`** (1 nodes): `HeadDatabaseAPI`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 501`** (1 nodes): `TickListener`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 360`** (1 nodes): `ClickAction`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 333`** (1 nodes): `AbstractInventory`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 405`** (1 nodes): `InventoryBuilder`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 436`** (1 nodes): `ModuleType`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 404`** (1 nodes): `HotbarManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 403`** (1 nodes): `HotbarItem`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 463`** (1 nodes): `PvPSwitcherState`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 462`** (1 nodes): `PvPItemType`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 456`** (1 nodes): `PlaceholderCache`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 455`** (1 nodes): `Permission`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 356`** (1 nodes): `CacheEntry`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 411`** (1 nodes): `KeyallManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 503`** (1 nodes): `TierProgress`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 431`** (1 nodes): `MilestoneTier`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 412`** (1 nodes): `KeyallMode`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 504`** (1 nodes): `TierState`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 514`** (1 nodes): `WebSocket`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 375`** (1 nodes): `CosmeticManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 413`** (1 nodes): `KitEditorManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 467`** (1 nodes): `RankingManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 466`** (1 nodes): `QueueManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 460`** (1 nodes): `ProxyManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 414`** (1 nodes): `KitManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 425`** (1 nodes): `MapManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 449`** (1 nodes): `PartyManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 388`** (1 nodes): `FFAManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 422`** (1 nodes): `LobbyHotbarManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 366`** (1 nodes): `CombatTagManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 415`** (1 nodes): `KnockbackManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 469`** (1 nodes): `RematchManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 353`** (1 nodes): `BountyManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 384`** (1 nodes): `DuelRequestManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 423`** (1 nodes): `LuckPermsHook`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 421`** (1 nodes): `LeaderboardManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 336`** (1 nodes): `ActiveMatch`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 382`** (1 nodes): `DuelMatch`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 406`** (1 nodes): `InventorySnapshot`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 482`** (1 nodes): `SlimePlugin`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 481`** (1 nodes): `SlimeLoader`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 341`** (1 nodes): `ArenaTemplate`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 358`** (1 nodes): `CameraPath`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 483`** (1 nodes): `SlimeWorld`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 450`** (1 nodes): `PendingChallenge`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 385`** (1 nodes): `Event`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 397`** (1 nodes): `HandlerList`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 352`** (1 nodes): `BountyEntry`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 410`** (1 nodes): `KBProfile`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 477`** (1 nodes): `ServerKitData`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 383`** (1 nodes): `DuelRequest`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 464`** (1 nodes): `QueuedPlayer`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 465`** (1 nodes): `QueueEntry`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 448`** (1 nodes): `Party`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 420`** (1 nodes): `LeaderboardEntry`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 433`** (1 nodes): `ModeStats`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 342`** (1 nodes): `ArmorStand`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 387`** (1 nodes): `FastBoard`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 396`** (1 nodes): `GuiItem`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 458`** (1 nodes): `PoliceManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 389`** (1 nodes): `FirManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 513`** (1 nodes): `WarrantManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 348`** (1 nodes): `BlackMarketManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 346`** (1 nodes): `BharatPolice`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 347`** (1 nodes): `BlackMarketItem`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 509`** (1 nodes): `VisualManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 518`** (1 nodes): `ZoneManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 428`** (1 nodes): `MessageUtil`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 426`** (1 nodes): `MatchmakingManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 519`** (1 nodes): `ZonePortalManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 473`** (1 nodes): `RtpGui`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 511`** (1 nodes): `WandManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 437`** (1 nodes): `MovementTracker`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 517`** (1 nodes): `Zone`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 445`** (1 nodes): `OrderManager`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 443`** (1 nodes): `OrderDatabase`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 444`** (1 nodes): `OrderLogger`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 350`** (1 nodes): `BMCOrders`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 442`** (1 nodes): `Order`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 439`** (1 nodes): `NewOrderMenu`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.
- **Thin community `Community 471`** (1 nodes): `return`
  Too small to be a meaningful cluster - may be noise or needs more connections extracted.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `ConfigManager` connect `Community 6` to `Community 22`, `Community 21`, `Community 64`, `Community 88`, `Community 96`, `Community 172`, `Community 331`, `Community 332`, `Community 91`, `Community 1`?**
  _High betweenness centrality (0.042) - this node is a cross-community bridge._
- **Why does `DatabaseManager` connect `Community 2` to `Community 3`, `Community 91`, `Community 1`, `Community 203`?**
  _High betweenness centrality (0.034) - this node is a cross-community bridge._
- **Why does `KitItem` connect `Community 29` to `Community 5`, `Community 58`, `Community 317`, `Community 22`?**
  _High betweenness centrality (0.023) - this node is a cross-community bridge._
- **What connects `mcp-remote`, `uvx`, `serena-mcp-server` to the rest of the system?**
  _276 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Community 41` be split into smaller, more focused modules?**
  _Cohesion score 0.09259259259259259 - nodes in this community are weakly interconnected._
- **Should `Community 1` be split into smaller, more focused modules?**
  _Cohesion score 0.033438237608182535 - nodes in this community are weakly interconnected._
- **Should `Community 40` be split into smaller, more focused modules?**
  _Cohesion score 0.14039408866995073 - nodes in this community are weakly interconnected._