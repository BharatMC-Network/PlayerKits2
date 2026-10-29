# Node Description Batch 94 of 206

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

- "listeners_pearlcooldownlistener_pearlcooldownlistener_clearcooldown": ".clearCooldown()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/PearlCooldownListener.java:L64 | neighbors=[PearlCooldownListener, .onQuit()]
- "listeners_pearlcooldownlistener_pearlcooldownlistener_onquit": ".onQuit()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/PearlCooldownListener.java:L59 | neighbors=[PearlCooldownListener, .clearCooldown()]
- "listeners_pearlpedalhandler_pearlpedalhandler_cleanup": ".cleanup()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L414 | neighbors=[PearlPedalHandler, .applyCooldown()]
- "listeners_pearlpedalhandler_pearlpedalhandler_clearcooldown": ".clearCooldown()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L384 | neighbors=[PearlPedalHandler, .onPearlTeleport()]
- "listeners_pearlpedalhandler_pearlpedalhandler_iscooldownactive": ".isCooldownActive()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L375 | neighbors=[PearlPedalHandler, .onInteract()]
- "listeners_pearlpedalhandler_pearlpedalhandler_isdoublefire": ".isDoubleFire()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L396 | neighbors=[PearlPedalHandler, .onInteract()]
- "listeners_pearlpedalhandler_pearlpedalhandler_isinfinite": ".isInfinite()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L352 | neighbors=[PearlPedalHandler, .reserveUse()]
- "listeners_pearlpedalhandler_pearlpedalhandler_legacy": ".legacy()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L474 | neighbors=[PearlPedalHandler, .sendCooldown()]
- "listeners_pearlpedalhandler_pearlpedalhandler_lock": ".lock()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L401 | neighbors=[PearlPedalHandler, .onInteract()]
- "listeners_pearlpedalhandler_pearlpedalhandler_oninventoryclose": ".onInventoryClose()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L232 | neighbors=[PearlPedalHandler, .syncInventory()]
- "listeners_pearlpedalhandler_pearlpedalhandler_readhand": ".readHand()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L445 | neighbors=[PearlPedalHandler, .refundUse()]
- "listeners_pearlpedalhandler_pearlpedalhandler_runonplayer": ".runOnPlayer()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L434 | neighbors=[PearlPedalHandler, .syncInventory()]
- "listeners_pearlpedalhandler_pearlpedalhandler_tagprojectile": ".tagProjectile()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L438 | neighbors=[PearlPedalHandler, .onProjectileLaunch()]
- "listeners_pearlpedalhandler_useresult_allowed": ".allowed()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L487 | neighbors=[.reserveUse(), UseResult]
- "listeners_pearlpedalhandler_useresult_denied": ".denied()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L491 | neighbors=[.reserveUse(), UseResult]
- "listeners_playerconnectionlistener_playerconnectionlistener_onplayerauthenticated": ".onPlayerAuthenticated()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/PlayerConnectionListener.java:L77 | neighbors=[PlayerConnectionListener, .handleAuthenticatedJoin()]
- "listeners_playerconnectionlistener_playerconnectionlistener_onplayerjoin": ".onPlayerJoin()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/PlayerConnectionListener.java:L24 | neighbors=[PlayerConnectionListener, .handleAuthenticatedJoin()]
- "listeners_playerconnectionlistener_playerconnectionlistener_resetplayerstate": ".resetPlayerState()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/PlayerConnectionListener.java:L180 | neighbors=[PlayerConnectionListener, .handleAuthenticatedJoin()]
- "listeners_playertrackinglistener_playertrackinglistener_generatesessionid": ".generateSessionId()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/listeners/PlayerTrackingListener.java:L273 | neighbors=[PlayerTrackingListener, .sendPlayerUpdate()]
- "listeners_settingslistener_settingslistener_broadcastsync": ".broadcastSync()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/SettingsListener.java:L53 | neighbors=[SettingsListener, .onClick()]
- "listeners_settingslistener_settingslistener_onclick": ".onClick()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/SettingsListener.java:L14 | neighbors=[SettingsListener, .broadcastSync()]
- "listeners_toolabilitylistener_toolabilitylistener_cantill": ".canTill()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ToolAbilityListener.java:L283 | neighbors=[ToolAbilityListener, .handleCultivate()]
- "listeners_toolabilitylistener_toolabilitylistener_plane": ".plane()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/ToolAbilityListener.java:L116 | neighbors=[ToolAbilityListener, .breakHyperBlocks()]
- "listeners_voidlistener_voidlistener_playsoundandmessage": ".playSoundAndMessage()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/VoidListener.java:L97 | neighbors=[VoidListener, .onVoidFall()]
- "llama": "Llama" | kind=code-symbol | neighbors=[PinataManager.java, PinataManager]
- "lobby_lobbylistener_lobbylistener_onbreak": ".onBreak()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/lobby/LobbyListener.java:L96 | neighbors=[LobbyListener, .isLobby()]
- "lobby_lobbylistener_lobbylistener_ondamage": ".onDamage()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/lobby/LobbyListener.java:L85 | neighbors=[LobbyListener, .isLobby()]
- "lobby_lobbylistener_lobbylistener_onhunger": ".onHunger()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/lobby/LobbyListener.java:L90 | neighbors=[LobbyListener, .isLobby()]
- "lobby_lobbylistener_lobbylistener_onplace": ".onPlace()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/lobby/LobbyListener.java:L101 | neighbors=[LobbyListener, .isLobby()]
- "login_bharatlogin_bharatlogin_capturetolimbo": ".captureToLimbo()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1445 | neighbors=[BharatLogin, .getLimboServerName()]
- "login_bharatlogin_bharatlogin_oncommandexecute": ".onCommandExecute()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1679 | neighbors=[BharatLogin, .isPlayerInLimbo()]
- "login_bharatlogin_bharatlogin_onprelogin": ".onPreLogin()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L470 | neighbors=[BharatLogin, .doPreLogin()]
- "login_bharatlogin_bharatlogin_onproxyping": ".onProxyPing()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1083 | neighbors=[BharatLogin, .debug()]
- "login_bharatlogin_bharatlogin_publishimmediatedisconnect": ".publishImmediateDisconnect()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2355 | neighbors=[BharatLogin, .debug()]
- "login_bharatlogin_bharatlogin_queryashcon": ".queryAshcon()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L830 | neighbors=[BharatLogin, .fetchPremiumUUID()]
- "login_bharatlogin_bharatlogin_querymojangapi": ".queryMojangAPI()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L869 | neighbors=[BharatLogin, .fetchPremiumUUID()]
- "login_bharatlogin_bharatlogin_queryplayerdb": ".queryPlayerDB()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L911 | neighbors=[BharatLogin, .fetchPremiumUUID()]
- "login_bharatlogin_bharatlogin_setdebugmode": ".setDebugMode()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L425 | neighbors=[BharatLogin, .loadConfig()]
- "manager_afkmanager_afkmanager_onbreak": ".onBreak()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AFKManager.java:L68 | neighbors=[AFKManager, .updateActivity()]
- "manager_afkmanager_afkmanager_onchat": ".onChat()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AFKManager.java:L48 | neighbors=[AFKManager, .updateActivity()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-093.json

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
