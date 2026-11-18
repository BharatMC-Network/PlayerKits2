# Node Description Batch 92 of 127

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

- "listener_playerlistener_playerlistener_playerlistener": ".PlayerListener()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/PlayerListener.java:L14 | neighbors=[PlayerListener]
- "listeners_diagnosticdisconnectlistener_diagnosticdisconnectlistener_diagnosticdisconnectlistener": ".DiagnosticDisconnectListener()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/listeners/DiagnosticDisconnectListener.java:L11 | neighbors=[DiagnosticDisconnectListener]
- "listeners_diagnosticdisconnectlistener_diagnosticdisconnectlistener_ondisconnectearly": ".onDisconnectEarly()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/listeners/DiagnosticDisconnectListener.java:L15 | neighbors=[DiagnosticDisconnectListener]
- "listeners_diagnosticdisconnectlistener_diagnosticdisconnectlistener_ondisconnectlate": ".onDisconnectLate()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/listeners/DiagnosticDisconnectListener.java:L23 | neighbors=[DiagnosticDisconnectListener]
- "listeners_donationwebhooklistener_donationwebhooklistener_donationwebhooklistener": ".DonationWebhookListener()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/listeners/DonationWebhookListener.java:L17 | neighbors=[DonationWebhookListener]
- "listeners_inventoryeditlistener_inventoryeditlistener_clickinventory": ".clickInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/listeners/InventoryEditListener.java:L38 | neighbors=[InventoryEditListener]
- "listeners_inventoryeditlistener_inventoryeditlistener_closeinventory": ".closeInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/listeners/InventoryEditListener.java:L24 | neighbors=[InventoryEditListener]
- "listeners_inventoryeditlistener_inventoryeditlistener_inventoryeditlistener": ".InventoryEditListener()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/listeners/InventoryEditListener.java:L21 | neighbors=[InventoryEditListener]
- "listeners_inventoryeditlistener_inventoryeditlistener_onchat": ".onChat()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/listeners/InventoryEditListener.java:L72 | neighbors=[InventoryEditListener]
- "listeners_otherlistener_otherlistener_fireworkdamage": ".fireworkDamage()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/listeners/OtherListener.java:L12 | neighbors=[OtherListener]
- "listeners_playerconnectionlistener_playerconnectionlistener_ondisconnect": ".onDisconnect()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/listeners/PlayerConnectionListener.java:L137 | neighbors=[PlayerConnectionListener]
- "listeners_playerconnectionlistener_playerconnectionlistener_onpostlogin": ".onPostLogin()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/listeners/PlayerConnectionListener.java:L60 | neighbors=[PlayerConnectionListener]
- "listeners_playerconnectionlistener_playerconnectionlistener_onserverswitch": ".onServerSwitch()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/listeners/PlayerConnectionListener.java:L126 | neighbors=[PlayerConnectionListener]
- "listeners_playerconnectionlistener_playerconnectionlistener_playerconnectionlistener": ".PlayerConnectionListener()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/listeners/PlayerConnectionListener.java:L48 | neighbors=[PlayerConnectionListener]
- "listeners_playerjoinlistener_playerjoinlistener_isapicallallowed": ".isApiCallAllowed()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/listeners/PlayerJoinListener.java:L72 | neighbors=[PlayerJoinListener]
- "listeners_playerjoinlistener_playerjoinlistener_onplayerjoin": ".onPlayerJoin()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/listeners/PlayerJoinListener.java:L34 | neighbors=[PlayerJoinListener]
- "listeners_playerjoinlistener_playerjoinlistener_onplayerquit": ".onPlayerQuit()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/listeners/PlayerJoinListener.java:L49 | neighbors=[PlayerJoinListener]
- "listeners_playerjoinlistener_playerjoinlistener_playerjoinlistener": ".PlayerJoinListener()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/listeners/PlayerJoinListener.java:L28 | neighbors=[PlayerJoinListener]
- "listeners_playerlistener_playerlistener_clickinventory": ".clickInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/listeners/PlayerListener.java:L48 | neighbors=[PlayerListener]
- "listeners_playerlistener_playerlistener_closeinventory": ".closeInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/listeners/PlayerListener.java:L42 | neighbors=[PlayerListener]
- "listeners_playerlistener_playerlistener_onjoin": ".onJoin()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/listeners/PlayerListener.java:L24 | neighbors=[PlayerListener]
- "listeners_playerlistener_playerlistener_onleave": ".onLeave()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/listeners/PlayerListener.java:L37 | neighbors=[PlayerListener]
- "listeners_playerlistener_playerlistener_playerlistener": ".PlayerListener()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/listeners/PlayerListener.java:L20 | neighbors=[PlayerListener]
- "listeners_playertrackinglistener_playertrackinglistener_playertrackinglistener": ".PlayerTrackingListener()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/listeners/PlayerTrackingListener.java:L24 | neighbors=[PlayerTrackingListener]
- "listeners_serverswitchlistener_serverswitchlistener_onpluginmessage": ".onPluginMessage()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/listeners/ServerSwitchListener.java:L64 | neighbors=[ServerSwitchListener]
- "listeners_serverswitchlistener_serverswitchlistener_onserverpostconnect": ".onServerPostConnect()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/listeners/ServerSwitchListener.java:L24 | neighbors=[ServerSwitchListener]
- "listeners_serverswitchlistener_serverswitchlistener_serverswitchlistener": ".ServerSwitchListener()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/listeners/ServerSwitchListener.java:L19 | neighbors=[ServerSwitchListener]
- "listeners_voteremindermanager_voteremindermanager_onplayerjoin": ".onPlayerJoin()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/listeners/VoteReminderManager.java:L20 | neighbors=[VoteReminderManager]
- "listeners_voteremindermanager_voteremindermanager_triggerreminder": ".triggerReminder()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/listeners/VoteReminderManager.java:L42 | neighbors=[VoteReminderManager]
- "listeners_voteremindermanager_voteremindermanager_voteremindermanager": ".VoteReminderManager()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/listeners/VoteReminderManager.java:L16 | neighbors=[VoteReminderManager]
- "login_bharatlogin_bharatlogin_bharatlogin": ".BharatLogin()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L191 | neighbors=[BharatLogin]
- "login_bharatlogin_bharatlogin_getauthpresentationmanager": ".getAuthPresentationManager()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2592 | neighbors=[BharatLogin]
- "login_bharatlogin_bharatlogin_getconnectioncontext": ".getConnectionContext()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2412 | neighbors=[BharatLogin]
- "login_bharatlogin_bharatlogin_onplayersettings": ".onPlayerSettings()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1861 | neighbors=[BharatLogin]
- "login_bharatlogin_bharatlogin_onproxyshutdown": ".onProxyShutdown()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L345 | neighbors=[BharatLogin]
- "managers_dependencymanager_dependencymanager_dependencymanager": ".DependencyManager()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/DependencyManager.java:L16 | neighbors=[DependencyManager]
- "managers_dependencymanager_dependencymanager_getvaulteconomy": ".getVaultEconomy()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/DependencyManager.java:L40 | neighbors=[DependencyManager]
- "managers_dependencymanager_dependencymanager_ispaper": ".isPaper()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/DependencyManager.java:L44 | neighbors=[DependencyManager]
- "managers_dependencymanager_dependencymanager_isplaceholderapi": ".isPlaceholderAPI()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/DependencyManager.java:L36 | neighbors=[DependencyManager]
- "managers_friendmanager_friendmanager_friendmanager": ".FriendManager()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/FriendManager.java:L22 | neighbors=[FriendManager]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-091.json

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
