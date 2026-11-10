# Node Description Batch 40 of 120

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

- "jobs_commandjobmanager_commandjobmanager_cleanupoldjobs": ".cleanupOldJobs()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1046 | neighbors=[CommandJobManager, .forceCleanup(), .performCleanupIfNeeded()]
- "jobs_commandjobmanager_commandjobmanager_executecommandonserver": ".executeCommandOnServer()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L427 | neighbors=[CommandJobManager, .executeCommand(), .routeBroadcastToAllServers()]
- "jobs_commandjobmanager_commandjobmanager_forcecleanup": ".forceCleanup()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1101 | neighbors=[CommandJobManager, .cleanupOldJobs(), .cleanupOldOfflineJobs()]
- "jobs_commandjobmanager_commandjobmanager_handlebroadcastcommand": ".handleBroadcastCommand()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L1242 | neighbors=[CommandJobManager, .executeCommand(), .handleDonorAnnouncementCommand()]
- "jobs_commandjobmanager_commandjobmanager_handledonorannouncementcommand": ".handleDonorAnnouncementCommand()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L1182 | neighbors=[CommandJobManager, .executeCommand(), .handleBroadcastCommand()]
- "jobs_commandjobmanager_commandjobmanager_handleexecutionfailure": ".handleExecutionFailure()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L839 | neighbors=[CommandJobManager, .executeCommand(), .isVoteCommand()]
- "jobs_commandjobmanager_commandjobmanager_handleofflineplayer": ".handleOfflinePlayer()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L329 | neighbors=[CommandJobManager, .isVoteCommand(), .processCommandJob()]
- "jobs_commandjobmanager_commandjobmanager_processdonorannouncement": ".processDonorAnnouncement()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L741 | neighbors=[CommandJobManager, .processBroadcastAnnouncement(), .processBroadcastEvent()]
- "jobs_commandjobmanager_commandjobmanager_processpurchasecompleted": ".processPurchaseCompleted()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L773 | neighbors=[CommandJobManager, .processBroadcastAnnouncement(), .processBroadcastEvent()]
- "jobs_orderinfo": "OrderInfo.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/OrderInfo.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, OrderInfo, e77f6ba Permanent backup of BharatMC V5…]
- "kititemskulldata": "KitItemSkullData" | kind=code-symbol | neighbors=[KitItem, MigrationManager.java, InventoryItem.java]
- "lang_langmanager_langmanager_leg": ".leg()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L143 | neighbors=[LangManager, .get(), .raw()]
- "lang_langmanager_langmanager_resolvelang": ".resolveLang()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L44 | neighbors=[LangManager, .LangManager(), .setLanguage()]
- "lang_langmanager_langmanager_setlanguage": ".setLanguage()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L88 | neighbors=[LangManager, .load(), .resolveLang()]
- "listener_combatlistener_combatlistener_key": ".key()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/CombatListener.java:L66 | neighbors=[CombatListener, .onDamage(), .onDeath()]
- "listener_combatlistener_combatlistener_ondamage": ".onDamage()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/CombatListener.java:L24 | neighbors=[CombatListener, .asPlayer(), .key()]
- "listener_guilistener_guilistener_oninventoryclick": ".onInventoryClick()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/listener/GuiListener.java:L32 | neighbors=[GuiListener, .handleConfirmClick(), .handleMainClick()]
- "listeners_otherlistener_otherlistener": "OtherListener" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/listeners/OtherListener.java:L10 | neighbors=[OtherListener.java, Listener, .fireworkDamage()]
- "listeners_playertrackinglistener_playertrackinglistener_getplayertype": ".getPlayerType()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/listeners/PlayerTrackingListener.java:L135 | neighbors=[PlayerTrackingListener, .onDisconnect(), .onServerConnected()]
- "listeners_playertrackinglistener_playertrackinglistener_ondisconnect": ".onDisconnect()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/listeners/PlayerTrackingListener.java:L57 | neighbors=[PlayerTrackingListener, .getPlayerType(), .sendPlayerUpdate()]
- "listeners_playertrackinglistener_playertrackinglistener_onserverconnected": ".onServerConnected()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/listeners/PlayerTrackingListener.java:L27 | neighbors=[PlayerTrackingListener, .getPlayerType(), .sendPlayerUpdate()]
- "login_bharatlogin_bharatlogin_getauthfallbackservers": ".getAuthFallbackServers()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2229 | neighbors=[BharatLogin, .findAuthFallbackServer(), .getMap()]
- "login_bharatlogin_bharatlogin_isauthfallbackenabled": ".isAuthFallbackEnabled()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2222 | neighbors=[BharatLogin, .findAuthFallbackServer(), .getMap()]
- "login_bharatlogin_bharatlogin_onchat": ".onChat()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1709 | neighbors=[BharatLogin, .getPlayer(), .isPlayerInLimbo()]
- "login_bharatlogin_bharatlogin_ontabcomplete": ".onTabComplete()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1717 | neighbors=[BharatLogin, .getPlayer(), .isPlayerInLimbo()]
- "login_bharatlogin_bharatlogin_stopownerheartbeat": ".stopOwnerHeartbeat()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2108 | neighbors=[BharatLogin, .onPlayerDisconnect(), .startOwnerHeartbeat()]
- "managers_inventorymanager_inventorymanager_clickonkititem": ".clickOnKitItem()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L224 | neighbors=[InventoryManager, .clickInventory(), .openInventory()]
- "managers_inventorymanager_inventorymanager_clickonopeninventoryitem": ".clickOnOpenInventoryItem()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L276 | neighbors=[InventoryManager, .clickInventory(), .openInventory()]
- "managers_kitsmanager_kitsmanager_deletekit": ".deleteKit()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitsManager.java:L136 | neighbors=[KitsManager, .getKitByName(), .removeKit()]
- "managers_kitsmanager_kitsmanager_executeaction": ".executeAction()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitsManager.java:L385 | neighbors=[KitsManager, .giveKit(), .sendKitActions()]
- "managers_kitsmanager_kitsmanager_sendkitactions": ".sendKitActions()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitsManager.java:L420 | neighbors=[KitsManager, .giveKit(), .executeAction()]
- "managers_messagerouter_messagerouter_routereply": ".routeReply()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L338 | neighbors=[MessageRouter, .routePrivateMessage(), .sendChat()]
- "managers_messagerouter_messagerouter_sendactionbarandchat": ".sendActionBarAndChat()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L383 | neighbors=[MessageRouter, .sendActionBar(), .sendChat()]
- "managers_playercachemanager_playercachemanager_starttask": ".startTask()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/PlayerCacheManager.java:L47 | neighbors=[PlayerCacheManager, .PlayerCacheManager(), .updateCache()]
- "managers_playerdatamanager_playerdatamanager_addplayer": ".addPlayer()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L35 | neighbors=[PlayerDataManager, .getPlayer(), .manageJoin()]
- "managers_playerdatamanager_playerdatamanager_getplayerbyname": ".getPlayerByName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L64 | neighbors=[PlayerDataManager, .getPlayerUUID(), .resetKitForPlayer()]
- "managers_playerdatamanager_playerdatamanager_manageleave": ".manageLeave()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L230 | neighbors=[PlayerDataManager, .getPlayer(), .removePlayer()]
- "managers_playerdatamanager_playerdatamanager_resetkitforplayer": ".resetKitForPlayer()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L139 | neighbors=[PlayerDataManager, .getPlayer(), .getPlayerByName()]
- "managers_updatecheckermanager": "UpdateCheckerManager.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/UpdateCheckerManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, UpdateCheckerManager, e77f6ba Permanent backup of BharatMC V5…]
- "managers_verifymanager_verifymanager_verify": ".verify()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/VerifyManager.java:L42 | neighbors=[VerifyManager, .verifyInventory(), .verifyKit()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-039.json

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
