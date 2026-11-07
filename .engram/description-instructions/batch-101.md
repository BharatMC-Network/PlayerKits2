# Node Description Batch 102 of 118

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

- "scripts_core_rationale_756": "Main search function with auto-domain detection" | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L756 | neighbors=[search()] | lang=en
- "scripts_core_rationale_849": "Whether a stack query explicitly targets an older framework generation." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L849 | neighbors=[_stack_query_requests_legacy()] | lang=en
- "scripts_core_rationale_889": "Choose one coherent applicability generation for stack retrieval." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L889 | neighbors=[_stack_row_filter()] | lang=en
- "scripts_core_rationale_926": "Resolve a standalone API identifier even when its BM25 IDF is low." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L926 | neighbors=[_exact_stack_identifier()] | lang=en
- "scripts_core_rationale_939": "Prefer the explicit successor row for a brand-new app on legacy-only stacks." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L939 | neighbors=[_legacy_successor_guidance()] | lang=en
- "scripts_core_rationale_952": "Search stack-specific guidelines" | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L952 | neighbors=[search_stack()] | lang=en
- "scripts_design_system_rationale_1022": "Persist design system to design-system/<project>/ folder using Master + Override" | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L1022 | neighbors=[persist_design_system()] | lang=en
- "scripts_design_system_rationale_1102": "Format design system as MASTER.md with hierarchical override logic." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L1102 | neighbors=[format_master_md()] | lang=en
- "scripts_design_system_rationale_130": "WCAG relative luminance of a #RRGGBB string, or None if unparseable." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L130 | neighbors=[_relative_luminance()] | lang=en
- "scripts_design_system_rationale_1407": "Format a page-specific override file with intelligent AI-generated content." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L1407 | neighbors=[format_page_override_md()] | lang=en
- "scripts_design_system_rationale_148": "True when a colors.csv row's Background is a dark surface." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L148 | neighbors=[_palette_is_dark()] | lang=pt
- "scripts_design_system_rationale_1516": "Generate intelligent overrides based on page type using layered search." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L1516 | neighbors=[_generate_intelligent_overrides()] | lang=en
- "scripts_design_system_rationale_154": "WCAG contrast ratio for two hex colors, or None if either is invalid." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L154 | neighbors=[_contrast_ratio()] | lang=en
- "scripts_design_system_rationale_1622": "Detect page type from context and search results." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L1622 | neighbors=[_detect_page_type()] | lang=en
- "scripts_design_system_rationale_165": "True when a styles.csv row describes itself as dark-first." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L165 | neighbors=[_style_is_dark_primary()] | lang=pt
- "scripts_design_system_rationale_181": "True when the query explicitly asks for a dark theme." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L181 | neighbors=[_query_wants_dark()] | lang=en
- "scripts_design_system_rationale_187": "Resolve the mode the rest of the output has to agree with." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L187 | neighbors=[_resolve_color_mode()] | lang=en
- "scripts_design_system_rationale_194": "Keep product brand tokens while deriving accessible dark surfaces." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L194 | neighbors=[_derive_dark_palette()] | lang=en
- "scripts_design_system_rationale_222": "Pick the highest-ranked palette matching the resolved mode.\r \r     Only the dark" | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L222 | neighbors=[_select_palette_for_mode()] | lang=en
- "scripts_design_system_rationale_247": "Drop \"avoid dark mode\" advice once dark mode is the resolved answer." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L247 | neighbors=[_filter_anti_patterns_for_mode()] | lang=en
- "scripts_design_system_rationale_258": "Light/dark support labels that agree with the product's anti-patterns.\r \r     A" | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L258 | neighbors=[_mode_support_labels()] | lang=en
- "scripts_design_system_rationale_274": "Primary for outline-button text when it is readable, else the foreground." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L274 | neighbors=[_button_outline_text_color()] | lang=en
- "scripts_design_system_rationale_284": "Generates design system recommendations from aggregated searches." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L284 | neighbors=[DesignSystemGenerator] | lang=en
- "scripts_design_system_rationale_293": "Load reasoning rules from CSV." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L293 | neighbors=[._load_reasoning()] | lang=en
- "scripts_design_system_rationale_346": "Execute searches across multiple domains." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L346 | neighbors=[._multi_domain_search()] | lang=en
- "scripts_design_system_rationale_383": "Find matching reasoning rule for a category." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L383 | neighbors=[._find_reasoning_rule()] | lang=en
- "scripts_design_system_rationale_391": "Apply reasoning rules to search results." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L391 | neighbors=[._apply_reasoning()] | lang=en
- "scripts_design_system_rationale_434": "Select best matching result based on priority keywords." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L434 | neighbors=[._select_best_match()] | lang=en
- "scripts_design_system_rationale_471": "Extract results list from search result dict." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L471 | neighbors=[._extract_results()] | lang=en
- "scripts_design_system_rationale_476": "Generate complete design system recommendation.\r \r         variance/motion/densi" | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L476 | neighbors=[.generate()] | lang=en
- "scripts_design_system_rationale_637": "Convert hex color to ANSI True Color swatch (██) with fallback." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L637 | neighbors=[hex_to_ansi()] | lang=en
- "scripts_design_system_rationale_651": "Like str.ljust but accounts for zero-width ANSI escape sequences." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L651 | neighbors=[ansi_ljust()] | lang=en
- "scripts_design_system_rationale_659": "Create a Unicode section separator: ├─── NAME ───...┤" | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L659 | neighbors=[section_header()] | lang=pt
- "scripts_design_system_rationale_666": "Format design system as Unicode box with ANSI color swatches." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L666 | neighbors=[format_ascii_box()] | lang=en
- "scripts_design_system_rationale_818": "Format design system as markdown." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L818 | neighbors=[format_markdown()] | lang=en
- "scripts_design_system_rationale_91": "Bucket a 1-10 dial value into its tier config. Returns None if value is None." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L91 | neighbors=[_resolve_dial()] | lang=en
- "scripts_design_system_rationale_948": "Main entry point for design system generation.\r \r     Args:\r         query: Sear" | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L948 | neighbors=[generate_design_system()] | lang=en
- "scripts_design_system_rationale_987": "Slugify a name into a single safe path segment.\r \r     Only [a-z0-9_-] survives;" | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L987 | neighbors=[safe_slug()] | lang=pt
- "scripts_design_system_rationale_998": "Write fully to a temp file, then publish atomically." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L998 | neighbors=[_write_persisted_file()] | lang=en
- "scripts_jq_shim_args": "args" | kind=code-symbol | source=.agents/skills/minecraft-world-generation/scripts/jq-shim.mjs:L170 | neighbors=[jq-shim.mjs] | lang=en

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-101.json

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
