# Node Description Batch 206 of 206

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

- "world_lobbyspawn_lobbyspawn_lobbyspawn": ".LobbySpawn()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/LobbySpawn.java:L21 | neighbors=[LobbySpawn]
- "world_lobbyspawn_lobbyspawn_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/LobbySpawn.java:L34 | neighbors=[LobbySpawn]
- "world_lobbyspawn_lobbyspawn_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/LobbySpawn.java:L25 | neighbors=[LobbySpawn]
- "world_lobbyspawn_lobbyspawn_onplayerjoin": ".onPlayerJoin()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/LobbySpawn.java:L47 | neighbors=[LobbySpawn]
- "world_lobbyspawn_lobbyspawn_setlocation": ".setLocation()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/LobbySpawn.java:L43 | neighbors=[LobbySpawn]
- "world_parkour_parkour_isinparkour": ".isInParkour()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/Parkour.java:L223 | neighbors=[Parkour]
- "world_parkour_parkour_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/Parkour.java:L64 | neighbors=[Parkour]
- "world_parkour_parkour_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/Parkour.java:L47 | neighbors=[Parkour]
- "world_parkour_parkour_onmove": ".onMove()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/Parkour.java:L138 | neighbors=[Parkour]
- "world_parkour_parkour_onquit": ".onQuit()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/Parkour.java:L218 | neighbors=[Parkour]
- "world_parkour_parkour_ontick": ".onTick()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/Parkour.java:L117 | neighbors=[Parkour]
- "world_parkour_parkour_parkour": ".Parkour()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/Parkour.java:L43 | neighbors=[Parkour]
- "world_parkour_parkour_setparkourspawn": ".setParkourSpawn()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/Parkour.java:L77 | neighbors=[Parkour]
- "world_parkour_parkour_teleporttolobby": ".teleportToLobby()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/Parkour.java:L83 | neighbors=[Parkour]
- "world_parkour_parkour_teleporttostart": ".teleportToStart()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/Parkour.java:L98 | neighbors=[Parkour]
- "world_worldprotect_worldprotect_onblockburn": ".onBlockBurn()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/WorldProtect.java:L247 | neighbors=[WorldProtect]
- "world_worldprotect_worldprotect_oncreaturespawn": ".onCreatureSpawn()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/WorldProtect.java:L337 | neighbors=[WorldProtect]
- "world_worldprotect_worldprotect_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/WorldProtect.java:L129 | neighbors=[WorldProtect]
- "world_worldprotect_worldprotect_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/WorldProtect.java:L107 | neighbors=[WorldProtect]
- "world_worldprotect_worldprotect_onentitydamage": ".onEntityDamage()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/WorldProtect.java:L384 | neighbors=[WorldProtect]
- "world_worldprotect_worldprotect_onentitydestroy": ".onEntityDestroy()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/WorldProtect.java:L491 | neighbors=[WorldProtect]
- "world_worldprotect_worldprotect_onfoodchange": ".onFoodChange()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/WorldProtect.java:L280 | neighbors=[WorldProtect]
- "world_worldprotect_worldprotect_onitemspawn": ".onItemSpawn()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/WorldProtect.java:L306 | neighbors=[WorldProtect]
- "world_worldprotect_worldprotect_onleafdecay": ".onLeafDecay()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/WorldProtect.java:L328 | neighbors=[WorldProtect]
- "world_worldprotect_worldprotect_onplayerdeath": ".onPlayerDeath()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/WorldProtect.java:L360 | neighbors=[WorldProtect]
- "world_worldprotect_worldprotect_onprojectilehit": ".onProjectileHit()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/WorldProtect.java:L372 | neighbors=[WorldProtect]
- "world_worldprotect_worldprotect_onweatherchange": ".onWeatherChange()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/WorldProtect.java:L348 | neighbors=[WorldProtect]
- "world_worldprotect_worldprotect_worldprotect": ".WorldProtect()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/world/WorldProtect.java:L103 | neighbors=[WorldProtect]
- "worldguardhook": "WorldGuardHook" | kind=code-symbol | neighbors=[BharatCore]
- "constructor": "Constructor" | kind=code-symbol

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-205.json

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
