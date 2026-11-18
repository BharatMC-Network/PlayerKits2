# Node Description Batch 36 of 127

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

- "commit:repo:github.com/brdshado/BharatMC@a6fc1ef9e90ed33e8717af1345a69bee5f58e4a1": "a6fc1ef chore(BharatMC V5.0): automated sync updates on 2026-11-04 17:26:55" | kind=Commit | source=git | neighbors=[BharatMC, 243643c chore: update bmc submodule poi…, b4562a8 chore(submodule): update bmc wi…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@a9ff00c12c6ecd23fe76df96dd2313c239220ce3": "a9ff00c chore(submodule): update bmc reference for creator studio ui cap fixes" | kind=Commit | source=git | neighbors=[2169921 chore(submodule): update bmc re…, BharatMC, 313a361 chore: bmc.best /r/ routing + u…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@aa1191f4afa9a070faf5e554acc9cc679ffcbfe9": "aa1191f chore(submodule): update Bharat-core submodule with /bmc balance fix" | kind=Commit | source=git | neighbors=[1262510 chore(submodules): update Bhara…, BharatMC, ab1fdfd chore(submodules): update BMC-T…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@aa3f42773a4b062e87586be62ee2d1a7f0e09ab1": "aa3f427 chore(submodule): update bmc pointer with CIDR whitelist fix" | kind=Commit | source=git | neighbors=[6393c8c chore(submodule): update bmc po…, BharatMC, cc5a5e7 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@aaad62abcd057da584ff01fde56fb04795d6bb81": "aaad62a chore(submodule): bump bmc pointer to 23117e25 (clean chest GUI)" | kind=Commit | source=git | neighbors=[109e09f chore(submodule): bump bmc poin…, BharatMC, ab85db3 chore(submodule): bump bmc poin…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@aad2374b102356a1fc4fb10699d91b3c684678f2": "aad2374 chore(submodules): update bmc and Bharat-core to latest wallet and stor…" | kind=Commit | source=git | neighbors=[5c8c813 fix: resolve lower-resolution h…, BharatMC, 99270cb chore(submodule): update bmc su…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@ab1fdfd07ea89f0a9aeceb506d02d8efcbe42dba": "ab1fdfd chore(submodules): update BMC-Tools, BharatMC-Shop, and BharatRTP submo…" | kind=Commit | source=git | neighbors=[aa1191f chore(submodule): update Bharat…, BharatMC, c94aa0e fix(notifications): update bmc …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@ab4125eefc332d4994982f8543b6bccfb180486c": "ab4125e chore(BharatMC V5.0): automated sync updates on 2026-11-05 01:21:49" | kind=Commit | source=git | neighbors=[BharatMC, 8d17042 chore: update bmc submodule wit…, b53415a chore(submodule): sync bmc poin…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@ab85db372bcceb7f295acfd41670bfb8c13d91b0": "ab85db3 chore(submodule): bump bmc pointer to latest 3D isometric chest gui" | kind=Commit | source=git | neighbors=[aaad62a chore(submodule): bump bmc poin…, BharatMC, b907790 chore(submodule): bump bmc poin…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@ab99d0d5cb1518071a9a9ecdfaf4079e51ab45f9": "ab99d0d chore(submodule): sync bmc pointer to 5dff413a" | kind=Commit | source=git | neighbors=[313a361 chore: bmc.best /r/ routing + u…, BharatMC, 3f6df50 fix(sync): route personal achie…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@ab9d391aa2fc2fcaa7252b1a408d8e5c4e3c212e": "ab9d391 chore: update bmc submodule reference with creator roster fixes" | kind=Commit | source=git | neighbors=[4aac7bc chore: update bmc submodule wit…, BharatMC, a2b1771 chore: update bmc submodule ref…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@abcb644cf4e12b0149dfe0bd633cf3199553599d": "abcb644 fix(bharatcore): update Bharat-core submodule pointer and engram graph" | kind=Commit | source=git | neighbors=[93f0350 feat(achievements): move achiev…, BharatMC, 139eb4e fix(voteparty): update submodul…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@ac16c8f10d98824653c2bc59285a91785be26c2d": "ac16c8f update bmc submodule with user profile cache fix and clean editor toolb…" | kind=Commit | source=git | neighbors=[BharatMC, e6d9d75 update bmc submodule with Globa…, b60b16e chore(submodules): update BMC-O…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@ae0a5435320c3b94cd9a07c0b16d9df6ad70f733": "ae0a543 chore(submodule): update bmc reference with social linking and achievem…" | kind=Commit | source=git | neighbors=[BharatMC, 3f35706 chore(submodule): point to late…, c6056c2 chore(submodule): update bmc wi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@b19e2ca77ea3fce282b93fffc12dcbca49105d1f": "b19e2ca feat(core): implement vanish privacy tab/mention protection, persistent…" | kind=Commit | source=git | neighbors=[core-split, 6907bc2 feat: shortlink redirection sys…, eea8983 chore: cleanup scrap files, upd…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@b3564c282b7c172b0356a3957d54ebbda8a6f8cc": "b3564c2 chore(submodule): update bmc pointer with og route fix" | kind=Commit | source=git | neighbors=[0656f0a chore(submodule): update bmc po…, BharatMC, 6393c8c chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@b3c219489b17a426bfa08611bf7d2fed94febbcb": "b3c2194 chore(submodule): update bmc pointer to 775f6546 (topup live status & s…" | kind=Commit | source=git | neighbors=[43865fd chore(submodule): update bmc po…, BharatMC, 4075e73 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@b3ebde2da2fb52849e8631013d3dc00a2d567659": "b3ebde2 fix: team getBaseLimit uses correct config key 'default-max-members' (w…" | kind=Commit | source=git | neighbors=[BharatMC, 2a040d9 fix: all staff/perk commands ac…, 0e32948 revert: remove SchedulerUtil BC…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@b404a0a1927cc56afcf8ac75d65b3949b0d0bdd6": "b404a0a chore: update bmc submodule with LoginPage fix" | kind=Commit | source=git | neighbors=[BharatMC, fbbca45 chore: update bmc submodule wit…, cfe2dc1 chore: update bmc submodule to …] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@b4562a83e4164a862a20f1f67ff7f3f27a84dfc9": "b4562a8 chore(submodule): update bmc with sleek Pay Now button styling" | kind=Commit | source=git | neighbors=[BharatMC, a6fc1ef chore(BharatMC V5.0): automated…, 0e4edad chore(submodule): update bmc wi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@b4d978c07165f5f4f1918bbf5208570b54d3c92c": "b4d978c fix(social): add missing msg.format, msg.sent-format and msg.received-n…" | kind=Commit | source=git | neighbors=[01912da Update bmc submodule: Generate …, BharatMC, 1832a1d Update bmc submodule: premium r…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@b53415a1294dd1459afab6098d55d9f5bd9189e0": "b53415a chore(submodule): sync bmc pointer to 3968228a (pure db discord oauth)" | kind=Commit | source=git | neighbors=[7d7e6ea chore(submodule): sync bmc poin…, BharatMC, ab4125e chore(BharatMC V5.0): automated…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@b60b16edbaec1c1d0b80a60e9bcb7a42b9676bd1": "b60b16e chore(submodules): update BMC-Orders, BMCCoinFlip, and BMC-Auction with…" | kind=Commit | source=git | neighbors=[941c992 chore(submodules): update Bhara…, BharatMC, ac16c8f update bmc submodule with user …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@b6944783c4829181d4ad514ba6601392f9b877ea": "b694478 fix(redeem): enforce strict 16-character code format and remove legacy …" | kind=Commit | source=git | neighbors=[BharatMC, 58d687f chore(submodule): update bmc wi…, f78cb0e fix(store): separate prepaid to…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@b907790f2afbf47e3fd298858464a8ff158549f4": "b907790 chore(submodule): bump bmc pointer to db66e215" | kind=Commit | source=git | neighbors=[ab85db3 chore(submodule): bump bmc poin…, BharatMC, e3491d6 chore(submodule): bump bmc poin…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@b987de9bec41bd39ac8b02c80715f81e4af09299": "b987de9 update(bmc): sync latest live telemetry and websocket analytics updates" | kind=Commit | source=git | neighbors=[912c1f1 fix(login): link official geyse…, BharatMC, c348095 update(bmc): sync live player c…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@bacf14df255a6cc0061e8a06c5b2de47cd92690a": "bacf14d feat(ticketing): unified multi-server ticket engine driven by web admin…" | kind=Commit | source=git | neighbors=[042e133 Add Data Import/Export feature, core-split, eea8983 chore: cleanup scrap files, upd…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@bd64c4723eb6ef47ffbaa9c350f70f5c4d160e5b": "bd64c47 chore(bmc): update submodule pointer for redesigned P&L with audits and…" | kind=Commit | source=git | neighbors=[BharatMC, e374622 fix(store): sync bmc submodule …, f5601bd chore(bmc): update submodule po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@bebb81735e5d838ecd1b8b704f9e9c5a395874af": "bebb817 chore(bmc): update bmc submodule pointer after sequelize purge" | kind=Commit | source=git | neighbors=[BharatMC, 2a33a33 feat: redesign status monitor a…, 6efc66f chore(bmc): update bmc pointer …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@bed4ad72ae3c764ff0df6c79619f707bde84e21c": "bed4ad7 ci: remove root build workflow to run actions only in org repositories" | kind=Commit | source=git | neighbors=[8ddd79a chore(submodule): sync Bharat-c…, BharatMC, 4a9968e chore(submodule): update bmc wi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@c103a89ab1f694d4f6efb950b8be387f4061f17d": "c103a89 chore(BharatMC V5.0): automated sync updates on 2026-11-04 17:45:27" | kind=Commit | source=git | neighbors=[BharatMC, 0d9e022 fix(payment-status): update bmc…, 62850dd style(topup): update submodule …] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@c1c35a81410722fb21158fab8369b0f41d65d277": "c1c35a8 feat(core): implement hierarchical config architecture v2, store/vote i…" | kind=Commit | source=git | neighbors=[BharatMC, 324e66f chore(rules): reinforce multi-r…, f0bd1f3 chore: organize root scripts in…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@c2736892c7beae19a852a93472bfb231da62ca4c": "c273689 chore(submodule): bump Bharat-core with hardened /top and /near perks" | kind=Commit | source=git | neighbors=[771d2cf chore(submodule): bump Bharat-c…, BharatMC, 7464fb0 chore(submodule): bump Bharat-c…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@c348095e035444cb098c10e4f1f5e59e899ffd12": "c348095 update(bmc): sync live player count real-time graph feature" | kind=Commit | source=git | neighbors=[BharatMC, 7d33071 fix(sync): include connected pl…, b987de9 update(bmc): sync latest live t…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@c3fb374a0c8081f35ef4b0aaf0a974cae40d0380": "c3fb374 chore(submodule): bump bmc submodule to sync creator dynamic quota crit…" | kind=Commit | source=git | neighbors=[BharatMC, 13fe33d chore: update bharatmc-docs and…, ef1e872 chore(submodule): advance bmc t…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@c4bb355814c2e621c7c209d65a1570d9fdad98e0": "c4bb355 fix: update bmc submodule pointer for bot application emojis" | kind=Commit | source=git | neighbors=[BharatMC, 728a946 fix: update bmc submodule point…, de35608 fix: update bmc submodule point…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@c6056c25fe0a688ccdcc4d3a5408dcd1dc16725e": "c6056c2 chore(submodule): update bmc with embedded videos tab inside creator st…" | kind=Commit | source=git | neighbors=[001b661 chore: update root repository w…, BharatMC, ae0a543 chore(submodule): update bmc re…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@c94aa0e62e7f999b1cd1c30128d29e5428ee4f60": "c94aa0e fix(notifications): update bmc submodule with mobile native bottom shee…" | kind=Commit | source=git | neighbors=[ab1fdfd chore(submodules): update BMC-T…, BharatMC, 8489201 fix(notifications): update bmc …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@cb51ebd7d27bb34fc7f1e2be550600da3855ed72": "cb51ebd fix: update bmc submodule pointer for redis subscriber auth" | kind=Commit | source=git | neighbors=[BharatMC, de35608 fix: update bmc submodule point…, f0d45cb fix: update bmc submodule point…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@cc5505e63c908437eeda1fb50a6f320a0486b1d2": "cc5505e chore(submodule): bump bmc pointer to e5b2601e" | kind=Commit | source=git | neighbors=[BharatMC, 0656f0a chore(submodule): update bmc po…, fc5731f chore(submodule): bump bmc poin…] | lang=en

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
