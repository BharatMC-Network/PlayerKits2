# Node Description Batch 50 of 118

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

- "core_servicelocator_servicelocator_hasservice": ".hasService()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/core/ServiceLocator.java:L65 | neighbors=[ServiceLocator, .shutdownServices()]
- "core_servicelocator_servicelocator_registerservice": ".registerService()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/core/ServiceLocator.java:L45 | neighbors=[ServiceLocator, .initializeServices()]
- "crypto_ecdhkeymanager_ecdhkeymanager_getpublickeybase64": ".getPublicKeyBase64()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/crypto/ECDHKeyManager.java:L86 | neighbors=[ECDHKeyManager, .getOrGenerateKeyPair()]
- "crypto_ecdhkeymanager_encryptedmessage": "EncryptedMessage" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/crypto/ECDHKeyManager.java:L380 | neighbors=[ECDHKeyManager.java, .EncryptedMessage()]
- "database_databasemanager_databasemanager_activecontract": ".activeContract()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L330 | neighbors=[DatabaseManager, .connection()]
- "database_databasemanager_databasemanager_addcontribution": ".addContribution()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L162 | neighbors=[DatabaseManager, .connection()]
- "database_databasemanager_databasemanager_completecontract": ".completeContract()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L346 | neighbors=[DatabaseManager, .connection()]
- "database_databasemanager_databasemanager_countclaims": ".countClaims()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L219 | neighbors=[DatabaseManager, .connection()]
- "database_databasemanager_databasemanager_countrecentkillerclaims": ".countRecentKillerClaims()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L232 | neighbors=[DatabaseManager, .connection()]
- "database_databasemanager_databasemanager_deletebounty": ".deleteBounty()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L176 | neighbors=[DatabaseManager, .connection()]
- "database_databasemanager_databasemanager_findstats": ".findStats()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L244 | neighbors=[DatabaseManager, .connection()]
- "database_databasemanager_databasemanager_getrole": ".getRole()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1200 | neighbors=[DatabaseManager, .getConnection()]
- "database_databasemanager_databasemanager_has2fa": ".has2FA()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L724 | neighbors=[DatabaseManager, .get2FASecret()]
- "database_databasemanager_databasemanager_haswebaccount": ".hasWebAccount()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1234 | neighbors=[DatabaseManager, .getWebPasswordHash()]
- "database_databasemanager_databasemanager_idcolumn": ".idColumn()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L98 | neighbors=[DatabaseManager, .migrate()]
- "database_databasemanager_databasemanager_isdatabaseoffline": ".isDatabaseOffline()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L104 | neighbors=[DatabaseManager, .getConnection()]
- "database_databasemanager_databasemanager_recentclaims": ".recentClaims()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L198 | neighbors=[DatabaseManager, .connection()]
- "database_databasemanager_databasemanager_resetplayer": ".resetPlayer()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L304 | neighbors=[DatabaseManager, .connection()]
- "database_databasemanager_databasemanager_savebounty": ".saveBounty()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L151 | neighbors=[DatabaseManager, .connection()]
- "database_databasemanager_databasemanager_saveclaim": ".saveClaim()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L184 | neighbors=[DatabaseManager, .connection()]
- "database_databasemanager_databasemanager_savecontract": ".saveContract()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L316 | neighbors=[DatabaseManager, .connection()]
- "database_databasemanager_databasemanager_savestats": ".saveStats()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L264 | neighbors=[DatabaseManager, .connection()]
- "database_databasemanager_databasemanager_topstats": ".topStats()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L280 | neighbors=[DatabaseManager, .connection()]
- "database_redisconnectionpool": "RedisConnectionPool.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisConnectionPool.java:L1 | neighbors=[f95cf5d feat(social): shared redis conn…, RedisConnectionPool]
- "database_redisconnectionpool_redisconnectionpool_getnumactive": ".getNumActive()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisConnectionPool.java:L107 | neighbors=[RedisConnectionPool, .borrowObject()]
- "database_redisconnectionpool_redisconnectionpool_returnobject": ".returnObject()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisConnectionPool.java:L96 | neighbors=[RedisConnectionPool, .close()]
- "database_redismanager_parse": "parse()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L406 | neighbors=[RedisManager.java, .getOwner()]
- "database_redismanager_redismanager_canswitchmode": ".canSwitchMode()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L729 | neighbors=[RedisManager, .withCommands()]
- "database_redismanager_redismanager_clear2fapending": ".clear2FAPending()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L570 | neighbors=[RedisManager, .execute()]
- "database_redismanager_redismanager_clearallsessions": ".clearAllSessions()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L579 | neighbors=[RedisManager, .execute()]
- "database_redismanager_redismanager_cleargraceperiod": ".clearGracePeriod()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L683 | neighbors=[RedisManager, .delWithFallback()]
- "database_redismanager_redismanager_close": ".close()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L777 | neighbors=[RedisManager, .isClosed()]
- "database_redismanager_redismanager_deletesession": ".deleteSession()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L396 | neighbors=[RedisManager, .delWithFallback()]
- "database_redismanager_redismanager_getgraceperiodserver": ".getGracePeriodServer()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L675 | neighbors=[RedisManager, .getWithFallback()]
- "database_redismanager_redismanager_getplayerserver": ".getPlayerServer()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L633 | neighbors=[RedisManager, .getWithFallback()]
- "database_redismanager_redismanager_getsessionip": ".getSessionIp()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L391 | neighbors=[RedisManager, .getSessionData()]
- "database_redismanager_redismanager_incrementloginattempts": ".incrementLoginAttempts()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L696 | neighbors=[RedisManager, .withCommands()]
- "database_redismanager_redismanager_isipblocked": ".isIPBlocked()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L714 | neighbors=[RedisManager, .withCommands()]
- "database_redismanager_redismanager_istotpcodeused": ".isTotpCodeUsed()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L768 | neighbors=[RedisManager, .getWithFallback()]
- "database_redismanager_redismanager_marktotpcodeused": ".markTotpCodeUsed()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L756 | neighbors=[RedisManager, .setWithFallback()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-049.json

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
