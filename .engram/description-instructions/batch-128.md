# Node Description Batch 129 of 206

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

- "commands_mailcommand_mailcommand_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/MailCommand.java:L135 | neighbors=[MailCommand]
- "commands_mailcommand_mailcommand_mailcommand": ".MailCommand()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/MailCommand.java:L19 | neighbors=[MailCommand]
- "commands_mailcommand_mailcommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/MailCommand.java:L124 | neighbors=[MailCommand]
- "commands_mailcommands_mailcommands_clearmail": ".clearMail()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/MailCommands.java:L67 | neighbors=[MailCommands]
- "commands_mailcommands_mailcommands_mailcommands": ".MailCommands()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/MailCommands.java:L21 | neighbors=[MailCommands]
- "commands_mailcommands_mailcommands_readmail": ".readMail()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/MailCommands.java:L44 | neighbors=[MailCommands]
- "commands_mailcommands_mailcommands_sendmail": ".sendMail()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/MailCommands.java:L25 | neighbors=[MailCommands]
- "commands_mentionscommand_mentionscommand_mentionscommand": ".MentionsCommand()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/MentionsCommand.java:L14 | neighbors=[MentionsCommand]
- "commands_mentionscommand_mentionscommand_togglementions": ".toggleMentions()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/MentionsCommand.java:L18 | neighbors=[MentionsCommand]
- "commands_messagecommands_messagecommands_ignore": ".ignore()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/MessageCommands.java:L120 | neighbors=[MessageCommands]
- "commands_messagecommands_messagecommands_messagecommands": ".MessageCommands()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/MessageCommands.java:L24 | neighbors=[MessageCommands]
- "commands_messagecommands_messagecommands_msgtoggle": ".msgToggle()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/MessageCommands.java:L159 | neighbors=[MessageCommands]
- "commands_messagecommands_messagecommands_socialspy": ".socialSpy()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/MessageCommands.java:L145 | neighbors=[MessageCommands]
- "commands_misccommand_misccommand_fly": ".fly()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/MiscCommand.java:L20 | neighbors=[MiscCommand]
- "commands_misccommand_misccommand_ping": ".ping()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/MiscCommand.java:L12 | neighbors=[MiscCommand]
- "commands_misccommand_misccommand_spawn": ".spawn()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/MiscCommand.java:L30 | neighbors=[MiscCommand]
- "commands_misccommand_misccommand_trim": ".trim()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/MiscCommand.java:L36 | neighbors=[MiscCommand]
- "commands_msgcommand_msgcommand_execute": ".execute()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/MsgCommand.java:L18 | neighbors=[MsgCommand]
- "commands_msgcommand_msgcommand_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/MsgCommand.java:L43 | neighbors=[MsgCommand]
- "commands_msgcommand_msgcommand_msgcommand": ".MsgCommand()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/MsgCommand.java:L14 | neighbors=[MsgCommand]
- "commands_msgcommand_msgcommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/MsgCommand.java:L34 | neighbors=[MsgCommand]
- "commands_namecolorcommand_namecolorcommand_namecolor": ".nameColor()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/NameColorCommand.java:L21 | neighbors=[NameColorCommand]
- "commands_namecolorcommand_namecolorcommand_namecolorcommand": ".NameColorCommand()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/NameColorCommand.java:L17 | neighbors=[NameColorCommand]
- "commands_namecolorcommand_namecolorcommand_resetnamecolor": ".resetNameColor()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/NameColorCommand.java:L45 | neighbors=[NameColorCommand]
- "commands_namecolorcommand_namecolorcommand_setnamecolor": ".setNameColor()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/NameColorCommand.java:L31 | neighbors=[NameColorCommand]
- "commands_networkcommand_networkcommand_network": ".network()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/NetworkCommand.java:L22 | neighbors=[NetworkCommand]
- "commands_networkcommand_networkcommand_networkcommand": ".NetworkCommand()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/NetworkCommand.java:L18 | neighbors=[NetworkCommand]
- "commands_nickcommand_nickcommand_nick": ".nick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/NickCommand.java:L19 | neighbors=[NickCommand]
- "commands_nickcommand_nickcommand_nickcommand": ".NickCommand()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/NickCommand.java:L15 | neighbors=[NickCommand]
- "commands_nickcommand_nickcommand_unnick": ".unnick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/NickCommand.java:L78 | neighbors=[NickCommand]
- "commands_nightvisioncommand_nightvisioncommand_nightvision": ".nightVision()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/NightVisionCommand.java:L17 | neighbors=[NightVisionCommand]
- "commands_nightvisioncommand_nightvisioncommand_nightvisioncommand": ".NightVisionCommand()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/NightVisionCommand.java:L13 | neighbors=[NightVisionCommand]
- "commands_ordercommand_ordercommand_oncommand": ".onCommand()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/commands/OrderCommand.java:L18 | neighbors=[OrderCommand]
- "commands_ordercommand_ordercommand_ordercommand": ".OrderCommand()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/commands/OrderCommand.java:L14 | neighbors=[OrderCommand]
- "commands_ordertabcompleter_ordertabcompleter_ontabcomplete": ".onTabComplete()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/commands/OrderTabCompleter.java:L16 | neighbors=[OrderTabCompleter]
- "commands_parkourcommand_parkourcommand_ondefault": ".onDefault()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/ParkourCommand.java:L26 | neighbors=[ParkourCommand]
- "commands_parkourcommand_parkourcommand_onstatus": ".onStatus()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/ParkourCommand.java:L38 | neighbors=[ParkourCommand]
- "commands_parkourcommand_parkourcommand_parkourcommand": ".ParkourCommand()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/ParkourCommand.java:L22 | neighbors=[ParkourCommand]
- "commands_partycommand_partycommand_announce": ".announce()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/PartyCommand.java:L65 | neighbors=[PartyCommand]
- "commands_partycommand_partycommand_create": ".create()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/PartyCommand.java:L28 | neighbors=[PartyCommand]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-128.json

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
