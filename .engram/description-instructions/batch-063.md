# Node Description Batch 64 of 206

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

- "manager_nickmanager_nickmanager_resolvebyuuidfromdb": ".resolveByUuidFromDb()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/NickManager.java:L430 | neighbors=[NickManager, .extractNickFromMeta(), .resolvePlayer()]
- "manager_nickmanager_nickmanager_resolveplayer": ".resolvePlayer()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/NickManager.java:L329 | neighbors=[NickManager, .escapeSqlLike(), .resolveByUuidFromDb()]
- "manager_nickmanager_nickmanager_unnick": ".unnick()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/NickManager.java:L104 | neighbors=[NickManager, .isNicked(), .refreshPlayer()]
- "manager_ordermanager_ordermanager_countmatchingitems": ".countMatchingItems()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/OrderManager.java:L328 | neighbors=[OrderManager, .matches(), .deliver()]
- "manager_ordermanager_ordermanager_hascontainercontents": ".hasContainerContents()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/OrderManager.java:L415 | neighbors=[OrderManager, .createOrder(), .matches()]
- "manager_ordermanager_ordermanager_removeitems": ".removeItems()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/OrderManager.java:L343 | neighbors=[OrderManager, .deliver(), .matches()]
- "manager_perkcooldownmanager_perkcooldownmanager_isoncooldown": ".isOnCooldown()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/PerkCooldownManager.java:L95 | neighbors=[PerkCooldownManager, .formatTime(), .getCooldownSeconds()]
- "manager_profilemanager_profilemanager_getinsertsql": ".getInsertSql()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ProfileManager.java:L210 | neighbors=[ProfileManager, .saveAllSync(), .saveProfileSync()]
- "manager_redismanager_redismanager_handleloginevent": ".handleLoginEvent()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/RedisManager.java:L480 | neighbors=[RedisManager, .get(), .publishRaw()]
- "manager_reportmanager_reportmanager_sendtodiscord": ".sendToDiscord()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ReportManager.java:L125 | neighbors=[ReportManager, .handleHelpOp(), .handleReport()]
- "manager_shardsmanager_shardsmanager_getshardsasync": ".getShardsAsync()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ShardsManager.java:L29 | neighbors=[ShardsManager, .getShards(), .getShardsFromDb()]
- "manager_shardsmanager_shardsmanager_getshardsfromdb": ".getShardsFromDb()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ShardsManager.java:L71 | neighbors=[ShardsManager, .getShards(), .getShardsAsync()]
- "manager_shardsmanager_shardsmanager_takeshards": ".takeShards()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ShardsManager.java:L47 | neighbors=[ShardsManager, .getShards(), .updateShardsInDb()]
- "manager_shardsmanager_shardsmanager_updateshardsindb": ".updateShardsInDb()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ShardsManager.java:L84 | neighbors=[ShardsManager, .addShards(), .takeShards()]
- "manager_socialmanager": "SocialManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SocialManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatCore, SocialManager]
- "manager_socialmanager_socialmanager_toggleignore": ".toggleIgnore()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SocialManager.java:L55 | neighbors=[SocialManager, .deleteIgnoreFromDb(), .saveIgnoreToDb()]
- "manager_spectatemanager_spectatedata_getoldgamemode": ".getOldGameMode()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SpectateManager.java:L235 | neighbors=[SpectateData, .saveToDisk(), .stopSpectating()]
- "manager_spectatemanager_spectatedata_getoldlocation": ".getOldLocation()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SpectateManager.java:L234 | neighbors=[SpectateData, .saveToDisk(), .stopSpectating()]
- "manager_spectatemanager_spectatedata_isallowflight": ".isAllowFlight()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SpectateManager.java:L236 | neighbors=[SpectateData, .saveToDisk(), .stopSpectating()]
- "manager_spectatemanager_spectatemanager_ontargetquit": ".onTargetQuit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SpectateManager.java:L109 | neighbors=[SpectateManager, .isSpectating(), .stopSpectating()]
- "manager_staffmanager_staffmanager_isautovanishenabled": ".isAutoVanishEnabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/StaffManager.java:L91 | neighbors=[StaffManager, .handleJoin(), .toggleAutoVanishPreference()]
- "manager_staffmanager_staffmanager_savedata": ".saveData()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/StaffManager.java:L64 | neighbors=[StaffManager, .setVanishState(), .toggleAutoVanishPreference()]
- "manager_staffmanager_staffmanager_setvanishstate": ".setVanishState()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/StaffManager.java:L133 | neighbors=[StaffManager, .setVanish(), .saveData()]
- "manager_staffmanager_staffmanager_staffmanager": ".StaffManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/StaffManager.java:L24 | neighbors=[StaffManager, .loadData(), .startVanishTask()]
- "manager_staffmanager_staffmanager_togglevanish": ".toggleVanish()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/StaffManager.java:L218 | neighbors=[StaffManager, .isVanished(), .setVanish()]
- "manager_teammanager_mailboxitem": "MailboxItem" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L947 | neighbors=[TeamManager.java, ItemStack, .MailboxItem()]
- "manager_teammanager_teammanager_acceptally": ".acceptAlly()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L607 | neighbors=[TeamManager, .clearAllyRequest(), .saveAllyRelationship()]
- "manager_teammanager_teammanager_addlog": ".addLog()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L817 | neighbors=[TeamManager, .checkGracePeriods(), .transferLeadership()]
- "manager_teammanager_teammanager_addmember": ".addMember()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L506 | neighbors=[TeamManager, .loadAllTeams(), .transferLeadership()]
- "manager_teammanager_teammanager_getbaselimit": ".getBaseLimit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L787 | neighbors=[TeamManager, .getTotalLimit(), .transferLeadership()]
- "manager_teammanager_teammanager_gettotallimit": ".getTotalLimit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L810 | neighbors=[TeamManager, .checkGracePeriods(), .getBaseLimit()]
- "manager_teammanager_teammanager_loadallteams": ".loadAllTeams()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L58 | neighbors=[TeamManager, .addMember(), .TeamManager()]
- "manager_teammanager_teammanager_saveallteams": ".saveAllTeams()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L174 | neighbors=[TeamManager, .createTeam(), .TeamManager()]
- "manager_teammanager_teammanager_saveteamsync": ".saveTeamSync()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L302 | neighbors=[TeamManager, .saveSnapshotSync(), .transferLeadership()]
- "manager_teleportmanager_teleportmanager_findsafelocation": ".findSafeLocation()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeleportManager.java:L165 | neighbors=[TeleportManager, .isSafe(), .performTeleport()]
- "manager_teleportmanager_teleportmanager_teleportwithwarmup": ".teleportWithWarmup()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeleportManager.java:L100 | neighbors=[TeleportManager, .cancelWarmup(), .performTeleport()]
- "manager_teleportmanager_warmuptask_run": ".run()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeleportManager.java:L207 | neighbors=[WarmupTask, .cancelWarmup(), .performTeleport()]
- "manager_thememanager_thememanager_loadtheme": ".loadTheme()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ThemeManager.java:L23 | neighbors=[ThemeManager, .reload(), .ThemeManager()]
- "manager_worldmanager_worldmanager_load": ".load()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WorldManager.java:L40 | neighbors=[WorldManager, .loadWorldFromConfig(), .WorldManager()]
- "manager_worldmanager_worldmanager_loadworld": ".loadWorld()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WorldManager.java:L175 | neighbors=[WorldManager, .getManagedWorlds(), .loadWorldFromConfig()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-063.json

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
