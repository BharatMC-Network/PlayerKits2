# Node Description Batch 57 of 206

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

- "database_databasemanager_databasemanager_getoriginalcaseusername": ".getOriginalCaseUsername()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L382 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_getpasswordhash": ".getPasswordHash()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L368 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_getpremiumuuid": ".getPremiumUUID()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L408 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_getprofiledata": ".getProfileData()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L842 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_getrecentconnectionsbyip": ".getRecentConnectionsByIP()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L609 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_gettopstats": ".getTopStats()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/DatabaseManager.java:L239 | neighbors=[DatabaseManager, .getTopPlayers(), .getConnection()]
- "database_databasemanager_databasemanager_getuuidbyusername": ".getUUIDByUsername()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L334 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_getwebaccountforinitialization": ".getWebAccountForInitialization()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L440 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_isblacklisted": ".isBlacklisted()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1447 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_isregistered": ".isRegistered()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L353 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_isvpnwhitelisted": ".isVpnWhitelisted()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1356 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_loadallarenas": ".loadAllArenas()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/DatabaseManager.java:L281 | neighbors=[DatabaseManager, .deserializeLoc(), .getConnection()]
- "database_databasemanager_databasemanager_loadarena": ".loadArena()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/DatabaseManager.java:L544 | neighbors=[DatabaseManager, .deserializeLoc(), .getConnection()]
- "database_databasemanager_databasemanager_loadgloballocation": ".loadGlobalLocation()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/DatabaseManager.java:L419 | neighbors=[DatabaseManager, .getConnection(), .loadGlobalLocations()]
- "database_databasemanager_databasemanager_logconnection": ".logConnection()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L594 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_newestbounties": ".newestBounties()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L133 | neighbors=[DatabaseManager, .connection(), .readBounty()]
- "database_databasemanager_databasemanager_removeblacklist": ".removeBlacklist()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1436 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_removeipwhitelist": ".removeIpWhitelist()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1250 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_removevpnwhitelist": ".removeVpnWhitelist()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1341 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_savearenameta": ".saveArenaMeta()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/DatabaseManager.java:L379 | neighbors=[DatabaseManager, .getConnection(), .serializeLoc()]
- "database_databasemanager_databasemanager_savedailymission": ".saveDailyMission()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L371 | neighbors=[DatabaseManager, .dailyMission(), .connection()]
- "database_databasemanager_databasemanager_set2fasecret": ".set2FASecret()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L690 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_setaccounttype": ".setAccountType()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L862 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_setemail": ".setEmail()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L816 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_topbounties": ".topBounties()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L115 | neighbors=[DatabaseManager, .connection(), .readBounty()]
- "database_databasemanager_databasemanager_unregister": ".unregister()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L710 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_unregisterbyusername": ".unregisterByUsername()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L721 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_updatepremiumuuid": ".updatePremiumUUID()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L396 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_updateprofiledata": ".updateProfileData()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L830 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_mysqlconnection_mysqlconnection_createtables": ".createTables()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/database/MySQLConnection.java:L49 | neighbors=[MySQLConnection, .getConnection(), .setupMySql()]
- "database_mysqlconnection_mysqlconnection_getconnection": ".getConnection()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/database/MySQLConnection.java:L40 | neighbors=[MySQLConnection, .createTables(), .setupMySql()]
- "database_mysqlconnection_mysqlconnection_setupmysql": ".setupMySql()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/database/MySQLConnection.java:L28 | neighbors=[MySQLConnection, .createTables(), .getConnection()]
- "database_redismanager_redismanager_deletesessionifowner": ".deleteSessionIfOwner()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L482 | neighbors=[RedisManager, .isClosed(), .withCommands()]
- "database_redismanager_redismanager_refreshownerheartbeat": ".refreshOwnerHeartbeat()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L513 | neighbors=[RedisManager, .isClosed(), .withCommands()]
- "database_redismanager_redismanager_refreshsessionexpiry": ".refreshSessionExpiry()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L267 | neighbors=[RedisManager, .execute(), .isClosed()]
- "database_redismanager_redismanager_releaseownership": ".releaseOwnership()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L458 | neighbors=[RedisManager, .isClosed(), .withCommands()]
- "database_redismanager_redismanager_removeplayerserver": ".removePlayerServer()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L610 | neighbors=[RedisManager, .execute(), .isClosed()]
- "database_redismanager_redismanager_setplayerserver": ".setPlayerServer()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L571 | neighbors=[RedisManager, .execute(), .isClosed()]
- "dependencies_metrics_advancedbarchart_getchartdata": ".getChartData()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L554 | neighbors=[AdvancedBarChart, .appendField(), .build()]
- "dependencies_metrics_advancedpie_getchartdata": ".getChartData()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L664 | neighbors=[AdvancedPie, .appendField(), .build()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-056.json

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
