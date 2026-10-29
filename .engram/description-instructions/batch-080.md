# Node Description Batch 81 of 206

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

- "config_configmanager_configmanager_resolveenvironmentvariables": ".resolveEnvironmentVariables()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L468 | neighbors=[ConfigManager, .loadConfig()]
- "config_configmanager_configmanager_saveresource": ".saveResource()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/ConfigManager.java:L33 | neighbors=[ConfigManager, .load()]
- "config_configmanager_configmanager_toyamlvaluestring": ".toYamlValueString()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L1083 | neighbors=[ConfigManager, .autoMerge()]
- "config_configmigrator_configmigrator_addmissingentries": ".addMissingEntries()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/ConfigMigrator.java:L154 | neighbors=[ConfigMigrator, .migrateConfig()]
- "config_configmigrator_configmigrator_getfilenamefortype": ".getFileNameForType()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/ConfigMigrator.java:L202 | neighbors=[ConfigMigrator, .migrateConfig()]
- "config_configmigrator_configmigrator_registerexcludedpaths": ".registerExcludedPaths()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/ConfigMigrator.java:L41 | neighbors=[ConfigMigrator, .ConfigMigrator()]
- "config_configmigrator_configmigrator_registermigrations": ".registerMigrations()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/ConfigMigrator.java:L59 | neighbors=[ConfigMigrator, .ConfigMigrator()]
- "config_configmigrator_migrationfunction": "MigrationFunction" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/ConfigMigrator.java:L248 | neighbors=[ConfigMigrator.java, .migrate()]
- "config_configmigrator_migrationfunction_migrate": ".migrate()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/ConfigMigrator.java:L250 | neighbors=[MigrationFunction, .apply()]
- "config_configmigrator_versionmigration_getsourceversion": ".getSourceVersion()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/ConfigMigrator.java:L232 | neighbors=[.migrateConfig(), VersionMigration]
- "config_configmigrator_versionmigration_gettargetversion": ".getTargetVersion()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/ConfigMigrator.java:L236 | neighbors=[.migrateConfig(), VersionMigration]
- "config_messages_getpath": "getPath()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/Messages.java:L128 | neighbors=[Messages.java, replace()]
- "config_messages_tostring": "toString()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/Messages.java:L98 | neighbors=[Messages.java, send()]
- "config_pluginconfig_pluginconfig_getboolean": ".getBoolean()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/config/PluginConfig.java:L97 | neighbors=[PluginConfig, .soundsEnabled()]
- "config_pluginconfig_pluginconfig_lore": ".lore()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/config/PluginConfig.java:L43 | neighbors=[PluginConfig, .color()]
- "config_pluginconfig_pluginconfig_message": ".message()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/config/PluginConfig.java:L30 | neighbors=[PluginConfig, .color()]
- "config_pluginconfig_pluginconfig_pluginconfig": ".PluginConfig()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/config/PluginConfig.java:L20 | neighbors=[PluginConfig, .reload()]
- "config_pluginconfig_pluginconfig_rawmessage": ".rawMessage()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/config/PluginConfig.java:L35 | neighbors=[PluginConfig, .color()]
- "config_pluginconfig_pluginconfig_reload": ".reload()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/config/PluginConfig.java:L25 | neighbors=[PluginConfig, .PluginConfig()]
- "config_pluginconfig_pluginconfig_soundsenabled": ".soundsEnabled()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/config/PluginConfig.java:L73 | neighbors=[PluginConfig, .getBoolean()]
- "config_pluginconfig_pluginconfig_text": ".text()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/config/PluginConfig.java:L39 | neighbors=[PluginConfig, .color()]
- "config_serverdetector_serverdetector_detectcurrentserver": ".detectCurrentServer()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ServerDetector.java:L96 | neighbors=[ServerDetector, .initialize()]
- "config_serverdetector_serverdetector_getavailableservernames": ".getAvailableServerNames()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ServerDetector.java:L121 | neighbors=[ServerDetector, .logServerInfo()]
- "config_serverdetector_serverdetector_getdetectedservername": ".getDetectedServerName()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ServerDetector.java:L114 | neighbors=[ServerDetector, .logServerInfo()]
- "config_serverdetector_serverdetector_loadservermappingsfromconfig": ".loadServerMappingsFromConfig()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ServerDetector.java:L50 | neighbors=[ServerDetector, .initialize()]
- "config_serverdetector_serverdetector_reload": ".reload()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ServerDetector.java:L153 | neighbors=[ServerDetector, .initialize()]
- "config_socialconfig_socialconfig_loaddefaults": ".loadDefaults()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L160 | neighbors=[SocialConfig, .load()]
- "config_socialconfig_socialconfig_overridecredentials": ".overrideCredentials()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L141 | neighbors=[SocialConfig, .load()]
- "config_socialconfig_socialconfig_parsevalues": ".parseValues()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L87 | neighbors=[SocialConfig, .load()]
- "config_version": "Version.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/Version.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Version]
- "config_version_version_isnewerthan": ".isNewerThan()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/Version.java:L75 | neighbors=[Version, .compareTo()]
- "config_version_version_isolderthan": ".isOlderThan()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/Version.java:L89 | neighbors=[Version, .compareTo()]
- "config_version_version_issameas": ".isSameAs()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/Version.java:L82 | neighbors=[Version, .compareTo()]
- "configs_datafolderconfigmanager_datafolderconfigmanager_createfiles": ".createFiles()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/DataFolderConfigManager.java:L68 | neighbors=[DataFolderConfigManager, .createFolder()]
- "configs_datafolderconfigmanager_datafolderconfigmanager_loadconfigs": ".loadConfigs()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/DataFolderConfigManager.java:L70 | neighbors=[DataFolderConfigManager, .configure()]
- "configs_inventoryconfigmanager_inventoryconfigmanager_reloadconfig": ".reloadConfig()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/InventoryConfigManager.java:L149 | neighbors=[InventoryConfigManager, .configure()]
- "configs_kitsconfigmanager_kitsconfigmanager_getactions": ".getActions()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/KitsConfigManager.java:L202 | neighbors=[KitsConfigManager, .getKitFromConfig()]
- "configs_kitsconfigmanager_kitsconfigmanager_loadconfigs": ".loadConfigs()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/KitsConfigManager.java:L28 | neighbors=[KitsConfigManager, .getKitFromConfig()]
- "configs_kitsconfigmanager_kitsconfigmanager_saveactions": ".saveActions()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/KitsConfigManager.java:L116 | neighbors=[KitsConfigManager, .saveConfig()]
- "configs_kitsconfigmanager_kitsconfigmanager_saveconfig": ".saveConfig()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/KitsConfigManager.java:L49 | neighbors=[KitsConfigManager, .saveActions()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-080.json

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
