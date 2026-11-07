# Node Description Batch 42 of 118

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

- "service_bountyservice_bountyservice_addbounty": ".addBounty()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L53 | neighbors=[BountyService, .broadcastAdded(), .safeName()]
- "service_bountyservice_bountyservice_broadcastadded": ".broadcastAdded()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L338 | neighbors=[BountyService, .addBounty(), .safeName()]
- "service_bountyservice_bountyservice_checkclaimeligibility": ".checkClaimEligibility()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L249 | neighbors=[BountyService, .sameAddress(), .processBountyClaim()]
- "service_bountyservice_bountyservice_finishclaim": ".finishClaim()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L311 | neighbors=[BountyService, .releaseClaimLock(), .processBountyClaim()]
- "service_bountyservice_bountyservice_releaseclaimlock": ".releaseClaimLock()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L49 | neighbors=[BountyService, .finishClaim(), .processBountyClaim()]
- "service_coinflipmanager_coinflipmanager_cancel": ".cancel()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L232 | neighbors=[CoinFlipManager, .refund(), .saveActiveFlips()]
- "service_coinflipmanager_coinflipmanager_cancelallfor": ".cancelAllFor()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L246 | neighbors=[CoinFlipManager, .refund(), .saveActiveFlips()]
- "service_coinflipmanager_coinflipmanager_isoncooldown": ".isOnCooldown()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L55 | neighbors=[CoinFlipManager, .create(), .reserveForJoin()]
- "service_coinflipmanager_coinflipmanager_readstoredflips": ".readStoredFlips()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L379 | neighbors=[CoinFlipManager, .loadActiveFlips(), .loadAndRefundPreviousFlips()]
- "service_coinflipmanager_coinflipmanager_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L293 | neighbors=[CoinFlipManager, .refund(), .saveActiveFlips()]
- "servicelocator": "ServiceLocator" | kind=code-symbol | neighbors=[BMCVCommand.java, BharatSyncVelocity.java, BharatSyncVelocity]
- "socialredismanager": "SocialRedisManager" | kind=code-symbol | neighbors=[SocialStreamConsumer, BharatMCSocial.java, BharatMCSocial]
- "status_pluginstatus": "PluginStatus.java" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/status/PluginStatus.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, PluginStatus, e77f6ba Permanent backup of BharatMC V5…]
- "sync_bharatsync_bharatsync_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L73 | neighbors=[BharatSync, .registerServer(), .startScheduledTask()]
- "sync_bharatsync_bharatsync_startscheduledtask": ".startScheduledTask()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L288 | neighbors=[BharatSync, .onEnable(), .reloadPluginConfig()]
- "tests_test_catalog_refresh_catalogrefreshtest_icon_args": ".icon_args()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_catalog_refresh.py:L52 | neighbors=[CatalogRefreshTest, .test_icon_manifest_normalizes_and_reco…, .test_icon_refresh_rejects_invalid_sche…]
- "tests_test_catalog_refresh_catalogrefreshtest_test_catalog_cross_check_uses_explicit_schema_without_font_file_urls": ".test_catalog_cross_check_uses_explicit_schema_without_font_file_urls()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_catalog_refresh.py:L159 | neighbors=[CatalogRefreshTest, .font_args(), .run_command()]
- "tests_test_catalog_refresh_catalogrefreshtest_test_catalog_rejects_bool_rank_duplicate_axis_and_unreviewed_addition": ".test_catalog_rejects_bool_rank_duplicate_axis_and_unreviewed_addition()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_catalog_refresh.py:L217 | neighbors=[CatalogRefreshTest, .font_args(), .run_command()]
- "tests_test_catalog_refresh_catalogrefreshtest_test_exclusion_sources_match_offline_validator_policy": ".test_exclusion_sources_match_offline_validator_policy()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_catalog_refresh.py:L271 | neighbors=[CatalogRefreshTest, .font_args(), .run_command()]
- "tests_test_catalog_refresh_catalogrefreshtest_test_explicit_license_exclusion_is_reported_and_not_promoted": ".test_explicit_license_exclusion_is_reported_and_not_promoted()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_catalog_refresh.py:L250 | neighbors=[CatalogRefreshTest, .font_args(), .run_command()]
- "tests_test_catalog_refresh_catalogrefreshtest_test_font_refresh_fails_closed_on_concurrency_or_interrupted_pair": ".test_font_refresh_fails_closed_on_concurrency_or_interrupted_pair()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_catalog_refresh.py:L145 | neighbors=[CatalogRefreshTest, .font_args(), .run_command()]
- "tests_test_catalog_refresh_catalogrefreshtest_test_font_refresh_is_deterministic_and_preserves_reviewed_fields": ".test_font_refresh_is_deterministic_and_preserves_reviewed_fields()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_catalog_refresh.py:L77 | neighbors=[CatalogRefreshTest, .font_args(), .run_command()]
- "tests_test_catalog_refresh_catalogrefreshtest_test_font_refresh_rejects_schema_size_dates_and_licenses": ".test_font_refresh_rejects_schema_size_dates_and_licenses()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_catalog_refresh.py:L117 | neighbors=[CatalogRefreshTest, .font_args(), .run_command()]
- "tests_test_catalog_refresh_catalogrefreshtest_test_icon_manifest_normalizes_and_records_all_import_forms": ".test_icon_manifest_normalizes_and_records_all_import_forms()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_catalog_refresh.py:L298 | neighbors=[CatalogRefreshTest, .icon_args(), .run_command()]
- "tests_test_catalog_refresh_catalogrefreshtest_test_icon_refresh_rejects_invalid_schema_size_and_curated_import": ".test_icon_refresh_rejects_invalid_schema_size_and_curated_import()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_catalog_refresh.py:L316 | neighbors=[CatalogRefreshTest, .icon_args(), .run_command()]
- "tests_test_catalog_refresh_catalogrefreshtest_test_live_font_refresh_requires_environment_key": ".test_live_font_refresh_requires_environment_key()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_catalog_refresh.py:L65 | neighbors=[CatalogRefreshTest, .font_args(), .run_command()]
- "tests_test_catalog_refresh_catalogrefreshtest_test_official_metadata_checkout_is_strict_and_reusable": ".test_official_metadata_checkout_is_strict_and_reusable()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_catalog_refresh.py:L173 | neighbors=[CatalogRefreshTest, .font_args(), .run_command()]
- "tests_test_catalog_summary_line_endings": "test_catalog_summary_line_endings.py" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_catalog_summary_line_endings.py:L1 | neighbors=[756b8cd docs: add comprehensive documen…, CatalogSummaryLineEndingsTest, _load_generator()]
- "tests_test_catalog_summary_line_endings_catalogsummarylineendingstest_test_crlf_checkout_produces_the_committed_hashes": ".test_crlf_checkout_produces_the_committed_hashes()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_catalog_summary_line_endings.py:L62 | neighbors=[CatalogSummaryLineEndingsTest, _load_generator(), Simulate a Windows checkout: the record…]
- "tests_test_catalog_summary_line_endings_load_generator": "_load_generator()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_catalog_summary_line_endings.py:L30 | neighbors=[test_catalog_summary_line_endings.py, .test_crlf_checkout_produces_the_commit…, .test_digest_is_identical_for_lf_and_cr…]
- "tests_test_core_data_quality_testsemanticcolors": "TestSemanticColors" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_core_data_quality.py:L39 | neighbors=[test_core_data_quality.py, .test_declared_text_and_ui_pairs_meet_r…, .test_destructive_tokens_are_not_succes…]
- "tests_test_data_contracts_style_identities": "style_identities()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_data_contracts.py:L34 | neighbors=[test_data_contracts.py, split_values(), .test_every_product_and_reasoning_style…]
- "tests_test_data_contracts_testgeneratedcatalogcontract_test_curated_icon_and_summary_drift_fail_closed": ".test_curated_icon_and_summary_drift_fail_closed()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_data_contracts.py:L399 | neighbors=[TestGeneratedCatalogContract, read_rows(), .load_json()]
- "tests_test_data_contracts_testgeneratedcatalogcontract_test_font_license_and_typography_drift_fail_closed": ".test_font_license_and_typography_drift_fail_closed()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_data_contracts.py:L363 | neighbors=[TestGeneratedCatalogContract, read_rows(), .load_json()]
- "tests_test_data_contracts_testgeneratedcatalogcontract_test_font_source_revision_and_exclusion_policy_fail_closed": ".test_font_source_revision_and_exclusion_policy_fail_closed()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_data_contracts.py:L383 | neighbors=[TestGeneratedCatalogContract, read_rows(), .load_json()]
- "tests_test_native_desktop_stack_freshness": "test_native_desktop_stack_freshness.py" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_native_desktop_stack_freshness.py:L1 | neighbors=[756b8cd docs: add comprehensive documen…, _rows(), TestNativeDesktopStackFreshness]
- "tests_test_relevance_evaluator_testfixturevalidation_valid_fixture": ".valid_fixture()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_relevance_evaluator.py:L48 | neighbors=[TestFixtureValidation, .test_rejects_bad_count_duplicate_id_an…, .test_valid_schema()]
- "tests_test_skill_script_paths_resolve": "resolve()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_skill_script_paths.py:L49 | neighbors=[test_skill_script_paths.py, Return (target, None) for a skill-relat…, .test_every_shipped_markdown_invocation…]
- "tests_test_skill_script_paths_skillscriptpathstest_test_every_shipped_markdown_invocation_resolves_from_the_skill_directory": ".test_every_shipped_markdown_invocation_resolves_from_the_skill_directory()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_skill_script_paths.py:L66 | neighbors=[SkillScriptPathsTest, resolve(), shipped_invocations()]
- "tests_test_style_taxonomy": "test_style_taxonomy.py" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_style_taxonomy.py:L1 | neighbors=[756b8cd docs: add comprehensive documen…, read_rows(), TestStyleTaxonomy]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-041.json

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
