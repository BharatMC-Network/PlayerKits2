# Node Description Batch 105 of 118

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

- "sync_bharatsync_bharatsync_getinstance": ".getInstance()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L349 | neighbors=[BharatSync]
- "sync_bharatsync_bharatsync_getjobmanager": ".getJobManager()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L363 | neighbors=[BharatSync]
- "sync_bharatsync_bharatsync_getkitintegrationmanager": ".getKitIntegrationManager()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L421 | neighbors=[BharatSync]
- "sync_bharatsync_bharatsync_getkitsyncmanager": ".getKitSyncManager()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L428 | neighbors=[BharatSync]
- "sync_bharatsync_bharatsync_getmessagemanager": ".getMessageManager()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L379 | neighbors=[BharatSync]
- "sync_bharatsync_bharatsync_getmessagesender": ".getMessageSender()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L372 | neighbors=[BharatSync]
- "sync_bharatsync_bharatsync_getpinatamanager": ".getPinataManager()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L460 | neighbors=[BharatSync]
- "sync_bharatsync_bharatsync_getplayerkitshook": ".getPlayerKitsHook()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L448 | neighbors=[BharatSync]
- "sync_bharatsync_bharatsync_getredissyncmanager": ".getRedisSyncManager()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L440 | neighbors=[BharatSync]
- "sync_bharatsync_bharatsync_getstarttime": ".getStartTime()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L386 | neighbors=[BharatSync]
- "sync_bharatsync_bharatsync_getthreadmanager": ".getThreadManager()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L436 | neighbors=[BharatSync]
- "sync_bharatsync_bharatsync_getvoteremindermanager": ".getVoteReminderManager()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L444 | neighbors=[BharatSync]
- "sync_bharatsync_bharatsync_isratelimited": ".isRateLimited()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L301 | neighbors=[BharatSync]
- "sync_bharatsync_bharatsync_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L252 | neighbors=[BharatSync]
- "sync_serveranalyticstask_serveranalyticstask_pushanalytics": ".pushAnalytics()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/sync/ServerAnalyticsTask.java:L112 | neighbors=[ServerAnalyticsTask]
- "sync_serveranalyticstask_serveranalyticstask_recordalert": ".recordAlert()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/sync/ServerAnalyticsTask.java:L33 | neighbors=[ServerAnalyticsTask]
- "sync_serveranalyticstask_serveranalyticstask_serveranalyticstask": ".ServerAnalyticsTask()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/sync/ServerAnalyticsTask.java:L25 | neighbors=[ServerAnalyticsTask]
- "sync_serveranalyticstask_serveranalyticstask_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/sync/ServerAnalyticsTask.java:L82 | neighbors=[ServerAnalyticsTask]
- "sync_serveranalyticstask_serveranalyticstask_start": ".start()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/sync/ServerAnalyticsTask.java:L68 | neighbors=[ServerAnalyticsTask]
- "sync_serveranalyticstask_serveranalyticstask_triggerimmediate": ".triggerImmediate()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/sync/ServerAnalyticsTask.java:L107 | neighbors=[ServerAnalyticsTask]
- "sync_storesyncmanager_storesyncmanager_handleauthevent": ".handleAuthEvent()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/sync/StoreSyncManager.java:L89 | neighbors=[StoreSyncManager]
- "sync_storesyncmanager_storesyncmanager_onpluginmessage": ".onPluginMessage()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/sync/StoreSyncManager.java:L64 | neighbors=[StoreSyncManager]
- "sync_storesyncmanager_storesyncmanager_start": ".start()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/sync/StoreSyncManager.java:L27 | neighbors=[StoreSyncManager]
- "sync_storesyncmanager_storesyncmanager_stop": ".stop()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/sync/StoreSyncManager.java:L56 | neighbors=[StoreSyncManager]
- "sync_storesyncmanager_storesyncmanager_storesyncmanager": ".StoreSyncManager()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/sync/StoreSyncManager.java:L23 | neighbors=[StoreSyncManager]
- "tabsocial": "TabSocial.tsx" | kind=code-symbol | source=TabSocial.tsx:L1 | neighbors=[93f0350 feat(achievements): move achiev…]
- "tasks_inventoryupdatetaskmanager_inventoryupdatetaskmanager_execute": ".execute()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/tasks/InventoryUpdateTaskManager.java:L31 | neighbors=[InventoryUpdateTaskManager]
- "tasks_inventoryupdatetaskmanager_inventoryupdatetaskmanager_inventoryupdatetaskmanager": ".InventoryUpdateTaskManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/tasks/InventoryUpdateTaskManager.java:L18 | neighbors=[InventoryUpdateTaskManager]
- "tasks_inventoryupdatetaskmanager_inventoryupdatetaskmanager_start": ".start()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/tasks/InventoryUpdateTaskManager.java:L22 | neighbors=[InventoryUpdateTaskManager]
- "tasks_playerdatasavetask_playerdatasavetask_end": ".end()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/tasks/PlayerDataSaveTask.java:L15 | neighbors=[PlayerDataSaveTask]
- "tasks_playerdatasavetask_playerdatasavetask_execute": ".execute()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/tasks/PlayerDataSaveTask.java:L35 | neighbors=[PlayerDataSaveTask]
- "tasks_playerdatasavetask_playerdatasavetask_playerdatasavetask": ".PlayerDataSaveTask()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/tasks/PlayerDataSaveTask.java:L10 | neighbors=[PlayerDataSaveTask]
- "tasks_playerdatasavetask_playerdatasavetask_start": ".start()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/tasks/PlayerDataSaveTask.java:L19 | neighbors=[PlayerDataSaveTask]
- "tests_test_catalog_summary_line_endings_catalogsummarylineendingstest_test_committed_snapshot_matches_normalized_sources": ".test_committed_snapshot_matches_normalized_sources()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_catalog_summary_line_endings.py:L51 | neighbors=[CatalogSummaryLineEndingsTest]
- "tests_test_catalog_summary_line_endings_rationale_63": "Simulate a Windows checkout: the recorded hashes must still validate." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_catalog_summary_line_endings.py:L63 | neighbors=[.test_crlf_checkout_produces_the_commit…]
- "tests_test_core_data_quality_testchartstypographyandicons_test_natural_accessibility_queries_are_retrievable": ".test_natural_accessibility_queries_are_retrievable()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_core_data_quality.py:L168 | neighbors=[TestChartsTypographyAndIcons]
- "tests_test_core_testbm25corebehavior_test_bm25_cache_rebuilds_after_file_mtime_changes": ".test_bm25_cache_rebuilds_after_file_mtime_changes()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_core.py:L72 | neighbors=[TestBm25CoreBehavior]
- "tests_test_core_testbm25corebehavior_test_empty_documents_produce_no_scores_or_vocab": ".test_empty_documents_produce_no_scores_or_vocab()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_core.py:L66 | neighbors=[TestBm25CoreBehavior]
- "tests_test_core_testbm25corebehavior_test_search_uses_one_verified_rows_and_index_snapshot": ".test_search_uses_one_verified_rows_and_index_snapshot()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_core.py:L87 | neighbors=[TestBm25CoreBehavior]
- "tests_test_core_testdiagnosticscontracts_test_diagnostics_opt_in_is_additive_for_domain_search": ".test_diagnostics_opt_in_is_additive_for_domain_search()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/tests/test_core.py:L327 | neighbors=[TestDiagnosticsContracts]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-104.json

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
