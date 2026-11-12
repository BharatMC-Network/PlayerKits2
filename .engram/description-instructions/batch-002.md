# Node Description Batch 3 of 127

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

- "protocol_preconfigprotocoladapter_preconfigprotocoladapter": "PreConfigProtocolAdapter" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/PreConfigProtocolAdapter.java:L18 | neighbors=[PreConfigProtocolAdapter.java, AbstractProtocolAdapter, .createJoinGame(), .fallbackJoinGamePacketId(), .getCenterChunkPacketId(), .getChangeGameStatePacketId()]
- "bytebuf": "ByteBuf" | kind=code-symbol | neighbors=[EmbeddedAuthChannelInitializer.java, EmbeddedAuthCoordinator.java, EmbeddedAuthPacketCodec.java, EmbeddedAuthSession.java, MinecraftFrameDecoder.java, MinecraftFrameEncoder.java]
- "commit:repo:github.com/brdshado/BharatMC@f05fa8371de53ffd3e0de0e4be182dc655295c90": "f05fa83 fix(protocol): resolve 1.21.11 open_screen DecoderException and impleme…" | kind=Commit | source=git | neighbors=[2a26f59 chore(submodule): update bmc po…, BharatMC, b420254 Fix 1.21.11 Auth-Limbo visual p…, EmbeddedAuthChannelInitializer.java, EmbeddedAuthCoordinator.java, EmbeddedAuthPacketCodec.java]
- "database_databasemanager": "DatabaseManager.java" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, c4b99a3 fix(login): guard isVpnWhitelis…, f95cf5d feat(social): shared redis conn…, BharatLogin, Bounty, DatabaseManager]
- "integrations_kitsyncmanager_kitsyncmanager": "KitSyncManager" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitSyncManager.java:L24 | neighbors=[KitSyncManager.java, BharatSync, FileConfiguration, HttpClient, .fetchProducts(), .getLinkedKits()]
- "managers_inventorymanager_inventorymanager": "InventoryManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L28 | neighbors=[InventoryManager.java, InventoryPlayer, InventoryRequirementsManager, KitInventory, .clickInventory(), .clickOnActionItem()]
- "messages_velocitymessagesender_velocitymessagesender": "VelocityMessageSender" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L32 | neighbors=[VelocityMessageSender.java, MessageManager, .broadcastMessage(), .broadcastMessages(), .getServerName(), .isPlayerOnline()]
- "service_coinflipmanager": "CoinFlipManager.java" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, CoinFlip, CoinFlipPlugin, CoinFlipStatus, EconomyHook, FileConfiguration]
- "util_minimessageutil_minimessageutil": "MiniMessageUtil" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MiniMessageUtil.java:L19 | neighbors=[MiniMessageUtil.java, BharatSync, MiniMessage, .broadcast(), .convertLegacyToMiniMessage(), .createActionBarPacket()]
- "ajneb97_maincommand_maincommand": "MainCommand" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/MainCommand.java:L23 | neighbors=[MainCommand.java, .claim(), .claimKitShortCommand(), .create(), .delete(), .edit()]
- "listeners_playertrackinglistener": "PlayerTrackingListener.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/listeners/PlayerTrackingListener.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatLogin, JsonObject, PlayerTrackingListener, Player, 17b125f feat: timezone from config, 5s …]
- "pinata_pinatamanager": "PinataManager.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatSync, ItemMeta, ItemStack, Listener, Llama]
- "social_bharatmcsocial": "BharatMCSocial.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, 9265454 feat(store): debounce reward re…, f95cf5d feat(social): shared redis conn…, ECDHKeyManager, FriendManager, IgnoreManager]
- "bounty_bmcbountyplugin_bmcbountyplugin": "BmcBountyPlugin" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L23 | neighbors=[BmcBountyPlugin.java, .bountyService(), .configs(), .database(), .databaseExecutor(), .economy()]
- "commit:repo:github.com/brdshado/BharatMC@f95cf5d1ba43e23d5e32a3b02fd3d12c6b730344": "f95cf5d feat(social): shared redis connection pool with bharatmc-login and e2e …" | kind=Commit | source=git | neighbors=[c4b99a3 fix(login): guard isVpnWhitelis…, BharatLoginAPI.java, BharatLoginProvider.java, BharatLoginProviderImpl.java, build.gradle, BharatMC]
- "database_databasemanager_databasemanager_connection": ".connection()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L67 | neighbors=[DatabaseManager, .activeContract(), .addContribution(), .completeContract(), .countClaims(), .countRecentKillerClaims()]
- "jobs_commandjob_commandjob": "CommandJob" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJob.java:L9 | neighbors=[CommandJob.java, .CommandJob(), .getCommand(), .getExecuteCommand(), .getId(), .getMetadata()]
- "jobs_commandjobmanager": "CommandJobManager.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ApiClient, BharatSync, BharatSyncVelocity, CommandValidator, CommandJobManager]
- "proxyserver": "ProxyServer" | kind=code-symbol | neighbors=[ServerDetector.java, ServerDetector, EmbeddedAuthServer.java, EmbeddedAuthServer, BharatLogin.java, BharatLogin]
- "configs_mainconfigmanager_mainconfigmanager": "MainConfigManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/MainConfigManager.java:L13 | neighbors=[MainConfigManager.java, CommonConfig, .checkUpdate(), .configure(), .getConfig(), .getFirstJoinKit()]
- "embedded_embeddedauthserver_embeddedauthserver": "EmbeddedAuthServer" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthServer.java:L23 | neighbors=[EmbeddedAuthServer.java, Channel, .EmbeddedAuthServer(), .getBoundPort(), .getCoordinator(), .getProxyServer()]
- "model_playerdata_playerdata": "PlayerData" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerData.java:L6 | neighbors=[PlayerData.java, .addKit(), .getKit(), .getKitCooldown(), .getKitHasBought(), .getKitOneTime()]
- "protocolversion": "ProtocolVersion" | kind=code-symbol | neighbors=[EmbeddedAuthChannelInitializer.java, EmbeddedAuthPacketCodec.java, EmbeddedAuthSession.java, EmbeddedAuthSession, AbstractProtocolAdapter.java, AbstractProtocolAdapter]
- "scripts_jq_shim_evaluatefilter": "evaluateFilter()" | kind=code-symbol | source=.agents/skills/minecraft-world-generation/scripts/jq-shim.mjs:L109 | neighbors=[jq-shim.mjs, collectBlockstateModels(), collectCustomModelDataSelectCases(), collectItemDefinitionModels(), collectModelTextureEntries(), collectNestedFeatureRefs()]
- "broadcast_broadcastmanager_broadcastmanager": "BroadcastManager" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L17 | neighbors=[BroadcastManager.java, BharatSync, .broadcastCachedEvent(), .broadcastEvent(), .BroadcastManager(), .clearEventCache()]
- "dependencies_metrics": "Metrics.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, AdvancedBarChart, AdvancedPie, CustomChart, DrilldownPie, JsonObject]
- "http_apiclient_apiclient": "ApiClient" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/http/ApiClient.java:L25 | neighbors=[ApiClient.java, ConfigManager, ConnectionPoolManager, Gson, .ApiClient(), .fetchPendingCommands()]
- "inventory": "Inventory" | kind=code-symbol | neighbors=[InventoryEditActionsEditManager.java, InventoryEditActionsManager.java, InventoryEditDisplayManager.java, InventoryEditKitItemsManager.java, InventoryEditManager.java, InventoryEditPositionManager.java]
- "managers_messagesmanager_messagesmanager": "MessagesManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L12 | neighbors=[MessagesManager.java, .getCooldownPlaceholderReady(), .getLegacyColoredMessage(), .getPrefix(), .getRequirementsMessageStatusSymbolFals…, .getRequirementsMessageStatusSymbolTrue…]
- "material": "Material" | kind=code-symbol | neighbors=[PluginConfig.java, InventoryEditActionsEditManager.java, InventoryEditActionsManager.java, InventoryEditDisplayManager.java, InventoryEditKitItemsManager.java, InventoryEditManager.java]
- "protocol_classicprotocoladapter_classicprotocoladapter": "ClassicProtocolAdapter" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ClassicProtocolAdapter.java:L10 | neighbors=[ClassicProtocolAdapter.java, AbstractProtocolAdapter, .ClassicProtocolAdapter(), .createJoinGame(), .fallbackJoinGamePacketId(), .getCenterChunkPacketId()]
- "redis_redissyncmanager": "RedisSyncManager.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/redis/RedisSyncManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatLogin, BharatSync, BharatSyncVelocity, CommandJob, JedisPool]
- "redis_redissyncmanager_redissyncmanager": "RedisSyncManager" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/redis/RedisSyncManager.java:L17 | neighbors=[RedisSyncManager.java, BharatSync, BharatSyncVelocity, JedisPool, JedisPubSub, Logger]
- "utils_itemutils": "ItemUtils.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BaseComponent, Gson, Inventory, ItemStack, JsonObject]
- "antivpn_antivpnmanager_antivpnmanager": "AntiVpnManager" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/antivpn/AntiVpnManager.java:L27 | neighbors=[AntiVpnManager.java, .AntiVpnManager(), .downloadCidrs(), .fetchCloudflareRangesAsync(), .getKickMessage(), .getMap()]
- "api_bharatloginproviderimpl_bharatloginproviderimpl": "BharatLoginProviderImpl" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProviderImpl.java:L11 | neighbors=[BharatLoginProviderImpl.java, .BharatLoginProviderImpl(), .forceEndSession(), .forceStartSession(), .getOfflineUUID(), .getPlayerName()]
- "commit:repo:github.com/brdshado/BharatMC@166e706b034b15b83d1f3be1335c787fa7444c4a": "166e706 Fix missing listener block for VOTE_STATUS_RESPONSE in RedisSyncManager" | kind=Commit | source=git | neighbors=[BharatMC, 84a882e fix: resolve BMC coins not work…, c8edcde Fix VoteReminder async and use …, CoinFlipCommand.java, ReportCommand.java, PlayerKits2Hook.java]
- "commit:repo:github.com/brdshado/BharatMC@f18bed09a838e4aca4ccac36cc3a569ff8b2f0bf": "f18bed0 feat(ticketing): unified multi-server ticket engine driven by web admin…" | kind=Commit | source=git | neighbors=[6404f60 feat(core): implement robust li…, BharatMC, a07cb44 fix(dashboard): correct server_…, AuthCommand.java, BaseAuthCommand.java, ReportCommand.java]
- "crypto_ecdhkeymanager_ecdhkeymanager": "ECDHKeyManager" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/crypto/ECDHKeyManager.java:L27 | neighbors=[ECDHKeyManager.java, .cacheRemotePublicKey(), .checkRotations(), .decrypt(), .deriveAesKey(), .ECDHKeyManager()]
- "database_redismanager": "RedisManager.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, f95cf5d feat(social): shared redis conn…, BharatLogin, Cache, parse(), RedisManager]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-002.json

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
