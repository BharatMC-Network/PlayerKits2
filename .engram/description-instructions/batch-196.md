# Node Description Batch 197 of 206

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

- "sync_bharatsync_bharatsync_getthreadmanager": ".getThreadManager()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L436 | neighbors=[BharatSync]
- "sync_bharatsync_bharatsync_getvoteremindermanager": ".getVoteReminderManager()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L444 | neighbors=[BharatSync]
- "sync_bharatsync_bharatsync_isratelimited": ".isRateLimited()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L301 | neighbors=[BharatSync]
- "sync_bharatsync_bharatsync_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L252 | neighbors=[BharatSync]
- "sync_serveranalyticstask_serveranalyticstask_pushanalytics": ".pushAnalytics()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/sync/ServerAnalyticsTask.java:L112 | neighbors=[ServerAnalyticsTask]
- "sync_serveranalyticstask_serveranalyticstask_recordalert": ".recordAlert()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/sync/ServerAnalyticsTask.java:L33 | neighbors=[ServerAnalyticsTask]
- "sync_serveranalyticstask_serveranalyticstask_serveranalyticstask": ".ServerAnalyticsTask()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/sync/ServerAnalyticsTask.java:L25 | neighbors=[ServerAnalyticsTask]
- "sync_serveranalyticstask_serveranalyticstask_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/sync/ServerAnalyticsTask.java:L82 | neighbors=[ServerAnalyticsTask]
- "sync_serveranalyticstask_serveranalyticstask_start": ".start()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/sync/ServerAnalyticsTask.java:L68 | neighbors=[ServerAnalyticsTask]
- "sync_serveranalyticstask_serveranalyticstask_triggerimmediate": ".triggerImmediate()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/sync/ServerAnalyticsTask.java:L107 | neighbors=[ServerAnalyticsTask]
- "sync_storesyncmanager_storesyncmanager_handleauthevent": ".handleAuthEvent()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/sync/StoreSyncManager.java:L89 | neighbors=[StoreSyncManager]
- "sync_storesyncmanager_storesyncmanager_onpluginmessage": ".onPluginMessage()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/sync/StoreSyncManager.java:L64 | neighbors=[StoreSyncManager]
- "sync_storesyncmanager_storesyncmanager_start": ".start()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/sync/StoreSyncManager.java:L27 | neighbors=[StoreSyncManager]
- "sync_storesyncmanager_storesyncmanager_stop": ".stop()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/sync/StoreSyncManager.java:L56 | neighbors=[StoreSyncManager]
- "sync_storesyncmanager_storesyncmanager_storesyncmanager": ".StoreSyncManager()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/sync/StoreSyncManager.java:L23 | neighbors=[StoreSyncManager]
- "tagsmanager": "TagsManager" | kind=code-symbol | neighbors=[BharatCore]
- "tasks_inventoryupdatetaskmanager_inventoryupdatetaskmanager_execute": ".execute()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/tasks/InventoryUpdateTaskManager.java:L31 | neighbors=[InventoryUpdateTaskManager]
- "tasks_inventoryupdatetaskmanager_inventoryupdatetaskmanager_inventoryupdatetaskmanager": ".InventoryUpdateTaskManager()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/tasks/InventoryUpdateTaskManager.java:L18 | neighbors=[InventoryUpdateTaskManager]
- "tasks_inventoryupdatetaskmanager_inventoryupdatetaskmanager_start": ".start()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/tasks/InventoryUpdateTaskManager.java:L22 | neighbors=[InventoryUpdateTaskManager]
- "tasks_playerdatasavetask_playerdatasavetask_end": ".end()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/tasks/PlayerDataSaveTask.java:L15 | neighbors=[PlayerDataSaveTask]
- "tasks_playerdatasavetask_playerdatasavetask_execute": ".execute()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/tasks/PlayerDataSaveTask.java:L35 | neighbors=[PlayerDataSaveTask]
- "tasks_playerdatasavetask_playerdatasavetask_playerdatasavetask": ".PlayerDataSaveTask()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/tasks/PlayerDataSaveTask.java:L10 | neighbors=[PlayerDataSaveTask]
- "tasks_playerdatasavetask_playerdatasavetask_start": ".start()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/tasks/PlayerDataSaveTask.java:L19 | neighbors=[PlayerDataSaveTask]
- "teamlevel": "TeamLevel" | kind=code-symbol | neighbors=[ConfigManager]
- "threadpoolexecutor": "ThreadPoolExecutor" | kind=code-symbol | neighbors=[AuthUtils]
- "tierprogress": "TierProgress" | kind=code-symbol | neighbors=[KeyallManager]
- "tierstate": "TierState" | kind=code-symbol | neighbors=[TierProgress]
- "tparequest": "TpaRequest" | kind=code-symbol | neighbors=[TpaManager]
- "tracking_expirationtracker_expirationtracker_expirationtracker": ".ExpirationTracker()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/tracking/ExpirationTracker.java:L20 | neighbors=[ExpirationTracker]
- "tracking_expirationtracker_expirationtracker_validatecursor": ".validateCursor()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/tracking/ExpirationTracker.java:L73 | neighbors=[ExpirationTracker]
- "ui_duelkitselectorgui_duelkitselectorgui_open": ".open()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/DuelKitSelectorGui.java:L16 | neighbors=[DuelKitSelectorGui]
- "ui_duelroundselectorgui_duelroundselectorgui_open": ".open()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/DuelRoundSelectorGui.java:L15 | neighbors=[DuelRoundSelectorGui]
- "ui_ffasectorgui_ffasectorgui_open": ".open()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/FFASectorGui.java:L17 | neighbors=[FFASectorGui]
- "ui_kiteditorgui_kiteditorgui_open": ".open()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/KitEditorGui.java:L21 | neighbors=[KitEditorGui]
- "ui_kiteditorgui_kiteditorgui_savecustomlayout": ".saveCustomLayout()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/KitEditorGui.java:L55 | neighbors=[KitEditorGui]
- "ui_kitselectorgui_kitselectorgui_open": ".open()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/KitSelectorGui.java:L15 | neighbors=[KitSelectorGui]
- "ui_leaderboardgui_leaderboardgui_open": ".open()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/LeaderboardGui.java:L18 | neighbors=[LeaderboardGui]
- "ui_lobbyhotbarmanager_lobbyhotbarmanager_lobbyhotbarmanager": ".LobbyHotbarManager()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/LobbyHotbarManager.java:L18 | neighbors=[LobbyHotbarManager]
- "ui_lobbyhotbarmanager_lobbyhotbarmanager_onbreak": ".onBreak()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/LobbyHotbarManager.java:L300 | neighbors=[LobbyHotbarManager]
- "ui_lobbyhotbarmanager_lobbyhotbarmanager_ondrop": ".onDrop()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/LobbyHotbarManager.java:L314 | neighbors=[LobbyHotbarManager]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-196.json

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
