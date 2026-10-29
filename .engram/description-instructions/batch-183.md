# Node Description Batch 184 of 206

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

- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_updatelatestdonor": ".updateLatestDonor()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L406 | neighbors=[ComprehensivePlaceholderExpansion]
- "placeholders_legacyplaceholderexpansion_legacyplaceholderexpansion_getauthor": ".getAuthor()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/LegacyPlaceholderExpansion.java:L21 | neighbors=[LegacyPlaceholderExpansion]
- "placeholders_legacyplaceholderexpansion_legacyplaceholderexpansion_getidentifier": ".getIdentifier()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/LegacyPlaceholderExpansion.java:L16 | neighbors=[LegacyPlaceholderExpansion]
- "placeholders_legacyplaceholderexpansion_legacyplaceholderexpansion_getversion": ".getVersion()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/LegacyPlaceholderExpansion.java:L26 | neighbors=[LegacyPlaceholderExpansion]
- "placeholders_legacyplaceholderexpansion_legacyplaceholderexpansion_legacyplaceholderexpansion": ".LegacyPlaceholderExpansion()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/LegacyPlaceholderExpansion.java:L11 | neighbors=[LegacyPlaceholderExpansion]
- "placeholders_legacyplaceholderexpansion_legacyplaceholderexpansion_persist": ".persist()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/LegacyPlaceholderExpansion.java:L31 | neighbors=[LegacyPlaceholderExpansion]
- "placeholders_placeholdermanager_cacheddata_cacheddata": ".CachedData()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L397 | neighbors=[CachedData]
- "placeholders_placeholdermanager_placeholdermanager_clearallcontextplaceholders": ".clearAllContextPlaceholders()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L386 | neighbors=[PlaceholderManager]
- "placeholders_placeholdermanager_placeholdermanager_clearcache": ".clearCache()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L365 | neighbors=[PlaceholderManager]
- "placeholders_placeholdermanager_placeholdermanager_clearcacheforplayer": ".clearCacheForPlayer()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L358 | neighbors=[PlaceholderManager]
- "placeholders_placeholdermanager_placeholdermanager_clearcontextplaceholder": ".clearContextPlaceholder()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L379 | neighbors=[PlaceholderManager]
- "placeholders_placeholdermanager_placeholdermanager_placeholdermanager": ".PlaceholderManager()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L30 | neighbors=[PlaceholderManager]
- "placeholders_placeholdermanager_placeholdermanager_setcontextplaceholder": ".setContextPlaceholder()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L372 | neighbors=[PlaceholderManager]
- "player_playerlistener_playerlistener_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PlayerListener.java:L78 | neighbors=[PlayerListener]
- "player_playerlistener_playerlistener_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PlayerListener.java:L51 | neighbors=[PlayerListener]
- "player_playerlistener_playerlistener_onplayerdeath": ".onPlayerDeath()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PlayerListener.java:L153 | neighbors=[PlayerListener]
- "player_playerlistener_playerlistener_onplayerquit": ".onPlayerQuit()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PlayerListener.java:L135 | neighbors=[PlayerListener]
- "player_playerlistener_playerlistener_onworldchange": ".onWorldChange()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PlayerListener.java:L146 | neighbors=[PlayerListener]
- "player_playerlistener_playerlistener_playerlistener": ".PlayerListener()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PlayerListener.java:L47 | neighbors=[PlayerListener]
- "player_playeroffhandswap_playeroffhandswap_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PlayerOffHandSwap.java:L21 | neighbors=[PlayerOffHandSwap]
- "player_playeroffhandswap_playeroffhandswap_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PlayerOffHandSwap.java:L17 | neighbors=[PlayerOffHandSwap]
- "player_playeroffhandswap_playeroffhandswap_oninventoryclick": ".onInventoryClick()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PlayerOffHandSwap.java:L32 | neighbors=[PlayerOffHandSwap]
- "player_playeroffhandswap_playeroffhandswap_onplayerswapitem": ".onPlayerSwapItem()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PlayerOffHandSwap.java:L25 | neighbors=[PlayerOffHandSwap]
- "player_playeroffhandswap_playeroffhandswap_playeroffhandswap": ".PlayerOffHandSwap()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PlayerOffHandSwap.java:L13 | neighbors=[PlayerOffHandSwap]
- "player_pvpmode_pvpitemtype": "PvPItemType()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PvPMode.java:L61 | neighbors=[PvPMode.java]
- "player_pvpmode_pvpmode_isplayerinpvpmode": ".isPlayerInPvPMode()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PvPMode.java:L392 | neighbors=[PvPMode]
- "player_pvpmode_pvpmode_onchangeitem": ".onChangeItem()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PvPMode.java:L323 | neighbors=[PvPMode]
- "player_pvpmode_pvpmode_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PvPMode.java:L423 | neighbors=[PvPMode]
- "player_pvpmode_pvpmode_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PvPMode.java:L74 | neighbors=[PvPMode]
- "player_pvpmode_pvpmode_onitemmove": ".onItemMove()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PvPMode.java:L355 | neighbors=[PvPMode]
- "player_pvpmode_pvpmode_pvpmode": ".PvPMode()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PvPMode.java:L70 | neighbors=[PvPMode]
- "player_pvpmode_pvpmode_removepvpitems": ".removePvPItems()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PvPMode.java:L282 | neighbors=[PvPMode]
- "playerlifecyclestate": "PlayerLifecycleState" | kind=code-symbol | neighbors=[EmbeddedAuthCoordinator]
- "playertrackinglistener": "PlayerTrackingListener" | kind=code-symbol | neighbors=[BharatLogin]
- "presentation_authpresentationmanager_authpresentationmanager_authpresentationmanager": ".AuthPresentationManager()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/AuthPresentationManager.java:L54 | neighbors=[AuthPresentationManager]
- "presentation_authpresentationmanager_authpresentationmanager_copydefaultresourceifmissing": ".copyDefaultResourceIfMissing()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/AuthPresentationManager.java:L66 | neighbors=[AuthPresentationManager]
- "presentation_authpresentationmanager_authpresentationmanager_createinstructions": ".createInstructions()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/AuthPresentationManager.java:L80 | neighbors=[AuthPresentationManager]
- "presentation_authpresentationmanager_authpresentationmanager_getdebugdelayms": ".getDebugDelayMs()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/AuthPresentationManager.java:L185 | neighbors=[AuthPresentationManager]
- "presentation_authpresentationmanager_authpresentationmanager_getdebugstage": ".getDebugStage()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/AuthPresentationManager.java:L181 | neighbors=[AuthPresentationManager]
- "presentation_authpresentationmanager_authpresentationmanager_getmaptiles": ".getMapTiles()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/AuthPresentationManager.java:L189 | neighbors=[AuthPresentationManager]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-183.json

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
