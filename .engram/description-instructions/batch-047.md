# Node Description Batch 48 of 121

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

- "command_authcommand_authcommand_handleforcechangeemail": ".handleForceChangeEmail()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L612 | neighbors=[AuthCommand, .execute()]
- "command_authcommand_authcommand_handleforcedestroysession": ".handleForceDestroySession()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L720 | neighbors=[AuthCommand, .execute()]
- "command_authcommand_authcommand_handleforcehistory": ".handleForceHistory()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L733 | neighbors=[AuthCommand, .execute()]
- "command_authcommand_authcommand_handleforcekick": ".handleForceKick()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L769 | neighbors=[AuthCommand, .execute()]
- "command_authcommand_authcommand_handleforcestartsession": ".handleForceStartSession()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L709 | neighbors=[AuthCommand, .execute()]
- "command_authcommand_authcommand_handleforceunwhitelist": ".handleForceUnwhitelist()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L820 | neighbors=[AuthCommand, .execute()]
- "command_authcommand_authcommand_handleforcevpnwhitelist": ".handleForceVpnWhitelist()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L916 | neighbors=[AuthCommand, .execute()]
- "command_authcommand_authcommand_handleforcewhitelist": ".handleForceWhitelist()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L786 | neighbors=[AuthCommand, .execute()]
- "command_authcommand_authcommand_handleforcewhitelistinfo": ".handleForceWhitelistInfo()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L829 | neighbors=[AuthCommand, .execute()]
- "command_authcommand_authcommand_handleforcewhitelistlist": ".handleForceWhitelistList()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L849 | neighbors=[AuthCommand, .execute()]
- "command_authcommand_authcommand_handleinfo": ".handleInfo()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L319 | neighbors=[AuthCommand, .execute()]
- "command_authcommand_authcommand_handleviewip": ".handleViewIP()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L626 | neighbors=[AuthCommand, .execute()]
- "command_authcommand_authcommand_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L21 | neighbors=[AuthCommand, .execute()]
- "command_baseauthcommand_baseauthcommand_execute": ".execute()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/BaseAuthCommand.java:L23 | neighbors=[BaseAuthCommand, .executeCommand()]
- "command_baseauthcommand_baseauthcommand_executecommand": ".executeCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/BaseAuthCommand.java:L67 | neighbors=[BaseAuthCommand, .execute()]
- "command_bountycommand_bountycommand_admin": ".admin()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L179 | neighbors=[BountyCommand, .onCommand()]
- "command_bountycommand_bountycommand_help": ".help()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L143 | neighbors=[BountyCommand, .onCommand()]
- "command_bountycommand_bountycommand_ontabcomplete": ".onTabComplete()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L248 | neighbors=[BountyCommand, .add()]
- "command_bountycommand_bountycommand_reload": ".reload()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L145 | neighbors=[BountyCommand, .onCommand()]
- "command_bountycommand_bountycommand_remove": ".remove()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L91 | neighbors=[BountyCommand, .onCommand()]
- "command_bountycommand_bountycommand_top": ".top()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L104 | neighbors=[BountyCommand, .onCommand()]
- "command_bountycommand_bountycommand_wipe": ".wipe()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L203 | neighbors=[BountyCommand, .onCommand()]
- "command_coinflipcommand_coinflipcommand_handlecancel": ".handleCancel()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/command/CoinFlipCommand.java:L86 | neighbors=[CoinFlipCommand, .onCommand()]
- "commands_bmccommand_bmccommand_clearallplaceholdercaches": ".clearAllPlaceholderCaches()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1655 | neighbors=[BMCCommand, .updatePlayerDataAndTab()]
- "commands_bmccommand_bmccommand_generatelinkingcode": ".generateLinkingCode()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L825 | neighbors=[BMCCommand, .handleLinkCommand()]
- "commands_bmccommand_bmccommand_handleaddvotecommand": ".handleAddVoteCommand()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L725 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_handlebalancecommand": ".handleBalanceCommand()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L452 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_handlebroadcastcommand": ".handleBroadcastCommand()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1450 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_handlecheckbalance": ".handleCheckBalance()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1316 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_handleeventscommand": ".handleEventsCommand()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1387 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_handlelinkkitcommand": ".handleLinkKitCommand()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1677 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_handlelistkitscommand": ".handleListKitsCommand()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1713 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_handleoverridekitcommand": ".handleOverrideKitCommand()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1735 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_handlepinatacommand": ".handlePinataCommand()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L346 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_handlereloadcommand": ".handleReloadCommand()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1424 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_handlesetcoins": ".handleSetCoins()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1238 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_handlestoreroot": ".handleStoreRoot()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L429 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_handlesynckitcommand": ".handleSyncKitCommand()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1758 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_handlesyncproductscommand": ".handleSyncProductsCommand()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L1779 | neighbors=[BMCCommand, .onCommand()]
- "commands_bmccommand_bmccommand_handlesyncstatuscommand": ".handleSyncStatusCommand()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L303 | neighbors=[BMCCommand, .onCommand()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-047.json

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
