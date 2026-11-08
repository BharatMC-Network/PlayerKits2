# Node Description Batch 34 of 119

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
Write every description in English (en). Do not switch languages.
No marketing language.
Respond ONLY with a JSON object mapping each node id (as a string) to its
one-sentence description — no prose, no markdown fences.

- "commit:repo:github.com/brdshado/BharatMC@e0a34d3b96baeba0a0d21e37db647512e5597a87": "e0a34d3 chore: update bmc submodule pointer to 1747af76 (Database Activity Logs…" | kind=Commit | source=git | neighbors=[8d17042 chore: update bmc submodule wit…, BharatMC, 01912da Update bmc submodule: Generate …]
- "commit:repo:github.com/brdshado/BharatMC@e43f462acb334eb0136188b4228d3f22de8221dc": "e43f462 Fix missing listener block for VOTE_STATUS_RESPONSE in RedisSyncManager" | kind=Commit | source=git | neighbors=[a3d4290 Sync: SEO improvements and vari…, core-split, 042e133 Add Data Import/Export feature]
- "commit:repo:github.com/brdshado/BharatMC@e6d9d75caf75ef9f1f988b18d176e6f13d07309f": "e6d9d75 update bmc submodule with GlobalAirdropWidget" | kind=Commit | source=git | neighbors=[ac16c8f update bmc submodule with user …, BharatMC, f6f11de chore(submodules): update Bhara…]
- "commit:repo:github.com/brdshado/BharatMC@ea058f93b65c69186588e42b9baa4a78116e2aee": "ea058f9 chore(submodule): update bmc reference to 6853f648" | kind=Commit | source=git | neighbors=[3dddfc8 chore(submodule): update bmc re…, BharatMC, 4904b30 chore: update bmc submodule to …]
- "commit:repo:github.com/brdshado/BharatMC@eab8cee0068d51372840a044dfd71e20894104d5": "eab8cee Refactor RolesManagementPage permissions UI" | kind=Commit | source=git | neighbors=[923c343 feat: complete visitor intellig…, BharatMC, 0bd9921 Fix RoleManagementPage UI sizin…]
- "commit:repo:github.com/brdshado/BharatMC@eea89836a1546e1ea71807f18226f1ab8d355412": "eea8983 chore: cleanup scrap files, update bmc submodule pointer and sync core …" | kind=Commit | source=git | neighbors=[bacf14d feat(ticketing): unified multi-…, core-split, b19e2ca feat(core): implement vanish pr…]
- "commit:repo:github.com/brdshado/BharatMC@f0d45cb680221b561e236c379a9becc7d2f82cd6": "f0d45cb fix: update bmc submodule pointer for donation announcement polish" | kind=Commit | source=git | neighbors=[BharatMC, cb51ebd fix: update bmc submodule point…, fbf144d feat: link bmc submodule with d…]
- "commit:repo:github.com/brdshado/BharatMC@f14d1518f2fb72339d9530522c3a0e2f5b9d136c": "f14d151 Increase Role Management modal width to 7xl and expand checkboxes to 3 …" | kind=Commit | source=git | neighbors=[BharatMC, 85d4ed9 Add Data Import/Export feature, 0bd9921 Fix RoleManagementPage UI sizin…]
- "commit:repo:github.com/brdshado/BharatMC@f376b170dc2a7d7256fb1a30a1c63c19695477e8": "f376b17 chore(submodule): update bmc reference to b835b889" | kind=Commit | source=git | neighbors=[31ae42e chore(BharatMC V5.0): automated…, BharatMC, 3dddfc8 chore(submodule): update bmc re…]
- "commit:repo:github.com/brdshado/BharatMC@f6f11dee2d3bb25941748ef0e553f9ad3f9bd655": "f6f11de chore(submodules): update Bharat-core submodule pointer to f71bfdb" | kind=Commit | source=git | neighbors=[e6d9d75 update bmc submodule with Globa…, BharatMC, 4a083ee chore(submodules): update Bhara…]
- "commit:repo:github.com/brdshado/BharatMC@f78cb0e2846c1ca67d07729808ab4b06e4cf3808": "f78cb0e fix(store): separate prepaid topup orders from minecraft fulfillment an…" | kind=Commit | source=git | neighbors=[4904b30 chore: update bmc submodule to …, BharatMC, b694478 fix(redeem): enforce strict 16-…]
- "commit:repo:github.com/brdshado/BharatMC@fae307c7ef292ab7da5f871ae7c26ef637a914ae": "fae307c chore(submodules): update Bharat-core, BharatHub, and Bmc-Orders refere…" | kind=Commit | source=git | neighbors=[4fbd2f4 refactor(antiexploit): update B…, BharatMC, 6b66196 chore(submodules): update Bhara…]
- "commit:repo:github.com/brdshado/BharatMC@fbbca45823a036cd1d5ae094839d0000ae957b3f": "fbbca45 chore: update bmc submodule with logged-in cart fixes" | kind=Commit | source=git | neighbors=[b404a0a chore: update bmc submodule wit…, BharatMC, 56d68d5 chore: update bmc submodule wit…]
- "commit:repo:github.com/brdshado/BharatMC@fbf144d9fdce495ced3fab1811afd62e8cdc3bee": "fbf144d feat: link bmc submodule with dynamic redis donation broadcaster" | kind=Commit | source=git | neighbors=[583a62a chore: update bmc submodule poi…, BharatMC, f0d45cb fix: update bmc submodule point…]
- "commit:repo:github.com/brdshado/BharatMC@ffb4117d1d0ea8556f588f111cf77da4eb3aabc1": "ffb4117 chore: update bmc submodule for lightweight profile & social performanc…" | kind=Commit | source=git | neighbors=[deca894 chore: update bmc submodule for…, BharatMC, 519cfa8 chore: update bmc submodule (fo…]
- "commit:repo:github.com/brdshado/BharatMC@ffb95271573e401e01b9d0d879c922041326f2dd": "ffb9527 chore: update bmc submodule for wallet stats and pagination" | kind=Commit | source=git | neighbors=[5220e6a chore: update bmc submodule for…, BharatMC, 8124ffb chore: update bmc submodule wit…]
- "config_configkeys": "ConfigKeys.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigKeys.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ConfigKeys, e77f6ba Permanent backup of BharatMC V5…]
- "config_configmanager_configmanager_loadconfigfile": ".loadConfigFile()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ConfigManager.java:L302 | neighbors=[ConfigManager, .loadConfig(), .cleanConfigValue()]
- "config_configmanager_configmanager_requirekey": ".requireKey()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L75 | neighbors=[ConfigManager, .loadCoinsConfig(), .loadVerificationConfig()]
- "config_configmanager_configmanager_validateconfig": ".validateConfig()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L347 | neighbors=[ConfigManager, .loadConfig(), .isValidUrl()]
- "config_pluginconfig_pluginconfig_animationsize": ".animationSize()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/config/PluginConfig.java:L85 | neighbors=[PluginConfig, .getInt(), .normalizeInventorySize()]
- "config_pluginconfig_pluginconfig_confirmsize": ".confirmSize()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/config/PluginConfig.java:L81 | neighbors=[PluginConfig, .getInt(), .normalizeInventorySize()]
- "config_pluginconfig_pluginconfig_mainsize": ".mainSize()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/config/PluginConfig.java:L77 | neighbors=[PluginConfig, .getInt(), .normalizeInventorySize()]
- "configs_datafolderconfigmanager_datafolderconfigmanager_configure": ".configure()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/DataFolderConfigManager.java:L19 | neighbors=[DataFolderConfigManager, .createFolder(), .loadConfigs()]
- "configs_datafolderconfigmanager_datafolderconfigmanager_createfolder": ".createFolder()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/DataFolderConfigManager.java:L24 | neighbors=[DataFolderConfigManager, .configure(), .createFiles()]
- "configs_inventoryconfigmanager_inventoryconfigmanager_checkandfix": ".checkAndFix()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/InventoryConfigManager.java:L30 | neighbors=[InventoryConfigManager, .getConfig(), .InventoryConfigManager()]
- "configs_inventoryconfigmanager_inventoryconfigmanager_checkclickcommands": ".checkClickCommands()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/InventoryConfigManager.java:L39 | neighbors=[InventoryConfigManager, .getConfig(), .InventoryConfigManager()]
- "configs_inventoryconfigmanager_inventoryconfigmanager_configure": ".configure()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/InventoryConfigManager.java:L71 | neighbors=[InventoryConfigManager, .getConfig(), .reloadConfig()]
- "configs_inventoryconfigmanager_inventoryconfigmanager_inventoryconfigmanager": ".InventoryConfigManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/InventoryConfigManager.java:L20 | neighbors=[InventoryConfigManager, .checkAndFix(), .checkClickCommands()]
- "configs_inventoryconfigmanager_inventoryconfigmanager_save": ".save()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/InventoryConfigManager.java:L119 | neighbors=[InventoryConfigManager, .getConfig(), .saveKitItemOnConfig()]
- "configs_inventoryconfigmanager_inventoryconfigmanager_savekititemonconfig": ".saveKitItemOnConfig()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/InventoryConfigManager.java:L112 | neighbors=[InventoryConfigManager, .save(), .getConfig()]
- "configs_kitsconfigmanager_kitsconfigmanager_getkitfromconfig": ".getKitFromConfig()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/KitsConfigManager.java:L137 | neighbors=[KitsConfigManager, .getActions(), .loadConfigs()]
- "configs_mainconfigmanager_mainconfigmanager_checkupdate": ".checkUpdate()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/MainConfigManager.java:L65 | neighbors=[MainConfigManager, .getConfig(), .MainConfigManager()]
- "configs_mainconfigmanager_mainconfigmanager_configure": ".configure()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/MainConfigManager.java:L38 | neighbors=[MainConfigManager, .getConfig(), .reloadConfig()]
- "configs_mainconfigmanager_mainconfigmanager_getconfig": ".getConfig()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/MainConfigManager.java:L61 | neighbors=[MainConfigManager, .checkUpdate(), .configure()]
- "configs_messagesconfigmanager_messagesconfigmanager_configure": ".configure()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/MessagesConfigManager.java:L25 | neighbors=[MessagesConfigManager, .getConfig(), .reloadConfig()]
- "configs_messagesconfigmanager_messagesconfigmanager_getconfig": ".getConfig()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/MessagesConfigManager.java:L54 | neighbors=[MessagesConfigManager, .checkUpdate(), .configure()]
- "configs_playersconfigmanager_playersconfigmanager_saveconfig": ".saveConfig()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/PlayersConfigManager.java:L74 | neighbors=[PlayersConfigManager, .resetKitForAllPlayers(), .saveConfigs()]
- "core_servicelocator_servicelocator_getservice": ".getService()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/core/ServiceLocator.java:L53 | neighbors=[ServiceLocator, .initializeServices(), .shutdownServices()]
- "core_servicelocator_servicelocator_shutdownservices": ".shutdownServices()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/core/ServiceLocator.java:L115 | neighbors=[ServiceLocator, .getService(), .hasService()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-033.json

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
