# Node Description Batch 37 of 127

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

- "commit:repo:github.com/brdshado/BharatMC@cc5a5e79fb2ebc2f09607dc06fb7b0bb5ab2d5ce": "cc5a5e7 chore(submodule): update bmc pointer with CIDR+UA scanner fixes" | kind=Commit | source=git | neighbors=[aa3f427 chore(submodule): update bmc po…, BharatMC, 61ac0de chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@cdbd68a13d91c876c7f4c7c6f329350e6234d6a9": "cdbd68a chore(submodule): update bmc pointer to e9f741a0 (pure cash analytics &…" | kind=Commit | source=git | neighbors=[BharatMC, 2169921 chore(submodule): update bmc re…, d2f18a4 chore(submodule): update bmc po…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@cf6ba04bc660996247063ada0b8a524353d5da67": "cf6ba04 chore: update bmc ticketing/redis fixes and Graphify knowledge graph" | kind=Commit | source=git | neighbors=[90d0c4d chore(submodule): update bmc su…, BharatMC, 9e5f111 chore: update bmc ticketing/red…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@cf927e41345ae9a075b01dfe568db0f9b226f4f9": "cf927e4 docs(rules): document separate VPS architecture for web/db vs proxy/gam…" | kind=Commit | source=git | neighbors=[BharatMC, 51b5c06 feat(social): bridge in-game /m…, f2bd984 fix(social): sync bmc submodule…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@cfe2dc1bb6f85c32c0800ac0bc32b3a56f1040b9": "cfe2dc1 chore: update bmc submodule to include cart and checkout fixes" | kind=Commit | source=git | neighbors=[347fb9e chore: update bmc submodule ref…, BharatMC, b404a0a chore: update bmc submodule wit…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@cff61092f3616704b136e44286e508c7067d50dc": "cff6109 fix(bmc): update submodule with admin tiers permissions fallback" | kind=Commit | source=git | neighbors=[3499aeb feat(bmc): update bmc submodule…, BharatMC, 42377fd chore(bmc): update bmc submodul…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@d00c268e615b6559178883de0bd652e73063cb0f": "d00c268 feat(core): fix Bedrock forms, Caffeine cache, vote/store configs separ…" | kind=Commit | source=git | neighbors=[BharatMC, 634f343 ci(core): add automated GitHub …, 76592c3 fix: resolve [Missing: msg.sent…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@d1ffa972d67f14a8109098a71d77a227257969e4": "d1ffa97 chore: ignore build and gradle cache artifacts across repository" | kind=Commit | source=git | neighbors=[BharatMC, 23c57b5 build: set targetJavaVersion to…, 44f2d67 fix(login): resolve auth-limbo …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@d2f18a432fe1301d550b28156066d699cdf8b96c": "d2f18a4 chore(submodule): update bmc pointer to latest production commit f915da…" | kind=Commit | source=git | neighbors=[3a527b2 chore(submodule): update bmc re…, BharatMC, cdbd68a chore(submodule): update bmc po…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@d3fb8aea08c1164ff98e11f208924b3d3e321c12": "d3fb8ae chore(submodule): bump bmc submodule to fe26102e" | kind=Commit | source=git | neighbors=[BharatMC, 363bbb5 chore(submodule): bump bmc subm…, ede902c chore: update bmc submodule poi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@d53ca44366754149f4238f64b249f960eb0a0199": "d53ca44 chore(submodules): update Bharat-core submodule pointer to 8270503" | kind=Commit | source=git | neighbors=[4a083ee chore(submodules): update Bhara…, BharatMC, 90ed06e feat(notifications): update bmc…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@d56d872c3efc5febd3e5bbeb0c3d833286e9644f": "d56d872 chore(submodule): update bmc reference for wallet transaction enum fix" | kind=Commit | source=git | neighbors=[a60a901 chore(submodule): update bmc re…, BharatMC, 3f741db docs(architecture): archive com…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@d57f4b69b49f9df1f4d16ebe414dcfcd6599a10f": "d57f4b6 Update bmc submodule: fix TS2540 in testboost command" | kind=Commit | source=git | neighbors=[BharatMC, 67c1ce7 Update bmc submodule: fix pg ty…, 84057ec Update bmc submodule with lates…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@d681d98b50da2d60bfb8c0614cc22606f15e5591": "d681d98 chore: update bmc submodule for persistent Step 4 delivery verification" | kind=Commit | source=git | neighbors=[0a3c249 chore: update bmc submodule for…, BharatMC, 7d17df0 chore: update bmc submodule for…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@d927f80d21c641682dbc68aa5fb69fa4c27560a4": "d927f80 chore(submodule): update bmc pointer to 356c268d" | kind=Commit | source=git | neighbors=[338745d chore(submodule): update bmc po…, BharatMC, 546d765 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@db7a43aed4f9914bd49329d7b6cbdec564ff9d85": "db7a43a fix(core): migrate to native prisma transactions, resolve stuck queued …" | kind=Commit | source=git | neighbors=[6907bc2 feat: shortlink redirection sys…, core-split, acb3f87 feat(core): fix Bedrock forms, …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@dbd84bac4bc8889c8fbcf7342e91305c8337df5c": "dbd84ba Update bmc submodule: currency to Rs and fix invoice dates" | kind=Commit | source=git | neighbors=[0cf9f08 Update bmc submodule: unlinked …, BharatMC, 402de98 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@dcb399bdb0e6f0063394e1d738f758a55cd9e9ec": "dcb399b chore(submodule): update bmc pointer to 63be3431" | kind=Commit | source=git | neighbors=[546d765 chore(submodule): update bmc po…, BharatMC, 5595271 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@dd45a6f1d96b3d49e5d892d2b9d8704e58670304": "dd45a6f feat(skills): install 59 Uxcel product & UX skills" | kind=Commit | source=git | neighbors=[1dccd5f chore(submodule): update bmc po…, BharatMC, 5661f82 chore(submodule): update bmc po…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@de35608f8a12487a169cf4a421cc7eab68576d0f": "de35608 fix: update bmc submodule pointer for ioredis username auth fix" | kind=Commit | source=git | neighbors=[cb51ebd fix: update bmc submodule point…, BharatMC, c4bb355 fix: update bmc submodule point…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@deca894b197829e0afb718b84891e1c0776e749b": "deca894 chore: update bmc submodule for toast visibilityState and 24h social ti…" | kind=Commit | source=git | neighbors=[1ebad78 chore: update bmc submodule for…, BharatMC, ffb4117 chore: update bmc submodule for…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@ded6aff2e92cbc9bad0f6cdc58195942185df7a7": "ded6aff chore(bmc): update submodule pointer for spending clean database sync" | kind=Commit | source=git | neighbors=[920d75c chore(submodule): update bmc to…, BharatMC, f5601bd chore(bmc): update submodule po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@e031f6657ad77e58a749caf37e948afe2d2707b0": "e031f66 chore(submodule): update bmc reference" | kind=Commit | source=git | neighbors=[89322c9 fix(core): migrate to native pr…, BharatMC, 26afc4f chore(submodule): update bmc re…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@e0a34d3b96baeba0a0d21e37db647512e5597a87": "e0a34d3 chore: update bmc submodule pointer to 1747af76 (Database Activity Logs…" | kind=Commit | source=git | neighbors=[8d17042 chore: update bmc submodule wit…, BharatMC, 01912da Update bmc submodule: Generate …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@e0f1d1d04b704c0d0eb0a97803985d71be680418": "e0f1d1d chore: sync all submodules and latest doc updates" | kind=Commit | source=git | neighbors=[cff486a feat(perks): add zero-lag /getp…, BharatMC, a04f25e chore: update Bharat-core submo…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@e152c090eea009290782a43018cca43f05be786c": "e152c09 chore(submodule): update bmc pointer after profile and admin fixes" | kind=Commit | source=git | neighbors=[4a9968e chore(submodule): update bmc wi…, BharatMC, 6354043 chore(bmc): update bmc pointer …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@e3491d66048e84c3ef88db9fe949593d7dc3c3fc": "e3491d6 chore(submodule): bump bmc pointer to bb6ef8e9" | kind=Commit | source=git | neighbors=[b907790 chore(submodule): bump bmc poin…, BharatMC, 3165132 chore(submodule): bump bmc poin…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@e3746228fd2e19cbf539c179ef00981052e4b0eb": "e374622 fix(store): sync bmc submodule with category fk fix and unlisted server…" | kind=Commit | source=git | neighbors=[bd64c47 chore(bmc): update submodule po…, BharatMC, 338745d chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@e38001c0c543cb2b8be9e95000ded01e4e957e75": "e38001c chore(tickets): update bmc ticket creation polling and graphify index" | kind=Commit | source=git | neighbors=[56eb65c chore(graph): update engram for…, BharatMC, f3a885d chore(tickets): update bmc tick…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@e43f462acb334eb0136188b4228d3f22de8221dc": "e43f462 Fix missing listener block for VOTE_STATUS_RESPONSE in RedisSyncManager" | kind=Commit | source=git | neighbors=[a3d4290 Sync: SEO improvements and vari…, core-split, 042e133 Add Data Import/Export feature] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@e4fe79e907e0951b6381bd4e74de19562abb7dfc": "e4fe79e chore(submodule): update bmc reference for creator rank revocation unif…" | kind=Commit | source=git | neighbors=[34e187c chore(submodule): update bmc po…, BharatMC, 3a527b2 chore(submodule): update bmc re…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@e6d9d75caf75ef9f1f988b18d176e6f13d07309f": "e6d9d75 update bmc submodule with GlobalAirdropWidget" | kind=Commit | source=git | neighbors=[ac16c8f update bmc submodule with user …, BharatMC, f6f11de chore(submodules): update Bhara…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@e9b43871650eb6cd26c4f8e6692af3cdd8772ea1": "e9b4387 chore(submodule): update Bharat-core pointer with centralized fly and g…" | kind=Commit | source=git | neighbors=[548442d fix(submodules): update Bharat-…, BharatMC, 8ddd79a chore(submodule): sync Bharat-c…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@ea058f93b65c69186588e42b9baa4a78116e2aee": "ea058f9 chore(submodule): update bmc reference to 6853f648" | kind=Commit | source=git | neighbors=[3dddfc8 chore(submodule): update bmc re…, BharatMC, 4904b30 chore: update bmc submodule to …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@eaa94da5a7f8d5eaeb720d2922383ad9269ef417": "eaa94da chore(submodule): update bmc to latest session and stats fix" | kind=Commit | source=git | neighbors=[81f9efe chore(submodule): update bmc po…, BharatMC, 920d75c chore(submodule): update bmc to…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@eab8cee0068d51372840a044dfd71e20894104d5": "eab8cee Refactor RolesManagementPage permissions UI" | kind=Commit | source=git | neighbors=[923c343 feat: complete visitor intellig…, BharatMC, 0bd9921 Fix RoleManagementPage UI sizin…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@ede902c4b2a3a67c706f3aec5c21c6e1bc0e2cf8": "ede902c chore: update bmc submodule pointer to 154300d0" | kind=Commit | source=git | neighbors=[98e4657 chore: update bmc submodule poi…, BharatMC, d3fb8ae chore(submodule): bump bmc subm…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@eea89836a1546e1ea71807f18226f1ab8d355412": "eea8983 chore: cleanup scrap files, update bmc submodule pointer and sync core …" | kind=Commit | source=git | neighbors=[bacf14d feat(ticketing): unified multi-…, core-split, b19e2ca feat(core): implement vanish pr…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@eebbc65347b0c364520d62b31692ce20d41d8935": "eebbc65 chore(submodule): update bmc pointer with image resolution and cache co…" | kind=Commit | source=git | neighbors=[5e6d5b0 chore(submodule): update bmc po…, BharatMC, f62bf52 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@ef1e87211fe6afaa9f498bcb844e542546236d8d": "ef1e872 chore(submodule): advance bmc to 2c8e3e87 with video quota 0/2 fix" | kind=Commit | source=git | neighbors=[8f84650 chore(submodule): advance bmc t…, BharatMC, c3fb374 chore(submodule): bump bmc subm…] | lang=en

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-036.json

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
