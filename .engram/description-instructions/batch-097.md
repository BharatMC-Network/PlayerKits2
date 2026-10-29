# Node Description Batch 98 of 206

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

- "manager_landsintegrationmanager_landsintegrationmanager_initonenable": ".initOnEnable()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L59 | neighbors=[LandsIntegrationManager, .ensureHandler()]
- "manager_landsintegrationmanager_landsintegrationmanager_initonload": ".initOnLoad()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L42 | neighbors=[LandsIntegrationManager, .ensureHandler()]
- "manager_landsintegrationmanager_landsintegrationmanager_isclaimed": ".isClaimed()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L117 | neighbors=[LandsIntegrationManager, .isLandsActive()]
- "manager_landsintegrationmanager_landsintegrationmanager_islandowner": ".isLandOwner()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L205 | neighbors=[LandsIntegrationManager, .isLandsActive()]
- "manager_landsintegrationmanager_landsintegrationmanager_ispvpallowed": ".isPvpAllowed()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L125 | neighbors=[LandsIntegrationManager, .isLandsActive()]
- "manager_langmanager_langmanager_langmanager": ".LangManager()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/LangManager.java:L15 | neighbors=[LangManager, .load()]
- "manager_langmanager_langmanager_load": ".load()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/LangManager.java:L20 | neighbors=[LangManager, .LangManager()]
- "manager_moderationmanager_moderationmanager_editdistance": ".editDistance()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ModerationManager.java:L354 | neighbors=[ModerationManager, .getSimilarity()]
- "manager_moderationmanager_moderationmanager_getorcreateswearpattern": ".getOrCreateSwearPattern()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ModerationManager.java:L162 | neighbors=[ModerationManager, .handleSwear()]
- "manager_moderationmanager_moderationmanager_handleads": ".handleAds()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ModerationManager.java:L276 | neighbors=[ModerationManager, .notifyStaffSimple()]
- "manager_moderationmanager_moderationmanager_handlecaps": ".handleCaps()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ModerationManager.java:L46 | neighbors=[ModerationManager, .notifyStaff()]
- "manager_moderationmanager_moderationmanager_handleflood": ".handleFlood()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ModerationManager.java:L77 | neighbors=[ModerationManager, .notifyStaff()]
- "manager_moderationmanager_moderationmanager_iswhitelisted": ".isWhitelisted()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ModerationManager.java:L255 | neighbors=[ModerationManager, .handleSwear()]
- "manager_moderationmanager_moderationmanager_normalize": ".normalize()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ModerationManager.java:L379 | neighbors=[ModerationManager, .handleSpam()]
- "manager_moderationmanager_spamentry": "SpamEntry" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ModerationManager.java:L21 | neighbors=[ModerationManager.java, .SpamEntry()]
- "manager_namecolormanager_namecolormanager_discoverpermissions": ".discoverPermissions()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/NameColorManager.java:L48 | neighbors=[NameColorManager, .NameColorManager()]
- "manager_namecolormanager_namecolormanager_namecolormanager": ".NameColorManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/NameColorManager.java:L23 | neighbors=[NameColorManager, .discoverPermissions()]
- "manager_nickmanager_nickmanager_extractnickfrommeta": ".extractNickFromMeta()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/NickManager.java:L456 | neighbors=[NickManager, .resolveByUuidFromDb()]
- "manager_nickmanager_nickmanager_isnickcolliding": ".isNickColliding()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/NickManager.java:L280 | neighbors=[NickManager, .escapeSqlLike()]
- "manager_nickmanager_nickmanager_isnicked": ".isNicked()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/NickManager.java:L63 | neighbors=[NickManager, .unnick()]
- "manager_nightvisionmanager_nightvisionmanager_nightvisionmanager": ".NightVisionManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/NightVisionManager.java:L16 | neighbors=[NightVisionManager, .startAntiFlickerTask()]
- "manager_nightvisionmanager_nightvisionmanager_startantiflickertask": ".startAntiFlickerTask()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/NightVisionManager.java:L21 | neighbors=[NightVisionManager, .NightVisionManager()]
- "manager_ordermanager_ordermanager_claimitems": ".claimItems()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/OrderManager.java:L238 | neighbors=[OrderManager, .formatItemName()]
- "manager_ordermanager_ordermanager_getactiveordercount": ".getActiveOrderCount()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/OrderManager.java:L56 | neighbors=[OrderManager, .createOrder()]
- "manager_ordermanager_ordermanager_getenchantments": ".getEnchantments()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/OrderManager.java:L400 | neighbors=[OrderManager, .matches()]
- "manager_ordermanager_ordermanager_getmaxorders": ".getMaxOrders()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/OrderManager.java:L69 | neighbors=[OrderManager, .createOrder()]
- "manager_ordermanager_ordermanager_iscontainer": ".isContainer()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/OrderManager.java:L409 | neighbors=[OrderManager, .matches()]
- "manager_perkcooldownmanager_perkcooldownmanager_formattime": ".formatTime()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/PerkCooldownManager.java:L139 | neighbors=[PerkCooldownManager, .isOnCooldown()]
- "manager_perkcooldownmanager_perkcooldownmanager_getcooldownseconds": ".getCooldownSeconds()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/PerkCooldownManager.java:L55 | neighbors=[PerkCooldownManager, .isOnCooldown()]
- "manager_policemanager_policemanager_frombase64": ".fromBase64()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/PoliceManager.java:L79 | neighbors=[PoliceManager, .restoreInventory()]
- "manager_policemanager_policemanager_isonduty": ".isOnDuty()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/PoliceManager.java:L33 | neighbors=[PoliceManager, .toggleDuty()]
- "manager_policemanager_policemanager_restoreinventory": ".restoreInventory()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/PoliceManager.java:L57 | neighbors=[PoliceManager, .fromBase64()]
- "manager_policemanager_policemanager_saveandclearinventory": ".saveAndClearInventory()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/PoliceManager.java:L51 | neighbors=[PoliceManager, .toBase64()]
- "manager_policemanager_policemanager_tobase64": ".toBase64()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/PoliceManager.java:L64 | neighbors=[PoliceManager, .saveAndClearInventory()]
- "manager_policemanager_policemanager_toggleduty": ".toggleDuty()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/PoliceManager.java:L41 | neighbors=[PoliceManager, .isOnDuty()]
- "manager_profilemanager_profilemanager_getprofile": ".getProfile()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ProfileManager.java:L295 | neighbors=[ProfileManager, .ProfileManager()]
- "manager_profilemanager_profilemanager_migratedbank": ".migratedBank()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ProfileManager.java:L329 | neighbors=[ProfileManager, .loadProfile()]
- "manager_profilemanager_profilemanager_parseclaimedplaytimelevels": ".parseClaimedPlaytimeLevels()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ProfileManager.java:L314 | neighbors=[ProfileManager, .loadProfile()]
- "manager_profilemanager_profilemanager_parseunlocked": ".parseUnlocked()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ProfileManager.java:L309 | neighbors=[ProfileManager, .loadProfile()]
- "manager_profilemanager_profilemanager_profilemanager": ".ProfileManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ProfileManager.java:L24 | neighbors=[ProfileManager, .getProfile()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-097.json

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
