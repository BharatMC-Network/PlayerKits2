# Node Description Batch 21 of 120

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

- "scripts_core_style_identity": "_style_identity()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L664 | neighbors=[core.py, Resolve an explicit style identity with…, search(), _normalize(), _row_identities()]
- "scripts_design_system_contrast_ratio": "_contrast_ratio()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L153 | neighbors=[design_system.py, _button_outline_text_color(), _relative_luminance(), _derive_dark_palette(), WCAG contrast ratio for two hex colors,…]
- "scripts_design_system_designsystemgenerator_apply_reasoning": "._apply_reasoning()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L390 | neighbors=[DesignSystemGenerator, ._find_reasoning_rule(), ._resolve_style(), .generate(), Apply reasoning rules to search results.]
- "scripts_design_system_designsystemgenerator_init": ".__init__()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L286 | neighbors=[DesignSystemGenerator, ._build_style_lookup(), ._load_landing_patterns(), ._load_reasoning(), ._load_styles()]
- "scripts_design_system_resolve_color_mode": "_resolve_color_mode()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L186 | neighbors=[design_system.py, .generate(), Resolve the mode the rest of the output…, _query_wants_dark(), _style_is_dark_primary()]
- "scripts_design_system_select_palette_for_mode": "_select_palette_for_mode()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L220 | neighbors=[design_system.py, .generate(), Pick the highest-ranked palette matchin…, _derive_dark_palette(), _palette_is_dark()]
- "scripts_jq_shim_collectblockstatemodels": "collectBlockstateModels()" | kind=code-symbol | source=.agents/skills/minecraft-world-generation/scripts/jq-shim.mjs:L36 | neighbors=[jq-shim.mjs, collectRecursiveProperty(), isObject(), present(), evaluateFilter()]
- "scripts_jq_shim_isinteger": "isInteger()" | kind=code-symbol | source=.agents/skills/minecraft-resource-pack/scripts/jq-shim.mjs:L131 | neighbors=[jq-shim.mjs, evaluateFilter(), isLegacySupportedFormats(), isPackVersion(), isSupportedFormats()]
- "scripts_reasoning_contract": "reasoning_contract.py" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/reasoning_contract.py:L1 | neighbors=[756b8cd docs: add comprehensive documen…, apply_decision_rules(), _object_without_duplicates(), parse_decision_rules(), _validate_action()]
- "scripts_validate_data_read_rows": "_read_rows()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L163 | neighbors=[validate_data.py, _check_catalog_summary(), _check_file(), _valid_catalog_source_key(), _valid_dataset_source_key()]
- "scripts_validate_data_split": "_split()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L208 | neighbors=[validate_data.py, _check_font_catalog(), _check_icon_contract(), _check_style_contract(), validate()]
- "security_securitymanager": "SecurityManager.java" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, SecureRandom, FailedAttempt, SecurityManager, e77f6ba Permanent backup of BharatMC V5…]
- "security_securitymanager_securitymanager_validateapikey": ".validateApiKey()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L51 | neighbors=[SecurityManager, .clearFailedAttempts(), .getClientIdentifier(), .isRateLimited(), .recordFailedAttempt()]
- "serverversion": "ServerVersion" | kind=code-symbol | neighbors=[PlayerKits2.java, PlayerKits2, KitItemManager.java, NMSManager.java, NMSManager]
- "service_bountyservice_bountyservice_processbountyclaim": ".processBountyClaim()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L302 | neighbors=[BountyService, .checkClaimEligibility(), .finishClaim(), .releaseClaimLock(), .unmarkSelfBountied()]
- "service_coinflipmanager_coinflipmanager_create": ".create()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L77 | neighbors=[CoinFlipManager, .isOnCooldown(), .play(), .refund(), .saveActiveFlips()]
- "service_coinflipmanager_coinflipmanager_loadactiveflips": ".loadActiveFlips()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L364 | neighbors=[CoinFlipManager, .readStoredFlips(), .refund(), .saveActiveFlips(), .loadAndRefundPreviousFlips()]
- "service_coinflipmanager_coinflipmanager_loadandrefundpreviousflips": ".loadAndRefundPreviousFlips()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L277 | neighbors=[CoinFlipManager, .loadActiveFlips(), .readStoredFlips(), .refund(), .saveActiveFlips()]
- "sound": "Sound" | kind=code-symbol | neighbors=[PluginConfig.java, GuiManager.java, PinataManager.java, BountyService.java, CoinFlipManager.java]
- "tasks_inventoryupdatetaskmanager_inventoryupdatetaskmanager": "InventoryUpdateTaskManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/tasks/InventoryUpdateTaskManager.java:L15 | neighbors=[InventoryUpdateTaskManager.java, PlayerKits2, .execute(), .InventoryUpdateTaskManager(), .start()]
- "tasks_playerdatasavetask": "PlayerDataSaveTask.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/tasks/PlayerDataSaveTask.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, PlayerKits2, PlayerDataSaveTask, e77f6ba Permanent backup of BharatMC V5…, BukkitRunnable]
- "tests_test_core_testdiagnosticscontracts": "TestDiagnosticsContracts" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_core.py:L326 | neighbors=[test_core.py, BM25, DesignSystemGenerator, .test_diagnostics_opt_in_is_additive_fo…, .test_diagnostics_opt_in_is_additive_fo…]
- "tests_test_core_testreasoningmatch": "TestReasoningMatch" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_core.py:L313 | neighbors=[test_core.py, BM25, DesignSystemGenerator, .test_known_category_matches_exactly(), .test_unknown_category_falls_back_grace…]
- "tests_test_data_contracts_teststyleidentitycontract": "TestStyleIdentityContract" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_data_contracts.py:L41 | neighbors=[test_data_contracts.py, DesignSystemGenerator, .setUp(), .test_every_product_and_reasoning_style…, .test_ids_aliases_status_and_parents_ar…]
- "tests_test_design_system_stack_teststackflagwithdesignsystem": "TestStackFlagWithDesignSystem" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_design_system_stack.py:L30 | neighbors=[test_design_system_stack.py, .run_search(), .test_design_system_with_stack_succeeds…, .test_design_system_without_stack_stays…, .test_stack_search_alone_never_warns()]
- "tests_test_relevance_evaluator_testmetricmath": "TestMetricMath" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_relevance_evaluator.py:L17 | neighbors=[test_relevance_evaluator.py, .test_ndcg_uses_graded_gain_and_handles…, .test_precision_counts_missing_ranks_as…, .test_reciprocal_rank_stops_at_k(), .test_result_grades_match_identity_subs…]
- "tests_test_skill_script_paths": "test_skill_script_paths.py" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_skill_script_paths.py:L1 | neighbors=[756b8cd docs: add comprehensive documen…, resolve(), shipped_invocations(), SkillScriptPathsTest, Every script invocation in the shipped …]
- "tests_test_text_layout_resilience_testtextlayoutdatacontracts": "TestTextLayoutDataContracts" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_text_layout_resilience.py:L68 | neighbors=[test_text_layout_resilience.py, .setUpClass(), .test_new_tailwind_rows_are_unique_curr…, .test_new_ux_rows_are_unique_sequential…, .test_refined_rows_are_context_sensitiv…]
- "tests_test_web_stack_freshness_rows": "_rows()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_web_stack_freshness.py:L31 | neighbors=[test_web_stack_freshness.py, .test_active_rows_use_the_verified_curr…, .test_high_impact_rows_use_official_sou…, .test_stale_apis_are_not_recommended_by…, .test_web_rows_have_explicit_freshness_…]
- "titles_titleapi_titleapi": "TitleAPI" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/libs/titles/TitleAPI.java:L15 | neighbors=[TitleAPI.java, Listener, .getNMSClass(), .sendPacket(), .sendTitle()]
- "util_authutils_authutils_isfloodgateconnection": ".isFloodgateConnection()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthUtils.java:L169 | neighbors=[AuthUtils, .checkBedrockDetailed(), .isBedrockConnection(), .isBedrockPlayer(), .getFloodgatePlayer()]
- "util_authutils_authutils_isfloodgateid": ".isFloodgateId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthUtils.java:L137 | neighbors=[AuthUtils, .checkBedrockDetailed(), .isBedrockConnection(), .isBedrockPlayer(), .isFloodgateUuid()]
- "util_cancellabletask_cancellabletask": "CancellableTask" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/CancellableTask.java:L14 | neighbors=[CancellableTask.java, ScheduledTask, .cancelAll(), .cancelTask(), .runAsync()]
- "util_cooldowns_cooldowns": "Cooldowns" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Cooldowns.java:L7 | neighbors=[Cooldowns.java, .clear(), .isCooling(), .mark(), .remaining()]
- "util_messagemanager_messagemanager_getmessagelist": ".getMessageList()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L219 | neighbors=[MessageManager, .getNestedValue(), .getPrefixedMessage(), .getRawMessageList(), .replacePrefixPlaceholders()]
- "util_messagemanager_messagemanager_getprefixedmessage": ".getPrefixedMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L623 | neighbors=[MessageManager, .getMessage(), .getMessageList(), .getBMCPrefix(), .sendCustomMessage()]
- "util_messagemanager_messagemanager_getrawmessage": ".getRawMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L102 | neighbors=[MessageManager, .getBMCPrefix(), .getNestedValue(), .replacePrefixPlaceholders(), .sendMessage()]
- "util_messagemanager_messagemanager_sendmessagelist": ".sendMessageList()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L427 | neighbors=[MessageManager, .getMessage(), .getRawMessageList(), .replacePlaceholders(), .sendMessage()]
- "util_text": "Text.java" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Text.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, DecimalFormat, Text, 85d4ed9 Add Data Import/Export feature, ChatColor]
- "validation_commandvalidator": "CommandValidator.java" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/validation/CommandValidator.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Pattern, CommandValidator, ValidationResult, e77f6ba Permanent backup of BharatMC V5…]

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
