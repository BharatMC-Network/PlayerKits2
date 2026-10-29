# Node Description Batch 127 of 206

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

- "commands_emojicommands_emojicommands_emojicommands": ".EmojiCommands()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/EmojiCommands.java:L18 | neighbors=[EmojiCommands]
- "commands_emojicommands_emojicommands_listemojis": ".listEmojis()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/EmojiCommands.java:L22 | neighbors=[EmojiCommands]
- "commands_emojicommands_emojicommands_showemojiinfo": ".showEmojiInfo()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/EmojiCommands.java:L68 | neighbors=[EmojiCommands]
- "commands_emotecommand_emotecommand_emotecommand": ".EmoteCommand()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/EmoteCommand.java:L31 | neighbors=[EmoteCommand]
- "commands_emotecommand_emotecommand_execute": ".execute()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/EmoteCommand.java:L33 | neighbors=[EmoteCommand]
- "commands_emotecommand_emotecommand_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/EmoteCommand.java:L121 | neighbors=[EmoteCommand]
- "commands_emotecommand_emotecommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/EmoteCommand.java:L106 | neighbors=[EmoteCommand]
- "commands_entitycommands_entitycommands_entitycommands": ".EntityCommands()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/EntityCommands.java:L19 | neighbors=[EntityCommands]
- "commands_entitycommands_entitycommands_killall": ".killAll()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/EntityCommands.java:L23 | neighbors=[EntityCommands]
- "commands_ffacommand_ffacommand_ffacommand": ".FFACommand()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/FFACommand.java:L17 | neighbors=[FFACommand]
- "commands_filtercommand_filtercommand_addwhitelist": ".addWhitelist()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/FilterCommand.java:L70 | neighbors=[FilterCommand]
- "commands_filtercommand_filtercommand_addword": ".addWord()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/FilterCommand.java:L25 | neighbors=[FilterCommand]
- "commands_filtercommand_filtercommand_filtercommand": ".FilterCommand()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/FilterCommand.java:L21 | neighbors=[FilterCommand]
- "commands_filtercommand_filtercommand_listwhitelist": ".listWhitelist()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/FilterCommand.java:L94 | neighbors=[FilterCommand]
- "commands_filtercommand_filtercommand_listwords": ".listWords()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/FilterCommand.java:L49 | neighbors=[FilterCommand]
- "commands_filtercommand_filtercommand_removewhitelist": ".removeWhitelist()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/FilterCommand.java:L82 | neighbors=[FilterCommand]
- "commands_filtercommand_filtercommand_removeword": ".removeWord()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/FilterCommand.java:L37 | neighbors=[FilterCommand]
- "commands_fircommand_fircommand_fircommand": ".FirCommand()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/commands/FirCommand.java:L17 | neighbors=[FirCommand]
- "commands_fircommand_fircommand_registerfir": ".registerFir()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/commands/FirCommand.java:L29 | neighbors=[FirCommand]
- "commands_fircommand_fircommand_setstation": ".setStation()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/commands/FirCommand.java:L22 | neighbors=[FirCommand]
- "commands_flycommand_flycommand_addtime": ".addTime()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/FlyCommand.java:L65 | neighbors=[FlyCommand]
- "commands_flycommand_flycommand_fly": ".fly()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/FlyCommand.java:L22 | neighbors=[FlyCommand]
- "commands_flycommand_flycommand_flycommand": ".FlyCommand()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/FlyCommand.java:L31 | neighbors=[FlyCommand]
- "commands_flycommand_flycommand_handlequit": ".handleQuit()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/FlyCommand.java:L35 | neighbors=[FlyCommand]
- "commands_flycommand_flycommand_info": ".info()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/FlyCommand.java:L101 | neighbors=[FlyCommand]
- "commands_flycommand_flycommand_resetdaily": ".resetDaily()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/FlyCommand.java:L143 | neighbors=[FlyCommand]
- "commands_flycommand_flycommand_settime": ".setTime()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/FlyCommand.java:L83 | neighbors=[FlyCommand]
- "commands_friendcommand_friendcommand_friendcommand": ".FriendCommand()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/FriendCommand.java:L22 | neighbors=[FriendCommand]
- "commands_friendcommand_friendcommand_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/FriendCommand.java:L261 | neighbors=[FriendCommand]
- "commands_friendcommand_friendcommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/FriendCommand.java:L250 | neighbors=[FriendCommand]
- "commands_glowcommand_glowcommand_glow": ".glow()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/GlowCommand.java:L22 | neighbors=[GlowCommand]
- "commands_glowcommand_glowcommand_glowcommand": ".GlowCommand()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/GlowCommand.java:L18 | neighbors=[GlowCommand]
- "commands_glowcommand_glowcommand_resetglow": ".resetGlow()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/GlowCommand.java:L70 | neighbors=[GlowCommand]
- "commands_glowcommand_glowcommand_setglow": ".setGlow()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/GlowCommand.java:L57 | neighbors=[GlowCommand]
- "commands_godadmincommand_godadmincommand_addtime": ".addTime()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/GodAdminCommand.java:L24 | neighbors=[GodAdminCommand]
- "commands_godadmincommand_godadmincommand_checktime": ".checkTime()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/GodAdminCommand.java:L68 | neighbors=[GodAdminCommand]
- "commands_godadmincommand_godadmincommand_godadmincommand": ".GodAdminCommand()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/GodAdminCommand.java:L20 | neighbors=[GodAdminCommand]
- "commands_godadmincommand_godadmincommand_removetime": ".removeTime()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/GodAdminCommand.java:L39 | neighbors=[GodAdminCommand]
- "commands_godadmincommand_godadmincommand_settime": ".setTime()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/GodAdminCommand.java:L53 | neighbors=[GodAdminCommand]
- "commands_helpcommand_helpcommand_helpcommand": ".HelpCommand()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/HelpCommand.java:L16 | neighbors=[HelpCommand]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-126.json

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
