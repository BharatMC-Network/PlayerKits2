# Node Description Batch 34 of 127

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

- "commit:repo:github.com/brdshado/BharatMC@4fbd2f4f335a668dbfe978ecfd2bc00628ca79dc": "4fbd2f4 refactor(antiexploit): update Bharat-core submodule pointer" | kind=Commit | source=git | neighbors=[139eb4e fix(voteparty): update submodul…, BharatMC, fae307c chore(submodules): update Bhara…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@51125548f6263c44c8fd7c8d33974520e7f959cd": "5112554 chore(submodule): update bmc pointer to 2fbca7b5 (receipt-first topup f…" | kind=Commit | source=git | neighbors=[4075e73 chore(submodule): update bmc po…, BharatMC, 865e212 Update bmc submodule for wallet…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@511406bb6a541d3c251f2bb47c3c277938827196": "511406b fix: topup order initiation response and PayU auto-dispatch" | kind=Commit | source=git | neighbors=[BharatMC, 583a62a chore: update bmc submodule poi…, 8124ffb chore: update bmc submodule wit…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@519cfa8e4b67c64de47922566e5043e53d6783d6": "519cfa8 chore: update bmc submodule (forum post page real data & layout redesig…" | kind=Commit | source=git | neighbors=[BharatMC, 4aa9af9 fix(social): add missing mail.u…, ffb4117 chore: update bmc submodule for…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@521ebfe5ea02123123ac13c31c679aa5765182e8": "521ebfe chore(submodule): bump bmc submodule to 600e6305" | kind=Commit | source=git | neighbors=[363bbb5 chore(submodule): bump bmc subm…, BharatMC, 17190a2 chore(submodule): bump bmc subm…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@5220e6a4b91536b3a260c5dbc88b287a2ff866e8": "5220e6a chore: update bmc submodule for unlisted products" | kind=Commit | source=git | neighbors=[BharatMC, ffb9527 chore: update bmc submodule for…, 7d17df0 chore: update bmc submodule for…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@522d2ca2d71b339d51882cf05d1caf2c4672cef1": "522d2ca chore(submodule): update bmc reference for distributed lock and health …" | kind=Commit | source=git | neighbors=[4d9220e chore(submodule): update bmc re…, BharatMC, a60a901 chore(submodule): update bmc re…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@52794a041b248ef8478168e89e31beda6a89beff": "52794a0 Update bmc submodule" | kind=Commit | source=git | neighbors=[BharatMC, 4d221ab Update bmc submodule for multi-…, 1b0cc3b Update bmc submodule] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@546d765c55b7a1252a0d58ec5746b8368f429187": "546d765 chore(submodule): update bmc pointer to 75168ef2" | kind=Commit | source=git | neighbors=[BharatMC, dcb399b chore(submodule): update bmc po…, d927f80 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@548442dd47fe294decba6e7332df2be3567421cf": "548442d fix(submodules): update Bharat-core and bmc with reward deduplication f…" | kind=Commit | source=git | neighbors=[BharatMC, e9b4387 chore(submodule): update Bharat…, 6915963 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@5513457eefaa604f6bd812c6457e621dce4ff8ce": "5513457 Fix proxy status clock desync" | kind=Commit | source=git | neighbors=[BharatMC, 4b8bdbb Fix: Add active players to anal…, 86a2a27 Update status and server activi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@5661f829e87217db07fc684719d167183525902e": "5661f82 chore(submodule): update bmc pointer to 4e53f1e3" | kind=Commit | source=git | neighbors=[BharatMC, f354afb docs(rules): update restricted …, dd45a6f feat(skills): install 59 Uxcel …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@566b32d2f7cf4f5551a978a29b89345607ffc8a7": "566b32d chore: update bmc submodule with titles modal and combat profile badge" | kind=Commit | source=git | neighbors=[3f35706 chore(submodule): point to late…, BharatMC, 4aac7bc chore: update bmc submodule wit…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@56d68d5ec04385e974443901d537248bc2b7460a": "56d68d5 chore: update bmc submodule with numeric product_id fixes" | kind=Commit | source=git | neighbors=[BharatMC, 47211af fix(analytics): accurately clas…, fbbca45 chore: update bmc submodule wit…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@56eb65c1a1d30c8fb5fde593e2a0bdab1710c1ec": "56eb65c chore(graph): update engram for support side-by-side layout fix" | kind=Commit | source=git | neighbors=[322bc43 chore(graph): update engram for…, BharatMC, e38001c chore(tickets): update bmc tick…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@570be602902cfe245346604bf89c4b73c18dd91e": "570be60 chore: update bmc submodule with LuckPerms forum ranks and sync graphify" | kind=Commit | source=git | neighbors=[0eec5ba chore: update bmc submodule (li…, BharatMC, 210c25a ci: pre-install in-house bharat…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@5750c1262c2a91407d0f47a0ef0502019cbd9c3b": "5750c12 chore(submodule): update bmc pointer to c7dec89f (player activity track…" | kind=Commit | source=git | neighbors=[BharatMC, a63b8c3 chore(submodule): update bmc po…, 5da1835 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@583a62aed276556dc318d891007b97b3a4f000bf": "583a62a chore: update bmc submodule pointer to 0636cf11 (owner self-modificatio…" | kind=Commit | source=git | neighbors=[511406b fix: topup order initiation res…, BharatMC, fbf144d feat: link bmc submodule with d…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@58d687f41cd5ca79f22de3f0b1c276a4283ad415": "58d687f chore(submodule): update bmc with BMC coin economy 1:12 conversion and …" | kind=Commit | source=git | neighbors=[BharatMC, 0e4edad chore(submodule): update bmc wi…, b694478 fix(redeem): enforce strict 16-…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@5c8c813c4d2aff8a66d15222165d9d821fb5b7f7": "5c8c813 fix: resolve lower-resolution horizontal scrolling and mobile toast ove…" | kind=Commit | source=git | neighbors=[464c847 feat: integrate blinkit-grade s…, BharatMC, aad2374 chore(submodules): update bmc a…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@5c99b0d6c8cd523e9418f57d54543334310b8189": "5c99b0d chore(submodule): update bmc pointer with v=t2 tag" | kind=Commit | source=git | neighbors=[371ca47 chore(submodule): update bmc po…, BharatMC, 4a2c580 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@5da1835934bcb64ef4425378b812cda9becda54f": "5da1835 chore(submodule): update bmc pointer with chatbox height limit fix" | kind=Commit | source=git | neighbors=[51b5c06 feat(social): bridge in-game /m…, BharatMC, 5750c12 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@5e6d5b02e6ade7d797ae40143ad2c5a608b0bebf": "5e6d5b0 chore(submodule): update bmc pointer with category and server og genera…" | kind=Commit | source=git | neighbors=[BharatMC, eebbc65 chore(submodule): update bmc po…, 67a8b02 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@61ac0de278f9d31958e94b1777348b085ce8ba56": "61ac0de chore(submodule): update bmc pointer with platform-aware OG image gener…" | kind=Commit | source=git | neighbors=[BharatMC, 0ec74bf chore(submodule): update bmc po…, cc5a5e7 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@62850dd941ea1a462d13126912197aebc02cbc12": "62850dd style(topup): update submodule bmc with transparent badge pill and stor…" | kind=Commit | source=git | neighbors=[BharatMC, c103a89 chore(BharatMC V5.0): automated…, 243643c chore: update bmc submodule poi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@6307c0d7c2f3c6882a9bc3a770e7c0b8cfe0d574": "6307c0d chore(BharatMC V5.0): automated sync updates on 2026-11-12 19:17:47" | kind=Commit | source=git | neighbors=[13fe33d chore: update bharatmc-docs and…, BharatMC, 34e187c chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@634f343df500b057fc1ceed3e71a561263c3d1fa": "634f343 ci(core): add automated GitHub Actions build and release workflow for B…" | kind=Commit | source=git | neighbors=[BharatMC, 756b8cd docs: add comprehensive documen…, d00c268 feat(core): fix Bedrock forms, …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@6354043a20ce3509e81bbfccae9c09bb4cad377e": "6354043 chore(bmc): update bmc pointer with spending dashboard routes" | kind=Commit | source=git | neighbors=[BharatMC, 81f9efe chore(submodule): update bmc po…, e152c09 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@6393c8c209e5875d22554f98f86e0ffbfd30b7b7": "6393c8c chore(submodule): update bmc pointer with social meta fix" | kind=Commit | source=git | neighbors=[BharatMC, aa3f427 chore(submodule): update bmc po…, b3564c2 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@640ead57da0ed2d7352787d11b4e782eccfd7efc": "640ead5 chore(submodule): update bmc pointer with topup og generator" | kind=Commit | source=git | neighbors=[BharatMC, 371ca47 chore(submodule): update bmc po…, f62bf52 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@67a8b0246278c10312e14e5bf60c9af13cab220f": "67a8b02 chore(submodule): update bmc pointer with direct canonical og:image URL" | kind=Commit | source=git | neighbors=[0b67c5a chore(submodule): update bmc po…, BharatMC, 5e6d5b0 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@67c1ce7c5623ece81a7c96642202e9f17b5d281d": "67c1ce7 Update bmc submodule: fix pg type error" | kind=Commit | source=git | neighbors=[BharatMC, b228fc5 Sync: SEO improvements and vari…, d57f4b6 Update bmc submodule: fix TS254…] | lang=fr
- "commit:repo:github.com/brdshado/BharatMC@6907bc20d39fd6f31fccf0f9cf94b632980a450f": "6907bc2 feat: shortlink redirection system and admin manager for bmc.best" | kind=Commit | source=git | neighbors=[core-split, db7a43a fix(core): migrate to native pr…, b19e2ca feat(core): implement vanish pr…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@69159633cd1430f4f0fb372579eca6facff19962": "6915963 chore(submodule): update bmc pointer after dynamic pricing validation d…" | kind=Commit | source=git | neighbors=[4ebe5d4 chore(submodule): update bmc po…, BharatMC, 548442d fix(submodules): update Bharat-…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@6b661962156755a381de9d8455842705d2878714": "6b66196 chore(submodules): update Bharat-core submodule pointer to b6a6646" | kind=Commit | source=git | neighbors=[BharatMC, 941c992 chore(submodules): update Bhara…, fae307c chore(submodules): update Bhara…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@6c91cda1191d09117c5b092644c2bf26dc2edfb3": "6c91cda feat(ui): update bmc submodule with redesigned global navbar and motion…" | kind=Commit | source=git | neighbors=[3f741db docs(architecture): archive com…, BharatMC, 37f8cfc style(ui): update bmc submodule…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@6d10f53a32a6db153d82b47cc2c2921f5f1aff83": "6d10f53 chore: update bmc submodule pointer" | kind=Commit | source=git | neighbors=[BharatMC, 26d8f8c chore: update bmc submodule poi…, 73363e8 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@6efc66fa61476eb8beccccdb558933693280541e": "6efc66f chore(bmc): update bmc pointer with ticket bot and mongo config" | kind=Commit | source=git | neighbors=[BharatMC, bebb817 chore(bmc): update bmc submodul…, 417f204 Fix NoClassDefFoundError by rem…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@6ffdbda89a1bf331068f9992be56bfcff4df4748": "6ffdbda chore: update bmc submodule pointer to 6a3e5e2b" | kind=Commit | source=git | neighbors=[4c4bf75 chore: update bmc submodule poi…, BharatMC, 2411bf3 chore: update bmc submodule poi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@728a94632ad04a30058f07ac26974d92277b1c55": "728a946 fix: update bmc submodule pointer for sleek minimal donation card" | kind=Commit | source=git | neighbors=[BharatMC, 1f06dea fix: update bmc submodule point…, c4bb355 fix: update bmc submodule point…] | lang=en

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-033.json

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
