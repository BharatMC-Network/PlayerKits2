# Node Description Batch 33 of 118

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

- "commit:repo:github.com/brdshado/BharatMC@b404a0a1927cc56afcf8ac75d65b3949b0d0bdd6": "b404a0a chore: update bmc submodule with LoginPage fix" | kind=Commit | source=git | neighbors=[BharatMC, fbbca45 chore: update bmc submodule wit…, cfe2dc1 chore: update bmc submodule to …] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@b4562a83e4164a862a20f1f67ff7f3f27a84dfc9": "b4562a8 chore(submodule): update bmc with sleek Pay Now button styling" | kind=Commit | source=git | neighbors=[0e4edad chore(submodule): update bmc wi…, BharatMC, a6fc1ef chore(BharatMC V5.0): automated…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@b4d978c07165f5f4f1918bbf5208570b54d3c92c": "b4d978c fix(social): add missing msg.format, msg.sent-format and msg.received-n…" | kind=Commit | source=git | neighbors=[01912da Update bmc submodule: Generate …, BharatMC, 1832a1d Update bmc submodule: premium r…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@b53415a1294dd1459afab6098d55d9f5bd9189e0": "b53415a chore(submodule): sync bmc pointer to 3968228a (pure db discord oauth)" | kind=Commit | source=git | neighbors=[7d7e6ea chore(submodule): sync bmc poin…, BharatMC, ab4125e chore(BharatMC V5.0): automated…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@b6944783c4829181d4ad514ba6601392f9b877ea": "b694478 fix(redeem): enforce strict 16-character code format and remove legacy …" | kind=Commit | source=git | neighbors=[BharatMC, 58d687f chore(submodule): update bmc wi…, f78cb0e fix(store): separate prepaid to…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@b987de9bec41bd39ac8b02c80715f81e4af09299": "b987de9 update(bmc): sync latest live telemetry and websocket analytics updates" | kind=Commit | source=git | neighbors=[912c1f1 fix(login): link official geyse…, BharatMC, c348095 update(bmc): sync live player c…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@bacf14df255a6cc0061e8a06c5b2de47cd92690a": "bacf14d feat(ticketing): unified multi-server ticket engine driven by web admin…" | kind=Commit | source=git | neighbors=[042e133 Add Data Import/Export feature, core-split, eea8983 chore: cleanup scrap files, upd…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@bebb81735e5d838ecd1b8b704f9e9c5a395874af": "bebb817 chore(bmc): update bmc submodule pointer after sequelize purge" | kind=Commit | source=git | neighbors=[6efc66f chore(bmc): update bmc pointer …, BharatMC, 2a33a33 feat: redesign status monitor a…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@c103a89ab1f694d4f6efb950b8be387f4061f17d": "c103a89 chore(BharatMC V5.0): automated sync updates on 2026-11-04 17:45:27" | kind=Commit | source=git | neighbors=[62850dd style(topup): update submodule …, BharatMC, 0d9e022 fix(payment-status): update bmc…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@c1c35a81410722fb21158fab8369b0f41d65d277": "c1c35a8 feat(core): implement hierarchical config architecture v2, store/vote i…" | kind=Commit | source=git | neighbors=[BharatMC, 324e66f chore(rules): reinforce multi-r…, f0bd1f3 chore: organize root scripts in…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@c348095e035444cb098c10e4f1f5e59e899ffd12": "c348095 update(bmc): sync live player count real-time graph feature" | kind=Commit | source=git | neighbors=[b987de9 update(bmc): sync latest live t…, BharatMC, 7d33071 fix(sync): include connected pl…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@c4bb355814c2e621c7c209d65a1570d9fdad98e0": "c4bb355 fix: update bmc submodule pointer for bot application emojis" | kind=Commit | source=git | neighbors=[BharatMC, 728a946 fix: update bmc submodule point…, de35608 fix: update bmc submodule point…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@cb51ebd7d27bb34fc7f1e2be550600da3855ed72": "cb51ebd fix: update bmc submodule pointer for redis subscriber auth" | kind=Commit | source=git | neighbors=[BharatMC, de35608 fix: update bmc submodule point…, f0d45cb fix: update bmc submodule point…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@cf927e41345ae9a075b01dfe568db0f9b226f4f9": "cf927e4 docs(rules): document separate VPS architecture for web/db vs proxy/gam…" | kind=Commit | source=git | neighbors=[BharatMC, 51b5c06 feat(social): bridge in-game /m…, f2bd984 fix(social): sync bmc submodule…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@cfe2dc1bb6f85c32c0800ac0bc32b3a56f1040b9": "cfe2dc1 chore: update bmc submodule to include cart and checkout fixes" | kind=Commit | source=git | neighbors=[347fb9e chore: update bmc submodule ref…, BharatMC, b404a0a chore: update bmc submodule wit…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@d00c268e615b6559178883de0bd652e73063cb0f": "d00c268 feat(core): fix Bedrock forms, Caffeine cache, vote/store configs separ…" | kind=Commit | source=git | neighbors=[76592c3 fix: resolve [Missing: msg.sent…, BharatMC, 634f343 ci(core): add automated GitHub …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@d1ffa972d67f14a8109098a71d77a227257969e4": "d1ffa97 chore: ignore build and gradle cache artifacts across repository" | kind=Commit | source=git | neighbors=[44f2d67 fix(login): resolve auth-limbo …, BharatMC, 23c57b5 build: set targetJavaVersion to…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@d56d872c3efc5febd3e5bbeb0c3d833286e9644f": "d56d872 chore(submodule): update bmc reference for wallet transaction enum fix" | kind=Commit | source=git | neighbors=[a60a901 chore(submodule): update bmc re…, BharatMC, 3f741db docs(architecture): archive com…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@d57f4b69b49f9df1f4d16ebe414dcfcd6599a10f": "d57f4b6 Update bmc submodule: fix TS2540 in testboost command" | kind=Commit | source=git | neighbors=[BharatMC, 67c1ce7 Update bmc submodule: fix pg ty…, 84057ec Update bmc submodule with lates…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@d681d98b50da2d60bfb8c0614cc22606f15e5591": "d681d98 chore: update bmc submodule for persistent Step 4 delivery verification" | kind=Commit | source=git | neighbors=[0a3c249 chore: update bmc submodule for…, BharatMC, 7d17df0 chore: update bmc submodule for…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@db7a43aed4f9914bd49329d7b6cbdec564ff9d85": "db7a43a fix(core): migrate to native prisma transactions, resolve stuck queued …" | kind=Commit | source=git | neighbors=[6907bc2 feat: shortlink redirection sys…, core-split, acb3f87 feat(core): fix Bedrock forms, …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@dbd84bac4bc8889c8fbcf7342e91305c8337df5c": "dbd84ba Update bmc submodule: currency to Rs and fix invoice dates" | kind=Commit | source=git | neighbors=[0cf9f08 Update bmc submodule: unlinked …, BharatMC, 402de98 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@de35608f8a12487a169cf4a421cc7eab68576d0f": "de35608 fix: update bmc submodule pointer for ioredis username auth fix" | kind=Commit | source=git | neighbors=[cb51ebd fix: update bmc submodule point…, BharatMC, c4bb355 fix: update bmc submodule point…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@deca894b197829e0afb718b84891e1c0776e749b": "deca894 chore: update bmc submodule for toast visibilityState and 24h social ti…" | kind=Commit | source=git | neighbors=[1ebad78 chore: update bmc submodule for…, BharatMC, ffb4117 chore: update bmc submodule for…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@e031f6657ad77e58a749caf37e948afe2d2707b0": "e031f66 chore(submodule): update bmc reference" | kind=Commit | source=git | neighbors=[89322c9 fix(core): migrate to native pr…, BharatMC, 26afc4f chore(submodule): update bmc re…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@e0a34d3b96baeba0a0d21e37db647512e5597a87": "e0a34d3 chore: update bmc submodule pointer to 1747af76 (Database Activity Logs…" | kind=Commit | source=git | neighbors=[8d17042 chore: update bmc submodule wit…, BharatMC, 01912da Update bmc submodule: Generate …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@e43f462acb334eb0136188b4228d3f22de8221dc": "e43f462 Fix missing listener block for VOTE_STATUS_RESPONSE in RedisSyncManager" | kind=Commit | source=git | neighbors=[a3d4290 Sync: SEO improvements and vari…, core-split, 042e133 Add Data Import/Export feature] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@ea058f93b65c69186588e42b9baa4a78116e2aee": "ea058f9 chore(submodule): update bmc reference to 6853f648" | kind=Commit | source=git | neighbors=[3dddfc8 chore(submodule): update bmc re…, BharatMC, 4904b30 chore: update bmc submodule to …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@eab8cee0068d51372840a044dfd71e20894104d5": "eab8cee Refactor RolesManagementPage permissions UI" | kind=Commit | source=git | neighbors=[923c343 feat: complete visitor intellig…, BharatMC, 0bd9921 Fix RoleManagementPage UI sizin…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@eea89836a1546e1ea71807f18226f1ab8d355412": "eea8983 chore: cleanup scrap files, update bmc submodule pointer and sync core …" | kind=Commit | source=git | neighbors=[bacf14d feat(ticketing): unified multi-…, core-split, b19e2ca feat(core): implement vanish pr…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@f0d45cb680221b561e236c379a9becc7d2f82cd6": "f0d45cb fix: update bmc submodule pointer for donation announcement polish" | kind=Commit | source=git | neighbors=[BharatMC, cb51ebd fix: update bmc submodule point…, fbf144d feat: link bmc submodule with d…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@f14d1518f2fb72339d9530522c3a0e2f5b9d136c": "f14d151 Increase Role Management modal width to 7xl and expand checkboxes to 3 …" | kind=Commit | source=git | neighbors=[0bd9921 Fix RoleManagementPage UI sizin…, BharatMC, 85d4ed9 Add Data Import/Export feature] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@f376b170dc2a7d7256fb1a30a1c63c19695477e8": "f376b17 chore(submodule): update bmc reference to b835b889" | kind=Commit | source=git | neighbors=[31ae42e chore(BharatMC V5.0): automated…, BharatMC, 3dddfc8 chore(submodule): update bmc re…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@f78cb0e2846c1ca67d07729808ab4b06e4cf3808": "f78cb0e fix(store): separate prepaid topup orders from minecraft fulfillment an…" | kind=Commit | source=git | neighbors=[4904b30 chore: update bmc submodule to …, BharatMC, b694478 fix(redeem): enforce strict 16-…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@fbbca45823a036cd1d5ae094839d0000ae957b3f": "fbbca45 chore: update bmc submodule with logged-in cart fixes" | kind=Commit | source=git | neighbors=[b404a0a chore: update bmc submodule wit…, BharatMC, 56d68d5 chore: update bmc submodule wit…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@fbf144d9fdce495ced3fab1811afd62e8cdc3bee": "fbf144d feat: link bmc submodule with dynamic redis donation broadcaster" | kind=Commit | source=git | neighbors=[583a62a chore: update bmc submodule poi…, BharatMC, f0d45cb fix: update bmc submodule point…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@ffb4117d1d0ea8556f588f111cf77da4eb3aabc1": "ffb4117 chore: update bmc submodule for lightweight profile & social performanc…" | kind=Commit | source=git | neighbors=[deca894 chore: update bmc submodule for…, BharatMC, 519cfa8 chore: update bmc submodule (fo…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@ffb95271573e401e01b9d0d879c922041326f2dd": "ffb9527 chore: update bmc submodule for wallet stats and pagination" | kind=Commit | source=git | neighbors=[5220e6a chore: update bmc submodule for…, BharatMC, 8124ffb chore: update bmc submodule wit…] | lang=en
- "config_configkeys": "ConfigKeys.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/config/ConfigKeys.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ConfigKeys, e77f6ba Permanent backup of BharatMC V5…] | lang=en
- "config_configmanager_configmanager_loadconfigfile": ".loadConfigFile()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ConfigManager.java:L302 | neighbors=[ConfigManager, .loadConfig(), .cleanConfigValue()] | lang=en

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
