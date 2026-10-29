# Node Description Batch 139 of 206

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

- "dailyrewardmanager": "DailyRewardManager" | kind=code-symbol | neighbors=[BharatCore]
- "database_arenameta_arenameta_arenameta": ".ArenaMeta()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L23 | neighbors=[ArenaMeta]
- "database_arenameta_arenameta_getarenatype": ".getArenaType()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L42 | neighbors=[ArenaMeta]
- "database_arenameta_arenameta_getauthor": ".getAuthor()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L38 | neighbors=[ArenaMeta]
- "database_arenameta_arenameta_getcenter": ".getCenter()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L54 | neighbors=[ArenaMeta]
- "database_arenameta_arenameta_getcinematicpaths": ".getCinematicPaths()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L64 | neighbors=[ArenaMeta]
- "database_arenameta_arenameta_getcorner1": ".getCorner1()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L50 | neighbors=[ArenaMeta]
- "database_arenameta_arenameta_getcorner2": ".getCorner2()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L52 | neighbors=[ArenaMeta]
- "database_arenameta_arenameta_getdisplayname": ".getDisplayName()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L36 | neighbors=[ArenaMeta]
- "database_arenameta_arenameta_geticonmaterial": ".getIconMaterial()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L40 | neighbors=[ArenaMeta]
- "database_arenameta_arenameta_getmodes": ".getModes()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L44 | neighbors=[ArenaMeta]
- "database_arenameta_arenameta_getname": ".getName()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L35 | neighbors=[ArenaMeta]
- "database_arenameta_arenameta_getsafezonedepth": ".getSafezoneDepth()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L61 | neighbors=[ArenaMeta]
- "database_arenameta_arenameta_getsafezoneheight": ".getSafezoneHeight()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L59 | neighbors=[ArenaMeta]
- "database_arenameta_arenameta_getsafezoneradius": ".getSafezoneRadius()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L57 | neighbors=[ArenaMeta]
- "database_arenameta_arenameta_getspawn1": ".getSpawn1()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L46 | neighbors=[ArenaMeta]
- "database_arenameta_arenameta_getspawn2": ".getSpawn2()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L48 | neighbors=[ArenaMeta]
- "database_arenameta_arenameta_setarenatype": ".setArenaType()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L43 | neighbors=[ArenaMeta]
- "database_arenameta_arenameta_setauthor": ".setAuthor()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L39 | neighbors=[ArenaMeta]
- "database_arenameta_arenameta_setcenter": ".setCenter()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L55 | neighbors=[ArenaMeta]
- "database_arenameta_arenameta_setcinematicpaths": ".setCinematicPaths()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L65 | neighbors=[ArenaMeta]
- "database_arenameta_arenameta_setcorner1": ".setCorner1()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L51 | neighbors=[ArenaMeta]
- "database_arenameta_arenameta_setcorner2": ".setCorner2()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L53 | neighbors=[ArenaMeta]
- "database_arenameta_arenameta_setdisplayname": ".setDisplayName()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L37 | neighbors=[ArenaMeta]
- "database_arenameta_arenameta_seticonmaterial": ".setIconMaterial()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L41 | neighbors=[ArenaMeta]
- "database_arenameta_arenameta_setmodes": ".setModes()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L45 | neighbors=[ArenaMeta]
- "database_arenameta_arenameta_setsafezonedepth": ".setSafezoneDepth()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L62 | neighbors=[ArenaMeta]
- "database_arenameta_arenameta_setsafezoneheight": ".setSafezoneHeight()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L60 | neighbors=[ArenaMeta]
- "database_arenameta_arenameta_setsafezoneradius": ".setSafezoneRadius()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L58 | neighbors=[ArenaMeta]
- "database_arenameta_arenameta_setspawn1": ".setSpawn1()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L47 | neighbors=[ArenaMeta]
- "database_arenameta_arenameta_setspawn2": ".setSpawn2()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L49 | neighbors=[ArenaMeta]
- "database_databasemanager_databasemanager_close": ".close()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L324 | neighbors=[DatabaseManager]
- "database_databasemanager_databasemanager_disconnect": ".disconnect()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/DatabaseManager.java:L456 | neighbors=[DatabaseManager]
- "database_databasemanager_databasemanager_getuuidbyname": ".getUUIDByName()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/DatabaseManager.java:L615 | neighbors=[DatabaseManager]
- "database_databasemanager_databasemanager_setlogger": ".setLogger()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L30 | neighbors=[DatabaseManager]
- "database_hikariconnection_hikariconnection_disable": ".disable()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/database/HikariConnection.java:L52 | neighbors=[HikariConnection]
- "database_hikariconnection_hikariconnection_gethikari": ".getHikari()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/database/HikariConnection.java:L48 | neighbors=[HikariConnection]
- "database_hikariconnection_hikariconnection_hikariconnection": ".HikariConnection()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/database/HikariConnection.java:L11 | neighbors=[HikariConnection]
- "database_mysqlconnection_mysqlconnection_createplayer": ".createPlayer()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/database/MySQLConnection.java:L127 | neighbors=[MySQLConnection]
- "database_mysqlconnection_mysqlconnection_getplayer": ".getPlayer()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/database/MySQLConnection.java:L74 | neighbors=[MySQLConnection]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-138.json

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
