# Node Description Batch 75 of 119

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

- "crypto_ecdhkeymanager_ecdhkeymanager_cacheremotepublickey": ".cacheRemotePublicKey()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/crypto/ECDHKeyManager.java:L95 | neighbors=[ECDHKeyManager]
- "crypto_ecdhkeymanager_ecdhkeymanager_checkrotations": ".checkRotations()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/crypto/ECDHKeyManager.java:L289 | neighbors=[ECDHKeyManager]
- "crypto_ecdhkeymanager_ecdhkeymanager_ecdhkeymanager": ".ECDHKeyManager()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/crypto/ECDHKeyManager.java:L46 | neighbors=[ECDHKeyManager]
- "crypto_ecdhkeymanager_ecdhkeymanager_encryptchannel": ".encryptChannel()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/crypto/ECDHKeyManager.java:L116 | neighbors=[ECDHKeyManager]
- "crypto_ecdhkeymanager_ecdhkeymanager_evictfromcache": ".evictFromCache()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/crypto/ECDHKeyManager.java:L321 | neighbors=[ECDHKeyManager]
- "crypto_ecdhkeymanager_encryptedmessage_encryptedmessage": ".EncryptedMessage()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/crypto/ECDHKeyManager.java:L385 | neighbors=[EncryptedMessage]
- "customchart": "CustomChart" | kind=code-symbol | neighbors=[MetricsBase]
- "database_databasemanager_databasemanager_close": ".close()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L61 | neighbors=[DatabaseManager]
- "database_databasemanager_databasemanager_isavailable": ".isAvailable()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L327 | neighbors=[DatabaseManager]
- "database_databasemanager_databasemanager_setlogger": ".setLogger()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L30 | neighbors=[DatabaseManager]
- "database_hikariconnection_hikariconnection_disable": ".disable()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/database/HikariConnection.java:L52 | neighbors=[HikariConnection]
- "database_hikariconnection_hikariconnection_gethikari": ".getHikari()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/database/HikariConnection.java:L48 | neighbors=[HikariConnection]
- "database_hikariconnection_hikariconnection_hikariconnection": ".HikariConnection()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/database/HikariConnection.java:L11 | neighbors=[HikariConnection]
- "database_mysqlconnection_mysqlconnection_createplayer": ".createPlayer()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/database/MySQLConnection.java:L127 | neighbors=[MySQLConnection]
- "database_mysqlconnection_mysqlconnection_getplayer": ".getPlayer()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/database/MySQLConnection.java:L74 | neighbors=[MySQLConnection]
- "database_mysqlconnection_mysqlconnection_mysqlconnection": ".MySQLConnection()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/database/MySQLConnection.java:L24 | neighbors=[MySQLConnection]
- "database_mysqlconnection_mysqlconnection_resetkit": ".resetKit()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/database/MySQLConnection.java:L209 | neighbors=[MySQLConnection]
- "database_mysqlconnection_mysqlconnection_updatekit": ".updateKit()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/database/MySQLConnection.java:L172 | neighbors=[MySQLConnection]
- "database_mysqlconnection_mysqlconnection_updateplayername": ".updatePlayerName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/database/MySQLConnection.java:L153 | neighbors=[MySQLConnection]
- "database_redisconnectionpool_redisconnectionpool_getmaxtotal": ".getMaxTotal()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisConnectionPool.java:L111 | neighbors=[RedisConnectionPool]
- "database_redisconnectionpool_redisconnectionpool_isclosed": ".isClosed()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisConnectionPool.java:L115 | neighbors=[RedisConnectionPool]
- "database_redisconnectionpool_redisconnectionpool_redisconnectionpool": ".RedisConnectionPool()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisConnectionPool.java:L26 | neighbors=[RedisConnectionPool]
- "database_redismanager_redismanager_getsessionexpiryseconds": ".getSessionExpirySeconds()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L293 | neighbors=[RedisManager]
- "database_redismanager_redismanager_redismanager": ".RedisManager()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L48 | neighbors=[RedisManager]
- "database_redismanager_redismanager_setsessionexpiryseconds": ".setSessionExpirySeconds()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L289 | neighbors=[RedisManager]
- "deluxehubplugin": "DeluxeHubPlugin" | kind=code-symbol | neighbors=[ConfigManager.java]
- "dependencies_metrics_advancedbarchart_advancedbarchart": ".AdvancedBarChart()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L549 | neighbors=[AdvancedBarChart]
- "dependencies_metrics_advancedpie_advancedpie": ".AdvancedPie()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L659 | neighbors=[AdvancedPie]
- "dependencies_metrics_customchart_customchart": ".CustomChart()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L439 | neighbors=[CustomChart]
- "dependencies_metrics_customchart_getchartdata": ".getChartData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L466 | neighbors=[CustomChart]
- "dependencies_metrics_drilldownpie_drilldownpie": ".DrilldownPie()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L505 | neighbors=[DrilldownPie]
- "dependencies_metrics_jsonobject_jsonobject": ".JsonObject()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L910 | neighbors=[JsonObject]
- "dependencies_metrics_jsonobjectbuilder_jsonobjectbuilder": ".JsonObjectBuilder()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L727 | neighbors=[JsonObjectBuilder]
- "dependencies_metrics_metrics_addcustomchart": ".addCustomChart()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L153 | neighbors=[Metrics]
- "dependencies_metrics_metrics_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L144 | neighbors=[Metrics]
- "dependencies_metrics_metricsbase_addcustomchart": ".addCustomChart()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L299 | neighbors=[MetricsBase]
- "dependencies_metrics_metricsbase_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L303 | neighbors=[MetricsBase]
- "dependencies_metrics_multilinechart_multilinechart": ".MultiLineChart()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L619 | neighbors=[MultiLineChart]
- "dependencies_metrics_simplebarchart_simplebarchart": ".SimpleBarChart()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L589 | neighbors=[SimpleBarChart]
- "dependencies_metrics_simplepie_simplepie": ".SimplePie()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L699 | neighbors=[SimplePie]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-074.json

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
