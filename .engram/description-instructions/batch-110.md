# Node Description Batch 111 of 206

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

- "store_storemodule_storemodule_sendhelp": ".sendHelp()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/StoreModule.java:L444 | neighbors=[StoreModule, .onCommand()]
- "store_storemodule_storemodule_storemodule": ".StoreModule()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/StoreModule.java:L33 | neighbors=[StoreModule, .reload()]
- "sync_bharatsync_bharatsync_registerserver": ".registerServer()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L281 | neighbors=[BharatSync, .onEnable()]
- "sync_bharatsync_bharatsync_reloadpluginconfig": ".reloadPluginConfig()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L317 | neighbors=[BharatSync, .startScheduledTask()]
- "table": "Table" | kind=code-symbol | neighbors=[CooldownManager.java, CooldownManager]
- "teleportmanager": "TeleportManager" | kind=code-symbol | neighbors=[BharatCore, BharatRTP]
- "thememanager": "ThemeManager" | kind=code-symbol | neighbors=[BharatCore, CC]
- "threadmanager": "ThreadManager" | kind=code-symbol | neighbors=[BharatSync.java, BharatSync]
- "timestamp": "Timestamp" | kind=code-symbol | neighbors=[Mail.java, Mail]
- "tracking_expirationtracker_expirationtracker_scandroppeditem": ".scanDroppedItem()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/tracking/ExpirationTracker.java:L113 | neighbors=[ExpirationTracker, .scanDroppedItems()]
- "tracking_expirationtracker_expirationtracker_stop": ".stop()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/tracking/ExpirationTracker.java:L42 | neighbors=[ExpirationTracker, .start()]
- "tracking_expirationtracker_expirationtracker_validatestack": ".validateStack()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/tracking/ExpirationTracker.java:L53 | neighbors=[ExpirationTracker, .scanInventory()]
- "trackingservice": "TrackingService" | kind=code-symbol | neighbors=[BmcBountyPlugin.java, BmcBountyPlugin]
- "type": "Type" | kind=code-symbol | neighbors=[TpaRequest, ItemUtils.java]
- "ui_arenaadmingui_arenaadmingui_open": ".open()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/ArenaAdminGui.java:L18 | neighbors=[ArenaAdminGui, .openArenaEditor()]
- "ui_arenaadmingui_arenaadmingui_openarenaeditor": ".openArenaEditor()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/ArenaAdminGui.java:L49 | neighbors=[ArenaAdminGui, .open()]
- "ui_leaderboardgui_leaderboardgui": "LeaderboardGui" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/LeaderboardGui.java:L16 | neighbors=[LeaderboardGui.java, .open()]
- "ui_leaderboardmanager_leaderboardmanager_clearholograms": ".clearHolograms()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/LeaderboardManager.java:L87 | neighbors=[LeaderboardManager, .refresh()]
- "ui_leaderboardmanager_leaderboardmanager_leaderboardmanager": ".LeaderboardManager()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/LeaderboardManager.java:L22 | neighbors=[LeaderboardManager, .startUpdateTask()]
- "ui_leaderboardmanager_leaderboardmanager_setlocation": ".setLocation()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/LeaderboardManager.java:L31 | neighbors=[LeaderboardManager, .refresh()]
- "ui_leaderboardmanager_leaderboardmanager_spawnline": ".spawnLine()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/LeaderboardManager.java:L76 | neighbors=[LeaderboardManager, .refresh()]
- "ui_lobbyhotbarmanager_lobbyhotbarmanager_loaddefaulthotbar": ".loadDefaultHotbar()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/LobbyHotbarManager.java:L137 | neighbors=[LobbyHotbarManager, .refreshHotbar()]
- "ui_lobbyhotbarmanager_lobbyhotbarmanager_oninteract": ".onInteract()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/LobbyHotbarManager.java:L228 | neighbors=[LobbyHotbarManager, .refreshHotbar()]
- "ui_lobbyhotbarmanager_lobbyhotbarmanager_onlobbyjoin": ".onLobbyJoin()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/LobbyHotbarManager.java:L23 | neighbors=[LobbyHotbarManager, .handleAuthenticatedJoin()]
- "ui_lobbyhotbarmanager_lobbyhotbarmanager_onplayerauthenticated": ".onPlayerAuthenticated()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/LobbyHotbarManager.java:L51 | neighbors=[LobbyHotbarManager, .handleAuthenticatedJoin()]
- "ui_lobbyhotbarmanager_lobbyhotbarmanager_parsecolor": ".parseColor()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/LobbyHotbarManager.java:L181 | neighbors=[LobbyHotbarManager, .refreshHotbar()]
- "ui_scoreboardmanager_scoreboardmanager_loadconfig": ".loadConfig()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/ScoreboardManager.java:L93 | neighbors=[ScoreboardManager, .ScoreboardManager()]
- "ui_scoreboardmanager_scoreboardmanager_parselegacy": ".parseLegacy()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/ScoreboardManager.java:L88 | neighbors=[ScoreboardManager, .updateAllTablists()]
- "ui_scoreboardmanager_scoreboardmanager_renderboard": ".renderBoard()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/ScoreboardManager.java:L172 | neighbors=[ScoreboardManager, .updateBoard()]
- "ui_scoreboardmanager_scoreboardmanager_updatetabsorting": ".updateTabSorting()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/ScoreboardManager.java:L60 | neighbors=[ScoreboardManager, .updateAllTablists()]
- "ui_settingsgui_settingsgui_createitem": ".createItem()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/SettingsGui.java:L59 | neighbors=[SettingsGui, .open()]
- "ui_settingsgui_settingsgui_open": ".open()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/SettingsGui.java:L16 | neighbors=[SettingsGui, .createItem()]
- "ui_trimeditorgui_trimeditorgui_openarmorselector": ".openArmorSelector()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/TrimEditorGui.java:L13 | neighbors=[TrimEditorGui, .openPatternSelector()]
- "ui_trimeditorgui_trimeditorgui_openmaterialselector": ".openMaterialSelector()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/TrimEditorGui.java:L61 | neighbors=[TrimEditorGui, .openPatternSelector()]
- "util_asynchelper": "AsyncHelper.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/AsyncHelper.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, AsyncHelper]
- "util_asyncsaver_asyncsaver_flushall": ".flushAll()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/AsyncSaver.java:L39 | neighbors=[AsyncSaver, .saveNow()]
- "util_asyncsaver_asyncsaver_schedulesave": ".scheduleSave()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/util/AsyncSaver.java:L31 | neighbors=[AsyncSaver, .schedule()]
- "util_authutils_authutils_getfloodgateplayer": ".getFloodgatePlayer()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthUtils.java:L149 | neighbors=[AuthUtils, .isFloodgateConnection()]
- "util_authutils_authutils_hashpassword": ".hashPassword()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthUtils.java:L76 | neighbors=[AuthUtils, .hashPasswordAsync()]
- "util_authutils_authutils_hashpasswordasync": ".hashPasswordAsync()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthUtils.java:L35 | neighbors=[AuthUtils, .hashPassword()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-110.json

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
