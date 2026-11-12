# Node Description Batch 109 of 127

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
Write every description in English (en). Do not switch languages.
No marketing language.
Respond ONLY with a JSON object mapping each node id (as a string) to its
one-sentence description — no prose, no markdown fences.

- "scheduler_foliaschedulerimpl_foliaschedulerimpl_runtaskforentity": ".runTaskForEntity()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/FoliaSchedulerImpl.java:L49 | neighbors=[FoliaSchedulerImpl]
- "scheduler_foliaschedulerimpl_foliaschedulerimpl_runtasklater": ".runTaskLater()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/FoliaSchedulerImpl.java:L30 | neighbors=[FoliaSchedulerImpl]
- "scheduler_foliaschedulerimpl_foliaschedulerimpl_runtasktimer": ".runTaskTimer()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/FoliaSchedulerImpl.java:L17 | neighbors=[FoliaSchedulerImpl]
- "scheduler_pluginscheduler_pluginscheduler_runtask": ".runTask()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/PluginScheduler.java:L31 | neighbors=[PluginScheduler]
- "scheduler_pluginscheduler_pluginscheduler_runtaskforentity": ".runTaskForEntity()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/PluginScheduler.java:L39 | neighbors=[PluginScheduler]
- "scheduler_pluginscheduler_pluginscheduler_runtasklater": ".runTaskLater()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/PluginScheduler.java:L24 | neighbors=[PluginScheduler]
- "scheduler_pluginscheduler_pluginscheduler_runtasktimer": ".runTaskTimer()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/PluginScheduler.java:L15 | neighbors=[PluginScheduler]
- "scheduler_taskhandle_taskhandle_cancel": ".cancel()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/TaskHandle.java:L10 | neighbors=[TaskHandle]
- "scratch_check_127_128_main": "main()" | kind=code-symbol | source=scratch_check_127_128.js:L4 | neighbors=[scratch_check_127_128.js]
- "scratch_check_127_128_nodessh": "{ NodeSSH }" | kind=code-symbol | source=scratch_check_127_128.js:L1 | neighbors=[scratch_check_127_128.js]
- "scratch_check_127_128_path": "path" | kind=code-symbol | source=scratch_check_127_128.js:L2 | neighbors=[scratch_check_127_128.js]
- "scratch_check_all_prepaid_main": "main()" | kind=code-symbol | source=scratch_check_all_prepaid.js:L4 | neighbors=[scratch_check_all_prepaid.js]
- "scratch_check_all_prepaid_nodessh": "{ NodeSSH }" | kind=code-symbol | source=scratch_check_all_prepaid.js:L1 | neighbors=[scratch_check_all_prepaid.js]
- "scratch_check_all_prepaid_path": "path" | kind=code-symbol | source=scratch_check_all_prepaid.js:L2 | neighbors=[scratch_check_all_prepaid.js]
- "scratch_check_giftcards_main": "main()" | kind=code-symbol | source=scratch_check_giftcards.js:L4 | neighbors=[scratch_check_giftcards.js]
- "scratch_check_giftcards_nodessh": "{ NodeSSH }" | kind=code-symbol | source=scratch_check_giftcards.js:L1 | neighbors=[scratch_check_giftcards.js]
- "scratch_check_giftcards_path": "path" | kind=code-symbol | source=scratch_check_giftcards.js:L2 | neighbors=[scratch_check_giftcards.js]
- "scratch_check_receipts_main": "main()" | kind=code-symbol | source=scratch_check_receipts.js:L4 | neighbors=[scratch_check_receipts.js]
- "scratch_check_receipts_nodessh": "{ NodeSSH }" | kind=code-symbol | source=scratch_check_receipts.js:L1 | neighbors=[scratch_check_receipts.js]
- "scratch_check_receipts_path": "path" | kind=code-symbol | source=scratch_check_receipts.js:L2 | neighbors=[scratch_check_receipts.js]
- "scratch_check_tables_main": "main()" | kind=code-symbol | source=scratch_check_tables.js:L4 | neighbors=[scratch_check_tables.js]
- "scratch_check_tables_nodessh": "{ NodeSSH }" | kind=code-symbol | source=scratch_check_tables.js:L1 | neighbors=[scratch_check_tables.js]
- "scratch_check_tables_path": "path" | kind=code-symbol | source=scratch_check_tables.js:L2 | neighbors=[scratch_check_tables.js]
- "scratch_check_vps_git_nodessh": "{ NodeSSH }" | kind=code-symbol | source=scratch_check_vps_git.js:L1 | neighbors=[scratch_check_vps_git.js]
- "scratch_check_vps_git_path": "path" | kind=code-symbol | source=scratch_check_vps_git.js:L2 | neighbors=[scratch_check_vps_git.js]
- "scratch_check_vps_git_test": "test()" | kind=code-symbol | source=scratch_check_vps_git.js:L4 | neighbors=[scratch_check_vps_git.js]
- "scratch_og_dump_products": "dump_products.py" | kind=code-symbol | source=scratch_og/dump_products.py:L1 | neighbors=[9265454 feat(store): debounce reward re…]
- "scratch_og_generate_svg_emblemb64": "emblemB64" | kind=code-symbol | source=scratch_og/generate_svg.js:L8 | neighbors=[generate_svg.js]
- "scratch_og_generate_svg_fs": "fs" | kind=code-symbol | source=scratch_og/generate_svg.js:L1 | neighbors=[generate_svg.js]
- "scratch_og_generate_svg_path": "path" | kind=code-symbol | source=scratch_og/generate_svg.js:L2 | neighbors=[generate_svg.js]
- "scratch_og_generate_svg_slotitems": "slotItems" | kind=code-symbol | source=scratch_og/generate_svg.js:L10 | neighbors=[generate_svg.js]
- "scratch_og_generate_svg_tobase64": "toBase64()" | kind=code-symbol | source=scratch_og/generate_svg.js:L4 | neighbors=[generate_svg.js]
- "scratch_og_update_caddy": "update_caddy.py" | kind=code-symbol | source=scratch_og/update_caddy.py:L1 | neighbors=[9265454 feat(store): debounce reward re…]
- "scratch_query_roiz_nodessh": "{ NodeSSH }" | kind=code-symbol | source=scratch_query_roiz.js:L1 | neighbors=[scratch_query_roiz.js]
- "scratch_query_roiz_run": "run()" | kind=code-symbol | source=scratch_query_roiz.js:L3 | neighbors=[scratch_query_roiz.js]
- "scratch_test_ssh_query_nodessh": "{ NodeSSH }" | kind=code-symbol | source=scratch_test_ssh_query.js:L1 | neighbors=[scratch_test_ssh_query.js]
- "scratch_test_ssh_query_path": "path" | kind=code-symbol | source=scratch_test_ssh_query.js:L2 | neighbors=[scratch_test_ssh_query.js]
- "scratch_test_ssh_query_testkey": "testKey()" | kind=code-symbol | source=scratch_test_ssh_query.js:L4 | neighbors=[scratch_test_ssh_query.js]
- "scratch_test_vps_decrypt_main": "main()" | kind=code-symbol | source=scratch_test_vps_decrypt.js:L4 | neighbors=[scratch_test_vps_decrypt.js]
- "scratch_test_vps_decrypt_nodessh": "{ NodeSSH }" | kind=code-symbol | source=scratch_test_vps_decrypt.js:L1 | neighbors=[scratch_test_vps_decrypt.js]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-108.json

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
