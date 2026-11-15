# Node Description Batch 21 of 126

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

- "redis_socialredismanager_socialredismanager_withconnection": ".withConnection()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialRedisManager.java:L64 | neighbors=[SocialRedisManager, .bufferSocialMessage(), .ensureConsumerGroupExists(), .generateLinkCodeDirect(), .isPlayerWebOnline()]
- "redis_socialstreamconsumer_socialstreamconsumer_processmessage": ".processMessage()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L124 | neighbors=[SocialStreamConsumer, .consumeLoop(), .ack(), .handleDiscordLinkedNotification(), .handleDmDelivery()]
- "scheduler_pluginscheduler_pluginscheduler": "PluginScheduler" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/PluginScheduler.java:L6 | neighbors=[PluginScheduler.java, .runTask(), .runTaskForEntity(), .runTaskLater(), .runTaskTimer()]
- "scripts_core_bm25_score": ".score()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L323 | neighbors=[BM25, .tokenize(), _passes_threshold(), Score all documents against query, _search_csv_detailed()]
- "scripts_core_bm25_vocabulary": ".vocabulary()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L345 | neighbors=[BM25, _query_coverage(), All indexed terms, for suggestion/typo-…, _rewrite_query_for_domain(), _suggest_terms()]
- "scripts_core_domain_keywords": "_domain_keywords()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L564 | neighbors=[core.py, detect_domain(), _file_signature(), _load_product_keywords(), _rewrite_query_for_domain()]
- "scripts_core_legacy_successor_guidance": "_legacy_successor_guidance()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L938 | neighbors=[core.py, _normalize(), search(), Prefer the explicit successor row for a…, search_stack()]
- "scripts_core_load_csv": "_load_csv()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L381 | neighbors=[core.py, _load_csv_snapshot(), _load_product_keywords(), _load_rows_or_empty(), Load CSV rows from a stable, signature-…]
- "scripts_core_load_csv_snapshot": "_load_csv_snapshot()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L363 | neighbors=[core.py, _load_csv(), _file_signature(), Return rows and the verified signature …, _search_csv_detailed()]
- "scripts_core_load_rows_or_empty": "_load_rows_or_empty()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L705 | neighbors=[core.py, _load_csv(), Load rows for optional identity routing…, search(), search_stack()]
- "scripts_core_query_coverage": "_query_coverage()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L406 | neighbors=[core.py, _passes_threshold(), .tokenize(), .vocabulary(), _search_csv_detailed()]
- "scripts_core_row_identities": "_row_identities()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L525 | neighbors=[core.py, _exact_row_identity(), Return non-empty public identities from…, _style_identity(), _suggest_identities()]
- "scripts_core_stack_query_requests_legacy": "_stack_query_requests_legacy()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L848 | neighbors=[core.py, Whether a stack query explicitly target…, _normalize(), search(), _stack_row_filter()]
- "scripts_core_stack_row_filter": "_stack_row_filter()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L888 | neighbors=[core.py, Choose one coherent applicability gener…, search_stack(), _normalize(), _stack_query_requests_legacy()]
- "scripts_core_style_identity": "_style_identity()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L664 | neighbors=[core.py, Resolve an explicit style identity with…, search(), _normalize(), _row_identities()]
- "scripts_design_system_contrast_ratio": "_contrast_ratio()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L153 | neighbors=[design_system.py, _button_outline_text_color(), _relative_luminance(), _derive_dark_palette(), WCAG contrast ratio for two hex colors,…]
- "scripts_design_system_designsystemgenerator_apply_reasoning": "._apply_reasoning()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L390 | neighbors=[DesignSystemGenerator, ._find_reasoning_rule(), ._resolve_style(), .generate(), Apply reasoning rules to search results.]
- "scripts_design_system_designsystemgenerator_init": ".__init__()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L286 | neighbors=[DesignSystemGenerator, ._build_style_lookup(), ._load_landing_patterns(), ._load_reasoning(), ._load_styles()]
- "scripts_design_system_resolve_color_mode": "_resolve_color_mode()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L186 | neighbors=[design_system.py, .generate(), Resolve the mode the rest of the output…, _query_wants_dark(), _style_is_dark_primary()]
- "scripts_design_system_select_palette_for_mode": "_select_palette_for_mode()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L220 | neighbors=[design_system.py, .generate(), Pick the highest-ranked palette matchin…, _derive_dark_palette(), _palette_is_dark()]
- "scripts_jq_shim_collectblockstatemodels": "collectBlockstateModels()" | kind=code-symbol | source=.agents/skills/minecraft-world-generation/scripts/jq-shim.mjs:L36 | neighbors=[jq-shim.mjs, collectRecursiveProperty(), isObject(), present(), evaluateFilter()]
- "scripts_jq_shim_isinteger": "isInteger()" | kind=code-symbol | source=.agents/skills/minecraft-resource-pack/scripts/jq-shim.mjs:L131 | neighbors=[jq-shim.mjs, evaluateFilter(), isLegacySupportedFormats(), isPackVersion(), isSupportedFormats()]
- "scripts_reasoning_contract": "reasoning_contract.py" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/reasoning_contract.py:L1 | neighbors=[apply_decision_rules(), _object_without_duplicates(), parse_decision_rules(), _validate_action(), 756b8cd docs: add comprehensive documen…]
- "scripts_validate_data_read_rows": "_read_rows()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L163 | neighbors=[validate_data.py, _check_catalog_summary(), _check_file(), _valid_catalog_source_key(), _valid_dataset_source_key()]
- "scripts_validate_data_split": "_split()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L208 | neighbors=[validate_data.py, _check_font_catalog(), _check_icon_contract(), _check_style_contract(), validate()]
- "security_securitymanager": "SecurityManager.java" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L1 | neighbors=[SecureRandom, FailedAttempt, SecurityManager, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "security_securitymanager_securitymanager_validateapikey": ".validateApiKey()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L51 | neighbors=[SecurityManager, .clearFailedAttempts(), .getClientIdentifier(), .isRateLimited(), .recordFailedAttempt()]
- "serverversion": "ServerVersion" | kind=code-symbol | neighbors=[PlayerKits2.java, PlayerKits2, KitItemManager.java, NMSManager.java, NMSManager]
- "service_bountyservice_bountyservice_processbountyclaim": ".processBountyClaim()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L302 | neighbors=[BountyService, .checkClaimEligibility(), .finishClaim(), .releaseClaimLock(), .unmarkSelfBountied()]
- "service_coinflipmanager_coinflipmanager_create": ".create()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L77 | neighbors=[CoinFlipManager, .isOnCooldown(), .play(), .refund(), .saveActiveFlips()]
- "service_coinflipmanager_coinflipmanager_loadactiveflips": ".loadActiveFlips()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L364 | neighbors=[CoinFlipManager, .readStoredFlips(), .refund(), .saveActiveFlips(), .loadAndRefundPreviousFlips()]
- "service_coinflipmanager_coinflipmanager_loadandrefundpreviousflips": ".loadAndRefundPreviousFlips()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L277 | neighbors=[CoinFlipManager, .loadActiveFlips(), .readStoredFlips(), .refund(), .saveActiveFlips()]
- "sound": "Sound" | kind=code-symbol | neighbors=[PluginConfig.java, GuiManager.java, PinataManager.java, BountyService.java, CoinFlipManager.java]
- "tasks_inventoryupdatetaskmanager_inventoryupdatetaskmanager": "InventoryUpdateTaskManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/tasks/InventoryUpdateTaskManager.java:L15 | neighbors=[InventoryUpdateTaskManager.java, PlayerKits2, .execute(), .InventoryUpdateTaskManager(), .start()]
- "tasks_playerdatasavetask": "PlayerDataSaveTask.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/tasks/PlayerDataSaveTask.java:L1 | neighbors=[PlayerKits2, PlayerDataSaveTask, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…, BukkitRunnable]
- "tests_test_core_testdiagnosticscontracts": "TestDiagnosticsContracts" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_core.py:L326 | neighbors=[test_core.py, BM25, DesignSystemGenerator, .test_diagnostics_opt_in_is_additive_fo…, .test_diagnostics_opt_in_is_additive_fo…]
- "tests_test_core_testreasoningmatch": "TestReasoningMatch" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_core.py:L313 | neighbors=[test_core.py, BM25, DesignSystemGenerator, .test_known_category_matches_exactly(), .test_unknown_category_falls_back_grace…]
- "tests_test_data_contracts_teststyleidentitycontract": "TestStyleIdentityContract" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_data_contracts.py:L41 | neighbors=[test_data_contracts.py, DesignSystemGenerator, .setUp(), .test_every_product_and_reasoning_style…, .test_ids_aliases_status_and_parents_ar…]
- "tests_test_design_system_stack_teststackflagwithdesignsystem": "TestStackFlagWithDesignSystem" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_design_system_stack.py:L30 | neighbors=[test_design_system_stack.py, .run_search(), .test_design_system_with_stack_succeeds…, .test_design_system_without_stack_stays…, .test_stack_search_alone_never_warns()]
- "tests_test_relevance_evaluator_testmetricmath": "TestMetricMath" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_relevance_evaluator.py:L17 | neighbors=[test_relevance_evaluator.py, .test_ndcg_uses_graded_gain_and_handles…, .test_precision_counts_missing_ranks_as…, .test_reciprocal_rank_stops_at_k(), .test_result_grades_match_identity_subs…]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-020.json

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
