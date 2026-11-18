# Node Description Batch 43 of 127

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

- "kititemskulldata": "KitItemSkullData" | kind=code-symbol | neighbors=[KitItem, MigrationManager.java, InventoryItem.java]
- "lang_langmanager_langmanager_leg": ".leg()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L143 | neighbors=[LangManager, .get(), .raw()]
- "lang_langmanager_langmanager_resolvelang": ".resolveLang()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L44 | neighbors=[LangManager, .LangManager(), .setLanguage()]
- "lang_langmanager_langmanager_setlanguage": ".setLanguage()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L88 | neighbors=[LangManager, .load(), .resolveLang()]
- "listener_combatlistener_combatlistener_key": ".key()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/CombatListener.java:L66 | neighbors=[CombatListener, .onDamage(), .onDeath()]
- "listener_combatlistener_combatlistener_ondamage": ".onDamage()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/CombatListener.java:L24 | neighbors=[CombatListener, .asPlayer(), .key()]
- "listener_guilistener_guilistener_oninventoryclick": ".onInventoryClick()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/listener/GuiListener.java:L32 | neighbors=[GuiListener, .handleConfirmClick(), .handleMainClick()]
- "listeners_otherlistener_otherlistener": "OtherListener" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/listeners/OtherListener.java:L10 | neighbors=[OtherListener.java, Listener, .fireworkDamage()]
- "listeners_playertrackinglistener_playertrackinglistener_getplayertype": ".getPlayerType()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/listeners/PlayerTrackingListener.java:L142 | neighbors=[PlayerTrackingListener, .onDisconnect(), .onServerConnected()]
- "listeners_playertrackinglistener_playertrackinglistener_ondisconnect": ".onDisconnect()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/listeners/PlayerTrackingListener.java:L58 | neighbors=[PlayerTrackingListener, .getPlayerType(), .sendPlayerUpdate()]
- "listeners_playertrackinglistener_playertrackinglistener_onserverconnected": ".onServerConnected()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/listeners/PlayerTrackingListener.java:L28 | neighbors=[PlayerTrackingListener, .getPlayerType(), .sendPlayerUpdate()]
- "login_bharatlogin_bharatlogin_getauthfallbackservers": ".getAuthFallbackServers()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2386 | neighbors=[BharatLogin, .findAuthFallbackServer(), .getMap()]
- "login_bharatlogin_bharatlogin_isauthfallbackenabled": ".isAuthFallbackEnabled()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2379 | neighbors=[BharatLogin, .findAuthFallbackServer(), .getMap()]
- "login_bharatlogin_bharatlogin_onchat": ".onChat()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1866 | neighbors=[BharatLogin, .getPlayer(), .isPlayerInLimbo()]
- "login_bharatlogin_bharatlogin_ontabcomplete": ".onTabComplete()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1874 | neighbors=[BharatLogin, .getPlayer(), .isPlayerInLimbo()]
- "login_bharatlogin_bharatlogin_stopownerheartbeat": ".stopOwnerHeartbeat()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2265 | neighbors=[BharatLogin, .onPlayerDisconnect(), .startOwnerHeartbeat()]
- "login_bharatlogin_bharatlogin_updatecurrentgameplayserver": ".updateCurrentGameplayServer()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1729 | neighbors=[BharatLogin, .onServerConnected(), .isGraceEligibleServer()]
- "managers_inventorymanager_inventorymanager_clickonkititem": ".clickOnKitItem()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L224 | neighbors=[InventoryManager, .clickInventory(), .openInventory()]
- "managers_inventorymanager_inventorymanager_clickonopeninventoryitem": ".clickOnOpenInventoryItem()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L276 | neighbors=[InventoryManager, .clickInventory(), .openInventory()]
- "managers_kitsmanager_kitsmanager_deletekit": ".deleteKit()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitsManager.java:L136 | neighbors=[KitsManager, .getKitByName(), .removeKit()]
- "managers_kitsmanager_kitsmanager_executeaction": ".executeAction()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitsManager.java:L385 | neighbors=[KitsManager, .giveKit(), .sendKitActions()]
- "managers_kitsmanager_kitsmanager_sendkitactions": ".sendKitActions()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/KitsManager.java:L420 | neighbors=[KitsManager, .giveKit(), .executeAction()]
- "managers_messagerouter_messagerouter_routereply": ".routeReply()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L312 | neighbors=[MessageRouter, .routePrivateMessage(), .sendChat()]
- "managers_messagerouter_messagerouter_sendactionbarandchat": ".sendActionBarAndChat()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L357 | neighbors=[MessageRouter, .sendActionBar(), .sendChat()]
- "managers_playercachemanager_playercachemanager_starttask": ".startTask()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/PlayerCacheManager.java:L47 | neighbors=[PlayerCacheManager, .PlayerCacheManager(), .updateCache()]
- "managers_playerdatamanager_playerdatamanager_addplayer": ".addPlayer()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L35 | neighbors=[PlayerDataManager, .getPlayer(), .manageJoin()]
- "managers_playerdatamanager_playerdatamanager_getplayerbyname": ".getPlayerByName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L64 | neighbors=[PlayerDataManager, .getPlayerUUID(), .resetKitForPlayer()]
- "managers_playerdatamanager_playerdatamanager_manageleave": ".manageLeave()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L230 | neighbors=[PlayerDataManager, .getPlayer(), .removePlayer()]
- "managers_playerdatamanager_playerdatamanager_resetkitforplayer": ".resetKitForPlayer()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L139 | neighbors=[PlayerDataManager, .getPlayer(), .getPlayerByName()]
- "managers_updatecheckermanager": "UpdateCheckerManager.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/UpdateCheckerManager.java:L1 | neighbors=[UpdateCheckerManager, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "managers_verifymanager_verifymanager_verify": ".verify()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/VerifyManager.java:L42 | neighbors=[VerifyManager, .verifyInventory(), .verifyKit()]
- "managers_verifymanager_verifymanager_verifyinventory": ".verifyInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/VerifyManager.java:L123 | neighbors=[VerifyManager, .verify(), .verifyItem()]
- "managers_verifymanager_verifymanager_verifyitem": ".verifyItem()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/VerifyManager.java:L172 | neighbors=[VerifyManager, .verifyInventory(), .verifyKit()]
- "messages_backendmessagesender_backendmessagesender_broadcastmessage": ".broadcastMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L65 | neighbors=[BackendMessageSender, .sendMessage(), .broadcastMessages()]
- "messages_messagemanager": "MessageManager.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageManager.java:L1 | neighbors=[MessageManager, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "messages_messagemanager_messagemanager_initializedefaultmessages": ".initializeDefaultMessages()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/messages/MessageManager.java:L33 | neighbors=[MessageManager, .clearMessages(), .MessageManager()]
- "messages_messagesender": "MessageSender.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/MessageSender.java:L1 | neighbors=[MessageSender, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "model_bounty": "Bounty.java" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Bounty.java:L1 | neighbors=[Bounty, 756b8cd docs: add comprehensive documen…, 85d4ed9 Add Data Import/Export feature]
- "model_coinflipstatus": "CoinFlipStatus.java" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/model/CoinFlipStatus.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, 85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…]
- "model_contract": "Contract.java" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/Contract.java:L1 | neighbors=[Contract, 756b8cd docs: add comprehensive documen…, 85d4ed9 Add Data Import/Export feature]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-042.json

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
