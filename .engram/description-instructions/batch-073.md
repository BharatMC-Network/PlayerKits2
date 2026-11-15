# Node Description Batch 74 of 126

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

- "command_baseauthcommand_baseauthcommand_baseauthcommand": ".BaseAuthCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/BaseAuthCommand.java:L17 | neighbors=[BaseAuthCommand]
- "command_baseauthcommand_baseauthcommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/BaseAuthCommand.java:L62 | neighbors=[BaseAuthCommand]
- "command_bountycommand_bountycommand_bountycommand": ".BountyCommand()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L31 | neighbors=[BountyCommand]
- "command_coinflipcommand_coinflipcommand_coinflipcommand": ".CoinFlipCommand()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/command/CoinFlipCommand.java:L25 | neighbors=[CoinFlipCommand]
- "command_coinflipcommand_coinflipcommand_ontabcomplete": ".onTabComplete()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/command/CoinFlipCommand.java:L105 | neighbors=[CoinFlipCommand]
- "command_usercommandrouter_usercommandrouter_execute": ".execute()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/UserCommandRouter.java:L41 | neighbors=[UserCommandRouter]
- "command_usercommandrouter_usercommandrouter_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/UserCommandRouter.java:L36 | neighbors=[UserCommandRouter]
- "command_usercommandrouter_usercommandrouter_suggest": ".suggest()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/UserCommandRouter.java:L50 | neighbors=[UserCommandRouter]
- "command_usercommandrouter_usercommandrouter_usercommandrouter": ".UserCommandRouter()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/UserCommandRouter.java:L15 | neighbors=[UserCommandRouter]
- "commands_bmccommand_bmccommand_bmccommand": ".BMCCommand()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L33 | neighbors=[BMCCommand]
- "commands_bmcvcommand_bmcvcommand_bmcvcommand": ".BMCVCommand()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/commands/BMCVCommand.java:L29 | neighbors=[BMCVCommand]
- "commands_bmcvelocitycommand_bmcvelocitycommand_bmcvelocitycommand": ".BMCVelocityCommand()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/commands/BMCVelocityCommand.java:L21 | neighbors=[BMCVelocityCommand]
- "commands_bmcvelocitycommand_bmcvelocitycommand_createcommand": ".createCommand()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/commands/BMCVelocityCommand.java:L29 | neighbors=[BMCVelocityCommand]
- "commands_dndcommand_dndcommand_dndcommand": ".DndCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/DndCommand.java:L13 | neighbors=[DndCommand]
- "commands_dndcommand_dndcommand_execute": ".execute()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/DndCommand.java:L15 | neighbors=[DndCommand]
- "commands_dndcommand_dndcommand_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/DndCommand.java:L33 | neighbors=[DndCommand]
- "commands_dndcommand_dndcommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/DndCommand.java:L31 | neighbors=[DndCommand]
- "commands_emotecommand_emotecommand_emotecommand": ".EmoteCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/EmoteCommand.java:L31 | neighbors=[EmoteCommand]
- "commands_emotecommand_emotecommand_execute": ".execute()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/EmoteCommand.java:L33 | neighbors=[EmoteCommand]
- "commands_emotecommand_emotecommand_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/EmoteCommand.java:L121 | neighbors=[EmoteCommand]
- "commands_emotecommand_emotecommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/EmoteCommand.java:L106 | neighbors=[EmoteCommand]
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

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-073.json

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
