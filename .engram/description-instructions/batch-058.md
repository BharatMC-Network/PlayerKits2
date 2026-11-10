# Node Description Batch 59 of 120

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
- "messagesender": "MessageSender" | kind=code-symbol | neighbors=[BackendMessageSender, VelocityMessageSender]
- "messagetobyteencoder": "MessageToByteEncoder" | kind=code-symbol | neighbors=[MinecraftFrameEncoder.java, MinecraftFrameEncoder]
- "methodhandle": "MethodHandle" | kind=code-symbol | neighbors=[EmbeddedAuthSession.java, EmbeddedAuthSession]
- "model_bountycontribution": "BountyContribution.java" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/BountyContribution.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, 85d4ed9 Add Data Import/Export feature]
- "model_claimrecord": "ClaimRecord.java" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/ClaimRecord.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, 85d4ed9 Add Data Import/Export feature]
- "model_commonconfig_commonconfig_getconfig": ".getConfig()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/model/CommonConfig.java:L78 | neighbors=[CommonConfig, .reloadConfig()]
- "model_commonconfig_commonconfig_getpath": ".getPath()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/model/CommonConfig.java:L30 | neighbors=[CommonConfig, .registerConfig()]
- "model_commonconfig_commonconfig_registerconfig": ".registerConfig()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/model/CommonConfig.java:L34 | neighbors=[CommonConfig, .getPath()]
- "model_commonconfig_commonconfig_reloadconfig": ".reloadConfig()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/model/CommonConfig.java:L85 | neighbors=[CommonConfig, .getConfig()]
- "model_kit_kit_getclaimactions": ".getClaimActions()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/Kit.java:L112 | neighbors=[Kit, .setDefaults()]
- "model_kit_kit_getcooldown": ".getCooldown()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/Kit.java:L47 | neighbors=[Kit, .setDefaults()]
- "model_kit_kit_getdisplayitemcooldown": ".getDisplayItemCooldown()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/Kit.java:L88 | neighbors=[Kit, .setDefaults()]
- "model_kit_kit_getdisplayitemdefault": ".getDisplayItemDefault()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/Kit.java:L72 | neighbors=[Kit, .setDefaults()]
- "model_kit_kit_getdisplayitemnopermission": ".getDisplayItemNoPermission()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/Kit.java:L80 | neighbors=[Kit, .setDefaults()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-058.json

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
