# Node Description Batch 33 of 126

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

- "commit:repo:github.com/brdshado/BharatMC@371ca47219a9ffe50ffb39a80005ce1907dcaabd": "371ca47 chore(submodule): update bmc pointer with topup.png endpoint" | kind=Commit | source=git | neighbors=[BharatMC, 5c99b0d chore(submodule): update bmc po…, 640ead5 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@37f8cfcd7b050a3c971b98c5249915179a62b74c": "37f8cfc style(ui): update bmc submodule with redesigned UserProfile drawer" | kind=Commit | source=git | neighbors=[BharatMC, d4ba41e feat: pure redis social plugin,…, 6c91cda feat(ui): update bmc submodule …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@38da94addba4ba68cac98ef71dc0a2a5cba170e0": "38da94a chore(submodule): sync bmc pointer to e2b062bc (prevent social chat vie…" | kind=Commit | source=git | neighbors=[1832a1d Update bmc submodule: premium r…, BharatMC, 9b37567 docs(rules): strengthen no_jar_…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@395a1ad427919f21d9a6aec69c52394b590f60bc": "395a1ad chore: update bmc submodule with tiers player subtitle and asset fixes" | kind=Commit | source=git | neighbors=[BharatMC, 001b661 chore: update root repository w…, f51d8eb chore(submodule): update bmc wi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@3a527b22273ca44f4a25d5e945bb291894d261ff": "3a527b2 chore(submodule): update bmc reference for creator app permanent deleti…" | kind=Commit | source=git | neighbors=[BharatMC, d2f18a4 chore(submodule): update bmc po…, e4fe79e chore(submodule): update bmc re…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@3dddfc8a83b23178447ae72f67af33fa4b437116": "3dddfc8 chore(submodule): update bmc reference to 0121fe35" | kind=Commit | source=git | neighbors=[BharatMC, ea058f9 chore(submodule): update bmc re…, f376b17 chore(submodule): update bmc re…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@3f357066c43a0315319ec6128732c5a60f9a7a5d": "3f35706 chore(submodule): point to latest Creator & Media Operations changes" | kind=Commit | source=git | neighbors=[BharatMC, 566b32d chore: update bmc submodule wit…, ae0a543 chore(submodule): update bmc re…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@3f741db58707e9ba28329b0b4a627104acc20d32": "3f741db docs(architecture): archive completed prisma migration and resilience r…" | kind=Commit | source=git | neighbors=[BharatMC, 6c91cda feat(ui): update bmc submodule …, d56d872 chore(submodule): update bmc re…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@3fa6ff17dbf2756ebe291509c1d478df0bda7d54": "3fa6ff1 feat(admin): update bmc with redeem code status and user tracking in or…" | kind=Commit | source=git | neighbors=[0d9e022 fix(payment-status): update bmc…, BharatMC, 49caf6b chore: update bmc submodule poi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@402de98413c8bc2173b8cf9edf6c92aefe4ca40b": "402de98 chore(submodule): update bmc pointer with discord oauth sync and redis …" | kind=Commit | source=git | neighbors=[BharatMC, 7d7e6ea chore(submodule): sync bmc poin…, dbd84ba Update bmc submodule: currency …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4075e7391f8972f99779e28d66278fe98df6b41b": "4075e73 chore(submodule): update bmc pointer to ab3e2d9d (receipt UI enhancemen…" | kind=Commit | source=git | neighbors=[BharatMC, 5112554 chore(submodule): update bmc po…, b3c2194 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@40b510e83f8f202cef406bfca1535cebceb5a8c2": "40b510e chore(submodule): advance bmc to 51f07266 with partner discord broadcas…" | kind=Commit | source=git | neighbors=[17190a2 chore(submodule): bump bmc subm…, BharatMC, 8f84650 chore(submodule): advance bmc t…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@40efca334ea68a4d457f4edf5ced188992a4e5ea": "40efca3 chore(graph): update engram & bmc submodule for phase 2 real-time ticke…" | kind=Commit | source=git | neighbors=[BharatMC, 322bc43 chore(graph): update engram for…, 9e5f111 chore: update bmc ticketing/red…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@42377fdd1b2d602b2e3ec4027f7e107b7fce9ef5": "42377fd chore(bmc): update bmc submodule with Creator Studio cashout modal & vo…" | kind=Commit | source=git | neighbors=[BharatMC, 2a376cf chore: update bmc submodule wit…, cff6109 fix(bmc): update submodule with…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@43865fdb76068739278b01863fb5520e59bd630d": "43865fd chore(submodule): update bmc pointer to 6ddb72d8 (topup receipt page)" | kind=Commit | source=git | neighbors=[26d8f8c chore: update bmc submodule poi…, BharatMC, b3c2194 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4456bcffa80392d9eccb37aaca6a5f4f50973a74": "4456bcf fix: add SchedulerUtil.BCTask nested shim for binary compat with BMCAuc…" | kind=Commit | source=git | neighbors=[BharatMC, 0e32948 revert: remove SchedulerUtil BC…, e77f6ba Permanent backup of BharatMC V5…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4495ce6fdf34d3332d97a02983c8b2f04385d3ba": "4495ce6 Update bmc submodule with order history linking" | kind=Commit | source=git | neighbors=[BharatMC, 0cf9f08 Update bmc submodule: unlinked …, 865e212 Update bmc submodule for wallet…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@460b6311bf06a7313f5cd2bf13c1f0c7abf70462": "460b631 chore(submodule): update bmc reference for strict dot bedrock prefix" | kind=Commit | source=git | neighbors=[26afc4f chore(submodule): update bmc re…, BharatMC, 4d9220e chore(submodule): update bmc re…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@464c847c326825eabb9967c780e78f1350e8d8c4": "464c847 feat: integrate blinkit-grade sales analytics dashboard into BharatMC" | kind=Commit | source=git | neighbors=[BharatMC, 5c8c813 fix: resolve lower-resolution h…, f354afb docs(rules): update restricted …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@48af006635cadabc3e020a330f06e9ae23ec6e2c": "48af006 Update bmc submodule reference" | kind=Commit | source=git | neighbors=[356cf71 Add purple ANSI colors to debug…, BharatMC, 912c1f1 fix(login): link official geyse…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4904b30e3aa317eb909db8752f16b567b4943e63": "4904b30 chore: update bmc submodule to 029e6664" | kind=Commit | source=git | neighbors=[BharatMC, f78cb0e fix(store): separate prepaid to…, ea058f9 chore(submodule): update bmc re…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@49caf6bcbcbee551e60d6174a58b766fc58579f0": "49caf6b chore: update bmc submodule pointer to 0a2878da" | kind=Commit | source=git | neighbors=[3fa6ff1 feat(admin): update bmc with re…, BharatMC, 1c9d4e5 chore(submodule): update bmc po…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@4a083ee9d36ce7c093399dac891168b198f25c4f": "4a083ee chore(submodules): update Bharat-core submodule pointer to d1521f5" | kind=Commit | source=git | neighbors=[BharatMC, d53ca44 chore(submodules): update Bhara…, f6f11de chore(submodules): update Bhara…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4a2c580ec9cb482fefaabe85b3eafc2af82c0d3f": "4a2c580 chore(submodule): update bmc pointer with universal dynamic og engine" | kind=Commit | source=git | neighbors=[BharatMC, 0d280e4 chore(submodule): bump Bharat-c…, 5c99b0d chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4a89de122d87246993413b0da61e04313b2702de": "4a89de1 build: track gradle-wrapper.jar for CI/CD runners" | kind=Commit | source=git | neighbors=[BharatMC, dc98594 build: configure repo.velocityc…, 23c57b5 build: set targetJavaVersion to…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4aa9af940e9312bd3e87e6e021c72a9e12db9b87": "4aa9af9 fix(social): add missing mail.unread-notify key to en_US.yml to prevent…" | kind=Commit | source=git | neighbors=[BharatMC, efb57cb feat(social): tier-prioritized …, 519cfa8 chore: update bmc submodule (fo…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4aac7bca9d13b9d700b282f03e5272d85ce27986": "4aac7bc chore: update bmc submodule with dynamic kits sync" | kind=Commit | source=git | neighbors=[BharatMC, ab9d391 chore: update bmc submodule ref…, 566b32d chore: update bmc submodule wit…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4c2a7e81d485cd5a693dc02ae2829c58da255c3c": "4c2a7e8 chore(submodule): update bmc pointer with live sales and tight chest GUI" | kind=Commit | source=git | neighbors=[0ec74bf chore(submodule): update bmc po…, BharatMC, 0b67c5a chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4c4bf75acbcfc46886707e996aee2c746d1f7861": "4c4bf75 chore: update bmc submodule pointer to 9b0dc8d3" | kind=Commit | source=git | neighbors=[BharatMC, 6ffdbda chore: update bmc submodule poi…, 9a95d9f chore: update bmc submodule poi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4d221abfe8de57096951dc7b95a61bf424b2504e": "4d221ab Update bmc submodule for multi-database data management" | kind=Commit | source=git | neighbors=[BharatMC, 2c42749 chore: purge remaining MySQL re…, 52794a0 Update bmc submodule] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4d9220e903d3949eeccda3704db79551e4b04f36": "4d9220e chore(submodule): update bmc reference for db indexes" | kind=Commit | source=git | neighbors=[460b631 chore(submodule): update bmc re…, BharatMC, 522d2ca chore(submodule): update bmc re…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4dabe73dfcf814ba0f482f1aa951e41c52556dad": "4dabe73 ci: update BharatMCSocial build path to Plugins/inhouse/velocity/Bharat…" | kind=Commit | source=git | neighbors=[BharatMC, c4b99a3 fix(login): guard isVpnWhitelis…, 756b8cd docs: add comprehensive documen…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4ebe5d47a9f2c6eb9042a48d8902d85595b5d88e": "4ebe5d4 chore(submodule): update bmc pointer after banner cleanup deploy" | kind=Commit | source=git | neighbors=[268e73d chore(submodule): update bmc po…, BharatMC, 6915963 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@4fbd2f4f335a668dbfe978ecfd2bc00628ca79dc": "4fbd2f4 refactor(antiexploit): update Bharat-core submodule pointer" | kind=Commit | source=git | neighbors=[139eb4e fix(voteparty): update submodul…, BharatMC, fae307c chore(submodules): update Bhara…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@51125548f6263c44c8fd7c8d33974520e7f959cd": "5112554 chore(submodule): update bmc pointer to 2fbca7b5 (receipt-first topup f…" | kind=Commit | source=git | neighbors=[4075e73 chore(submodule): update bmc po…, BharatMC, 865e212 Update bmc submodule for wallet…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@511406bb6a541d3c251f2bb47c3c277938827196": "511406b fix: topup order initiation response and PayU auto-dispatch" | kind=Commit | source=git | neighbors=[BharatMC, 583a62a chore: update bmc submodule poi…, 8124ffb chore: update bmc submodule wit…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@519cfa8e4b67c64de47922566e5043e53d6783d6": "519cfa8 chore: update bmc submodule (forum post page real data & layout redesig…" | kind=Commit | source=git | neighbors=[BharatMC, 4aa9af9 fix(social): add missing mail.u…, ffb4117 chore: update bmc submodule for…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@521ebfe5ea02123123ac13c31c679aa5765182e8": "521ebfe chore(submodule): bump bmc submodule to 600e6305" | kind=Commit | source=git | neighbors=[363bbb5 chore(submodule): bump bmc subm…, BharatMC, 17190a2 chore(submodule): bump bmc subm…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@5220e6a4b91536b3a260c5dbc88b287a2ff866e8": "5220e6a chore: update bmc submodule for unlisted products" | kind=Commit | source=git | neighbors=[BharatMC, ffb9527 chore: update bmc submodule for…, 7d17df0 chore: update bmc submodule for…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@522d2ca2d71b339d51882cf05d1caf2c4672cef1": "522d2ca chore(submodule): update bmc reference for distributed lock and health …" | kind=Commit | source=git | neighbors=[4d9220e chore(submodule): update bmc re…, BharatMC, a60a901 chore(submodule): update bmc re…] | lang=en

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-032.json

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
