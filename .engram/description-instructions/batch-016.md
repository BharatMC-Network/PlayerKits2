# Node Description Batch 17 of 119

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

- "model_commonconfig": "CommonConfig.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/model/CommonConfig.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, FileConfiguration, CommonConfig, PlayerKits2, e77f6ba Permanent backup of BharatMC V5…, YamlConfiguration]
- "pinata_pinataconfigmanager_pinataconfigmanager_saveconfig": ".saveConfig()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataConfigManager.java:L108 | neighbors=[PinataConfigManager, .getConfig(), .setPos1(), .setPos2(), .setRadius(), .toggleEnabled()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getvotepartystatus": ".getVotePartyStatus()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L786 | neighbors=[ComprehensivePlaceholderExpansion, .getVotePartyProgressBar(), .extractVotePartyField(), .getCacheDuration(), .triggerBackgroundVotePartyRefresh(), .onRequest()]
- "placeholders_legacyplaceholderexpansion": "LegacyPlaceholderExpansion.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/placeholders/LegacyPlaceholderExpansion.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatSync, PlaceholderExpansion, LegacyPlaceholderExpansion, e77f6ba Permanent backup of BharatMC V5…, OfflinePlayer]
- "presentation_generateauthimages": "GenerateAuthImages.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/GenerateAuthImages.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, AuthScene, GenerateAuthImages, c3dabcb fix(protocol): remove redundant…, d4183b8 Fix 1.20.2-1.21.4 LEVEL_CHUNK_W…, BufferedImage]
- "presentation_generateauthimages_generateauthimages": "GenerateAuthImages" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/GenerateAuthImages.java:L9 | neighbors=[GenerateAuthImages.java, .createAuthImage(), .drawCommandBox(), .drawCompactKeybind(), .drawInfoBadge(), .main()]
- "scheduler_bukkitschedulerimpl": "BukkitSchedulerImpl.java" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/BukkitSchedulerImpl.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Plugin, BukkitSchedulerImpl, e77f6ba Permanent backup of BharatMC V5…, bukkit, BukkitTask]
- "scheduler_foliaschedulerimpl": "FoliaSchedulerImpl.java" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/FoliaSchedulerImpl.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Plugin, ScheduledTask, FoliaSchedulerImpl, e77f6ba Permanent backup of BharatMC V5…, bukkit]
- "scripts_core_detect_domain": "detect_domain()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L628 | neighbors=[core.py, _contains_phrase(), _domain_keywords(), _normalize(), search(), Auto-detect the most relevant domain fr…]
- "scripts_core_get_bm25": "_get_bm25()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L386 | neighbors=[core.py, BM25, .fit(), _file_signature(), Fitted index with cache identity coveri…, _search_csv_detailed()]
- "scripts_core_suggest_identities": "_suggest_identities()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L504 | neighbors=[core.py, Suggest complete public identities so a…, search(), BM25, .tokenize(), _row_identities()]
- "scripts_jq_shim_present": "present()" | kind=code-symbol | source=.agents/skills/minecraft-world-generation/scripts/jq-shim.mjs:L14 | neighbors=[jq-shim.mjs, collectBlockstateModels(), collectModelTextureEntries(), collectNestedFeatureRefs(), evaluateFilter(), flattenOptionalField()]
- "scripts_openspec": "openspec.js" | kind=code-symbol | source=scripts/openspec.js:L1 | neighbors=[756b8cd docs: add comprehensive documen…, args, changesDir, fs, openspecDir, path]
- "scripts_validate_data_check_catalog_contract": "_check_catalog_contract()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/validate_data.py:L687 | neighbors=[validate_data.py, _check_catalog_summary(), _check_font_catalog(), _check_phosphor_catalog(), _load_catalog_json(), validate()]
- "tasks_playerdatasavetask_playerdatasavetask": "PlayerDataSaveTask" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/tasks/PlayerDataSaveTask.java:L6 | neighbors=[PlayerDataSaveTask.java, PlayerKits2, .end(), .execute(), .PlayerDataSaveTask(), .start()]
- "tests_test_core_data_quality": "test_core_data_quality.py" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_core_data_quality.py:L1 | neighbors=[756b8cd docs: add comprehensive documen…, read_rows(), TestAccessibilityGuidance, TestChartsTypographyAndIcons, TestCurrentReactGuidance, TestSemanticColors]
- "tests_test_core_data_quality_testchartstypographyandicons": "TestChartsTypographyAndIcons" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_core_data_quality.py:L103 | neighbors=[test_core_data_quality.py, .test_chart_risk_is_not_a_conformance_g…, .test_icon_semantics_are_explicit_and_i…, .test_mutated_accessibility_and_import_…, .test_named_fonts_match_google_import_c…, .test_natural_accessibility_queries_are…]
- "tests_test_core_testbm25corebehavior": "TestBm25CoreBehavior" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_core.py:L65 | neighbors=[test_core.py, BM25, DesignSystemGenerator, .test_bm25_cache_rebuilds_after_file_mt…, .test_empty_documents_produce_no_scores…, .test_search_uses_one_verified_rows_and…]
- "tests_test_core_testpersistence": "TestPersistence" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_core.py:L252 | neighbors=[test_core.py, BM25, DesignSystemGenerator, .test_concurrent_non_force_persist_has_…, .test_persist_then_skip_then_force(), .test_persist_writes_only_under_output_…]
- "tests_test_design_system_mode_testantipatterngating": "TestAntiPatternGating" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_design_system_mode.py:L126 | neighbors=[test_design_system_mode.py, DesignSystemGenerator, .test_dark_clause_dropped_others_kept(), .test_empty_input(), .test_light_mode_is_a_no_op(), .test_unrelated_anti_patterns_survive_d…]
- "tests_test_design_system_mode_testluminance": "TestLuminance" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_design_system_mode.py:L60 | neighbors=[test_design_system_mode.py, DesignSystemGenerator, .test_classifies_backgrounds_from_the_s…, .test_missing_background_is_not_dark(), .test_parses_six_and_three_digit_hex(), .test_returns_none_for_unparseable()]
- "tests_test_design_system_mode_testmoderesolution": "TestModeResolution" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_design_system_mode.py:L80 | neighbors=[test_design_system_mode.py, DesignSystemGenerator, .test_dark_primary_style_detected(), .test_dual_mode_style_is_not_dark_prima…, .test_either_signal_resolves_dark(), .test_query_keywords()]
- "util_asyncsaver_asyncsaver": "AsyncSaver" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/AsyncSaver.java:L17 | neighbors=[AsyncSaver.java, BharatSync, SaveTask, .AsyncSaver(), .flushAll(), .scheduleSave()]
- "util_asyncsaver_savetask": "SaveTask" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/AsyncSaver.java:L46 | neighbors=[AsyncSaver.java, FileConfiguration, .saveNow(), .SaveTask(), .schedule(), WrappedTask]
- "util_debuglogger": "DebugLogger.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatSync, BharatSyncVelocity, Logger, DebugLogger, e77f6ba Permanent backup of BharatMC V5…]
- "util_debuglogger_debuglogger_debug": ".debug()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L58 | neighbors=[DebugLogger, .coinsDebug(), .commandDebug(), .info(), .donorAnnouncementDebug(), .verificationDebug()]
- "util_messagemanager_messagemanager_getrawmessagelist": ".getRawMessageList()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L142 | neighbors=[MessageManager, .getMessageList(), .getBMCPrefix(), .getNestedValue(), .replacePrefixPlaceholders(), .sendMessageList()]
- "util_messagemanager_messagemanager_loadmessages": ".loadMessages()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L35 | neighbors=[MessageManager, .copyDefaultMessages(), .getMessage(), .MessageManager(), .reload(), .reloadMessages()]
- "util_minimessageutil_minimessageutil_getnmsclass": ".getNMSClass()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MiniMessageUtil.java:L1053 | neighbors=[MiniMessageUtil, .createActionBarPacket(), .createChatComponent(), .sendActionBarComponentPacket(), .sendActionBarPacket(), .sendComponentPacket()]
- "util_minimessageutil_minimessageutil_sendactionbarpacket": ".sendActionBarPacket()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MiniMessageUtil.java:L1020 | neighbors=[MiniMessageUtil, .sendActionBar(), .sendActionBarComponent(), .createActionBarPacket(), .createChatComponent(), .getNMSClass()]
- "util_playerutil": "PlayerUtil.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/PlayerUtil.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Player, PlayerUtil, 85d4ed9 Add Data Import/Export feature, 8fcf5af chore: cleanup scrap files, upd…, bukkit]
- "util_scheduler": "Scheduler.java" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Scheduler.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BmcBountyPlugin, Method, Scheduler, 85d4ed9 Add Data Import/Export feature, bukkit]
- "util_threadmanager_threadmanager": "ThreadManager" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/ThreadManager.java:L13 | neighbors=[ThreadManager.java, BharatSync, .runAsync(), .schedule(), .shutdown(), .ThreadManager()]
- "utils_inventoryutils": "InventoryUtils.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/InventoryUtils.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Inventory, Method, Player, InventoryUtils, e77f6ba Permanent backup of BharatMC V5…]
- "utils_jsonmessage": "JSONMessage.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/JSONMessage.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BaseComponent, Player, JSONMessage, e77f6ba Permanent backup of BharatMC V5…, ChatColor]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_handlevotifierevent": ".handleVotifierEvent()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L218 | neighbors=[BharatMCVoteVelocity, .broadcastVote(), .postVote(), .recordSeenService(), .updateVotePartyCache(), .registerNuVotifierListener()]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity_loadconfig": ".loadConfig()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L481 | neighbors=[BharatMCVoteVelocity, .copyDefaultConfigFromResources(), .loadSimpleYaml(), .parseCsvSet(), .defaultConfig(), .onProxyInitialization()]
- "velocity_votecommand": "VoteCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/VoteCommand.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, SimpleCommand, VoteCommand, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, NamedTextColor]
- "versions_nmsmanager_nmsmanager_getnbtcompound": ".getNBTCompound()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/versions/NMSManager.java:L394 | neighbors=[NMSManager, .getTagStringItem(), .removeTagItem(), .setAttributes(), .setNBT(), .setTagStringItem()]
- "api_bharatloginapi_bharatloginapi": "BharatLoginAPI" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginAPI.java:L6 | neighbors=[BharatLoginAPI.java, .get(), .isAvailable(), .setProvider(), BharatLoginProvider]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-016.json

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
