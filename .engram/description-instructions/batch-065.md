# Node Description Batch 66 of 115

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

- "check_roiz_fixed_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_roiz_fixed.js:L1 | neighbors=[check_roiz_fixed.js]
- "check_roiz_fixed_ssh": "ssh" | kind=code-symbol | source=check_roiz_fixed.js:L2 | neighbors=[check_roiz_fixed.js]
- "check_roiz_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_roiz.js:L1 | neighbors=[check_roiz.js]
- "check_roiz_ssh": "ssh" | kind=code-symbol | source=check_roiz.js:L2 | neighbors=[check_roiz.js]
- "check_roiz_votes_main": "main()" | kind=code-symbol | source=check_roiz_votes.js:L4 | neighbors=[check_roiz_votes.js]
- "check_roiz_votes_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_roiz_votes.js:L1 | neighbors=[check_roiz_votes.js]
- "check_roiz_votes_ssh": "ssh" | kind=code-symbol | source=check_roiz_votes.js:L2 | neighbors=[check_roiz_votes.js]
- "check_schema_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_schema.js:L1 | neighbors=[check_schema.js]
- "check_schema_ssh": "ssh" | kind=code-symbol | source=check_schema.js:L2 | neighbors=[check_schema.js]
- "cidrrange": "CidrRange" | kind=code-symbol | neighbors=[AntiVpnManager]
- "coinflip_coinflipplugin_coinflipplugin_getapi": ".getApi()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/CoinFlipPlugin.java:L134 | neighbors=[CoinFlipPlugin]
- "coinflip_coinflipplugin_coinflipplugin_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/CoinFlipPlugin.java:L119 | neighbors=[CoinFlipPlugin]
- "coinflip_coinflipplugin_coinflipplugin_reloadcoinflip": ".reloadCoinFlip()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/CoinFlipPlugin.java:L126 | neighbors=[CoinFlipPlugin]
- "command_authcommand_authcommand_authcommand": ".AuthCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L17 | neighbors=[AuthCommand]
- "command_authcommand_authcommand_findserver": ".findServer()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L1022 | neighbors=[AuthCommand]
- "command_authcommand_authcommand_suggest": ".suggest()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L26 | neighbors=[AuthCommand]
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

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-065.json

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
