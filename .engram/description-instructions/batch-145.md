# Node Description Batch 146 of 206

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

- "head_headhook_headhook_gethead": ".getHead()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/hook/hooks/head/HeadHook.java:L7 | neighbors=[HeadHook]
- "heartbeatstate": "HeartbeatState" | kind=code-symbol | neighbors=[BharatLogin]
- "hikariconnection": "HikariConnection" | kind=code-symbol | neighbors=[MySQLConnection]
- "homeslot": "HomeSlot" | kind=code-symbol | neighbors=[HomesMenu]
- "hook_hooksmanager_hooksmanager_getpluginhook": ".getPluginHook()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/hook/HooksManager.java:L48 | neighbors=[HooksManager]
- "hook_hooksmanager_hooksmanager_hooksmanager": ".HooksManager()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/hook/HooksManager.java:L17 | neighbors=[HooksManager]
- "hook_hooksmanager_hooksmanager_ishookenabled": ".isHookEnabled()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/hook/HooksManager.java:L44 | neighbors=[HooksManager]
- "hook_pluginhook_pluginhook_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/hook/PluginHook.java:L7 | neighbors=[PluginHook]
- "hooks_bharatcorehook_bharatcorehook_giveitem": ".giveItem()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/hooks/BharatCoreHook.java:L54 | neighbors=[BharatCoreHook]
- "hooks_bmcplaceholderexpansion_bmcplaceholderexpansion_bmcplaceholderexpansion": ".BMCPlaceholderExpansion()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/BMCPlaceholderExpansion.java:L23 | neighbors=[BMCPlaceholderExpansion]
- "hooks_bmcplaceholderexpansion_bmcplaceholderexpansion_getauthor": ".getAuthor()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/BMCPlaceholderExpansion.java:L71 | neighbors=[BMCPlaceholderExpansion]
- "hooks_bmcplaceholderexpansion_bmcplaceholderexpansion_getidentifier": ".getIdentifier()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/BMCPlaceholderExpansion.java:L66 | neighbors=[BMCPlaceholderExpansion]
- "hooks_bmcplaceholderexpansion_bmcplaceholderexpansion_getversion": ".getVersion()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/BMCPlaceholderExpansion.java:L76 | neighbors=[BMCPlaceholderExpansion]
- "hooks_bmcplaceholderexpansion_bmcplaceholderexpansion_persist": ".persist()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/BMCPlaceholderExpansion.java:L81 | neighbors=[BMCPlaceholderExpansion]
- "hooks_excellentcrateshook_excellentcrateshook_givecrate": ".giveCrate()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/hooks/ExcellentCratesHook.java:L97 | neighbors=[ExcellentCratesHook]
- "hooks_luckpermssecurityhook_luckpermssecurityhook_checkgrouporpermission": ".checkGroupOrPermission()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/LuckPermsSecurityHook.java:L95 | neighbors=[LuckPermsSecurityHook]
- "hooks_luckpermssecurityhook_luckpermssecurityhook_luckpermssecurityhook": ".LuckPermsSecurityHook()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/LuckPermsSecurityHook.java:L21 | neighbors=[LuckPermsSecurityHook]
- "hooks_luckpermssecurityhook_luckpermssecurityhook_register": ".register()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/LuckPermsSecurityHook.java:L25 | neighbors=[LuckPermsSecurityHook]
- "hooks_papiexpansion_papiexpansion_canregister": ".canRegister()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIExpansion.java:L35 | neighbors=[PAPIExpansion]
- "hooks_papiexpansion_papiexpansion_getauthor": ".getAuthor()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/hooks/PAPIExpansion.java:L20 | neighbors=[PAPIExpansion]
- "hooks_papiexpansion_papiexpansion_getidentifier": ".getIdentifier()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/hooks/PAPIExpansion.java:L15 | neighbors=[PAPIExpansion]
- "hooks_papiexpansion_papiexpansion_getversion": ".getVersion()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/hooks/PAPIExpansion.java:L25 | neighbors=[PAPIExpansion]
- "hooks_papiexpansion_papiexpansion_onplaceholderrequest": ".onPlaceholderRequest()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIExpansion.java:L479 | neighbors=[PAPIExpansion]
- "hooks_papiexpansion_papiexpansion_papiexpansion": ".PAPIExpansion()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/hooks/PAPIExpansion.java:L11 | neighbors=[PAPIExpansion]
- "hooks_papiexpansion_papiexpansion_persist": ".persist()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/hooks/PAPIExpansion.java:L30 | neighbors=[PAPIExpansion]
- "hooks_papiserverexpansion_papiserverexpansion_canregister": ".canRegister()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIServerExpansion.java:L32 | neighbors=[PAPIServerExpansion]
- "hooks_papiserverexpansion_papiserverexpansion_getauthor": ".getAuthor()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIServerExpansion.java:L35 | neighbors=[PAPIServerExpansion]
- "hooks_papiserverexpansion_papiserverexpansion_getidentifier": ".getIdentifier()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIServerExpansion.java:L36 | neighbors=[PAPIServerExpansion]
- "hooks_papiserverexpansion_papiserverexpansion_getversion": ".getVersion()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIServerExpansion.java:L37 | neighbors=[PAPIServerExpansion]
- "hooks_papiserverexpansion_papiserverexpansion_papiserverexpansion": ".PAPIServerExpansion()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIServerExpansion.java:L28 | neighbors=[PAPIServerExpansion]
- "hooks_papiserverexpansion_papiserverexpansion_persist": ".persist()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIServerExpansion.java:L34 | neighbors=[PAPIServerExpansion]
- "hooks_papishardsexpansion_papishardsexpansion_getauthor": ".getAuthor()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIShardsExpansion.java:L22 | neighbors=[PAPIShardsExpansion]
- "hooks_papishardsexpansion_papishardsexpansion_getidentifier": ".getIdentifier()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIShardsExpansion.java:L17 | neighbors=[PAPIShardsExpansion]
- "hooks_papishardsexpansion_papishardsexpansion_getversion": ".getVersion()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIShardsExpansion.java:L27 | neighbors=[PAPIShardsExpansion]
- "hooks_papishardsexpansion_papishardsexpansion_onrequest": ".onRequest()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIShardsExpansion.java:L37 | neighbors=[PAPIShardsExpansion]
- "hooks_papishardsexpansion_papishardsexpansion_papishardsexpansion": ".PAPIShardsExpansion()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIShardsExpansion.java:L13 | neighbors=[PAPIShardsExpansion]
- "hooks_papishardsexpansion_papishardsexpansion_persist": ".persist()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIShardsExpansion.java:L32 | neighbors=[PAPIShardsExpansion]
- "hooks_papishortexpansion_papishortexpansion_canregister": ".canRegister()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIShortExpansion.java:L22 | neighbors=[PAPIShortExpansion]
- "hooks_papishortexpansion_papishortexpansion_getauthor": ".getAuthor()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIShortExpansion.java:L24 | neighbors=[PAPIShortExpansion]
- "hooks_papishortexpansion_papishortexpansion_getidentifier": ".getIdentifier()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/PAPIShortExpansion.java:L25 | neighbors=[PAPIShortExpansion]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-145.json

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
