# Node Description Batch 76 of 118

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

- "embedded_embeddedauthcoordinator_embeddedauthcoordinator_getlifecyclestate": ".getLifecycleState()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthCoordinator.java:L333 | neighbors=[EmbeddedAuthCoordinator]
- "embedded_embeddedauthcoordinator_embeddedauthcoordinator_getplugin": ".getPlugin()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthCoordinator.java:L62 | neighbors=[EmbeddedAuthCoordinator]
- "embedded_embeddedauthcoordinator_embeddedauthcoordinator_getsession": ".getSession()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthCoordinator.java:L128 | neighbors=[EmbeddedAuthCoordinator]
- "embedded_embeddedauthcoordinator_embeddedauthcoordinator_iswaiting": ".isWaiting()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthCoordinator.java:L162 | neighbors=[EmbeddedAuthCoordinator]
- "embedded_embeddedauthcoordinator_embeddedauthcoordinator_markauthenticated": ".markAuthenticated()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthCoordinator.java:L287 | neighbors=[EmbeddedAuthCoordinator]
- "embedded_embeddedauthcoordinator_embeddedauthcoordinator_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthCoordinator.java:L581 | neighbors=[EmbeddedAuthCoordinator]
- "embedded_embeddedauthpacketcodec_embeddedauthpacketcodec_createactionbarpacket": ".createActionBarPacket()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthPacketCodec.java:L286 | neighbors=[EmbeddedAuthPacketCodec]
- "embedded_embeddedauthpacketcodec_embeddedauthpacketcodec_createsystemchatpacket": ".createSystemChatPacket()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthPacketCodec.java:L274 | neighbors=[EmbeddedAuthPacketCodec]
- "embedded_embeddedauthserver_embeddedauthserver_embeddedauthserver": ".EmbeddedAuthServer()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthServer.java:L38 | neighbors=[EmbeddedAuthServer]
- "embedded_embeddedauthserver_embeddedauthserver_getboundport": ".getBoundPort()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthServer.java:L128 | neighbors=[EmbeddedAuthServer]
- "embedded_embeddedauthserver_embeddedauthserver_getcoordinator": ".getCoordinator()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthServer.java:L50 | neighbors=[EmbeddedAuthServer]
- "embedded_embeddedauthserver_embeddedauthserver_getproxyserver": ".getProxyServer()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthServer.java:L42 | neighbors=[EmbeddedAuthServer]
- "embedded_embeddedauthserver_embeddedauthserver_getserverinfo": ".getServerInfo()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthServer.java:L132 | neighbors=[EmbeddedAuthServer]
- "embedded_embeddedauthserver_embeddedauthserver_getsession": ".getSession()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthServer.java:L160 | neighbors=[EmbeddedAuthServer]
- "embedded_embeddedauthserver_embeddedauthserver_registersession": ".registerSession()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthServer.java:L136 | neighbors=[EmbeddedAuthServer]
- "embedded_embeddedauthserver_embeddedauthserver_setcoordinator": ".setCoordinator()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthServer.java:L46 | neighbors=[EmbeddedAuthServer]
- "embedded_embeddedauthserver_embeddedauthserver_stop": ".stop()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthServer.java:L87 | neighbors=[EmbeddedAuthServer]
- "embedded_embeddedauthserver_embeddedauthserver_unregistersession": ".unregisterSession()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthServer.java:L148 | neighbors=[EmbeddedAuthServer]
- "embedded_embeddedauthsession_embeddedauthsession_channelactive": ".channelActive()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L158 | neighbors=[EmbeddedAuthSession]
- "embedded_embeddedauthsession_embeddedauthsession_embeddedauthsession": ".EmbeddedAuthSession()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L128 | neighbors=[EmbeddedAuthSession]
- "embedded_embeddedauthsession_embeddedauthsession_exceptioncaught": ".exceptionCaught()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L382 | neighbors=[EmbeddedAuthSession]
- "embedded_embeddedauthsession_embeddedauthsession_getchannel": ".getChannel()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L133 | neighbors=[EmbeddedAuthSession]
- "embedded_embeddedauthsession_embeddedauthsession_getclosereason": ".getCloseReason()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L141 | neighbors=[EmbeddedAuthSession]
- "embedded_embeddedauthsession_embeddedauthsession_getcurrentauthstate": ".getCurrentAuthState()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L150 | neighbors=[EmbeddedAuthSession]
- "embedded_embeddedauthsession_embeddedauthsession_getprotocolversionint": ".getProtocolVersionInt()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L140 | neighbors=[EmbeddedAuthSession]
- "embedded_embeddedauthsession_embeddedauthsession_getstate": ".getState()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L134 | neighbors=[EmbeddedAuthSession]
- "embedded_embeddedauthsession_embeddedauthsession_getuuid": ".getUuid()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L136 | neighbors=[EmbeddedAuthSession]
- "embedded_embeddedauthsession_embeddedauthsession_iscachedhas2fa": ".isCachedHas2fa()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L144 | neighbors=[EmbeddedAuthSession]
- "embedded_embeddedauthsession_embeddedauthsession_iscachedregistered": ".isCachedRegistered()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L142 | neighbors=[EmbeddedAuthSession]
- "embedded_embeddedauthsession_embeddedauthsession_setcachedauthdetails": ".setCachedAuthDetails()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L146 | neighbors=[EmbeddedAuthSession]
- "embedded_embeddedauthsession_embeddedauthsession_setcachedhas2fa": ".setCachedHas2fa()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L145 | neighbors=[EmbeddedAuthSession]
- "embedded_embeddedauthsession_embeddedauthsession_setcachedregistered": ".setCachedRegistered()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L143 | neighbors=[EmbeddedAuthSession]
- "embedded_embeddedauthsession_embeddedauthsession_updatepresentation": ".updatePresentation()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L1209 | neighbors=[EmbeddedAuthSession]
- "embedded_packetreader_packetreader_getbuf": ".getBuf()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/PacketReader.java:L17 | neighbors=[PacketReader]
- "embedded_packetreader_packetreader_packetreader": ".PacketReader()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/PacketReader.java:L13 | neighbors=[PacketReader]
- "embedded_packetreader_packetreader_readboolean": ".readBoolean()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/PacketReader.java:L64 | neighbors=[PacketReader]
- "embedded_packetreader_packetreader_readfloat": ".readFloat()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/PacketReader.java:L60 | neighbors=[PacketReader]
- "embedded_packetreader_packetreader_readint": ".readInt()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/PacketReader.java:L52 | neighbors=[PacketReader]
- "embedded_packetreader_packetreader_readremainingbytes": ".readRemainingBytes()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/PacketReader.java:L72 | neighbors=[PacketReader]
- "embedded_packetreader_packetreader_readunsignedshort": ".readUnsignedShort()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/PacketReader.java:L48 | neighbors=[PacketReader]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-075.json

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
