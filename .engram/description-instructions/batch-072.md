# Node Description Batch 73 of 118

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

- "config_socialconfig_socialconfig_getredisproxyid": ".getRedisProxyId()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L209 | neighbors=[SocialConfig]
- "config_socialconfig_socialconfig_getredisstreamkey": ".getRedisStreamKey()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L210 | neighbors=[SocialConfig]
- "config_socialconfig_socialconfig_getwsurl": ".getWsUrl()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L193 | neighbors=[SocialConfig]
- "config_socialconfig_socialconfig_isdebug": ".isDebug()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L197 | neighbors=[SocialConfig]
- "config_socialconfig_socialconfig_isemotesenabled": ".isEmotesEnabled()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L202 | neighbors=[SocialConfig]
- "config_socialconfig_socialconfig_isencryptionenabled": ".isEncryptionEnabled()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L195 | neighbors=[SocialConfig]
- "config_socialconfig_socialconfig_socialconfig": ".SocialConfig()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L49 | neighbors=[SocialConfig]
- "confighandler": "ConfigHandler" | kind=code-symbol | neighbors=[ConfigManager]
- "configmigrator": "ConfigMigrator" | kind=code-symbol | neighbors=[ConfigManager]
- "configs_configsmanager_configsmanager_configsmanager": ".ConfigsManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/ConfigsManager.java:L15 | neighbors=[ConfigsManager]
- "configs_configsmanager_configsmanager_configure": ".configure()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/ConfigsManager.java:L24 | neighbors=[ConfigsManager]
- "configs_configsmanager_configsmanager_getinventoryconfigmanager": ".getInventoryConfigManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/ConfigsManager.java:L50 | neighbors=[ConfigsManager]
- "configs_configsmanager_configsmanager_getkitsconfigmanager": ".getKitsConfigManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/ConfigsManager.java:L34 | neighbors=[ConfigsManager]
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

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-072.json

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
