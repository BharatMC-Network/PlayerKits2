# Node Description Batch 124 of 206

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

- "color_iridiumcolorapi_iridiumcolorapi_stripcolorformatting": ".stripColorFormatting()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/color/IridiumColorAPI.java:L160 | neighbors=[IridiumColorAPI]
- "combattagmanager": "CombatTagManager" | kind=code-symbol | neighbors=[BharatPVP]
- "command_authcommand_authcommand_authcommand": ".AuthCommand()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L17 | neighbors=[AuthCommand]
- "command_authcommand_authcommand_findserver": ".findServer()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L1022 | neighbors=[AuthCommand]
- "command_authcommand_authcommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L26 | neighbors=[AuthCommand]
- "command_baseauthcommand_baseauthcommand_baseauthcommand": ".BaseAuthCommand()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/BaseAuthCommand.java:L17 | neighbors=[BaseAuthCommand]
- "command_baseauthcommand_baseauthcommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/BaseAuthCommand.java:L62 | neighbors=[BaseAuthCommand]
- "command_bountycommand_bountycommand_bountycommand": ".BountyCommand()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L31 | neighbors=[BountyCommand]
- "command_coinflipcommand_coinflipcommand_coinflipcommand": ".CoinFlipCommand()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/command/CoinFlipCommand.java:L25 | neighbors=[CoinFlipCommand]
- "command_coinflipcommand_coinflipcommand_ontabcomplete": ".onTabComplete()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/command/CoinFlipCommand.java:L105 | neighbors=[CoinFlipCommand]
- "command_commandmanager_commandmanager_commandmanager": ".CommandManager()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/CommandManager.java:L30 | neighbors=[CommandManager]
- "command_commandmanager_commandmanager_execute": ".execute()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/CommandManager.java:L59 | neighbors=[CommandManager]
- "command_commandmanager_commandmanager_getcustomcommands": ".getCustomCommands()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/CommandManager.java:L148 | neighbors=[CommandManager]
- "command_commandmanager_commandmanager_getsuggestions": ".getSuggestions()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/CommandManager.java:L63 | neighbors=[CommandManager]
- "command_commandmanager_commandmanager_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/CommandManager.java:L139 | neighbors=[CommandManager]
- "command_customcommand_customcommand_addaliases": ".addAliases()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/CustomCommand.java:L18 | neighbors=[CustomCommand]
- "command_customcommand_customcommand_customcommand": ".CustomCommand()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/CustomCommand.java:L12 | neighbors=[CustomCommand]
- "command_customcommand_customcommand_getactions": ".getActions()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/CustomCommand.java:L34 | neighbors=[CustomCommand]
- "command_customcommand_customcommand_getaliases": ".getAliases()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/CustomCommand.java:L30 | neighbors=[CustomCommand]
- "command_customcommand_customcommand_getpermission": ".getPermission()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/CustomCommand.java:L22 | neighbors=[CustomCommand]
- "command_customcommand_customcommand_setpermission": ".setPermission()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/CustomCommand.java:L26 | neighbors=[CustomCommand]
- "command_customcommandhandler_customcommandhandler_customcommandhandler": ".CustomCommandHandler()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/CustomCommandHandler.java:L15 | neighbors=[CustomCommandHandler]
- "command_customcommandhandler_customcommandhandler_getcommands": ".getCommands()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/CustomCommandHandler.java:L35 | neighbors=[CustomCommandHandler]
- "command_customcommandhandler_customcommandhandler_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/CustomCommandHandler.java:L30 | neighbors=[CustomCommandHandler]
- "command_customcommandhandler_customcommandhandler_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/CustomCommandHandler.java:L19 | neighbors=[CustomCommandHandler]
- "command_customcommandloader_customcommandloader_customcommandloader": ".CustomCommandLoader()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/CustomCommandLoader.java:L14 | neighbors=[CustomCommandLoader]
- "command_customcommandloader_customcommandloader_ondefault": ".onDefault()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/CustomCommandLoader.java:L18 | neighbors=[CustomCommandLoader]
- "command_usercommandrouter_usercommandrouter_execute": ".execute()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/UserCommandRouter.java:L41 | neighbors=[UserCommandRouter]
- "command_usercommandrouter_usercommandrouter_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/UserCommandRouter.java:L36 | neighbors=[UserCommandRouter]
- "command_usercommandrouter_usercommandrouter_suggest": ".suggest()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/UserCommandRouter.java:L50 | neighbors=[UserCommandRouter]
- "command_usercommandrouter_usercommandrouter_usercommandrouter": ".UserCommandRouter()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/UserCommandRouter.java:L15 | neighbors=[UserCommandRouter]
- "commandguardmanager": "CommandGuardManager" | kind=code-symbol | neighbors=[BharatCore]
- "commands_admincommand_admincommand_admincommand": ".AdminCommand()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/AdminCommand.java:L18 | neighbors=[AdminCommand]
- "commands_admincommand_admincommand_help": ".help()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/AdminCommand.java:L22 | neighbors=[AdminCommand]
- "commands_admincommand_admincommand_opencosmetics": ".openCosmetics()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/AdminCommand.java:L68 | neighbors=[AdminCommand]
- "commands_admincommand_admincommand_openranked": ".openRanked()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/AdminCommand.java:L63 | neighbors=[AdminCommand]
- "commands_admincommand_admincommand_openunranked": ".openUnranked()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/AdminCommand.java:L58 | neighbors=[AdminCommand]
- "commands_admincommand_admincommand_setkiteditor": ".setKitEditor()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/AdminCommand.java:L50 | neighbors=[AdminCommand]
- "commands_admincommand_admincommand_setleaderboard": ".setLeaderboard()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/AdminCommand.java:L87 | neighbors=[AdminCommand]
- "commands_admincommand_admincommand_setlobby": ".setLobby()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/AdminCommand.java:L34 | neighbors=[AdminCommand]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-123.json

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
