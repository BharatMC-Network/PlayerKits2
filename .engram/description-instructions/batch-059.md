# Node Description Batch 60 of 118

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

- "protocol_modern1212protocoladapter_modern1212protocoladapter_createplayerpositionandlook": ".createPlayerPositionAndLook()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern1212ProtocolAdapter.java:L125 | neighbors=[Modern1212ProtocolAdapter, .getPlayerPositionAndLookPacketId()]
- "protocol_modern1212protocoladapter_modern1212protocoladapter_getplayerpositionandlookpacketid": ".getPlayerPositionAndLookPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern1212ProtocolAdapter.java:L86 | neighbors=[Modern1212ProtocolAdapter, .createPlayerPositionAndLook()]
- "protocol_modern26xprotocoladapter_modern26xprotocoladapter_createplayerpositionandlook": ".createPlayerPositionAndLook()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern26xProtocolAdapter.java:L116 | neighbors=[Modern26xProtocolAdapter, .getPlayerPositionAndLookPacketId()]
- "protocol_modern26xprotocoladapter_modern26xprotocoladapter_getcenterchunkpacketid": ".getCenterChunkPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern26xProtocolAdapter.java:L66 | neighbors=[Modern26xProtocolAdapter, .shift()]
- "protocol_modern26xprotocoladapter_modern26xprotocoladapter_getentitymetadatapacketid": ".getEntityMetadataPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern26xProtocolAdapter.java:L142 | neighbors=[Modern26xProtocolAdapter, .shift()]
- "protocol_modern26xprotocoladapter_modern26xprotocoladapter_gethelditemslotpacketid": ".getHeldItemSlotPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern26xProtocolAdapter.java:L162 | neighbors=[Modern26xProtocolAdapter, .shift()]
- "protocol_modern26xprotocoladapter_modern26xprotocoladapter_getinitializeworldborderpacketid": ".getInitializeWorldBorderPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern26xProtocolAdapter.java:L152 | neighbors=[Modern26xProtocolAdapter, .shift()]
- "protocol_modern26xprotocoladapter_modern26xprotocoladapter_getlevelchunkpacketid": ".getLevelChunkPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern26xProtocolAdapter.java:L71 | neighbors=[Modern26xProtocolAdapter, .shift()]
- "protocol_modern26xprotocoladapter_modern26xprotocoladapter_getmapdatapacketid": ".getMapDataPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern26xProtocolAdapter.java:L132 | neighbors=[Modern26xProtocolAdapter, .shift()]
- "protocol_modern26xprotocoladapter_modern26xprotocoladapter_getopenbookpacketid": ".getOpenBookPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern26xProtocolAdapter.java:L51 | neighbors=[Modern26xProtocolAdapter, .shift()]
- "protocol_modern26xprotocoladapter_modern26xprotocoladapter_getopenscreenpacketid": ".getOpenScreenPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern26xProtocolAdapter.java:L46 | neighbors=[Modern26xProtocolAdapter, .shift()]
- "protocol_modern26xprotocoladapter_modern26xprotocoladapter_getplayerabilitiespacketid": ".getPlayerAbilitiesPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern26xProtocolAdapter.java:L56 | neighbors=[Modern26xProtocolAdapter, .shift()]
- "protocol_modern26xprotocoladapter_modern26xprotocoladapter_getspawnpositionpacketid": ".getSpawnPositionPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern26xProtocolAdapter.java:L61 | neighbors=[Modern26xProtocolAdapter, .shift()]
- "protocol_modern26xprotocoladapter_modern26xprotocoladapter_getupdatetimepacketid": ".getUpdateTimePacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern26xProtocolAdapter.java:L157 | neighbors=[Modern26xProtocolAdapter, .shift()]
- "protocol_presentationpacketbuilder_presentationpacketbuilder_createitemframespawnpacket": ".createItemFrameSpawnPacket()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/PresentationPacketBuilder.java:L49 | neighbors=[PresentationPacketBuilder, .getYawAngleForFacing()]
- "protocol_presentationpacketbuilder_presentationpacketbuilder_getfilledmapitemid": ".getFilledMapItemId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/PresentationPacketBuilder.java:L148 | neighbors=[PresentationPacketBuilder, .createItemFrameMetadataPacket()]
- "protocol_presentationpacketbuilder_presentationpacketbuilder_getmapidcomponenttype": ".getMapIdComponentType()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/PresentationPacketBuilder.java:L167 | neighbors=[PresentationPacketBuilder, .createItemFrameMetadataPacket()]
- "protocol_presentationpacketbuilder_presentationpacketbuilder_getyawangleforfacing": ".getYawAngleForFacing()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/PresentationPacketBuilder.java:L133 | neighbors=[PresentationPacketBuilder, .createItemFrameSpawnPacket()]
- "protocol_protocolcompatibilityinspectiontest_protocolcompatibilityinspectiontest_testpacket": ".testPacket()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/embedded/protocol/ProtocolCompatibilityInspectionTest.java:L202 | neighbors=[ProtocolCompatibilityInspectionTest, .testPlayPacketsAgainstVelocityDecoder()]
- "protocol_protocolcompatibilityinspectiontest_protocolcompatibilityinspectiontest_testtypedpacketencoding": ".testTypedPacketEncoding()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/embedded/protocol/ProtocolCompatibilityInspectionTest.java:L184 | neighbors=[ProtocolCompatibilityInspectionTest, .testPlayPacketsAgainstVelocityDecoder()]
- "redis_redissyncmanager_redissyncmanager_redissyncmanager": ".RedisSyncManager()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/redis/RedisSyncManager.java:L29 | neighbors=[RedisSyncManager, .initialize()]
- "redis_redissyncmanager_redissyncmanager_startlistener": ".startListener()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/redis/RedisSyncManager.java:L99 | neighbors=[RedisSyncManager, .initialize()]
- "redis_socialredismanager_socialredismanager_buffersocialmessage": ".bufferSocialMessage()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialRedisManager.java:L75 | neighbors=[SocialRedisManager, .withConnection()]
- "redis_socialredismanager_socialredismanager_ensureconsumergroupexists": ".ensureConsumerGroupExists()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialRedisManager.java:L36 | neighbors=[SocialRedisManager, .withConnection()]
- "redis_socialredismanager_socialredismanager_isplayerwebonline": ".isPlayerWebOnline()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialRedisManager.java:L106 | neighbors=[SocialRedisManager, .withConnection()]
- "redis_socialstreamconsumer_socialstreamconsumer_ack": ".ack()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L275 | neighbors=[SocialStreamConsumer, .processMessage()]
- "redis_socialstreamconsumer_socialstreamconsumer_handlediscordlinkednotification": ".handleDiscordLinkedNotification()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L201 | neighbors=[SocialStreamConsumer, .processMessage()]
- "redis_socialstreamconsumer_socialstreamconsumer_handledmdelivery": ".handleDmDelivery()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L159 | neighbors=[SocialStreamConsumer, .processMessage()]
- "redis_socialstreamconsumer_socialstreamconsumer_waitforloginapi": ".waitForLoginApi()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L251 | neighbors=[SocialStreamConsumer, .consumeLoop()]
- "reentrantlock": "ReentrantLock" | kind=code-symbol | neighbors=[PinataManager.java, PinataManager]
- "routing_externallimboroutingtest_externallimboroutingtest_createmockplayer": ".createMockPlayer()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/routing/ExternalLimboRoutingTest.java:L73 | neighbors=[ExternalLimboRoutingTest, .setUp()]
- "routing_externallimboroutingtest_externallimboroutingtest_createmockserver": ".createMockServer()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/routing/ExternalLimboRoutingTest.java:L51 | neighbors=[ExternalLimboRoutingTest, .setUp()]
- "scheduledfuture": "ScheduledFuture" | kind=code-symbol | neighbors=[EmbeddedAuthSession.java, EmbeddedAuthSession]
- "scheduler_bukkitschedulerimpl_bukkitschedulerimpl_runtask": ".runTask()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/BukkitSchedulerImpl.java:L29 | neighbors=[BukkitSchedulerImpl, .runTaskForEntity()]
- "scheduler_bukkitschedulerimpl_bukkitschedulerimpl_runtaskforentity": ".runTaskForEntity()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/BukkitSchedulerImpl.java:L34 | neighbors=[BukkitSchedulerImpl, .runTask()]
- "scheduler_schedulerprovider_schedulerprovider_getscheduler": ".getScheduler()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/SchedulerProvider.java:L17 | neighbors=[SchedulerProvider, .isFolia()]
- "scheduler_schedulerprovider_schedulerprovider_isfolia": ".isFolia()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/SchedulerProvider.java:L35 | neighbors=[SchedulerProvider, .getScheduler()]
- "scheduler_taskhandle_taskhandle": "TaskHandle" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/TaskHandle.java:L6 | neighbors=[TaskHandle.java, .cancel()]
- "scripts_design_system_designsystemgenerator_build_style_lookup": "._build_style_lookup()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L322 | neighbors=[DesignSystemGenerator, .__init__()]
- "scripts_design_system_designsystemgenerator_load_landing_patterns": "._load_landing_patterns()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L307 | neighbors=[DesignSystemGenerator, .__init__()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-059.json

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
