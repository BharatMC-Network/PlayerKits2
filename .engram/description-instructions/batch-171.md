# Node Description Batch 172 of 206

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

- "matchmaking_queuedplayer_queuedplayer_queuedplayer": ".QueuedPlayer()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/matchmaking/QueuedPlayer.java:L15 | neighbors=[QueuedPlayer]
- "matchmaking_queuemanager_queuemanager_addplayertoqueue": ".addPlayerToQueue()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/matchmaking/QueueManager.java:L42 | neighbors=[QueueManager]
- "matchmaking_queuemanager_queuemanager_getentry": ".getEntry()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/matchmaking/QueueManager.java:L104 | neighbors=[QueueManager]
- "matchmaking_queuemanager_queuemanager_getqueuecount": ".getQueueCount()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/matchmaking/QueueManager.java:L94 | neighbors=[QueueManager]
- "matchmaking_queuemanager_queuemanager_isqueuing": ".isQueuing()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/matchmaking/QueueManager.java:L99 | neighbors=[QueueManager]
- "matchmaking_rematchmanager_rematchmanager_clear": ".clear()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/matchmaking/RematchManager.java:L63 | neighbors=[RematchManager]
- "matchmaking_rematchmanager_rematchmanager_getlastmode": ".getLastMode()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/matchmaking/RematchManager.java:L55 | neighbors=[RematchManager]
- "matchmaking_rematchmanager_rematchmanager_getlastranked": ".getLastRanked()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/matchmaking/RematchManager.java:L59 | neighbors=[RematchManager]
- "matchmaking_rematchmanager_rematchmanager_hasrequested": ".hasRequested()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/matchmaking/RematchManager.java:L51 | neighbors=[RematchManager]
- "matchmaking_rematchmanager_rematchmanager_rematchmanager": ".RematchManager()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/matchmaking/RematchManager.java:L19 | neighbors=[RematchManager]
- "matchmaking_rematchmanager_rematchmanager_requestrematch": ".requestRematch()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/matchmaking/RematchManager.java:L37 | neighbors=[RematchManager]
- "matchmaking_rematchmanager_rematchmanager_storematchresult": ".storeMatchResult()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/matchmaking/RematchManager.java:L27 | neighbors=[RematchManager]
- "mcp_command_docker": "docker" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[docker]
- "mcp_command_uvx": "uvx" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[serena]
- "mcp_package_alioshr_memory_bank_mcp": "@alioshr/memory-bank-mcp" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[memory-bank]
- "mcp_package_mcp_remote": "mcp-remote" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[StitchMCP]
- "mcp_package_modelcontextprotocol_server_filesystem": "@modelcontextprotocol/server-filesystem" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[filesystem]
- "mcp_package_modelcontextprotocol_server_github": "@modelcontextprotocol/server-github" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[github]
- "mcp_package_modelcontextprotocol_server_postgres": "@modelcontextprotocol/server-postgres" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[postgres]
- "mcp_package_modelcontextprotocol_server_puppeteer": "@modelcontextprotocol/server-puppeteer" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[puppeteer]
- "mcp_package_modelcontextprotocol_server_sequential_thinking": "@modelcontextprotocol/server-sequential-thinking" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[sequential-thinking]
- "mcp_package_playwright_mcp": "@playwright/mcp" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[playwright]
- "mcp_package_serena_mcp_server": "serena-mcp-server" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[serena]
- "mcp_package_upstash_context7_mcp": "@upstash/context7-mcp" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[context7]
- "menutype": "MenuType" | kind=code-symbol | neighbors=[BountyMenuHolder]
- "messages_backendmessagesender_backendmessagesender_backendmessagesender": ".BackendMessageSender()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L26 | neighbors=[BackendMessageSender]
- "messages_backendmessagesender_backendmessagesender_getonlineplayercount": ".getOnlinePlayerCount()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L210 | neighbors=[BackendMessageSender]
- "messages_backendmessagesender_backendmessagesender_getonlineplayernames": ".getOnlinePlayerNames()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L217 | neighbors=[BackendMessageSender]
- "messages_backendmessagesender_backendmessagesender_getservername": ".getServerName()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L134 | neighbors=[BackendMessageSender]
- "messages_backendmessagesender_backendmessagesender_isplayeronline": ".isPlayerOnline()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L128 | neighbors=[BackendMessageSender]
- "messages_backendmessagesender_backendmessagesender_sendtoserver": ".sendToServer()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L80 | neighbors=[BackendMessageSender]
- "messages_messagemanager_messagemanager_addmessage": ".addMessage()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/messages/MessageManager.java:L121 | neighbors=[MessageManager]
- "messages_messagemanager_messagemanager_formatmessagewithplaceholderapi": ".formatMessageWithPlaceholderAPI()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageManager.java:L27 | neighbors=[MessageManager]
- "messages_messagemanager_messagemanager_getavailablekeys": ".getAvailableKeys()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/messages/MessageManager.java:L142 | neighbors=[MessageManager]
- "messages_messagemanager_messagemanager_hasmessage": ".hasMessage()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/messages/MessageManager.java:L135 | neighbors=[MessageManager]
- "messages_messagesender_messagesender_broadcastmessage": ".broadcastMessage()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageSender.java:L31 | neighbors=[MessageSender]
- "messages_messagesender_messagesender_broadcastmessages": ".broadcastMessages()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageSender.java:L38 | neighbors=[MessageSender]
- "messages_messagesender_messagesender_getservername": ".getServerName()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageSender.java:L107 | neighbors=[MessageSender]
- "messages_messagesender_messagesender_isplayeronline": ".isPlayerOnline()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageSender.java:L100 | neighbors=[MessageSender]
- "messages_messagesender_messagesender_sendactionbar": ".sendActionBar()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageSender.java:L80 | neighbors=[MessageSender]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-171.json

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
