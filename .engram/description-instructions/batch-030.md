# Node Description Batch 31 of 118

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
- "commit:repo:github.com/brdshado/BharatMC@4a89de122d87246993413b0da61e04313b2702de": "4a89de1 build: track gradle-wrapper.jar for CI/CD runners" | kind=Commit | source=git | neighbors=[23c57b5 build: set targetJavaVersion to…, BharatMC, dc98594 build: configure repo.velocityc…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4aa9af940e9312bd3e87e6e021c72a9e12db9b87": "4aa9af9 fix(social): add missing mail.unread-notify key to en_US.yml to prevent…" | kind=Commit | source=git | neighbors=[BharatMC, efb57cb feat(social): tier-prioritized …, 519cfa8 chore: update bmc submodule (fo…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4c4bf75acbcfc46886707e996aee2c746d1f7861": "4c4bf75 chore: update bmc submodule pointer to 9b0dc8d3" | kind=Commit | source=git | neighbors=[BharatMC, 6ffdbda chore: update bmc submodule poi…, 9a95d9f chore: update bmc submodule poi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4d221abfe8de57096951dc7b95a61bf424b2504e": "4d221ab Update bmc submodule for multi-database data management" | kind=Commit | source=git | neighbors=[BharatMC, 2c42749 chore: purge remaining MySQL re…, 52794a0 Update bmc submodule] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4d9220e903d3949eeccda3704db79551e4b04f36": "4d9220e chore(submodule): update bmc reference for db indexes" | kind=Commit | source=git | neighbors=[460b631 chore(submodule): update bmc re…, BharatMC, 522d2ca chore(submodule): update bmc re…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4dabe73dfcf814ba0f482f1aa951e41c52556dad": "4dabe73 ci: update BharatMCSocial build path to Plugins/inhouse/velocity/Bharat…" | kind=Commit | source=git | neighbors=[BharatMC, c4b99a3 fix(login): guard isVpnWhitelis…, 756b8cd docs: add comprehensive documen…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@51125548f6263c44c8fd7c8d33974520e7f959cd": "5112554 chore(submodule): update bmc pointer to 2fbca7b5 (receipt-first topup f…" | kind=Commit | source=git | neighbors=[4075e73 chore(submodule): update bmc po…, BharatMC, 865e212 Update bmc submodule for wallet…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@511406bb6a541d3c251f2bb47c3c277938827196": "511406b fix: topup order initiation response and PayU auto-dispatch" | kind=Commit | source=git | neighbors=[BharatMC, 583a62a chore: update bmc submodule poi…, 8124ffb chore: update bmc submodule wit…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@519cfa8e4b67c64de47922566e5043e53d6783d6": "519cfa8 chore: update bmc submodule (forum post page real data & layout redesig…" | kind=Commit | source=git | neighbors=[BharatMC, 4aa9af9 fix(social): add missing mail.u…, ffb4117 chore: update bmc submodule for…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@5220e6a4b91536b3a260c5dbc88b287a2ff866e8": "5220e6a chore: update bmc submodule for unlisted products" | kind=Commit | source=git | neighbors=[BharatMC, ffb9527 chore: update bmc submodule for…, 7d17df0 chore: update bmc submodule for…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@522d2ca2d71b339d51882cf05d1caf2c4672cef1": "522d2ca chore(submodule): update bmc reference for distributed lock and health …" | kind=Commit | source=git | neighbors=[4d9220e chore(submodule): update bmc re…, BharatMC, a60a901 chore(submodule): update bmc re…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@52794a041b248ef8478168e89e31beda6a89beff": "52794a0 Update bmc submodule" | kind=Commit | source=git | neighbors=[1b0cc3b Update bmc submodule, BharatMC, 4d221ab Update bmc submodule for multi-…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@5513457eefaa604f6bd812c6457e621dce4ff8ce": "5513457 Fix proxy status clock desync" | kind=Commit | source=git | neighbors=[BharatMC, 4b8bdbb Fix: Add active players to anal…, 86a2a27 Update status and server activi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@56d68d5ec04385e974443901d537248bc2b7460a": "56d68d5 chore: update bmc submodule with numeric product_id fixes" | kind=Commit | source=git | neighbors=[BharatMC, 47211af fix(analytics): accurately clas…, fbbca45 chore: update bmc submodule wit…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@5750c1262c2a91407d0f47a0ef0502019cbd9c3b": "5750c12 chore(submodule): update bmc pointer to c7dec89f (player activity track…" | kind=Commit | source=git | neighbors=[BharatMC, a63b8c3 chore(submodule): update bmc po…, 5da1835 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@583a62aed276556dc318d891007b97b3a4f000bf": "583a62a chore: update bmc submodule pointer to 0636cf11 (owner self-modificatio…" | kind=Commit | source=git | neighbors=[511406b fix: topup order initiation res…, BharatMC, fbf144d feat: link bmc submodule with d…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@58d687f41cd5ca79f22de3f0b1c276a4283ad415": "58d687f chore(submodule): update bmc with BMC coin economy 1:12 conversion and …" | kind=Commit | source=git | neighbors=[BharatMC, 0e4edad chore(submodule): update bmc wi…, b694478 fix(redeem): enforce strict 16-…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@5da1835934bcb64ef4425378b812cda9becda54f": "5da1835 chore(submodule): update bmc pointer with chatbox height limit fix" | kind=Commit | source=git | neighbors=[51b5c06 feat(social): bridge in-game /m…, BharatMC, 5750c12 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@62850dd941ea1a462d13126912197aebc02cbc12": "62850dd style(topup): update submodule bmc with transparent badge pill and stor…" | kind=Commit | source=git | neighbors=[243643c chore: update bmc submodule poi…, BharatMC, c103a89 chore(BharatMC V5.0): automated…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@634f343df500b057fc1ceed3e71a561263c3d1fa": "634f343 ci(core): add automated GitHub Actions build and release workflow for B…" | kind=Commit | source=git | neighbors=[BharatMC, 756b8cd docs: add comprehensive documen…, d00c268 feat(core): fix Bedrock forms, …] | lang=en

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
