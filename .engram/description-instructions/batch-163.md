# Node Description Batch 164 of 206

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

- "manager_homesmanager_homesmanager_deletehome": ".deleteHome()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/HomesManager.java:L117 | neighbors=[HomesManager]
- "manager_homesmanager_homesmanager_gethome": ".getHome()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/HomesManager.java:L171 | neighbors=[HomesManager]
- "manager_homesmanager_homesmanager_getmaxhomes": ".getMaxHomes()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/HomesManager.java:L187 | neighbors=[HomesManager]
- "manager_homesmanager_homesmanager_homesmanager": ".HomesManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/HomesManager.java:L43 | neighbors=[HomesManager]
- "manager_homesmanager_homesmanager_loadplayerhomes": ".loadPlayerHomes()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/HomesManager.java:L51 | neighbors=[HomesManager]
- "manager_homesmanager_homesmanager_loadpublichomes": ".loadPublicHomes()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/HomesManager.java:L148 | neighbors=[HomesManager]
- "manager_homesmanager_homesmanager_sethome": ".setHome()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/HomesManager.java:L81 | neighbors=[HomesManager]
- "manager_homesmanager_homesmanager_sethomepublic": ".setHomePublic()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/HomesManager.java:L134 | neighbors=[HomesManager]
- "manager_homesmanager_homesmanager_teleportwithdelay": ".teleportWithDelay()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/HomesManager.java:L182 | neighbors=[HomesManager]
- "manager_homesmanager_homesmanager_unloadplayerhomes": ".unloadPlayerHomes()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/HomesManager.java:L77 | neighbors=[HomesManager]
- "manager_homesmanager_publichome_publichome": ".PublicHome()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/HomesManager.java:L35 | neighbors=[PublicHome]
- "manager_jailmanager_jail_contains": ".contains()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/JailManager.java:L436 | neighbors=[Jail]
- "manager_jailmanager_jail_jail": ".Jail()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/JailManager.java:L425 | neighbors=[Jail]
- "manager_jailmanager_jailedplayer_jailedplayer": ".JailedPlayer()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/JailManager.java:L455 | neighbors=[JailedPlayer]
- "manager_jailmanager_jailmanager_createjail": ".createJail()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/JailManager.java:L98 | neighbors=[JailManager]
- "manager_jailmanager_jailmanager_getjailedplayer": ".getJailedPlayer()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/JailManager.java:L181 | neighbors=[JailManager]
- "manager_jailmanager_jailmanager_getjailedplayers": ".getJailedPlayers()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/JailManager.java:L189 | neighbors=[JailManager]
- "manager_jailmanager_jailmanager_getjails": ".getJails()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/JailManager.java:L185 | neighbors=[JailManager]
- "manager_jailmanager_jailmanager_getlastjailedat": ".getLastJailedAt()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/JailManager.java:L307 | neighbors=[JailManager]
- "manager_jailmanager_jailmanager_isjailed": ".isJailed()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/JailManager.java:L177 | neighbors=[JailManager]
- "manager_jailmanager_jailmanager_setjailspawn": ".setJailSpawn()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/JailManager.java:L150 | neighbors=[JailManager]
- "manager_jailmanager_jailmanager_setwandpos1": ".setWandPos1()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/JailManager.java:L88 | neighbors=[JailManager]
- "manager_jailmanager_jailmanager_setwandpos2": ".setWandPos2()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/JailManager.java:L93 | neighbors=[JailManager]
- "manager_keyallmanager_keyallmanager_getcooldownmillis": ".getCooldownMillis()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L610 | neighbors=[KeyallManager]
- "manager_keyallmanager_keyallmanager_getcurrentmode": ".getCurrentMode()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L587 | neighbors=[KeyallManager]
- "manager_keyallmanager_keyallmanager_gethighestcooldownmillis": ".getHighestCooldownMillis()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L600 | neighbors=[KeyallManager]
- "manager_keyallmanager_keyallmanager_gethighesttarget": ".getHighestTarget()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L635 | neighbors=[KeyallManager]
- "manager_keyallmanager_keyallmanager_getnexttimedkeyalltime": ".getNextTimedKeyallTime()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L591 | neighbors=[KeyallManager]
- "manager_keyallmanager_keyallmanager_getpitch": ".getPitch()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L334 | neighbors=[KeyallManager]
- "manager_keyallmanager_keyallmanager_gettierbytarget": ".getTierByTarget()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L645 | neighbors=[KeyallManager]
- "manager_keyallmanager_keyallmanager_getvolume": ".getVolume()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L326 | neighbors=[KeyallManager]
- "manager_keyallmanager_keyallmanager_istiercountingdown": ".isTierCountingDown()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L595 | neighbors=[KeyallManager]
- "manager_keyallmanager_milestonetier_getpitch": ".getPitch()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L735 | neighbors=[MilestoneTier]
- "manager_keyallmanager_milestonetier_getvolume": ".getVolume()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L734 | neighbors=[MilestoneTier]
- "manager_keyallmanager_milestonetier_milestonetier": ".MilestoneTier()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L696 | neighbors=[MilestoneTier]
- "manager_landshelper_landshelper_canfly": ".canFly()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsHelper.java:L15 | neighbors=[LandsHelper]
- "manager_landshelper_landshelper_landshelper": ".LandsHelper()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsHelper.java:L12 | neighbors=[LandsHelper]
- "manager_landsintegrationmanager_landseventlistener_landseventlistener": ".LandsEventListener()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L221 | neighbors=[LandsEventListener]
- "manager_landsintegrationmanager_landseventlistener_onareaenter": ".onAreaEnter()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L225 | neighbors=[LandsEventListener]
- "manager_landsintegrationmanager_landseventlistener_onarealeave": ".onAreaLeave()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L233 | neighbors=[LandsEventListener]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-163.json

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
