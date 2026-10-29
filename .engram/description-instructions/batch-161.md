# Node Description Batch 162 of 206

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

- "manager_cachemanager_cachemanager_cacheskintexture": ".cacheSkinTexture()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CacheManager.java:L89 | neighbors=[CacheManager]
- "manager_cachemanager_cachemanager_clearall": ".clearAll()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CacheManager.java:L64 | neighbors=[CacheManager]
- "manager_cachemanager_cachemanager_getcachedautovanishpref": ".getCachedAutoVanishPref()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CacheManager.java:L75 | neighbors=[CacheManager]
- "manager_cachemanager_cachemanager_getcachedprofile": ".getCachedProfile()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CacheManager.java:L85 | neighbors=[CacheManager]
- "manager_cachemanager_cachemanager_getcachedrank": ".getCachedRank()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CacheManager.java:L56 | neighbors=[CacheManager]
- "manager_cachemanager_cachemanager_getcachedskintexture": ".getCachedSkinTexture()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CacheManager.java:L94 | neighbors=[CacheManager]
- "manager_cachemanager_cachemanager_invalidate": ".invalidate()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CacheManager.java:L60 | neighbors=[CacheManager]
- "manager_chatcolormanager_chatcolormanager_equip": ".equip()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ChatColorManager.java:L35 | neighbors=[ChatColorManager]
- "manager_chatcolormanager_chatcolormanager_getequipped": ".getEquipped()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ChatColorManager.java:L30 | neighbors=[ChatColorManager]
- "manager_chatcolormanager_chatcolormanager_hasunlocked": ".hasUnlocked()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ChatColorManager.java:L49 | neighbors=[ChatColorManager]
- "manager_chatcolormanager_chatcolormanager_unequip": ".unequip()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ChatColorManager.java:L42 | neighbors=[ChatColorManager]
- "manager_chatcolormanager_chatcolormanager_unlockcolor": ".unlockColor()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ChatColorManager.java:L54 | neighbors=[ChatColorManager]
- "manager_combatmanager_combatmanager_addfakeblock": ".addFakeBlock()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CombatManager.java:L216 | neighbors=[CombatManager]
- "manager_combatmanager_combatmanager_getmsgchorusfruitdisabled": ".getMsgChorusFruitDisabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CombatManager.java:L307 | neighbors=[CombatManager]
- "manager_combatmanager_combatmanager_getmsgelytradisabled": ".getMsgElytraDisabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CombatManager.java:L287 | neighbors=[CombatManager]
- "manager_combatmanager_combatmanager_getmsgelytrafireworksdisabled": ".getMsgElytraFireworksDisabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CombatManager.java:L291 | neighbors=[CombatManager]
- "manager_combatmanager_combatmanager_getmsgenderpearldisabled": ".getMsgEnderPearlDisabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CombatManager.java:L295 | neighbors=[CombatManager]
- "manager_combatmanager_combatmanager_getmsgitemblocked": ".getMsgItemBlocked()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CombatManager.java:L311 | neighbors=[CombatManager]
- "manager_combatmanager_combatmanager_getmsgtridentdisabled": ".getMsgTridentDisabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CombatManager.java:L299 | neighbors=[CombatManager]
- "manager_combatmanager_combatmanager_getmsgwindchargedisabled": ".getMsgWindChargeDisabled()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CombatManager.java:L303 | neighbors=[CombatManager]
- "manager_combatmanager_combatmanager_getremainingseconds": ".getRemainingSeconds()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CombatManager.java:L199 | neighbors=[CombatManager]
- "manager_combatmanager_combatmanager_iscommandwhitelisted": ".isCommandWhitelisted()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CombatManager.java:L212 | neighbors=[CombatManager]
- "manager_combatmanager_combatmanager_isdisablechorusfruit": ".isDisableChorusFruit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CombatManager.java:L279 | neighbors=[CombatManager]
- "manager_combatmanager_combatmanager_isdisableelytra": ".isDisableElytra()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CombatManager.java:L259 | neighbors=[CombatManager]
- "manager_combatmanager_combatmanager_isdisableelytrafireworks": ".isDisableElytraFireworks()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CombatManager.java:L263 | neighbors=[CombatManager]
- "manager_combatmanager_combatmanager_isdisableenderpearls": ".isDisableEnderPearls()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CombatManager.java:L267 | neighbors=[CombatManager]
- "manager_combatmanager_combatmanager_isdisabletrident": ".isDisableTrident()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CombatManager.java:L271 | neighbors=[CombatManager]
- "manager_combatmanager_combatmanager_isdisablewindcharge": ".isDisableWindCharge()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CombatManager.java:L275 | neighbors=[CombatManager]
- "manager_combatmanager_combatmanager_isincombat": ".isInCombat()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CombatManager.java:L194 | neighbors=[CombatManager]
- "manager_combatmanager_combatmanager_isitemblocked": ".isItemBlocked()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CombatManager.java:L283 | neighbors=[CombatManager]
- "manager_combatmanager_combatmanager_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CombatManager.java:L91 | neighbors=[CombatManager]
- "manager_combatmanager_combatmanager_tag": ".tag()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CombatManager.java:L133 | neighbors=[CombatManager]
- "manager_combatmanager_combatmanager_untag": ".untag()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CombatManager.java:L190 | neighbors=[CombatManager]
- "manager_combatmanager_combatmanager_updatefakeblocks": ".updateFakeBlocks()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CombatManager.java:L230 | neighbors=[CombatManager]
- "manager_commandguardmanager_commandguardmanager_getblockedcommands": ".getBlockedCommands()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CommandGuardManager.java:L96 | neighbors=[CommandGuardManager]
- "manager_commandguardmanager_commandguardmanager_getblockedmessage": ".getBlockedMessage()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CommandGuardManager.java:L92 | neighbors=[CommandGuardManager]
- "manager_commandguardmanager_commandguardmanager_isblockcolon": ".isBlockColon()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CommandGuardManager.java:L100 | neighbors=[CommandGuardManager]
- "manager_commandguardmanager_commandguardmanager_isblocked": ".isBlocked()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CommandGuardManager.java:L56 | neighbors=[CommandGuardManager]
- "manager_configmanager_configmanager_getcleanrecorddays": ".getCleanRecordDays()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/ConfigManager.java:L40 | neighbors=[ConfigManager]
- "manager_configmanager_configmanager_getcopdenialmessages": ".getCopDenialMessages()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/ConfigManager.java:L24 | neighbors=[ConfigManager]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-161.json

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
