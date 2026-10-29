# Node Description Batch 168 of 206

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

- "manager_tpamanager_tpamanager_tpamanager": ".TpaManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TpaManager.java:L19 | neighbors=[TpaManager]
- "manager_tpamanager_tparequest_isexpired": ".isExpired()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TpaManager.java:L121 | neighbors=[TpaRequest]
- "manager_tpamanager_tparequest_tparequest": ".TpaRequest()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TpaManager.java:L110 | neighbors=[TpaRequest]
- "manager_warpsmanager_warpsmanager_getallwarps": ".getAllWarps()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WarpsManager.java:L150 | neighbors=[WarpsManager]
- "manager_warpsmanager_warpsmanager_getwarp": ".getWarp()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WarpsManager.java:L142 | neighbors=[WarpsManager]
- "manager_warpsmanager_warpsmanager_getwarpnames": ".getWarpNames()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WarpsManager.java:L146 | neighbors=[WarpsManager]
- "manager_warpsmanager_warpsmanager_onworldload": ".onWorldLoad()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WarpsManager.java:L48 | neighbors=[WarpsManager]
- "manager_warpsmanager_warpsmanager_teleportwithdelay": ".teleportWithDelay()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WarpsManager.java:L168 | neighbors=[WarpsManager]
- "manager_warrantmanager_warrantmanager_haswarrant": ".hasWarrant()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/WarrantManager.java:L91 | neighbors=[WarrantManager]
- "manager_warrantmanager_warrantmanager_issuewarrant": ".issueWarrant()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/WarrantManager.java:L39 | neighbors=[WarrantManager]
- "manager_warrantmanager_warrantmanager_revokewarrant": ".revokeWarrant()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/WarrantManager.java:L79 | neighbors=[WarrantManager]
- "manager_worldmanager_worldmanager_getallloadedworlds": ".getAllLoadedWorlds()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WorldManager.java:L266 | neighbors=[WorldManager]
- "manager_worldmanager_worldmanager_isloaded": ".isLoaded()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WorldManager.java:L308 | neighbors=[WorldManager]
- "managers_cachemanager_cachemanager_getcachedlocation": ".getCachedLocation()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/CacheManager.java:L104 | neighbors=[CacheManager]
- "managers_configmanager_configmanager_getconfig": ".getConfig()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/ConfigManager.java:L37 | neighbors=[ConfigManager]
- "managers_configmanager_configmanager_getgui": ".getGui()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/ConfigManager.java:L39 | neighbors=[ConfigManager]
- "managers_configmanager_configmanager_getmessages": ".getMessages()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/ConfigManager.java:L40 | neighbors=[ConfigManager]
- "managers_configmanager_configmanager_getzones": ".getZones()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/ConfigManager.java:L38 | neighbors=[ConfigManager]
- "managers_configmanager_configmanager_saveconfig": ".saveConfig()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/ConfigManager.java:L42 | neighbors=[ConfigManager]
- "managers_cooldownmanager_cooldownmanager_cooldownmanager": ".CooldownManager()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/CooldownManager.java:L15 | neighbors=[CooldownManager]
- "managers_dependencymanager_dependencymanager_dependencymanager": ".DependencyManager()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/DependencyManager.java:L16 | neighbors=[DependencyManager]
- "managers_dependencymanager_dependencymanager_getvaulteconomy": ".getVaultEconomy()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/DependencyManager.java:L40 | neighbors=[DependencyManager]
- "managers_dependencymanager_dependencymanager_ispaper": ".isPaper()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/DependencyManager.java:L44 | neighbors=[DependencyManager]
- "managers_dependencymanager_dependencymanager_isplaceholderapi": ".isPlaceholderAPI()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/DependencyManager.java:L36 | neighbors=[DependencyManager]
- "managers_friendmanager_friendmanager_friendmanager": ".FriendManager()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/FriendManager.java:L22 | neighbors=[FriendManager]
- "managers_friendmanager_friendmanager_getfriendcount": ".getFriendCount()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/FriendManager.java:L37 | neighbors=[FriendManager]
- "managers_friendmanager_friendmanager_invalidatecache": ".invalidateCache()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/FriendManager.java:L47 | neighbors=[FriendManager]
- "managers_friendmanager_friendmanager_isfriend": ".isFriend()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/FriendManager.java:L27 | neighbors=[FriendManager]
- "managers_ignoremanager_ignoremanager_addtocache": ".addToCache()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/IgnoreManager.java:L37 | neighbors=[IgnoreManager]
- "managers_ignoremanager_ignoremanager_ignoremanager": ".IgnoreManager()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/IgnoreManager.java:L18 | neighbors=[IgnoreManager]
- "managers_ignoremanager_ignoremanager_isblocked": ".isBlocked()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/IgnoreManager.java:L23 | neighbors=[IgnoreManager]
- "managers_ignoremanager_ignoremanager_removefromcache": ".removeFromCache()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/IgnoreManager.java:L42 | neighbors=[IgnoreManager]
- "managers_inventorymanager_inventorymanager_getinventories": ".getInventories()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L44 | neighbors=[InventoryManager]
- "managers_inventorymanager_inventorymanager_getinventoryplayer": ".getInventoryPlayer()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L65 | neighbors=[InventoryManager]
- "managers_inventorymanager_inventorymanager_getinventoryrequirementsmanager": ".getInventoryRequirementsManager()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L48 | neighbors=[InventoryManager]
- "managers_inventorymanager_inventorymanager_getkitpositionbykitname": ".getKitPositionByKitName()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L395 | neighbors=[InventoryManager]
- "managers_inventorymanager_inventorymanager_getplayers": ".getPlayers()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L40 | neighbors=[InventoryManager]
- "managers_inventorymanager_inventorymanager_inventorymanager": ".InventoryManager()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L34 | neighbors=[InventoryManager]
- "managers_inventorymanager_inventorymanager_removeinventoryplayer": ".removeInventoryPlayer()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L74 | neighbors=[InventoryManager]
- "managers_inventorymanager_inventorymanager_removekitfrominventory": ".removeKitFromInventory()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L406 | neighbors=[InventoryManager]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-167.json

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
