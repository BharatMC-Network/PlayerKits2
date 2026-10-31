# Node Description Batch 85 of 115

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

- "managers_messagerouter_messagerouter_cleanup": ".cleanup()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L362 | neighbors=[MessageRouter]
- "managers_messagerouter_messagerouter_getlastsender": ".getLastSender()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L358 | neighbors=[MessageRouter]
- "managers_messagerouter_messagerouter_isdnd": ".isDnd()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L343 | neighbors=[MessageRouter]
- "managers_messagerouter_messagerouter_ismsgdisabled": ".isMsgDisabled()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L348 | neighbors=[MessageRouter]
- "managers_messagerouter_messagerouter_messagerouter": ".MessageRouter()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L55 | neighbors=[MessageRouter]
- "managers_messagerouter_messagerouter_setdnd": ".setDnd()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L344 | neighbors=[MessageRouter]
- "managers_messagerouter_messagerouter_setmsgdisabled": ".setMsgDisabled()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L349 | neighbors=[MessageRouter]
- "managers_messagerouter_messagerouter_setpurged": ".setPurged()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L354 | neighbors=[MessageRouter]
- "managers_messagesmanager_messagesmanager_getcooldownplaceholderready": ".getCooldownPlaceholderReady()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L80 | neighbors=[MessagesManager]
- "managers_messagesmanager_messagesmanager_getprefix": ".getPrefix()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L56 | neighbors=[MessagesManager]
- "managers_messagesmanager_messagesmanager_getrequirementsmessagestatussymbolfalse": ".getRequirementsMessageStatusSymbolFalse()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L72 | neighbors=[MessagesManager]
- "managers_messagesmanager_messagesmanager_getrequirementsmessagestatussymboltrue": ".getRequirementsMessageStatusSymbolTrue()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L64 | neighbors=[MessagesManager]
- "managers_messagesmanager_messagesmanager_gettimedays": ".getTimeDays()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L48 | neighbors=[MessagesManager]
- "managers_messagesmanager_messagesmanager_gettimehours": ".getTimeHours()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L40 | neighbors=[MessagesManager]
- "managers_messagesmanager_messagesmanager_gettimeminutes": ".getTimeMinutes()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L32 | neighbors=[MessagesManager]
- "managers_messagesmanager_messagesmanager_gettimeseconds": ".getTimeSeconds()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L24 | neighbors=[MessagesManager]
- "managers_messagesmanager_messagesmanager_setcooldownplaceholderready": ".setCooldownPlaceholderReady()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L84 | neighbors=[MessagesManager]
- "managers_messagesmanager_messagesmanager_setprefix": ".setPrefix()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L60 | neighbors=[MessagesManager]
- "managers_messagesmanager_messagesmanager_setrequirementsmessagestatussymbolfalse": ".setRequirementsMessageStatusSymbolFalse()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L76 | neighbors=[MessagesManager]
- "managers_messagesmanager_messagesmanager_setrequirementsmessagestatussymboltrue": ".setRequirementsMessageStatusSymbolTrue()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L68 | neighbors=[MessagesManager]
- "managers_messagesmanager_messagesmanager_settimedays": ".setTimeDays()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L52 | neighbors=[MessagesManager]
- "managers_messagesmanager_messagesmanager_settimehours": ".setTimeHours()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L44 | neighbors=[MessagesManager]
- "managers_messagesmanager_messagesmanager_settimeminutes": ".setTimeMinutes()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L36 | neighbors=[MessagesManager]
- "managers_messagesmanager_messagesmanager_settimeseconds": ".setTimeSeconds()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L28 | neighbors=[MessagesManager]
- "managers_migrationmanager_migrationmanager_migrate": ".migrate()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MigrationManager.java:L25 | neighbors=[MigrationManager]
- "managers_migrationmanager_migrationmanager_migrateplayers": ".migratePlayers()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MigrationManager.java:L118 | neighbors=[MigrationManager]
- "managers_migrationmanager_migrationmanager_migrationmanager": ".MigrationManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MigrationManager.java:L21 | neighbors=[MigrationManager]
- "managers_playercachemanager_playercachemanager_getsuggestions": ".getSuggestions()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/PlayerCacheManager.java:L64 | neighbors=[PlayerCacheManager]
- "managers_playerdatamanager_playerdatamanager_getkitcooldownstring": ".getKitCooldownString()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L96 | neighbors=[PlayerDataManager]
- "managers_playerdatamanager_playerdatamanager_getplayers": ".getPlayers()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L31 | neighbors=[PlayerDataManager]
- "managers_playerdatamanager_playerdatamanager_playerdatamanager": ".PlayerDataManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L25 | neighbors=[PlayerDataManager]
- "managers_playerdatamanager_playerdatamanager_removeplayerbyuuid": ".removePlayerByUUID()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L74 | neighbors=[PlayerDataManager]
- "managers_playerdatamanager_playerdatamanager_resetkitforallplayers": ".resetKitForAllPlayers()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L161 | neighbors=[PlayerDataManager]
- "managers_redismanager_redismanager_handleincomingmessage": ".handleIncomingMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/managers/RedisManager.java:L120 | neighbors=[RedisManager]
- "managers_redismanager_redismanager_redismanager": ".RedisManager()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/managers/RedisManager.java:L30 | neighbors=[RedisManager]
- "managers_redismanager_redismanager_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/managers/RedisManager.java:L195 | neighbors=[RedisManager]
- "managers_updatecheckermanager_updatecheckermanager_check": ".check()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/UpdateCheckerManager.java:L20 | neighbors=[UpdateCheckerManager]
- "managers_updatecheckermanager_updatecheckermanager_getlatestversion": ".getLatestVersion()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/UpdateCheckerManager.java:L39 | neighbors=[UpdateCheckerManager]
- "managers_updatecheckermanager_updatecheckermanager_updatecheckermanager": ".UpdateCheckerManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/UpdateCheckerManager.java:L16 | neighbors=[UpdateCheckerManager]
- "managers_verifymanager_verifymanager_iscriticalerrors": ".isCriticalErrors()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/VerifyManager.java:L168 | neighbors=[VerifyManager]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-084.json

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
