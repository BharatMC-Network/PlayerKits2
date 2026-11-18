# Node Description Batch 22 of 127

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

- "tests_test_design_system_stack_teststackflagwithdesignsystem": "TestStackFlagWithDesignSystem" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_design_system_stack.py:L30 | neighbors=[test_design_system_stack.py, .run_search(), .test_design_system_with_stack_succeeds…, .test_design_system_without_stack_stays…, .test_stack_search_alone_never_warns()]
- "tests_test_relevance_evaluator_testmetricmath": "TestMetricMath" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_relevance_evaluator.py:L17 | neighbors=[test_relevance_evaluator.py, .test_ndcg_uses_graded_gain_and_handles…, .test_precision_counts_missing_ranks_as…, .test_reciprocal_rank_stops_at_k(), .test_result_grades_match_identity_subs…]
- "tests_test_skill_script_paths": "test_skill_script_paths.py" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_skill_script_paths.py:L1 | neighbors=[resolve(), shipped_invocations(), SkillScriptPathsTest, Every script invocation in the shipped …, 756b8cd docs: add comprehensive documen…]
- "tests_test_text_layout_resilience_testtextlayoutdatacontracts": "TestTextLayoutDataContracts" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_text_layout_resilience.py:L68 | neighbors=[test_text_layout_resilience.py, .setUpClass(), .test_new_tailwind_rows_are_unique_curr…, .test_new_ux_rows_are_unique_sequential…, .test_refined_rows_are_context_sensitiv…]
- "tests_test_web_stack_freshness_rows": "_rows()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_web_stack_freshness.py:L31 | neighbors=[test_web_stack_freshness.py, .test_active_rows_use_the_verified_curr…, .test_high_impact_rows_use_official_sou…, .test_stale_apis_are_not_recommended_by…, .test_web_rows_have_explicit_freshness_…]
- "titles_titleapi_titleapi": "TitleAPI" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/libs/titles/TitleAPI.java:L15 | neighbors=[TitleAPI.java, Listener, .getNMSClass(), .sendPacket(), .sendTitle()]
- "util_authdebug": "AuthDebug.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthDebug.java:L1 | neighbors=[9265454 feat(store): debounce reward re…, Logger, AuthDebug, 756b8cd docs: add comprehensive documen…, b420254 Fix 1.21.11 Auth-Limbo visual p…]
- "util_authutils_authutils_isfloodgateconnection": ".isFloodgateConnection()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthUtils.java:L169 | neighbors=[AuthUtils, .checkBedrockDetailed(), .isBedrockConnection(), .isBedrockPlayer(), .getFloodgatePlayer()]
- "util_authutils_authutils_isfloodgateid": ".isFloodgateId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthUtils.java:L137 | neighbors=[AuthUtils, .checkBedrockDetailed(), .isBedrockConnection(), .isBedrockPlayer(), .isFloodgateUuid()]
- "util_cancellabletask_cancellabletask": "CancellableTask" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/CancellableTask.java:L14 | neighbors=[CancellableTask.java, ScheduledTask, .cancelAll(), .cancelTask(), .runAsync()]
- "util_cooldowns_cooldowns": "Cooldowns" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Cooldowns.java:L7 | neighbors=[Cooldowns.java, .clear(), .isCooling(), .mark(), .remaining()]
- "util_messagemanager_messagemanager_getmessagelist": ".getMessageList()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L219 | neighbors=[MessageManager, .getNestedValue(), .getPrefixedMessage(), .getRawMessageList(), .replacePrefixPlaceholders()]
- "util_messagemanager_messagemanager_getprefixedmessage": ".getPrefixedMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L623 | neighbors=[MessageManager, .getMessage(), .getMessageList(), .getBMCPrefix(), .sendCustomMessage()]
- "util_messagemanager_messagemanager_getrawmessage": ".getRawMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L102 | neighbors=[MessageManager, .getBMCPrefix(), .getNestedValue(), .replacePrefixPlaceholders(), .sendMessage()]
- "util_messagemanager_messagemanager_sendmessagelist": ".sendMessageList()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L427 | neighbors=[MessageManager, .getMessage(), .getRawMessageList(), .replacePlaceholders(), .sendMessage()]
- "util_text": "Text.java" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Text.java:L1 | neighbors=[DecimalFormat, Text, 756b8cd docs: add comprehensive documen…, 85d4ed9 Add Data Import/Export feature, ChatColor]
- "validation_commandvalidator": "CommandValidator.java" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/validation/CommandValidator.java:L1 | neighbors=[Pattern, CommandValidator, ValidationResult, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "validation_commandvalidator_validationresult": "ValidationResult" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/validation/CommandValidator.java:L179 | neighbors=[CommandValidator.java, .getMessage(), .isValid(), .toString(), .ValidationResult()]
- "versions_nmsmanager_nmsmanager_serverversiongreaterequalthan": ".serverVersionGreaterEqualThan()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/versions/NMSManager.java:L408 | neighbors=[NMSManager, .getTagStringItem(), .NMSManager(), .removeTagItem(), .setTagStringItem()]
- "wrappedtask": "WrappedTask" | kind=code-symbol | neighbors=[BroadcastManager.java, BroadcastManager, PinataManager, BharatSync, SaveTask]
- "add_tier_permissions": "add_tier_permissions.js" | kind=code-symbol | source=add_tier_permissions.js:L1 | neighbors=[p, { PrismaClient }, run(), 13fe33d chore: update bharatmc-docs and…]
- "agents_mcp_mcp_server_context7": "context7" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[mcp.json, CONTEXT7_API_KEY, npx, @upstash/context7-mcp]
- "agents_mcp_mcp_server_github": "github" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[mcp.json, GITHUB_PERSONAL_ACCESS_TOKEN, npx, @modelcontextprotocol/server-github]
- "agents_mcp_mcp_server_memory_bank": "memory-bank" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[mcp.json, MEMORY_BANK_ROOT, npx, @alioshr/memory-bank-mcp]
- "antivpn_antivpnmanager_antivpnmanager_load": ".load()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/antivpn/AntiVpnManager.java:L56 | neighbors=[AntiVpnManager, .fetchCloudflareRangesAsync(), .getMap(), .reload()]
- "antivpn_antivpnmanager_cidrrange": "CidrRange" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/antivpn/AntiVpnManager.java:L387 | neighbors=[AntiVpnManager.java, .CidrRange(), .matches(), InetAddress]
- "api_bharatloginapi": "BharatLoginAPI.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginAPI.java:L1 | neighbors=[BharatLoginAPI, f95cf5d feat(social): shared redis conn…, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "api_bharatloginprovider": "BharatLoginProvider.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProvider.java:L1 | neighbors=[BharatLoginProvider, f95cf5d feat(social): shared redis conn…, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "api_bharatmcapi_bharatmcapi": "BharatMCAPI" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/api/BharatMCAPI.java:L11 | neighbors=[BharatMCAPI.java, .getBalance(), .giveCoins(), .takeCoins()]
- "api_socialapiclient_socialapiclient_delete": ".delete()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L425 | neighbors=[SocialApiClient, .signRequest(), .removeFriend(), .unblockPlayer()]
- "api_socialapiclient_socialapiclient_signrequest": ".signRequest()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L447 | neighbors=[SocialApiClient, .delete(), .get(), .post()]
- "api_transactionresult": "TransactionResult.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/api/TransactionResult.java:L1 | neighbors=[TransactionResult, 756b8cd docs: add comprehensive documen…, 8020bf4 feat(core): implement vanish pr…, e77f6ba Permanent backup of BharatMC V5…]
- "apiexception": "ApiException" | kind=code-symbol | neighbors=[BMCCommand.java, InsufficientBalanceException, BMCCoinApiClient.java, PlaceholderManager.java]
- "assets_graceful_server": "graceful-server.ts" | kind=code-symbol | source=.agents/skills/node/rules/assets/graceful-server.ts:L1 | neighbors=[closeServer(), createHandler(), main(), 756b8cd docs: add comprehensive documen…]
- "bharatpvp": "BharatPVP" | kind=code-symbol | neighbors=[DatabaseManager.java, DatabaseManager, PlayerConnectionListener.java, PlayerConnectionListener]
- "bounty_bmcbountyplugin_bmcbountyplugin_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L33 | neighbors=[BmcBountyPlugin, .registerCommands(), .registerListeners(), .registerPlaceholderApi()]
- "broadcast_broadcastmanager_broadcastmanager_saveeventstofile": ".saveEventsToFile()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L64 | neighbors=[BroadcastManager, .broadcastEvent(), .clearEventCache(), .syncEvent()]
- "broadcast_broadcastmanager_broadcastmanager_startautobroadcast": ".startAutoBroadcast()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L166 | neighbors=[BroadcastManager, .BroadcastManager(), .reload(), .broadcastCachedEvent()]
- "command_coinflipcommand_coinflipcommand_oncommand": ".onCommand()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/command/CoinFlipCommand.java:L32 | neighbors=[CoinFlipCommand, .handleCancel(), .handleCreate(), .parseAmount()]
- "commandjob": "CommandJob" | kind=code-symbol | neighbors=[ApiClient.java, OfflinePlayerJob, OrderInfo, RedisSyncManager.java]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-021.json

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
