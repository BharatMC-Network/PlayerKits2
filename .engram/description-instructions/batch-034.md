# Node Description Batch 35 of 118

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

- "crypto_ecdhkeymanager_ecdhkeymanager_loadkeypair": ".loadKeyPair()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/crypto/ECDHKeyManager.java:L345 | neighbors=[ECDHKeyManager, .getOrGenerateKeyPair(), .generateAndSaveKeyPair()]
- "database_databasemanager_databasemanager_addblacklist": ".addBlacklist()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1445 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_addipwhitelist": ".addIpWhitelist()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1248 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_addvpnwhitelist": ".addVpnWhitelist()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1342 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_cleanupbedrockduplicates": ".cleanupBedrockDuplicates()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L972 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_connect": ".connect()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L35 | neighbors=[DatabaseManager, .migrate(), .getConnection()]
- "database_databasemanager_databasemanager_dailymission": ".dailyMission()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L354 | neighbors=[DatabaseManager, .connection(), .saveDailyMission()]
- "database_databasemanager_databasemanager_databasemanager": ".DatabaseManager()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L31 | neighbors=[DatabaseManager, .initializeTables(), .setPassword()]
- "database_databasemanager_databasemanager_deletestaleusernamerows": ".deleteStaleUsernameRows()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L951 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_execute": ".execute()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L90 | neighbors=[DatabaseManager, .connection(), .migrate()]
- "database_databasemanager_databasemanager_findbounty": ".findBounty()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L102 | neighbors=[DatabaseManager, .connection(), .readBounty()]
- "database_databasemanager_databasemanager_getaccountsloggedfromipinlast12hours": ".getAccountsLoggedFromIpInLast12Hours()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1135 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_getaccounttype": ".getAccountType()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L896 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_getaccounttypebyuuid": ".getAccountTypeByUUID()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L925 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_getactiveconnections": ".getActiveConnections()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L121 | neighbors=[DatabaseManager, .checkPoolStarvation(), .getConnection()]
- "database_databasemanager_databasemanager_getactivecrackedplayersbyip": ".getActiveCrackedPlayersByIP()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1061 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_getactiveplayersbyip": ".getActivePlayersByIP()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1043 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_getallplayersbyip": ".getAllPlayersByIP()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1080 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_getaltnetworkbreakdown": ".getAltNetworkBreakdown()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1097 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_getawaitingthreads": ".getAwaitingThreads()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L135 | neighbors=[DatabaseManager, .checkPoolStarvation(), .getConnection()]
- "database_databasemanager_databasemanager_getmaximumpoolsize": ".getMaximumPoolSize()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L128 | neighbors=[DatabaseManager, .checkPoolStarvation(), .getConnection()]
- "database_databasemanager_databasemanager_getoriginalcaseusername": ".getOriginalCaseUsername()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L404 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_getpasswordhash": ".getPasswordHash()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L390 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_getpremiumuuid": ".getPremiumUUID()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L430 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_getprofiledata": ".getProfileData()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L864 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_getrecentconnectionsbyip": ".getRecentConnectionsByIP()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L631 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_getusernamebyuuid": ".getUsernameByUUID()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L341 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_getuuidbyusername": ".getUUIDByUsername()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L356 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_getwebaccountforinitialization": ".getWebAccountForInitialization()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L462 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_isblacklisted": ".isBlacklisted()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1469 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_isregistered": ".isRegistered()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L375 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_isvpnwhitelisted": ".isVpnWhitelisted()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1378 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_logconnection": ".logConnection()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L616 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_newestbounties": ".newestBounties()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L133 | neighbors=[DatabaseManager, .connection(), .readBounty()]
- "database_databasemanager_databasemanager_removeblacklist": ".removeBlacklist()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1458 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_removeipwhitelist": ".removeIpWhitelist()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1272 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_removevpnwhitelist": ".removeVpnWhitelist()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1363 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_savedailymission": ".saveDailyMission()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L371 | neighbors=[DatabaseManager, .dailyMission(), .connection()]
- "database_databasemanager_databasemanager_set2fasecret": ".set2FASecret()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L712 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_setaccounttype": ".setAccountType()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L884 | neighbors=[DatabaseManager, .err(), .getConnection()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-034.json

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
