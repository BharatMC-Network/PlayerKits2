# Node Description Batch 61 of 120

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

- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_extractvotepartyfield": ".extractVotePartyField()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L850 | neighbors=[ComprehensivePlaceholderExpansion, .getVotePartyStatus()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getcacheddata": ".getCachedData()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L735 | neighbors=[ComprehensivePlaceholderExpansion, .getCacheDuration()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getplayerrank": ".getPlayerRank()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L692 | neighbors=[ComprehensivePlaceholderExpansion, .onRequest()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getrecentdonor": ".getRecentDonor()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L1272 | neighbors=[ComprehensivePlaceholderExpansion, .getLeaderboardPlaceholder()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getservertotalcoins": ".getServerTotalCoins()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L708 | neighbors=[ComprehensivePlaceholderExpansion, .onRequest()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getserveruptime": ".getServerUptime()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L716 | neighbors=[ComprehensivePlaceholderExpansion, .onRequest()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_gettotalplayerswithcoins": ".getTotalPlayersWithCoins()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L700 | neighbors=[ComprehensivePlaceholderExpansion, .onRequest()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getversion": ".getVersion()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L61 | neighbors=[ComprehensivePlaceholderExpansion, .onRequest()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_invalidatevotepartycache": ".invalidateVotePartyCache()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L762 | neighbors=[ComprehensivePlaceholderExpansion, .triggerBackgroundVotePartyRefresh()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_onplaceholderrequest": ".onPlaceholderRequest()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L71 | neighbors=[ComprehensivePlaceholderExpansion, .onRequest()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_triggerbackgroundbalancerefresh": ".triggerBackgroundBalanceRefresh()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L573 | neighbors=[ComprehensivePlaceholderExpansion, .getPlayerBalance()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_triggerbackgroundglobalvotesrefresh": ".triggerBackgroundGlobalVotesRefresh()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L528 | neighbors=[ComprehensivePlaceholderExpansion, .getGlobalVotes()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_triggerbackgroundpackagesrefresh": ".triggerBackgroundPackagesRefresh()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L638 | neighbors=[ComprehensivePlaceholderExpansion, .getPlayerPackages()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_triggerbackgroundvotesrefresh": ".triggerBackgroundVotesRefresh()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L464 | neighbors=[ComprehensivePlaceholderExpansion, .getPlayerVotes()]
- "placeholders_legacyplaceholderexpansion_legacyplaceholderexpansion_onplaceholderrequest": ".onPlaceholderRequest()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/LegacyPlaceholderExpansion.java:L36 | neighbors=[LegacyPlaceholderExpansion, .onRequest()]
- "placeholders_legacyplaceholderexpansion_legacyplaceholderexpansion_onrequest": ".onRequest()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/LegacyPlaceholderExpansion.java:L41 | neighbors=[LegacyPlaceholderExpansion, .onPlaceholderRequest()]
- "placeholders_placeholdermanager_cacheddata": "CachedData" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L393 | neighbors=[PlaceholderManager.java, .CachedData()]
- "placeholders_placeholdermanager_placeholdermanager_getplayerbalance": ".getPlayerBalance()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L142 | neighbors=[PlaceholderManager, .replaceBMCPlaceholders()]
- "placeholders_placeholdermanager_placeholdermanager_replaceplaceholders": ".replacePlaceholders()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L38 | neighbors=[PlaceholderManager, .replaceBMCPlaceholders()]
- "playercachemanager": "PlayerCacheManager" | kind=code-symbol | neighbors=[BharatMCSocial.java, BharatMCSocial]
- "playerdatasavetask": "PlayerDataSaveTask" | kind=code-symbol | neighbors=[PlayerKits2.java, PlayerKits2]
- "playerkits2hook": "PlayerKits2Hook" | kind=code-symbol | neighbors=[BharatSync.java, BharatSync]
- "presentation_authpresentationmanager_authpresentationmanager_loadtilesfromfile": ".loadTilesFromFile()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/AuthPresentationManager.java:L127 | neighbors=[AuthPresentationManager, .loadAllImages()]
- "presentation_authpresentationmanager_authstate": "AuthState()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/AuthPresentationManager.java:L30 | neighbors=[AuthPresentationManager.java, AuthPresentationManager]
- "presentation_authpresentationmanager_getfilename": "getFilename()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/AuthPresentationManager.java:L33 | neighbors=[AuthPresentationManager.java, .loadAllImages()]
- "presentation_generateauthimages_generateauthimages_drawcommandbox": ".drawCommandBox()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/GenerateAuthImages.java:L295 | neighbors=[GenerateAuthImages, .createAuthImage()]
- "presentation_generateauthimages_generateauthimages_drawcompactkeybind": ".drawCompactKeybind()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/GenerateAuthImages.java:L267 | neighbors=[GenerateAuthImages, .createAuthImage()]
- "presentation_generateauthimages_generateauthimages_drawinfobadge": ".drawInfoBadge()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/GenerateAuthImages.java:L285 | neighbors=[GenerateAuthImages, .createAuthImage()]
- "presentation_generateauthimages_generateauthimages_main": ".main()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/GenerateAuthImages.java:L47 | neighbors=[GenerateAuthImages, .createAuthImage()]
- "presentation_generatediagnosticimage_generatediagnosticimage": "GenerateDiagnosticImage" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/GenerateDiagnosticImage.java:L8 | neighbors=[GenerateDiagnosticImage.java, .main()]
- "presentation_mappalette_mappalette": "MapPalette" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/MapPalette.java:L5 | neighbors=[MapPalette.java, .matchColor()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_createchunkbatchstart": ".createChunkBatchStart()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L600 | neighbors=[AbstractProtocolAdapter, .getChunkBatchStartPacketId()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_createemptychunk": ".createEmptyChunk()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L198 | neighbors=[AbstractProtocolAdapter, .writeVarInt()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_createplayerpositionandlook": ".createPlayerPositionAndLook()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L150 | neighbors=[AbstractProtocolAdapter, .writeVarInt()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_createserverdata": ".createServerData()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L1081 | neighbors=[AbstractProtocolAdapter, .getServerDataPacketId()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_createsetcenterchunk": ".createSetCenterChunk()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L190 | neighbors=[AbstractProtocolAdapter, .writeVarInt()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_createstartwaitingforlevelchunks": ".createStartWaitingForLevelChunks()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L573 | neighbors=[AbstractProtocolAdapter, .getChangeGameStatePacketId()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_fallbackjoingamepacketid": ".fallbackJoinGamePacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L92 | neighbors=[AbstractProtocolAdapter, .getJoinGamePacketId()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_getchangegamestatepacketid": ".getChangeGameStatePacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L555 | neighbors=[AbstractProtocolAdapter, .createStartWaitingForLevelChunks()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_getchunkbatchfinishedpacketid": ".getChunkBatchFinishedPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L592 | neighbors=[AbstractProtocolAdapter, .createChunkBatchFinished()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-060.json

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
