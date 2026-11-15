# Node Description Batch 36 of 126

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

- "commit:repo:github.com/brdshado/BharatMC@abcb644cf4e12b0149dfe0bd633cf3199553599d": "abcb644 fix(bharatcore): update Bharat-core submodule pointer and engram graph" | kind=Commit | source=git | neighbors=[93f0350 feat(achievements): move achiev…, BharatMC, 139eb4e fix(voteparty): update submodul…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@ac16c8f10d98824653c2bc59285a91785be26c2d": "ac16c8f update bmc submodule with user profile cache fix and clean editor toolb…" | kind=Commit | source=git | neighbors=[BharatMC, e6d9d75 update bmc submodule with Globa…, b60b16e chore(submodules): update BMC-O…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@ae0a5435320c3b94cd9a07c0b16d9df6ad70f733": "ae0a543 chore(submodule): update bmc reference with social linking and achievem…" | kind=Commit | source=git | neighbors=[BharatMC, 3f35706 chore(submodule): point to late…, c6056c2 chore(submodule): update bmc wi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@b19e2ca77ea3fce282b93fffc12dcbca49105d1f": "b19e2ca feat(core): implement vanish privacy tab/mention protection, persistent…" | kind=Commit | source=git | neighbors=[core-split, 6907bc2 feat: shortlink redirection sys…, eea8983 chore: cleanup scrap files, upd…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@b3564c282b7c172b0356a3957d54ebbda8a6f8cc": "b3564c2 chore(submodule): update bmc pointer with og route fix" | kind=Commit | source=git | neighbors=[0656f0a chore(submodule): update bmc po…, BharatMC, 6393c8c chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@b3c219489b17a426bfa08611bf7d2fed94febbcb": "b3c2194 chore(submodule): update bmc pointer to 775f6546 (topup live status & s…" | kind=Commit | source=git | neighbors=[43865fd chore(submodule): update bmc po…, BharatMC, 4075e73 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@b3ebde2da2fb52849e8631013d3dc00a2d567659": "b3ebde2 fix: team getBaseLimit uses correct config key 'default-max-members' (w…" | kind=Commit | source=git | neighbors=[BharatMC, 2a040d9 fix: all staff/perk commands ac…, 0e32948 revert: remove SchedulerUtil BC…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@b404a0a1927cc56afcf8ac75d65b3949b0d0bdd6": "b404a0a chore: update bmc submodule with LoginPage fix" | kind=Commit | source=git | neighbors=[BharatMC, fbbca45 chore: update bmc submodule wit…, cfe2dc1 chore: update bmc submodule to …] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@b4562a83e4164a862a20f1f67ff7f3f27a84dfc9": "b4562a8 chore(submodule): update bmc with sleek Pay Now button styling" | kind=Commit | source=git | neighbors=[0e4edad chore(submodule): update bmc wi…, BharatMC, a6fc1ef chore(BharatMC V5.0): automated…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@b4d978c07165f5f4f1918bbf5208570b54d3c92c": "b4d978c fix(social): add missing msg.format, msg.sent-format and msg.received-n…" | kind=Commit | source=git | neighbors=[01912da Update bmc submodule: Generate …, BharatMC, 1832a1d Update bmc submodule: premium r…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@b53415a1294dd1459afab6098d55d9f5bd9189e0": "b53415a chore(submodule): sync bmc pointer to 3968228a (pure db discord oauth)" | kind=Commit | source=git | neighbors=[7d7e6ea chore(submodule): sync bmc poin…, BharatMC, ab4125e chore(BharatMC V5.0): automated…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@b60b16edbaec1c1d0b80a60e9bcb7a42b9676bd1": "b60b16e chore(submodules): update BMC-Orders, BMCCoinFlip, and BMC-Auction with…" | kind=Commit | source=git | neighbors=[941c992 chore(submodules): update Bhara…, BharatMC, ac16c8f update bmc submodule with user …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@b6944783c4829181d4ad514ba6601392f9b877ea": "b694478 fix(redeem): enforce strict 16-character code format and remove legacy …" | kind=Commit | source=git | neighbors=[BharatMC, 58d687f chore(submodule): update bmc wi…, f78cb0e fix(store): separate prepaid to…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@b907790f2afbf47e3fd298858464a8ff158549f4": "b907790 chore(submodule): bump bmc pointer to db66e215" | kind=Commit | source=git | neighbors=[ab85db3 chore(submodule): bump bmc poin…, BharatMC, e3491d6 chore(submodule): bump bmc poin…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@b987de9bec41bd39ac8b02c80715f81e4af09299": "b987de9 update(bmc): sync latest live telemetry and websocket analytics updates" | kind=Commit | source=git | neighbors=[912c1f1 fix(login): link official geyse…, BharatMC, c348095 update(bmc): sync live player c…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@bacf14df255a6cc0061e8a06c5b2de47cd92690a": "bacf14d feat(ticketing): unified multi-server ticket engine driven by web admin…" | kind=Commit | source=git | neighbors=[042e133 Add Data Import/Export feature, core-split, eea8983 chore: cleanup scrap files, upd…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@bebb81735e5d838ecd1b8b704f9e9c5a395874af": "bebb817 chore(bmc): update bmc submodule pointer after sequelize purge" | kind=Commit | source=git | neighbors=[BharatMC, 2a33a33 feat: redesign status monitor a…, 6efc66f chore(bmc): update bmc pointer …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@c103a89ab1f694d4f6efb950b8be387f4061f17d": "c103a89 chore(BharatMC V5.0): automated sync updates on 2026-11-04 17:45:27" | kind=Commit | source=git | neighbors=[62850dd style(topup): update submodule …, BharatMC, 0d9e022 fix(payment-status): update bmc…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@c1c35a81410722fb21158fab8369b0f41d65d277": "c1c35a8 feat(core): implement hierarchical config architecture v2, store/vote i…" | kind=Commit | source=git | neighbors=[BharatMC, 324e66f chore(rules): reinforce multi-r…, f0bd1f3 chore: organize root scripts in…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@c2736892c7beae19a852a93472bfb231da62ca4c": "c273689 chore(submodule): bump Bharat-core with hardened /top and /near perks" | kind=Commit | source=git | neighbors=[771d2cf chore(submodule): bump Bharat-c…, BharatMC, 7464fb0 chore(submodule): bump Bharat-c…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@c348095e035444cb098c10e4f1f5e59e899ffd12": "c348095 update(bmc): sync live player count real-time graph feature" | kind=Commit | source=git | neighbors=[BharatMC, 7d33071 fix(sync): include connected pl…, b987de9 update(bmc): sync latest live t…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@c3fb374a0c8081f35ef4b0aaf0a974cae40d0380": "c3fb374 chore(submodule): bump bmc submodule to sync creator dynamic quota crit…" | kind=Commit | source=git | neighbors=[BharatMC, 13fe33d chore: update bharatmc-docs and…, ef1e872 chore(submodule): advance bmc t…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@c4bb355814c2e621c7c209d65a1570d9fdad98e0": "c4bb355 fix: update bmc submodule pointer for bot application emojis" | kind=Commit | source=git | neighbors=[BharatMC, 728a946 fix: update bmc submodule point…, de35608 fix: update bmc submodule point…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@c6056c25fe0a688ccdcc4d3a5408dcd1dc16725e": "c6056c2 chore(submodule): update bmc with embedded videos tab inside creator st…" | kind=Commit | source=git | neighbors=[001b661 chore: update root repository w…, BharatMC, ae0a543 chore(submodule): update bmc re…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@c94aa0e62e7f999b1cd1c30128d29e5428ee4f60": "c94aa0e fix(notifications): update bmc submodule with mobile native bottom shee…" | kind=Commit | source=git | neighbors=[ab1fdfd chore(submodules): update BMC-T…, BharatMC, 8489201 fix(notifications): update bmc …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@cb51ebd7d27bb34fc7f1e2be550600da3855ed72": "cb51ebd fix: update bmc submodule pointer for redis subscriber auth" | kind=Commit | source=git | neighbors=[BharatMC, de35608 fix: update bmc submodule point…, f0d45cb fix: update bmc submodule point…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@cc5505e63c908437eeda1fb50a6f320a0486b1d2": "cc5505e chore(submodule): bump bmc pointer to e5b2601e" | kind=Commit | source=git | neighbors=[BharatMC, 0656f0a chore(submodule): update bmc po…, fc5731f chore(submodule): bump bmc poin…] | lang=en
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

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-035.json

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
