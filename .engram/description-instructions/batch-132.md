# Node Description Batch 133 of 206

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

- "commands_teamcommands_teamcommands_disband": ".disband()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L357 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_ec": ".ec()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L755 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_getmaxmembers": ".getMaxMembers()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L876 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_help": ".help()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L45 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_home": ".home()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L435 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_homes": ".homes()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L492 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_invite": ".invite()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L221 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_join": ".join()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L300 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_kick": ".kick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L385 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_leave": ".leave()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L337 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_level": ".level()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L768 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_list": ".list()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L595 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_logs": ".logs()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L847 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_msg": ".msg()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L74 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_promote": ".promote()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L625 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_rename": ".rename()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L703 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_safepvp": ".safepvp()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L741 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_sethome": ".sethome()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L411 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_setwarp": ".setwarp()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L505 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_sos": ".sos()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L105 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_teamcommands": ".TeamCommands()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L30 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_top": ".top()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L830 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_upgrades": ".upgrades()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L836 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_warp": ".warp()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L529 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_warps": ".warps()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L582 | neighbors=[TeamCommands]
- "commands_teamcommands_teamcommands_withdraw": ".withdraw()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L807 | neighbors=[TeamCommands]
- "commands_teleportcommands_teleportcommands_teleportcommands": ".TeleportCommands()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeleportCommands.java:L18 | neighbors=[TeleportCommands]
- "commands_tierscommand_tierscommand_tiers": ".tiers()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/TiersCommand.java:L15 | neighbors=[TiersCommand]
- "commands_tierscommand_tierscommand_tierscommand": ".TiersCommand()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/TiersCommand.java:L11 | neighbors=[TiersCommand]
- "commands_tpacommands_tpacommands_tpacancel": ".tpaCancel()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TpaCommands.java:L105 | neighbors=[TpaCommands]
- "commands_tpacommands_tpacommands_tpacommands": ".TpaCommands()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TpaCommands.java:L23 | neighbors=[TpaCommands]
- "commands_tpacommands_tpacommands_tpaignore": ".tpaIgnore()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TpaCommands.java:L85 | neighbors=[TpaCommands]
- "commands_tpacommands_tpacommands_tpatoggle": ".tpaToggle()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TpaCommands.java:L72 | neighbors=[TpaCommands]
- "commands_unrankedcommand_unrankedcommand_unranked": ".unranked()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/UnrankedCommand.java:L17 | neighbors=[UnrankedCommand]
- "commands_unrankedcommand_unrankedcommand_unrankedcommand": ".UnrankedCommand()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/UnrankedCommand.java:L13 | neighbors=[UnrankedCommand]
- "commands_viewinvcommand_viewinvcommand_viewinv": ".viewInv()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/ViewInvCommand.java:L22 | neighbors=[ViewInvCommand]
- "commands_viewinvcommand_viewinvcommand_viewinvcommand": ".ViewInvCommand()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/ViewInvCommand.java:L18 | neighbors=[ViewInvCommand]
- "commands_votecommand_votecommand_oncommand": ".onCommand()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/VoteCommand.java:L25 | neighbors=[VoteCommand]
- "commands_votecommand_votecommand_votecommand": ".VoteCommand()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/VoteCommand.java:L21 | neighbors=[VoteCommand]
- "commands_warpcommands_warpcommands_delwarp": ".delWarp()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/WarpCommands.java:L55 | neighbors=[WarpCommands]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-132.json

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
