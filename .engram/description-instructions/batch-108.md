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
For an entity node (any other kind — e.g. a person, place, event, object),
describe what the entity is and its role, grounded in its type, its
relations (neighbors) and the provided citations/evidence — e.g.
"Lady Carfax, a wealthy heiress who disappears en route to Lausanne.".
Ground entity descriptions in the citations/evidence when present; do not
speculate beyond the context, so a node with no supporting context may be
left out of the reply.
Write every description in English (en). Do not switch languages.
No marketing language.
Respond ONLY with a JSON object mapping each node id (as a string) to its
one-sentence description — no prose, no markdown fences.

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
- "scratch_test_vps_decrypt_path": "path" | kind=code-symbol | source=scratch_test_vps_decrypt.js:L2 | neighbors=[scratch_test_vps_decrypt.js]
- "scratch_trigger_demo_article_main": "main()" | kind=code-symbol | source=scratch_trigger_demo_article.js:L4 | neighbors=[scratch_trigger_demo_article.js]
- "scratch_trigger_demo_article_nodessh": "{ NodeSSH }" | kind=code-symbol | source=scratch_trigger_demo_article.js:L1 | neighbors=[scratch_trigger_demo_article.js]
- "scratch_trigger_demo_article_path": "path" | kind=code-symbol | source=scratch_trigger_demo_article.js:L2 | neighbors=[scratch_trigger_demo_article.js]
- "scripts_core_bm25_init": ".__init__()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L285 | neighbors=[BM25]
- "scripts_core_rationale_274": "Apply longest-first synonym substitution at token boundaries." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L274 | neighbors=[_normalize()]
- "scripts_core_rationale_283": "BM25 ranking algorithm for text search" | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L283 | neighbors=[BM25]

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
