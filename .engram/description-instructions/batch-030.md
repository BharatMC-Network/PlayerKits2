# Node Description Batch 31 of 119

Engram is running in assistant/skill mode (no API key). You are the host
assistant (Claude Code / Codex / Gemini CLI). Read the prompt below and write
your JSON answer to the answer file.

## Prompt

You are documenting nodes in a knowledge graph.
For each entry below, write ONE concise factual plain-language sentence
describing what it is or does. Use only the provided context.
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

- "commit:repo:github.com/brdshado/BharatMC@20388cbb28994b7c4c7d75fdee816d1bb95de996": "20388cb fix: add SchedulerUtil.BCTask nested shim for binary compat with BMCAuc…" | kind=Commit | source=git | neighbors=[core-split, 2bd990c revert: remove SchedulerUtil BC…, a7f86cd Permanent backup of BharatMC V5…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@20cb3a4e56e50b9c78cc0bdf4bc24748bcb42559": "20cb3a4 chore: update bmc submodule for purchase history order details and rece…" | kind=Commit | source=git | neighbors=[BharatMC, 0a3c249 chore: update bmc submodule for…, 7610384 chore: update bmc submodule to …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@210c25a297ac6e36233462910fc6d8bb7173b9e4": "210c25a ci: pre-install in-house bharatmc-login dependency into local maven rep…" | kind=Commit | source=git | neighbors=[BharatMC, a14b31f fix(build): align Java versions…, 570be60 chore: update bmc submodule wit…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@2411bf3df86b1ffebf425b42da5987b6944cc023": "2411bf3 chore: update bmc submodule pointer to 806bd775" | kind=Commit | source=git | neighbors=[BharatMC, cfd4cbc chore(BharatMC V5.0): automated…, 6ffdbda chore: update bmc submodule poi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@243643cc3db82e3e77ae7e170f074316d8c2fc19": "243643c chore: update bmc submodule pointer to 4b62cfe0" | kind=Commit | source=git | neighbors=[BharatMC, 62850dd style(topup): update submodule …, a6fc1ef chore(BharatMC V5.0): automated…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@26afc4f52c54488bc2362d71feecd5cb187fefe6": "26afc4f chore(submodule): update bmc reference to a8ef25b5" | kind=Commit | source=git | neighbors=[BharatMC, 460b631 chore(submodule): update bmc re…, e031f66 chore(submodule): update bmc re…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@26d8f8cc962a614ac84ba3d9ee9804380b372949": "26d8f8c chore: update bmc submodule pointer" | kind=Commit | source=git | neighbors=[BharatMC, 43865fd chore(submodule): update bmc po…, 6d10f53 chore: update bmc submodule poi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@2a040d955c280130784aa6f2609c8f947fac78bb": "2a040d9 fix: all staff/perk commands accept CommandSender - console can now run…" | kind=Commit | source=git | neighbors=[BharatMC, 67bc0ce feat: implement force_execute f…, b3ebde2 fix: team getBaseLimit uses cor…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@2a26f59aa4cc52ee105d2c624217b68ab1ca8f69": "2a26f59 chore(submodule): update bmc pointer with auth permission fixes and cha…" | kind=Commit | source=git | neighbors=[BharatMC, f05fa83 fix(protocol): resolve 1.21.11 …, 57f7de0 Phase 2A: BharatMCSocial - Lett…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@2bd990cb9fffd56c8d434e8ded49527e5fe3c554": "2bd990c revert: remove SchedulerUtil BCTask shim (not needed)" | kind=Commit | source=git | neighbors=[20388cb fix: add SchedulerUtil.BCTask n…, core-split, 3110073 fix: team getBaseLimit uses cor…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@2c4274916aee52f6b1bdac0f69b1036ecff0e482": "2c42749 chore: purge remaining MySQL references and scripts" | kind=Commit | source=git | neighbors=[BharatMC, 101d30f Optimize reflection, fix concur…, 4d221ab Update bmc submodule for multi-…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@3110073bfb55efe27348e2fe3db58742ce7b0b36": "3110073 fix: team getBaseLimit uses correct config key 'default-max-members' (w…" | kind=Commit | source=git | neighbors=[2bd990c revert: remove SchedulerUtil BC…, core-split, 9b76097 fix: all staff/perk commands ac…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@31ae42e20e0ae2b91b4feb8e33926d81cda30f53": "31ae42e chore(BharatMC V5.0): automated sync updates on 2026-11-04 00:21:11" | kind=Commit | source=git | neighbors=[BharatMC, f376b17 chore(submodule): update bmc re…, b24248b chore(BharatMC V5.0): automated…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@324e66fb1b89541683d2021c1059a97edab89220": "324e66f chore(rules): reinforce multi-repo auto-push mandate and task completio…" | kind=Commit | source=git | neighbors=[BharatMC, 9a95d9f chore: update bmc submodule poi…, c1c35a8 feat(core): implement hierarchi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@347fb9e2f70f0028f91e78d06d345b1cdd4da4b5": "347fb9e chore: update bmc submodule reference with store fix and view on store …" | kind=Commit | source=git | neighbors=[BharatMC, cfe2dc1 chore: update bmc submodule to …, f3b613c Fix premium players who registe…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@37f8cfcd7b050a3c971b98c5249915179a62b74c": "37f8cfc style(ui): update bmc submodule with redesigned UserProfile drawer" | kind=Commit | source=git | neighbors=[BharatMC, d4ba41e feat: pure redis social plugin,…, 6c91cda feat(ui): update bmc submodule …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@38da94addba4ba68cac98ef71dc0a2a5cba170e0": "38da94a chore(submodule): sync bmc pointer to e2b062bc (prevent social chat vie…" | kind=Commit | source=git | neighbors=[1832a1d Update bmc submodule: premium r…, BharatMC, 9b37567 docs(rules): strengthen no_jar_…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@3dddfc8a83b23178447ae72f67af33fa4b437116": "3dddfc8 chore(submodule): update bmc reference to 0121fe35" | kind=Commit | source=git | neighbors=[BharatMC, ea058f9 chore(submodule): update bmc re…, f376b17 chore(submodule): update bmc re…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@3f741db58707e9ba28329b0b4a627104acc20d32": "3f741db docs(architecture): archive completed prisma migration and resilience r…" | kind=Commit | source=git | neighbors=[BharatMC, 6c91cda feat(ui): update bmc submodule …, d56d872 chore(submodule): update bmc re…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@3fa6ff17dbf2756ebe291509c1d478df0bda7d54": "3fa6ff1 feat(admin): update bmc with redeem code status and user tracking in or…" | kind=Commit | source=git | neighbors=[0d9e022 fix(payment-status): update bmc…, BharatMC, 49caf6b chore: update bmc submodule poi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@402de98413c8bc2173b8cf9edf6c92aefe4ca40b": "402de98 chore(submodule): update bmc pointer with discord oauth sync and redis …" | kind=Commit | source=git | neighbors=[BharatMC, 7d7e6ea chore(submodule): sync bmc poin…, dbd84ba Update bmc submodule: currency …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4075e7391f8972f99779e28d66278fe98df6b41b": "4075e73 chore(submodule): update bmc pointer to ab3e2d9d (receipt UI enhancemen…" | kind=Commit | source=git | neighbors=[BharatMC, 5112554 chore(submodule): update bmc po…, b3c2194 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@43865fdb76068739278b01863fb5520e59bd630d": "43865fd chore(submodule): update bmc pointer to 6ddb72d8 (topup receipt page)" | kind=Commit | source=git | neighbors=[26d8f8c chore: update bmc submodule poi…, BharatMC, b3c2194 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4456bcffa80392d9eccb37aaca6a5f4f50973a74": "4456bcf fix: add SchedulerUtil.BCTask nested shim for binary compat with BMCAuc…" | kind=Commit | source=git | neighbors=[BharatMC, 0e32948 revert: remove SchedulerUtil BC…, e77f6ba Permanent backup of BharatMC V5…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4495ce6fdf34d3332d97a02983c8b2f04385d3ba": "4495ce6 Update bmc submodule with order history linking" | kind=Commit | source=git | neighbors=[BharatMC, 0cf9f08 Update bmc submodule: unlinked …, 865e212 Update bmc submodule for wallet…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@460b6311bf06a7313f5cd2bf13c1f0c7abf70462": "460b631 chore(submodule): update bmc reference for strict dot bedrock prefix" | kind=Commit | source=git | neighbors=[26afc4f chore(submodule): update bmc re…, BharatMC, 4d9220e chore(submodule): update bmc re…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@48af006635cadabc3e020a330f06e9ae23ec6e2c": "48af006 Update bmc submodule reference" | kind=Commit | source=git | neighbors=[356cf71 Add purple ANSI colors to debug…, BharatMC, 912c1f1 fix(login): link official geyse…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4904b30e3aa317eb909db8752f16b567b4943e63": "4904b30 chore: update bmc submodule to 029e6664" | kind=Commit | source=git | neighbors=[BharatMC, f78cb0e fix(store): separate prepaid to…, ea058f9 chore(submodule): update bmc re…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@49caf6bcbcbee551e60d6174a58b766fc58579f0": "49caf6b chore: update bmc submodule pointer to 0a2878da" | kind=Commit | source=git | neighbors=[3fa6ff1 feat(admin): update bmc with re…, BharatMC, 1c9d4e5 chore(submodule): update bmc po…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@4a083ee9d36ce7c093399dac891168b198f25c4f": "4a083ee chore(submodules): update Bharat-core submodule pointer to d1521f5" | kind=Commit | source=git | neighbors=[BharatMC, d53ca44 chore(submodules): update Bhara…, f6f11de chore(submodules): update Bhara…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4a89de122d87246993413b0da61e04313b2702de": "4a89de1 build: track gradle-wrapper.jar for CI/CD runners" | kind=Commit | source=git | neighbors=[23c57b5 build: set targetJavaVersion to…, BharatMC, dc98594 build: configure repo.velocityc…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4aa9af940e9312bd3e87e6e021c72a9e12db9b87": "4aa9af9 fix(social): add missing mail.unread-notify key to en_US.yml to prevent…" | kind=Commit | source=git | neighbors=[BharatMC, efb57cb feat(social): tier-prioritized …, 519cfa8 chore: update bmc submodule (fo…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4c4bf75acbcfc46886707e996aee2c746d1f7861": "4c4bf75 chore: update bmc submodule pointer to 9b0dc8d3" | kind=Commit | source=git | neighbors=[BharatMC, 6ffdbda chore: update bmc submodule poi…, 9a95d9f chore: update bmc submodule poi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4d221abfe8de57096951dc7b95a61bf424b2504e": "4d221ab Update bmc submodule for multi-database data management" | kind=Commit | source=git | neighbors=[BharatMC, 2c42749 chore: purge remaining MySQL re…, 52794a0 Update bmc submodule] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4d9220e903d3949eeccda3704db79551e4b04f36": "4d9220e chore(submodule): update bmc reference for db indexes" | kind=Commit | source=git | neighbors=[460b631 chore(submodule): update bmc re…, BharatMC, 522d2ca chore(submodule): update bmc re…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4dabe73dfcf814ba0f482f1aa951e41c52556dad": "4dabe73 ci: update BharatMCSocial build path to Plugins/inhouse/velocity/Bharat…" | kind=Commit | source=git | neighbors=[BharatMC, c4b99a3 fix(login): guard isVpnWhitelis…, 756b8cd docs: add comprehensive documen…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4fbd2f4f335a668dbfe978ecfd2bc00628ca79dc": "4fbd2f4 refactor(antiexploit): update Bharat-core submodule pointer" | kind=Commit | source=git | neighbors=[139eb4e fix(voteparty): update submodul…, BharatMC, fae307c chore(submodules): update Bhara…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@51125548f6263c44c8fd7c8d33974520e7f959cd": "5112554 chore(submodule): update bmc pointer to 2fbca7b5 (receipt-first topup f…" | kind=Commit | source=git | neighbors=[4075e73 chore(submodule): update bmc po…, BharatMC, 865e212 Update bmc submodule for wallet…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@511406bb6a541d3c251f2bb47c3c277938827196": "511406b fix: topup order initiation response and PayU auto-dispatch" | kind=Commit | source=git | neighbors=[BharatMC, 583a62a chore: update bmc submodule poi…, 8124ffb chore: update bmc submodule wit…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@519cfa8e4b67c64de47922566e5043e53d6783d6": "519cfa8 chore: update bmc submodule (forum post page real data & layout redesig…" | kind=Commit | source=git | neighbors=[BharatMC, 4aa9af9 fix(social): add missing mail.u…, ffb4117 chore: update bmc submodule for…] | lang=en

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
