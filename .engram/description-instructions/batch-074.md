# Node Description Batch 75 of 127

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

- "commands_friendcommand_friendcommand_friendcommand": ".FriendCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/FriendCommand.java:L22 | neighbors=[FriendCommand]
- "commands_friendcommand_friendcommand_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/FriendCommand.java:L261 | neighbors=[FriendCommand]
- "commands_friendcommand_friendcommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/FriendCommand.java:L250 | neighbors=[FriendCommand]
- "commands_ignorecommand_ignorecommand_execute": ".execute()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/IgnoreCommand.java:L24 | neighbors=[IgnoreCommand]
- "commands_ignorecommand_ignorecommand_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/IgnoreCommand.java:L76 | neighbors=[IgnoreCommand]
- "commands_ignorecommand_ignorecommand_ignorecommand": ".IgnoreCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/IgnoreCommand.java:L19 | neighbors=[IgnoreCommand]
- "commands_ignorecommand_ignorecommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/IgnoreCommand.java:L70 | neighbors=[IgnoreCommand]
- "commands_ignorelistcommand_ignorelistcommand_execute": ".execute()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/IgnoreListCommand.java:L15 | neighbors=[IgnoreListCommand]
- "commands_ignorelistcommand_ignorelistcommand_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/IgnoreListCommand.java:L39 | neighbors=[IgnoreListCommand]
- "commands_ignorelistcommand_ignorelistcommand_ignorelistcommand": ".IgnoreListCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/IgnoreListCommand.java:L13 | neighbors=[IgnoreListCommand]
- "commands_ignorelistcommand_ignorelistcommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/IgnoreListCommand.java:L37 | neighbors=[IgnoreListCommand]
- "commands_lastseencommand_lastseencommand_execute": ".execute()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/LastSeenCommand.java:L16 | neighbors=[LastSeenCommand]
- "commands_lastseencommand_lastseencommand_lastseencommand": ".LastSeenCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/LastSeenCommand.java:L14 | neighbors=[LastSeenCommand]
- "commands_lastseencommand_lastseencommand_leg": ".leg()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/LastSeenCommand.java:L59 | neighbors=[LastSeenCommand]
- "commands_lastseencommand_lastseencommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/LastSeenCommand.java:L53 | neighbors=[LastSeenCommand]
- "commands_linkcommand_linkcommand_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/LinkCommand.java:L130 | neighbors=[LinkCommand]
- "commands_linkcommand_linkcommand_linkcommand": ".LinkCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/LinkCommand.java:L20 | neighbors=[LinkCommand]
- "commands_mailcommand_mailcommand_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/MailCommand.java:L135 | neighbors=[MailCommand]
- "commands_mailcommand_mailcommand_mailcommand": ".MailCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/MailCommand.java:L19 | neighbors=[MailCommand]
- "commands_mailcommand_mailcommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/MailCommand.java:L124 | neighbors=[MailCommand]
- "commands_msgcommand_msgcommand_execute": ".execute()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/MsgCommand.java:L17 | neighbors=[MsgCommand]
- "commands_msgcommand_msgcommand_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/MsgCommand.java:L43 | neighbors=[MsgCommand]
- "commands_msgcommand_msgcommand_msgcommand": ".MsgCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/MsgCommand.java:L13 | neighbors=[MsgCommand]
- "commands_msgcommand_msgcommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/MsgCommand.java:L33 | neighbors=[MsgCommand]
- "commands_profilecommand_profilecommand_execute": ".execute()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ProfileCommand.java:L16 | neighbors=[ProfileCommand]
- "commands_profilecommand_profilecommand_leg": ".leg()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ProfileCommand.java:L55 | neighbors=[ProfileCommand]
- "commands_profilecommand_profilecommand_profilecommand": ".ProfileCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ProfileCommand.java:L14 | neighbors=[ProfileCommand]
- "commands_profilecommand_profilecommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ProfileCommand.java:L49 | neighbors=[ProfileCommand]
- "commands_replycommand_replycommand_execute": ".execute()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ReplyCommand.java:L21 | neighbors=[ReplyCommand]
- "commands_replycommand_replycommand_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ReplyCommand.java:L43 | neighbors=[ReplyCommand]
- "commands_replycommand_replycommand_replycommand": ".ReplyCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ReplyCommand.java:L17 | neighbors=[ReplyCommand]
- "commands_replycommand_replycommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ReplyCommand.java:L38 | neighbors=[ReplyCommand]
- "commands_reportcommand_reportcommand_execute": ".execute()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ReportCommand.java:L22 | neighbors=[ReportCommand]
- "commands_reportcommand_reportcommand_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ReportCommand.java:L81 | neighbors=[ReportCommand]
- "commands_reportcommand_reportcommand_reportcommand": ".ReportCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ReportCommand.java:L20 | neighbors=[ReportCommand]
- "commands_reportcommand_reportcommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/ReportCommand.java:L70 | neighbors=[ReportCommand]
- "commands_socialcommand_socialcommand_socialcommand": ".SocialCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/SocialCommand.java:L13 | neighbors=[SocialCommand]
- "commands_staffproofcommand_staffproofcommand_oncommand": ".onCommand()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/StaffProofCommand.java:L44 | neighbors=[StaffProofCommand]
- "commands_staffproofcommand_staffproofcommand_ontabcomplete": ".onTabComplete()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/StaffProofCommand.java:L154 | neighbors=[StaffProofCommand]
- "commands_staffproofcommand_staffproofcommand_staffproofcommand": ".StaffProofCommand()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/StaffProofCommand.java:L35 | neighbors=[StaffProofCommand]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-074.json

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
