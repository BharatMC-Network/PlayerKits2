# Node Description Batch 67 of 206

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

- "placeholders_placeholdermanager_placeholdermanager_getplayerpackages": ".getPlayerPackages()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L190 | neighbors=[PlaceholderManager, .getCachedData(), .replaceBMCPlaceholders()]
- "placeholders_placeholdermanager_placeholdermanager_getplayerrank": ".getPlayerRank()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L236 | neighbors=[PlaceholderManager, .getCachedData(), .replaceBMCPlaceholders()]
- "placeholders_placeholdermanager_placeholdermanager_getservertotalcoins": ".getServerTotalCoins()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L308 | neighbors=[PlaceholderManager, .getCachedData(), .replaceBMCPlaceholders()]
- "placeholders_placeholdermanager_placeholdermanager_gettotalplayerswithcoins": ".getTotalPlayersWithCoins()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L272 | neighbors=[PlaceholderManager, .getCachedData(), .replaceBMCPlaceholders()]
- "player_pvpmode_pvpmode_enablepvp": ".enablePvP()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PvPMode.java:L175 | neighbors=[PvPMode, getSlot(), .onTick()]
- "player_pvpmode_pvpmode_giveswitcher": ".giveSwitcher()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PvPMode.java:L404 | neighbors=[PvPMode, .onJoin(), .onRespawn()]
- "player_pvpmode_pvpmode_ontick": ".onTick()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PvPMode.java:L130 | neighbors=[PvPMode, .disablePvP(), .enablePvP()]
- "playerdatakit": "PlayerDataKit" | kind=code-symbol | neighbors=[PlayersConfigManager.java, MySQLConnection.java, PlayerData]
- "playerdatamanager": "PlayerDataManager" | kind=code-symbol | neighbors=[MainCommand.java, PlayerKits2, PlayerKitsAPI.java]
- "playerkits2hook": "PlayerKits2Hook" | kind=code-symbol | neighbors=[KitIntegrationManager, BharatSync.java, BharatSync]
- "playersconfigmanager": "PlayersConfigManager" | kind=code-symbol | neighbors=[ConfigsManager, MigrationManager.java, PlayerDataManager.java]
- "presentation_authpresentationmanager_authpresentationmanager_loadallimages": ".loadAllImages()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/AuthPresentationManager.java:L96 | neighbors=[AuthPresentationManager, .loadTilesFromFile(), getFilename()]
- "presentation_generateauthimages_authscene": "AuthScene" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/GenerateAuthImages.java:L11 | neighbors=[GenerateAuthImages.java, Color, .AuthScene()]
- "presentation_mappalette": "MapPalette.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/MapPalette.java:L1 | neighbors=[b420254 Fix 1.21.11 Auth-Limbo visual p…, Color, MapPalette]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_componenttonbt": ".componentToNbt()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L973 | neighbors=[AbstractProtocolAdapter, .jsonObjectToNbt(), .writeWrittenBookContentComponent()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_createchunkbatchfinished": ".createChunkBatchFinished()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L607 | neighbors=[AbstractProtocolAdapter, .getChunkBatchFinishedPacketId(), .writeVarInt()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_createhelditemslot": ".createHeldItemSlot()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L864 | neighbors=[AbstractProtocolAdapter, .getHeldItemSlotPacketId(), .writeVarInt()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_createopenbook": ".createOpenBook()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L1043 | neighbors=[AbstractProtocolAdapter, .getOpenBookPacketId(), .writeVarInt()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_createopenscreen": ".createOpenScreen()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L507 | neighbors=[AbstractProtocolAdapter, .writeNbtComponent(), .writeVarInt()]
- "protocol_joingamecompatibilitytest_joingamecompatibilitytest": "JoinGameCompatibilityTest" | kind=code-symbol | source=Plugins/bharatmc-login/src/test/java/com/bharatmc/login/embedded/protocol/JoinGameCompatibilityTest.java:L16 | neighbors=[JoinGameCompatibilityTest.java, .supportedVersions(), .testJoinGameDecodeAcrossAllVersions()]
- "protocol_modern26xprotocoladapter_modern26xprotocoladapter_getplayerpositionandlookpacketid": ".getPlayerPositionAndLookPacketId()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern26xProtocolAdapter.java:L76 | neighbors=[Modern26xProtocolAdapter, .createPlayerPositionAndLook(), .shift()]
- "protocol_preconfigprotocoladapter_preconfigprotocoladapter_createjoingame": ".createJoinGame()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/PreConfigProtocolAdapter.java:L238 | neighbors=[PreConfigProtocolAdapter, .writeCodecNbt(), .writeDimensionNbt()]
- "protocol_preconfigprotocoladapter_preconfigprotocoladapter_getcodecresource": ".getCodecResource()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/PreConfigProtocolAdapter.java:L24 | neighbors=[PreConfigProtocolAdapter, .writeCodecNbt(), .writeDimensionNbt()]
- "protocol_preconfigprotocoladapter_preconfigprotocoladapter_writeemptycodec": ".writeEmptyCodec()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/PreConfigProtocolAdapter.java:L345 | neighbors=[PreConfigProtocolAdapter, .writeCodecNbt(), .writeDimensionNbt()]
- "protocol_presentationpacketbuilder_presentationpacketbuilder_createitemframemetadatapacket": ".createItemFrameMetadataPacket()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/PresentationPacketBuilder.java:L175 | neighbors=[PresentationPacketBuilder, .getFilledMapItemId(), .getMapIdComponentType()]
- "protocol_protocoladapterregistry": "ProtocolAdapterRegistry.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapterRegistry.java:L1 | neighbors=[f05fa83 fix(protocol): resolve 1.21.11 …, ProtocolAdapterRegistry, ProtocolVersion]
- "protocol_protocolcompatibilityinspectiontest_protocolcompatibilityinspectiontest_testplaypacketsagainstvelocitydecoder": ".testPlayPacketsAgainstVelocityDecoder()" | kind=code-symbol | source=Plugins/bharatmc-login/src/test/java/com/bharatmc/login/embedded/protocol/ProtocolCompatibilityInspectionTest.java:L24 | neighbors=[ProtocolCompatibilityInspectionTest, .testPacket(), .testTypedPacketEncoding()]
- "ranking_elodecaytask": "EloDecayTask.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/EloDecayTask.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, EloDecayTask]
- "ranking_playerprofile": "PlayerProfile.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, ModeStats, PlayerProfile]
- "ranking_rankingmanager_rankingmanager_getprofile": ".getProfile()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/RankingManager.java:L243 | neighbors=[RankingManager, .checkPlacement(), .playSound()]
- "redis_redismanager_redismanager_announcepresence": ".announcePresence()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/RedisManager.java:L166 | neighbors=[RedisManager, .publish(), .connect()]
- "redis_redismanager_redismanager_connect": ".connect()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/RedisManager.java:L44 | neighbors=[RedisManager, .announcePresence(), .startHeartbeat()]
- "redis_redismanager_redismanager_handlematchmakingpayload": ".handleMatchmakingPayload()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/RedisManager.java:L314 | neighbors=[RedisManager, .publish(), .message()]
- "redis_redismanager_redismessagelistener": "RedisMessageListener" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/RedisManager.java:L208 | neighbors=[RedisManager.java, .message(), RedisPubSubAdapter]
- "redis_redissyncmanager_redissyncmanager_initialize": ".initialize()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/redis/RedisSyncManager.java:L53 | neighbors=[RedisSyncManager, .startListener(), .RedisSyncManager()]
- "redis_socialstreamconsumer_socialstreamconsumer_processmessage": ".processMessage()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L143 | neighbors=[SocialStreamConsumer, .consumeLoop(), .ack()]
- "reflection_armorstandname": "ArmorStandName.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/reflection/ArmorStandName.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, ArmorStand, ArmorStandName]
- "repository_databaserepository_databaserepository_logflip": ".logFlip()" | kind=code-symbol | source=Plugins/BMCCoinFlip/src/main/java/com/sryel/bmccoinflip/repository/DatabaseRepository.java:L58 | neighbors=[DatabaseRepository, .getConnection(), .updateStats()]
- "routing_externallimboroutingtest_externallimboroutingtest_setup": ".setUp()" | kind=code-symbol | source=Plugins/bharatmc-login/src/test/java/com/bharatmc/login/routing/ExternalLimboRoutingTest.java:L33 | neighbors=[ExternalLimboRoutingTest, .createMockPlayer(), .createMockServer()]
- "scheduler_schedulerprovider": "SchedulerProvider.java" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/SchedulerProvider.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Plugin, SchedulerProvider]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-066.json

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
