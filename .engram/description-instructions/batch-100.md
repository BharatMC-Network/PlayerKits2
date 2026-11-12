# Node Description Batch 101 of 127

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

- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion": ".ComprehensivePlaceholderExpansion()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L40 | neighbors=[ComprehensivePlaceholderExpansion]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getauthor": ".getAuthor()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L56 | neighbors=[ComprehensivePlaceholderExpansion]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getidentifier": ".getIdentifier()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L51 | neighbors=[ComprehensivePlaceholderExpansion]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_injectvotepartydata": ".injectVotePartyData()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L770 | neighbors=[ComprehensivePlaceholderExpansion]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_persist": ".persist()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L66 | neighbors=[ComprehensivePlaceholderExpansion]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_updatelatestdonor": ".updateLatestDonor()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L406 | neighbors=[ComprehensivePlaceholderExpansion]
- "placeholders_legacyplaceholderexpansion_legacyplaceholderexpansion_getauthor": ".getAuthor()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/LegacyPlaceholderExpansion.java:L21 | neighbors=[LegacyPlaceholderExpansion]
- "placeholders_legacyplaceholderexpansion_legacyplaceholderexpansion_getidentifier": ".getIdentifier()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/LegacyPlaceholderExpansion.java:L16 | neighbors=[LegacyPlaceholderExpansion]
- "placeholders_legacyplaceholderexpansion_legacyplaceholderexpansion_getversion": ".getVersion()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/LegacyPlaceholderExpansion.java:L26 | neighbors=[LegacyPlaceholderExpansion]
- "placeholders_legacyplaceholderexpansion_legacyplaceholderexpansion_legacyplaceholderexpansion": ".LegacyPlaceholderExpansion()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/LegacyPlaceholderExpansion.java:L11 | neighbors=[LegacyPlaceholderExpansion]
- "placeholders_legacyplaceholderexpansion_legacyplaceholderexpansion_persist": ".persist()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/LegacyPlaceholderExpansion.java:L31 | neighbors=[LegacyPlaceholderExpansion]
- "placeholders_placeholdermanager_cacheddata_cacheddata": ".CachedData()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L397 | neighbors=[CachedData]
- "placeholders_placeholdermanager_placeholdermanager_clearallcontextplaceholders": ".clearAllContextPlaceholders()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L386 | neighbors=[PlaceholderManager]
- "placeholders_placeholdermanager_placeholdermanager_clearcache": ".clearCache()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L365 | neighbors=[PlaceholderManager]
- "placeholders_placeholdermanager_placeholdermanager_clearcacheforplayer": ".clearCacheForPlayer()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L358 | neighbors=[PlaceholderManager]
- "placeholders_placeholdermanager_placeholdermanager_clearcontextplaceholder": ".clearContextPlaceholder()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L379 | neighbors=[PlaceholderManager]
- "placeholders_placeholdermanager_placeholdermanager_placeholdermanager": ".PlaceholderManager()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L30 | neighbors=[PlaceholderManager]
- "placeholders_placeholdermanager_placeholdermanager_setcontextplaceholder": ".setContextPlaceholder()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L372 | neighbors=[PlaceholderManager]
- "playerlifecyclestate": "PlayerLifecycleState" | kind=code-symbol | neighbors=[EmbeddedAuthCoordinator]
- "playerprofile": "PlayerProfile" | kind=code-symbol | neighbors=[ItemUtils.java]
- "playertrackinglistener": "PlayerTrackingListener" | kind=code-symbol | neighbors=[BharatLogin]
- "pluginmessagelistener": "PluginMessageListener" | kind=code-symbol | neighbors=[BharatSync.java]
- "presentation_authpresentationmanager_authpresentationmanager_authpresentationmanager": ".AuthPresentationManager()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/AuthPresentationManager.java:L54 | neighbors=[AuthPresentationManager]
- "presentation_authpresentationmanager_authpresentationmanager_copydefaultresourceifmissing": ".copyDefaultResourceIfMissing()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/AuthPresentationManager.java:L66 | neighbors=[AuthPresentationManager]
- "presentation_authpresentationmanager_authpresentationmanager_createinstructions": ".createInstructions()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/AuthPresentationManager.java:L80 | neighbors=[AuthPresentationManager]
- "presentation_authpresentationmanager_authpresentationmanager_getdebugdelayms": ".getDebugDelayMs()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/AuthPresentationManager.java:L185 | neighbors=[AuthPresentationManager]
- "presentation_authpresentationmanager_authpresentationmanager_getdebugstage": ".getDebugStage()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/AuthPresentationManager.java:L181 | neighbors=[AuthPresentationManager]
- "presentation_authpresentationmanager_authpresentationmanager_getmaptiles": ".getMapTiles()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/AuthPresentationManager.java:L189 | neighbors=[AuthPresentationManager]
- "presentation_authpresentationmanager_authpresentationmanager_gettilesx": ".getTilesX()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/AuthPresentationManager.java:L205 | neighbors=[AuthPresentationManager]
- "presentation_authpresentationmanager_authpresentationmanager_gettilesy": ".getTilesY()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/AuthPresentationManager.java:L209 | neighbors=[AuthPresentationManager]
- "presentation_authpresentationmanager_authpresentationmanager_haspresentation": ".hasPresentation()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/AuthPresentationManager.java:L173 | neighbors=[AuthPresentationManager]
- "presentation_authpresentationmanager_authpresentationmanager_initialize": ".initialize()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/AuthPresentationManager.java:L61 | neighbors=[AuthPresentationManager]
- "presentation_authpresentationmanager_authpresentationmanager_isdebugsingletile": ".isDebugSingleTile()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/AuthPresentationManager.java:L177 | neighbors=[AuthPresentationManager]
- "presentation_generateauthimages_authscene_authscene": ".AuthScene()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/GenerateAuthImages.java:L26 | neighbors=[AuthScene]
- "presentation_generatediagnosticimage_generatediagnosticimage_main": ".main()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/GenerateDiagnosticImage.java:L9 | neighbors=[GenerateDiagnosticImage]
- "presentation_mappalette_mappalette_matchcolor": ".matchColor()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/MapPalette.java:L20 | neighbors=[MapPalette]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_abstractprotocoladapter": ".AbstractProtocolAdapter()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L28 | neighbors=[AbstractProtocolAdapter]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_createplayerabilities": ".createPlayerAbilities()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L94 | neighbors=[AbstractProtocolAdapter]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_createspawnposition": ".createSpawnPosition()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L103 | neighbors=[AbstractProtocolAdapter]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_getchunkbatchreceivedpacketid": ".getChunkBatchReceivedPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L616 | neighbors=[AbstractProtocolAdapter]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-100.json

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
