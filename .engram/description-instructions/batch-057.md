# Node Description Batch 58 of 119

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

- "protocol_abstractprotocoladapter_abstractprotocoladapter_createemptychunk": ".createEmptyChunk()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L198 | neighbors=[AbstractProtocolAdapter, .writeVarInt()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_createplayerpositionandlook": ".createPlayerPositionAndLook()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L150 | neighbors=[AbstractProtocolAdapter, .writeVarInt()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_createserverdata": ".createServerData()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L1081 | neighbors=[AbstractProtocolAdapter, .getServerDataPacketId()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_createsetcenterchunk": ".createSetCenterChunk()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L190 | neighbors=[AbstractProtocolAdapter, .writeVarInt()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_createstartwaitingforlevelchunks": ".createStartWaitingForLevelChunks()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L573 | neighbors=[AbstractProtocolAdapter, .getChangeGameStatePacketId()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_fallbackjoingamepacketid": ".fallbackJoinGamePacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L92 | neighbors=[AbstractProtocolAdapter, .getJoinGamePacketId()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_getchangegamestatepacketid": ".getChangeGameStatePacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L555 | neighbors=[AbstractProtocolAdapter, .createStartWaitingForLevelChunks()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_getchunkbatchfinishedpacketid": ".getChunkBatchFinishedPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L592 | neighbors=[AbstractProtocolAdapter, .createChunkBatchFinished()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_getchunkbatchstartpacketid": ".getChunkBatchStartPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L584 | neighbors=[AbstractProtocolAdapter, .createChunkBatchStart()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_gethelditemslotpacketid": ".getHeldItemSlotPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L760 | neighbors=[AbstractProtocolAdapter, .createHeldItemSlot()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_getjoingamepacketid": ".getJoinGamePacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L82 | neighbors=[AbstractProtocolAdapter, .fallbackJoinGamePacketId()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_getopenbookpacketid": ".getOpenBookPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L742 | neighbors=[AbstractProtocolAdapter, .createOpenBook()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_getserverdatapacketid": ".getServerDataPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L1059 | neighbors=[AbstractProtocolAdapter, .createServerData()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_getsetslotpacketid": ".getSetSlotPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L724 | neighbors=[AbstractProtocolAdapter, .createSetSlotWrittenBook()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_jsonobjecttonbt": ".jsonObjectToNbt()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L980 | neighbors=[AbstractProtocolAdapter, .componentToNbt()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_writenbtcomponent": ".writeNbtComponent()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L543 | neighbors=[AbstractProtocolAdapter, .createOpenScreen()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_writewrittenbooknbt": ".writeWrittenBookNbt()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L1019 | neighbors=[AbstractProtocolAdapter, .createSetSlotWrittenBook()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_writtenbookcontentcomponenttypeid": ".writtenBookContentComponentTypeId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L921 | neighbors=[AbstractProtocolAdapter, .createSetSlotWrittenBook()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_writtenbookitemid": ".writtenBookItemId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L701 | neighbors=[AbstractProtocolAdapter, .createSetSlotWrittenBook()]
- "protocol_modern12111protocoladapter_modern12111protocoladapter_createplayerpositionandlook": ".createPlayerPositionAndLook()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern12111ProtocolAdapter.java:L105 | neighbors=[Modern12111ProtocolAdapter, .getPlayerPositionAndLookPacketId()]
- "protocol_modern12111protocoladapter_modern12111protocoladapter_getplayerpositionandlookpacketid": ".getPlayerPositionAndLookPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern12111ProtocolAdapter.java:L68 | neighbors=[Modern12111ProtocolAdapter, .createPlayerPositionAndLook()]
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

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-057.json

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
