# Node Description Batch 106 of 206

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

- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_gettotalplayerswithcoins": ".getTotalPlayersWithCoins()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L700 | neighbors=[ComprehensivePlaceholderExpansion, .onRequest()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getversion": ".getVersion()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L61 | neighbors=[ComprehensivePlaceholderExpansion, .onRequest()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_invalidatevotepartycache": ".invalidateVotePartyCache()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L762 | neighbors=[ComprehensivePlaceholderExpansion, .triggerBackgroundVotePartyRefresh()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_onplaceholderrequest": ".onPlaceholderRequest()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L71 | neighbors=[ComprehensivePlaceholderExpansion, .onRequest()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_triggerbackgroundbalancerefresh": ".triggerBackgroundBalanceRefresh()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L573 | neighbors=[ComprehensivePlaceholderExpansion, .getPlayerBalance()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_triggerbackgroundglobalvotesrefresh": ".triggerBackgroundGlobalVotesRefresh()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L528 | neighbors=[ComprehensivePlaceholderExpansion, .getGlobalVotes()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_triggerbackgroundpackagesrefresh": ".triggerBackgroundPackagesRefresh()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L638 | neighbors=[ComprehensivePlaceholderExpansion, .getPlayerPackages()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_triggerbackgroundvotesrefresh": ".triggerBackgroundVotesRefresh()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L464 | neighbors=[ComprehensivePlaceholderExpansion, .getPlayerVotes()]
- "placeholders_legacyplaceholderexpansion_legacyplaceholderexpansion_onplaceholderrequest": ".onPlaceholderRequest()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/LegacyPlaceholderExpansion.java:L36 | neighbors=[LegacyPlaceholderExpansion, .onRequest()]
- "placeholders_legacyplaceholderexpansion_legacyplaceholderexpansion_onrequest": ".onRequest()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/LegacyPlaceholderExpansion.java:L41 | neighbors=[LegacyPlaceholderExpansion, .onPlaceholderRequest()]
- "placeholders_placeholdermanager_cacheddata": "CachedData" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L393 | neighbors=[PlaceholderManager.java, .CachedData()]
- "placeholders_placeholdermanager_placeholdermanager_getplayerbalance": ".getPlayerBalance()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L142 | neighbors=[PlaceholderManager, .replaceBMCPlaceholders()]
- "placeholders_placeholdermanager_placeholdermanager_replaceplaceholders": ".replacePlaceholders()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L38 | neighbors=[PlaceholderManager, .replaceBMCPlaceholders()]
- "player_playerlistener_playerlistener_onplayerjoin": ".onPlayerJoin()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PlayerListener.java:L83 | neighbors=[PlayerListener, .spawnFirework()]
- "player_playerlistener_playerlistener_spawnfirework": ".spawnFirework()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PlayerListener.java:L160 | neighbors=[PlayerListener, .onPlayerJoin()]
- "player_pvpmode_getslot": "getSlot()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PvPMode.java:L65 | neighbors=[PvPMode.java, .enablePvP()]
- "player_pvpmode_pvpmode_disablepvp": ".disablePvP()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PvPMode.java:L231 | neighbors=[PvPMode, .onTick()]
- "player_pvpmode_pvpmode_onjoin": ".onJoin()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PvPMode.java:L304 | neighbors=[PvPMode, .giveSwitcher()]
- "player_pvpmode_pvpmode_onleave": ".onLeave()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PvPMode.java:L387 | neighbors=[PvPMode, .removePlayer()]
- "player_pvpmode_pvpmode_onplayerdeath": ".onPlayerDeath()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PvPMode.java:L368 | neighbors=[PvPMode, .removePlayer()]
- "player_pvpmode_pvpmode_onrespawn": ".onRespawn()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PvPMode.java:L377 | neighbors=[PvPMode, .giveSwitcher()]
- "player_pvpmode_pvpmode_onworldchange": ".onWorldChange()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PvPMode.java:L382 | neighbors=[PvPMode, .removePlayer()]
- "playercachemanager": "PlayerCacheManager" | kind=code-symbol | neighbors=[BharatMCSocial.java, BharatMCSocial]
- "playerdatasavetask": "PlayerDataSaveTask" | kind=code-symbol | neighbors=[PlayerKits2.java, PlayerKits2]
- "presentation_authpresentationmanager_authpresentationmanager_loadtilesfromfile": ".loadTilesFromFile()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/AuthPresentationManager.java:L127 | neighbors=[AuthPresentationManager, .loadAllImages()]
- "presentation_authpresentationmanager_authstate": "AuthState()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/AuthPresentationManager.java:L30 | neighbors=[AuthPresentationManager.java, AuthPresentationManager]
- "presentation_authpresentationmanager_getfilename": "getFilename()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/AuthPresentationManager.java:L33 | neighbors=[AuthPresentationManager.java, .loadAllImages()]
- "presentation_generateauthimages_generateauthimages_drawcommandbox": ".drawCommandBox()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/GenerateAuthImages.java:L295 | neighbors=[GenerateAuthImages, .createAuthImage()]
- "presentation_generateauthimages_generateauthimages_drawcompactkeybind": ".drawCompactKeybind()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/GenerateAuthImages.java:L267 | neighbors=[GenerateAuthImages, .createAuthImage()]
- "presentation_generateauthimages_generateauthimages_drawinfobadge": ".drawInfoBadge()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/GenerateAuthImages.java:L285 | neighbors=[GenerateAuthImages, .createAuthImage()]
- "presentation_generateauthimages_generateauthimages_main": ".main()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/GenerateAuthImages.java:L47 | neighbors=[GenerateAuthImages, .createAuthImage()]
- "presentation_generatediagnosticimage_generatediagnosticimage": "GenerateDiagnosticImage" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/GenerateDiagnosticImage.java:L8 | neighbors=[GenerateDiagnosticImage.java, .main()]
- "presentation_mappalette_mappalette": "MapPalette" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/MapPalette.java:L5 | neighbors=[MapPalette.java, .matchColor()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_createchunkbatchstart": ".createChunkBatchStart()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L600 | neighbors=[AbstractProtocolAdapter, .getChunkBatchStartPacketId()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_createemptychunk": ".createEmptyChunk()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L198 | neighbors=[AbstractProtocolAdapter, .writeVarInt()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_createplayerpositionandlook": ".createPlayerPositionAndLook()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L150 | neighbors=[AbstractProtocolAdapter, .writeVarInt()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_createserverdata": ".createServerData()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L1081 | neighbors=[AbstractProtocolAdapter, .getServerDataPacketId()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_createsetcenterchunk": ".createSetCenterChunk()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L190 | neighbors=[AbstractProtocolAdapter, .writeVarInt()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_createstartwaitingforlevelchunks": ".createStartWaitingForLevelChunks()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L573 | neighbors=[AbstractProtocolAdapter, .getChangeGameStatePacketId()]
- "protocol_abstractprotocoladapter_abstractprotocoladapter_fallbackjoingamepacketid": ".fallbackJoinGamePacketId()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/AbstractProtocolAdapter.java:L92 | neighbors=[AbstractProtocolAdapter, .getJoinGamePacketId()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-105.json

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
