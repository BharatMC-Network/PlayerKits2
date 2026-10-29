# Node Description Batch 62 of 206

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

- "listeners_killeffectlistener_killeffectlistener_ondeath": ".onDeath()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/KillEffectListener.java:L18 | neighbors=[KillEffectListener, .applyKillEffect(), .getKillMessage()]
- "listeners_otherlistener_otherlistener": "OtherListener" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/listeners/OtherListener.java:L10 | neighbors=[OtherListener.java, Listener, .fireworkDamage()]
- "listeners_pearlpedalhandler_flightstate": "FlightState" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L512 | neighbors=[PearlPedalHandler.java, EquipmentSlot, .FlightState()]
- "listeners_pearlpedalhandler_pearlpedalhandler_applycooldown": ".applyCooldown()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L367 | neighbors=[PearlPedalHandler, .cleanup(), .onProjectileLaunch()]
- "listeners_pearlpedalhandler_pearlpedalhandler_findpearl": ".findPearl()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L457 | neighbors=[PearlPedalHandler, .isPearlPedal(), .refundUse()]
- "listeners_pearlpedalhandler_pearlpedalhandler_onanvil": ".onAnvil()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L252 | neighbors=[PearlPedalHandler, .isPearlPedal(), .syncInventory()]
- "listeners_pearlpedalhandler_pearlpedalhandler_oncraft": ".onCraft()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L239 | neighbors=[PearlPedalHandler, .isPearlPedal(), .syncInventory()]
- "listeners_pearlpedalhandler_pearlpedalhandler_onentityinteract": ".onEntityInteract()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L264 | neighbors=[PearlPedalHandler, .isPearlPedal(), .syncInventory()]
- "listeners_pearlpedalhandler_pearlpedalhandler_sendcooldown": ".sendCooldown()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L388 | neighbors=[PearlPedalHandler, .onInteract(), .legacy()]
- "listeners_pearlpedalhandler_pearlpedalhandler_valueordefault": ".valueOrDefault()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L470 | neighbors=[PearlPedalHandler, .refundUse(), .reserveUse()]
- "listeners_pearlpedalhandler_pearlpedalhandler_writehand": ".writeHand()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L449 | neighbors=[PearlPedalHandler, .refundUse(), .reserveUse()]
- "listeners_pearlpedalhandler_pendingthrow": "PendingThrow" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L496 | neighbors=[PearlPedalHandler.java, EquipmentSlot, .PendingThrow()]
- "listeners_playertrackinglistener_playertrackinglistener_getplayertype": ".getPlayerType()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/listeners/PlayerTrackingListener.java:L135 | neighbors=[PlayerTrackingListener, .onDisconnect(), .onServerConnected()]
- "listeners_playertrackinglistener_playertrackinglistener_ondisconnect": ".onDisconnect()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/listeners/PlayerTrackingListener.java:L57 | neighbors=[PlayerTrackingListener, .getPlayerType(), .sendPlayerUpdate()]
- "listeners_playertrackinglistener_playertrackinglistener_onserverconnected": ".onServerConnected()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/listeners/PlayerTrackingListener.java:L27 | neighbors=[PlayerTrackingListener, .getPlayerType(), .sendPlayerUpdate()]
- "listeners_serverswitchlistener": "ServerSwitchListener.java" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/listeners/ServerSwitchListener.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, CommandJobManager, ServerSwitchListener]
- "listeners_toolabilitylistener_toolabilitylistener_islog": ".isLog()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ToolAbilityListener.java:L326 | neighbors=[ToolAbilityListener, .breakTree(), .onBlockBreak()]
- "listeners_toolabilitylistener_toolabilitylistener_oninteract": ".onInteract()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ToolAbilityListener.java:L48 | neighbors=[ToolAbilityListener, .handleCropHarvest(), .handleCultivate()]
- "listeners_toolabilitylistener_toolabilitylistener_removeone": ".removeOne()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ToolAbilityListener.java:L259 | neighbors=[ToolAbilityListener, .handleCultivate(), .replant()]
- "listeners_toolabilitylistener_toolabilitylistener_seedforcrop": ".seedForCrop()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ToolAbilityListener.java:L307 | neighbors=[ToolAbilityListener, .isFullyGrownCrop(), .replant()]
- "listeners_toolabilitylistener_toolabilitylistener_seedinhands": ".seedInHands()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ToolAbilityListener.java:L274 | neighbors=[ToolAbilityListener, .handleCultivate(), .cropForSeed()]
- "listeners_voidlistener_voidlistener_issafeblock": ".isSafeBlock()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/VoidListener.java:L144 | neighbors=[VoidListener, .findSafeLocation(), .searchRadius()]
- "listeners_voidlistener_voidlistener_onvoidfall": ".onVoidFall()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/VoidListener.java:L23 | neighbors=[VoidListener, .findSafeLocation(), .playSoundAndMessage()]
- "listeners_voidlistener_voidlistener_searchradius": ".searchRadius()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/VoidListener.java:L128 | neighbors=[VoidListener, .findSafeLocation(), .isSafeBlock()]
- "lobby_lobbylistener_lobbylistener_handleauthenticatedjoin": ".handleAuthenticatedJoin()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/lobby/LobbyListener.java:L65 | neighbors=[LobbyListener, .onJoin(), .onPlayerAuthenticated()]
- "lobby_lobbylistener_lobbylistener_onjoin": ".onJoin()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/lobby/LobbyListener.java:L31 | neighbors=[LobbyListener, .handleAuthenticatedJoin(), .isLobby()]
- "lobby_lobbylistener_lobbylistener_onplayerauthenticated": ".onPlayerAuthenticated()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/lobby/LobbyListener.java:L59 | neighbors=[LobbyListener, .handleAuthenticatedJoin(), .isLobby()]
- "login_bharatlogin_bharatlogin_getauthfallbackservers": ".getAuthFallbackServers()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2192 | neighbors=[BharatLogin, .findAuthFallbackServer(), .getMap()]
- "login_bharatlogin_bharatlogin_isauthfallbackenabled": ".isAuthFallbackEnabled()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2185 | neighbors=[BharatLogin, .findAuthFallbackServer(), .getMap()]
- "login_bharatlogin_bharatlogin_isdebugenabled": ".isDebugEnabled()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2223 | neighbors=[BharatLogin, .debug(), .onProxyInitialize()]
- "login_bharatlogin_bharatlogin_loadconfig": ".loadConfig()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L372 | neighbors=[BharatLogin, .onProxyInitialize(), .setDebugMode()]
- "login_bharatlogin_bharatlogin_onchat": ".onChat()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1663 | neighbors=[BharatLogin, .getPlayer(), .isPlayerInLimbo()]
- "login_bharatlogin_bharatlogin_ontabcomplete": ".onTabComplete()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1671 | neighbors=[BharatLogin, .getPlayer(), .isPlayerInLimbo()]
- "login_bharatlogin_bharatlogin_stopownerheartbeat": ".stopOwnerHeartbeat()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2071 | neighbors=[BharatLogin, .onPlayerDisconnect(), .startOwnerHeartbeat()]
- "manager_blackmarketmanager_blackmarketmanager_finalizeauction": ".finalizeAuction()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/BlackMarketManager.java:L155 | neighbors=[BlackMarketManager, .placeBid(), .startExpirationTask()]
- "manager_blackmarketmanager_blackmarketmanager_startexpirationtask": ".startExpirationTask()" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/BlackMarketManager.java:L209 | neighbors=[BlackMarketManager, .BlackMarketManager(), .finalizeAuction()]
- "manager_chatcolormanager_chatcolormanager_discoverpermissions": ".discoverPermissions()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ChatColorManager.java:L62 | neighbors=[ChatColorManager, .ChatColorManager(), .registerFromSection()]
- "manager_combatmanager_combatmanager_clearfakeblocks": ".clearFakeBlocks()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CombatManager.java:L220 | neighbors=[CombatManager, .startTask(), .untagGlobally()]
- "manager_combatmanager_combatmanager_combatmanager": ".CombatManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CombatManager.java:L45 | neighbors=[CombatManager, .loadConfig(), .startTask()]
- "manager_combatmanager_combatmanager_loadconfig": ".loadConfig()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CombatManager.java:L56 | neighbors=[CombatManager, .CombatManager(), .reload()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-061.json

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
