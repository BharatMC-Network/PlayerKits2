# Node Description Batch 96 of 206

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

- "manager_economymanager_economymanager_getplayername": ".getPlayerName()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/EconomyManager.java:L212 | neighbors=[EconomyManager, .getHistory()]
- "manager_economymanager_economymanager_has": ".has()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/EconomyManager.java:L104 | neighbors=[EconomyManager, .getBalance()]
- "manager_economymanager_economymanager_updatebalancedirectly": ".updateBalanceDirectly()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/EconomyManager.java:L293 | neighbors=[EconomyManager, .reverseLastTransactions()]
- "manager_economymanager_transaction": "Transaction" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/EconomyManager.java:L304 | neighbors=[EconomyManager.java, .Transaction()]
- "manager_firmanager_firmanager_inittable": ".initTable()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/FirManager.java:L28 | neighbors=[FirManager, .FirManager()]
- "manager_firmanager_firmanager_loadstationlocation": ".loadStationLocation()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/FirManager.java:L57 | neighbors=[FirManager, .FirManager()]
- "manager_flymanager_flymanager_oncombat": ".onCombat()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L570 | neighbors=[FlyManager, .tagCombat()]
- "manager_flymanager_flymanager_onjoin": ".onJoin()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L535 | neighbors=[FlyManager, .checkFly()]
- "manager_flymanager_flymanager_onquit": ".onQuit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L548 | neighbors=[FlyManager, .cancelCountdown()]
- "manager_flymanager_flymanager_onteleport": ".onTeleport()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L503 | neighbors=[FlyManager, .checkFly()]
- "manager_flymanager_flymanager_onworldchange": ".onWorldChange()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L511 | neighbors=[FlyManager, .checkFly()]
- "manager_flymanager_flymanager_resetall": ".resetAll()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L392 | neighbors=[FlyManager, .performDailyReset()]
- "manager_flymanager_flymanager_startgraceperiod": ".startGracePeriod()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L400 | neighbors=[FlyManager, .checkFly()]
- "manager_flymanager_landslistener_onentry": ".onEntry()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L617 | neighbors=[LandsListener, .checkFly()]
- "manager_flymanager_landslistener_onleave": ".onLeave()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L623 | neighbors=[LandsListener, .checkFly()]
- "manager_freezemanager_freezemanager_granttempmenubypass": ".grantTempMenuBypass()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FreezeManager.java:L21 | neighbors=[FreezeManager, .isScreenShareFrozen()]
- "manager_freezemanager_freezemanager_isfrozen": ".isFrozen()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FreezeManager.java:L36 | neighbors=[FreezeManager, .toggleFreeze()]
- "manager_freezemanager_freezemanager_isscreensharefrozen": ".isScreenShareFrozen()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FreezeManager.java:L40 | neighbors=[FreezeManager, .grantTempMenuBypass()]
- "manager_freezemanager_freezemanager_sendfreezealert": ".sendFreezeAlert()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FreezeManager.java:L132 | neighbors=[FreezeManager, .setFrozen()]
- "manager_freezemanager_freezemanager_teleporttosafeground": ".teleportToSafeGround()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FreezeManager.java:L72 | neighbors=[FreezeManager, .setFrozen()]
- "manager_glowmanager_glowmanager_applyglow": ".applyGlow()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GlowManager.java:L191 | neighbors=[GlowManager, .enableGlow()]
- "manager_glowmanager_glowmanager_handlequit": ".handleQuit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GlowManager.java:L186 | neighbors=[GlowManager, .removeMirrorTeam()]
- "manager_glowmanager_glowmanager_setupcolorvalues": ".setupColorValues()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GlowManager.java:L62 | neighbors=[GlowManager, .GlowManager()]
- "manager_glowmanager_glowmanager_stopglow": ".stopGlow()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GlowManager.java:L192 | neighbors=[GlowManager, .disableGlow()]
- "manager_godmanager_godmanager_enablegodmode": ".enableGodMode()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GodManager.java:L79 | neighbors=[GodManager, .toggleGodMode()]
- "manager_godmanager_godmanager_formattime": ".formatTime()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GodManager.java:L119 | neighbors=[GodManager, .startTimer()]
- "manager_godmanager_godmanager_godmanager": ".GodManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GodManager.java:L22 | neighbors=[GodManager, .startTimer()]
- "manager_godmanager_godmanager_isgod": ".isGod()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GodManager.java:L75 | neighbors=[GodManager, .toggleGodMode()]
- "manager_homesmanager_homesmanager_gethomes": ".getHomes()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/HomesManager.java:L176 | neighbors=[HomesManager, .getHomesCount()]
- "manager_homesmanager_homesmanager_gethomescount": ".getHomesCount()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/HomesManager.java:L223 | neighbors=[HomesManager, .getHomes()]
- "manager_jailmanager_jailedplayer": "JailedPlayer" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/JailManager.java:L444 | neighbors=[JailManager.java, .JailedPlayer()]
- "manager_jailmanager_jailmanager_getjail": ".getJail()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/JailManager.java:L173 | neighbors=[JailManager, .jailPlayer()]
- "manager_jailmanager_jailmanager_getjailcount": ".getJailCount()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/JailManager.java:L290 | neighbors=[JailManager, .incrementJailCount()]
- "manager_jailmanager_jailmanager_loadjailedplayers": ".loadJailedPlayers()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/JailManager.java:L65 | neighbors=[JailManager, .JailManager()]
- "manager_jailmanager_jailmanager_loadjails": ".loadJails()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/JailManager.java:L38 | neighbors=[JailManager, .JailManager()]
- "manager_jailmanager_jailmanager_reducetime": ".reduceTime()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/JailManager.java:L378 | neighbors=[JailManager, .unjailPlayer()]
- "manager_jailmanager_jailmanager_restoreinventory": ".restoreInventory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/JailManager.java:L404 | neighbors=[JailManager, .unjailPlayer()]
- "manager_jailmanager_jailmanager_savejailedplayer": ".saveJailedPlayer()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/JailManager.java:L246 | neighbors=[JailManager, .jailPlayer()]
- "manager_jailmanager_jailmanager_sendactionbar": ".sendActionbar()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/JailManager.java:L367 | neighbors=[JailManager, .startJailTicker()]
- "manager_jailmanager_jailmanager_tobase64": ".toBase64()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/JailManager.java:L389 | neighbors=[JailManager, .jailPlayer()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-095.json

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
