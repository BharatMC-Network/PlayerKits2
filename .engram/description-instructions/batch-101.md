# Node Description Batch 102 of 206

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

- "managers_playerdatamanager_playerdatamanager_setkitcooldown": ".setKitCooldown()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L78 | neighbors=[PlayerDataManager, .getPlayer()]
- "managers_playerdatamanager_playerdatamanager_setkitonetime": ".setKitOneTime()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L103 | neighbors=[PlayerDataManager, .getPlayer()]
- "managers_playerdatamanager_playerdatamanager_updateplayername": ".updatePlayerName()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L49 | neighbors=[PlayerDataManager, .manageJoin()]
- "managers_redismanager_redismanager_connect": ".connect()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/managers/RedisManager.java:L34 | neighbors=[RedisManager, .startSubscriber()]
- "managers_redismanager_redismanager_startsubscriber": ".startSubscriber()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/managers/RedisManager.java:L68 | neighbors=[RedisManager, .connect()]
- "managers_teleportmanager_teleportmanager_executeteleport": ".executeTeleport()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/TeleportManager.java:L85 | neighbors=[TeleportManager, .processTeleport()]
- "managers_teleportmanager_teleportmanager_getdelaytime": ".getDelayTime()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/TeleportManager.java:L128 | neighbors=[TeleportManager, .processTeleport()]
- "managers_updatecheckermanager": "UpdateCheckerManager.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/UpdateCheckerManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, UpdateCheckerManager]
- "managers_verifymanager_verifymanager_verifyactions": ".verifyActions()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/VerifyManager.java:L108 | neighbors=[VerifyManager, .verifyKit()]
- "managers_visualmanager_visualmanager_spawnvisuals": ".spawnVisuals()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/VisualManager.java:L26 | neighbors=[VisualManager, .updateHologram()]
- "managers_visualmanager_visualmanager_updatehologram": ".updateHologram()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/VisualManager.java:L60 | neighbors=[VisualManager, .spawnVisuals()]
- "managers_zonemanager_zonemanager_ensuredefaultzone": ".ensureDefaultZone()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/ZoneManager.java:L91 | neighbors=[ZoneManager, .loadZones()]
- "managers_zonemanager_zonemanager_zonemanager": ".ZoneManager()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/ZoneManager.java:L20 | neighbors=[ZoneManager, .loadZones()]
- "managers_zoneportalmanager_zoneportalmanager_getplayercountinzone": ".getPlayerCountInZone()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/ZonePortalManager.java:L138 | neighbors=[ZonePortalManager, .getPlayersInZone()]
- "managers_zoneportalmanager_zoneportalmanager_getplayersinzone": ".getPlayersInZone()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/ZonePortalManager.java:L71 | neighbors=[ZonePortalManager, .getPlayerCountInZone()]
- "managers_zoneportalmanager_zoneportalmanager_startportalloops": ".startPortalLoops()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/ZonePortalManager.java:L27 | neighbors=[ZonePortalManager, .ZonePortalManager()]
- "managers_zoneportalmanager_zoneportalmanager_zoneportalmanager": ".ZonePortalManager()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/ZonePortalManager.java:L22 | neighbors=[ZonePortalManager, .startPortalLoops()]
- "matchmaking_duelrequestmanager_duelrequest": "DuelRequest" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/matchmaking/DuelRequestManager.java:L26 | neighbors=[DuelRequestManager.java, .DuelRequest()]
- "matchmaking_duelrequestmanager_duelrequestmanager_sendlocalrequest": ".sendLocalRequest()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/matchmaking/DuelRequestManager.java:L73 | neighbors=[DuelRequestManager, .sendRequest()]
- "matchmaking_duelrequestmanager_duelrequestmanager_sendrequest": ".sendRequest()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/matchmaking/DuelRequestManager.java:L47 | neighbors=[DuelRequestManager, .sendLocalRequest()]
- "matchmaking_queuedplayer": "QueuedPlayer.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/matchmaking/QueuedPlayer.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, QueuedPlayer]
- "matchmaking_queuemanager_queuemanager_dispatchdirectmatch": ".dispatchDirectMatch()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/matchmaking/QueueManager.java:L309 | neighbors=[QueueManager, .notifyMatchFound()]
- "matchmaking_queuemanager_queuemanager_removeplayerfromqueue": ".removePlayerFromQueue()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/matchmaking/QueueManager.java:L75 | neighbors=[QueueManager, .remove()]
- "matchmaking_queuemanager_queuemanager_startqueuetimertask": ".startQueueTimerTask()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/matchmaking/QueueManager.java:L230 | neighbors=[QueueManager, .QueueManager()]
- "matchmakingmanager": "MatchmakingManager" | kind=code-symbol | neighbors=[BharatRTP.java, BharatRTP]
- "memberstats": "MemberStats" | kind=code-symbol | neighbors=[TeamSnapshot, Team]
- "messagerouter": "MessageRouter" | kind=code-symbol | neighbors=[BharatMCSocial.java, BharatMCSocial]
- "messages_backendmessagesender_backendmessagesender_broadcastmessages": ".broadcastMessages()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L73 | neighbors=[BackendMessageSender, .broadcastMessage()]
- "messages_backendmessagesender_backendmessagesender_sendactionbar": ".sendActionBar()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L106 | neighbors=[BackendMessageSender, .sendActionBarDelayed()]
- "messages_backendmessagesender_backendmessagesender_sendactionbardelayed": ".sendActionBarDelayed()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L195 | neighbors=[BackendMessageSender, .sendActionBar()]
- "messages_backendmessagesender_backendmessagesender_senddelayedmessage": ".sendDelayedMessage()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L93 | neighbors=[BackendMessageSender, .sendMessage()]
- "messages_backendmessagesender_backendmessagesender_senddelayedmessages": ".sendDelayedMessages()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L98 | neighbors=[BackendMessageSender, .sendMessage()]
- "messages_backendmessagesender_backendmessagesender_sendmessages": ".sendMessages()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L52 | neighbors=[BackendMessageSender, .sendMessage()]
- "messages_backendmessagesender_backendmessagesender_sendmessagestoallonlineplayers": ".sendMessagesToAllOnlinePlayers()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L169 | neighbors=[BackendMessageSender, .sendMessageToAllOnlinePlayers()]
- "messages_backendmessagesender_backendmessagesender_sendmessagestoallonlineplayersdelayed": ".sendMessagesToAllOnlinePlayersDelayed()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L185 | neighbors=[BackendMessageSender, .sendMessageToAllOnlinePlayers()]
- "messages_backendmessagesender_backendmessagesender_sendmessageswithdelay": ".sendMessagesWithDelay()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L149 | neighbors=[BackendMessageSender, .sendMessage()]
- "messages_backendmessagesender_backendmessagesender_sendmessagetoallonlineplayersdelayed": ".sendMessageToAllOnlinePlayersDelayed()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L178 | neighbors=[BackendMessageSender, .sendMessageToAllOnlinePlayers()]
- "messages_backendmessagesender_backendmessagesender_sendmessagewithdelay": ".sendMessageWithDelay()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L142 | neighbors=[BackendMessageSender, .sendMessage()]
- "messages_backendmessagesender_backendmessagesender_sendtitle": ".sendTitle()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L117 | neighbors=[BackendMessageSender, .sendTitleDelayed()]
- "messages_backendmessagesender_backendmessagesender_sendtitledelayed": ".sendTitleDelayed()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L202 | neighbors=[BackendMessageSender, .sendTitle()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-101.json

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
