# Node Description Batch 95 of 206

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

- "manager_afkmanager_afkmanager_oninteract": ".onInteract()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AFKManager.java:L53 | neighbors=[AFKManager, .updateActivity()]
- "manager_afkmanager_afkmanager_onjoin": ".onJoin()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AFKManager.java:L58 | neighbors=[AFKManager, .updateActivity()]
- "manager_afkmanager_afkmanager_onmove": ".onMove()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AFKManager.java:L39 | neighbors=[AFKManager, .updateActivity()]
- "manager_afkmanager_afkmanager_onplace": ".onPlace()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AFKManager.java:L73 | neighbors=[AFKManager, .updateActivity()]
- "manager_afkzonemanager_afkregion_contains": ".contains()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AFKZoneManager.java:L275 | neighbors=[AFKRegion, .AFKZoneManager()]
- "manager_afkzonemanager_afkregion_getrewardamount": ".getRewardAmount()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AFKZoneManager.java:L282 | neighbors=[AFKRegion, .AFKZoneManager()]
- "manager_afkzonemanager_afkzonemanager_load": ".load()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AFKZoneManager.java:L168 | neighbors=[AFKZoneManager, .AFKZoneManager()]
- "manager_auditmanager_auditmanager_auditmanager": ".AuditManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AuditManager.java:L24 | neighbors=[AuditManager, .ensureFileExists()]
- "manager_auditmanager_auditmanager_ensurefileexists": ".ensureFileExists()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AuditManager.java:L30 | neighbors=[AuditManager, .AuditManager()]
- "manager_blackmarketmanager_blackmarketmanager_inittable": ".initTable()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/BlackMarketManager.java:L34 | neighbors=[BlackMarketManager, .BlackMarketManager()]
- "manager_blackmarketmanager_blackmarketmanager_loadauctions": ".loadAuctions()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/BlackMarketManager.java:L67 | neighbors=[BlackMarketManager, .BlackMarketManager()]
- "manager_blackmarketmanager_blackmarketmanager_placebid": ".placeBid()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/BlackMarketManager.java:L128 | neighbors=[BlackMarketManager, .finalizeAuction()]
- "manager_chatcolormanager_chatcolormanager_chatcolormanager": ".ChatColorManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ChatColorManager.java:L25 | neighbors=[ChatColorManager, .discoverPermissions()]
- "manager_chatcolormanager_chatcolormanager_registerfromsection": ".registerFromSection()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ChatColorManager.java:L70 | neighbors=[ChatColorManager, .discoverPermissions()]
- "manager_combatmanager_combatmanager_reload": ".reload()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CombatManager.java:L52 | neighbors=[CombatManager, .loadConfig()]
- "manager_combatmanager_combatmanager_untagglobally": ".untagGlobally()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CombatManager.java:L162 | neighbors=[CombatManager, .clearFakeBlocks()]
- "manager_commandguardmanager_commandguardmanager_commandguardmanager": ".CommandGuardManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CommandGuardManager.java:L25 | neighbors=[CommandGuardManager, .reload()]
- "manager_commandguardmanager_commandguardmanager_reload": ".reload()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CommandGuardManager.java:L30 | neighbors=[CommandGuardManager, .CommandGuardManager()]
- "manager_configmanager_configmanager_addblockedword": ".addBlockedWord()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ConfigManager.java:L459 | neighbors=[ConfigManager, .saveBlockedWords()]
- "manager_configmanager_configmanager_addwhitelistedword": ".addWhitelistedWord()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ConfigManager.java:L476 | neighbors=[ConfigManager, .saveWhitelistedWords()]
- "manager_configmanager_configmanager_getmaxamount": ".getMaxAmount()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/ConfigManager.java:L23 | neighbors=[ConfigManager, .get()]
- "manager_configmanager_configmanager_getmaxprice": ".getMaxPrice()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/ConfigManager.java:L25 | neighbors=[ConfigManager, .get()]
- "manager_configmanager_configmanager_getminamount": ".getMinAmount()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/ConfigManager.java:L22 | neighbors=[ConfigManager, .get()]
- "manager_configmanager_configmanager_getminprice": ".getMinPrice()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/ConfigManager.java:L24 | neighbors=[ConfigManager, .get()]
- "manager_configmanager_configmanager_injectauctionsettings": ".injectAuctionSettings()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ConfigManager.java:L200 | neighbors=[ConfigManager, .loadSettingsMenuConfig()]
- "manager_configmanager_configmanager_loadlocations": ".loadLocations()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ConfigManager.java:L94 | neighbors=[ConfigManager, .loadConfig()]
- "manager_configmanager_configmanager_loadteamsettings": ".loadTeamSettings()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ConfigManager.java:L143 | neighbors=[ConfigManager, .loadConfig()]
- "manager_configmanager_configmanager_removeblockedword": ".removeBlockedWord()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ConfigManager.java:L464 | neighbors=[ConfigManager, .saveBlockedWords()]
- "manager_configmanager_configmanager_removewhitelistedword": ".removeWhitelistedWord()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ConfigManager.java:L481 | neighbors=[ConfigManager, .saveWhitelistedWords()]
- "manager_customcommandmanager_customcommandmanager_customcommandmanager": ".CustomCommandManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CustomCommandManager.java:L25 | neighbors=[CustomCommandManager, .load()]
- "manager_customcommandmanager_customcommandmanager_registerall": ".registerAll()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CustomCommandManager.java:L39 | neighbors=[CustomCommandManager, .load()]
- "manager_dailyrewardmanager_dailyrewardmanager_canclaim": ".canClaim()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/DailyRewardManager.java:L28 | neighbors=[DailyRewardManager, .getTodayString()]
- "manager_dailyrewardmanager_dailyrewardmanager_checkandgivereward": ".checkAndGiveReward()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/DailyRewardManager.java:L36 | neighbors=[DailyRewardManager, .getTodayString()]
- "manager_databasemanager_databasemanager_executealter": ".executeAlter()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/DatabaseManager.java:L458 | neighbors=[DatabaseManager, .createTables()]
- "manager_databasemanager_databasemanager_getnamefromuuid": ".getNameFromUUID()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/DatabaseManager.java:L557 | neighbors=[DatabaseManager, .getConnection()]
- "manager_databasemanager_databasemanager_getuniquejoincount": ".getUniqueJoinCount()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/DatabaseManager.java:L472 | neighbors=[DatabaseManager, .getConnection()]
- "manager_databasemanager_databasemanager_getuuidfromname": ".getUUIDFromName()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/DatabaseManager.java:L542 | neighbors=[DatabaseManager, .getConnection()]
- "manager_databasemanager_databasemanager_preloadclasses": ".preLoadClasses()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/DatabaseManager.java:L39 | neighbors=[DatabaseManager, .DatabaseManager()]
- "manager_databasemanager_databasemanager_runquery": ".runQuery()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/DatabaseManager.java:L528 | neighbors=[DatabaseManager, .getConnection()]
- "manager_economymanager_economymanager_formatnumber": ".formatNumber()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/EconomyManager.java:L332 | neighbors=[EconomyManager, .format()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-094.json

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
