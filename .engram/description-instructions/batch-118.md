# Node Description Batch 119 of 206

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

- "arena_combatmanager_combatmanager_getactivematchcount": ".getActiveMatchCount()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatManager.java:L738 | neighbors=[CombatManager]
- "arena_combatmanager_combatmanager_getactivematches": ".getActiveMatches()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatManager.java:L742 | neighbors=[CombatManager]
- "arena_combatmanager_combatmanager_getsnapshot": ".getSnapshot()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatManager.java:L762 | neighbors=[CombatManager]
- "arena_combatmanager_combatmanager_interpolate": ".interpolate()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatManager.java:L751 | neighbors=[CombatManager]
- "arena_combatmanager_combatmanager_ondamage": ".onDamage()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatManager.java:L396 | neighbors=[CombatManager]
- "arena_combatmanager_combatmanager_onmove": ".onMove()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatManager.java:L385 | neighbors=[CombatManager]
- "arena_combatmanager_combatmanager_preparematch": ".prepareMatch()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatManager.java:L145 | neighbors=[CombatManager]
- "arena_combatmanager_combatmanager_removecage": ".removeCage()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatManager.java:L797 | neighbors=[CombatManager]
- "arena_combatmanager_combatmanager_spawncage": ".spawnCage()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatManager.java:L777 | neighbors=[CombatManager]
- "arena_combatmanager_duelmatch_duelmatch": ".DuelMatch()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatManager.java:L128 | neighbors=[DuelMatch]
- "arena_combatmanager_duelmatch_getarenaname": ".getArenaName()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatManager.java:L141 | neighbors=[DuelMatch]
- "arena_combatmanager_duelmatch_getmode": ".getMode()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatManager.java:L140 | neighbors=[DuelMatch]
- "arena_combatmanager_duelmatch_getstarttime": ".getStartTime()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatManager.java:L142 | neighbors=[DuelMatch]
- "arena_combattagmanager_combattagmanager_combattagmanager": ".CombatTagManager()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatTagManager.java:L17 | neighbors=[CombatTagManager]
- "arena_combattagmanager_combattagmanager_getremainingtime": ".getRemainingTime()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatTagManager.java:L38 | neighbors=[CombatTagManager]
- "arena_combattagmanager_combattagmanager_removetag": ".removeTag()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatTagManager.java:L44 | neighbors=[CombatTagManager]
- "arena_combattagmanager_combattagmanager_tag": ".tag()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatTagManager.java:L21 | neighbors=[CombatTagManager]
- "arena_mapmanager_arenatemplate_arenatemplate": ".ArenaTemplate()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/MapManager.java:L41 | neighbors=[ArenaTemplate]
- "arena_mapmanager_arenatemplate_isinsafezone": ".isInSafeZone()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/MapManager.java:L45 | neighbors=[ArenaTemplate]
- "arena_mapmanager_mapmanager_getrandomarena": ".getRandomArena()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/MapManager.java:L141 | neighbors=[MapManager]
- "arena_mapmanager_mapmanager_gettemplates": ".getTemplates()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/MapManager.java:L173 | neighbors=[MapManager]
- "arena_mapmanager_mapmanager_isworldloaded": ".isWorldLoaded()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/MapManager.java:L177 | neighbors=[MapManager]
- "arenatemplate": "ArenaTemplate" | kind=code-symbol | neighbors=[MapManager]
- "auditmanager": "AuditManager" | kind=code-symbol | neighbors=[BharatCore]
- "authpresentationmanager": "AuthPresentationManager" | kind=code-symbol | neighbors=[BharatLogin]
- "authstate": "AuthState" | kind=code-symbol | neighbors=[EmbeddedAuthSession]
- "bharat_core_fix": "fix.py" | kind=code-symbol | source=Plugins/Bharat-core/fix.py:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…]
- "bharatcore_bharatcore_bharatcore_getafkmanager": ".getAfkManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L744 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getafkzonemanager": ".getAfkZoneManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L764 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getauditmanager": ".getAuditManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L788 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getbungeechannellistener": ".getBungeeChannelListener()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L756 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getcachemanager": ".getCacheManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L716 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getchatcolormanager": ".getChatColorManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L660 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getcoinshopmanager": ".getCoinShopManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L796 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getcoinshopmessagelistener": ".getCoinShopMessageListener()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L800 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getcombatmanager": ".getCombatManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L76 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getcommandguardmanager": ".getCommandGuardManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L732 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getconfigmanager": ".getConfigManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L656 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getcustomcommandmanager": ".getCustomCommandManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L740 | neighbors=[BharatCore]
- "bharatcore_bharatcore_bharatcore_getdailyrewardmanager": ".getDailyRewardManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L668 | neighbors=[BharatCore]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-118.json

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
