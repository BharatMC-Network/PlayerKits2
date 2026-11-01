# Node Description Batch 30 of 119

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
For an entity node (any other kind — e.g. a person, place, event, object),
describe what the entity is and its role, grounded in its type, its
relations (neighbors) and the provided citations/evidence — e.g.
"Lady Carfax, a wealthy heiress who disappears en route to Lausanne.".
Ground entity descriptions in the citations/evidence when present; do not
speculate beyond the context, so a node with no supporting context may be
left out of the reply.
LANGUAGE: each entry has a `lang=` marker giving the language of its source.
Write that entry's description in EXACTLY that language. Do not translate to
a single common language — match each node's source language individually.
No marketing language.
Respond ONLY with a JSON object mapping each node id (as a string) to its
one-sentence description — no prose, no markdown fences.

- "broadcast_broadcastmanager_cachedevent": "CachedEvent" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L33 | neighbors=[BroadcastManager.java, BroadcastManager, .CachedEvent()] | lang=en
- "bufferedimage": "BufferedImage" | kind=code-symbol | neighbors=[AuthPresentationManager.java, GenerateAuthImages.java, GenerateDiagnosticImage.java] | lang=en
- "check_all_pending": "check_all_pending.js" | kind=code-symbol | source=check_all_pending.js:L1 | neighbors=[{ NodeSSH }, ssh, 756b8cd docs: add comprehensive documen…] | lang=en
- "check_db_status": "check_db_status.js" | kind=code-symbol | source=check_db_status.js:L1 | neighbors=[checkDb(), { Client }, 756b8cd docs: add comprehensive documen…] | lang=en
- "check_pending": "check_pending.js" | kind=code-symbol | source=check_pending.js:L1 | neighbors=[{ NodeSSH }, ssh, 756b8cd docs: add comprehensive documen…] | lang=en
- "check_roiz": "check_roiz.js" | kind=code-symbol | source=check_roiz.js:L1 | neighbors=[{ NodeSSH }, ssh, 756b8cd docs: add comprehensive documen…] | lang=en
- "check_roiz_fixed": "check_roiz_fixed.js" | kind=code-symbol | source=check_roiz_fixed.js:L1 | neighbors=[{ NodeSSH }, ssh, 756b8cd docs: add comprehensive documen…] | lang=en
- "check_schema": "check_schema.js" | kind=code-symbol | source=check_schema.js:L1 | neighbors=[{ NodeSSH }, ssh, 756b8cd docs: add comprehensive documen…] | lang=en
- "cluster_clustercoordinator_clustercoordinator_start": ".start()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/cluster/ClusterCoordinator.java:L81 | neighbors=[ClusterCoordinator, .startHeartbeat(), .startPubSubListener()] | lang=en
- "command_authcommand_authcommand_handle2faoff": ".handle2FAOff()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L469 | neighbors=[AuthCommand, .execute(), .resolveUUID()] | lang=en
- "command_authcommand_authcommand_handlealts": ".handleAlts()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L635 | neighbors=[AuthCommand, .execute(), .resolveUUID()] | lang=en
- "command_authcommand_authcommand_handleforceaccounttype": ".handleForceAccountType()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L511 | neighbors=[AuthCommand, .execute(), .resolveUUID()] | lang=en
- "command_authcommand_authcommand_handleforceblacklist": ".handleForceBlacklist()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L1042 | neighbors=[AuthCommand, .execute(), .resolveUUID()] | lang=en
- "command_authcommand_authcommand_handleforcechangepassword": ".handleForceChangePassword()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L482 | neighbors=[AuthCommand, .execute(), .resolveUUID()] | lang=en
- "command_authcommand_authcommand_handleforcelogin": ".handleForceLogin()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L387 | neighbors=[AuthCommand, .execute(), .releaseAndRedirect()] | lang=en
- "command_authcommand_authcommand_handleforcepurge": ".handleForcePurge()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L673 | neighbors=[AuthCommand, .execute(), .resolveUUID()] | lang=en
- "command_authcommand_authcommand_handleforceregister": ".handleForceRegister()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L439 | neighbors=[AuthCommand, .execute(), .releaseAndRedirect()] | lang=en
- "command_authcommand_authcommand_handleforceunblacklist": ".handleForceUnblacklist()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L1070 | neighbors=[AuthCommand, .execute(), .resolveUUID()] | lang=en
- "command_authcommand_authcommand_handleunregister": ".handleUnregister()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L402 | neighbors=[AuthCommand, .execute(), .resolveUUID()] | lang=en
- "command_authcommand_authcommand_releaseandredirect": ".releaseAndRedirect()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L1018 | neighbors=[AuthCommand, .handleForceLogin(), .handleForceRegister()] | lang=en
- "command_bountycommand_bountycommand_inspect": ".inspect()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L173 | neighbors=[BountyCommand, .stats(), .onCommand()] | lang=en
- "command_bountycommand_bountycommand_search": ".search()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L158 | neighbors=[BountyCommand, .onCommand(), .use()] | lang=en
- "command_bountycommand_bountycommand_stats": ".stats()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L112 | neighbors=[BountyCommand, .inspect(), .onCommand()] | lang=en
- "command_bountycommand_bountycommand_track": ".track()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L139 | neighbors=[BountyCommand, .onCommand(), .use()] | lang=en
- "command_coinflipcommand_coinflipcommand_handlecreate": ".handleCreate()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/command/CoinFlipCommand.java:L128 | neighbors=[CoinFlipCommand, .parseAmount(), .onCommand()] | lang=en
- "command_coinflipcommand_coinflipcommand_parseamount": ".parseAmount()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/command/CoinFlipCommand.java:L187 | neighbors=[CoinFlipCommand, .handleCreate(), .onCommand()] | lang=en
- "commands_bmccommand_bmccommand_checkandregisteroperation": ".checkAndRegisterOperation()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L919 | neighbors=[BMCCommand, .handleGiveCoins(), .handleTakeCoins()] | lang=en
- "commands_bmccommand_bmccommand_handlelinkcommand": ".handleLinkCommand()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L764 | neighbors=[BMCCommand, .generateLinkingCode(), .onCommand()] | lang=en
- "commands_bmccommand_bmccommand_handlepaycommand": ".handlePayCommand()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L510 | neighbors=[BMCCommand, .updatePlayerDataAndTab(), .onCommand()] | lang=en
- "commands_bmccommand_bmccommand_hasadminaccess": ".hasAdminAccess()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L39 | neighbors=[BMCCommand, .onCommand(), .onTabComplete()] | lang=en
- "commands_bmccommand_bmccommand_releasependingoperation": ".releasePendingOperation()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L940 | neighbors=[BMCCommand, .handleGiveCoins(), .handleTakeCoins()] | lang=en
- "commands_bmccommand_bmccommand_senderrormessage": ".sendErrorMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L979 | neighbors=[BMCCommand, .handleGiveCoins(), .handleTakeCoins()] | lang=en
- "commands_socialcommand_socialcommand_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/SocialCommand.java:L60 | neighbors=[SocialCommand, .execute(), .suggest()] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@042e133ed0d1e1f79dd888b94a2a07becd227ade": "042e133 Add Data Import/Export feature" | kind=Commit | source=git | neighbors=[core-split, bacf14d feat(ticketing): unified multi-…, e43f462 Fix missing listener block for …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@0bd99210abf181924fb7322db73ef3ac6671998b": "0bd9921 Fix RoleManagementPage UI sizing and performance lag" | kind=Commit | source=git | neighbors=[BharatMC, f14d151 Increase Role Management modal …, eab8cee Refactor RolesManagementPage pe…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@0e3294816c08c1669f8a2f21d8f1aef105064694": "0e32948 revert: remove SchedulerUtil BCTask shim (not needed)" | kind=Commit | source=git | neighbors=[BharatMC, b3ebde2 fix: team getBaseLimit uses cor…, 4456bcf fix: add SchedulerUtil.BCTask n…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@1b0cc3bcd66d7332f5e5745bf91f3c4ccb8b2823": "1b0cc3b Update bmc submodule" | kind=Commit | source=git | neighbors=[BharatMC, 52794a0 Update bmc submodule, 85d4ed9 Add Data Import/Export feature] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@20388cbb28994b7c4c7d75fdee816d1bb95de996": "20388cb fix: add SchedulerUtil.BCTask nested shim for binary compat with BMCAuc…" | kind=Commit | source=git | neighbors=[core-split, 2bd990c revert: remove SchedulerUtil BC…, a7f86cd Permanent backup of BharatMC V5…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@26afc4f52c54488bc2362d71feecd5cb187fefe6": "26afc4f chore(submodule): update bmc reference to a8ef25b5" | kind=Commit | source=git | neighbors=[BharatMC, 460b631 chore(submodule): update bmc re…, e031f66 chore(submodule): update bmc re…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@2a040d955c280130784aa6f2609c8f947fac78bb": "2a040d9 fix: all staff/perk commands accept CommandSender - console can now run…" | kind=Commit | source=git | neighbors=[BharatMC, 67bc0ce feat: implement force_execute f…, b3ebde2 fix: team getBaseLimit uses cor…] | lang=pt

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-029.json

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
