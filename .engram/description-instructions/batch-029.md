# Node Description Batch 30 of 118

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
- "commit:repo:github.com/brdshado/BharatMC@01912da5136d9dac7849d2c9c1789063adb1a58c": "01912da Update bmc submodule: Generate Redeem Code title" | kind=Commit | source=git | neighbors=[BharatMC, b4d978c fix(social): add missing msg.fo…, e0a34d3 chore: update bmc submodule poi…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@042e133ed0d1e1f79dd888b94a2a07becd227ade": "042e133 Add Data Import/Export feature" | kind=Commit | source=git | neighbors=[core-split, bacf14d feat(ticketing): unified multi-…, e43f462 Fix missing listener block for …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@06ab01c49993d0e7474dbae145122e64f30c8bf4": "06ab01c chore(submodule): bump bmc submodule to include heap limit build fix" | kind=Commit | source=git | neighbors=[BharatMC, 7610384 chore: update bmc submodule to …, 1f8650a chore(submodule): bump bmc subm…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@0907cde6559a235070f6a63fad018032d73de885": "0907cde chore: update bmc submodule for 3-tier social notification system" | kind=Commit | source=git | neighbors=[BharatMC, 1ebad78 chore: update bmc submodule for…, cb11ae4 feat(social): sync web online p…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@0a3c24902e065eda7af5c63ffddf20f688545d17": "0a3c249 chore: update bmc submodule for store order automated fulfillment steps" | kind=Commit | source=git | neighbors=[BharatMC, d681d98 chore: update bmc submodule for…, 20cb3a4 chore: update bmc submodule for…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@0bd99210abf181924fb7322db73ef3ac6671998b": "0bd9921 Fix RoleManagementPage UI sizing and performance lag" | kind=Commit | source=git | neighbors=[BharatMC, f14d151 Increase Role Management modal …, eab8cee Refactor RolesManagementPage pe…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@0cf9f0887abca54a16d4b0f234e60080cfeac315": "0cf9f08 Update bmc submodule: unlinked topup orders on purchase" | kind=Commit | source=git | neighbors=[BharatMC, dbd84ba Update bmc submodule: currency …, 4495ce6 Update bmc submodule with order…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@0d9e0222af63adcf51f8ef5549e477dd0b949949": "0d9e022 fix(payment-status): update bmc submodule with polling and aligned fail…" | kind=Commit | source=git | neighbors=[BharatMC, 3fa6ff1 feat(admin): update bmc with re…, c103a89 chore(BharatMC V5.0): automated…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@0e3294816c08c1669f8a2f21d8f1aef105064694": "0e32948 revert: remove SchedulerUtil BCTask shim (not needed)" | kind=Commit | source=git | neighbors=[BharatMC, b3ebde2 fix: team getBaseLimit uses cor…, 4456bcf fix: add SchedulerUtil.BCTask n…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@0e4edadd1a8dc454e1727f89a45445b2c9516287": "0e4edad chore(submodule): update bmc with simplified PayU topup and quick links" | kind=Commit | source=git | neighbors=[BharatMC, b4562a8 chore(submodule): update bmc wi…, 58d687f chore(submodule): update bmc wi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@1832a1dd6676ccf9e98743705708a5868e83a662": "1832a1d Update bmc submodule: premium redeem code UI" | kind=Commit | source=git | neighbors=[BharatMC, 38da94a chore(submodule): sync bmc poin…, b4d978c fix(social): add missing msg.fo…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@184eb027f7c2c207dd09925977bb46ebab3d54de": "184eb02 docs(rules): enforce continuous remote git sync after every task and de…" | kind=Commit | source=git | neighbors=[BharatMC, 200286a chore(submodule): update bmc po…, a63b8c3 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@1b0cc3bcd66d7332f5e5745bf91f3c4ccb8b2823": "1b0cc3b Update bmc submodule" | kind=Commit | source=git | neighbors=[BharatMC, 52794a0 Update bmc submodule, 85d4ed9 Add Data Import/Export feature] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@1c9d4e57eaa4cac5c1a444ac8beccd0b7ed4f011": "1c9d4e5 chore(submodule): update bmc pointer to 11605fc2" | kind=Commit | source=git | neighbors=[BharatMC, 7cfc39d chore(submodule): update bmc po…, 49caf6b chore: update bmc submodule poi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@1ebad786ab8ecdd08a5a3ad9435bd9e1ad36f490": "1ebad78 chore: update bmc submodule for conversation sorting and avatar click-t…" | kind=Commit | source=git | neighbors=[0907cde chore: update bmc submodule for…, BharatMC, deca894 chore: update bmc submodule for…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@1f06dead9d96760282174bd831b7d3d9b059eaec": "1f06dea fix: update bmc submodule pointer for real ign and .net store domain" | kind=Commit | source=git | neighbors=[BharatMC, cb11ae4 feat(social): sync web online p…, 728a946 fix: update bmc submodule point…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@1f8650abd8460d354ba9d0283261465c52352aa0": "1f8650a chore(submodule): bump bmc submodule to include device-encrypted order …" | kind=Commit | source=git | neighbors=[BharatMC, 06ab01c chore(submodule): bump bmc subm…, 200286a chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@200286a295eb83b645d6a2dde0a5418920436d78": "200286a chore(submodule): update bmc pointer to 4c22eedd (separate game & web a…" | kind=Commit | source=git | neighbors=[184eb02 docs(rules): enforce continuous…, BharatMC, 1f8650a chore(submodule): bump bmc subm…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@20388cbb28994b7c4c7d75fdee816d1bb95de996": "20388cb fix: add SchedulerUtil.BCTask nested shim for binary compat with BMCAuc…" | kind=Commit | source=git | neighbors=[core-split, 2bd990c revert: remove SchedulerUtil BC…, a7f86cd Permanent backup of BharatMC V5…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@20cb3a4e56e50b9c78cc0bdf4bc24748bcb42559": "20cb3a4 chore: update bmc submodule for purchase history order details and rece…" | kind=Commit | source=git | neighbors=[BharatMC, 0a3c249 chore: update bmc submodule for…, 7610384 chore: update bmc submodule to …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@2411bf3df86b1ffebf425b42da5987b6944cc023": "2411bf3 chore: update bmc submodule pointer to 806bd775" | kind=Commit | source=git | neighbors=[BharatMC, cfd4cbc chore(BharatMC V5.0): automated…, 6ffdbda chore: update bmc submodule poi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@243643cc3db82e3e77ae7e170f074316d8c2fc19": "243643c chore: update bmc submodule pointer to 4b62cfe0" | kind=Commit | source=git | neighbors=[BharatMC, 62850dd style(topup): update submodule …, a6fc1ef chore(BharatMC V5.0): automated…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@26afc4f52c54488bc2362d71feecd5cb187fefe6": "26afc4f chore(submodule): update bmc reference to a8ef25b5" | kind=Commit | source=git | neighbors=[BharatMC, 460b631 chore(submodule): update bmc re…, e031f66 chore(submodule): update bmc re…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@26d8f8cc962a614ac84ba3d9ee9804380b372949": "26d8f8c chore: update bmc submodule pointer" | kind=Commit | source=git | neighbors=[BharatMC, 43865fd chore(submodule): update bmc po…, 6d10f53 chore: update bmc submodule poi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@2a040d955c280130784aa6f2609c8f947fac78bb": "2a040d9 fix: all staff/perk commands accept CommandSender - console can now run…" | kind=Commit | source=git | neighbors=[BharatMC, 67bc0ce feat: implement force_execute f…, b3ebde2 fix: team getBaseLimit uses cor…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@2a26f59aa4cc52ee105d2c624217b68ab1ca8f69": "2a26f59 chore(submodule): update bmc pointer with auth permission fixes and cha…" | kind=Commit | source=git | neighbors=[BharatMC, f05fa83 fix(protocol): resolve 1.21.11 …, 57f7de0 Phase 2A: BharatMCSocial - Lett…] | lang=en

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
