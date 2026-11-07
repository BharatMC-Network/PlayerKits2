# Node Description Batch 49 of 118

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

- "config_serverdetector_serverdetector_detectcurrentserver": ".detectCurrentServer()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ServerDetector.java:L96 | neighbors=[ServerDetector, .initialize()]
- "config_serverdetector_serverdetector_getavailableservernames": ".getAvailableServerNames()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ServerDetector.java:L121 | neighbors=[ServerDetector, .logServerInfo()]
- "config_serverdetector_serverdetector_getdetectedservername": ".getDetectedServerName()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ServerDetector.java:L114 | neighbors=[ServerDetector, .logServerInfo()]
- "config_serverdetector_serverdetector_loadservermappingsfromconfig": ".loadServerMappingsFromConfig()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ServerDetector.java:L50 | neighbors=[ServerDetector, .initialize()]
- "config_serverdetector_serverdetector_reload": ".reload()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ServerDetector.java:L153 | neighbors=[ServerDetector, .initialize()]
- "config_socialconfig_socialconfig_loaddefaults": ".loadDefaults()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L160 | neighbors=[SocialConfig, .load()]
- "config_socialconfig_socialconfig_overridecredentials": ".overrideCredentials()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L141 | neighbors=[SocialConfig, .load()]
- "config_socialconfig_socialconfig_parsevalues": ".parseValues()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L87 | neighbors=[SocialConfig, .load()]
- "configs_datafolderconfigmanager_datafolderconfigmanager_createfiles": ".createFiles()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/DataFolderConfigManager.java:L68 | neighbors=[DataFolderConfigManager, .createFolder()]
- "configs_datafolderconfigmanager_datafolderconfigmanager_loadconfigs": ".loadConfigs()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/DataFolderConfigManager.java:L70 | neighbors=[DataFolderConfigManager, .configure()]
- "configs_inventoryconfigmanager_inventoryconfigmanager_reloadconfig": ".reloadConfig()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/InventoryConfigManager.java:L149 | neighbors=[InventoryConfigManager, .configure()]
- "configs_kitsconfigmanager_kitsconfigmanager_getactions": ".getActions()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/KitsConfigManager.java:L202 | neighbors=[KitsConfigManager, .getKitFromConfig()]
- "configs_kitsconfigmanager_kitsconfigmanager_loadconfigs": ".loadConfigs()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/KitsConfigManager.java:L28 | neighbors=[KitsConfigManager, .getKitFromConfig()]
- "configs_kitsconfigmanager_kitsconfigmanager_saveactions": ".saveActions()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/KitsConfigManager.java:L116 | neighbors=[KitsConfigManager, .saveConfig()]
- "configs_kitsconfigmanager_kitsconfigmanager_saveconfig": ".saveConfig()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/KitsConfigManager.java:L49 | neighbors=[KitsConfigManager, .saveActions()]
- "configs_mainconfigmanager_mainconfigmanager_mainconfigmanager": ".MainConfigManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/MainConfigManager.java:L31 | neighbors=[MainConfigManager, .checkUpdate()]
- "configs_mainconfigmanager_mainconfigmanager_reloadconfig": ".reloadConfig()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/MainConfigManager.java:L53 | neighbors=[MainConfigManager, .configure()]
- "configs_messagesconfigmanager_messagesconfigmanager_messagesconfigmanager": ".MessagesConfigManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/MessagesConfigManager.java:L18 | neighbors=[MessagesConfigManager, .checkUpdate()]
- "configs_messagesconfigmanager_messagesconfigmanager_reloadconfig": ".reloadConfig()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/MessagesConfigManager.java:L46 | neighbors=[MessagesConfigManager, .configure()]
- "configs_messagesconfigmanager_messagesconfigmanager_saveconfig": ".saveConfig()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/MessagesConfigManager.java:L42 | neighbors=[MessagesConfigManager, .checkUpdate()]
- "configs_playersconfigmanager_playersconfigmanager_resetkitforallplayers": ".resetKitForAllPlayers()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/PlayersConfigManager.java:L107 | neighbors=[PlayersConfigManager, .saveConfig()]
- "configs_playersconfigmanager_playersconfigmanager_saveconfigs": ".saveConfigs()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/PlayersConfigManager.java:L92 | neighbors=[PlayersConfigManager, .saveConfig()]
- "configsmanager": "ConfigsManager" | kind=code-symbol | neighbors=[PlayerKits2.java, PlayerKits2]
- "connectioncontext": "ConnectionContext" | kind=code-symbol | neighbors=[EmbeddedAuthCoordinator.java, BharatLogin]
- "connectionpoolmanager": "ConnectionPoolManager" | kind=code-symbol | neighbors=[ServiceLocator.java, ApiClient]
- "contract_contractservice_contractservice_start": ".start()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/contract/ContractService.java:L26 | neighbors=[ContractService, .stop()]
- "contract_contractservice_contractservice_stop": ".stop()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/contract/ContractService.java:L34 | neighbors=[ContractService, .start()]
- "contractservice": "ContractService" | kind=code-symbol | neighbors=[BmcBountyPlugin.java, BmcBountyPlugin]
- "cooldowns": "Cooldowns" | kind=code-symbol | neighbors=[BountyCommand.java, BountyCommand]
- "core_servicelocator_servicelocator_getinstance": ".getInstance()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/core/ServiceLocator.java:L35 | neighbors=[ServiceLocator, .initializeServices()]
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

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-048.json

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
