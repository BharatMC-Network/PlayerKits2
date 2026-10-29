# Node Description Batch 79 of 206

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

- "commands_perkcommands_perkcommands_heal": ".heal()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L97 | neighbors=[PerkCommands, .onCooldown()]
- "commands_perkcommands_perkcommands_loom": ".loom()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L290 | neighbors=[PerkCommands, .onCooldown()]
- "commands_perkcommands_perkcommands_near": ".near()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L435 | neighbors=[PerkCommands, .onCooldown()]
- "commands_perkcommands_perkcommands_ptime": ".ptime()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L192 | neighbors=[PerkCommands, .onCooldown()]
- "commands_perkcommands_perkcommands_pweather": ".pweather()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L223 | neighbors=[PerkCommands, .onCooldown()]
- "commands_perkcommands_perkcommands_repair": ".repair()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L470 | neighbors=[PerkCommands, .onCooldown()]
- "commands_perkcommands_perkcommands_skull": ".skull()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L639 | neighbors=[PerkCommands, .onCooldown()]
- "commands_perkcommands_perkcommands_smithing": ".smithing()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L308 | neighbors=[PerkCommands, .onCooldown()]
- "commands_perkcommands_perkcommands_stonecutter": ".stonecutter()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L281 | neighbors=[PerkCommands, .onCooldown()]
- "commands_perkcommands_perkcommands_suicide": ".suicide()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L621 | neighbors=[PerkCommands, .onCooldown()]
- "commands_perkcommands_perkcommands_top": ".top()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L425 | neighbors=[PerkCommands, .onCooldown()]
- "commands_perkcommands_perkcommands_trash": ".trash()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L462 | neighbors=[PerkCommands, .onCooldown()]
- "commands_policecommand_policecommand_getcolorarmor": ".getColorArmor()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/commands/PoliceCommand.java:L128 | neighbors=[PoliceCommand, .givePoliceLoadout()]
- "commands_policecommand_policecommand_removepoliceloadout": ".removePoliceLoadout()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/commands/PoliceCommand.java:L122 | neighbors=[PoliceCommand, .toggleDuty()]
- "commands_settingscommand_settingscommand": "SettingsCommand" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/SettingsCommand.java:L7 | neighbors=[SettingsCommand.java, .settings()]
- "commands_socialcommand_socialcommand_execute": ".execute()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/SocialCommand.java:L15 | neighbors=[SocialCommand, .hasPermission()]
- "commands_socialcommand_socialcommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/SocialCommand.java:L53 | neighbors=[SocialCommand, .hasPermission()]
- "commands_staffcommands_staffcommands_gma": ".gma()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/StaffCommands.java:L192 | neighbors=[StaffCommands, .gamemode()]
- "commands_staffcommands_staffcommands_gmc": ".gmc()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/StaffCommands.java:L190 | neighbors=[StaffCommands, .gamemode()]
- "commands_staffcommands_staffcommands_gms": ".gms()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/StaffCommands.java:L191 | neighbors=[StaffCommands, .gamemode()]
- "commands_staffcommands_staffcommands_gmsp": ".gmsp()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/StaffCommands.java:L193 | neighbors=[StaffCommands, .gamemode()]
- "commands_staffcommands_staffcommands_isnumericorrelative": ".isNumericOrRelative()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/StaffCommands.java:L487 | neighbors=[StaffCommands, .tpUnified()]
- "commands_staffcommands_staffcommands_parsecoordinate": ".parseCoordinate()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/StaffCommands.java:L294 | neighbors=[StaffCommands, .tpUnified()]
- "commands_statuscommand_statuscommand_execute": ".execute()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/StatusCommand.java:L16 | neighbors=[StatusCommand, .sendHelp()]
- "commands_statuscommand_statuscommand_sendhelp": ".sendHelp()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/StatusCommand.java:L49 | neighbors=[StatusCommand, .execute()]
- "commands_teamcommands_teamcommands_close": ".close()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L607 | neighbors=[TeamCommands, .toggleOpen()]
- "commands_teamcommands_teamcommands_info": ".info()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L169 | neighbors=[TeamCommands, .team()]
- "commands_teamcommands_teamcommands_open": ".open()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L601 | neighbors=[TeamCommands, .toggleOpen()]
- "commands_teamcommands_teamcommands_team": ".team()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeamCommands.java:L35 | neighbors=[TeamCommands, .info()]
- "commands_teleportcommands_teleportcommands_back": ".back()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeleportCommands.java:L86 | neighbors=[TeleportCommands, .getMaxBacks()]
- "commands_teleportcommands_teleportcommands_backlist": ".backList()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TeleportCommands.java:L43 | neighbors=[TeleportCommands, .getMaxBacks()]
- "commands_tpacommands_tpacommands_tpa": ".tpa()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TpaCommands.java:L28 | neighbors=[TpaCommands, .handleRequest()]
- "commands_tpacommands_tpacommands_tpaccept": ".tpAccept()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TpaCommands.java:L52 | neighbors=[TpaCommands, .handleResponse()]
- "commands_tpacommands_tpacommands_tpahere": ".tpaHere()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TpaCommands.java:L42 | neighbors=[TpaCommands, .handleRequest()]
- "commands_tpacommands_tpacommands_tpdeny": ".tpDeny()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/TpaCommands.java:L62 | neighbors=[TpaCommands, .handleResponse()]
- "commands_worldcommands_worldcommands_deleteworld": ".deleteWorld()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/WorldCommands.java:L245 | neighbors=[WorldCommands, .removeWorld()]
- "commands_worldcommands_worldcommands_removeworld": ".removeWorld()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/WorldCommands.java:L178 | neighbors=[WorldCommands, .deleteWorld()]
- "commandsmanager": "CommandsManager" | kind=code-symbol | neighbors=[CommandManager.java, CommandManager]
- "commandsmanagerregistration": "CommandsManagerRegistration" | kind=code-symbol | neighbors=[CommandManager.java, CommandManager]
- "commandvalidator": "CommandValidator" | kind=code-symbol | neighbors=[CommandJobManager.java, CommandJobManager]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-078.json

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
