# Node Description Batch 97 of 206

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

- "manager_keyallmanager_keyallmanager_startcooldown": ".startCooldown()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L572 | neighbors=[KeyallManager, .checkMilestones()]
- "manager_keyallmanager_milestonetier_getannouncewhenremaining": ".getAnnounceWhenRemaining()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L739 | neighbors=[.checkMilestones(), MilestoneTier]
- "manager_keyallmanager_milestonetier_getapproachbroadcast": ".getApproachBroadcast()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L740 | neighbors=[.broadcastApproach(), MilestoneTier]
- "manager_keyallmanager_milestonetier_getapproachpitch": ".getApproachPitch()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L745 | neighbors=[.broadcastApproach(), MilestoneTier]
- "manager_keyallmanager_milestonetier_getapproachsound": ".getApproachSound()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L743 | neighbors=[.broadcastApproach(), MilestoneTier]
- "manager_keyallmanager_milestonetier_getapproachsubtitle": ".getApproachSubtitle()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L742 | neighbors=[.broadcastApproach(), MilestoneTier]
- "manager_keyallmanager_milestonetier_getapproachtitle": ".getApproachTitle()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L741 | neighbors=[.broadcastApproach(), MilestoneTier]
- "manager_keyallmanager_milestonetier_getapproachvolume": ".getApproachVolume()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L744 | neighbors=[.broadcastApproach(), MilestoneTier]
- "manager_keyallmanager_milestonetier_getbroadcasts": ".getBroadcasts()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L732 | neighbors=[.triggerKeyall(), MilestoneTier]
- "manager_keyallmanager_milestonetier_getcountdownbroadcast": ".getCountdownBroadcast()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L748 | neighbors=[.runCountdown(), MilestoneTier]
- "manager_keyallmanager_milestonetier_getcountdownpitch": ".getCountdownPitch()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L753 | neighbors=[.runCountdown(), MilestoneTier]
- "manager_keyallmanager_milestonetier_getcountdownseconds": ".getCountdownSeconds()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L747 | neighbors=[.checkMilestones(), MilestoneTier]
- "manager_keyallmanager_milestonetier_getcountdownsound": ".getCountdownSound()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L751 | neighbors=[.runCountdown(), MilestoneTier]
- "manager_keyallmanager_milestonetier_getcountdownsubtitle": ".getCountdownSubtitle()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L750 | neighbors=[.runCountdown(), MilestoneTier]
- "manager_keyallmanager_milestonetier_getcountdowntitle": ".getCountdownTitle()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L749 | neighbors=[.runCountdown(), MilestoneTier]
- "manager_keyallmanager_milestonetier_getcountdownvolume": ".getCountdownVolume()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L752 | neighbors=[.runCountdown(), MilestoneTier]
- "manager_keyallmanager_milestonetier_getnexttierannouncement": ".getNextTierAnnouncement()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L759 | neighbors=[.triggerKeyall(), MilestoneTier]
- "manager_keyallmanager_milestonetier_getperiodicmessages": ".getPeriodicMessages()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L760 | neighbors=[.startPeriodicTask(), MilestoneTier]
- "manager_keyallmanager_milestonetier_getrecoveryfailed": ".getRecoveryFailed()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L757 | neighbors=[.checkMilestones(), MilestoneTier]
- "manager_keyallmanager_milestonetier_getrecoveryrecovered": ".getRecoveryRecovered()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L758 | neighbors=[.checkMilestones(), MilestoneTier]
- "manager_keyallmanager_milestonetier_getrecoverystarted": ".getRecoveryStarted()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L756 | neighbors=[.checkMilestones(), MilestoneTier]
- "manager_keyallmanager_milestonetier_getrewards": ".getRewards()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L731 | neighbors=[.triggerKeyall(), MilestoneTier]
- "manager_keyallmanager_milestonetier_getsound": ".getSound()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L733 | neighbors=[.triggerKeyall(), MilestoneTier]
- "manager_keyallmanager_milestonetier_getstabilizestarted": ".getStabilizeStarted()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L755 | neighbors=[.checkMilestones(), MilestoneTier]
- "manager_keyallmanager_milestonetier_getsubtitle": ".getSubtitle()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L737 | neighbors=[.triggerKeyall(), MilestoneTier]
- "manager_keyallmanager_milestonetier_gettitle": ".getTitle()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L736 | neighbors=[.triggerKeyall(), MilestoneTier]
- "manager_keyallmanager_tierprogress_istimerexpired": ".isTimerExpired()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L775 | neighbors=[.checkMilestones(), TierProgress]
- "manager_keyallmanager_tierprogress_setstate": ".setState()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L769 | neighbors=[.checkMilestones(), TierProgress]
- "manager_landsintegrationmanager_landsintegrationhandler_initonenable": ".initOnEnable()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L267 | neighbors=[LandsIntegrationHandler, .registerCustomFlags()]
- "manager_landsintegrationmanager_landsintegrationhandler_registercustomflags": ".registerCustomFlags()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L276 | neighbors=[LandsIntegrationHandler, .initOnEnable()]
- "manager_landsintegrationmanager_landsintegrationmanager_canbreak": ".canBreak()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L141 | neighbors=[LandsIntegrationManager, .isLandsActive()]
- "manager_landsintegrationmanager_landsintegrationmanager_candeploystorespawner": ".canDeployStoreSpawner()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L173 | neighbors=[LandsIntegrationManager, .isLandsActive()]
- "manager_landsintegrationmanager_landsintegrationmanager_canfly": ".canFly()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L107 | neighbors=[LandsIntegrationManager, .isLandsActive()]
- "manager_landsintegrationmanager_landsintegrationmanager_caninteract": ".canInteract()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L157 | neighbors=[LandsIntegrationManager, .isLandsActive()]
- "manager_landsintegrationmanager_landsintegrationmanager_canplace": ".canPlace()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L149 | neighbors=[LandsIntegrationManager, .isLandsActive()]
- "manager_landsintegrationmanager_landsintegrationmanager_canpvp": ".canPvP()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L133 | neighbors=[LandsIntegrationManager, .isLandsActive()]
- "manager_landsintegrationmanager_landsintegrationmanager_canspawnnatural": ".canSpawnNatural()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L181 | neighbors=[LandsIntegrationManager, .isLandsActive()]
- "manager_landsintegrationmanager_landsintegrationmanager_canusestoreperk": ".canUseStorePerk()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L165 | neighbors=[LandsIntegrationManager, .isLandsActive()]
- "manager_landsintegrationmanager_landsintegrationmanager_getlandname": ".getLandName()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L189 | neighbors=[LandsIntegrationManager, .isLandsActive()]
- "manager_landsintegrationmanager_landsintegrationmanager_getlandowner": ".getLandOwner()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L197 | neighbors=[LandsIntegrationManager, .isLandsActive()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-096.json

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
