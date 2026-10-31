# Node Description Batch 30 of 115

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
- "commit:repo:github.com/brdshado/BharatMC@2a26f59aa4cc52ee105d2c624217b68ab1ca8f69": "2a26f59 chore(submodule): update bmc pointer with auth permission fixes and cha…" | kind=Commit | source=git | neighbors=[BharatMC, f05fa83 fix(protocol): resolve 1.21.11 …, 57f7de0 Phase 2A: BharatMCSocial - Lett…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@2bd990cb9fffd56c8d434e8ded49527e5fe3c554": "2bd990c revert: remove SchedulerUtil BCTask shim (not needed)" | kind=Commit | source=git | neighbors=[20388cb fix: add SchedulerUtil.BCTask n…, core-split, 3110073 fix: team getBaseLimit uses cor…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@2c4274916aee52f6b1bdac0f69b1036ecff0e482": "2c42749 chore: purge remaining MySQL references and scripts" | kind=Commit | source=git | neighbors=[BharatMC, 101d30f Optimize reflection, fix concur…, 4d221ab Update bmc submodule for multi-…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@3110073bfb55efe27348e2fe3db58742ce7b0b36": "3110073 fix: team getBaseLimit uses correct config key 'default-max-members' (w…" | kind=Commit | source=git | neighbors=[2bd990c revert: remove SchedulerUtil BC…, core-split, 9b76097 fix: all staff/perk commands ac…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@347fb9e2f70f0028f91e78d06d345b1cdd4da4b5": "347fb9e chore: update bmc submodule reference with store fix and view on store …" | kind=Commit | source=git | neighbors=[BharatMC, cfe2dc1 chore: update bmc submodule to …, f3b613c Fix premium players who registe…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@37f8cfcd7b050a3c971b98c5249915179a62b74c": "37f8cfc style(ui): update bmc submodule with redesigned UserProfile drawer" | kind=Commit | source=git | neighbors=[BharatMC, d4ba41e feat: pure redis social plugin,…, 6c91cda feat(ui): update bmc submodule …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@3f741db58707e9ba28329b0b4a627104acc20d32": "3f741db docs(architecture): archive completed prisma migration and resilience r…" | kind=Commit | source=git | neighbors=[BharatMC, 6c91cda feat(ui): update bmc submodule …, d56d872 chore(submodule): update bmc re…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4456bcffa80392d9eccb37aaca6a5f4f50973a74": "4456bcf fix: add SchedulerUtil.BCTask nested shim for binary compat with BMCAuc…" | kind=Commit | source=git | neighbors=[BharatMC, 0e32948 revert: remove SchedulerUtil BC…, e77f6ba Permanent backup of BharatMC V5…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@460b6311bf06a7313f5cd2bf13c1f0c7abf70462": "460b631 chore(submodule): update bmc reference for strict dot bedrock prefix" | kind=Commit | source=git | neighbors=[26afc4f chore(submodule): update bmc re…, BharatMC, 4d9220e chore(submodule): update bmc re…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@48af006635cadabc3e020a330f06e9ae23ec6e2c": "48af006 Update bmc submodule reference" | kind=Commit | source=git | neighbors=[356cf71 Add purple ANSI colors to debug…, BharatMC, 912c1f1 fix(login): link official geyse…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4a89de122d87246993413b0da61e04313b2702de": "4a89de1 build: track gradle-wrapper.jar for CI/CD runners" | kind=Commit | source=git | neighbors=[23c57b5 build: set targetJavaVersion to…, BharatMC, dc98594 build: configure repo.velocityc…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4d221abfe8de57096951dc7b95a61bf424b2504e": "4d221ab Update bmc submodule for multi-database data management" | kind=Commit | source=git | neighbors=[BharatMC, 2c42749 chore: purge remaining MySQL re…, 52794a0 Update bmc submodule] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4d9220e903d3949eeccda3704db79551e4b04f36": "4d9220e chore(submodule): update bmc reference for db indexes" | kind=Commit | source=git | neighbors=[460b631 chore(submodule): update bmc re…, BharatMC, 522d2ca chore(submodule): update bmc re…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4dabe73dfcf814ba0f482f1aa951e41c52556dad": "4dabe73 ci: update BharatMCSocial build path to Plugins/inhouse/velocity/Bharat…" | kind=Commit | source=git | neighbors=[BharatMC, c4b99a3 fix(login): guard isVpnWhitelis…, 756b8cd docs: add comprehensive documen…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@522d2ca2d71b339d51882cf05d1caf2c4672cef1": "522d2ca chore(submodule): update bmc reference for distributed lock and health …" | kind=Commit | source=git | neighbors=[4d9220e chore(submodule): update bmc re…, BharatMC, a60a901 chore(submodule): update bmc re…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@52794a041b248ef8478168e89e31beda6a89beff": "52794a0 Update bmc submodule" | kind=Commit | source=git | neighbors=[1b0cc3b Update bmc submodule, BharatMC, 4d221ab Update bmc submodule for multi-…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@5513457eefaa604f6bd812c6457e621dce4ff8ce": "5513457 Fix proxy status clock desync" | kind=Commit | source=git | neighbors=[BharatMC, 4b8bdbb Fix: Add active players to anal…, 86a2a27 Update status and server activi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@56d68d5ec04385e974443901d537248bc2b7460a": "56d68d5 chore: update bmc submodule with numeric product_id fixes" | kind=Commit | source=git | neighbors=[BharatMC, 47211af fix(analytics): accurately clas…, fbbca45 chore: update bmc submodule wit…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@634f343df500b057fc1ceed3e71a561263c3d1fa": "634f343 ci(core): add automated GitHub Actions build and release workflow for B…" | kind=Commit | source=git | neighbors=[BharatMC, 756b8cd docs: add comprehensive documen…, d00c268 feat(core): fix Bedrock forms, …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@67c1ce7c5623ece81a7c96642202e9f17b5d281d": "67c1ce7 Update bmc submodule: fix pg type error" | kind=Commit | source=git | neighbors=[BharatMC, b228fc5 Sync: SEO improvements and vari…, d57f4b6 Update bmc submodule: fix TS254…] | lang=fr
- "commit:repo:github.com/brdshado/BharatMC@6907bc20d39fd6f31fccf0f9cf94b632980a450f": "6907bc2 feat: shortlink redirection system and admin manager for bmc.best" | kind=Commit | source=git | neighbors=[core-split, db7a43a fix(core): migrate to native pr…, b19e2ca feat(core): implement vanish pr…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@6c91cda1191d09117c5b092644c2bf26dc2edfb3": "6c91cda feat(ui): update bmc submodule with redesigned global navbar and motion…" | kind=Commit | source=git | neighbors=[3f741db docs(architecture): archive com…, BharatMC, 37f8cfc style(ui): update bmc submodule…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@6efc66fa61476eb8beccccdb558933693280541e": "6efc66f chore(bmc): update bmc pointer with ticket bot and mongo config" | kind=Commit | source=git | neighbors=[417f204 Fix NoClassDefFoundError by rem…, BharatMC, bebb817 chore(bmc): update bmc submodul…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@84057ec501be70fa03ffdabdfbe11701ccc942cc": "84057ec Update bmc submodule with latest features" | kind=Commit | source=git | neighbors=[67bc0ce feat: implement force_execute f…, BharatMC, d57f4b6 Update bmc submodule: fix TS254…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@923c34310c62fa0a77f82e1191c68137baca5a79": "923c343 feat: complete visitor intelligence and suspected alts implementation" | kind=Commit | source=git | neighbors=[84a882e fix: resolve BMC coins not work…, BharatMC, eab8cee Refactor RolesManagementPage pe…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@9b760970d837650c353507390288da9b02f1c44f": "9b76097 fix: all staff/perk commands accept CommandSender - console can now run…" | kind=Commit | source=git | neighbors=[3110073 fix: team getBaseLimit uses cor…, core-split, a3d4290 Sync: SEO improvements and vari…] | lang=en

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
