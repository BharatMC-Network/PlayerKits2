# Node Description Batch 28 of 119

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

- "tests_test_data_contracts_testgeneratedcatalogcontract_load_json": ".load_json()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_data_contracts.py:L356 | neighbors=[TestGeneratedCatalogContract, .test_curated_icon_and_summary_drift_fa…, .test_font_license_and_typography_drift…, .test_font_source_revision_and_exclusio…]
- "tests_test_data_contracts_teststyleidentitycontract_test_every_product_and_reasoning_style_reference_resolves": ".test_every_product_and_reasoning_style_reference_resolves()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_data_contracts.py:L66 | neighbors=[TestStyleIdentityContract, read_rows(), split_values(), style_identities()]
- "tests_test_design_system_stack_teststackflagwithdesignsystem_run_search": ".run_search()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_design_system_stack.py:L31 | neighbors=[TestStackFlagWithDesignSystem, .test_design_system_with_stack_succeeds…, .test_design_system_without_stack_stays…, .test_stack_search_alone_never_warns()]
- "tests_test_native_desktop_stack_freshness_rows": "_rows()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_native_desktop_stack_freshness.py:L24 | neighbors=[test_native_desktop_stack_freshness.py, .test_deprecated_symbols_are_not_recomm…, .test_high_impact_rows_use_official_sou…, .test_rows_have_final_freshness_metadat…]
- "tests_test_relevance_evaluator": "test_relevance_evaluator.py" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_relevance_evaluator.py:L1 | neighbors=[756b8cd docs: add comprehensive documen…, TestFixtureValidation, TestMetricMath, TestThresholdGate]
- "tests_test_relevance_evaluator_testfixturevalidation": "TestFixtureValidation" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_relevance_evaluator.py:L46 | neighbors=[test_relevance_evaluator.py, .test_rejects_bad_count_duplicate_id_an…, .test_valid_schema(), .valid_fixture()]
- "tests_test_text_layout_resilience": "test_text_layout_resilience.py" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_text_layout_resilience.py:L1 | neighbors=[756b8cd docs: add comprehensive documen…, read_rows(), TestTextLayoutDataContracts, TestTextLayoutRetrieval]
- "util_asynchelper_asynchelper": "AsyncHelper" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/AsyncHelper.java:L17 | neighbors=[AsyncHelper.java, .AsyncHelper(), .run(), .supply()]
- "util_authdebug": "AuthDebug.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthDebug.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Logger, AuthDebug, b420254 Fix 1.21.11 Auth-Limbo visual p…]
- "util_authutils_authutils_checkbedrockdetailed": ".checkBedrockDetailed()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthUtils.java:L294 | neighbors=[AuthUtils, .isBedrockUsername(), .isFloodgateConnection(), .isFloodgateId()]
- "util_authutils_authutils_isbedrockconnection": ".isBedrockConnection()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthUtils.java:L285 | neighbors=[AuthUtils, .isBedrockUsername(), .isFloodgateConnection(), .isFloodgateId()]
- "util_authutils_authutils_isbedrockplayer": ".isBedrockPlayer()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthUtils.java:L205 | neighbors=[AuthUtils, .isBedrockUsername(), .isFloodgateConnection(), .isFloodgateId()]
- "util_authutils_authutils_isbedrockusername": ".isBedrockUsername()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthUtils.java:L190 | neighbors=[AuthUtils, .checkBedrockDetailed(), .isBedrockConnection(), .isBedrockPlayer()]
- "util_debuglogger_debuglogger_warning": ".warning()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L34 | neighbors=[DebugLogger, .logSecurity(), .logWarningWithContext(), .security()]
- "util_items_items": "Items" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Items.java:L12 | neighbors=[Items.java, .head(), .item(), .Items()]
- "util_messagemanager_messagemanager_broadcastmessage": ".broadcastMessage()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/util/MessageManager.java:L167 | neighbors=[MessageManager, .getMessage(), .replacePlaceholders(), .sendMessage()]
- "util_messagemanager_messagemanager_getmessagenoprefix": ".getMessageNoPrefix()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L304 | neighbors=[MessageManager, .getMessage(), .getNestedValue(), .replacePrefixPlaceholders()]
- "util_messagemanager_messagemanager_replaceplaceholders": ".replacePlaceholders()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/util/MessageManager.java:L232 | neighbors=[MessageManager, .broadcastMessage(), .sendMessage(), .sendMessageList()]
- "util_minimessageutil_minimessageutil_sendactionbarcomponent": ".sendActionBarComponent()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MiniMessageUtil.java:L752 | neighbors=[MiniMessageUtil, .sendActionBar(), .sendActionBarComponentPacket(), .sendActionBarPacket()]
- "util_minimessageutil_minimessageutil_sendcomponenttoplayer": ".sendComponentToPlayer()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MiniMessageUtil.java:L458 | neighbors=[MiniMessageUtil, .broadcast(), .sendComponentPacket(), .sendMessage()]
- "util_playerutil_playerutil": "PlayerUtil" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/PlayerUtil.java:L6 | neighbors=[PlayerUtil.java, .getBareName(), .getPlayerWithVariations(), .isPlayerMatching()]
- "util_ratelimiter": "RateLimiter.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/RateLimiter.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Cache, RateLimiter, 85d4ed9 Add Data Import/Export feature]
- "util_redirectutil_redirectutil": "RedirectUtil" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/RedirectUtil.java:L11 | neighbors=[RedirectUtil.java, .buildCandidateList(), .releaseAndRedirect(), .tryNextCandidate()]
- "util_threadmanager": "ThreadManager.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/ThreadManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatSync, ThreadManager, e77f6ba Permanent backup of BharatMC V5…]
- "utils_bharatmcbanner_bharatmcbanner_displayfullstartupsequence": ".displayFullStartupSequence()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/utils/BharatMCBanner.java:L115 | neighbors=[BharatMCBanner, .displayMainBanner(), .displayStartupBanner(), .displayVersionBanner()]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_onproxyinitialization": ".onProxyInitialization()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L78 | neighbors=[BharatMCVoteVelocity, .initializeRedis(), .loadConfig(), .registerNuVotifierListener()]
- "velocity_voteredismanager": "VoteRedisManager.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteRedisManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, f95cf5d feat(social): shared redis conn…, Logger, VoteRedisManager]
- "verify_pkbaseerror": "PKBaseError.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKBaseError.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Player, PKBaseError, e77f6ba Permanent backup of BharatMC V5…]
- "verify_pkbaseerror_pkbaseerror": "PKBaseError" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKBaseError.java:L8 | neighbors=[PKBaseError.java, .getFixedErrorText(), .PKBaseError(), .sendMessage()]
- "verify_pkinvaliditem": "PKInvalidItem.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInvalidItem.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Player, PKInvalidItem, e77f6ba Permanent backup of BharatMC V5…]
- "verify_pkinvaliditem_pkinvaliditem": "PKInvalidItem" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInvalidItem.java:L9 | neighbors=[PKInvalidItem.java, PKBaseError, .PKInvalidItem(), .sendMessage()]
- "verify_pkinventorydefaultnotexistserror": "PKInventoryDefaultNotExistsError.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryDefaultNotExistsError.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Player, PKInventoryDefaultNotExistsError, e77f6ba Permanent backup of BharatMC V5…]
- "verify_pkinventorydefaultnotexistserror_pkinventorydefaultnotexistserror": "PKInventoryDefaultNotExistsError" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryDefaultNotExistsError.java:L9 | neighbors=[PKInventoryDefaultNotExistsError.java, PKBaseError, .PKInventoryDefaultNotExistsError(), .sendMessage()]
- "verify_pkinventoryinvalidkiterror": "PKInventoryInvalidKitError.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryInvalidKitError.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Player, PKInventoryInvalidKitError, e77f6ba Permanent backup of BharatMC V5…]
- "verify_pkinventoryinvalidkiterror_pkinventoryinvalidkiterror": "PKInventoryInvalidKitError" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryInvalidKitError.java:L9 | neighbors=[PKInventoryInvalidKitError.java, PKBaseError, .PKInventoryInvalidKitError(), .sendMessage()]
- "verify_pkinventoryinvalidsloterror": "PKInventoryInvalidSlotError.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryInvalidSlotError.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Player, PKInventoryInvalidSlotError, e77f6ba Permanent backup of BharatMC V5…]
- "verify_pkinventoryinvalidsloterror_pkinventoryinvalidsloterror": "PKInventoryInvalidSlotError" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryInvalidSlotError.java:L9 | neighbors=[PKInventoryInvalidSlotError.java, PKBaseError, .PKInventoryInvalidSlotError(), .sendMessage()]
- "verify_pkinventorynotexistserror": "PKInventoryNotExistsError.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryNotExistsError.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Player, PKInventoryNotExistsError, e77f6ba Permanent backup of BharatMC V5…]
- "verify_pkinventorynotexistserror_pkinventorynotexistserror": "PKInventoryNotExistsError" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKInventoryNotExistsError.java:L9 | neighbors=[PKInventoryNotExistsError.java, PKBaseError, .PKInventoryNotExistsError(), .sendMessage()]
- "verify_pkkitactionerror": "PKKitActionError.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/verify/PKKitActionError.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Player, PKKitActionError, e77f6ba Permanent backup of BharatMC V5…]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-027.json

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
