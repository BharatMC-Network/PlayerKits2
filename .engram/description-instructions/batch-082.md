# Node Description Batch 83 of 206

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

- "database_databasemanager_databasemanager_countrecentkillerclaims": ".countRecentKillerClaims()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L232 | neighbors=[DatabaseManager, .connection()]
- "database_databasemanager_databasemanager_createtables": ".createTables()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/DatabaseManager.java:L78 | neighbors=[DatabaseManager, .getConnection()]
- "database_databasemanager_databasemanager_deletebounty": ".deleteBounty()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L176 | neighbors=[DatabaseManager, .connection()]
- "database_databasemanager_databasemanager_findstats": ".findStats()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L244 | neighbors=[DatabaseManager, .connection()]
- "database_databasemanager_databasemanager_getarenatype": ".getArenaType()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/DatabaseManager.java:L443 | neighbors=[DatabaseManager, .getConnection()]
- "database_databasemanager_databasemanager_getcoins": ".getCoins()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/DatabaseManager.java:L634 | neighbors=[DatabaseManager, .getConnection()]
- "database_databasemanager_databasemanager_getmatchhistory": ".getMatchHistory()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/DatabaseManager.java:L583 | neighbors=[DatabaseManager, .getConnection()]
- "database_databasemanager_databasemanager_getrole": ".getRole()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1178 | neighbors=[DatabaseManager, .getConnection()]
- "database_databasemanager_databasemanager_gettopplayers": ".getTopPlayers()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/DatabaseManager.java:L235 | neighbors=[DatabaseManager, .getTopStats()]
- "database_databasemanager_databasemanager_has2fa": ".has2FA()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L702 | neighbors=[DatabaseManager, .get2FASecret()]
- "database_databasemanager_databasemanager_haswebaccount": ".hasWebAccount()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1212 | neighbors=[DatabaseManager, .getWebPasswordHash()]
- "database_databasemanager_databasemanager_idcolumn": ".idColumn()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L98 | neighbors=[DatabaseManager, .migrate()]
- "database_databasemanager_databasemanager_isdatabaseoffline": ".isDatabaseOffline()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L104 | neighbors=[DatabaseManager, .getConnection()]
- "database_databasemanager_databasemanager_loadgloballocations": ".loadGlobalLocations()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/DatabaseManager.java:L434 | neighbors=[DatabaseManager, .loadGlobalLocation()]
- "database_databasemanager_databasemanager_loadserverkit": ".loadServerKit()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/DatabaseManager.java:L350 | neighbors=[DatabaseManager, .getConnection()]
- "database_databasemanager_databasemanager_recentclaims": ".recentClaims()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L198 | neighbors=[DatabaseManager, .connection()]
- "database_databasemanager_databasemanager_resetplayer": ".resetPlayer()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L304 | neighbors=[DatabaseManager, .connection()]
- "database_databasemanager_databasemanager_saveanticheatlog": ".saveAnticheatLog()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/DatabaseManager.java:L534 | neighbors=[DatabaseManager, .getConnection()]
- "database_databasemanager_databasemanager_savebounty": ".saveBounty()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L151 | neighbors=[DatabaseManager, .connection()]
- "database_databasemanager_databasemanager_saveclaim": ".saveClaim()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L184 | neighbors=[DatabaseManager, .connection()]
- "database_databasemanager_databasemanager_savecontract": ".saveContract()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L316 | neighbors=[DatabaseManager, .connection()]
- "database_databasemanager_databasemanager_savegloballocation": ".saveGlobalLocation()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/DatabaseManager.java:L404 | neighbors=[DatabaseManager, .getConnection()]
- "database_databasemanager_databasemanager_savematchhistory": ".saveMatchHistory()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/DatabaseManager.java:L476 | neighbors=[DatabaseManager, .getConnection()]
- "database_databasemanager_databasemanager_saveserverkit": ".saveServerKit()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/DatabaseManager.java:L334 | neighbors=[DatabaseManager, .getConnection()]
- "database_databasemanager_databasemanager_savestats": ".saveStats()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L264 | neighbors=[DatabaseManager, .connection()]
- "database_databasemanager_databasemanager_serializeloc": ".serializeLoc()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/DatabaseManager.java:L399 | neighbors=[DatabaseManager, .saveArenaMeta()]
- "database_databasemanager_databasemanager_topstats": ".topStats()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L280 | neighbors=[DatabaseManager, .connection()]
- "database_databasemanager_databasemanager_updatearenacorner": ".updateArenaCorner()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/DatabaseManager.java:L508 | neighbors=[DatabaseManager, .getConnection()]
- "database_databasemanager_databasemanager_updatearenameta": ".updateArenaMeta()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/DatabaseManager.java:L462 | neighbors=[DatabaseManager, .getConnection()]
- "database_databasemanager_databasemanager_updatearenasafezone": ".updateArenaSafezone()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/DatabaseManager.java:L309 | neighbors=[DatabaseManager, .getConnection()]
- "database_databasemanager_databasemanager_updatearenaspawn": ".updateArenaSpawn()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/DatabaseManager.java:L521 | neighbors=[DatabaseManager, .getConnection()]
- "database_databasemanager_databasemanager_updatearenatype": ".updateArenaType()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/DatabaseManager.java:L496 | neighbors=[DatabaseManager, .getConnection()]
- "database_redismanager_parse": "parse()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L375 | neighbors=[RedisManager.java, .getOwner()]
- "database_redismanager_redismanager_canswitchmode": ".canSwitchMode()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L698 | neighbors=[RedisManager, .withCommands()]
- "database_redismanager_redismanager_clear2fapending": ".clear2FAPending()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L539 | neighbors=[RedisManager, .execute()]
- "database_redismanager_redismanager_clearallsessions": ".clearAllSessions()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L548 | neighbors=[RedisManager, .execute()]
- "database_redismanager_redismanager_cleargraceperiod": ".clearGracePeriod()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L652 | neighbors=[RedisManager, .delWithFallback()]
- "database_redismanager_redismanager_close": ".close()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L746 | neighbors=[RedisManager, .isClosed()]
- "database_redismanager_redismanager_deletesession": ".deleteSession()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L365 | neighbors=[RedisManager, .delWithFallback()]
- "database_redismanager_redismanager_getgraceperiodserver": ".getGracePeriodServer()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L644 | neighbors=[RedisManager, .getWithFallback()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-082.json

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
