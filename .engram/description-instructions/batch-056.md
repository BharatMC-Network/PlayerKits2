# Node Description Batch 57 of 120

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

- "jobs_commandjobmanager_commandjobmanager_executeinstantcommandforplayer": ".executeInstantCommandForPlayer()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L870 | neighbors=[CommandJobManager, .executeCommand()]
- "jobs_commandjobmanager_commandjobmanager_extractvoteid": ".extractVoteId()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1219 | neighbors=[CommandJobManager, .buildSuccessMessageKey()]
- "jobs_commandjobmanager_commandjobmanager_getonlineplayersdata": ".getOnlinePlayersData()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L934 | neighbors=[CommandJobManager, .fetchAndProcessJobs()]
- "jobs_commandjobmanager_commandjobmanager_getqueuedjobscountforplayer": ".getQueuedJobsCountForPlayer()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1001 | neighbors=[CommandJobManager, .getJob()]
- "jobs_commandjobmanager_commandjobmanager_processannouncementnotification": ".processAnnouncementNotification()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L1027 | neighbors=[CommandJobManager, .processBroadcastAnnouncement()]
- "jobs_commandjobmanager_commandjobmanager_processchangelognotification": ".processChangelogNotification()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L1103 | neighbors=[CommandJobManager, .processBroadcastAnnouncement()]
- "jobs_commandjobmanager_commandjobmanager_processmilestone": ".processMilestone()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L810 | neighbors=[CommandJobManager, .processBroadcastAnnouncement()]
- "jobs_commandjobmanager_commandjobmanager_processpackagereceived": ".processPackageReceived()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L830 | neighbors=[CommandJobManager, .processBroadcastAnnouncement()]
- "jobs_commandjobmanager_commandjobmanager_processserverevent": ".processServerEvent()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L793 | neighbors=[CommandJobManager, .processBroadcastAnnouncement()]
- "jobs_commandjobmanager_commandjobmanager_routebroadcasttoallservers": ".routeBroadcastToAllServers()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L390 | neighbors=[CommandJobManager, .executeCommandOnServer()]
- "jobs_commandjobmanager_commandjobmanager_safeparseint": ".safeParseInt()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1177 | neighbors=[CommandJobManager, .executeCommand()]
- "jobs_commandjobmanager_commandjobmanager_sanitizecommand": ".sanitizeCommand()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1118 | neighbors=[CommandJobManager, .executeCommand()]
- "jobs_commandjobmanager_commandjobmanager_sanitizeplayername": ".sanitizePlayerName()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1145 | neighbors=[CommandJobManager, .executeCommand()]
- "jobs_commandjobmanager_commandjobmanager_sendbroadcastmessagetoserver": ".sendBroadcastMessageToServer()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L699 | neighbors=[CommandJobManager, .routeBroadcastToRegisteredServers()]
- "jobs_commandjobmanager_commandjobmanager_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1189 | neighbors=[CommandJobManager, .getJob()]
- "jobs_commandjobmanager_offlineplayerjob_getqueuedtime": ".getQueuedTime()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1026 | neighbors=[.cleanupOldOfflineJobs(), OfflinePlayerJob]
- "jobs_commandjobmanager_offlineplayerjob_incrementretry": ".incrementRetry()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1028 | neighbors=[.onPlayerJoin(), OfflinePlayerJob]
- "jobs_commandjobmanager_playerdata": "PlayerData" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L921 | neighbors=[CommandJobManager.java, .PlayerData()]
- "kitintegrationmanager": "KitIntegrationManager" | kind=code-symbol | neighbors=[BharatSync.java, BharatSync]
- "kitsconfigmanager": "KitsConfigManager" | kind=code-symbol | neighbors=[ConfigsManager, MigrationManager.java]
- "lang_langmanager_langmanager_exportresource": ".exportResource()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L167 | neighbors=[LangManager, .load()]
- "lang_langmanager_langmanager_flatten": ".flatten()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L151 | neighbors=[LangManager, .load()]
- "lang_langmanager_langmanager_get": ".get()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L101 | neighbors=[LangManager, .leg()]
- "lang_langmanager_langmanager_langmanager": ".LangManager()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L38 | neighbors=[LangManager, .resolveLang()]
- "lang_langmanager_langmanager_raw": ".raw()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L111 | neighbors=[LangManager, .leg()]
- "lang_langmanager_langmanager_reload": ".reload()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L83 | neighbors=[LangManager, .load()]
- "langmanager": "LangManager" | kind=code-symbol | neighbors=[BharatMCSocial.java, BharatMCSocial]
- "listener_combatlistener_combatlistener_asplayer": ".asPlayer()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/CombatListener.java:L59 | neighbors=[CombatListener, .onDamage()]
- "listener_combatlistener_combatlistener_ondeath": ".onDeath()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/listener/CombatListener.java:L34 | neighbors=[CombatListener, .key()]
- "listener_guilistener_guilistener_handleconfirmclick": ".handleConfirmClick()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/listener/GuiListener.java:L108 | neighbors=[GuiListener, .onInventoryClick()]
- "listener_guilistener_guilistener_handlemainclick": ".handleMainClick()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/listener/GuiListener.java:L61 | neighbors=[GuiListener, .onInventoryClick()]
- "listeners_donationwebhooklistener_donationwebhooklistener_onservercommand": ".onServerCommand()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/listeners/DonationWebhookListener.java:L25 | neighbors=[DonationWebhookListener, .processDonationWebhook()]
- "listeners_donationwebhooklistener_donationwebhooklistener_processdonationwebhook": ".processDonationWebhook()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/listeners/DonationWebhookListener.java:L47 | neighbors=[DonationWebhookListener, .onServerCommand()]
- "listeners_playertrackinglistener_playertrackinglistener_generatesessionid": ".generateSessionId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/listeners/PlayerTrackingListener.java:L273 | neighbors=[PlayerTrackingListener, .sendPlayerUpdate()]
- "llama": "Llama" | kind=code-symbol | neighbors=[PinataManager.java, PinataManager]
- "login_bharatlogin_bharatlogin_capturetolimbo": ".captureToLimbo()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1491 | neighbors=[BharatLogin, .getLimboServerName()]
- "login_bharatlogin_bharatlogin_oncommandexecute": ".onCommandExecute()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1725 | neighbors=[BharatLogin, .isPlayerInLimbo()]
- "login_bharatlogin_bharatlogin_onprelogin": ".onPreLogin()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L516 | neighbors=[BharatLogin, .doPreLogin()]
- "login_bharatlogin_bharatlogin_onproxyping": ".onProxyPing()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1129 | neighbors=[BharatLogin, .debug()]
- "login_bharatlogin_bharatlogin_publishimmediatedisconnect": ".publishImmediateDisconnect()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L2411 | neighbors=[BharatLogin, .debug()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-056.json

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
