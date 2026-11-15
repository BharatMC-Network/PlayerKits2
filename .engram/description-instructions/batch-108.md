# Node Description Batch 109 of 126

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

- "scratch_og_dump_products": "dump_products.py" | kind=code-symbol | source=scratch_og/dump_products.py:L1 | neighbors=[9265454 feat(store): debounce reward re…] | lang=en
- "scratch_og_generate_svg_emblemb64": "emblemB64" | kind=code-symbol | source=scratch_og/generate_svg.js:L8 | neighbors=[generate_svg.js] | lang=en
- "scratch_og_generate_svg_fs": "fs" | kind=code-symbol | source=scratch_og/generate_svg.js:L1 | neighbors=[generate_svg.js] | lang=en
- "scratch_og_generate_svg_path": "path" | kind=code-symbol | source=scratch_og/generate_svg.js:L2 | neighbors=[generate_svg.js] | lang=en
- "scratch_og_generate_svg_slotitems": "slotItems" | kind=code-symbol | source=scratch_og/generate_svg.js:L10 | neighbors=[generate_svg.js] | lang=en
- "scratch_og_generate_svg_tobase64": "toBase64()" | kind=code-symbol | source=scratch_og/generate_svg.js:L4 | neighbors=[generate_svg.js] | lang=en
- "scratch_og_update_caddy": "update_caddy.py" | kind=code-symbol | source=scratch_og/update_caddy.py:L1 | neighbors=[9265454 feat(store): debounce reward re…] | lang=en
- "scratch_query_roiz_nodessh": "{ NodeSSH }" | kind=code-symbol | source=scratch_query_roiz.js:L1 | neighbors=[scratch_query_roiz.js] | lang=en
- "scratch_query_roiz_run": "run()" | kind=code-symbol | source=scratch_query_roiz.js:L3 | neighbors=[scratch_query_roiz.js] | lang=en
- "scratch_test_ssh_query_nodessh": "{ NodeSSH }" | kind=code-symbol | source=scratch_test_ssh_query.js:L1 | neighbors=[scratch_test_ssh_query.js] | lang=en
- "scratch_test_ssh_query_path": "path" | kind=code-symbol | source=scratch_test_ssh_query.js:L2 | neighbors=[scratch_test_ssh_query.js] | lang=en
- "scratch_test_ssh_query_testkey": "testKey()" | kind=code-symbol | source=scratch_test_ssh_query.js:L4 | neighbors=[scratch_test_ssh_query.js] | lang=en
- "scratch_test_vps_decrypt_main": "main()" | kind=code-symbol | source=scratch_test_vps_decrypt.js:L4 | neighbors=[scratch_test_vps_decrypt.js] | lang=en
- "scratch_test_vps_decrypt_nodessh": "{ NodeSSH }" | kind=code-symbol | source=scratch_test_vps_decrypt.js:L1 | neighbors=[scratch_test_vps_decrypt.js] | lang=en
- "scratch_test_vps_decrypt_path": "path" | kind=code-symbol | source=scratch_test_vps_decrypt.js:L2 | neighbors=[scratch_test_vps_decrypt.js] | lang=en
- "scratch_trigger_demo_article_main": "main()" | kind=code-symbol | source=scratch_trigger_demo_article.js:L4 | neighbors=[scratch_trigger_demo_article.js] | lang=en
- "scratch_trigger_demo_article_nodessh": "{ NodeSSH }" | kind=code-symbol | source=scratch_trigger_demo_article.js:L1 | neighbors=[scratch_trigger_demo_article.js] | lang=en
- "scratch_trigger_demo_article_path": "path" | kind=code-symbol | source=scratch_trigger_demo_article.js:L2 | neighbors=[scratch_trigger_demo_article.js] | lang=en
- "scripts_core_bm25_init": ".__init__()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L285 | neighbors=[BM25] | lang=en
- "scripts_core_rationale_274": "Apply longest-first synonym substitution at token boundaries." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L274 | neighbors=[_normalize()] | lang=en
- "scripts_core_rationale_283": "BM25 ranking algorithm for text search" | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L283 | neighbors=[BM25] | lang=en
- "scripts_core_rationale_297": "Lowercase, normalize synonyms, split, remove punctuation, filter stopwords" | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L297 | neighbors=[.tokenize()] | lang=en
- "scripts_core_rationale_303": "Build BM25 index from documents" | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L303 | neighbors=[.fit()] | lang=en
- "scripts_core_rationale_324": "Score all documents against query" | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L324 | neighbors=[.score()] | lang=en
- "scripts_core_rationale_346": "All indexed terms, for suggestion/typo-recovery purposes." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L346 | neighbors=[.vocabulary()] | lang=en
- "scripts_core_rationale_364": "Return rows and the verified signature of the bytes they came from." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L364 | neighbors=[_load_csv_snapshot()] | lang=en
- "scripts_core_rationale_382": "Load CSV rows from a stable, signature-verified snapshot." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L382 | neighbors=[_load_csv()] | lang=en
- "scripts_core_rationale_387": "Fitted index with cache identity covering fields and scorer version." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L387 | neighbors=[_get_bm25()] | lang=en
- "scripts_core_rationale_417": "Calibrated search returning results, index, and internal diagnostics." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L417 | neighbors=[_search_csv_detailed()] | lang=en
- "scripts_core_rationale_467": "Backward-compatible internal search tuple used by existing callers/tests." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L467 | neighbors=[_search_csv()] | lang=en
- "scripts_core_rationale_484": "Nearest known vocabulary terms for a query that returned 0 hits,\r     so the cal" | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L484 | neighbors=[_suggest_terms()] | lang=en
- "scripts_core_rationale_505": "Suggest complete public identities so a retry can bypass score thresholds." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L505 | neighbors=[_suggest_identities()] | lang=pt
- "scripts_core_rationale_526": "Return non-empty public identities from ordinary and alias fields." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L526 | neighbors=[_row_identities()] | lang=en
- "scripts_core_rationale_539": "Return high-signal product labels/aliases, never every corpus keyword." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L539 | neighbors=[_load_product_keywords()] | lang=en
- "scripts_core_rationale_596": "Apply only explicit, semantic rewrites for routing-only vocabulary." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L596 | neighbors=[_rewrite_query_for_domain()] | lang=en
- "scripts_core_rationale_629": "Auto-detect the most relevant domain from query.\r \r     Matches are weighted by" | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L629 | neighbors=[detect_domain()] | lang=en
- "scripts_core_rationale_665": "Resolve an explicit style identity without opening generic variant ranking." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L665 | neighbors=[_style_identity()] | lang=en
- "scripts_core_rationale_696": "Return one row whose stable public identity exactly matches the query." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L696 | neighbors=[_exact_row_identity()] | lang=en
- "scripts_core_rationale_706": "Load rows for optional identity routing, leaving search to report I/O errors." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L706 | neighbors=[_load_rows_or_empty()] | lang=en
- "scripts_core_rationale_737": "Resolve a deprecated in-domain alias, or expose a cross-domain redirect." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L737 | neighbors=[_style_search_destination()] | lang=pt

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
