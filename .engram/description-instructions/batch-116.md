# Node Description Batch 117 of 206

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

- "actions_potioneffectaction_potioneffectaction_execute": ".execute()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/PotionEffectAction.java:L16 | neighbors=[PotionEffectAction]
- "actions_potioneffectaction_potioneffectaction_getidentifier": ".getIdentifier()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/PotionEffectAction.java:L11 | neighbors=[PotionEffectAction]
- "actions_proxyaction_proxyaction_execute": ".execute()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/ProxyAction.java:L16 | neighbors=[ProxyAction]
- "actions_proxyaction_proxyaction_getidentifier": ".getIdentifier()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/ProxyAction.java:L11 | neighbors=[ProxyAction]
- "actions_soundaction_soundaction_execute": ".execute()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/SoundAction.java:L17 | neighbors=[SoundAction]
- "actions_soundaction_soundaction_getidentifier": ".getIdentifier()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/SoundAction.java:L12 | neighbors=[SoundAction]
- "actions_titleaction_titleaction_execute": ".execute()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/TitleAction.java:L15 | neighbors=[TitleAction]
- "actions_titleaction_titleaction_getidentifier": ".getIdentifier()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/TitleAction.java:L10 | neighbors=[TitleAction]
- "activematch": "ActiveMatch" | kind=code-symbol | neighbors=[ArenaManager]
- "activeprompt": "ActivePrompt" | kind=code-symbol | neighbors=[ChatPromptManager]
- "afkmanager": "AFKManager" | kind=code-symbol | neighbors=[BharatCore]
- "afkregion": "AFKRegion" | kind=code-symbol | neighbors=[AFKZoneManager]
- "afkzonemanager": "AFKZoneManager" | kind=code-symbol | neighbors=[BharatCore]
- "ajneb97_maincommand_maincommand_maincommand": ".MainCommand()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/MainCommand.java:L26 | neighbors=[MainCommand]
- "ajneb97_maincommand_maincommand_open": ".open()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/MainCommand.java:L191 | neighbors=[MainCommand]
- "ajneb97_playerkits2_playerkits2_getconfigsmanager": ".getConfigsManager()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L181 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getdependencymanager": ".getDependencyManager()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L185 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getinventoryeditmanager": ".getInventoryEditManager()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L197 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getinventorymanager": ".getInventoryManager()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L193 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getkititemmanager": ".getKitItemManager()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L165 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getkitsmanager": ".getKitsManager()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L169 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getmessagesmanager": ".getMessagesManager()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L173 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getmigrationmanager": ".getMigrationManager()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L217 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getmysqlconnection": ".getMySQLConnection()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L201 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getnmsmanager": ".getNmsManager()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L205 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getplayerdatamanager": ".getPlayerDataManager()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L189 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getupdatecheckermanager": ".getUpdateCheckerManager()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L209 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_getverifymanager": ".getVerifyManager()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L213 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L91 | neighbors=[PlayerKits2]
- "ajneb97_playerkits2_playerkits2_setmessagesmanager": ".setMessagesManager()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L177 | neighbors=[PlayerKits2]
- "antivpnmanager": "AntiVpnManager" | kind=code-symbol | neighbors=[BharatLogin]
- "api_bharatloginapi_bharatloginapi_get": ".get()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginAPI.java:L23 | neighbors=[BharatLoginAPI]
- "api_bharatloginapi_bharatloginapi_setprovider": ".setProvider()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginAPI.java:L12 | neighbors=[BharatLoginAPI]
- "api_bharatloginprovider_bharatloginprovider_forceendsession": ".forceEndSession()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProvider.java:L27 | neighbors=[BharatLoginProvider]
- "api_bharatloginprovider_bharatloginprovider_forcestartsession": ".forceStartSession()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProvider.java:L22 | neighbors=[BharatLoginProvider]
- "api_bharatloginprovider_bharatloginprovider_getofflineuuid": ".getOfflineUUID()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProvider.java:L52 | neighbors=[BharatLoginProvider]
- "api_bharatloginprovider_bharatloginprovider_getrole": ".getRole()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProvider.java:L47 | neighbors=[BharatLoginProvider]
- "api_bharatloginprovider_bharatloginprovider_has2faenabled": ".has2FAEnabled()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProvider.java:L42 | neighbors=[BharatLoginProvider]
- "api_bharatloginprovider_bharatloginprovider_hasactivesession": ".hasActiveSession()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProvider.java:L17 | neighbors=[BharatLoginProvider]
- "api_bharatloginprovider_bharatloginprovider_isauthenticated": ".isAuthenticated()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProvider.java:L12 | neighbors=[BharatLoginProvider]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-116.json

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
