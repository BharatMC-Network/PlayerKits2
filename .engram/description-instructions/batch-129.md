# Node Description Batch 130 of 206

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

- "commands_partycommand_partycommand_disband": ".disband()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/PartyCommand.java:L52 | neighbors=[PartyCommand]
- "commands_partycommand_partycommand_invite": ".invite()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/PartyCommand.java:L34 | neighbors=[PartyCommand]
- "commands_partycommand_partycommand_join": ".join()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/PartyCommand.java:L40 | neighbors=[PartyCommand]
- "commands_partycommand_partycommand_leave": ".leave()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/PartyCommand.java:L46 | neighbors=[PartyCommand]
- "commands_partycommand_partycommand_partycommand": ".PartyCommand()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/PartyCommand.java:L24 | neighbors=[PartyCommand]
- "commands_perkcommands_perkcommands_enchantadmin": ".enchantAdmin()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L326 | neighbors=[PerkCommands]
- "commands_perkcommands_perkcommands_handlequit": ".handleQuit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L59 | neighbors=[PerkCommands]
- "commands_perkcommands_perkcommands_onentitycombust": ".onEntityCombust()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L86 | neighbors=[PerkCommands]
- "commands_perkcommands_perkcommands_onentitydamage": ".onEntityDamage()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L68 | neighbors=[PerkCommands]
- "commands_perkcommands_perkcommands_onfoodlevelchange": ".onFoodLevelChange()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L77 | neighbors=[PerkCommands]
- "commands_perkcommands_perkcommands_perkcommands": ".PerkCommands()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L41 | neighbors=[PerkCommands]
- "commands_perkcommands_perkcommands_perks": ".perks()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L675 | neighbors=[PerkCommands]
- "commands_pingcommand_pingcommand_ping": ".ping()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PingCommand.java:L21 | neighbors=[PingCommand]
- "commands_pingcommand_pingcommand_pingcommand": ".PingCommand()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PingCommand.java:L17 | neighbors=[PingCommand]
- "commands_playtimecommand_playtimecommand_playtime": ".playtime()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PlaytimeCommand.java:L23 | neighbors=[PlaytimeCommand]
- "commands_playtimecommand_playtimecommand_playtimecommand": ".PlaytimeCommand()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PlaytimeCommand.java:L19 | neighbors=[PlaytimeCommand]
- "commands_policecommand_policecommand_applyforcop": ".applyForCop()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/commands/PoliceCommand.java:L32 | neighbors=[PoliceCommand]
- "commands_policecommand_policecommand_policecommand": ".PoliceCommand()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/commands/PoliceCommand.java:L27 | neighbors=[PoliceCommand]
- "commands_policecommand_policecommand_reloadconfig": ".reloadConfig()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/commands/PoliceCommand.java:L137 | neighbors=[PoliceCommand]
- "commands_profilecommand_profilecommand_execute": ".execute()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ProfileCommand.java:L16 | neighbors=[ProfileCommand]
- "commands_profilecommand_profilecommand_leg": ".leg()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ProfileCommand.java:L47 | neighbors=[ProfileCommand]
- "commands_profilecommand_profilecommand_profilecommand": ".ProfileCommand()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ProfileCommand.java:L14 | neighbors=[ProfileCommand]
- "commands_profilecommand_profilecommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ProfileCommand.java:L41 | neighbors=[ProfileCommand]
- "commands_queuecommand_queuecommand_oncommand": ".onCommand()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/commands/QueueCommand.java:L22 | neighbors=[QueueCommand]
- "commands_queuecommand_queuecommand_ontabcomplete": ".onTabComplete()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/commands/QueueCommand.java:L71 | neighbors=[QueueCommand]
- "commands_queuecommand_queuecommand_queuecommand": ".QueueCommand()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/commands/QueueCommand.java:L18 | neighbors=[QueueCommand]
- "commands_rankedcommand_rankedcommand_ranked": ".ranked()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/RankedCommand.java:L17 | neighbors=[RankedCommand]
- "commands_rankedcommand_rankedcommand_rankedcommand": ".RankedCommand()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/RankedCommand.java:L13 | neighbors=[RankedCommand]
- "commands_rematchcommand_rematchcommand_rematch": ".rematch()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/RematchCommand.java:L20 | neighbors=[RematchCommand]
- "commands_rematchcommand_rematchcommand_rematchcommand": ".RematchCommand()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/RematchCommand.java:L16 | neighbors=[RematchCommand]
- "commands_replycommand_replycommand_execute": ".execute()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ReplyCommand.java:L21 | neighbors=[ReplyCommand]
- "commands_replycommand_replycommand_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ReplyCommand.java:L43 | neighbors=[ReplyCommand]
- "commands_replycommand_replycommand_replycommand": ".ReplyCommand()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ReplyCommand.java:L17 | neighbors=[ReplyCommand]
- "commands_replycommand_replycommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ReplyCommand.java:L38 | neighbors=[ReplyCommand]
- "commands_reportcommand_reportcommand_clearreports": ".clearReports()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/ReportCommand.java:L67 | neighbors=[ReportCommand]
- "commands_reportcommand_reportcommand_execute": ".execute()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ReportCommand.java:L22 | neighbors=[ReportCommand]
- "commands_reportcommand_reportcommand_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ReportCommand.java:L81 | neighbors=[ReportCommand]
- "commands_reportcommand_reportcommand_helpop": ".helpOp()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/ReportCommand.java:L35 | neighbors=[ReportCommand]
- "commands_reportcommand_reportcommand_report": ".report()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/ReportCommand.java:L21 | neighbors=[ReportCommand]
- "commands_reportcommand_reportcommand_reportcommand": ".ReportCommand()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ReportCommand.java:L20 | neighbors=[ReportCommand]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-129.json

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
