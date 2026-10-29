# Node Description Batch 78 of 206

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

- "commands_economycommands_economycommands_ecoset": ".ecoSet()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/EconomyCommands.java:L273 | neighbors=[EconomyCommands, .updateBalanceDirectly()]
- "commands_ffacommand_ffacommand_defaultffa": ".defaultFfa()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/FFACommand.java:L21 | neighbors=[FFACommand, .joinFFA()]
- "commands_ffacommand_ffacommand_joinffa": ".joinFFA()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/FFACommand.java:L26 | neighbors=[FFACommand, .defaultFfa()]
- "commands_flycommand_flycommand_onfly": ".onFly()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/FlyCommand.java:L39 | neighbors=[FlyCommand, .togglePlayerFlight()]
- "commands_flycommand_flycommand_toggleplayerflight": ".togglePlayerFlight()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/command/commands/FlyCommand.java:L67 | neighbors=[FlyCommand, .onFly()]
- "commands_friendcommand_friendcommand_handleaccept": ".handleAccept()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/FriendCommand.java:L200 | neighbors=[FriendCommand, .execute()]
- "commands_friendcommand_friendcommand_handleadd": ".handleAdd()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/FriendCommand.java:L64 | neighbors=[FriendCommand, .execute()]
- "commands_friendcommand_friendcommand_handledeny": ".handleDeny()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/FriendCommand.java:L223 | neighbors=[FriendCommand, .execute()]
- "commands_friendcommand_friendcommand_handlelist": ".handleList()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/FriendCommand.java:L129 | neighbors=[FriendCommand, .execute()]
- "commands_friendcommand_friendcommand_handleonline": ".handleOnline()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/FriendCommand.java:L159 | neighbors=[FriendCommand, .execute()]
- "commands_friendcommand_friendcommand_handleremove": ".handleRemove()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/FriendCommand.java:L111 | neighbors=[FriendCommand, .execute()]
- "commands_friendcommand_friendcommand_handlerequests": ".handleRequests()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/FriendCommand.java:L180 | neighbors=[FriendCommand, .execute()]
- "commands_friendcommand_friendcommand_sendhelp": ".sendHelp()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/FriendCommand.java:L236 | neighbors=[FriendCommand, .execute()]
- "commands_helpcommand_helpcommand_sendhelpline": ".sendHelpLine()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/HelpCommand.java:L58 | neighbors=[HelpCommand, .showHelp()]
- "commands_helpcommand_helpcommand_showhelp": ".showHelp()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/HelpCommand.java:L20 | neighbors=[HelpCommand, .sendHelpLine()]
- "commands_historycommand_historycommand_formatduration": ".formatDuration()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/HistoryCommand.java:L91 | neighbors=[HistoryCommand, .history()]
- "commands_historycommand_historycommand_history": ".history()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/HistoryCommand.java:L26 | neighbors=[HistoryCommand, .formatDuration()]
- "commands_homescommands_homescommands_home": ".home()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/HomesCommands.java:L42 | neighbors=[HomesCommands, .homes()]
- "commands_homescommands_homescommands_homes": ".homes()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/HomesCommands.java:L22 | neighbors=[HomesCommands, .home()]
- "commands_kiteditorcommand_kiteditorcommand": "KitEditorCommand" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/KitEditorCommand.java:L8 | neighbors=[KitEditorCommand.java, .openEditor()]
- "commands_mailcommand_mailcommand_handleclear": ".handleClear()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/MailCommand.java:L109 | neighbors=[MailCommand, .execute()]
- "commands_mailcommand_mailcommand_handleinbox": ".handleInbox()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/MailCommand.java:L52 | neighbors=[MailCommand, .execute()]
- "commands_mailcommand_mailcommand_handlesend": ".handleSend()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/MailCommand.java:L82 | neighbors=[MailCommand, .execute()]
- "commands_mailcommand_mailcommand_sendhelp": ".sendHelp()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/commands/MailCommand.java:L116 | neighbors=[MailCommand, .execute()]
- "commands_messagecommands_messagecommands_message": ".message()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/MessageCommands.java:L28 | neighbors=[MessageCommands, .sendPrivateMessage()]
- "commands_messagecommands_messagecommands_reply": ".reply()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/MessageCommands.java:L74 | neighbors=[MessageCommands, .sendPrivateMessage()]
- "commands_partycommand_partycommand_broadcasttoparty": ".broadcastToParty()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/PartyCommand.java:L194 | neighbors=[PartyCommand, .startPartyDuel()]
- "commands_partycommand_partycommand_duel": ".duel()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/PartyCommand.java:L109 | neighbors=[PartyCommand, .startPartyDuel()]
- "commands_perkcommands_perkcommands_anvil": ".anvil()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L263 | neighbors=[PerkCommands, .onCooldown()]
- "commands_perkcommands_perkcommands_cartography": ".cartography()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L299 | neighbors=[PerkCommands, .onCooldown()]
- "commands_perkcommands_perkcommands_clearinventory": ".clearInventory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L598 | neighbors=[PerkCommands, .onCooldown()]
- "commands_perkcommands_perkcommands_condense": ".condense()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L378 | neighbors=[PerkCommands, .onCooldown()]
- "commands_perkcommands_perkcommands_craft": ".craft()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L246 | neighbors=[PerkCommands, .onCooldown()]
- "commands_perkcommands_perkcommands_enchant": ".enchant()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L317 | neighbors=[PerkCommands, .onCooldown()]
- "commands_perkcommands_perkcommands_enderchest": ".enderchest()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L255 | neighbors=[PerkCommands, .onCooldown()]
- "commands_perkcommands_perkcommands_ext": ".ext()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L543 | neighbors=[PerkCommands, .onCooldown()]
- "commands_perkcommands_perkcommands_feed": ".feed()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L147 | neighbors=[PerkCommands, .onCooldown()]
- "commands_perkcommands_perkcommands_god": ".god()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L571 | neighbors=[PerkCommands, .onCooldown()]
- "commands_perkcommands_perkcommands_grindstone": ".grindstone()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L272 | neighbors=[PerkCommands, .onCooldown()]
- "commands_perkcommands_perkcommands_hat": ".hat()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L360 | neighbors=[PerkCommands, .onCooldown()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-077.json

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
