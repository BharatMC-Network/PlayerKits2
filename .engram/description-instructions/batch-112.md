# Node Description Batch 113 of 126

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

- "sync_bharatsync_bharatsync_getconfigmanager": ".getConfigManager()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L353 | neighbors=[BharatSync]
- "sync_bharatsync_bharatsync_getdebuglogger": ".getDebugLogger()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L400 | neighbors=[BharatSync]
- "sync_bharatsync_bharatsync_getdonationmanager": ".getDonationManager()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L407 | neighbors=[BharatSync]
- "sync_bharatsync_bharatsync_getexcellentcrateshook": ".getExcellentCratesHook()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L452 | neighbors=[BharatSync]
- "sync_bharatsync_bharatsync_getfolialib": ".getFoliaLib()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L357 | neighbors=[BharatSync]
- "sync_bharatsync_bharatsync_gethttpclient": ".getHttpClient()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L456 | neighbors=[BharatSync]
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

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-112.json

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
