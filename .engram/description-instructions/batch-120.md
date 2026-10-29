# Node Description Batch 121 of 206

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

- "bharatcore_bharatcore_bharatcore_setchatlocked": ".setChatLocked()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/BharatCore.java:L512 | neighbors=[BharatCore]
- "bharatcorehook": "BharatCoreHook" | kind=code-symbol | neighbors=[BharatSync]
- "bharathub_build": "build.gradle" | kind=code-symbol | source=Plugins/BharatHub/build.gradle:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…]
- "bharathub_deluxehubplugin_deluxehubplugin_getactionmanager": ".getActionManager()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/DeluxeHubPlugin.java:L294 | neighbors=[DeluxeHubPlugin]
- "bharathub_deluxehubplugin_deluxehubplugin_getcooldownmanager": ".getCooldownManager()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/DeluxeHubPlugin.java:L278 | neighbors=[DeluxeHubPlugin]
- "bharathub_deluxehubplugin_deluxehubplugin_getcurrentversion": ".getCurrentVersion()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/DeluxeHubPlugin.java:L290 | neighbors=[DeluxeHubPlugin]
- "bharathub_deluxehubplugin_deluxehubplugin_gethookmanager": ".getHookManager()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/DeluxeHubPlugin.java:L262 | neighbors=[DeluxeHubPlugin]
- "bharathub_deluxehubplugin_deluxehubplugin_getinventorymanager": ".getInventoryManager()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/DeluxeHubPlugin.java:L282 | neighbors=[DeluxeHubPlugin]
- "bharathub_deluxehubplugin_deluxehubplugin_getmodulemanager": ".getModuleManager()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/DeluxeHubPlugin.java:L266 | neighbors=[DeluxeHubPlugin]
- "bharathub_deluxehubplugin_deluxehubplugin_getpapercommandmanager": ".getPaperCommandManager()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/DeluxeHubPlugin.java:L274 | neighbors=[DeluxeHubPlugin]
- "bharathub_deluxehubplugin_deluxehubplugin_gettickmanager": ".getTickManager()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/DeluxeHubPlugin.java:L258 | neighbors=[DeluxeHubPlugin]
- "bharathub_permissions_getpermission": "getPermission()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/Permissions.java:L43 | neighbors=[Permissions.java]
- "bharathub_permissions_permissions": "Permissions()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/Permissions.java:L39 | neighbors=[Permissions.java]
- "bharathub_settings": "settings.gradle" | kind=code-symbol | source=Plugins/BharatHub/settings.gradle:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…]
- "bharatkeyall_bharatkeyall_bharatkeyall_getinstance": ".getInstance()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/BharatKeyall.java:L46 | neighbors=[BharatKeyall]
- "bharatkeyall_bharatkeyall_bharatkeyall_getkeyallmanager": ".getKeyallManager()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/BharatKeyall.java:L50 | neighbors=[BharatKeyall]
- "bharatkeyall_bharatkeyall_bharatkeyall_isbharatcoreenabled": ".isBharatCoreEnabled()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/BharatKeyall.java:L54 | neighbors=[BharatKeyall]
- "bharatkeyall_bharatkeyall_bharatkeyall_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/BharatKeyall.java:L41 | neighbors=[BharatKeyall]
- "bharatkeyall_bharatkeyall_bharatkeyall_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/BharatKeyall.java:L16 | neighbors=[BharatKeyall]
- "bharatmcsocial_encode_encoded": "encoded" | kind=code-symbol | source=Plugins/BharatMCSocial/encode.js:L14 | neighbors=[encode.js]
- "bharatpolice_bharatpolice_bharatpolice_getblackmarketmanager": ".getBlackMarketManager()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/BharatPolice.java:L80 | neighbors=[BharatPolice]
- "bharatpolice_bharatpolice_bharatpolice_getconfigmanager": ".getConfigManager()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/BharatPolice.java:L64 | neighbors=[BharatPolice]
- "bharatpolice_bharatpolice_bharatpolice_getfirmanager": ".getFirManager()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/BharatPolice.java:L72 | neighbors=[BharatPolice]
- "bharatpolice_bharatpolice_bharatpolice_getinstance": ".getInstance()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/BharatPolice.java:L60 | neighbors=[BharatPolice]
- "bharatpolice_bharatpolice_bharatpolice_getpolicemanager": ".getPoliceManager()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/BharatPolice.java:L68 | neighbors=[BharatPolice]
- "bharatpolice_bharatpolice_bharatpolice_getwarrantmanager": ".getWarrantManager()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/BharatPolice.java:L76 | neighbors=[BharatPolice]
- "bharatpolice_bharatpolice_bharatpolice_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/BharatPolice.java:L55 | neighbors=[BharatPolice]
- "bharatpolice_bharatpolice_bharatpolice_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/BharatPolice.java:L27 | neighbors=[BharatPolice]
- "bharatrtp_bharatrtp_bharatrtp_getcachemanager": ".getCacheManager()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/BharatRTP.java:L129 | neighbors=[BharatRTP]
- "bharatrtp_bharatrtp_bharatrtp_getconfigmanager": ".getConfigManager()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/BharatRTP.java:L125 | neighbors=[BharatRTP]
- "bharatrtp_bharatrtp_bharatrtp_getcooldownmanager": ".getCooldownManager()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/BharatRTP.java:L133 | neighbors=[BharatRTP]
- "bharatrtp_bharatrtp_bharatrtp_getguimanager": ".getGuiManager()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/BharatRTP.java:L132 | neighbors=[BharatRTP]
- "bharatrtp_bharatrtp_bharatrtp_getmatchmakingmanager": ".getMatchmakingManager()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/BharatRTP.java:L130 | neighbors=[BharatRTP]
- "bharatrtp_bharatrtp_bharatrtp_getmessageutil": ".getMessageUtil()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/BharatRTP.java:L128 | neighbors=[BharatRTP]
- "bharatrtp_bharatrtp_bharatrtp_getmovementtracker": ".getMovementTracker()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/BharatRTP.java:L135 | neighbors=[BharatRTP]
- "bharatrtp_bharatrtp_bharatrtp_getteleportmanager": ".getTeleportManager()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/BharatRTP.java:L136 | neighbors=[BharatRTP]
- "bharatrtp_bharatrtp_bharatrtp_getvisualmanager": ".getVisualManager()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/BharatRTP.java:L126 | neighbors=[BharatRTP]
- "bharatrtp_bharatrtp_bharatrtp_getwandmanager": ".getWandManager()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/BharatRTP.java:L134 | neighbors=[BharatRTP]
- "bharatrtp_bharatrtp_bharatrtp_getzonemanager": ".getZoneManager()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/BharatRTP.java:L127 | neighbors=[BharatRTP]
- "bharatrtp_bharatrtp_bharatrtp_getzoneportalmanager": ".getZonePortalManager()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/BharatRTP.java:L131 | neighbors=[BharatRTP]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-120.json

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
