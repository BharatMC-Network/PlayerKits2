# Node Description Batch 89 of 118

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

- "mcp_package_serena_mcp_server": "serena-mcp-server" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[serena]
- "mcp_package_upstash_context7_mcp": "@upstash/context7-mcp" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[context7]
- "menutype": "MenuType" | kind=code-symbol | neighbors=[BountyMenuHolder]
- "messages_backendmessagesender_backendmessagesender_backendmessagesender": ".BackendMessageSender()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L26 | neighbors=[BackendMessageSender]
- "messages_backendmessagesender_backendmessagesender_getonlineplayercount": ".getOnlinePlayerCount()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L210 | neighbors=[BackendMessageSender]
- "messages_backendmessagesender_backendmessagesender_getonlineplayernames": ".getOnlinePlayerNames()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L217 | neighbors=[BackendMessageSender]
- "messages_backendmessagesender_backendmessagesender_getservername": ".getServerName()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L134 | neighbors=[BackendMessageSender]
- "messages_backendmessagesender_backendmessagesender_isplayeronline": ".isPlayerOnline()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L128 | neighbors=[BackendMessageSender]
- "messages_backendmessagesender_backendmessagesender_sendtoserver": ".sendToServer()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L80 | neighbors=[BackendMessageSender]
- "messages_messagemanager_messagemanager_addmessage": ".addMessage()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/messages/MessageManager.java:L121 | neighbors=[MessageManager]
- "messages_messagemanager_messagemanager_formatmessagewithplaceholderapi": ".formatMessageWithPlaceholderAPI()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageManager.java:L27 | neighbors=[MessageManager]
- "messages_messagemanager_messagemanager_getavailablekeys": ".getAvailableKeys()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/messages/MessageManager.java:L142 | neighbors=[MessageManager]
- "messages_messagemanager_messagemanager_hasmessage": ".hasMessage()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/messages/MessageManager.java:L135 | neighbors=[MessageManager]
- "messages_messagesender_messagesender_broadcastmessage": ".broadcastMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageSender.java:L31 | neighbors=[MessageSender]
- "messages_messagesender_messagesender_broadcastmessages": ".broadcastMessages()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageSender.java:L38 | neighbors=[MessageSender]
- "messages_messagesender_messagesender_getservername": ".getServerName()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageSender.java:L107 | neighbors=[MessageSender]
- "messages_messagesender_messagesender_isplayeronline": ".isPlayerOnline()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageSender.java:L100 | neighbors=[MessageSender]
- "messages_messagesender_messagesender_sendactionbar": ".sendActionBar()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageSender.java:L80 | neighbors=[MessageSender]
- "messages_messagesender_messagesender_senddelayedmessage": ".sendDelayedMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageSender.java:L63 | neighbors=[MessageSender]
- "messages_messagesender_messagesender_senddelayedmessages": ".sendDelayedMessages()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageSender.java:L72 | neighbors=[MessageSender]
- "messages_messagesender_messagesender_sendmessage": ".sendMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageSender.java:L16 | neighbors=[MessageSender]
- "messages_messagesender_messagesender_sendmessages": ".sendMessages()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageSender.java:L24 | neighbors=[MessageSender]
- "messages_messagesender_messagesender_sendtitle": ".sendTitle()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageSender.java:L92 | neighbors=[MessageSender]
- "messages_messagesender_messagesender_sendtoserver": ".sendToServer()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageSender.java:L46 | neighbors=[MessageSender]
- "messages_velocitymessagesender_velocitymessagesender_getservername": ".getServerName()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L266 | neighbors=[VelocityMessageSender]
- "messages_velocitymessagesender_velocitymessagesender_isplayeronline": ".isPlayerOnline()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L261 | neighbors=[VelocityMessageSender]
- "messages_velocitymessagesender_velocitymessagesender_sendactionbar": ".sendActionBar()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L220 | neighbors=[VelocityMessageSender]
- "messages_velocitymessagesender_velocitymessagesender_sendtitle": ".sendTitle()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L234 | neighbors=[VelocityMessageSender]
- "messages_velocitymessagesender_velocitymessagesender_velocitymessagesender": ".VelocityMessageSender()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L44 | neighbors=[VelocityMessageSender]
- "messagesconfigmanager": "MessagesConfigManager" | kind=code-symbol | neighbors=[ConfigsManager]
- "metricsbase": "MetricsBase" | kind=code-symbol | neighbors=[Metrics]
- "migrationmanager": "MigrationManager" | kind=code-symbol | neighbors=[PlayerKits2]
- "model_bounty_bounty_bounty": ".Bounty()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L14 | neighbors=[Bounty]
- "model_bounty_bounty_getamount": ".getAmount()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L33 | neighbors=[Bounty]
- "model_bounty_bounty_getcreatedat": ".getCreatedAt()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L49 | neighbors=[Bounty]
- "model_bounty_bounty_getcreatorname": ".getCreatorName()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L57 | neighbors=[Bounty]
- "model_bounty_bounty_gettargetid": ".getTargetId()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L21 | neighbors=[Bounty]
- "model_bounty_bounty_gettargetkills": ".getTargetKills()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L65 | neighbors=[Bounty]
- "model_bounty_bounty_gettargetname": ".getTargetName()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L25 | neighbors=[Bounty]
- "model_bounty_bounty_getupdatedat": ".getUpdatedAt()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L41 | neighbors=[Bounty]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-088.json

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
