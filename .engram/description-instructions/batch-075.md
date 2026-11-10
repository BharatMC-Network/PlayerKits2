# Node Description Batch 76 of 120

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

- "configs_configsmanager_configsmanager_getmainconfigmanager": ".getMainConfigManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/ConfigsManager.java:L42 | neighbors=[ConfigsManager]
- "configs_configsmanager_configsmanager_getmessagesconfigmanager": ".getMessagesConfigManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/ConfigsManager.java:L38 | neighbors=[ConfigsManager]
- "configs_configsmanager_configsmanager_getplayersconfigmanager": ".getPlayersConfigManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/ConfigsManager.java:L46 | neighbors=[ConfigsManager]
- "configs_configsmanager_configsmanager_reload": ".reload()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/ConfigsManager.java:L54 | neighbors=[ConfigsManager]
- "configs_datafolderconfigmanager_datafolderconfigmanager_datafolderconfigmanager": ".DataFolderConfigManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/DataFolderConfigManager.java:L14 | neighbors=[DataFolderConfigManager]
- "configs_datafolderconfigmanager_datafolderconfigmanager_getconfigfile": ".getConfigFile()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/DataFolderConfigManager.java:L37 | neighbors=[DataFolderConfigManager]
- "configs_datafolderconfigmanager_datafolderconfigmanager_getconfigs": ".getConfigs()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/DataFolderConfigManager.java:L50 | neighbors=[DataFolderConfigManager]
- "configs_datafolderconfigmanager_datafolderconfigmanager_saveconfigs": ".saveConfigs()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/DataFolderConfigManager.java:L72 | neighbors=[DataFolderConfigManager]
- "configs_kitsconfigmanager_kitsconfigmanager_createfiles": ".createFiles()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/KitsConfigManager.java:L21 | neighbors=[KitsConfigManager]
- "configs_kitsconfigmanager_kitsconfigmanager_kitsconfigmanager": ".KitsConfigManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/KitsConfigManager.java:L17 | neighbors=[KitsConfigManager]
- "configs_kitsconfigmanager_kitsconfigmanager_removekitfile": ".removeKitFile()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/KitsConfigManager.java:L131 | neighbors=[KitsConfigManager]
- "configs_kitsconfigmanager_kitsconfigmanager_saveconfigs": ".saveConfigs()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/KitsConfigManager.java:L44 | neighbors=[KitsConfigManager]
- "configs_mainconfigmanager_mainconfigmanager_getfirstjoinkit": ".getFirstJoinKit()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/MainConfigManager.java:L105 | neighbors=[MainConfigManager]
- "configs_mainconfigmanager_mainconfigmanager_getnewkitdefault": ".getNewKitDefault()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/MainConfigManager.java:L89 | neighbors=[MainConfigManager]
- "configs_mainconfigmanager_mainconfigmanager_getnewkitdefaultinventory": ".getNewKitDefaultInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/MainConfigManager.java:L109 | neighbors=[MainConfigManager]
- "configs_mainconfigmanager_mainconfigmanager_isclaimkitshortcommand": ".isClaimKitShortCommand()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/MainConfigManager.java:L121 | neighbors=[MainConfigManager]
- "configs_mainconfigmanager_mainconfigmanager_iscloseinventoryonclaim": ".isCloseInventoryOnClaim()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/MainConfigManager.java:L97 | neighbors=[MainConfigManager]
- "configs_mainconfigmanager_mainconfigmanager_iskitpreview": ".isKitPreview()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/MainConfigManager.java:L93 | neighbors=[MainConfigManager]
- "configs_mainconfigmanager_mainconfigmanager_iskitpreviewrequireskitpermission": ".isKitPreviewRequiresKitPermission()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/MainConfigManager.java:L101 | neighbors=[MainConfigManager]
- "configs_mainconfigmanager_mainconfigmanager_ismysql": ".isMySQL()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/MainConfigManager.java:L113 | neighbors=[MainConfigManager]
- "configs_mainconfigmanager_mainconfigmanager_isnewkitdefaultsavemodeoriginal": ".isNewKitDefaultSaveModeOriginal()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/MainConfigManager.java:L125 | neighbors=[MainConfigManager]
- "configs_mainconfigmanager_mainconfigmanager_isupdatenotify": ".isUpdateNotify()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/MainConfigManager.java:L117 | neighbors=[MainConfigManager]
- "configs_mainconfigmanager_mainconfigmanager_isuseminimessage": ".isUseMiniMessage()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/MainConfigManager.java:L129 | neighbors=[MainConfigManager]
- "configs_playersconfigmanager_playersconfigmanager_createfiles": ".createFiles()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/PlayersConfigManager.java:L22 | neighbors=[PlayersConfigManager]
- "configs_playersconfigmanager_playersconfigmanager_loadconfig": ".loadConfig()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/PlayersConfigManager.java:L32 | neighbors=[PlayersConfigManager]
- "configs_playersconfigmanager_playersconfigmanager_loadconfigs": ".loadConfigs()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/PlayersConfigManager.java:L27 | neighbors=[PlayersConfigManager]
- "configs_playersconfigmanager_playersconfigmanager_playersconfigmanager": ".PlayersConfigManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/PlayersConfigManager.java:L18 | neighbors=[PlayersConfigManager]
- "configtype": "ConfigType" | kind=code-symbol | neighbors=[ConfigManager]
- "configurationsection": "ConfigurationSection" | kind=code-symbol | neighbors=[CoinFlipManager.java]
- "contract_contractservice_contractservice_assigncontracts": ".assignContracts()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/contract/ContractService.java:L41 | neighbors=[ContractService]
- "contract_contractservice_contractservice_contractservice": ".ContractService()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/contract/ContractService.java:L22 | neighbors=[ContractService]
- "core_servicelocator_servicelocator_clearservices": ".clearServices()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/core/ServiceLocator.java:L153 | neighbors=[ServiceLocator]
- "core_servicelocator_servicelocator_getservicestats": ".getServiceStats()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/core/ServiceLocator.java:L138 | neighbors=[ServiceLocator]
- "core_servicelocator_servicelocator_servicelocator": ".ServiceLocator()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/core/ServiceLocator.java:L27 | neighbors=[ServiceLocator]
- "crypto_ecdhkeymanager_ecdhkeymanager_cacheremotepublickey": ".cacheRemotePublicKey()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/crypto/ECDHKeyManager.java:L95 | neighbors=[ECDHKeyManager]
- "crypto_ecdhkeymanager_ecdhkeymanager_checkrotations": ".checkRotations()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/crypto/ECDHKeyManager.java:L289 | neighbors=[ECDHKeyManager]
- "crypto_ecdhkeymanager_ecdhkeymanager_ecdhkeymanager": ".ECDHKeyManager()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/crypto/ECDHKeyManager.java:L46 | neighbors=[ECDHKeyManager]
- "crypto_ecdhkeymanager_ecdhkeymanager_encryptchannel": ".encryptChannel()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/crypto/ECDHKeyManager.java:L116 | neighbors=[ECDHKeyManager]
- "crypto_ecdhkeymanager_ecdhkeymanager_evictfromcache": ".evictFromCache()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/crypto/ECDHKeyManager.java:L321 | neighbors=[ECDHKeyManager]
- "crypto_ecdhkeymanager_encryptedmessage_encryptedmessage": ".EncryptedMessage()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/crypto/ECDHKeyManager.java:L385 | neighbors=[EncryptedMessage]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-075.json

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
