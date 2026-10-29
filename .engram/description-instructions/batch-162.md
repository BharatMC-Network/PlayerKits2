# Node Description Batch 163 of 206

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

- "manager_configmanager_configmanager_getminplaytimehours": ".getMinPlaytimeHours()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/ConfigManager.java:L32 | neighbors=[ConfigManager]
- "manager_configmanager_configmanager_getshardcost": ".getShardCost()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/ConfigManager.java:L36 | neighbors=[ConfigManager]
- "manager_configmanager_configmanager_getspawnlocation": ".getSpawnLocation()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ConfigManager.java:L120 | neighbors=[ConfigManager]
- "manager_configmanager_configmanager_isblackmarketenabled": ".isBlackMarketEnabled()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/ConfigManager.java:L28 | neighbors=[ConfigManager]
- "manager_configmanager_configmanager_reloadconfig": ".reloadConfig()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/ConfigManager.java:L19 | neighbors=[ConfigManager]
- "manager_configmanager_configmanager_setspawn": ".setSpawn()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ConfigManager.java:L362 | neighbors=[ConfigManager]
- "manager_dailyrewardmanager_dailyrewardmanager_dailyrewardmanager": ".DailyRewardManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/DailyRewardManager.java:L15 | neighbors=[DailyRewardManager]
- "manager_databasemanager_databasemanager_getexecutor": ".getExecutor()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/DatabaseManager.java:L486 | neighbors=[DatabaseManager]
- "manager_databasemanager_databasemanager_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/DatabaseManager.java:L512 | neighbors=[DatabaseManager]
- "manager_economymanager_economymanager_economymanager": ".EconomyManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/EconomyManager.java:L32 | neighbors=[EconomyManager]
- "manager_economymanager_economymanager_getcurrencynameplural": ".getCurrencyNamePlural()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/EconomyManager.java:L366 | neighbors=[EconomyManager]
- "manager_economymanager_economymanager_getcurrencynamesingular": ".getCurrencyNameSingular()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/EconomyManager.java:L370 | neighbors=[EconomyManager]
- "manager_economymanager_economymanager_gettopbalances": ".getTopBalances()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/EconomyManager.java:L192 | neighbors=[EconomyManager]
- "manager_economymanager_economymanager_parse": ".parse()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/EconomyManager.java:L344 | neighbors=[EconomyManager]
- "manager_economymanager_transaction_transaction": ".Transaction()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/EconomyManager.java:L309 | neighbors=[Transaction]
- "manager_firmanager_firmanager_filefir": ".fileFir()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/FirManager.java:L92 | neighbors=[FirManager]
- "manager_firmanager_firmanager_getstationlocation": ".getStationLocation()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/FirManager.java:L82 | neighbors=[FirManager]
- "manager_firmanager_firmanager_isatstation": ".isAtStation()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/FirManager.java:L86 | neighbors=[FirManager]
- "manager_firmanager_firmanager_setstationlocation": ".setStationLocation()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/FirManager.java:L71 | neighbors=[FirManager]
- "manager_flymanager_flymanager_onfalldamage": ".onFallDamage()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L560 | neighbors=[FlyManager]
- "manager_flymanager_flymanager_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L85 | neighbors=[FlyManager]
- "manager_flymanager_landslistener_landslistener": ".LandsListener()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L613 | neighbors=[LandsListener]
- "manager_freezemanager_freezemanager_freezemanager": ".FreezeManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FreezeManager.java:L32 | neighbors=[FreezeManager]
- "manager_freezemanager_freezemanager_istempmenubypass": ".isTempMenuBypass()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FreezeManager.java:L17 | neighbors=[FreezeManager]
- "manager_freezemanager_freezemanager_removeplayer": ".removePlayer()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FreezeManager.java:L127 | neighbors=[FreezeManager]
- "manager_glowmanager_glowmanager_isworldenabled": ".isWorldEnabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GlowManager.java:L193 | neighbors=[GlowManager]
- "manager_godmanager_godmanager_addtime": ".addTime()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GodManager.java:L112 | neighbors=[GodManager]
- "manager_godmanager_godmanager_clearhittime": ".clearHitTime()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GodManager.java:L139 | neighbors=[GodManager]
- "manager_godmanager_godmanager_getlasthittime": ".getLastHitTime()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GodManager.java:L131 | neighbors=[GodManager]
- "manager_godmanager_godmanager_handlequit": ".handleQuit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GodManager.java:L143 | neighbors=[GodManager]
- "manager_godmanager_godmanager_recordhittime": ".recordHitTime()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GodManager.java:L135 | neighbors=[GodManager]
- "manager_godmanager_godmanager_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GodManager.java:L27 | neighbors=[GodManager]
- "manager_guimanager_guimanager_getnewordersession": ".getNewOrderSession()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/GUIManager.java:L49 | neighbors=[GUIManager]
- "manager_guimanager_guimanager_guimanager": ".GUIManager()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/GUIManager.java:L18 | neighbors=[GUIManager]
- "manager_guimanager_guimanager_openconfirmcancel": ".openConfirmCancel()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/GUIManager.java:L44 | neighbors=[GUIManager]
- "manager_guimanager_guimanager_openconfirmdeliver": ".openConfirmDeliver()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/GUIManager.java:L39 | neighbors=[GUIManager]
- "manager_guimanager_guimanager_openmyorders": ".openMyOrders()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/GUIManager.java:L27 | neighbors=[GUIManager]
- "manager_guimanager_guimanager_openneworder": ".openNewOrder()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/GUIManager.java:L32 | neighbors=[GUIManager]
- "manager_guimanager_guimanager_openorders": ".openOrders()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/GUIManager.java:L22 | neighbors=[GUIManager]
- "manager_guimanager_guimanager_removenewordermenu": ".removeNewOrderMenu()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/GUIManager.java:L53 | neighbors=[GUIManager]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-162.json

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
