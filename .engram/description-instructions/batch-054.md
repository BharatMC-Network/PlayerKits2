# Node Description Batch 55 of 206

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
For an entity node (any other kind — e.g. a person, place, event, object),
describe what the entity is and its role, grounded in its type, its
relations (neighbors) and the provided citations/evidence — e.g.
"Lady Carfax, a wealthy heiress who disappears en route to Lausanne.".
Ground entity descriptions in the citations/evidence when present; do not
speculate beyond the context, so a node with no supporting context may be
left out of the reply.
LANGUAGE: each entry has a `lang=` marker giving the language of its source.
Write that entry's description in EXACTLY that language. Do not translate to
a single common language — match each node's source language individually.
No marketing language.
Respond ONLY with a JSON object mapping each node id (as a string) to its
one-sentence description — no prose, no markdown fences.

- "commit:repo:github.com/brdshado/BharatMC@84057ec501be70fa03ffdabdfbe11701ccc942cc": "84057ec Update bmc submodule with latest features" | kind=Commit | source=git | neighbors=[67bc0ce feat: implement force_execute f…, BharatMC, d57f4b6 Update bmc submodule: fix TS254…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@923c34310c62fa0a77f82e1191c68137baca5a79": "923c343 feat: complete visitor intelligence and suspected alts implementation" | kind=Commit | source=git | neighbors=[84a882e fix: resolve BMC coins not work…, BharatMC, eab8cee Refactor RolesManagementPage pe…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@a60a90111a1c88d4d15e43f9b40edd0de94cd983": "a60a901 chore(submodule): update bmc reference for atomic plugin transaction" | kind=Commit | source=git | neighbors=[522d2ca chore(submodule): update bmc re…, BharatMC, d56d872 chore(submodule): update bmc re…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@b404a0a1927cc56afcf8ac75d65b3949b0d0bdd6": "b404a0a chore: update bmc submodule with LoginPage fix" | kind=Commit | source=git | neighbors=[BharatMC, fbbca45 chore: update bmc submodule wit…, cfe2dc1 chore: update bmc submodule to …] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@b987de9bec41bd39ac8b02c80715f81e4af09299": "b987de9 update(bmc): sync latest live telemetry and websocket analytics updates" | kind=Commit | source=git | neighbors=[912c1f1 fix(login): link official geyse…, BharatMC, c348095 update(bmc): sync live player c…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@bebb81735e5d838ecd1b8b704f9e9c5a395874af": "bebb817 chore(bmc): update bmc submodule pointer after sequelize purge" | kind=Commit | source=git | neighbors=[6efc66f chore(bmc): update bmc pointer …, BharatMC, 2a33a33 feat: redesign status monitor a…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@c348095e035444cb098c10e4f1f5e59e899ffd12": "c348095 update(bmc): sync live player count real-time graph feature" | kind=Commit | source=git | neighbors=[b987de9 update(bmc): sync latest live t…, BharatMC, 7d33071 fix(sync): include connected pl…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@cfe2dc1bb6f85c32c0800ac0bc32b3a56f1040b9": "cfe2dc1 chore: update bmc submodule to include cart and checkout fixes" | kind=Commit | source=git | neighbors=[347fb9e chore: update bmc submodule ref…, BharatMC, b404a0a chore: update bmc submodule wit…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@d1ffa972d67f14a8109098a71d77a227257969e4": "d1ffa97 chore: ignore build and gradle cache artifacts across repository" | kind=Commit | source=git | neighbors=[44f2d67 fix(login): resolve auth-limbo …, BharatMC, 23c57b5 build: set targetJavaVersion to…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@d56d872c3efc5febd3e5bbeb0c3d833286e9644f": "d56d872 chore(submodule): update bmc reference for wallet transaction enum fix" | kind=Commit | source=git | neighbors=[a60a901 chore(submodule): update bmc re…, BharatMC, 3f741db docs(architecture): archive com…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@d57f4b69b49f9df1f4d16ebe414dcfcd6599a10f": "d57f4b6 Update bmc submodule: fix TS2540 in testboost command" | kind=Commit | source=git | neighbors=[84057ec Update bmc submodule with lates…, BharatMC, 67c1ce7 Update bmc submodule: fix pg ty…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@e031f6657ad77e58a749caf37e948afe2d2707b0": "e031f66 chore(submodule): update bmc reference" | kind=Commit | source=git | neighbors=[89322c9 fix(core): migrate to native pr…, BharatMC, 26afc4f chore(submodule): update bmc re…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@eab8cee0068d51372840a044dfd71e20894104d5": "eab8cee Refactor RolesManagementPage permissions UI" | kind=Commit | source=git | neighbors=[923c343 feat: complete visitor intellig…, BharatMC, 0bd9921 Fix RoleManagementPage UI sizin…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@f14d1518f2fb72339d9530522c3a0e2f5b9d136c": "f14d151 Increase Role Management modal width to 7xl and expand checkboxes to 3 …" | kind=Commit | source=git | neighbors=[0bd9921 Fix RoleManagementPage UI sizin…, BharatMC, 85d4ed9 Add Data Import/Export feature] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@fbbca45823a036cd1d5ae094839d0000ae957b3f": "fbbca45 chore: update bmc submodule with logged-in cart fixes" | kind=Commit | source=git | neighbors=[b404a0a chore: update bmc submodule wit…, BharatMC, 56d68d5 chore: update bmc submodule wit…] | lang=en
- "config_confighandler_confighandler_handleconfigerror": ".handleConfigError()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/ConfigHandler.java:L103 | neighbors=[ConfigHandler, .reload(), .saveDefaultConfig()] | lang=en
- "config_configmanager_configmanager_getfile": ".getFile()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/ConfigManager.java:L54 | neighbors=[ConfigManager, .loadFiles(), .reloadFiles()] | lang=en
- "config_configmanager_configmanager_loadconfigfile": ".loadConfigFile()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ConfigManager.java:L302 | neighbors=[ConfigManager, .loadConfig(), .cleanConfigValue()] | lang=en
- "config_configmanager_configmanager_migrateconfigs": ".migrateConfigs()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/ConfigManager.java:L43 | neighbors=[ConfigManager, .loadFiles(), .reloadFiles()] | lang=en
- "config_configmanager_configmanager_reloadfiles": ".reloadFiles()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/ConfigManager.java:L58 | neighbors=[ConfigManager, .getFile(), .migrateConfigs()] | lang=en
- "config_configmanager_configmanager_requirekey": ".requireKey()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L75 | neighbors=[ConfigManager, .loadCoinsConfig(), .loadVerificationConfig()] | lang=en
- "config_configmanager_configmanager_validateconfig": ".validateConfig()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L347 | neighbors=[ConfigManager, .loadConfig(), .isValidUrl()] | lang=en
- "config_configmigrator_configmigrator_configmigrator": ".ConfigMigrator()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/ConfigMigrator.java:L25 | neighbors=[ConfigMigrator, .registerExcludedPaths(), .registerMigrations()] | lang=en
- "config_configmigrator_versionmigration_apply": ".apply()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/ConfigMigrator.java:L240 | neighbors=[.migrateConfig(), VersionMigration, .migrate()] | lang=en
- "config_messages_replace": "replace()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/Messages.java:L116 | neighbors=[Messages.java, getPath(), send()] | lang=en
- "config_messages_send": "send()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/config/Messages.java:L109 | neighbors=[Messages.java, replace(), toString()] | lang=en
- "config_pluginconfig_pluginconfig_animationsize": ".animationSize()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/config/PluginConfig.java:L85 | neighbors=[PluginConfig, .getInt(), .normalizeInventorySize()] | lang=en
- "config_pluginconfig_pluginconfig_confirmsize": ".confirmSize()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/config/PluginConfig.java:L81 | neighbors=[PluginConfig, .getInt(), .normalizeInventorySize()] | lang=en
- "config_pluginconfig_pluginconfig_mainsize": ".mainSize()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/config/PluginConfig.java:L77 | neighbors=[PluginConfig, .getInt(), .normalizeInventorySize()] | lang=en
- "config_settings": "Settings.java" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/Settings.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, Settings, FileConfiguration] | lang=en
- "configs_configsmanager": "ConfigsManager.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/ConfigsManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, ConfigsManager, PlayerKits2] | lang=en
- "configs_datafolderconfigmanager_datafolderconfigmanager_configure": ".configure()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/DataFolderConfigManager.java:L19 | neighbors=[DataFolderConfigManager, .createFolder(), .loadConfigs()] | lang=en
- "configs_datafolderconfigmanager_datafolderconfigmanager_createfolder": ".createFolder()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/DataFolderConfigManager.java:L24 | neighbors=[DataFolderConfigManager, .configure(), .createFiles()] | lang=en
- "configs_inventoryconfigmanager_inventoryconfigmanager_checkandfix": ".checkAndFix()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/InventoryConfigManager.java:L30 | neighbors=[InventoryConfigManager, .getConfig(), .InventoryConfigManager()] | lang=en
- "configs_inventoryconfigmanager_inventoryconfigmanager_checkclickcommands": ".checkClickCommands()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/InventoryConfigManager.java:L39 | neighbors=[InventoryConfigManager, .getConfig(), .InventoryConfigManager()] | lang=en
- "configs_inventoryconfigmanager_inventoryconfigmanager_configure": ".configure()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/InventoryConfigManager.java:L71 | neighbors=[InventoryConfigManager, .getConfig(), .reloadConfig()] | lang=en
- "configs_inventoryconfigmanager_inventoryconfigmanager_inventoryconfigmanager": ".InventoryConfigManager()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/InventoryConfigManager.java:L20 | neighbors=[InventoryConfigManager, .checkAndFix(), .checkClickCommands()] | lang=en
- "configs_inventoryconfigmanager_inventoryconfigmanager_save": ".save()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/InventoryConfigManager.java:L119 | neighbors=[InventoryConfigManager, .getConfig(), .saveKitItemOnConfig()] | lang=en
- "configs_inventoryconfigmanager_inventoryconfigmanager_savekititemonconfig": ".saveKitItemOnConfig()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/InventoryConfigManager.java:L112 | neighbors=[InventoryConfigManager, .save(), .getConfig()] | lang=en
- "configs_kitsconfigmanager_kitsconfigmanager_getkitfromconfig": ".getKitFromConfig()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/KitsConfigManager.java:L137 | neighbors=[KitsConfigManager, .getActions(), .loadConfigs()] | lang=en

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-054.json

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
