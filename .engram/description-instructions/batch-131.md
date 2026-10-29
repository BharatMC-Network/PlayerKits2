# Node Description Batch 132 of 206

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

- "commands_staffcommands_staffcommands_tpall": ".tpAll()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/StaffCommands.java:L315 | neighbors=[StaffCommands]
- "commands_staffcommands_staffcommands_tphere": ".tpHere()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/StaffCommands.java:L306 | neighbors=[StaffCommands]
- "commands_staffcommands_staffcommands_unfreeze": ".unfreeze()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/StaffCommands.java:L388 | neighbors=[StaffCommands]
- "commands_staffcommands_staffcommands_vanish": ".vanish()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/StaffCommands.java:L48 | neighbors=[StaffCommands]
- "commands_staffcommands_staffcommands_walkspeed": ".walkSpeed()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/StaffCommands.java:L109 | neighbors=[StaffCommands]
- "commands_staffcommands_staffcommands_whois": ".whois()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/StaffCommands.java:L555 | neighbors=[StaffCommands]
- "commands_staffproofcommand_staffproofcommand_oncommand": ".onCommand()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/StaffProofCommand.java:L44 | neighbors=[StaffProofCommand]
- "commands_staffproofcommand_staffproofcommand_ontabcomplete": ".onTabComplete()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/StaffProofCommand.java:L154 | neighbors=[StaffProofCommand]
- "commands_staffproofcommand_staffproofcommand_staffproofcommand": ".StaffProofCommand()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/StaffProofCommand.java:L35 | neighbors=[StaffProofCommand]
- "commands_statscommand_statscommand_showstats": ".showStats()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/StatsCommand.java:L19 | neighbors=[StatsCommand]
- "commands_statscommand_statscommand_statscommand": ".StatsCommand()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/StatsCommand.java:L15 | neighbors=[StatsCommand]
- "commands_statuscommand_statuscommand_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/StatusCommand.java:L65 | neighbors=[StatusCommand]
- "commands_statuscommand_statuscommand_statuscommand": ".StatusCommand()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/StatusCommand.java:L14 | neighbors=[StatusCommand]
- "commands_statuscommand_statuscommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/StatusCommand.java:L59 | neighbors=[StatusCommand]
- "commands_tagscommand_tagscommand_resettag": ".resetTag()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TagsCommand.java:L44 | neighbors=[TagsCommand]
- "commands_tagscommand_tagscommand_settag": ".setTag()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TagsCommand.java:L30 | neighbors=[TagsCommand]
- "commands_tagscommand_tagscommand_tags": ".tags()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TagsCommand.java:L20 | neighbors=[TagsCommand]
- "commands_tagscommand_tagscommand_tagscommand": ".TagsCommand()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TagsCommand.java:L16 | neighbors=[TagsCommand]
- "commands_teamcommands_teamcommands_accept": ".accept()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L254 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_adminforcedisband": ".adminForceDisband()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L1074 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_adminforcejoin": ".adminForceJoin()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L1087 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_admininspect": ".adminInspect()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L1043 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_adminsendmail": ".adminSendMail()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L1055 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_adminsetbalance": ".adminSetBalance()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L1127 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_adminsetleader": ".adminSetLeader()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L1109 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_ally": ".ally()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L884 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_allyaccept": ".allyAccept()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L935 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_allychat": ".allychat()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L85 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_allydeny": ".allyDeny()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L974 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_allylist": ".allyList()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L1017 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_allyremove": ".allyRemove()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L994 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_chat": ".chat()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L148 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_color": ".color()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L858 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_create": ".create()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L175 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_delhome": ".delhome()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L473 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_delwarp": ".delwarp()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L563 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_demote": ".demote()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L655 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_deny": ".deny()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L288 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_deposit": ".deposit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L782 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_description": ".description()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L685 | neighbors=[TeamCommands]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-131.json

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
