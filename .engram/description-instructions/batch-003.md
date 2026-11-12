# Node Description Batch 4 of 127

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
Write every description in Portuguese (pt). Do not switch languages.
No marketing language.
Respond ONLY with a JSON object mapping each node id (as a string) to its
one-sentence description — no prose, no markdown fences.

- "embedded_embeddedauthpacketcodec_embeddedauthpacketcodec_getadapter": ".getAdapter()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthPacketCodec.java:L38 | neighbors=[EmbeddedAuthPacketCodec, .createChunkBatchFinished(), .createChunkBatchStart(), .createJoinGame(), .createOpenScreen(), .createPlayerAbilities()]
- "itemmeta": "ItemMeta" | kind=code-symbol | neighbors=[InventoryEditActionsEditManager.java, InventoryEditActionsManager.java, InventoryEditKitItemsManager.java, InventoryEditPositionManager.java, GuiManager.java, PlayerKits2Hook.java]
- "kit": "Kit" | kind=code-symbol | neighbors=[MainCommand.java, PlayerKitsAPI.java, KitsConfigManager.java, MainConfigManager.java, MainConfigManager, InventoryEditActionsEditManager.java]
- "messagesmanager": "MessagesManager" | kind=code-symbol | neighbors=[ActionBarAPI.java, MainCommand.java, PlayerKits2, PlayerKitsAPI.java, MessagesConfigManager.java, MySQLConnection.java]
- "placeholders_placeholdermanager_placeholdermanager": "PlaceholderManager" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L20 | neighbors=[PlaceholderManager.java, BharatSync, BMCCoinApiClient, CachedData, .clearAllContextPlaceholders(), .clearCache()]
- "protocol_legacyprotocoladapter_legacyprotocoladapter": "LegacyProtocolAdapter" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/LegacyProtocolAdapter.java:L10 | neighbors=[LegacyProtocolAdapter.java, AbstractProtocolAdapter, .createJoinGame(), .fallbackJoinGamePacketId(), .getCenterChunkPacketId(), .getChangeGameStatePacketId()]
- "redis_socialstreamconsumer_socialstreamconsumer": "SocialStreamConsumer" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L21 | neighbors=[SocialStreamConsumer.java, BharatMCSocial, Logger, .ack(), .consumeLoop(), .getTotalAcked()]
- "scripts_core_search": "search()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L755 | neighbors=[core.py, _contains_phrase(), detect_domain(), _exact_stack_identifier(), _legacy_successor_guidance(), Main search function with auto-domain d…]
- "sync_serveranalyticstask": "ServerAnalyticsTask.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/sync/ServerAnalyticsTask.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, f95cf5d feat(social): shared redis conn…, BharatLogin, JsonArray, JsonObject, RegisteredServer]
- "bmcbountyplugin": "BmcBountyPlugin" | kind=code-symbol | neighbors=[BountyCommand.java, BountyCommand, ContractService.java, ContractService, GuiManager.java, GuiManager]
- "config_configmanager_configmanager_getcoinsconfig": ".getCoinsConfig()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L813 | neighbors=[ConfigManager, .getAdminUsers(), .getBalanceCacheTime(), .loadCoinsConfig(), .getDuplicateCheckWindow(), .getLowBalanceMessage()]
- "edit_inventoryeditpositionmanager": "InventoryEditPositionManager.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditPositionManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, InventoryEditPositionManager, Inventory, InventoryPlayer, ItemKitInventory, ItemMeta]
- "embedded_packetwriter_packetwriter": "PacketWriter" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/PacketWriter.java:L11 | neighbors=[PacketWriter.java, ByteBuf, .build(), .getBuf(), .PacketWriter(), .writeBoolean()]
- "httpclient": "HttpClient" | kind=code-symbol | neighbors=[SocialApiClient, StaffProofCommand.java, StaffProofCommand, ApiClient.java, ApiClient, BMCCoinApiClient.java]
- "kititem": "KitItem" | kind=code-symbol | neighbors=[InventoryConfigManager.java, KitsConfigManager.java, InventoryEditDisplayManager.java, InventoryEditKitItemsManager.java, InventoryEditManager.java, InventoryEditPositionManager.java]
- "listeners_playerconnectionlistener": "PlayerConnectionListener.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/listeners/PlayerConnectionListener.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatMCSocial, ECDHKeyManager, FriendManager, LegacyComponentSerializer, PlayerConnectionListener]
- "managers_inventorymanager": "InventoryManager.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, FileConfiguration, Inventory, InventoryPlayer, ItemKitInventory, ItemMeta]
- "managers_kitsmanager_kitsmanager": "KitsManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitsManager.java:L26 | neighbors=[KitsManager.java, Kit, .createKit(), .deleteKit(), .executeAction(), .getKitByName()]
- "model_hunterstats_hunterstats": "HunterStats" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/HunterStats.java:L5 | neighbors=[HunterStats.java, .getBestStreak(), .getBiggestClaim(), .getEarned(), .getKills(), .getPlayerId()]
- "bharatmc_login_build": "build.gradle" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/build.gradle:L1 | neighbors=[6041193 fix(build): run entire pipeline…, 756b8cd docs: add comprehensive documen…, a14b31f fix(build): align Java versions…, f95cf5d feat(social): shared redis conn…, 23c57b5 build: set targetJavaVersion to…, 2a33a33 feat: redesign status monitor a…]
- "bharatsyncvelocity": "BharatSyncVelocity" | kind=code-symbol | neighbors=[BMCVCommand.java, BMCVCommand, BMCVelocityCommand.java, BMCVelocityCommand, ConfigManager.java, ConfigManager]
- "command_bountycommand": "BountyCommand.java" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L1 | neighbors=[BmcBountyPlugin, Bounty, BountyService, BountyCommand, CommandExecutor, Cooldowns]
- "database_redismanager_redismanager_isclosed": ".isClosed()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L44 | neighbors=[RedisManager, .claimOwnership(), .close(), .deleteSessionIfOwner(), .delWithFallback(), .execute()]
- "inventoryplayer": "InventoryPlayer" | kind=code-symbol | neighbors=[MainCommand.java, InventoryEditActionsEditManager.java, InventoryEditActionsManager.java, InventoryEditDisplayManager.java, InventoryEditKitItemsManager.java, InventoryEditManager.java]
- "lang_langmanager_langmanager": "LangManager" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L26 | neighbors=[LangManager.java, .exportResource(), .flatten(), .get(), .getAllMessages(), .getLanguage()]
- "login_bharatlogin_bharatlogin_debug": ".debug()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2275 | neighbors=[BharatLogin, .applyGracePeriodIfEligible(), .checkAlreadyOnline(), .isDebugEnabled(), .doPreLogin(), .fetchPremiumUUID()]
- "managers_kitsmanager": "KitsManager.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitsManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Economy, FileConfiguration, ItemStack, Kit, KitAction]
- "managers_messagerouter": "MessageRouter.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L1 | neighbors=[51b5c06 feat(social): bridge in-game /m…, 756b8cd docs: add comprehensive documen…, 9265454 feat(store): debounce reward re…, cb11ae4 feat(social): sync web online p…, f95cf5d feat(social): shared redis conn…, BharatMCSocial]
- "method": "Method" | kind=code-symbol | neighbors=[ActionBarAPI.java, Metrics.java, BharatCoreHook.java, BharatCoreHook, ExcellentCratesHook.java, ExcellentCratesHook]
- "presentation_authpresentationmanager_authpresentationmanager": "AuthPresentationManager" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/AuthPresentationManager.java:L18 | neighbors=[AuthPresentationManager.java, BharatLogin, .AuthPresentationManager(), .copyDefaultResourceIfMissing(), .createInstructions(), .getDebugDelayMs()]
- "redis_socialredismanager_socialredismanager": "SocialRedisManager" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialRedisManager.java:L17 | neighbors=[SocialRedisManager.java, Logger, .bufferSocialMessage(), .connect(), .ensureConsumerGroupExists(), .generateLinkCodeDirect()]
- "scripts_core_bm25": "BM25" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L282 | neighbors=[core.py, .fit(), .__init__(), .score(), .tokenize(), .vocabulary()]
- "security_securitymanager_securitymanager": "SecurityManager" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L15 | neighbors=[SecurityManager.java, FailedAttempt, SecureRandom, .clearFailedAttempts(), .clearSecurityData(), .generateApiKey()]
- "service_bountyservice": "BountyService.java" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, 9265454 feat(store): debounce reward re…, BmcBountyPlugin, Bounty, ConfigManager, DatabaseManager]
- "util_authutils": "AuthUtils.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthUtils.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Argon2, Method, Player, ProxyServer, AuthUtils]
- "api_bharatloginprovider_bharatloginprovider": "BharatLoginProvider" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProvider.java:L8 | neighbors=[BharatLoginProvider.java, .forceEndSession(), .forceStartSession(), .getOfflineUUID(), .getPlayerName(), .getPlayerUUID()]
- "baseauthcommand": "BaseAuthCommand" | kind=code-symbol | neighbors=[UserCommandRouter, CrackedCommand.java, CrackedCommand, LoginCommand.java, LoginCommand, LogoutCommand.java]
- "commands_bmcvcommand_bmcvcommand": "BMCVCommand" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/commands/BMCVCommand.java:L24 | neighbors=[BMCVCommand.java, BharatSyncVelocity, .BMCVCommand(), .createCommand(), .handleCleanup(), .handleErrors()]
- "commands_friendcommand_friendcommand": "FriendCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/FriendCommand.java:L18 | neighbors=[FriendCommand.java, BharatMCSocial, .execute(), .FriendCommand(), .handleAccept(), .handleAdd()]
- "commit:repo:github.com/brdshado/BharatMC@2a33a330a366f171399cf78c6cacff6d3428f9cb": "2a33a33 feat: redesign status monitor and implement exact command tracking" | kind=Commit | source=git | neighbors=[BharatMC, 86a2a27 Update status and server activi…, bebb817 chore(bmc): update bmc submodul…, build.gradle, AuthCommand.java, ConfigManager.java]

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
