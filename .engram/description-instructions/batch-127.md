# Node Description Batch 128 of 206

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

- "commands_historycommand_historycommand_historycommand": ".HistoryCommand()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/HistoryCommand.java:L22 | neighbors=[HistoryCommand]
- "commands_homescommands_homescommands_delhome": ".delHome()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/HomesCommands.java:L108 | neighbors=[HomesCommands]
- "commands_homescommands_homescommands_homescommands": ".HomesCommands()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/HomesCommands.java:L18 | neighbors=[HomesCommands]
- "commands_homescommands_homescommands_phome": ".phome()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/HomesCommands.java:L128 | neighbors=[HomesCommands]
- "commands_homescommands_homescommands_sethome": ".setHome()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/HomesCommands.java:L73 | neighbors=[HomesCommands]
- "commands_homescommands_homescommands_setpublic": ".setPublic()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/HomesCommands.java:L150 | neighbors=[HomesCommands]
- "commands_ignorecommand_ignorecommand_execute": ".execute()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/IgnoreCommand.java:L24 | neighbors=[IgnoreCommand]
- "commands_ignorecommand_ignorecommand_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/IgnoreCommand.java:L76 | neighbors=[IgnoreCommand]
- "commands_ignorecommand_ignorecommand_ignorecommand": ".IgnoreCommand()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/IgnoreCommand.java:L19 | neighbors=[IgnoreCommand]
- "commands_ignorecommand_ignorecommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/IgnoreCommand.java:L70 | neighbors=[IgnoreCommand]
- "commands_ignorelistcommand_ignorelistcommand_execute": ".execute()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/IgnoreListCommand.java:L15 | neighbors=[IgnoreListCommand]
- "commands_ignorelistcommand_ignorelistcommand_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/IgnoreListCommand.java:L39 | neighbors=[IgnoreListCommand]
- "commands_ignorelistcommand_ignorelistcommand_ignorelistcommand": ".IgnoreListCommand()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/IgnoreListCommand.java:L13 | neighbors=[IgnoreListCommand]
- "commands_ignorelistcommand_ignorelistcommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/IgnoreListCommand.java:L37 | neighbors=[IgnoreListCommand]
- "commands_jailcommands_jailcommands_createjail": ".createJail()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/JailCommands.java:L97 | neighbors=[JailCommands]
- "commands_jailcommands_jailcommands_jailcommand": ".jailCommand()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/JailCommands.java:L23 | neighbors=[JailCommands]
- "commands_jailcommands_jailcommands_jailcommands": ".JailCommands()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/JailCommands.java:L19 | neighbors=[JailCommands]
- "commands_jailcommands_jailcommands_jailmenu": ".jailMenu()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/JailCommands.java:L117 | neighbors=[JailCommands]
- "commands_jailcommands_jailcommands_jailwand": ".jailWand()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/JailCommands.java:L85 | neighbors=[JailCommands]
- "commands_jailcommands_jailcommands_setjailspawn": ".setJailSpawn()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/JailCommands.java:L104 | neighbors=[JailCommands]
- "commands_jailcommands_jailcommands_unjailcommand": ".unjailCommand()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/JailCommands.java:L65 | neighbors=[JailCommands]
- "commands_keyallcommand_keyallcommand_keyallcommand": ".KeyallCommand()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/commands/KeyallCommand.java:L13 | neighbors=[KeyallCommand]
- "commands_keyallcommand_keyallcommand_oncommand": ".onCommand()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/commands/KeyallCommand.java:L17 | neighbors=[KeyallCommand]
- "commands_kiteditorcommand_kiteditorcommand_openeditor": ".openEditor()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/KitEditorCommand.java:L10 | neighbors=[KitEditorCommand]
- "commands_kitsavecommand_kitsavecommand_kitsavecommand": ".KitSaveCommand()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/KitSaveCommand.java:L15 | neighbors=[KitSaveCommand]
- "commands_kitsavecommand_kitsavecommand_savekit": ".saveKit()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/KitSaveCommand.java:L19 | neighbors=[KitSaveCommand]
- "commands_lastseencommand_lastseencommand_execute": ".execute()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/LastSeenCommand.java:L16 | neighbors=[LastSeenCommand]
- "commands_lastseencommand_lastseencommand_lastseencommand": ".LastSeenCommand()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/LastSeenCommand.java:L14 | neighbors=[LastSeenCommand]
- "commands_lastseencommand_lastseencommand_leg": ".leg()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/LastSeenCommand.java:L53 | neighbors=[LastSeenCommand]
- "commands_lastseencommand_lastseencommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/LastSeenCommand.java:L47 | neighbors=[LastSeenCommand]
- "commands_leavecommand_leavecommand_leavecommand": ".LeaveCommand()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/LeaveCommand.java:L14 | neighbors=[LeaveCommand]
- "commands_leavecommand_leavecommand_leavematch": ".leaveMatch()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/LeaveCommand.java:L18 | neighbors=[LeaveCommand]
- "commands_linkcommand_linkcommand_execute": ".execute()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/LinkCommand.java:L24 | neighbors=[LinkCommand]
- "commands_linkcommand_linkcommand_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/LinkCommand.java:L93 | neighbors=[LinkCommand]
- "commands_linkcommand_linkcommand_linkcommand": ".LinkCommand()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/LinkCommand.java:L20 | neighbors=[LinkCommand]
- "commands_lobbycommand_lobbycommand_lobby": ".lobby()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/LobbyCommand.java:L23 | neighbors=[LobbyCommand]
- "commands_lobbycommand_lobbycommand_lobbycommand": ".LobbyCommand()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/LobbyCommand.java:L19 | neighbors=[LobbyCommand]
- "commands_lobbyitemcommand_lobbyitemcommand_clear": ".clear()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/LobbyItemCommand.java:L55 | neighbors=[LobbyItemCommand]
- "commands_lobbyitemcommand_lobbyitemcommand_lobbyitemcommand": ".LobbyItemCommand()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/LobbyItemCommand.java:L18 | neighbors=[LobbyItemCommand]
- "commands_lobbyitemcommand_lobbyitemcommand_setitem": ".setItem()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/LobbyItemCommand.java:L22 | neighbors=[LobbyItemCommand]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-127.json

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
