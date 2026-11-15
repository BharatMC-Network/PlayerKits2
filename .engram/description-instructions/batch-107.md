# Node Description Batch 108 of 126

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
- "scratch_check_actions_nodessh": "{ NodeSSH }" | kind=code-symbol | source=scratch_check_actions.js:L1 | neighbors=[scratch_check_actions.js]
- "scratch_check_actions_path": "path" | kind=code-symbol | source=scratch_check_actions.js:L2 | neighbors=[scratch_check_actions.js]
- "scratch_check_actions_test": "test()" | kind=code-symbol | source=scratch_check_actions.js:L4 | neighbors=[scratch_check_actions.js]
- "scratch_check_all_prepaid_main": "main()" | kind=code-symbol | source=scratch_check_all_prepaid.js:L4 | neighbors=[scratch_check_all_prepaid.js]
- "scratch_check_all_prepaid_nodessh": "{ NodeSSH }" | kind=code-symbol | source=scratch_check_all_prepaid.js:L1 | neighbors=[scratch_check_all_prepaid.js]
- "scratch_check_all_prepaid_path": "path" | kind=code-symbol | source=scratch_check_all_prepaid.js:L2 | neighbors=[scratch_check_all_prepaid.js]
- "scratch_check_articles_main": "main()" | kind=code-symbol | source=scratch_check_articles.js:L4 | neighbors=[scratch_check_articles.js]
- "scratch_check_articles_nodessh": "{ NodeSSH }" | kind=code-symbol | source=scratch_check_articles.js:L1 | neighbors=[scratch_check_articles.js]
- "scratch_check_articles_path": "path" | kind=code-symbol | source=scratch_check_articles.js:L2 | neighbors=[scratch_check_articles.js]
- "scratch_check_duplicates_nodessh": "{ NodeSSH }" | kind=code-symbol | source=scratch_check_duplicates.js:L1 | neighbors=[scratch_check_duplicates.js]
- "scratch_check_duplicates_path": "path" | kind=code-symbol | source=scratch_check_duplicates.js:L2 | neighbors=[scratch_check_duplicates.js]
- "scratch_check_duplicates_test": "test()" | kind=code-symbol | source=scratch_check_duplicates.js:L4 | neighbors=[scratch_check_duplicates.js]
- "scratch_check_giftcards_main": "main()" | kind=code-symbol | source=scratch_check_giftcards.js:L4 | neighbors=[scratch_check_giftcards.js]
- "scratch_check_giftcards_nodessh": "{ NodeSSH }" | kind=code-symbol | source=scratch_check_giftcards.js:L1 | neighbors=[scratch_check_giftcards.js]
- "scratch_check_giftcards_path": "path" | kind=code-symbol | source=scratch_check_giftcards.js:L2 | neighbors=[scratch_check_giftcards.js]
- "scratch_check_receipts_main": "main()" | kind=code-symbol | source=scratch_check_receipts.js:L4 | neighbors=[scratch_check_receipts.js]
- "scratch_check_receipts_nodessh": "{ NodeSSH }" | kind=code-symbol | source=scratch_check_receipts.js:L1 | neighbors=[scratch_check_receipts.js]
- "scratch_check_receipts_path": "path" | kind=code-symbol | source=scratch_check_receipts.js:L2 | neighbors=[scratch_check_receipts.js]
- "scratch_check_redis_nodessh": "{ NodeSSH }" | kind=code-symbol | source=scratch_check_redis.js:L1 | neighbors=[scratch_check_redis.js]
- "scratch_check_redis_path": "path" | kind=code-symbol | source=scratch_check_redis.js:L2 | neighbors=[scratch_check_redis.js]
- "scratch_check_redis_test": "test()" | kind=code-symbol | source=scratch_check_redis.js:L4 | neighbors=[scratch_check_redis.js]
- "scratch_check_tables_main": "main()" | kind=code-symbol | source=scratch_check_tables.js:L4 | neighbors=[scratch_check_tables.js]
- "scratch_check_tables_nodessh": "{ NodeSSH }" | kind=code-symbol | source=scratch_check_tables.js:L1 | neighbors=[scratch_check_tables.js]
- "scratch_check_tables_path": "path" | kind=code-symbol | source=scratch_check_tables.js:L2 | neighbors=[scratch_check_tables.js]
- "scratch_check_vps_git_nodessh": "{ NodeSSH }" | kind=code-symbol | source=scratch_check_vps_git.js:L1 | neighbors=[scratch_check_vps_git.js]
- "scratch_check_vps_git_path": "path" | kind=code-symbol | source=scratch_check_vps_git.js:L2 | neighbors=[scratch_check_vps_git.js]
- "scratch_check_vps_git_test": "test()" | kind=code-symbol | source=scratch_check_vps_git.js:L4 | neighbors=[scratch_check_vps_git.js]
- "scratch_find_lp_nodessh": "{ NodeSSH }" | kind=code-symbol | source=scratch_find_lp.js:L1 | neighbors=[scratch_find_lp.js]
- "scratch_find_lp_path": "path" | kind=code-symbol | source=scratch_find_lp.js:L2 | neighbors=[scratch_find_lp.js]
- "scratch_find_lp_test": "test()" | kind=code-symbol | source=scratch_find_lp.js:L4 | neighbors=[scratch_find_lp.js]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-107.json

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
