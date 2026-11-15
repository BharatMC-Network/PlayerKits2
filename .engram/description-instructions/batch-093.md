# Node Description Batch 94 of 126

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

- "managers_migrationmanager_migrationmanager_migrationmanager": ".MigrationManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/MigrationManager.java:L21 | neighbors=[MigrationManager]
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
- "managers_verifymanager_verifymanager_sendverification": ".sendVerification()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/VerifyManager.java:L27 | neighbors=[VerifyManager]
- "managers_verifymanager_verifymanager_verifymanager": ".VerifyManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/VerifyManager.java:L21 | neighbors=[VerifyManager]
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

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-093.json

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
