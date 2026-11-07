# Node Description Batch 44 of 118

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

- "ajneb97_maincommand_maincommand_verify": ".verify()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/MainCommand.java:L138 | neighbors=[MainCommand, .onCommand()]
- "ajneb97_playerkits2_playerkits2_registercommands": ".registerCommands()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L96 | neighbors=[PlayerKits2, .onEnable()]
- "ajneb97_playerkits2_playerkits2_registerevents": ".registerEvents()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L100 | neighbors=[PlayerKits2, .onEnable()]
- "ajneb97_playerkits2_playerkits2_reloadplayerdatasavetask": ".reloadPlayerDataSaveTask()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L107 | neighbors=[PlayerKits2, .onEnable()]
- "ajneb97_playerkits2_playerkits2_setprefix": ".setPrefix()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L115 | neighbors=[PlayerKits2, .onEnable()]
- "ajneb97_playerkits2_playerkits2_setversion": ".setVersion()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L119 | neighbors=[PlayerKits2, .onEnable()]
- "ajneb97_playerkits2_playerkits2_updatemessage": ".updateMessage()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L221 | neighbors=[PlayerKits2, .onEnable()]
- "antivpn_antivpnmanager_antivpnmanager_downloadcidrs": ".downloadCidrs()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/antivpn/AntiVpnManager.java:L359 | neighbors=[AntiVpnManager, .fetchCloudflareRangesAsync()]
- "antivpn_antivpnmanager_antivpnmanager_getmap": ".getMap()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/antivpn/AntiVpnManager.java:L377 | neighbors=[AntiVpnManager, .load()]
- "antivpn_antivpnmanager_antivpnmanager_isexempt": ".isExempt()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/antivpn/AntiVpnManager.java:L198 | neighbors=[AntiVpnManager, .matches()]
- "antivpn_antivpnmanager_antivpnmanager_isvpnorproxy": ".isVpnOrProxy()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/antivpn/AntiVpnManager.java:L294 | neighbors=[AntiVpnManager, .isRegistrationVpnBlocked()]
- "antivpn_antivpnmanager_antivpnmanager_reload": ".reload()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/antivpn/AntiVpnManager.java:L164 | neighbors=[AntiVpnManager, .load()]
- "api_bharatloginproviderimpl_bharatloginproviderimpl_getofflineuuid": ".getOfflineUUID()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProviderImpl.java:L99 | neighbors=[BharatLoginProviderImpl, .getPlayerUUID()]
- "api_bharatloginproviderimpl_bharatloginproviderimpl_getplayeruuid": ".getPlayerUUID()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProviderImpl.java:L119 | neighbors=[BharatLoginProviderImpl, .getOfflineUUID()]
- "api_bharatloginproviderimpl_bharatloginproviderimpl_isauthenticated": ".isAuthenticated()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProviderImpl.java:L19 | neighbors=[BharatLoginProviderImpl, .hasActiveSession()]
- "api_bharatloginproviderimpl_bharatloginproviderimpl_isonlinenetworkwide": ".isOnlineNetworkWide()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProviderImpl.java:L124 | neighbors=[BharatLoginProviderImpl, .hasActiveSession()]
- "api_bharatloginproviderimpl_bharatloginproviderimpl_runredis": ".runRedis()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProviderImpl.java:L136 | neighbors=[BharatLoginProviderImpl, .withRedis()]
- "api_bharatloginproviderimpl_bharatloginproviderimpl_withredis": ".withRedis()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProviderImpl.java:L129 | neighbors=[BharatLoginProviderImpl, .runRedis()]
- "api_socialapiclient_socialapiclient_acceptfriendrequest": ".acceptFriendRequest()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L166 | neighbors=[SocialApiClient, .post()]
- "api_socialapiclient_socialapiclient_blockplayer": ".blockPlayer()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L216 | neighbors=[SocialApiClient, .post()]
- "api_socialapiclient_socialapiclient_declinefriendrequest": ".declineFriendRequest()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L175 | neighbors=[SocialApiClient, .post()]
- "api_socialapiclient_socialapiclient_fetchpublickeys": ".fetchPublicKeys()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L59 | neighbors=[SocialApiClient, .get()]
- "api_socialapiclient_socialapiclient_generatelinkcode": ".generateLinkCode()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L357 | neighbors=[SocialApiClient, .post()]
- "api_socialapiclient_socialapiclient_getallplayernames": ".getAllPlayerNames()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L302 | neighbors=[SocialApiClient, .get()]
- "api_socialapiclient_socialapiclient_getblocklist": ".getBlockList()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L231 | neighbors=[SocialApiClient, .get()]
- "api_socialapiclient_socialapiclient_getfriendlist": ".getFriendList()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L190 | neighbors=[SocialApiClient, .get()]
- "api_socialapiclient_socialapiclient_getpendingrequests": ".getPendingRequests()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L202 | neighbors=[SocialApiClient, .get()]
- "api_socialapiclient_socialapiclient_getplayerstatus": ".getPlayerStatus()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L245 | neighbors=[SocialApiClient, .get()]
- "api_socialapiclient_socialapiclient_getunreadmailcount": ".getUnreadMailCount()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L142 | neighbors=[SocialApiClient, .get()]
- "api_socialapiclient_socialapiclient_ispurged": ".isPurged()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L288 | neighbors=[SocialApiClient, .get()]
- "api_socialapiclient_socialapiclient_removefriend": ".removeFriend()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L184 | neighbors=[SocialApiClient, .delete()]
- "api_socialapiclient_socialapiclient_resolveplayer": ".resolvePlayer()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L323 | neighbors=[SocialApiClient, .get()]
- "api_socialapiclient_socialapiclient_sendencryptedmessage": ".sendEncryptedMessage()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L79 | neighbors=[SocialApiClient, .post()]
- "api_socialapiclient_socialapiclient_sendfriendrequest": ".sendFriendRequest()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L156 | neighbors=[SocialApiClient, .post()]
- "api_socialapiclient_socialapiclient_sendmail": ".sendMail()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L126 | neighbors=[SocialApiClient, .post()]
- "api_socialapiclient_socialapiclient_sendreport": ".sendReport()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L270 | neighbors=[SocialApiClient, .post()]
- "api_socialapiclient_socialapiclient_unblockplayer": ".unblockPlayer()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L225 | neighbors=[SocialApiClient, .delete()]
- "api_socialapiclient_socialapiclient_updatestatus": ".updateStatus()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L256 | neighbors=[SocialApiClient, .post()]
- "api_socialapiclient_socialapiclient_uploadpublickey": ".uploadPublicKey()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L42 | neighbors=[SocialApiClient, .post()]
- "argon2": "Argon2" | kind=code-symbol | neighbors=[AuthUtils.java, AuthUtils]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-043.json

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
