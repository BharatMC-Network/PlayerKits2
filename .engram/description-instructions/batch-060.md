# Node Description Batch 61 of 127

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

- "managers_playercachemanager_playercachemanager_updatecache": ".updateCache()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/PlayerCacheManager.java:L58 | neighbors=[PlayerCacheManager, .startTask()]
- "managers_playerdatamanager_playerdatamanager_getkitcooldown": ".getKitCooldown()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L87 | neighbors=[PlayerDataManager, .getPlayerByUUID()]
- "managers_playerdatamanager_playerdatamanager_getplayeruuid": ".getPlayerUUID()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L60 | neighbors=[PlayerDataManager, .getPlayerByName()]
- "managers_playerdatamanager_playerdatamanager_iskitbought": ".isKitBought()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L130 | neighbors=[PlayerDataManager, .getPlayerByUUID()]
- "managers_playerdatamanager_playerdatamanager_iskitonetime": ".isKitOneTime()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L112 | neighbors=[PlayerDataManager, .getPlayerByUUID()]
- "managers_playerdatamanager_playerdatamanager_removeplayer": ".removePlayer()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L69 | neighbors=[PlayerDataManager, .manageLeave()]
- "managers_playerdatamanager_playerdatamanager_setkitbought": ".setKitBought()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L121 | neighbors=[PlayerDataManager, .getPlayer()]
- "managers_playerdatamanager_playerdatamanager_setkitcooldown": ".setKitCooldown()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L78 | neighbors=[PlayerDataManager, .getPlayer()]
- "managers_playerdatamanager_playerdatamanager_setkitonetime": ".setKitOneTime()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L103 | neighbors=[PlayerDataManager, .getPlayer()]
- "managers_playerdatamanager_playerdatamanager_updateplayername": ".updatePlayerName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L49 | neighbors=[PlayerDataManager, .manageJoin()]
- "managers_redismanager_redismanager_connect": ".connect()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/managers/RedisManager.java:L34 | neighbors=[RedisManager, .startSubscriber()]
- "managers_redismanager_redismanager_startsubscriber": ".startSubscriber()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/managers/RedisManager.java:L68 | neighbors=[RedisManager, .connect()]
- "managers_verifymanager_verifymanager_verifyactions": ".verifyActions()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/VerifyManager.java:L108 | neighbors=[VerifyManager, .verifyKit()]
- "messagerouter": "MessageRouter" | kind=code-symbol | neighbors=[BharatMCSocial.java, BharatMCSocial]
- "messages_backendmessagesender_backendmessagesender_broadcastmessages": ".broadcastMessages()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L73 | neighbors=[BackendMessageSender, .broadcastMessage()]
- "messages_backendmessagesender_backendmessagesender_sendactionbar": ".sendActionBar()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L106 | neighbors=[BackendMessageSender, .sendActionBarDelayed()]
- "messages_backendmessagesender_backendmessagesender_sendactionbardelayed": ".sendActionBarDelayed()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L195 | neighbors=[BackendMessageSender, .sendActionBar()]
- "messages_backendmessagesender_backendmessagesender_senddelayedmessage": ".sendDelayedMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L93 | neighbors=[BackendMessageSender, .sendMessage()]
- "messages_backendmessagesender_backendmessagesender_senddelayedmessages": ".sendDelayedMessages()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L98 | neighbors=[BackendMessageSender, .sendMessage()]
- "messages_backendmessagesender_backendmessagesender_sendmessages": ".sendMessages()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L52 | neighbors=[BackendMessageSender, .sendMessage()]
- "messages_backendmessagesender_backendmessagesender_sendmessagestoallonlineplayers": ".sendMessagesToAllOnlinePlayers()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L169 | neighbors=[BackendMessageSender, .sendMessageToAllOnlinePlayers()]
- "messages_backendmessagesender_backendmessagesender_sendmessagestoallonlineplayersdelayed": ".sendMessagesToAllOnlinePlayersDelayed()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L185 | neighbors=[BackendMessageSender, .sendMessageToAllOnlinePlayers()]
- "messages_backendmessagesender_backendmessagesender_sendmessageswithdelay": ".sendMessagesWithDelay()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L149 | neighbors=[BackendMessageSender, .sendMessage()]
- "messages_backendmessagesender_backendmessagesender_sendmessagetoallonlineplayersdelayed": ".sendMessageToAllOnlinePlayersDelayed()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L178 | neighbors=[BackendMessageSender, .sendMessageToAllOnlinePlayers()]
- "messages_backendmessagesender_backendmessagesender_sendmessagewithdelay": ".sendMessageWithDelay()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L142 | neighbors=[BackendMessageSender, .sendMessage()]
- "messages_backendmessagesender_backendmessagesender_sendtitle": ".sendTitle()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L117 | neighbors=[BackendMessageSender, .sendTitleDelayed()]
- "messages_backendmessagesender_backendmessagesender_sendtitledelayed": ".sendTitleDelayed()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L202 | neighbors=[BackendMessageSender, .sendTitle()]
- "messages_messagemanager_messagemanager_clearmessages": ".clearMessages()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/messages/MessageManager.java:L149 | neighbors=[MessageManager, .initializeDefaultMessages()]
- "messages_messagemanager_messagemanager_getmessage": ".getMessage()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/messages/MessageManager.java:L106 | neighbors=[MessageManager, .getMessages()]
- "messages_messagemanager_messagemanager_getmessages": ".getMessages()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageManager.java:L22 | neighbors=[MessageManager, .getMessage()]
- "messages_messagemanager_messagemanager_messagemanager": ".MessageManager()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageManager.java:L14 | neighbors=[MessageManager, .initializeDefaultMessages()]
- "messages_velocitymessagesender_velocitymessagesender_broadcastmessages": ".broadcastMessages()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L166 | neighbors=[VelocityMessageSender, .broadcastMessage()]
- "messages_velocitymessagesender_velocitymessagesender_replacedonorplaceholders": ".replaceDonorPlaceholders()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L153 | neighbors=[VelocityMessageSender, .broadcastMessage()]
- "messages_velocitymessagesender_velocitymessagesender_senddelayedmessage": ".sendDelayedMessage()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L203 | neighbors=[VelocityMessageSender, .sendMessage()]
- "messages_velocitymessagesender_velocitymessagesender_senddelayedmessages": ".sendDelayedMessages()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L210 | neighbors=[VelocityMessageSender, .sendMessage()]
- "messages_velocitymessagesender_velocitymessagesender_sendmessages": ".sendMessages()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L92 | neighbors=[VelocityMessageSender, .sendMessage()]
- "messages_velocitymessagesender_velocitymessagesender_sendmessagestoallplayersonserverdelayed": ".sendMessagesToAllPlayersOnServerDelayed()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L321 | neighbors=[VelocityMessageSender, .sendMessageToAllPlayersOnServer()]
- "messages_velocitymessagesender_velocitymessagesender_sendmessagetoallplayersonserverdelayed": ".sendMessageToAllPlayersOnServerDelayed()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L311 | neighbors=[VelocityMessageSender, .sendMessageToAllPlayersOnServer()]
- "messages_velocitymessagesender_velocitymessagesender_sendmessagetoplayeronserver": ".sendMessageToPlayerOnServer()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L274 | neighbors=[VelocityMessageSender, .sendMessage()]
- "messages_velocitymessagesender_velocitymessagesender_sendtoserver": ".sendToServer()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L173 | neighbors=[VelocityMessageSender, .sendMessage()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-060.json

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
