# Node Description Batch 40 of 206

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

- "utils_teamgui_teamgui_openbedrockmailbox": ".openBedrockMailbox()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L1583 | neighbors=[TeamGUI, .openTeamInfo(), .getInventory(), .getType(), .openMailbox()]
- "utils_teamgui_teamgui_openbedrockmemberlist": ".openBedrockMemberList()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L434 | neighbors=[TeamGUI, .openMemberManager(), .openTeamInfo(), .openBedrockMemberManager(), .openBedrockTeamInfo()]
- "utils_teamgui_teamgui_openbedrockmembermanager": ".openBedrockMemberManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L1679 | neighbors=[TeamGUI, .openBedrockMemberList(), .openBedrockTransferConfirm(), .openMemberStats(), .openMemberManager()]
- "utils_teamgui_teamgui_openbedrockteamhomes": ".openBedrockTeamHomes()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L1452 | neighbors=[TeamGUI, .openBedrockManageHome(), .openBedrockSetHomeName(), .openTeamInfo(), .openTeamHomes()]
- "utils_teamgui_teamgui_openbedrockteamwarps": ".openBedrockTeamWarps()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L1365 | neighbors=[TeamGUI, .openBedrockManageWarp(), .openBedrockSetWarpName(), .openTeamInfo(), .openTeamWarps()]
- "utils_teamgui_teamgui_openmembermanager": ".openMemberManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L1070 | neighbors=[TeamGUI, .openBedrockMemberList(), .createItem(), .createPlayerHead(), .openBedrockMemberManager()]
- "utils_teamgui_teamgui_openmemberstats": ".openMemberStats()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L1021 | neighbors=[TeamGUI, .openBedrockMemberManager(), .createItem(), .createPlayerHead(), .openBedrockMemberStats()]
- "utils_teamgui_teamgui_openteamallies": ".openTeamAllies()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L534 | neighbors=[TeamGUI, .openBedrockTeamInfo(), .createItem(), .createPlayerHead(), .openBedrockTeamAllies()]
- "utils_teamgui_teamgui_openteamprogression": ".openTeamProgression()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L705 | neighbors=[TeamGUI, .openBedrockConfirmPurchase(), .openBedrockTeamInfo(), .openBedrockTeamProgression(), .createItem()]
- "utils_teamgui_teamgui_openteamtop": ".openTeamTop()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/utils/TeamGUI.java:L676 | neighbors=[TeamGUI, .openBedrockNoTeamGUI(), .createItem(), .createPlayerHead(), .openBedrockTeamTop()]
- "validation_commandvalidator_validationresult": "ValidationResult" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/validation/CommandValidator.java:L179 | neighbors=[CommandValidator.java, .getMessage(), .isValid(), .toString(), .ValidationResult()]
- "velocity_votecommand": "VoteCommand.java" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteCommand.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, NamedTextColor, SimpleCommand, VoteCommand]
- "velocity_websocketclient_websocketclient_broadcastmessage": ".broadcastMessage()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/WebSocketClient.java:L378 | neighbors=[WebSocketClient, .sendMessage(), .handleVotePartyReached(), .handleVotePartyUpdate(), .handleVoteReceived()]
- "velocity_websocketclient_websocketclient_handlevotepartyreached": ".handleVotePartyReached()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/WebSocketClient.java:L345 | neighbors=[WebSocketClient, .handleMessage(), .broadcastActionBar(), .broadcastMessage(), .broadcastTitle()]
- "velocity_websocketclient_websocketclient_sendmessage": ".sendMessage()" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/WebSocketClient.java:L196 | neighbors=[WebSocketClient, .broadcastMessage(), .handleMessage(), .sendStatus(), .startHeartbeat()]
- "version": "Version" | kind=code-symbol | neighbors=[DeluxeHubPlugin.java, DeluxeHubPlugin, ConfigMigrator, VersionMigration, NMSManager]
- "versions_nmsmanager_nmsmanager_serverversiongreaterequalthan": ".serverVersionGreaterEqualThan()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/versions/NMSManager.java:L408 | neighbors=[NMSManager, .getTagStringItem(), .NMSManager(), .removeTagItem(), .setTagStringItem()]
- "wallet_bmccoinapiclient": "BMCCoinApiClient.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/wallet/BMCCoinApiClient.java:L1 | neighbors=[8020bf4 feat(core): implement vanish pr…, BharatCore, HttpClient, JsonObject, BMCCoinApiClient]
- "wrappedtask": "WrappedTask" | kind=code-symbol | neighbors=[BroadcastManager.java, BroadcastManager, PinataManager, BharatSync, SaveTask]
- "action_action": "Action.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/Action.java:L1 | neighbors=[Action, DeluxeHubPlugin, Player, e77f6ba Permanent backup of BharatMC V5…]
- "action_actionmanager": "ActionManager.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/ActionManager.java:L1 | neighbors=[ActionManager, DeluxeHubPlugin, Player, e77f6ba Permanent backup of BharatMC V5…]
- "actions_actionbaraction_actionbaraction": "ActionbarAction" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/ActionbarAction.java:L9 | neighbors=[ActionbarAction.java, Action, .execute(), .getIdentifier()]
- "actions_broadcastmessageaction_broadcastmessageaction": "BroadcastMessageAction" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/BroadcastMessageAction.java:L9 | neighbors=[BroadcastMessageAction.java, Action, .execute(), .getIdentifier()]
- "actions_closeinventoryaction_closeinventoryaction": "CloseInventoryAction" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/CloseInventoryAction.java:L7 | neighbors=[CloseInventoryAction.java, Action, .execute(), .getIdentifier()]
- "actions_commandaction_commandaction": "CommandAction" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/CommandAction.java:L7 | neighbors=[CommandAction.java, Action, .execute(), .getIdentifier()]
- "actions_consolecommandaction_consolecommandaction": "ConsoleCommandAction" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/ConsoleCommandAction.java:L8 | neighbors=[ConsoleCommandAction.java, Action, .execute(), .getIdentifier()]
- "actions_gamemodeaction_gamemodeaction": "GamemodeAction" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/GamemodeAction.java:L9 | neighbors=[GamemodeAction.java, Action, .execute(), .getIdentifier()]
- "actions_menuaction_menuaction": "MenuAction" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/MenuAction.java:L8 | neighbors=[MenuAction.java, Action, .execute(), .getIdentifier()]
- "actions_messageaction_messageaction": "MessageAction" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/MessageAction.java:L8 | neighbors=[MessageAction.java, Action, .execute(), .getIdentifier()]
- "actions_potioneffectaction_potioneffectaction": "PotionEffectAction" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/PotionEffectAction.java:L9 | neighbors=[PotionEffectAction.java, Action, .execute(), .getIdentifier()]
- "actions_proxyaction_proxyaction": "ProxyAction" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/ProxyAction.java:L9 | neighbors=[ProxyAction.java, Action, .execute(), .getIdentifier()]
- "actions_soundaction_soundaction": "SoundAction" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/SoundAction.java:L10 | neighbors=[SoundAction.java, Action, .execute(), .getIdentifier()]
- "actions_titleaction_titleaction": "TitleAction" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/action/actions/TitleAction.java:L8 | neighbors=[TitleAction.java, Action, .execute(), .getIdentifier()]
- "agents_mcp_mcp_server_context7": "context7" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[mcp.json, CONTEXT7_API_KEY, npx, @upstash/context7-mcp]
- "agents_mcp_mcp_server_github": "github" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[mcp.json, GITHUB_PERSONAL_ACCESS_TOKEN, npx, @modelcontextprotocol/server-github]
- "agents_mcp_mcp_server_memory_bank": "memory-bank" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[mcp.json, MEMORY_BANK_ROOT, npx, @alioshr/memory-bank-mcp]
- "api_bharatloginapi_bharatloginapi": "BharatLoginAPI" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginAPI.java:L6 | neighbors=[BharatLoginAPI.java, .get(), .setProvider(), BharatLoginProvider]
- "api_bharatmcapi": "BharatMCAPI.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/api/BharatMCAPI.java:L1 | neighbors=[BharatMCAPI, Player, 8020bf4 feat(core): implement vanish pr…, e77f6ba Permanent backup of BharatMC V5…]
- "api_bharatmcapi_bharatmcapi": "BharatMCAPI" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/api/BharatMCAPI.java:L11 | neighbors=[BharatMCAPI.java, .getBalance(), .giveCoins(), .takeCoins()]
- "api_socialapiclient_socialapiclient_delete": ".delete()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L389 | neighbors=[SocialApiClient, .signRequest(), .removeFriend(), .unblockPlayer()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-039.json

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
