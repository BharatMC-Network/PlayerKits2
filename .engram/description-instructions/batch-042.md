# Node Description Batch 43 of 120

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

- "scripts_design_system_filter_anti_patterns_for_mode": "_filter_anti_patterns_for_mode()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L246 | neighbors=[design_system.py, .generate(), Drop "avoid dark mode" advice once dark…]
- "scripts_design_system_hex_to_ansi": "hex_to_ansi()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L636 | neighbors=[design_system.py, format_ascii_box(), Convert hex color to ANSI True Color sw…]
- "scripts_design_system_query_wants_dark": "_query_wants_dark()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L180 | neighbors=[design_system.py, True when the query explicitly asks for…, _resolve_color_mode()]
- "scripts_design_system_resolve_dial": "_resolve_dial()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L90 | neighbors=[design_system.py, .generate(), Bucket a 1-10 dial value into its tier …]
- "scripts_design_system_safe_slug": "safe_slug()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L986 | neighbors=[design_system.py, persist_design_system(), Slugify a name into a single safe path …]
- "scripts_design_system_section_header": "section_header()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L658 | neighbors=[design_system.py, format_ascii_box(), Create a Unicode section separator: ├──…]
- "scripts_design_system_style_is_dark_primary": "_style_is_dark_primary()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L164 | neighbors=[design_system.py, True when a styles.csv row describes it…, _resolve_color_mode()]
- "scripts_design_system_write_persisted_file": "_write_persisted_file()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L997 | neighbors=[design_system.py, persist_design_system(), Write fully to a temp file, then publis…]
- "scripts_jq_shim_collectcustommodeldataselectcases": "collectCustomModelDataSelectCases()" | kind=code-symbol | source=.agents/skills/minecraft-resource-pack/scripts/jq-shim.mjs:L181 | neighbors=[jq-shim.mjs, walk(), evaluateFilter()]
- "scripts_jq_shim_collectitemdefinitionmodels": "collectItemDefinitionModels()" | kind=code-symbol | source=.agents/skills/minecraft-resource-pack/scripts/jq-shim.mjs:L92 | neighbors=[jq-shim.mjs, walk(), evaluateFilter()]
- "scripts_jq_shim_collectnestedfeaturerefs": "collectNestedFeatureRefs()" | kind=code-symbol | source=.agents/skills/minecraft-world-generation/scripts/jq-shim.mjs:L83 | neighbors=[jq-shim.mjs, present(), evaluateFilter()]
- "scripts_jq_shim_collectrecursiveproperty": "collectRecursiveProperty()" | kind=code-symbol | source=.agents/skills/minecraft-world-generation/scripts/jq-shim.mjs:L28 | neighbors=[jq-shim.mjs, collectBlockstateModels(), walk()]
- "scripts_jq_shim_collectsoundentries": "collectSoundEntries()" | kind=code-symbol | source=.agents/skills/minecraft-resource-pack/scripts/jq-shim.mjs:L75 | neighbors=[jq-shim.mjs, walk(), evaluateFilter()]
- "scripts_jq_shim_collectsounds": "collectSounds()" | kind=code-symbol | source=.agents/skills/minecraft-world-generation/scripts/jq-shim.mjs:L58 | neighbors=[jq-shim.mjs, walk(), evaluateFilter()]
- "scripts_jq_shim_collecttemplatepoolelementrows": "collectTemplatePoolElementRows()" | kind=code-symbol | source=.agents/skills/minecraft-world-generation/scripts/jq-shim.mjs:L95 | neighbors=[jq-shim.mjs, walk(), evaluateFilter()]
- "scripts_jq_shim_flattenoptionalfield": "flattenOptionalField()" | kind=code-symbol | source=.agents/skills/minecraft-world-generation/scripts/jq-shim.mjs:L75 | neighbors=[jq-shim.mjs, evaluateFilter(), present()]
- "scripts_jq_shim_ispackversion": "isPackVersion()" | kind=code-symbol | source=.agents/skills/minecraft-resource-pack/scripts/jq-shim.mjs:L135 | neighbors=[jq-shim.mjs, evaluateFilter(), isInteger()]
- "scripts_jq_shim_packhasfield": "packHasField()" | kind=code-symbol | source=.agents/skills/minecraft-resource-pack/scripts/jq-shim.mjs:L140 | neighbors=[jq-shim.mjs, evaluateFilter(), isObject()]
- "scripts_reasoning_contract_parse_decision_rules": "parse_decision_rules()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/reasoning_contract.py:L67 | neighbors=[reasoning_contract.py, _validate_action(), Parse the canonical condition -> action…]
- "scripts_validate_data_check_color_contract": "_check_color_contract()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L387 | neighbors=[validate_data.py, contrast_ratio(), _check_core_data_contract()]
- "scripts_validate_data_check_file": "_check_file()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L169 | neighbors=[validate_data.py, _read_rows(), validate()]
- "scripts_validate_data_check_icon_contract": "_check_icon_contract()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L702 | neighbors=[validate_data.py, _check_core_data_contract(), _split()]
- "scripts_validate_data_check_phosphor_catalog": "_check_phosphor_catalog()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L600 | neighbors=[validate_data.py, _check_catalog_contract(), _catalog_date()]
- "scripts_validate_data_check_style_contract": "_check_style_contract()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L231 | neighbors=[validate_data.py, _split(), validate()]
- "scripts_validate_data_font_families": "_font_families()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L436 | neighbors=[validate_data.py, _check_font_catalog(), _check_typography_contract()]
- "scripts_validate_data_imported_weights": "_imported_weights()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L449 | neighbors=[validate_data.py, _check_font_catalog(), _check_typography_contract()]
- "scripts_validate_data_valid_catalog_source_key": "_valid_catalog_source_key()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L873 | neighbors=[validate_data.py, _check_provenance(), _read_rows()]
- "scripts_validate_data_valid_dataset_source_key": "_valid_dataset_source_key()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L842 | neighbors=[validate_data.py, _check_provenance(), _read_rows()]
- "security_securitymanager_failedattempt_getcount": ".getCount()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L216 | neighbors=[FailedAttempt, .isRateLimited(), .recordFailedAttempt()]
- "serverinfo": "ServerInfo" | kind=code-symbol | neighbors=[EmbeddedAuthServer.java, EmbeddedAuthServer, ExternalLimboRoutingTest.java]
- "service_bountyservice_bountyservice_addbounty": ".addBounty()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L121 | neighbors=[BountyService, .broadcastAdded(), .safeName()]
- "service_bountyservice_bountyservice_broadcastadded": ".broadcastAdded()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L474 | neighbors=[BountyService, .addBounty(), .safeName()]
- "service_bountyservice_bountyservice_checkclaimeligibility": ".checkClaimEligibility()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L385 | neighbors=[BountyService, .sameAddress(), .processBountyClaim()]
- "service_bountyservice_bountyservice_finishclaim": ".finishClaim()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L447 | neighbors=[BountyService, .releaseClaimLock(), .processBountyClaim()]
- "service_bountyservice_bountyservice_releaseclaimlock": ".releaseClaimLock()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L117 | neighbors=[BountyService, .finishClaim(), .processBountyClaim()]
- "service_bountyservice_bountyservice_unmarkselfbountied": ".unmarkSelfBountied()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L72 | neighbors=[BountyService, .processBountyClaim(), .removeBounty()]
- "service_coinflipmanager_coinflipmanager_cancel": ".cancel()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L232 | neighbors=[CoinFlipManager, .refund(), .saveActiveFlips()]
- "service_coinflipmanager_coinflipmanager_cancelallfor": ".cancelAllFor()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L246 | neighbors=[CoinFlipManager, .refund(), .saveActiveFlips()]
- "service_coinflipmanager_coinflipmanager_isoncooldown": ".isOnCooldown()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L55 | neighbors=[CoinFlipManager, .create(), .reserveForJoin()]
- "service_coinflipmanager_coinflipmanager_readstoredflips": ".readStoredFlips()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L379 | neighbors=[CoinFlipManager, .loadActiveFlips(), .loadAndRefundPreviousFlips()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-042.json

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
