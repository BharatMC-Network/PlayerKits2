# Node Description Batch 33 of 121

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

- "commit:repo:github.com/brdshado/BharatMC@5da1835934bcb64ef4425378b812cda9becda54f": "5da1835 chore(submodule): update bmc pointer with chatbox height limit fix" | kind=Commit | source=git | neighbors=[51b5c06 feat(social): bridge in-game /m…, BharatMC, 5750c12 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@5e6d5b02e6ade7d797ae40143ad2c5a608b0bebf": "5e6d5b0 chore(submodule): update bmc pointer with category and server og genera…" | kind=Commit | source=git | neighbors=[BharatMC, eebbc65 chore(submodule): update bmc po…, 67a8b02 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@61ac0de278f9d31958e94b1777348b085ce8ba56": "61ac0de chore(submodule): update bmc pointer with platform-aware OG image gener…" | kind=Commit | source=git | neighbors=[BharatMC, 0ec74bf chore(submodule): update bmc po…, cc5a5e7 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@62850dd941ea1a462d13126912197aebc02cbc12": "62850dd style(topup): update submodule bmc with transparent badge pill and stor…" | kind=Commit | source=git | neighbors=[243643c chore: update bmc submodule poi…, BharatMC, c103a89 chore(BharatMC V5.0): automated…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@634f343df500b057fc1ceed3e71a561263c3d1fa": "634f343 ci(core): add automated GitHub Actions build and release workflow for B…" | kind=Commit | source=git | neighbors=[BharatMC, 756b8cd docs: add comprehensive documen…, d00c268 feat(core): fix Bedrock forms, …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@6393c8c209e5875d22554f98f86e0ffbfd30b7b7": "6393c8c chore(submodule): update bmc pointer with social meta fix" | kind=Commit | source=git | neighbors=[BharatMC, aa3f427 chore(submodule): update bmc po…, b3564c2 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@640ead57da0ed2d7352787d11b4e782eccfd7efc": "640ead5 chore(submodule): update bmc pointer with topup og generator" | kind=Commit | source=git | neighbors=[BharatMC, 371ca47 chore(submodule): update bmc po…, f62bf52 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@67a8b0246278c10312e14e5bf60c9af13cab220f": "67a8b02 chore(submodule): update bmc pointer with direct canonical og:image URL" | kind=Commit | source=git | neighbors=[0b67c5a chore(submodule): update bmc po…, BharatMC, 5e6d5b0 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@67c1ce7c5623ece81a7c96642202e9f17b5d281d": "67c1ce7 Update bmc submodule: fix pg type error" | kind=Commit | source=git | neighbors=[BharatMC, b228fc5 Sync: SEO improvements and vari…, d57f4b6 Update bmc submodule: fix TS254…] | lang=fr
- "commit:repo:github.com/brdshado/BharatMC@6907bc20d39fd6f31fccf0f9cf94b632980a450f": "6907bc2 feat: shortlink redirection system and admin manager for bmc.best" | kind=Commit | source=git | neighbors=[core-split, db7a43a fix(core): migrate to native pr…, b19e2ca feat(core): implement vanish pr…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@6b661962156755a381de9d8455842705d2878714": "6b66196 chore(submodules): update Bharat-core submodule pointer to b6a6646" | kind=Commit | source=git | neighbors=[BharatMC, 941c992 chore(submodules): update Bhara…, fae307c chore(submodules): update Bhara…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@6c91cda1191d09117c5b092644c2bf26dc2edfb3": "6c91cda feat(ui): update bmc submodule with redesigned global navbar and motion…" | kind=Commit | source=git | neighbors=[3f741db docs(architecture): archive com…, BharatMC, 37f8cfc style(ui): update bmc submodule…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@6d10f53a32a6db153d82b47cc2c2921f5f1aff83": "6d10f53 chore: update bmc submodule pointer" | kind=Commit | source=git | neighbors=[BharatMC, 26d8f8c chore: update bmc submodule poi…, 73363e8 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@6efc66fa61476eb8beccccdb558933693280541e": "6efc66f chore(bmc): update bmc pointer with ticket bot and mongo config" | kind=Commit | source=git | neighbors=[BharatMC, bebb817 chore(bmc): update bmc submodul…, 417f204 Fix NoClassDefFoundError by rem…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@6ffdbda89a1bf331068f9992be56bfcff4df4748": "6ffdbda chore: update bmc submodule pointer to 6a3e5e2b" | kind=Commit | source=git | neighbors=[4c4bf75 chore: update bmc submodule poi…, BharatMC, 2411bf3 chore: update bmc submodule poi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@728a94632ad04a30058f07ac26974d92277b1c55": "728a946 fix: update bmc submodule pointer for sleek minimal donation card" | kind=Commit | source=git | neighbors=[BharatMC, 1f06dea fix: update bmc submodule point…, c4bb355 fix: update bmc submodule point…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@73363e8fb8f40ee93a3923e42b84a38f59f132ba": "73363e8 chore(submodule): update bmc pointer to a6e3f5cd" | kind=Commit | source=git | neighbors=[BharatMC, 6d10f53 chore: update bmc submodule poi…, 95ba54b chore: update bmc submodule poi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@7464fb020eec4a672894db1dc1d9890a98ec4097": "7464fb0 chore(submodule): bump Bharat-core with Location import fix" | kind=Commit | source=git | neighbors=[BharatMC, 87af702 chore(submodule): bump bmc subm…, c273689 chore(submodule): bump Bharat-c…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@7610384e5e6592901e144eabc3b48e2a577d6d8e": "7610384 chore: update bmc submodule to include store order status redesign" | kind=Commit | source=git | neighbors=[06ab01c chore(submodule): bump bmc subm…, BharatMC, 20cb3a4 chore: update bmc submodule for…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@769161e2fdb0d78d0f6a66f486540e84046e01ec": "769161e chore: update bmc submodule pointer to d6f06a4c" | kind=Commit | source=git | neighbors=[BharatMC, b24248b chore(BharatMC V5.0): automated…, cfd4cbc chore(BharatMC V5.0): automated…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@771d2cfd31b0b485ab74d540efc40c06b2ee0ce8": "771d2cf chore(submodule): bump Bharat-core with H2 SQL syntax fix for getUUIDFr…" | kind=Commit | source=git | neighbors=[29a7478 chore(submodule): bump Bharat-c…, BharatMC, c273689 chore(submodule): bump Bharat-c…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@7cfc39dd7ba7059968e3525b23cf9bab9e675a9d": "7cfc39d chore(submodule): update bmc pointer to a9555d3e" | kind=Commit | source=git | neighbors=[1c9d4e5 chore(submodule): update bmc po…, BharatMC, 95ba54b chore: update bmc submodule poi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@7d17df06706c19ecd086846d30698f4a70ef4bc3": "7d17df0 chore: update bmc submodule for clean order status backgrounds" | kind=Commit | source=git | neighbors=[BharatMC, 5220e6a chore: update bmc submodule for…, d681d98 chore: update bmc submodule for…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@7d7e6ea7bbe0eecace8ca6523414dee2aead1f3b": "7d7e6ea chore(submodule): sync bmc pointer to 91923457 (db discord oauth)" | kind=Commit | source=git | neighbors=[402de98 chore(submodule): update bmc po…, BharatMC, b53415a chore(submodule): sync bmc poin…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@7e5ebadb8041ba125ec638cf7bd4fbe1c318ad93": "7e5ebad chore: update bmc submodule with creator vanity coupon fix" | kind=Commit | source=git | neighbors=[0f3e0d7 chore: update bmc submodule wit…, BharatMC, 85079f4 chore: update bmc submodule wit…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@8124ffb8fab7142d175ebf2245f021065f28b542": "8124ffb chore: update bmc submodule with unlisted product isolation & admin UX …" | kind=Commit | source=git | neighbors=[BharatMC, 511406b fix: topup order initiation res…, ffb9527 chore: update bmc submodule for…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@84057ec501be70fa03ffdabdfbe11701ccc942cc": "84057ec Update bmc submodule with latest features" | kind=Commit | source=git | neighbors=[BharatMC, d57f4b6 Update bmc submodule: fix TS254…, 67bc0ce feat: implement force_execute f…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@8489201fe1e086af41a867ce97774fbe1dd5f788": "8489201 fix(notifications): update bmc submodule with streamlined notifications…" | kind=Commit | source=git | neighbors=[BharatMC, 1dccd5f chore(submodule): update bmc po…, c94aa0e fix(notifications): update bmc …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@85079f46d11c23fd2c08d9634661d4d8fb30438c": "85079f4 chore: update bmc submodule with creator vanity coupon UX and validation" | kind=Commit | source=git | neighbors=[7e5ebad chore: update bmc submodule wit…, BharatMC, 93f0350 feat(achievements): move achiev…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@865e212b80139762f8ab8f4f8b78934b5ec16cee": "865e212 Update bmc submodule for wallet balance real-time sync" | kind=Commit | source=git | neighbors=[5112554 chore(submodule): update bmc po…, BharatMC, 4495ce6 Update bmc submodule with order…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@86ea2ca66d6473a5eacf08280b9b8034f710b94d": "86ea2ca chore(submodule): bump bmc pointer to 80e7c59f and update Caddyfile" | kind=Commit | source=git | neighbors=[3165132 chore(submodule): bump bmc poin…, BharatMC, fc5731f chore(submodule): bump bmc poin…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@87af7023d9ed9cf2a46fe6cae0d0d7f380a71973": "87af702 chore(submodule): bump bmc submodule to c5ec6b33 (global quick chat)" | kind=Commit | source=git | neighbors=[7464fb0 chore(submodule): bump Bharat-c…, BharatMC, 8f0dac4 chore(submodule): bump Bharat-c…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@8d17042a1608e84463de569870a0fbb7393abbf6": "8d17042 chore: update bmc submodule with AI article detection and callout fixes" | kind=Commit | source=git | neighbors=[BharatMC, e0a34d3 chore: update bmc submodule poi…, ab4125e chore(BharatMC V5.0): automated…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@8f0dac4ce4ba5185ca6a18eaef4664218010f5c1": "8f0dac4 chore(submodule): bump Bharat-core with configurable screenshare/freeze…" | kind=Commit | source=git | neighbors=[87af702 chore(submodule): bump bmc subm…, BharatMC, 956363a fix(store): bump submodule poin…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@90d0c4d1a6c4e7f810cb1685d5670e919ace979e": "90d0c4d chore(submodule): update bmc submodule pointer" | kind=Commit | source=git | neighbors=[0454170 chore(submodule): update Bharat…, BharatMC, cf6ba04 chore: update bmc ticketing/red…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@90ed06e09a5f07ac4e71b1d1d94ee173c48eb563": "90ed06e feat(notifications): update bmc submodule with notification redesign an…" | kind=Commit | source=git | neighbors=[BharatMC, 1262510 chore(submodules): update Bhara…, d53ca44 chore(submodules): update Bhara…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@923c34310c62fa0a77f82e1191c68137baca5a79": "923c343 feat: complete visitor intelligence and suspected alts implementation" | kind=Commit | source=git | neighbors=[BharatMC, eab8cee Refactor RolesManagementPage pe…, 84a882e fix: resolve BMC coins not work…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@941c992f7024b6047c300107e49b417404d766e0": "941c992 chore(submodules): update Bharat-core submodule pointer to 3383eac" | kind=Commit | source=git | neighbors=[6b66196 chore(submodules): update Bhara…, BharatMC, b60b16e chore(submodules): update BMC-O…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@95ba54b1a7437c971bd8de61197f4b3a670c24a1": "95ba54b chore: update bmc submodule pointer" | kind=Commit | source=git | neighbors=[7cfc39d chore(submodule): update bmc po…, BharatMC, 73363e8 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@963a40aed84cf2361c02e70c2f1f00411523a219": "963a40a chore(submodule): bump Bharat-core with kit-linking and PlayerKits2 sto…" | kind=Commit | source=git | neighbors=[BharatMC, 29a7478 chore(submodule): bump Bharat-c…, 99270cb chore(submodule): update bmc su…] | lang=en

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
