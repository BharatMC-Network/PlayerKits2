# Node Description Batch 63 of 206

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

- "manager_combatmanager_combatmanager_starttask": ".startTask()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CombatManager.java:L98 | neighbors=[CombatManager, .CombatManager(), .clearFakeBlocks()]
- "manager_configmanager_configmanager_saveblockedwords": ".saveBlockedWords()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ConfigManager.java:L469 | neighbors=[ConfigManager, .addBlockedWord(), .removeBlockedWord()]
- "manager_configmanager_configmanager_savewhitelistedwords": ".saveWhitelistedWords()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ConfigManager.java:L486 | neighbors=[ConfigManager, .addWhitelistedWord(), .removeWhitelistedWord()]
- "manager_customcommandmanager_customcommandmanager_load": ".load()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CustomCommandManager.java:L30 | neighbors=[CustomCommandManager, .CustomCommandManager(), .registerAll()]
- "manager_dailyrewardmanager_dailyrewardmanager_gettodaystring": ".getTodayString()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/DailyRewardManager.java:L19 | neighbors=[DailyRewardManager, .canClaim(), .checkAndGiveReward()]
- "manager_databasemanager_databasemanager_databasemanager": ".DatabaseManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/DatabaseManager.java:L24 | neighbors=[DatabaseManager, .initializeStorage(), .preLoadClasses()]
- "manager_databasemanager_databasemanager_setupsql": ".setupSql()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/DatabaseManager.java:L76 | neighbors=[DatabaseManager, .getConnection(), .initializeStorage()]
- "manager_economymanager_economymanager_format": ".format()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/EconomyManager.java:L319 | neighbors=[EconomyManager, .formatNumber(), .getHistory()]
- "manager_economymanager_economymanager_getbalanceasync": ".getBalanceAsync()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/EconomyManager.java:L46 | neighbors=[EconomyManager, .getBalance(), .getBalanceFromDb()]
- "manager_economymanager_economymanager_getbalancefromdb": ".getBalanceFromDb()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/EconomyManager.java:L108 | neighbors=[EconomyManager, .getBalance(), .getBalanceAsync()]
- "manager_economymanager_economymanager_gethistory": ".getHistory()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/EconomyManager.java:L158 | neighbors=[EconomyManager, .format(), .getPlayerName()]
- "manager_economymanager_economymanager_updatebalanceindb": ".updateBalanceInDb()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/EconomyManager.java:L121 | neighbors=[EconomyManager, .deposit(), .withdraw()]
- "manager_firmanager_firmanager_firmanager": ".FirManager()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/FirManager.java:L22 | neighbors=[FirManager, .initTable(), .loadStationLocation()]
- "manager_flymanager_flymanager_actionbar": ".actionBar()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L593 | neighbors=[FlyManager, .cancelCountdown(), .startTasks()]
- "manager_flymanager_flymanager_enablefly": ".enableFly()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L438 | neighbors=[FlyManager, .checkFly(), .toggleFly()]
- "manager_flymanager_flymanager_flymanager": ".FlyManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L71 | neighbors=[FlyManager, .scheduleDailyReset(), .startTasks()]
- "manager_flymanager_flymanager_formattime": ".formatTime()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L598 | neighbors=[FlyManager, .buildFlyActionBar(), .startTasks()]
- "manager_flymanager_flymanager_onmove": ".onMove()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L516 | neighbors=[FlyManager, .canFlyAt(), .checkFly()]
- "manager_flymanager_flymanager_scheduledailyreset": ".scheduleDailyReset()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L266 | neighbors=[FlyManager, .FlyManager(), .performDailyReset()]
- "manager_flymanager_flymanager_tagcombat": ".tagCombat()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L486 | neighbors=[FlyManager, .onCombat(), .disableFly()]
- "manager_freezemanager_freezemanager_togglefreeze": ".toggleFreeze()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FreezeManager.java:L123 | neighbors=[FreezeManager, .isFrozen(), .setFrozen()]
- "manager_glowmanager_glowmanager_handlejoin": ".handleJoin()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GlowManager.java:L179 | neighbors=[GlowManager, .enableGlow(), .getGlowColor()]
- "manager_glowmanager_glowmanager_isglowing": ".isGlowing()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GlowManager.java:L198 | neighbors=[GlowManager, .GlowManager(), .getGlowColor()]
- "manager_glowmanager_glowmanager_restoreglow": ".restoreGlow()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GlowManager.java:L203 | neighbors=[GlowManager, .enableGlow(), .getGlowColor()]
- "manager_glowmanager_glowmanager_updatemirrorteam": ".updateMirrorTeam()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GlowManager.java:L104 | neighbors=[GlowManager, .enableGlow(), .GlowManager()]
- "manager_godmanager_godmanager_disablegodmode": ".disableGodMode()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GodManager.java:L99 | neighbors=[GodManager, .startTimer(), .toggleGodMode()]
- "manager_homesmanager_publichome": "PublicHome" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/HomesManager.java:L29 | neighbors=[HomesManager.java, Location, .PublicHome()]
- "manager_jailmanager_jailmanager_incrementjailcount": ".incrementJailCount()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/JailManager.java:L271 | neighbors=[JailManager, .getJailCount(), .jailPlayer()]
- "manager_keyallmanager_keyallmanager_executecommandsstaggered": ".executeCommandsStaggered()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L552 | neighbors=[KeyallManager, .triggerKeyall(), .triggerTimedKeyall()]
- "manager_keyallmanager_keyallmanager_istieroncooldown": ".isTierOnCooldown()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L583 | neighbors=[KeyallManager, .checkMilestones(), .getChasingTarget()]
- "manager_keyallmanager_keyallmanager_keyallmanager": ".KeyallManager()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L65 | neighbors=[KeyallManager, .getValidPlayerCount(), .loadConfig()]
- "manager_keyallmanager_milestonetier_gettargetplayers": ".getTargetPlayers()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L730 | neighbors=[.checkMilestones(), .triggerKeyall(), MilestoneTier]
- "manager_landshelper_landshelper": "LandsHelper" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsHelper.java:L10 | neighbors=[LandsHelper.java, .canFly(), .LandsHelper()]
- "manager_landsintegrationmanager_landsintegrationmanager_ensurehandler": ".ensureHandler()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L87 | neighbors=[LandsIntegrationManager, .initOnEnable(), .initOnLoad()]
- "manager_moderationmanager_moderationmanager_getsimilarity": ".getSimilarity()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ModerationManager.java:L343 | neighbors=[ModerationManager, .editDistance(), .handleSpam()]
- "manager_moderationmanager_moderationmanager_notifystaffsimple": ".notifyStaffSimple()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ModerationManager.java:L325 | neighbors=[ModerationManager, .handleAds(), .handleSwear()]
- "manager_nickmanager_nickmanager_applynickonjoin": ".applyNickOnJoin()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/NickManager.java:L81 | neighbors=[NickManager, .nick(), .setNick()]
- "manager_nickmanager_nickmanager_escapesqllike": ".escapeSqlLike()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/NickManager.java:L471 | neighbors=[NickManager, .isNickColliding(), .resolvePlayer()]
- "manager_nickmanager_nickmanager_nick": ".nick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/NickManager.java:L98 | neighbors=[NickManager, .applyNickOnJoin(), .setNick()]
- "manager_nickmanager_nickmanager_refreshplayer": ".refreshPlayer()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/NickManager.java:L475 | neighbors=[NickManager, .setNick(), .unnick()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-062.json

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
