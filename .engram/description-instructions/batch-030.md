# Node Description Batch 31 of 120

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

- "commit:repo:github.com/brdshado/BharatMC@0d280e48d51417306579d57fd1b0ecd5ff960141": "0d280e4 chore(submodule): bump Bharat-core with interactive /showitem, /showinv…" | kind=Commit | source=git | neighbors=[BharatMC, 0454170 chore(submodule): update Bharat…, 4a2c580 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@0d9e0222af63adcf51f8ef5549e477dd0b949949": "0d9e022 fix(payment-status): update bmc submodule with polling and aligned fail…" | kind=Commit | source=git | neighbors=[BharatMC, 3fa6ff1 feat(admin): update bmc with re…, c103a89 chore(BharatMC V5.0): automated…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@0e3294816c08c1669f8a2f21d8f1aef105064694": "0e32948 revert: remove SchedulerUtil BCTask shim (not needed)" | kind=Commit | source=git | neighbors=[BharatMC, b3ebde2 fix: team getBaseLimit uses cor…, 4456bcf fix: add SchedulerUtil.BCTask n…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@0e4edadd1a8dc454e1727f89a45445b2c9516287": "0e4edad chore(submodule): update bmc with simplified PayU topup and quick links" | kind=Commit | source=git | neighbors=[BharatMC, b4562a8 chore(submodule): update bmc wi…, 58d687f chore(submodule): update bmc wi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@0ec74bf5b37840e130f4e3c553898acd385c7213": "0ec74bf chore(submodule): update bmc pointer with ultra-fast OG generator" | kind=Commit | source=git | neighbors=[BharatMC, 4c2a7e8 chore(submodule): update bmc po…, 61ac0de chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@0eec5bad3797c6b2d1e850e75895168bc6d1a017": "0eec5ba chore: update bmc submodule (lightweight forum pages)" | kind=Commit | source=git | neighbors=[BharatMC, 570be60 chore: update bmc submodule wit…, efb57cb feat(social): tier-prioritized …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@0f3e0d7ceb2f82f0b0e600bc8ef5ee0f86585021": "0f3e0d7 chore: update bmc submodule with wallet history credit/debit sign fix" | kind=Commit | source=git | neighbors=[BharatMC, 7e5ebad chore: update bmc submodule wit…, 6041193 fix(build): run entire pipeline…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@109e09fc75e1c12f93866587d096f2074767060d": "109e09f chore(submodule): bump bmc pointer to ac6efadc (Minecraft chest GUI)" | kind=Commit | source=git | neighbors=[BharatMC, aaad62a chore(submodule): bump bmc poin…, 956363a fix(store): bump submodule poin…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@1262510fccdff924ca8e18e25076ebe81a16e248": "1262510 chore(submodules): update Bharat-core submodule pointer to 39aab5e" | kind=Commit | source=git | neighbors=[BharatMC, aa1191f chore(submodule): update Bharat…, 90ed06e feat(notifications): update bmc…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@139eb4e5a34845e0d3c532ee86cb26924687ff44": "139eb4e fix(voteparty): update submodules for unified vote party handling" | kind=Commit | source=git | neighbors=[BharatMC, 4fbd2f4 refactor(antiexploit): update B…, abcb644 fix(bharatcore): update Bharat-…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@1832a1dd6676ccf9e98743705708a5868e83a662": "1832a1d Update bmc submodule: premium redeem code UI" | kind=Commit | source=git | neighbors=[BharatMC, 38da94a chore(submodule): sync bmc poin…, b4d978c fix(social): add missing msg.fo…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@184eb027f7c2c207dd09925977bb46ebab3d54de": "184eb02 docs(rules): enforce continuous remote git sync after every task and de…" | kind=Commit | source=git | neighbors=[BharatMC, 200286a chore(submodule): update bmc po…, a63b8c3 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@1b0cc3bcd66d7332f5e5745bf91f3c4ccb8b2823": "1b0cc3b Update bmc submodule" | kind=Commit | source=git | neighbors=[BharatMC, 52794a0 Update bmc submodule, 85d4ed9 Add Data Import/Export feature] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@1c9d4e57eaa4cac5c1a444ac8beccd0b7ed4f011": "1c9d4e5 chore(submodule): update bmc pointer to 11605fc2" | kind=Commit | source=git | neighbors=[BharatMC, 7cfc39d chore(submodule): update bmc po…, 49caf6b chore: update bmc submodule poi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@1dccd5fb496d8f4ae4cc05ff103213bb8a8f9c99": "1dccd5f chore(submodule): update bmc pointer to 2353d4d4 and add performance en…" | kind=Commit | source=git | neighbors=[BharatMC, dd45a6f feat(skills): install 59 Uxcel …, 8489201 fix(notifications): update bmc …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@1ebad786ab8ecdd08a5a3ad9435bd9e1ad36f490": "1ebad78 chore: update bmc submodule for conversation sorting and avatar click-t…" | kind=Commit | source=git | neighbors=[0907cde chore: update bmc submodule for…, BharatMC, deca894 chore: update bmc submodule for…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@1f06dead9d96760282174bd831b7d3d9b059eaec": "1f06dea fix: update bmc submodule pointer for real ign and .net store domain" | kind=Commit | source=git | neighbors=[BharatMC, cb11ae4 feat(social): sync web online p…, 728a946 fix: update bmc submodule point…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@1f8650abd8460d354ba9d0283261465c52352aa0": "1f8650a chore(submodule): bump bmc submodule to include device-encrypted order …" | kind=Commit | source=git | neighbors=[BharatMC, 06ab01c chore(submodule): bump bmc subm…, 200286a chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@200286a295eb83b645d6a2dde0a5418920436d78": "200286a chore(submodule): update bmc pointer to 4c22eedd (separate game & web a…" | kind=Commit | source=git | neighbors=[184eb02 docs(rules): enforce continuous…, BharatMC, 1f8650a chore(submodule): bump bmc subm…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@20388cbb28994b7c4c7d75fdee816d1bb95de996": "20388cb fix: add SchedulerUtil.BCTask nested shim for binary compat with BMCAuc…" | kind=Commit | source=git | neighbors=[core-split, 2bd990c revert: remove SchedulerUtil BC…, a7f86cd Permanent backup of BharatMC V5…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@20cb3a4e56e50b9c78cc0bdf4bc24748bcb42559": "20cb3a4 chore: update bmc submodule for purchase history order details and rece…" | kind=Commit | source=git | neighbors=[BharatMC, 0a3c249 chore: update bmc submodule for…, 7610384 chore: update bmc submodule to …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@210c25a297ac6e36233462910fc6d8bb7173b9e4": "210c25a ci: pre-install in-house bharatmc-login dependency into local maven rep…" | kind=Commit | source=git | neighbors=[BharatMC, a14b31f fix(build): align Java versions…, 570be60 chore: update bmc submodule wit…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@2411bf3df86b1ffebf425b42da5987b6944cc023": "2411bf3 chore: update bmc submodule pointer to 806bd775" | kind=Commit | source=git | neighbors=[BharatMC, cfd4cbc chore(BharatMC V5.0): automated…, 6ffdbda chore: update bmc submodule poi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@243643cc3db82e3e77ae7e170f074316d8c2fc19": "243643c chore: update bmc submodule pointer to 4b62cfe0" | kind=Commit | source=git | neighbors=[BharatMC, 62850dd style(topup): update submodule …, a6fc1ef chore(BharatMC V5.0): automated…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@26afc4f52c54488bc2362d71feecd5cb187fefe6": "26afc4f chore(submodule): update bmc reference to a8ef25b5" | kind=Commit | source=git | neighbors=[BharatMC, 460b631 chore(submodule): update bmc re…, e031f66 chore(submodule): update bmc re…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@26d8f8cc962a614ac84ba3d9ee9804380b372949": "26d8f8c chore: update bmc submodule pointer" | kind=Commit | source=git | neighbors=[BharatMC, 43865fd chore(submodule): update bmc po…, 6d10f53 chore: update bmc submodule poi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@29a7478f63d075af8a377e4240b31e4f9f79b9a2": "29a7478 chore(submodule): bump Bharat-core with /dailyrewards command alias" | kind=Commit | source=git | neighbors=[BharatMC, 771d2cf chore(submodule): bump Bharat-c…, 963a40a chore(submodule): bump Bharat-c…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@2a040d955c280130784aa6f2609c8f947fac78bb": "2a040d9 fix: all staff/perk commands accept CommandSender - console can now run…" | kind=Commit | source=git | neighbors=[BharatMC, 67bc0ce feat: implement force_execute f…, b3ebde2 fix: team getBaseLimit uses cor…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@2a26f59aa4cc52ee105d2c624217b68ab1ca8f69": "2a26f59 chore(submodule): update bmc pointer with auth permission fixes and cha…" | kind=Commit | source=git | neighbors=[BharatMC, f05fa83 fix(protocol): resolve 1.21.11 …, 57f7de0 Phase 2A: BharatMCSocial - Lett…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@2bd990cb9fffd56c8d434e8ded49527e5fe3c554": "2bd990c revert: remove SchedulerUtil BCTask shim (not needed)" | kind=Commit | source=git | neighbors=[20388cb fix: add SchedulerUtil.BCTask n…, core-split, 3110073 fix: team getBaseLimit uses cor…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@2c4274916aee52f6b1bdac0f69b1036ecff0e482": "2c42749 chore: purge remaining MySQL references and scripts" | kind=Commit | source=git | neighbors=[BharatMC, 101d30f Optimize reflection, fix concur…, 4d221ab Update bmc submodule for multi-…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@3110073bfb55efe27348e2fe3db58742ce7b0b36": "3110073 fix: team getBaseLimit uses correct config key 'default-max-members' (w…" | kind=Commit | source=git | neighbors=[2bd990c revert: remove SchedulerUtil BC…, core-split, 9b76097 fix: all staff/perk commands ac…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@3165132965a41ae47aaafac733a6b6056182a6e2": "3165132 chore(submodule): bump bmc pointer to 529eddea" | kind=Commit | source=git | neighbors=[BharatMC, 86ea2ca chore(submodule): bump bmc poin…, e3491d6 chore(submodule): bump bmc poin…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@31ae42e20e0ae2b91b4feb8e33926d81cda30f53": "31ae42e chore(BharatMC V5.0): automated sync updates on 2026-11-04 00:21:11" | kind=Commit | source=git | neighbors=[BharatMC, f376b17 chore(submodule): update bmc re…, b24248b chore(BharatMC V5.0): automated…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@322bc43f8e0b087e6da56d752b8f73396b4dcd64": "322bc43 chore(graph): update engram for instant TicketWebBridge startup" | kind=Commit | source=git | neighbors=[BharatMC, 56eb65c chore(graph): update engram for…, 40efca3 chore(graph): update engram & b…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@324e66fb1b89541683d2021c1059a97edab89220": "324e66f chore(rules): reinforce multi-repo auto-push mandate and task completio…" | kind=Commit | source=git | neighbors=[BharatMC, 9a95d9f chore: update bmc submodule poi…, c1c35a8 feat(core): implement hierarchi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@347fb9e2f70f0028f91e78d06d345b1cdd4da4b5": "347fb9e chore: update bmc submodule reference with store fix and view on store …" | kind=Commit | source=git | neighbors=[BharatMC, cfe2dc1 chore: update bmc submodule to …, f3b613c Fix premium players who registe…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@371ca47219a9ffe50ffb39a80005ce1907dcaabd": "371ca47 chore(submodule): update bmc pointer with topup.png endpoint" | kind=Commit | source=git | neighbors=[BharatMC, 5c99b0d chore(submodule): update bmc po…, 640ead5 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@37f8cfcd7b050a3c971b98c5249915179a62b74c": "37f8cfc style(ui): update bmc submodule with redesigned UserProfile drawer" | kind=Commit | source=git | neighbors=[BharatMC, d4ba41e feat: pure redis social plugin,…, 6c91cda feat(ui): update bmc submodule …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@38da94addba4ba68cac98ef71dc0a2a5cba170e0": "38da94a chore(submodule): sync bmc pointer to e2b062bc (prevent social chat vie…" | kind=Commit | source=git | neighbors=[1832a1d Update bmc submodule: premium r…, BharatMC, 9b37567 docs(rules): strengthen no_jar_…] | lang=pt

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
