# Node Description Batch 56 of 206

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

- "configs_mainconfigmanager_mainconfigmanager_checkupdate": ".checkUpdate()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/MainConfigManager.java:L65 | neighbors=[MainConfigManager, .getConfig(), .MainConfigManager()]
- "configs_mainconfigmanager_mainconfigmanager_configure": ".configure()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/MainConfigManager.java:L38 | neighbors=[MainConfigManager, .getConfig(), .reloadConfig()]
- "configs_mainconfigmanager_mainconfigmanager_getconfig": ".getConfig()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/MainConfigManager.java:L61 | neighbors=[MainConfigManager, .checkUpdate(), .configure()]
- "configs_messagesconfigmanager_messagesconfigmanager_configure": ".configure()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/MessagesConfigManager.java:L25 | neighbors=[MessagesConfigManager, .getConfig(), .reloadConfig()]
- "configs_messagesconfigmanager_messagesconfigmanager_getconfig": ".getConfig()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/MessagesConfigManager.java:L54 | neighbors=[MessagesConfigManager, .checkUpdate(), .configure()]
- "configs_playersconfigmanager_playersconfigmanager_saveconfig": ".saveConfig()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/PlayersConfigManager.java:L74 | neighbors=[PlayersConfigManager, .resetKitForAllPlayers(), .saveConfigs()]
- "cooldown_cooldownmanager": "CooldownManager.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/cooldown/CooldownManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, CooldownManager, Table]
- "cooldown_cooldownmanager_cooldownmanager_calculateremainder": ".calculateRemainder()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/cooldown/CooldownManager.java:L61 | neighbors=[CooldownManager, .getCooldown(), .setCooldown()]
- "cooldown_cooldownmanager_cooldownmanager_getcooldown": ".getCooldown()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/cooldown/CooldownManager.java:L22 | neighbors=[CooldownManager, .calculateRemainder(), .tryCooldown()]
- "cooldown_cooldownmanager_cooldownmanager_setcooldown": ".setCooldown()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/cooldown/CooldownManager.java:L34 | neighbors=[CooldownManager, .calculateRemainder(), .tryCooldown()]
- "cooldown_cooldownmanager_cooldownmanager_trycooldown": ".tryCooldown()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/cooldown/CooldownManager.java:L46 | neighbors=[CooldownManager, .getCooldown(), .setCooldown()]
- "core_servicelocator_servicelocator_getservice": ".getService()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/core/ServiceLocator.java:L53 | neighbors=[ServiceLocator, .initializeServices(), .shutdownServices()]
- "core_servicelocator_servicelocator_shutdownservices": ".shutdownServices()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/core/ServiceLocator.java:L115 | neighbors=[ServiceLocator, .getService(), .hasService()]
- "crypto_ecdhkeymanager_ecdhkeymanager_decrypt": ".decrypt()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/crypto/ECDHKeyManager.java:L163 | neighbors=[ECDHKeyManager, .deriveAesKey(), .getOrGenerateKeyPair()]
- "crypto_ecdhkeymanager_ecdhkeymanager_deriveaeskey": ".deriveAesKey()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/crypto/ECDHKeyManager.java:L292 | neighbors=[ECDHKeyManager, .decrypt(), .encrypt()]
- "crypto_ecdhkeymanager_ecdhkeymanager_encrypt": ".encrypt()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/crypto/ECDHKeyManager.java:L112 | neighbors=[ECDHKeyManager, .deriveAesKey(), .getOrGenerateKeyPair()]
- "crypto_ecdhkeymanager_ecdhkeymanager_generateandsavekeypair": ".generateAndSaveKeyPair()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/crypto/ECDHKeyManager.java:L250 | neighbors=[ECDHKeyManager, .getOrGenerateKeyPair(), .loadKeyPair()]
- "crypto_ecdhkeymanager_ecdhkeymanager_loadkeypair": ".loadKeyPair()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/crypto/ECDHKeyManager.java:L267 | neighbors=[ECDHKeyManager, .getOrGenerateKeyPair(), .generateAndSaveKeyPair()]
- "database_arenameta": "ArenaMeta.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/ArenaMeta.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, ArenaMeta, Location]
- "database_databasemanager_databasemanager_addblacklist": ".addBlacklist()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1423 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_addipwhitelist": ".addIpWhitelist()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1226 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_addvpnwhitelist": ".addVpnWhitelist()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1320 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_cleanupbedrockduplicates": ".cleanupBedrockDuplicates()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L950 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_connect": ".connect()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L35 | neighbors=[DatabaseManager, .getConnection(), .migrate()]
- "database_databasemanager_databasemanager_dailymission": ".dailyMission()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L354 | neighbors=[DatabaseManager, .connection(), .saveDailyMission()]
- "database_databasemanager_databasemanager_databasemanager": ".DatabaseManager()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L62 | neighbors=[DatabaseManager, .initializeTables(), .setPassword()]
- "database_databasemanager_databasemanager_deletestaleusernamerows": ".deleteStaleUsernameRows()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L929 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_deserializeloc": ".deserializeLoc()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/database/DatabaseManager.java:L322 | neighbors=[DatabaseManager, .loadAllArenas(), .loadArena()]
- "database_databasemanager_databasemanager_execute": ".execute()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L90 | neighbors=[DatabaseManager, .connection(), .migrate()]
- "database_databasemanager_databasemanager_findbounty": ".findBounty()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L102 | neighbors=[DatabaseManager, .connection(), .readBounty()]
- "database_databasemanager_databasemanager_getaccountsloggedfromipinlast12hours": ".getAccountsLoggedFromIpInLast12Hours()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1113 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_getaccounttype": ".getAccountType()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L874 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_getaccounttypebyuuid": ".getAccountTypeByUUID()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L903 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_getactiveconnections": ".getActiveConnections()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L121 | neighbors=[DatabaseManager, .checkPoolStarvation(), .getConnection()]
- "database_databasemanager_databasemanager_getactivecrackedplayersbyip": ".getActiveCrackedPlayersByIP()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1039 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_getactiveplayersbyip": ".getActivePlayersByIP()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1021 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_getallplayersbyip": ".getAllPlayersByIP()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1058 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_getaltnetworkbreakdown": ".getAltNetworkBreakdown()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1075 | neighbors=[DatabaseManager, .err(), .getConnection()]
- "database_databasemanager_databasemanager_getawaitingthreads": ".getAwaitingThreads()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L135 | neighbors=[DatabaseManager, .checkPoolStarvation(), .getConnection()]
- "database_databasemanager_databasemanager_getmaximumpoolsize": ".getMaximumPoolSize()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L128 | neighbors=[DatabaseManager, .checkPoolStarvation(), .getConnection()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-055.json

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
