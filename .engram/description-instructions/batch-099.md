# Node Description Batch 100 of 206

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

- "manager_teammanager_teammanager_cleanupcooldowns": ".cleanupCooldowns()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L53 | neighbors=[TeamManager, .TeamManager()]
- "manager_teammanager_teammanager_clearallyrequest": ".clearAllyRequest()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L598 | neighbors=[TeamManager, .acceptAlly()]
- "manager_teammanager_teammanager_createteam": ".createTeam()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L398 | neighbors=[TeamManager, .saveAllTeams()]
- "manager_teammanager_teammanager_deleteallyrelationship": ".deleteAllyRelationship()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L664 | neighbors=[TeamManager, .removeAlly()]
- "manager_teammanager_teammanager_disbandteam": ".disbandTeam()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L409 | neighbors=[TeamManager, .removeAlly()]
- "manager_teammanager_teammanager_getteam": ".getTeam()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L465 | neighbors=[TeamManager, .areAllied()]
- "manager_teammanager_teammanager_gettopteams": ".getTopTeams()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L500 | neighbors=[TeamManager, .calculateTeamScore()]
- "manager_teammanager_teammanager_loadallallies": ".loadAllAllies()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L677 | neighbors=[TeamManager, .TeamManager()]
- "manager_teammanager_teammanager_loadalllogs": ".loadAllLogs()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L832 | neighbors=[TeamManager, .TeamManager()]
- "manager_teammanager_teammanager_loadcooldowns": ".loadCooldowns()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L853 | neighbors=[TeamManager, .TeamManager()]
- "manager_teammanager_teammanager_removemember": ".removeMember()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L526 | neighbors=[TeamManager, .checkGracePeriods()]
- "manager_teammanager_teammanager_saveallteamssync": ".saveAllTeamsSync()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L200 | neighbors=[TeamManager, .saveSnapshotInternal()]
- "manager_teammanager_teammanager_saveallyrelationship": ".saveAllyRelationship()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L638 | neighbors=[TeamManager, .acceptAlly()]
- "manager_teammanager_teammanager_savecooldowns": ".saveCooldowns()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L868 | neighbors=[TeamManager, .TeamManager()]
- "manager_teammanager_teammanager_savehomes": ".saveHomes()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L374 | neighbors=[TeamManager, .saveSnapshotInternal()]
- "manager_teammanager_teammanager_savelogs": ".saveLogs()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L334 | neighbors=[TeamManager, .saveSnapshotInternal()]
- "manager_teammanager_teammanager_savemembers": ".saveMembers()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L306 | neighbors=[TeamManager, .saveSnapshotInternal()]
- "manager_teammanager_teammanager_saveteam": ".saveTeam()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L290 | neighbors=[TeamManager, .saveSnapshotSync()]
- "manager_teammanager_teammanager_savewarps": ".saveWarps()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L352 | neighbors=[TeamManager, .saveSnapshotInternal()]
- "manager_teleportmanager_teleportmanager_applyprotection": ".applyProtection()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeleportManager.java:L149 | neighbors=[TeleportManager, .performTeleport()]
- "manager_teleportmanager_teleportmanager_handlequit": ".handleQuit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeleportManager.java:L26 | neighbors=[TeleportManager, .cancelWarmup()]
- "manager_teleportmanager_teleportmanager_issafe": ".isSafe()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeleportManager.java:L180 | neighbors=[TeleportManager, .findSafeLocation()]
- "manager_teleportmanager_teleportmanager_setlastlocation": ".setLastLocation()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeleportManager.java:L32 | neighbors=[TeleportManager, .performTeleport()]
- "manager_thememanager_thememanager_reload": ".reload()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ThemeManager.java:L19 | neighbors=[ThemeManager, .loadTheme()]
- "manager_thememanager_thememanager_thememanager": ".ThemeManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ThemeManager.java:L14 | neighbors=[ThemeManager, .loadTheme()]
- "manager_tpamanager_tpamanager_handlequit": ".handleQuit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TpaManager.java:L31 | neighbors=[TpaManager, .removeOutgoingRequests()]
- "manager_tpamanager_tpamanager_removeoutgoingrequests": ".removeOutgoingRequests()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TpaManager.java:L59 | neighbors=[TpaManager, .handleQuit()]
- "manager_warpsmanager_warpsmanager_deletewarp": ".deleteWarp()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WarpsManager.java:L133 | neighbors=[WarpsManager, .save()]
- "manager_warpsmanager_warpsmanager_load": ".load()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WarpsManager.java:L65 | neighbors=[WarpsManager, .WarpsManager()]
- "manager_warpsmanager_warpsmanager_savesync": ".saveSync()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WarpsManager.java:L158 | neighbors=[WarpsManager, .save()]
- "manager_warpsmanager_warpsmanager_setwarp": ".setWarp()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WarpsManager.java:L119 | neighbors=[WarpsManager, .save()]
- "manager_warpsmanager_warpsmanager_warpsmanager": ".WarpsManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WarpsManager.java:L31 | neighbors=[WarpsManager, .load()]
- "manager_warrantmanager_warrantmanager_inittable": ".initTable()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/WarrantManager.java:L23 | neighbors=[WarrantManager, .WarrantManager()]
- "manager_warrantmanager_warrantmanager_warrantmanager": ".WarrantManager()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/WarrantManager.java:L18 | neighbors=[WarrantManager, .initTable()]
- "manager_worldmanager_worldmanager_deleteworld": ".deleteWorld()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WorldManager.java:L247 | neighbors=[WorldManager, .removeWorld()]
- "manager_worldmanager_worldmanager_getimportableworlds": ".getImportableWorlds()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WorldManager.java:L279 | neighbors=[WorldManager, .getManagedWorlds()]
- "manager_worldmanager_worldmanager_getunloadedmanagedworlds": ".getUnloadedManagedWorlds()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WorldManager.java:L298 | neighbors=[WorldManager, .getManagedWorlds()]
- "manager_worldmanager_worldmanager_ismanaged": ".isManaged()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WorldManager.java:L312 | neighbors=[WorldManager, .getManagedWorlds()]
- "manager_worldmanager_worldmanager_savesync": ".saveSync()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WorldManager.java:L87 | neighbors=[WorldManager, .save()]
- "manager_worldmanager_worldmanager_unloadworld": ".unloadWorld()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WorldManager.java:L197 | neighbors=[WorldManager, .removeWorld()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-099.json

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
