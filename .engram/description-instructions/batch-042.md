# Node Description Batch 43 of 206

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

- "comprehensiveplaceholderexpansion": "ComprehensivePlaceholderExpansion" | kind=code-symbol | neighbors=[DonationManager.java, LegacyPlaceholderExpansion, BharatSync.java, BharatSync]
- "config_configmanager_configmanager_checkconfigversion": ".checkConfigVersion()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L266 | neighbors=[ConfigManager, .compareVersions(), .migrateConfig(), .loadConfig()]
- "config_configmanager_configmanager_loadfiles": ".loadFiles()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/ConfigManager.java:L20 | neighbors=[ConfigManager, .getFile(), .migrateConfigs(), .registerFile()]
- "config_pluginconfig_pluginconfig_getint": ".getInt()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/config/PluginConfig.java:L89 | neighbors=[PluginConfig, .animationSize(), .confirmSize(), .mainSize()]
- "config_pluginconfig_pluginconfig_normalizeinventorysize": ".normalizeInventorySize()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/config/PluginConfig.java:L125 | neighbors=[PluginConfig, .animationSize(), .confirmSize(), .mainSize()]
- "config_serverdetector_serverdetector_logserverinfo": ".logServerInfo()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ServerDetector.java:L142 | neighbors=[ServerDetector, .initialize(), .getAvailableServerNames(), .getDetectedServerName()]
- "config_socialconfig": "SocialConfig.java" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L1 | neighbors=[57f7de0 Phase 2A: BharatMCSocial - Lett…, e77f6ba Permanent backup of BharatMC V5…, SocialConfig, Logger]
- "config_socialconfig_socialconfig_load": ".load()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L54 | neighbors=[SocialConfig, .loadDefaults(), .overrideCredentials(), .parseValues()]
- "config_version_version_compareto": ".compareTo()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/Version.java:L59 | neighbors=[Version, .isNewerThan(), .isOlderThan(), .isSameAs()]
- "configs_datafolderconfigmanager": "DataFolderConfigManager.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/DataFolderConfigManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, CommonConfig, DataFolderConfigManager, PlayerKits2]
- "configs_messagesconfigmanager_messagesconfigmanager_checkupdate": ".checkUpdate()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/MessagesConfigManager.java:L58 | neighbors=[MessagesConfigManager, .getConfig(), .saveConfig(), .MessagesConfigManager()]
- "cooldowntype": "CooldownType" | kind=code-symbol | neighbors=[CooldownManager, Module.java, Launchpad.java, WorldProtect.java]
- "core_servicelocator_servicelocator_initializeservices": ".initializeServices()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/core/ServiceLocator.java:L72 | neighbors=[ServiceLocator, .getInstance(), .getService(), .registerService()]
- "crypto_ecdhkeymanager": "ECDHKeyManager.java" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/crypto/ECDHKeyManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, ECDHKeyManager, EncryptedMessage, Logger]
- "database_databasemanager_databasemanager_get2fasecret": ".get2FASecret()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L676 | neighbors=[DatabaseManager, .err(), .getConnection(), .has2FA()]
- "database_databasemanager_databasemanager_getaccounthistory": ".getAccountHistory()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1127 | neighbors=[DatabaseManager, .err(), .getConnection(), .getSafeTimestamp()]
- "database_databasemanager_databasemanager_getallipwhitelisted": ".getAllIpWhitelisted()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1291 | neighbors=[DatabaseManager, .err(), .getConnection(), .getSafeTimestamp()]
- "database_databasemanager_databasemanager_getallvpnwhitelisted": ".getAllVpnWhitelisted()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1399 | neighbors=[DatabaseManager, .err(), .getConnection(), .getSafeTimestamp()]
- "database_databasemanager_databasemanager_getiphistory": ".getIpHistory()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1149 | neighbors=[DatabaseManager, .err(), .getConnection(), .getSafeTimestamp()]
- "database_databasemanager_databasemanager_getipwhitelistinfo": ".getIpWhitelistInfo()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1266 | neighbors=[DatabaseManager, .err(), .getConnection(), .getSafeTimestamp()]
- "database_databasemanager_databasemanager_getprofile": ".getProfile()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L985 | neighbors=[DatabaseManager, .err(), .getConnection(), .getSafeTimestamp()]
- "database_databasemanager_databasemanager_getvpnwhitelistinfo": ".getVpnWhitelistInfo()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1374 | neighbors=[DatabaseManager, .err(), .getConnection(), .getSafeTimestamp()]
- "database_databasemanager_databasemanager_getwebpasswordhash": ".getWebPasswordHash()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1198 | neighbors=[DatabaseManager, .err(), .getConnection(), .hasWebAccount()]
- "database_databasemanager_databasemanager_initializetables": ".initializeTables()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L223 | neighbors=[DatabaseManager, .DatabaseManager(), .err(), .getConnection()]
- "database_databasemanager_databasemanager_initializewebaccountpassword": ".initializeWebAccountPassword()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L472 | neighbors=[DatabaseManager, .err(), .getConnection(), .logHistoricalIp()]
- "database_databasemanager_databasemanager_migrate": ".migrate()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L71 | neighbors=[DatabaseManager, .connect(), .execute(), .idColumn()]
- "database_databasemanager_databasemanager_purge": ".purge()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L732 | neighbors=[DatabaseManager, .err(), .getConnection(), .wipeSocialData()]
- "database_databasemanager_databasemanager_readbounty": ".readBounty()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L383 | neighbors=[DatabaseManager, .findBounty(), .newestBounties(), .topBounties()]
- "database_databasemanager_databasemanager_register": ".register()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L511 | neighbors=[DatabaseManager, .err(), .getConnection(), .logHistoricalIp()]
- "database_databasemanager_databasemanager_setpassword": ".setPassword()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L791 | neighbors=[DatabaseManager, .DatabaseManager(), .err(), .getConnection()]
- "database_databasemanager_databasemanager_updatelogin": ".updateLogin()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L627 | neighbors=[DatabaseManager, .err(), .getConnection(), .logHistoricalIp()]
- "database_databasemanager_databasemanager_wipesocialdata": ".wipeSocialData()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L744 | neighbors=[DatabaseManager, .purge(), .err(), .getConnection()]
- "database_hikariconnection": "HikariConnection.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/database/HikariConnection.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, HikariConnection, FileConfiguration, HikariDataSource]
- "database_redismanager_redismanager_claimownership": ".claimOwnership()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L413 | neighbors=[RedisManager, .isClosed(), .withCommands(), serialize()]
- "database_redismanager_redismanager_delwithfallback": ".delWithFallback()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L217 | neighbors=[RedisManager, .clearGracePeriod(), .deleteSession(), .isClosed()]
- "database_redismanager_redismanager_getowner": ".getOwner()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L448 | neighbors=[RedisManager, parse(), .isClosed(), .withCommands()]
- "database_redismanager_redismanager_getsessiondata": ".getSessionData()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L326 | neighbors=[RedisManager, .withCommands(), .getSessionIp(), .validateSession()]
- "database_redismanager_redismanager_setwithfallback": ".setWithFallback()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L203 | neighbors=[RedisManager, .markTotpCodeUsed(), .saveGracePeriod(), .isClosed()]
- "databaserepository": "DatabaseRepository" | kind=code-symbol | neighbors=[BMCCoinFlip.java, BMCCoinFlip, CoinFlipManager.java, CoinFlipManager]
- "debuglogger": "DebugLogger" | kind=code-symbol | neighbors=[BharatSync.java, BharatSync, BharatSyncVelocity.java, BharatSyncVelocity]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-042.json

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
