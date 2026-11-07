# Node Description Batch 71 of 118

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

- "config_configmanager_configmanager_getofflineplayertimeout": ".getOfflinePlayerTimeout()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L557 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_getowneruuid": ".getOwnerUuid()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ConfigManager.java:L545 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_getplayerstatecleanupinterval": ".getPlayerStateCleanupInterval()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ConfigManager.java:L608 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_getpollinterval": ".getPollInterval()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L532 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_getpreviewlength": ".getPreviewLength()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L643 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_getratelimit": ".getRateLimit()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L589 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_getredishost": ".getRedisHost()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L626 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_getredispassword": ".getRedisPassword()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L634 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_getredisport": ".getRedisPort()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L630 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_getreminderintervals": ".getReminderIntervals()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L651 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_getremindermessage": ".getReminderMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L659 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_getserverdetector": ".getServerDetector()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ConfigManager.java:L463 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_getservername": ".getServerName()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L528 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_getwebsocketconnectiontimeout": ".getWebsocketConnectionTimeout()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ConfigManager.java:L625 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_getwebsocketheartbeatinterval": ".getWebsocketHeartbeatInterval()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ConfigManager.java:L621 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_getwebsocketmaxreconnectattempts": ".getWebsocketMaxReconnectAttempts()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ConfigManager.java:L629 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_getwebsocketreconnectdelay": ".getWebsocketReconnectDelay()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ConfigManager.java:L633 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_getwebsocketurl": ".getWebsocketUrl()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ConfigManager.java:L617 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_gui": ".gui()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/ConfigManager.java:L39 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_help": ".help()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/ConfigManager.java:L53 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_isadminuuid": ".isAdminUuid()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ConfigManager.java:L564 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_isautocreateaccountsenabled": ".isAutoCreateAccountsEnabled()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L687 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_isconsoleadminaccess": ".isConsoleAdminAccess()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ConfigManager.java:L553 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_isdebugmode": ".isDebugMode()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L536 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_isenablecommandexecution": ".isEnableCommandExecution()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L593 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_isenableofflinehandling": ".isEnableOfflineHandling()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L597 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_isenableplayerjoin": ".isEnablePlayerJoin()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L601 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_isenableplayerstatetracking": ".isEnablePlayerStateTracking()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ConfigManager.java:L604 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_isenablereminders": ".isEnableReminders()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L647 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_isenableserverswitch": ".isEnableServerSwitch()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ConfigManager.java:L528 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_isingameremindersenabled": ".isIngameRemindersEnabled()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L696 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_islogadmincommands": ".isLogAdminCommands()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ConfigManager.java:L557 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_islogapirequests": ".isLogApiRequests()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L553 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_isplayernotifications": ".isPlayerNotifications()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L565 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_isredisenabled": ".isRedisEnabled()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L622 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_isretryfailedrequests": ".isRetryFailedRequests()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L577 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_isshowfullmessage": ".isShowFullMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L639 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_isvalidateapiresponses": ".isValidateApiResponses()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L585 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_isverificationrequiredforingameoperations": ".isVerificationRequiredForIngameOperations()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L669 | neighbors=[ConfigManager]
- "config_configmanager_configmanager_isverificationrequiredforwebstorepurchases": ".isVerificationRequiredForWebStorePurchases()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigManager.java:L678 | neighbors=[ConfigManager]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-070.json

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
