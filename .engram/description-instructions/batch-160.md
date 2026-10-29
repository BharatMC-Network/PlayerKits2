# Node Description Batch 161 of 206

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

- "listeners_teleportlistener_teleportlistener_teleportlistener": ".TeleportListener()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/TeleportListener.java:L22 | neighbors=[TeleportListener]
- "listeners_toolabilitylistener_toolabilitylistener_toolabilitylistener": ".ToolAbilityListener()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ToolAbilityListener.java:L43 | neighbors=[ToolAbilityListener]
- "listeners_voidlistener_voidlistener_voidlistener": ".VoidListener()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/VoidListener.java:L19 | neighbors=[VoidListener]
- "listeners_voteremindermanager_voteremindermanager_onplayerjoin": ".onPlayerJoin()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/listeners/VoteReminderManager.java:L20 | neighbors=[VoteReminderManager]
- "listeners_voteremindermanager_voteremindermanager_triggerreminder": ".triggerReminder()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/listeners/VoteReminderManager.java:L42 | neighbors=[VoteReminderManager]
- "listeners_voteremindermanager_voteremindermanager_voteremindermanager": ".VoteReminderManager()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/listeners/VoteReminderManager.java:L16 | neighbors=[VoteReminderManager]
- "listeners_wandlistener_wandlistener_oninteract": ".onInteract()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/listeners/WandListener.java:L17 | neighbors=[WandListener]
- "listeners_wandlistener_wandlistener_wandlistener": ".WandListener()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/listeners/WandListener.java:L13 | neighbors=[WandListener]
- "lobby_lobbylistener_lobbylistener_createitem": ".createItem()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/lobby/LobbyListener.java:L71 | neighbors=[LobbyListener]
- "lobby_lobbylistener_lobbylistener_lobbylistener": ".LobbyListener()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/lobby/LobbyListener.java:L23 | neighbors=[LobbyListener]
- "lobby_lobbylistener_lobbylistener_oninteract": ".onInteract()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/lobby/LobbyListener.java:L79 | neighbors=[LobbyListener]
- "lobbyhotbarmanager": "LobbyHotbarManager" | kind=code-symbol | neighbors=[BharatPVP]
- "login_bharatlogin_bharatlogin_bharatlogin": ".BharatLogin()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L150 | neighbors=[BharatLogin]
- "login_bharatlogin_bharatlogin_getauthpresentationmanager": ".getAuthPresentationManager()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2379 | neighbors=[BharatLogin]
- "login_bharatlogin_bharatlogin_getconnectioncontext": ".getConnectionContext()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2218 | neighbors=[BharatLogin]
- "login_bharatlogin_bharatlogin_onplayersettings": ".onPlayerSettings()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1658 | neighbors=[BharatLogin]
- "login_bharatlogin_bharatlogin_onproxyshutdown": ".onProxyShutdown()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L297 | neighbors=[BharatLogin]
- "login_bharatlogin_bharatlogin_reloadconfig": ".reloadConfig()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L400 | neighbors=[BharatLogin]
- "luckpermshook": "LuckPermsHook" | kind=code-symbol | neighbors=[BharatPVP]
- "malwarescannermanager": "MalwareScannerManager" | kind=code-symbol | neighbors=[BharatCore]
- "manager_afkmanager_afkmanager_afkmanager": ".AFKManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AFKManager.java:L22 | neighbors=[AFKManager]
- "manager_afkmanager_afkmanager_isafk": ".isAFK()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AFKManager.java:L30 | neighbors=[AFKManager]
- "manager_afkmanager_afkmanager_onquit": ".onQuit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AFKManager.java:L63 | neighbors=[AFKManager]
- "manager_afkzonemanager_afkregion_afkregion": ".AFKRegion()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AFKZoneManager.java:L249 | neighbors=[AFKRegion]
- "manager_afkzonemanager_afkzonemanager_createregion": ".createRegion()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AFKZoneManager.java:L202 | neighbors=[AFKZoneManager]
- "manager_afkzonemanager_afkzonemanager_getplayersinzones": ".getPlayersInZones()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AFKZoneManager.java:L285 | neighbors=[AFKZoneManager]
- "manager_afkzonemanager_afkzonemanager_getregions": ".getRegions()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AFKZoneManager.java:L296 | neighbors=[AFKZoneManager]
- "manager_afkzonemanager_afkzonemanager_getselection": ".getSelection()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AFKZoneManager.java:L198 | neighbors=[AFKZoneManager]
- "manager_afkzonemanager_afkzonemanager_getsessionearnings": ".getSessionEarnings()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AFKZoneManager.java:L156 | neighbors=[AFKZoneManager]
- "manager_afkzonemanager_afkzonemanager_getwand": ".getWand()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AFKZoneManager.java:L300 | neighbors=[AFKZoneManager]
- "manager_afkzonemanager_afkzonemanager_handlelogout": ".handleLogout()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AFKZoneManager.java:L237 | neighbors=[AFKZoneManager]
- "manager_afkzonemanager_afkzonemanager_handlequit": ".handleQuit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AFKZoneManager.java:L160 | neighbors=[AFKZoneManager]
- "manager_afkzonemanager_afkzonemanager_setselection": ".setSelection()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AFKZoneManager.java:L192 | neighbors=[AFKZoneManager]
- "manager_auditmanager_auditmanager_log": ".log()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AuditManager.java:L49 | neighbors=[AuditManager]
- "manager_blackmarketmanager_blackmarketmanager_getactiveauctions": ".getActiveAuctions()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/BlackMarketManager.java:L96 | neighbors=[BlackMarketManager]
- "manager_blackmarketmanager_blackmarketmanager_listnewitem": ".listNewItem()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/BlackMarketManager.java:L100 | neighbors=[BlackMarketManager]
- "manager_cachemanager_cachemanager_cacheautovanishpref": ".cacheAutoVanishPref()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CacheManager.java:L71 | neighbors=[CacheManager]
- "manager_cachemanager_cachemanager_cachemanager": ".CacheManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CacheManager.java:L26 | neighbors=[CacheManager]
- "manager_cachemanager_cachemanager_cacheplayerrank": ".cachePlayerRank()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CacheManager.java:L52 | neighbors=[CacheManager]
- "manager_cachemanager_cachemanager_cacheprofile": ".cacheProfile()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CacheManager.java:L80 | neighbors=[CacheManager]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-160.json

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
