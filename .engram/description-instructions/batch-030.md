# Node Description Batch 31 of 127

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

- "check_servers": "check_servers.js" | kind=code-symbol | source=check_servers.js:L1 | neighbors=[check(), { NodeSSH }, 9265454 feat(store): debounce reward re…] | lang=en
- "check_vps_data": "check_vps_data.js" | kind=code-symbol | source=check_vps_data.js:L1 | neighbors=[main(), { NodeSSH }, 9265454 feat(store): debounce reward re…] | lang=en
- "check_whois": "check_whois.js" | kind=code-symbol | source=check_whois.js:L1 | neighbors=[checkWhois(), { NodeSSH }, 9265454 feat(store): debounce reward re…] | lang=en
- "check_zodi": "check_zodi.js" | kind=code-symbol | source=check_zodi.js:L1 | neighbors=[main(), { NodeSSH }, 9265454 feat(store): debounce reward re…] | lang=en
- "check_zodi_days": "check_zodi_days.js" | kind=code-symbol | source=check_zodi_days.js:L1 | neighbors=[main(), { NodeSSH }, 9265454 feat(store): debounce reward re…] | lang=en
- "check_zodi_stats": "check_zodi_stats.js" | kind=code-symbol | source=check_zodi_stats.js:L1 | neighbors=[main(), { NodeSSH }, 9265454 feat(store): debounce reward re…] | lang=en
- "check_zodi_status": "check_zodi_status.js" | kind=code-symbol | source=check_zodi_status.js:L1 | neighbors=[main(), { NodeSSH }, 9265454 feat(store): debounce reward re…] | lang=en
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
- "command_bountycommand_bountycommand_cooldown": ".cooldown()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L224 | neighbors=[BountyCommand, .add(), .self()] | lang=en
- "command_bountycommand_bountycommand_inspect": ".inspect()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L185 | neighbors=[BountyCommand, .stats(), .onCommand()] | lang=en
- "command_bountycommand_bountycommand_parseamount": ".parseAmount()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L235 | neighbors=[BountyCommand, .add(), .self()] | lang=en
- "command_bountycommand_bountycommand_search": ".search()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L170 | neighbors=[BountyCommand, .onCommand(), .use()] | lang=en
- "command_bountycommand_bountycommand_stats": ".stats()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L124 | neighbors=[BountyCommand, .inspect(), .onCommand()] | lang=en
- "command_bountycommand_bountycommand_track": ".track()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L151 | neighbors=[BountyCommand, .onCommand(), .use()] | lang=en
- "command_coinflipcommand_coinflipcommand_handlecreate": ".handleCreate()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/command/CoinFlipCommand.java:L128 | neighbors=[CoinFlipCommand, .parseAmount(), .onCommand()] | lang=en
- "command_coinflipcommand_coinflipcommand_parseamount": ".parseAmount()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/command/CoinFlipCommand.java:L187 | neighbors=[CoinFlipCommand, .handleCreate(), .onCommand()] | lang=en
- "commands_bmccommand_bmccommand_checkandregisteroperation": ".checkAndRegisterOperation()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L919 | neighbors=[BMCCommand, .handleGiveCoins(), .handleTakeCoins()] | lang=en
- "commands_bmccommand_bmccommand_handlelinkcommand": ".handleLinkCommand()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L764 | neighbors=[BMCCommand, .generateLinkingCode(), .onCommand()] | lang=en
- "commands_bmccommand_bmccommand_handlepaycommand": ".handlePayCommand()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L510 | neighbors=[BMCCommand, .updatePlayerDataAndTab(), .onCommand()] | lang=en
- "commands_bmccommand_bmccommand_hasadminaccess": ".hasAdminAccess()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L39 | neighbors=[BMCCommand, .onCommand(), .onTabComplete()] | lang=en
- "commands_bmccommand_bmccommand_releasependingoperation": ".releasePendingOperation()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L940 | neighbors=[BMCCommand, .handleGiveCoins(), .handleTakeCoins()] | lang=en
- "commands_bmccommand_bmccommand_senderrormessage": ".sendErrorMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L979 | neighbors=[BMCCommand, .handleGiveCoins(), .handleTakeCoins()] | lang=en
- "commands_linkcommand_linkcommand_sendalreadylinkedmessage": ".sendAlreadyLinkedMessage()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/LinkCommand.java:L85 | neighbors=[LinkCommand, .execute(), .fallbackToRedis()] | lang=en
- "commands_linkcommand_linkcommand_sendlinkcodemessage": ".sendLinkCodeMessage()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/LinkCommand.java:L102 | neighbors=[LinkCommand, .execute(), .fallbackToRedis()] | lang=en
- "commands_socialcommand_socialcommand_haspermission": ".hasPermission()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/commands/SocialCommand.java:L60 | neighbors=[SocialCommand, .execute(), .suggest()] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@001b6619a4814228c3d01b90a27eb12aa14a97a7": "001b661 chore: update root repository with uncapped creator commission specs an…" | kind=Commit | source=git | neighbors=[BharatMC, c6056c2 chore(submodule): update bmc wi…, 395a1ad chore: update bmc submodule wit…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@01912da5136d9dac7849d2c9c1789063adb1a58c": "01912da Update bmc submodule: Generate Redeem Code title" | kind=Commit | source=git | neighbors=[BharatMC, b4d978c fix(social): add missing msg.fo…, e0a34d3 chore: update bmc submodule poi…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@042e133ed0d1e1f79dd888b94a2a07becd227ade": "042e133 Add Data Import/Export feature" | kind=Commit | source=git | neighbors=[core-split, bacf14d feat(ticketing): unified multi-…, e43f462 Fix missing listener block for …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@0454170cc2cdf8b175589e0f654f26c0bf9711b2": "0454170 chore(submodule): update Bharat-core submodule pointer" | kind=Commit | source=git | neighbors=[BharatMC, 90d0c4d chore(submodule): update bmc su…, 0d280e4 chore(submodule): bump Bharat-c…] | lang=en

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-030.json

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
