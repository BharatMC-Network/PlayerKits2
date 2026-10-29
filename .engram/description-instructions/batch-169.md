# Node Description Batch 170 of 206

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

- "managers_messagesmanager_messagesmanager_setrequirementsmessagestatussymboltrue": ".setRequirementsMessageStatusSymbolTrue()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L68 | neighbors=[MessagesManager]
- "managers_messagesmanager_messagesmanager_settimedays": ".setTimeDays()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L52 | neighbors=[MessagesManager]
- "managers_messagesmanager_messagesmanager_settimehours": ".setTimeHours()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L44 | neighbors=[MessagesManager]
- "managers_messagesmanager_messagesmanager_settimeminutes": ".setTimeMinutes()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L36 | neighbors=[MessagesManager]
- "managers_messagesmanager_messagesmanager_settimeseconds": ".setTimeSeconds()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L28 | neighbors=[MessagesManager]
- "managers_migrationmanager_migrationmanager_migrate": ".migrate()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/MigrationManager.java:L25 | neighbors=[MigrationManager]
- "managers_migrationmanager_migrationmanager_migrateplayers": ".migratePlayers()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/MigrationManager.java:L118 | neighbors=[MigrationManager]
- "managers_migrationmanager_migrationmanager_migrationmanager": ".MigrationManager()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/MigrationManager.java:L21 | neighbors=[MigrationManager]
- "managers_movementtracker_movementtracker_cancelsearch": ".cancelSearch()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/MovementTracker.java:L31 | neighbors=[MovementTracker]
- "managers_movementtracker_movementtracker_iscancelled": ".isCancelled()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/MovementTracker.java:L27 | neighbors=[MovementTracker]
- "managers_movementtracker_movementtracker_issearching": ".isSearching()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/MovementTracker.java:L23 | neighbors=[MovementTracker]
- "managers_movementtracker_movementtracker_registersearch": ".registerSearch()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/MovementTracker.java:L13 | neighbors=[MovementTracker]
- "managers_movementtracker_movementtracker_unregistersearch": ".unregisterSearch()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/MovementTracker.java:L18 | neighbors=[MovementTracker]
- "managers_playercachemanager_playercachemanager_getsuggestions": ".getSuggestions()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/PlayerCacheManager.java:L64 | neighbors=[PlayerCacheManager]
- "managers_playerdatamanager_playerdatamanager_getkitcooldownstring": ".getKitCooldownString()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L96 | neighbors=[PlayerDataManager]
- "managers_playerdatamanager_playerdatamanager_getplayers": ".getPlayers()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L31 | neighbors=[PlayerDataManager]
- "managers_playerdatamanager_playerdatamanager_playerdatamanager": ".PlayerDataManager()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L25 | neighbors=[PlayerDataManager]
- "managers_playerdatamanager_playerdatamanager_removeplayerbyuuid": ".removePlayerByUUID()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L74 | neighbors=[PlayerDataManager]
- "managers_playerdatamanager_playerdatamanager_resetkitforallplayers": ".resetKitForAllPlayers()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L161 | neighbors=[PlayerDataManager]
- "managers_redismanager_redismanager_handleincomingmessage": ".handleIncomingMessage()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/managers/RedisManager.java:L120 | neighbors=[RedisManager]
- "managers_redismanager_redismanager_redismanager": ".RedisManager()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/managers/RedisManager.java:L30 | neighbors=[RedisManager]
- "managers_redismanager_redismanager_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/managers/RedisManager.java:L195 | neighbors=[RedisManager]
- "managers_teleportmanager_teleportmanager_getradiusrange": ".getRadiusRange()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/TeleportManager.java:L112 | neighbors=[TeleportManager]
- "managers_teleportmanager_teleportmanager_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/TeleportManager.java:L140 | neighbors=[TeleportManager]
- "managers_teleportmanager_teleportmanager_teleportmanager": ".TeleportManager()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/TeleportManager.java:L14 | neighbors=[TeleportManager]
- "managers_updatecheckermanager_updatecheckermanager_check": ".check()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/UpdateCheckerManager.java:L20 | neighbors=[UpdateCheckerManager]
- "managers_updatecheckermanager_updatecheckermanager_getlatestversion": ".getLatestVersion()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/UpdateCheckerManager.java:L39 | neighbors=[UpdateCheckerManager]
- "managers_updatecheckermanager_updatecheckermanager_updatecheckermanager": ".UpdateCheckerManager()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/UpdateCheckerManager.java:L16 | neighbors=[UpdateCheckerManager]
- "managers_verifymanager_verifymanager_iscriticalerrors": ".isCriticalErrors()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/VerifyManager.java:L168 | neighbors=[VerifyManager]
- "managers_verifymanager_verifymanager_sendverification": ".sendVerification()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/VerifyManager.java:L27 | neighbors=[VerifyManager]
- "managers_verifymanager_verifymanager_verifymanager": ".VerifyManager()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/VerifyManager.java:L21 | neighbors=[VerifyManager]
- "managers_visualmanager_visualmanager_clearall": ".clearAll()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/VisualManager.java:L152 | neighbors=[VisualManager]
- "managers_visualmanager_visualmanager_startparticles": ".startParticles()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/VisualManager.java:L104 | neighbors=[VisualManager]
- "managers_visualmanager_visualmanager_visualmanager": ".VisualManager()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/VisualManager.java:L22 | neighbors=[VisualManager]
- "managers_wandmanager_wandmanager_getpos1": ".getPos1()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/WandManager.java:L47 | neighbors=[WandManager]
- "managers_wandmanager_wandmanager_getpos2": ".getPos2()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/WandManager.java:L51 | neighbors=[WandManager]
- "managers_wandmanager_wandmanager_getwand": ".getWand()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/WandManager.java:L17 | neighbors=[WandManager]
- "managers_wandmanager_wandmanager_iswand": ".isWand()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/WandManager.java:L31 | neighbors=[WandManager]
- "managers_wandmanager_wandmanager_setpos1": ".setPos1()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/WandManager.java:L37 | neighbors=[WandManager]
- "managers_wandmanager_wandmanager_setpos2": ".setPos2()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/WandManager.java:L42 | neighbors=[WandManager]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-169.json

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
