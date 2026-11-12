# Node Description Batch 35 of 127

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
- "commit:repo:github.com/brdshado/BharatMC@8f84650674e405f9c23cd2844b18444f2118bd1e": "8f84650 chore(submodule): advance bmc to a493dfd3 with unified merged partner m…" | kind=Commit | source=git | neighbors=[40b510e chore(submodule): advance bmc t…, BharatMC, ef1e872 chore(submodule): advance bmc t…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@90d0c4d1a6c4e7f810cb1685d5670e919ace979e": "90d0c4d chore(submodule): update bmc submodule pointer" | kind=Commit | source=git | neighbors=[0454170 chore(submodule): update Bharat…, BharatMC, cf6ba04 chore: update bmc ticketing/red…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@90ed06e09a5f07ac4e71b1d1d94ee173c48eb563": "90ed06e feat(notifications): update bmc submodule with notification redesign an…" | kind=Commit | source=git | neighbors=[BharatMC, 1262510 chore(submodules): update Bhara…, d53ca44 chore(submodules): update Bhara…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@923c34310c62fa0a77f82e1191c68137baca5a79": "923c343 feat: complete visitor intelligence and suspected alts implementation" | kind=Commit | source=git | neighbors=[BharatMC, eab8cee Refactor RolesManagementPage pe…, 84a882e fix: resolve BMC coins not work…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@941c992f7024b6047c300107e49b417404d766e0": "941c992 chore(submodules): update Bharat-core submodule pointer to 3383eac" | kind=Commit | source=git | neighbors=[6b66196 chore(submodules): update Bhara…, BharatMC, b60b16e chore(submodules): update BMC-O…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@95ba54b1a7437c971bd8de61197f4b3a670c24a1": "95ba54b chore: update bmc submodule pointer" | kind=Commit | source=git | neighbors=[7cfc39d chore(submodule): update bmc po…, BharatMC, 73363e8 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@963a40aed84cf2361c02e70c2f1f00411523a219": "963a40a chore(submodule): bump Bharat-core with kit-linking and PlayerKits2 sto…" | kind=Commit | source=git | neighbors=[BharatMC, 29a7478 chore(submodule): bump Bharat-c…, 99270cb chore(submodule): update bmc su…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@98e4657fd017266f16aa2457cbd1090077e0905d": "98e4657 chore: update bmc submodule pointer to 7dff7081" | kind=Commit | source=git | neighbors=[BharatMC, ede902c chore: update bmc submodule poi…, a199852 chore: update bmc submodule ref…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@99270cbbdb6e6131ad7696a37a8dea1e4b96157d": "99270cb chore(submodule): update bmc submodule to 5d53b1c6" | kind=Commit | source=git | neighbors=[BharatMC, 963a40a chore(submodule): bump Bharat-c…, aad2374 chore(submodules): update bmc a…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@9a95d9f860c2d74e2c578a812523ffcd2dea2fee": "9a95d9f chore: update bmc submodule pointer to 4f971222" | kind=Commit | source=git | neighbors=[324e66f chore(rules): reinforce multi-r…, BharatMC, 4c4bf75 chore: update bmc submodule poi…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@9b37567ade5bab25f2e9280f4b86b576ed0f9544": "9b37567 docs(rules): strengthen no_jar_deploy with strict local artifact isolat…" | kind=Commit | source=git | neighbors=[38da94a chore(submodule): sync bmc poin…, BharatMC, f2bd984 fix(social): sync bmc submodule…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@9b760970d837650c353507390288da9b02f1c44f": "9b76097 fix: all staff/perk commands accept CommandSender - console can now run…" | kind=Commit | source=git | neighbors=[3110073 fix: team getBaseLimit uses cor…, core-split, a3d4290 Sync: SEO improvements and vari…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@9e5f1111688e9d1895ad878141d6a81b9bfcce0b": "9e5f111 chore: update bmc ticketing/redis pointer and Graphify AST graph" | kind=Commit | source=git | neighbors=[BharatMC, 40efca3 chore(graph): update engram & b…, cf6ba04 chore: update bmc ticketing/red…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@a04f25e7412d7d43a9f1b2801d358b8df52dea99": "a04f25e chore: update Bharat-core submodule pointer to latest release" | kind=Commit | source=git | neighbors=[BharatMC, 3499aeb feat(bmc): update bmc submodule…, e0f1d1d chore: sync all submodules and …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@a199852fc92b9f4357cd48fdfec52e94cba920ab": "a199852 chore: update bmc submodule reference with adsense auto ad exclusions" | kind=Commit | source=git | neighbors=[BharatMC, 98e4657 chore: update bmc submodule poi…, a2b1771 chore: update bmc submodule ref…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@a2b1771cbcd8dcd5044dc37a13f6a57b4db7d7b9": "a2b1771 chore: update bmc submodule reference with redesigned dual-workspace cr…" | kind=Commit | source=git | neighbors=[BharatMC, a199852 chore: update bmc submodule ref…, ab9d391 chore: update bmc submodule ref…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@a3d42904270724a2ab53fb1f632aab92f32f1bf5": "a3d4290 Sync: SEO improvements and various plugin updates" | kind=Commit | source=git | neighbors=[9b76097 fix: all staff/perk commands ac…, core-split, e43f462 Fix missing listener block for …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@a60a90111a1c88d4d15e43f9b40edd0de94cd983": "a60a901 chore(submodule): update bmc reference for atomic plugin transaction" | kind=Commit | source=git | neighbors=[522d2ca chore(submodule): update bmc re…, BharatMC, d56d872 chore(submodule): update bmc re…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@a63b8c323f9e225902549e9d79f30d19e30bc400": "a63b8c3 chore(submodule): update bmc pointer to 7b58ea9e" | kind=Commit | source=git | neighbors=[5750c12 chore(submodule): update bmc po…, BharatMC, 184eb02 docs(rules): enforce continuous…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@a6fc1ef9e90ed33e8717af1345a69bee5f58e4a1": "a6fc1ef chore(BharatMC V5.0): automated sync updates on 2026-11-04 17:26:55" | kind=Commit | source=git | neighbors=[BharatMC, 243643c chore: update bmc submodule poi…, b4562a8 chore(submodule): update bmc wi…] | lang=pt
- "commit:repo:github.com/brdshado/BharatMC@aa1191f4afa9a070faf5e554acc9cc679ffcbfe9": "aa1191f chore(submodule): update Bharat-core submodule with /bmc balance fix" | kind=Commit | source=git | neighbors=[1262510 chore(submodules): update Bhara…, BharatMC, ab1fdfd chore(submodules): update BMC-T…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@aa3f42773a4b062e87586be62ee2d1a7f0e09ab1": "aa3f427 chore(submodule): update bmc pointer with CIDR whitelist fix" | kind=Commit | source=git | neighbors=[6393c8c chore(submodule): update bmc po…, BharatMC, cc5a5e7 chore(submodule): update bmc po…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@aaad62abcd057da584ff01fde56fb04795d6bb81": "aaad62a chore(submodule): bump bmc pointer to 23117e25 (clean chest GUI)" | kind=Commit | source=git | neighbors=[109e09f chore(submodule): bump bmc poin…, BharatMC, ab85db3 chore(submodule): bump bmc poin…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@aad2374b102356a1fc4fb10699d91b3c684678f2": "aad2374 chore(submodules): update bmc and Bharat-core to latest wallet and stor…" | kind=Commit | source=git | neighbors=[5c8c813 fix: resolve lower-resolution h…, BharatMC, 99270cb chore(submodule): update bmc su…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@ab1fdfd07ea89f0a9aeceb506d02d8efcbe42dba": "ab1fdfd chore(submodules): update BMC-Tools, BharatMC-Shop, and BharatRTP submo…" | kind=Commit | source=git | neighbors=[aa1191f chore(submodule): update Bharat…, BharatMC, c94aa0e fix(notifications): update bmc …] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@ab4125eefc332d4994982f8543b6bccfb180486c": "ab4125e chore(BharatMC V5.0): automated sync updates on 2026-11-05 01:21:49" | kind=Commit | source=git | neighbors=[BharatMC, 8d17042 chore: update bmc submodule wit…, b53415a chore(submodule): sync bmc poin…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@ab85db372bcceb7f295acfd41670bfb8c13d91b0": "ab85db3 chore(submodule): bump bmc pointer to latest 3D isometric chest gui" | kind=Commit | source=git | neighbors=[aaad62a chore(submodule): bump bmc poin…, BharatMC, b907790 chore(submodule): bump bmc poin…] | lang=en
- "commit:repo:github.com/brdshado/BharatMC@ab9d391aa2fc2fcaa7252b1a408d8e5c4e3c212e": "ab9d391 chore: update bmc submodule reference with creator roster fixes" | kind=Commit | source=git | neighbors=[4aac7bc chore: update bmc submodule wit…, BharatMC, a2b1771 chore: update bmc submodule ref…] | lang=en

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-034.json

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
