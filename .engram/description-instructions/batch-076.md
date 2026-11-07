# Node Description Batch 77 of 118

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
- "embedded_packetwriter_packetwriter_build": ".build()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/PacketWriter.java:L109 | neighbors=[PacketWriter]
- "embedded_packetwriter_packetwriter_getbuf": ".getBuf()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/PacketWriter.java:L23 | neighbors=[PacketWriter]
- "embedded_packetwriter_packetwriter_writeboolean": ".writeBoolean()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/PacketWriter.java:L73 | neighbors=[PacketWriter]
- "embedded_packetwriter_packetwriter_writedouble": ".writeDouble()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/PacketWriter.java:L98 | neighbors=[PacketWriter]
- "embedded_packetwriter_packetwriter_writefloat": ".writeFloat()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/PacketWriter.java:L93 | neighbors=[PacketWriter]
- "embedded_packetwriter_packetwriter_writeint": ".writeInt()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/PacketWriter.java:L83 | neighbors=[PacketWriter]
- "embedded_packetwriter_packetwriter_writeshort": ".writeShort()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/PacketWriter.java:L78 | neighbors=[PacketWriter]
- "embeddedauthcoordinator": "EmbeddedAuthCoordinator" | kind=code-symbol | neighbors=[EmbeddedAuthServer]
- "env_var_context7_api_key": "CONTEXT7_API_KEY" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[context7]
- "env_var_github_personal_access_token": "GITHUB_PERSONAL_ACCESS_TOKEN" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[github]
- "env_var_memory_bank_root": "MEMORY_BANK_ROOT" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[memory-bank]
- "equipmentslot": "EquipmentSlot" | kind=code-symbol | neighbors=[ItemUtils.java]
- "error_errorhandler_errorcategory": "ErrorCategory()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L28 | neighbors=[ErrorHandler.java]
- "error_errorhandler_errorhandler_clearerrorstats": ".clearErrorStats()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L165 | neighbors=[ErrorHandler]
- "error_errorhandler_errorhandler_errorhandler": ".ErrorHandler()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L55 | neighbors=[ErrorHandler]
- "error_errorhandler_errorhandler_getinstance": ".getInstance()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L63 | neighbors=[ErrorHandler]
- "error_errorhandler_errorseverity": "ErrorSeverity()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L46 | neighbors=[ErrorHandler.java]
- "error_errorhandler_errorstats_getlasterror": ".getLastError()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L202 | neighbors=[ErrorStats]
- "errorstats": "ErrorStats" | kind=code-symbol | neighbors=[ErrorHandler]
- "events_playerauthsuccessevent_playerauthsuccessevent_getplayer": ".getPlayer()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerAuthSuccessEvent.java:L16 | neighbors=[PlayerAuthSuccessEvent]
- "events_playerauthsuccessevent_playerauthsuccessevent_playerauthsuccessevent": ".PlayerAuthSuccessEvent()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerAuthSuccessEvent.java:L12 | neighbors=[PlayerAuthSuccessEvent]
- "events_playerlogoutevent_playerlogoutevent_getplayer": ".getPlayer()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerLogoutEvent.java:L15 | neighbors=[PlayerLogoutEvent]
- "events_playerlogoutevent_playerlogoutevent_playerlogoutevent": ".PlayerLogoutEvent()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerLogoutEvent.java:L11 | neighbors=[PlayerLogoutEvent]
- "events_playerregisterevent_playerregisterevent_getplayer": ".getPlayer()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerRegisterEvent.java:L15 | neighbors=[PlayerRegisterEvent]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-076.json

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
