# Node Description Batch 86 of 118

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

- "listeners_playerlistener_playerlistener_playerlistener": ".PlayerListener()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/listeners/PlayerListener.java:L20 | neighbors=[PlayerListener]
- "listeners_playertrackinglistener_playertrackinglistener_playertrackinglistener": ".PlayerTrackingListener()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/listeners/PlayerTrackingListener.java:L23 | neighbors=[PlayerTrackingListener]
- "listeners_serverswitchlistener_serverswitchlistener_onpluginmessage": ".onPluginMessage()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/listeners/ServerSwitchListener.java:L64 | neighbors=[ServerSwitchListener]
- "listeners_serverswitchlistener_serverswitchlistener_onserverpostconnect": ".onServerPostConnect()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/listeners/ServerSwitchListener.java:L24 | neighbors=[ServerSwitchListener]
- "listeners_serverswitchlistener_serverswitchlistener_serverswitchlistener": ".ServerSwitchListener()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/listeners/ServerSwitchListener.java:L19 | neighbors=[ServerSwitchListener]
- "listeners_voteremindermanager_voteremindermanager_onplayerjoin": ".onPlayerJoin()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/listeners/VoteReminderManager.java:L20 | neighbors=[VoteReminderManager]
- "listeners_voteremindermanager_voteremindermanager_triggerreminder": ".triggerReminder()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/listeners/VoteReminderManager.java:L42 | neighbors=[VoteReminderManager]
- "listeners_voteremindermanager_voteremindermanager_voteremindermanager": ".VoteReminderManager()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/listeners/VoteReminderManager.java:L16 | neighbors=[VoteReminderManager]
- "login_bharatlogin_bharatlogin_bharatlogin": ".BharatLogin()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L177 | neighbors=[BharatLogin]
- "login_bharatlogin_bharatlogin_getauthpresentationmanager": ".getAuthPresentationManager()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2432 | neighbors=[BharatLogin]
- "login_bharatlogin_bharatlogin_getconnectioncontext": ".getConnectionContext()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2252 | neighbors=[BharatLogin]
- "login_bharatlogin_bharatlogin_onplayersettings": ".onPlayerSettings()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1701 | neighbors=[BharatLogin]
- "login_bharatlogin_bharatlogin_onproxyshutdown": ".onProxyShutdown()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L331 | neighbors=[BharatLogin]
- "login_bharatlogin_bharatlogin_reloadconfig": ".reloadConfig()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L443 | neighbors=[BharatLogin]
- "managers_dependencymanager_dependencymanager_dependencymanager": ".DependencyManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/DependencyManager.java:L16 | neighbors=[DependencyManager]
- "managers_dependencymanager_dependencymanager_getvaulteconomy": ".getVaultEconomy()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/DependencyManager.java:L40 | neighbors=[DependencyManager]
- "managers_dependencymanager_dependencymanager_ispaper": ".isPaper()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/DependencyManager.java:L44 | neighbors=[DependencyManager]
- "managers_dependencymanager_dependencymanager_isplaceholderapi": ".isPlaceholderAPI()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/DependencyManager.java:L36 | neighbors=[DependencyManager]
- "managers_friendmanager_friendmanager_friendmanager": ".FriendManager()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/FriendManager.java:L22 | neighbors=[FriendManager]
- "managers_friendmanager_friendmanager_getfriendcount": ".getFriendCount()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/FriendManager.java:L37 | neighbors=[FriendManager]
- "managers_friendmanager_friendmanager_invalidatecache": ".invalidateCache()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/FriendManager.java:L47 | neighbors=[FriendManager]
- "managers_friendmanager_friendmanager_isfriend": ".isFriend()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/FriendManager.java:L27 | neighbors=[FriendManager]
- "managers_ignoremanager_ignoremanager_addtocache": ".addToCache()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/IgnoreManager.java:L37 | neighbors=[IgnoreManager]
- "managers_ignoremanager_ignoremanager_ignoremanager": ".IgnoreManager()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/IgnoreManager.java:L18 | neighbors=[IgnoreManager]
- "managers_ignoremanager_ignoremanager_isblocked": ".isBlocked()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/IgnoreManager.java:L23 | neighbors=[IgnoreManager]
- "managers_ignoremanager_ignoremanager_removefromcache": ".removeFromCache()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/IgnoreManager.java:L42 | neighbors=[IgnoreManager]
- "managers_inventorymanager_inventorymanager_getinventories": ".getInventories()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L44 | neighbors=[InventoryManager]
- "managers_inventorymanager_inventorymanager_getinventoryplayer": ".getInventoryPlayer()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L65 | neighbors=[InventoryManager]
- "managers_inventorymanager_inventorymanager_getinventoryrequirementsmanager": ".getInventoryRequirementsManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L48 | neighbors=[InventoryManager]
- "managers_inventorymanager_inventorymanager_getkitpositionbykitname": ".getKitPositionByKitName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L395 | neighbors=[InventoryManager]
- "managers_inventorymanager_inventorymanager_getplayers": ".getPlayers()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L40 | neighbors=[InventoryManager]
- "managers_inventorymanager_inventorymanager_inventorymanager": ".InventoryManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L34 | neighbors=[InventoryManager]
- "managers_inventorymanager_inventorymanager_removeinventoryplayer": ".removeInventoryPlayer()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L74 | neighbors=[InventoryManager]
- "managers_inventorymanager_inventorymanager_removekitfrominventory": ".removeKitFromInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L406 | neighbors=[InventoryManager]
- "managers_inventorymanager_inventorymanager_setinventories": ".setInventories()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L52 | neighbors=[InventoryManager]
- "managers_inventoryrequirementsmanager_inventoryrequirementsmanager_inventoryrequirementsmanager": ".InventoryRequirementsManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryRequirementsManager.java:L23 | neighbors=[InventoryRequirementsManager]
- "managers_kititemmanager_kititemmanager_createitemfromkititem": ".createItemFromKitItem()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitItemManager.java:L200 | neighbors=[KitItemManager]
- "managers_kititemmanager_kititemmanager_createkititemfromitemstack": ".createKitItemFromItemStack()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitItemManager.java:L33 | neighbors=[KitItemManager]
- "managers_kititemmanager_kititemmanager_getkititemfromconfig": ".getKitItemFromConfig()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitItemManager.java:L509 | neighbors=[KitItemManager]
- "managers_kititemmanager_kititemmanager_getkititemfromv1config": ".getKitItemFromV1Config()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitItemManager.java:L686 | neighbors=[KitItemManager]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-085.json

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
