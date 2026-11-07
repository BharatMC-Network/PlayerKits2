# Node Description Batch 32 of 118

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

- "commit:repo:github.com/brdshado/BharatMC@56d68d5ec04385e974443901d537248bc2b7460a": "56d68d5 chore: update bmc submodule with numeric product_id fixes" | kind=Commit | source=git | neighbors=[BharatMC, 47211af fix(analytics): accurately clas…, fbbca45 chore: update bmc submodule wit…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@570be602902cfe245346604bf89c4b73c18dd91e": "570be60 chore: update bmc submodule with LuckPerms forum ranks and sync graphify" | kind=Commit | source=git | neighbors=[0eec5ba chore: update bmc submodule (li…, BharatMC, 210c25a ci: pre-install in-house bharat…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@5750c1262c2a91407d0f47a0ef0502019cbd9c3b": "5750c12 chore(submodule): update bmc pointer to c7dec89f (player activity track…" | kind=Commit | source=git | neighbors=[BharatMC, a63b8c3 chore(submodule): update bmc po…, 5da1835 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@583a62aed276556dc318d891007b97b3a4f000bf": "583a62a chore: update bmc submodule pointer to 0636cf11 (owner self-modificatio…" | kind=Commit | source=git | neighbors=[511406b fix: topup order initiation res…, BharatMC, fbf144d feat: link bmc submodule with d…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@58d687f41cd5ca79f22de3f0b1c276a4283ad415": "58d687f chore(submodule): update bmc with BMC coin economy 1:12 conversion and …" | kind=Commit | source=git | neighbors=[BharatMC, 0e4edad chore(submodule): update bmc wi…, b694478 fix(redeem): enforce strict 16-…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@5da1835934bcb64ef4425378b812cda9becda54f": "5da1835 chore(submodule): update bmc pointer with chatbox height limit fix" | kind=Commit | source=git | neighbors=[51b5c06 feat(social): bridge in-game /m…, BharatMC, 5750c12 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@62850dd941ea1a462d13126912197aebc02cbc12": "62850dd style(topup): update submodule bmc with transparent badge pill and stor…" | kind=Commit | source=git | neighbors=[243643c chore: update bmc submodule poi…, BharatMC, c103a89 chore(BharatMC V5.0): automated…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@634f343df500b057fc1ceed3e71a561263c3d1fa": "634f343 ci(core): add automated GitHub Actions build and release workflow for B…" | kind=Commit | source=git | neighbors=[BharatMC, 756b8cd docs: add comprehensive documen…, d00c268 feat(core): fix Bedrock forms, …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@67c1ce7c5623ece81a7c96642202e9f17b5d281d": "67c1ce7 Update bmc submodule: fix pg type error" | kind=Commit | source=git | neighbors=[BharatMC, b228fc5 Sync: SEO improvements and vari…, d57f4b6 Update bmc submodule: fix TS254…] | lang=fr
- "commit:repo:github.com/brdshado/BharatMC@6907bc20d39fd6f31fccf0f9cf94b632980a450f": "6907bc2 feat: shortlink redirection system and admin manager for bmc.best" | kind=Commit | source=git | neighbors=[core-split, db7a43a fix(core): migrate to native pr…, b19e2ca feat(core): implement vanish pr…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@6c91cda1191d09117c5b092644c2bf26dc2edfb3": "6c91cda feat(ui): update bmc submodule with redesigned global navbar and motion…" | kind=Commit | source=git | neighbors=[3f741db docs(architecture): archive com…, BharatMC, 37f8cfc style(ui): update bmc submodule…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@6d10f53a32a6db153d82b47cc2c2921f5f1aff83": "6d10f53 chore: update bmc submodule pointer" | kind=Commit | source=git | neighbors=[BharatMC, 26d8f8c chore: update bmc submodule poi…, 73363e8 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@6efc66fa61476eb8beccccdb558933693280541e": "6efc66f chore(bmc): update bmc pointer with ticket bot and mongo config" | kind=Commit | source=git | neighbors=[417f204 Fix NoClassDefFoundError by rem…, BharatMC, bebb817 chore(bmc): update bmc submodul…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@6ffdbda89a1bf331068f9992be56bfcff4df4748": "6ffdbda chore: update bmc submodule pointer to 6a3e5e2b" | kind=Commit | source=git | neighbors=[4c4bf75 chore: update bmc submodule poi…, BharatMC, 2411bf3 chore: update bmc submodule poi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@728a94632ad04a30058f07ac26974d92277b1c55": "728a946 fix: update bmc submodule pointer for sleek minimal donation card" | kind=Commit | source=git | neighbors=[BharatMC, 1f06dea fix: update bmc submodule point…, c4bb355 fix: update bmc submodule point…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@73363e8fb8f40ee93a3923e42b84a38f59f132ba": "73363e8 chore(submodule): update bmc pointer to a6e3f5cd" | kind=Commit | source=git | neighbors=[BharatMC, 6d10f53 chore: update bmc submodule poi…, 95ba54b chore: update bmc submodule poi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@7610384e5e6592901e144eabc3b48e2a577d6d8e": "7610384 chore: update bmc submodule to include store order status redesign" | kind=Commit | source=git | neighbors=[06ab01c chore(submodule): bump bmc subm…, BharatMC, 20cb3a4 chore: update bmc submodule for…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@769161e2fdb0d78d0f6a66f486540e84046e01ec": "769161e chore: update bmc submodule pointer to d6f06a4c" | kind=Commit | source=git | neighbors=[BharatMC, b24248b chore(BharatMC V5.0): automated…, cfd4cbc chore(BharatMC V5.0): automated…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@7cfc39dd7ba7059968e3525b23cf9bab9e675a9d": "7cfc39d chore(submodule): update bmc pointer to a9555d3e" | kind=Commit | source=git | neighbors=[1c9d4e5 chore(submodule): update bmc po…, BharatMC, 95ba54b chore: update bmc submodule poi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@7d17df06706c19ecd086846d30698f4a70ef4bc3": "7d17df0 chore: update bmc submodule for clean order status backgrounds" | kind=Commit | source=git | neighbors=[BharatMC, 5220e6a chore: update bmc submodule for…, d681d98 chore: update bmc submodule for…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@7d7e6ea7bbe0eecace8ca6523414dee2aead1f3b": "7d7e6ea chore(submodule): sync bmc pointer to 91923457 (db discord oauth)" | kind=Commit | source=git | neighbors=[402de98 chore(submodule): update bmc po…, BharatMC, b53415a chore(submodule): sync bmc poin…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@7e5ebadb8041ba125ec638cf7bd4fbe1c318ad93": "7e5ebad chore: update bmc submodule with creator vanity coupon fix" | kind=Commit | source=git | neighbors=[0f3e0d7 chore: update bmc submodule wit…, BharatMC, 85079f4 chore: update bmc submodule wit…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@8124ffb8fab7142d175ebf2245f021065f28b542": "8124ffb chore: update bmc submodule with unlisted product isolation & admin UX …" | kind=Commit | source=git | neighbors=[BharatMC, 511406b fix: topup order initiation res…, ffb9527 chore: update bmc submodule for…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@84057ec501be70fa03ffdabdfbe11701ccc942cc": "84057ec Update bmc submodule with latest features" | kind=Commit | source=git | neighbors=[BharatMC, d57f4b6 Update bmc submodule: fix TS254…, 67bc0ce feat: implement force_execute f…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@85079f46d11c23fd2c08d9634661d4d8fb30438c": "85079f4 chore: update bmc submodule with creator vanity coupon UX and validation" | kind=Commit | source=git | neighbors=[7e5ebad chore: update bmc submodule wit…, BharatMC, 93f0350 feat(achievements): move achiev…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@865e212b80139762f8ab8f4f8b78934b5ec16cee": "865e212 Update bmc submodule for wallet balance real-time sync" | kind=Commit | source=git | neighbors=[5112554 chore(submodule): update bmc po…, BharatMC, 4495ce6 Update bmc submodule with order…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@8d17042a1608e84463de569870a0fbb7393abbf6": "8d17042 chore: update bmc submodule with AI article detection and callout fixes" | kind=Commit | source=git | neighbors=[BharatMC, e0a34d3 chore: update bmc submodule poi…, ab4125e chore(BharatMC V5.0): automated…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@923c34310c62fa0a77f82e1191c68137baca5a79": "923c343 feat: complete visitor intelligence and suspected alts implementation" | kind=Commit | source=git | neighbors=[84a882e fix: resolve BMC coins not work…, BharatMC, eab8cee Refactor RolesManagementPage pe…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@95ba54b1a7437c971bd8de61197f4b3a670c24a1": "95ba54b chore: update bmc submodule pointer" | kind=Commit | source=git | neighbors=[7cfc39d chore(submodule): update bmc po…, BharatMC, 73363e8 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@9a95d9f860c2d74e2c578a812523ffcd2dea2fee": "9a95d9f chore: update bmc submodule pointer to 4f971222" | kind=Commit | source=git | neighbors=[324e66f chore(rules): reinforce multi-r…, BharatMC, 4c4bf75 chore: update bmc submodule poi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@9b37567ade5bab25f2e9280f4b86b576ed0f9544": "9b37567 docs(rules): strengthen no_jar_deploy with strict local artifact isolat…" | kind=Commit | source=git | neighbors=[38da94a chore(submodule): sync bmc poin…, BharatMC, f2bd984 fix(social): sync bmc submodule…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@9b760970d837650c353507390288da9b02f1c44f": "9b76097 fix: all staff/perk commands accept CommandSender - console can now run…" | kind=Commit | source=git | neighbors=[3110073 fix: team getBaseLimit uses cor…, core-split, a3d4290 Sync: SEO improvements and vari…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@a3d42904270724a2ab53fb1f632aab92f32f1bf5": "a3d4290 Sync: SEO improvements and various plugin updates" | kind=Commit | source=git | neighbors=[9b76097 fix: all staff/perk commands ac…, core-split, e43f462 Fix missing listener block for …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@a60a90111a1c88d4d15e43f9b40edd0de94cd983": "a60a901 chore(submodule): update bmc reference for atomic plugin transaction" | kind=Commit | source=git | neighbors=[522d2ca chore(submodule): update bmc re…, BharatMC, d56d872 chore(submodule): update bmc re…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@a63b8c323f9e225902549e9d79f30d19e30bc400": "a63b8c3 chore(submodule): update bmc pointer to 7b58ea9e" | kind=Commit | source=git | neighbors=[5750c12 chore(submodule): update bmc po…, BharatMC, 184eb02 docs(rules): enforce continuous…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@a6fc1ef9e90ed33e8717af1345a69bee5f58e4a1": "a6fc1ef chore(BharatMC V5.0): automated sync updates on 2026-11-04 17:26:55" | kind=Commit | source=git | neighbors=[BharatMC, 243643c chore: update bmc submodule poi…, b4562a8 chore(submodule): update bmc wi…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@ab4125eefc332d4994982f8543b6bccfb180486c": "ab4125e chore(BharatMC V5.0): automated sync updates on 2026-11-05 01:21:49" | kind=Commit | source=git | neighbors=[BharatMC, 8d17042 chore: update bmc submodule wit…, b53415a chore(submodule): sync bmc poin…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@b19e2ca77ea3fce282b93fffc12dcbca49105d1f": "b19e2ca feat(core): implement vanish privacy tab/mention protection, persistent…" | kind=Commit | source=git | neighbors=[core-split, 6907bc2 feat: shortlink redirection sys…, eea8983 chore: cleanup scrap files, upd…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@b3c219489b17a426bfa08611bf7d2fed94febbcb": "b3c2194 chore(submodule): update bmc pointer to 775f6546 (topup live status & s…" | kind=Commit | source=git | neighbors=[43865fd chore(submodule): update bmc po…, BharatMC, 4075e73 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@b3ebde2da2fb52849e8631013d3dc00a2d567659": "b3ebde2 fix: team getBaseLimit uses correct config key 'default-max-members' (w…" | kind=Commit | source=git | neighbors=[BharatMC, 2a040d9 fix: all staff/perk commands ac…, 0e32948 revert: remove SchedulerUtil BC…] | lang=en

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-031.json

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
