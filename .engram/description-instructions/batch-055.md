# Node Description Batch 56 of 126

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

- "edit_inventoryeditrequirementsmanager_inventoryeditrequirementsmanager_setprice": ".setPrice()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditRequirementsManager.java:L97 | neighbors=[InventoryEditRequirementsManager, .openInventory()]
- "embedded_embeddedauthcoordinator_embeddedauthcoordinator_detachsession": ".detachSession()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthCoordinator.java:L112 | neighbors=[EmbeddedAuthCoordinator, .cleanupWaiting()]
- "embedded_embeddedauthcoordinator_embeddedauthcoordinator_isinlimbo": ".isInLimbo()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthCoordinator.java:L155 | neighbors=[EmbeddedAuthCoordinator, .onPlayReady()]
- "embedded_embeddedauthcoordinator_embeddedauthcoordinator_sendactionbar": ".sendActionBar()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthCoordinator.java:L316 | neighbors=[EmbeddedAuthCoordinator, .onPlayReady()]
- "embedded_embeddedauthpacketcodec_embeddedauthpacketcodec_createchunkbatchfinished": ".createChunkBatchFinished()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthPacketCodec.java:L254 | neighbors=[EmbeddedAuthPacketCodec, .getAdapter()]
- "embedded_embeddedauthpacketcodec_embeddedauthpacketcodec_createchunkbatchstart": ".createChunkBatchStart()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthPacketCodec.java:L250 | neighbors=[EmbeddedAuthPacketCodec, .getAdapter()]
- "embedded_embeddedauthpacketcodec_embeddedauthpacketcodec_createjoingame": ".createJoinGame()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthPacketCodec.java:L214 | neighbors=[EmbeddedAuthPacketCodec, .getAdapter()]
- "embedded_embeddedauthpacketcodec_embeddedauthpacketcodec_createknownpacks": ".createKnownPacks()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthPacketCodec.java:L114 | neighbors=[EmbeddedAuthPacketCodec, .getKnownPacksPacketId()]
- "embedded_embeddedauthpacketcodec_embeddedauthpacketcodec_createopenscreen": ".createOpenScreen()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthPacketCodec.java:L266 | neighbors=[EmbeddedAuthPacketCodec, .getAdapter()]
- "embedded_embeddedauthpacketcodec_embeddedauthpacketcodec_createplayerabilities": ".createPlayerAbilities()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthPacketCodec.java:L222 | neighbors=[EmbeddedAuthPacketCodec, .getAdapter()]
- "embedded_embeddedauthpacketcodec_embeddedauthpacketcodec_createplayerpositionandlook": ".createPlayerPositionAndLook()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthPacketCodec.java:L238 | neighbors=[EmbeddedAuthPacketCodec, .getAdapter()]
- "embedded_embeddedauthpacketcodec_embeddedauthpacketcodec_createregistrysyncpackets": ".createRegistrySyncPackets()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthPacketCodec.java:L128 | neighbors=[EmbeddedAuthPacketCodec, .getRegistrySyncPacketId()]
- "embedded_embeddedauthpacketcodec_embeddedauthpacketcodec_createspawnposition": ".createSpawnPosition()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthPacketCodec.java:L230 | neighbors=[EmbeddedAuthPacketCodec, .getAdapter()]
- "embedded_embeddedauthpacketcodec_embeddedauthpacketcodec_createstartwaitingforlevelchunks": ".createStartWaitingForLevelChunks()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthPacketCodec.java:L246 | neighbors=[EmbeddedAuthPacketCodec, .getAdapter()]
- "embedded_embeddedauthpacketcodec_embeddedauthpacketcodec_createtagsupdate": ".createTagsUpdate()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthPacketCodec.java:L183 | neighbors=[EmbeddedAuthPacketCodec, .getTagsUpdatePacketId()]
- "embedded_embeddedauthpacketcodec_embeddedauthpacketcodec_getfinishconfigurationpacketid": ".getFinishConfigurationPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthPacketCodec.java:L66 | neighbors=[EmbeddedAuthPacketCodec, .getAdapter()]
- "embedded_embeddedauthpacketcodec_embeddedauthpacketcodec_getjoingamepacketid": ".getJoinGamePacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthPacketCodec.java:L73 | neighbors=[EmbeddedAuthPacketCodec, .getAdapter()]
- "embedded_embeddedauthpacketcodec_embeddedauthpacketcodec_getopenscreenpacketid": ".getOpenScreenPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthPacketCodec.java:L80 | neighbors=[EmbeddedAuthPacketCodec, .getAdapter()]
- "embedded_embeddedauthpacketcodec_embeddedauthpacketcodec_getplayerabilitiespacketid": ".getPlayerAbilitiesPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthPacketCodec.java:L87 | neighbors=[EmbeddedAuthPacketCodec, .getAdapter()]
- "embedded_embeddedauthpacketcodec_embeddedauthpacketcodec_getplayerpositionandlookpacketid": ".getPlayerPositionAndLookPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthPacketCodec.java:L101 | neighbors=[EmbeddedAuthPacketCodec, .getAdapter()]
- "embedded_embeddedauthpacketcodec_embeddedauthpacketcodec_getspawnpositionpacketid": ".getSpawnPositionPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthPacketCodec.java:L94 | neighbors=[EmbeddedAuthPacketCodec, .getAdapter()]
- "embedded_embeddedauthserver_embeddedauthserver_isactive": ".isActive()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthServer.java:L124 | neighbors=[EmbeddedAuthServer, .start()]
- "embedded_embeddedauthserver_embeddedauthserver_start": ".start()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthServer.java:L57 | neighbors=[EmbeddedAuthServer, .isActive()]
- "embedded_embeddedauthsession_embeddedauthsession_cancelkeepalive": ".cancelKeepAlive()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L952 | neighbors=[EmbeddedAuthSession, .channelInactive()]
- "embedded_embeddedauthsession_embeddedauthsession_cancelpositionlock": ".cancelPositionLock()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L959 | neighbors=[EmbeddedAuthSession, .channelInactive()]
- "embedded_embeddedauthsession_embeddedauthsession_getcodecresource": ".getCodecResource()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L702 | neighbors=[EmbeddedAuthSession, .sendConfigurationData()]
- "embedded_embeddedauthsession_embeddedauthsession_getprotocolversion": ".getProtocolVersion()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L138 | neighbors=[EmbeddedAuthSession, .handleHandshake()]
- "embedded_embeddedauthsession_embeddedauthsession_gettagsresource": ".getTagsResource()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L706 | neighbors=[EmbeddedAuthSession, .sendConfigurationData()]
- "embedded_embeddedauthsession_embeddedauthsession_getusername": ".getUsername()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L135 | neighbors=[EmbeddedAuthSession, .handleLoginStart()]
- "embedded_embeddedauthsession_embeddedauthsession_readvarintfrombuf": ".readVarIntFromBuf()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L370 | neighbors=[EmbeddedAuthSession, .handlePlayRawPacket()]
- "embedded_embeddedauthsession_embeddedauthsession_senddiscordbook": ".sendDiscordBook()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L1154 | neighbors=[EmbeddedAuthSession, .triggerDiscordBook()]
- "embedded_embeddedauthsession_embeddedauthsession_sendwebsitebook": ".sendWebsiteBook()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L1095 | neighbors=[EmbeddedAuthSession, .triggerWebsiteBook()]
- "embedded_minecraftframedecoder_minecraftframedecoder_decode": ".decode()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/MinecraftFrameDecoder.java:L11 | neighbors=[MinecraftFrameDecoder, .readVarInt()]
- "embedded_minecraftframedecoder_minecraftframedecoder_readvarint": ".readVarInt()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/MinecraftFrameDecoder.java:L33 | neighbors=[MinecraftFrameDecoder, .decode()]
- "embedded_minecraftframeencoder_minecraftframeencoder_encode": ".encode()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/MinecraftFrameEncoder.java:L11 | neighbors=[MinecraftFrameEncoder, .writeVarInt()]
- "embedded_minecraftframeencoder_minecraftframeencoder_writevarint": ".writeVarInt()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/MinecraftFrameEncoder.java:L18 | neighbors=[MinecraftFrameEncoder, .encode()]
- "embedded_packetreader_packetreader_readlong": ".readLong()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/PacketReader.java:L56 | neighbors=[PacketReader, .readUuid()]
- "embedded_packetreader_packetreader_readstring": ".readString()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/PacketReader.java:L38 | neighbors=[PacketReader, .readVarInt()]
- "embedded_packetreader_packetreader_readuuid": ".readUuid()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/PacketReader.java:L68 | neighbors=[PacketReader, .readLong()]
- "embedded_packetreader_packetreader_readvarint": ".readVarInt()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/PacketReader.java:L21 | neighbors=[PacketReader, .readString()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-055.json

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
