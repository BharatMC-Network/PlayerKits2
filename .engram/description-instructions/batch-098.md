# Node Description Batch 99 of 118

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

- "protocol_protocoladapter_protocoladapter_getcodecresource": ".getCodecResource()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L47 | neighbors=[ProtocolAdapter]
- "protocol_protocoladapter_protocoladapter_getconfirmteleportationpacketid": ".getConfirmTeleportationPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L179 | neighbors=[ProtocolAdapter]
- "protocol_protocoladapter_protocoladapter_getentitymetadatapacketid": ".getEntityMetadataPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L203 | neighbors=[ProtocolAdapter]
- "protocol_protocoladapter_protocoladapter_getfinishconfigurationpacketid": ".getFinishConfigurationPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L42 | neighbors=[ProtocolAdapter]
- "protocol_protocoladapter_protocoladapter_gethelditemslotpacketid": ".getHeldItemSlotPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L230 | neighbors=[ProtocolAdapter]
- "protocol_protocoladapter_protocoladapter_getinitializeworldborderpacketid": ".getInitializeWorldBorderPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L293 | neighbors=[ProtocolAdapter]
- "protocol_protocoladapter_protocoladapter_getitemframeentitytypeid": ".getItemFrameEntityTypeId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L208 | neighbors=[ProtocolAdapter]
- "protocol_protocoladapter_protocoladapter_getjoingamepacketid": ".getJoinGamePacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L57 | neighbors=[ProtocolAdapter]
- "protocol_protocoladapter_protocoladapter_getknownpackspacketid": ".getKnownPacksPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L27 | neighbors=[ProtocolAdapter]
- "protocol_protocoladapter_protocoladapter_getlevelchunkpacketid": ".getLevelChunkPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L88 | neighbors=[ProtocolAdapter]
- "protocol_protocoladapter_protocoladapter_getmapdatapacketid": ".getMapDataPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L193 | neighbors=[ProtocolAdapter]
- "protocol_protocoladapter_protocoladapter_getopenbookpacketid": ".getOpenBookPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L224 | neighbors=[ProtocolAdapter]
- "protocol_protocoladapter_protocoladapter_getopenscreenpacketid": ".getOpenScreenPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L62 | neighbors=[ProtocolAdapter]
- "protocol_protocoladapter_protocoladapter_getplayerabilitiespacketid": ".getPlayerAbilitiesPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L67 | neighbors=[ProtocolAdapter]
- "protocol_protocoladapter_protocoladapter_getplayercommandpacketid": ".getPlayerCommandPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L248 | neighbors=[ProtocolAdapter]
- "protocol_protocoladapter_protocoladapter_getplayerdiggingpacketid": ".getPlayerDiggingPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L260 | neighbors=[ProtocolAdapter]
- "protocol_protocoladapter_protocoladapter_getplayerinputpacketid": ".getPlayerInputPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L254 | neighbors=[ProtocolAdapter]
- "protocol_protocoladapter_protocoladapter_getplayerpositionandlookpacketid": ".getPlayerPositionAndLookPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L77 | neighbors=[ProtocolAdapter]
- "protocol_protocoladapter_protocoladapter_getprotocolversion": ".getProtocolVersion()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L16 | neighbors=[ProtocolAdapter]
- "protocol_protocoladapter_protocoladapter_getregistrysyncpacketid": ".getRegistrySyncPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L32 | neighbors=[ProtocolAdapter]
- "protocol_protocoladapter_protocoladapter_getserverdatapacketid": ".getServerDataPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L307 | neighbors=[ProtocolAdapter]
- "protocol_protocoladapter_protocoladapter_getsetslotpacketid": ".getSetSlotPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L217 | neighbors=[ProtocolAdapter]
- "protocol_protocoladapter_protocoladapter_getspawnentitypacketid": ".getSpawnEntityPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L198 | neighbors=[ProtocolAdapter]
- "protocol_protocoladapter_protocoladapter_getspawnpositionpacketid": ".getSpawnPositionPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L72 | neighbors=[ProtocolAdapter]
- "protocol_protocoladapter_protocoladapter_gettagsresource": ".getTagsResource()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L52 | neighbors=[ProtocolAdapter]
- "protocol_protocoladapter_protocoladapter_gettagsupdatepacketid": ".getTagsUpdatePacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L37 | neighbors=[ProtocolAdapter]
- "protocol_protocoladapter_protocoladapter_getupdatetimepacketid": ".getUpdateTimePacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L300 | neighbors=[ProtocolAdapter]
- "protocol_protocoladapter_protocoladapter_getuseentitypacketid": ".getUseEntityPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L236 | neighbors=[ProtocolAdapter]
- "protocol_protocoladapter_protocoladapter_getuseitempacketid": ".getUseItemPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L242 | neighbors=[ProtocolAdapter]
- "protocol_protocoladapter_protocoladapter_hasconfigurationphase": ".hasConfigurationPhase()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L22 | neighbors=[ProtocolAdapter]
- "protocol_protocoladapterregistry_protocoladapterregistry_get": ".get()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapterRegistry.java:L68 | neighbors=[ProtocolAdapterRegistry]
- "protocol_protocoladapterregistry_protocoladapterregistry_protocoladapterregistry": ".ProtocolAdapterRegistry()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapterRegistry.java:L62 | neighbors=[ProtocolAdapterRegistry]
- "protocol_protocolcompatibilityinspectiontest_protocolcompatibilityinspectiontest_inspect113packetmappings": ".inspect113PacketMappings()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/embedded/protocol/ProtocolCompatibilityInspectionTest.java:L290 | neighbors=[ProtocolCompatibilityInspectionTest]
- "protocol_protocolcompatibilityinspectiontest_protocolcompatibilityinspectiontest_supportedversions": ".supportedVersions()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/embedded/protocol/ProtocolCompatibilityInspectionTest.java:L18 | neighbors=[ProtocolCompatibilityInspectionTest]
- "protocol_protocolcompatibilityinspectiontest_protocolcompatibilityinspectiontest_testmodern1212packetidintegrity": ".testModern1212PacketIdIntegrity()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/embedded/protocol/ProtocolCompatibilityInspectionTest.java:L228 | neighbors=[ProtocolCompatibilityInspectionTest]
- "publickey": "PublicKey" | kind=code-symbol | neighbors=[ECDHKeyManager]
- "redis_redissyncmanager_redissyncmanager_handlemessage": ".handleMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/redis/RedisSyncManager.java:L176 | neighbors=[RedisSyncManager]
- "redis_redissyncmanager_redissyncmanager_processbroadcastmessage": ".processBroadcastMessage()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/redis/RedisSyncManager.java:L69 | neighbors=[RedisSyncManager]
- "redis_redissyncmanager_redissyncmanager_processredismessage": ".processRedisMessage()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/redis/RedisSyncManager.java:L83 | neighbors=[RedisSyncManager]
- "redis_redissyncmanager_redissyncmanager_requesteventsync": ".requestEventSync()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/redis/RedisSyncManager.java:L143 | neighbors=[RedisSyncManager]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-098.json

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
