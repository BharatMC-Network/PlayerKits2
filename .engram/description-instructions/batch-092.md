# Node Description Batch 93 of 118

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

- "model_playerdatakit_playerdatakit_isonetime": ".isOneTime()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerDataKit.java:L33 | neighbors=[PlayerDataKit]
- "model_playerdatakit_playerdatakit_playerdatakit": ".PlayerDataKit()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerDataKit.java:L10 | neighbors=[PlayerDataKit]
- "model_playerdatakit_playerdatakit_setbought": ".setBought()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerDataKit.java:L45 | neighbors=[PlayerDataKit]
- "model_playerdatakit_playerdatakit_setcooldown": ".setCooldown()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerDataKit.java:L29 | neighbors=[PlayerDataKit]
- "model_playerdatakit_playerdatakit_setname": ".setName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerDataKit.java:L21 | neighbors=[PlayerDataKit]
- "model_playerdatakit_playerdatakit_setonetime": ".setOneTime()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerDataKit.java:L37 | neighbors=[PlayerDataKit]
- "offlineplayerjob": "OfflinePlayerJob" | kind=code-symbol | neighbors=[CommandJobManager]
- "pinata_pinatamanager_pinatamanager_getconfigmanager": ".getConfigManager()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L89 | neighbors=[PinataManager]
- "pinata_pinatamanager_pinatamanager_onpinataforcespawn": ".onPinataForceSpawn()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L497 | neighbors=[PinataManager]
- "pinata_pinatamanager_pinatamanager_onplayerquit": ".onPlayerQuit()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L507 | neighbors=[PinataManager]
- "pinata_pinatamanager_pinatamanager_onquestscrolluse": ".onQuestScrollUse()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L455 | neighbors=[PinataManager]
- "pinataconfigmanager": "PinataConfigManager" | kind=code-symbol | neighbors=[PinataManager]
- "pinatamanager": "PinataManager" | kind=code-symbol | neighbors=[BharatSync]
- "placeholder_bountyexpansion_bountyexpansion_bountyexpansion": ".BountyExpansion()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/placeholder/BountyExpansion.java:L23 | neighbors=[BountyExpansion]
- "placeholder_bountyexpansion_bountyexpansion_getauthor": ".getAuthor()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/placeholder/BountyExpansion.java:L32 | neighbors=[BountyExpansion]
- "placeholder_bountyexpansion_bountyexpansion_getidentifier": ".getIdentifier()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/placeholder/BountyExpansion.java:L27 | neighbors=[BountyExpansion]
- "placeholder_bountyexpansion_bountyexpansion_getversion": ".getVersion()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/placeholder/BountyExpansion.java:L37 | neighbors=[BountyExpansion]
- "placeholder_bountyexpansion_bountyexpansion_persist": ".persist()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/placeholder/BountyExpansion.java:L42 | neighbors=[BountyExpansion]
- "placeholders_comprehensiveplaceholderexpansion_cacheddata_cacheddata": ".CachedData()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L1319 | neighbors=[CachedData]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_clearcache": ".clearCache()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L755 | neighbors=[ComprehensivePlaceholderExpansion]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_clearcacheforplayer": ".clearCacheForPlayer()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L746 | neighbors=[ComprehensivePlaceholderExpansion]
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

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-092.json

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
