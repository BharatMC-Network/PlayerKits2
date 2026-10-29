# Node Description Batch 126 of 206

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

- "commands_chatcolorcommand_chatcolorcommand_chatcolor": ".chatColor()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/ChatColorCommand.java:L19 | neighbors=[ChatColorCommand]
- "commands_chatcolorcommand_chatcolorcommand_chatcolorcommand": ".ChatColorCommand()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/ChatColorCommand.java:L15 | neighbors=[ChatColorCommand]
- "commands_chatcolorcommand_chatcolorcommand_resetchatcolor": ".resetChatColor()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/ChatColorCommand.java:L47 | neighbors=[ChatColorCommand]
- "commands_chatcolorcommand_chatcolorcommand_setchatcolor": ".setChatColor()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/ChatColorCommand.java:L34 | neighbors=[ChatColorCommand]
- "commands_chatcommands_chatcommands_chatcommands": ".ChatCommands()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/ChatCommands.java:L17 | neighbors=[ChatCommands]
- "commands_chatmanagementcommands_chatmanagementcommands_chatmanagementcommands": ".ChatManagementCommands()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/ChatManagementCommands.java:L18 | neighbors=[ChatManagementCommands]
- "commands_chatmanagementcommands_chatmanagementcommands_lockchat": ".lockChat()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/ChatManagementCommands.java:L22 | neighbors=[ChatManagementCommands]
- "commands_corecommands_corecommands_corecommands": ".CoreCommands()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/CoreCommands.java:L19 | neighbors=[CoreCommands]
- "commands_corecommands_corecommands_debugperms": ".debugPerms()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/CoreCommands.java:L29 | neighbors=[CoreCommands]
- "commands_corecommands_corecommands_settings": ".settings()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/CoreCommands.java:L23 | neighbors=[CoreCommands]
- "commands_corecommands_corecommands_synccommands": ".syncCommands()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/CoreCommands.java:L36 | neighbors=[CoreCommands]
- "commands_cosmeticscommand_cosmeticscommand_cosmetics": ".cosmetics()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/CosmeticsCommand.java:L9 | neighbors=[CosmeticsCommand]
- "commands_cosmeticscommand_cosmeticscommand_killeffects": ".killEffects()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/CosmeticsCommand.java:L19 | neighbors=[CosmeticsCommand]
- "commands_cosmeticscommand_cosmeticscommand_killmessages": ".killMessages()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/CosmeticsCommand.java:L29 | neighbors=[CosmeticsCommand]
- "commands_deluxehubcommand_deluxehubcommand_deluxehubcommand": ".DeluxeHubCommand()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/DeluxeHubCommand.java:L31 | neighbors=[DeluxeHubCommand]
- "commands_deluxehubcommand_deluxehubcommand_main": ".main()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/DeluxeHubCommand.java:L35 | neighbors=[DeluxeHubCommand]
- "commands_deluxehubcommand_deluxehubcommand_tabcomplete": ".tabComplete()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/DeluxeHubCommand.java:L195 | neighbors=[DeluxeHubCommand]
- "commands_dndcommand_dndcommand_dndcommand": ".DndCommand()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/DndCommand.java:L13 | neighbors=[DndCommand]
- "commands_dndcommand_dndcommand_execute": ".execute()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/DndCommand.java:L15 | neighbors=[DndCommand]
- "commands_dndcommand_dndcommand_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/DndCommand.java:L33 | neighbors=[DndCommand]
- "commands_dndcommand_dndcommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/DndCommand.java:L31 | neighbors=[DndCommand]
- "commands_duelcommand_duelcommand_acceptduel": ".acceptDuel()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/DuelCommand.java:L100 | neighbors=[DuelCommand]
- "commands_duelcommand_duelcommand_challengeplayer": ".challengePlayer()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/DuelCommand.java:L72 | neighbors=[DuelCommand]
- "commands_duelcommand_duelcommand_duelcommand": ".DuelCommand()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/DuelCommand.java:L19 | neighbors=[DuelCommand]
- "commands_duelcommand_duelcommand_help": ".help()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/DuelCommand.java:L23 | neighbors=[DuelCommand]
- "commands_duelcommand_duelcommand_leavequeue": ".leaveQueue()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/DuelCommand.java:L111 | neighbors=[DuelCommand]
- "commands_duelcommand_duelcommand_openleaderboard": ".openLeaderboard()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/DuelCommand.java:L117 | neighbors=[DuelCommand]
- "commands_duelcommand_duelcommand_queuematch": ".queueMatch()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/DuelCommand.java:L34 | neighbors=[DuelCommand]
- "commands_duelcommand_duelcommand_rejectduel": ".rejectDuel()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/DuelCommand.java:L105 | neighbors=[DuelCommand]
- "commands_duelcommand_duelcommand_showstats": ".showStats()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/DuelCommand.java:L122 | neighbors=[DuelCommand]
- "commands_economycommands_economycommands_ecobase": ".ecoBase()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/EconomyCommands.java:L223 | neighbors=[EconomyCommands]
- "commands_economycommands_economycommands_ecogive": ".ecoGive()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/EconomyCommands.java:L237 | neighbors=[EconomyCommands]
- "commands_economycommands_economycommands_ecogiveall": ".ecoGiveAll()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/EconomyCommands.java:L315 | neighbors=[EconomyCommands]
- "commands_economycommands_economycommands_ecoinfo": ".ecoInfo()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/EconomyCommands.java:L335 | neighbors=[EconomyCommands]
- "commands_economycommands_economycommands_economycommands": ".EconomyCommands()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/EconomyCommands.java:L17 | neighbors=[EconomyCommands]
- "commands_economycommands_economycommands_ecotake": ".ecoTake()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/EconomyCommands.java:L255 | neighbors=[EconomyCommands]
- "commands_economycommands_economycommands_history": ".history()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/EconomyCommands.java:L351 | neighbors=[EconomyCommands]
- "commands_economycommands_economycommands_pay": ".pay()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/EconomyCommands.java:L103 | neighbors=[EconomyCommands]
- "commands_economycommands_economycommands_paytoggle": ".payToggle()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/EconomyCommands.java:L206 | neighbors=[EconomyCommands]
- "commands_economycommands_economycommands_rollback": ".rollback()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/EconomyCommands.java:L373 | neighbors=[EconomyCommands]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-125.json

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
