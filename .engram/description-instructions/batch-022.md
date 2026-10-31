# Node Description Batch 23 of 115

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

- "core_servicelocator_servicelocator_initializeservices": ".initializeServices()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/core/ServiceLocator.java:L72 | neighbors=[ServiceLocator, .getInstance(), .getService(), .registerService()]
- "database_databasemanager_databasemanager_get2fasecret": ".get2FASecret()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L698 | neighbors=[DatabaseManager, .err(), .getConnection(), .has2FA()]
- "database_databasemanager_databasemanager_getaccounthistory": ".getAccountHistory()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1149 | neighbors=[DatabaseManager, .err(), .getConnection(), .getSafeTimestamp()]
- "database_databasemanager_databasemanager_getallipwhitelisted": ".getAllIpWhitelisted()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1313 | neighbors=[DatabaseManager, .err(), .getConnection(), .getSafeTimestamp()]
- "database_databasemanager_databasemanager_getallvpnwhitelisted": ".getAllVpnWhitelisted()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1421 | neighbors=[DatabaseManager, .err(), .getConnection(), .getSafeTimestamp()]
- "database_databasemanager_databasemanager_getiphistory": ".getIpHistory()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1171 | neighbors=[DatabaseManager, .err(), .getConnection(), .getSafeTimestamp()]
- "database_databasemanager_databasemanager_getipwhitelistinfo": ".getIpWhitelistInfo()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1288 | neighbors=[DatabaseManager, .err(), .getConnection(), .getSafeTimestamp()]
- "database_databasemanager_databasemanager_getprofile": ".getProfile()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1007 | neighbors=[DatabaseManager, .err(), .getConnection(), .getSafeTimestamp()]
- "database_databasemanager_databasemanager_getvpnwhitelistinfo": ".getVpnWhitelistInfo()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1396 | neighbors=[DatabaseManager, .err(), .getConnection(), .getSafeTimestamp()]
- "database_databasemanager_databasemanager_getwebpasswordhash": ".getWebPasswordHash()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1220 | neighbors=[DatabaseManager, .err(), .getConnection(), .hasWebAccount()]
- "database_databasemanager_databasemanager_initializetables": ".initializeTables()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L226 | neighbors=[DatabaseManager, .DatabaseManager(), .err(), .getConnection()]
- "database_databasemanager_databasemanager_initializewebaccountpassword": ".initializeWebAccountPassword()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L494 | neighbors=[DatabaseManager, .err(), .getConnection(), .logHistoricalIp()]
- "database_databasemanager_databasemanager_migrate": ".migrate()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L71 | neighbors=[DatabaseManager, .connect(), .execute(), .idColumn()]
- "database_databasemanager_databasemanager_purge": ".purge()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L754 | neighbors=[DatabaseManager, .err(), .getConnection(), .wipeSocialData()]
- "database_databasemanager_databasemanager_readbounty": ".readBounty()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L383 | neighbors=[DatabaseManager, .findBounty(), .newestBounties(), .topBounties()]
- "database_databasemanager_databasemanager_register": ".register()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L533 | neighbors=[DatabaseManager, .err(), .getConnection(), .logHistoricalIp()]
- "database_databasemanager_databasemanager_setpassword": ".setPassword()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L813 | neighbors=[DatabaseManager, .DatabaseManager(), .err(), .getConnection()]
- "database_databasemanager_databasemanager_updatelogin": ".updateLogin()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L649 | neighbors=[DatabaseManager, .err(), .getConnection(), .logHistoricalIp()]
- "database_databasemanager_databasemanager_wipesocialdata": ".wipeSocialData()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L766 | neighbors=[DatabaseManager, .purge(), .err(), .getConnection()]
- "database_redismanager_redismanager_claimownership": ".claimOwnership()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L444 | neighbors=[RedisManager, .isClosed(), .withCommands(), serialize()]
- "database_redismanager_redismanager_delwithfallback": ".delWithFallback()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L234 | neighbors=[RedisManager, .clearGracePeriod(), .deleteSession(), .isClosed()]
- "database_redismanager_redismanager_getowner": ".getOwner()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L479 | neighbors=[RedisManager, parse(), .isClosed(), .withCommands()]
- "database_redismanager_redismanager_getsessiondata": ".getSessionData()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L357 | neighbors=[RedisManager, .withCommands(), .getSessionIp(), .validateSession()]
- "database_redismanager_redismanager_setwithfallback": ".setWithFallback()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L213 | neighbors=[RedisManager, .markTotpCodeUsed(), .saveGracePeriod(), .isClosed()]
- "debuglogger": "DebugLogger" | kind=code-symbol | neighbors=[BharatSync.java, BharatSync, BharatSyncVelocity.java, BharatSyncVelocity]
- "decimalformat": "DecimalFormat" | kind=code-symbol | neighbors=[PluginConfig.java, PluginConfig, Text.java, Text]
- "dependencies_metrics_advancedbarchart": "AdvancedBarChart" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L539 | neighbors=[Metrics.java, .AdvancedBarChart(), .getChartData(), CustomChart]
- "dependencies_metrics_advancedpie": "AdvancedPie" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L649 | neighbors=[Metrics.java, .AdvancedPie(), .getChartData(), CustomChart]
- "dependencies_metrics_customchart_getrequestjsonobject": ".getRequestJsonObject()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L446 | neighbors=[CustomChart, .appendField(), .build(), .submitData()]
- "dependencies_metrics_drilldownpie": "DrilldownPie" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L495 | neighbors=[Metrics.java, CustomChart, .DrilldownPie(), .getChartData()]
- "dependencies_metrics_jsonobjectbuilder_appendfieldunescaped": ".appendFieldUnescaped()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L843 | neighbors=[JsonObjectBuilder, .appendField(), .escape(), .appendNull()]
- "dependencies_metrics_jsonobjectbuilder_escape": ".escape()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L880 | neighbors=[JsonObjectBuilder, .appendField(), .appendFieldUnescaped(), .toString()]
- "dependencies_metrics_metricsbase_senddata": ".sendData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L365 | neighbors=[MetricsBase, .toString(), .compress(), .submitData()]
- "dependencies_metrics_multilinechart": "MultiLineChart" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L609 | neighbors=[Metrics.java, CustomChart, .getChartData(), .MultiLineChart()]
- "dependencies_metrics_simplebarchart": "SimpleBarChart" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L579 | neighbors=[Metrics.java, CustomChart, .getChartData(), .SimpleBarChart()]
- "dependencies_metrics_simplepie": "SimplePie" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L689 | neighbors=[Metrics.java, CustomChart, .getChartData(), .SimplePie()]
- "dependencies_metrics_singlelinechart": "SingleLineChart" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L469 | neighbors=[Metrics.java, CustomChart, .getChartData(), .SingleLineChart()]
- "economyhook": "EconomyHook" | kind=code-symbol | neighbors=[CoinFlipPlugin.java, CoinFlipPlugin, CoinFlipManager.java, CoinFlipManager]
- "edit_inventoryeditactionseditmanager_inventoryeditactionseditmanager_clickeditaction": ".clickEditAction()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsEditManager.java:L144 | neighbors=[InventoryEditActionsEditManager, .getActionSlot(), .getType(), .clickInventory()]
- "edit_inventoryeditactionsmanager_inventoryeditactionsmanager_clickinventory": ".clickInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsManager.java:L133 | neighbors=[InventoryEditActionsManager, .clickAddAction(), .openInventory(), .removeAction()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-022.json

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
