# Node Description Batch 66 of 118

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

- "ajneb97_playerkits2_playerkits2_getkititemmanager": ".getKitItemManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L165 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getkitsmanager": ".getKitsManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L169 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getmessagesmanager": ".getMessagesManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L173 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getmigrationmanager": ".getMigrationManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L217 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getmysqlconnection": ".getMySQLConnection()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L201 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getnmsmanager": ".getNmsManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L205 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getplayerdatamanager": ".getPlayerDataManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L189 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getupdatecheckermanager": ".getUpdateCheckerManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L209 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getverifymanager": ".getVerifyManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L213 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L91 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_setmessagesmanager": ".setMessagesManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L177 | neighbors=[PlayerKits2]
- "antivpn_antivpnmanager_antivpnmanager_antivpnmanager": ".AntiVpnManager()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/antivpn/AntiVpnManager.java:L50 | neighbors=[AntiVpnManager]
- "antivpn_antivpnmanager_antivpnmanager_getkickmessage": ".getKickMessage()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/antivpn/AntiVpnManager.java:L191 | neighbors=[AntiVpnManager]
- "antivpn_antivpnmanager_antivpnmanager_getregistrationkickmessage": ".getRegistrationKickMessage()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/antivpn/AntiVpnManager.java:L283 | neighbors=[AntiVpnManager]
- "antivpn_antivpnmanager_antivpnmanager_isblockvpnonregistration": ".isBlockVpnOnRegistration()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/antivpn/AntiVpnManager.java:L287 | neighbors=[AntiVpnManager]
- "antivpn_antivpnmanager_antivpnmanager_isenabled": ".isEnabled()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/antivpn/AntiVpnManager.java:L168 | neighbors=[AntiVpnManager]
- "antivpn_antivpnmanager_antivpnmanager_setenabled": ".setEnabled()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/antivpn/AntiVpnManager.java:L172 | neighbors=[AntiVpnManager]
- "antivpn_antivpnmanager_cidrrange_cidrrange": ".CidrRange()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/antivpn/AntiVpnManager.java:L392 | neighbors=[CidrRange]
- "antivpnmanager": "AntiVpnManager" | kind=code-symbol | neighbors=[BharatLogin]
- "api_bharatloginapi_bharatloginapi_get": ".get()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginAPI.java:L30 | neighbors=[BharatLoginAPI]
- "api_bharatloginapi_bharatloginapi_isavailable": ".isAvailable()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginAPI.java:L22 | neighbors=[BharatLoginAPI]
- "api_bharatloginapi_bharatloginapi_setprovider": ".setProvider()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginAPI.java:L12 | neighbors=[BharatLoginAPI]
- "api_bharatloginprovider_bharatloginprovider_forceendsession": ".forceEndSession()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProvider.java:L27 | neighbors=[BharatLoginProvider]
- "api_bharatloginprovider_bharatloginprovider_forcestartsession": ".forceStartSession()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProvider.java:L22 | neighbors=[BharatLoginProvider]
- "api_bharatloginprovider_bharatloginprovider_getofflineuuid": ".getOfflineUUID()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProvider.java:L52 | neighbors=[BharatLoginProvider]
- "api_bharatloginprovider_bharatloginprovider_getplayername": ".getPlayerName()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProvider.java:L57 | neighbors=[BharatLoginProvider]
- "api_bharatloginprovider_bharatloginprovider_getplayeruuid": ".getPlayerUUID()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProvider.java:L62 | neighbors=[BharatLoginProvider]
- "api_bharatloginprovider_bharatloginprovider_getrole": ".getRole()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProvider.java:L47 | neighbors=[BharatLoginProvider]
- "api_bharatloginprovider_bharatloginprovider_has2faenabled": ".has2FAEnabled()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProvider.java:L42 | neighbors=[BharatLoginProvider]
- "api_bharatloginprovider_bharatloginprovider_hasactivesession": ".hasActiveSession()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProvider.java:L17 | neighbors=[BharatLoginProvider]
- "api_bharatloginprovider_bharatloginprovider_isauthenticated": ".isAuthenticated()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProvider.java:L12 | neighbors=[BharatLoginProvider]
- "api_bharatloginprovider_bharatloginprovider_isonlinenetworkwide": ".isOnlineNetworkWide()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProvider.java:L67 | neighbors=[BharatLoginProvider]
- "api_bharatloginprovider_bharatloginprovider_ispremium": ".isPremium()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProvider.java:L37 | neighbors=[BharatLoginProvider]
- "api_bharatloginprovider_bharatloginprovider_isregistered": ".isRegistered()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProvider.java:L32 | neighbors=[BharatLoginProvider]
- "api_bharatloginprovider_bharatloginprovider_runredis": ".runRedis()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProvider.java:L77 | neighbors=[BharatLoginProvider]
- "api_bharatloginprovider_bharatloginprovider_withredis": ".withRedis()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProvider.java:L72 | neighbors=[BharatLoginProvider]
- "api_bharatloginproviderimpl_bharatloginproviderimpl_bharatloginproviderimpl": ".BharatLoginProviderImpl()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProviderImpl.java:L15 | neighbors=[BharatLoginProviderImpl]
- "api_bharatloginproviderimpl_bharatloginproviderimpl_forceendsession": ".forceEndSession()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProviderImpl.java:L52 | neighbors=[BharatLoginProviderImpl]
- "api_bharatloginproviderimpl_bharatloginproviderimpl_forcestartsession": ".forceStartSession()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProviderImpl.java:L38 | neighbors=[BharatLoginProviderImpl]
- "api_bharatloginproviderimpl_bharatloginproviderimpl_getplayername": ".getPlayerName()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProviderImpl.java:L110 | neighbors=[BharatLoginProviderImpl]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-065.json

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
