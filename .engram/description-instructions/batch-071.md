# Node Description Batch 72 of 206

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

- "ajneb97_playerkits2_playerkits2_registerevents": ".registerEvents()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L100 | neighbors=[PlayerKits2, .onEnable()]
- "ajneb97_playerkits2_playerkits2_reloadplayerdatasavetask": ".reloadPlayerDataSaveTask()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L107 | neighbors=[PlayerKits2, .onEnable()]
- "ajneb97_playerkits2_playerkits2_setprefix": ".setPrefix()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L115 | neighbors=[PlayerKits2, .onEnable()]
- "ajneb97_playerkits2_playerkits2_setversion": ".setVersion()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L119 | neighbors=[PlayerKits2, .onEnable()]
- "ajneb97_playerkits2_playerkits2_updatemessage": ".updateMessage()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/PlayerKits2.java:L221 | neighbors=[PlayerKits2, .onEnable()]
- "api_bharatloginapi": "BharatLoginAPI.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginAPI.java:L1 | neighbors=[BharatLoginAPI, e77f6ba Permanent backup of BharatMC V5…]
- "api_bharatloginprovider": "BharatLoginProvider.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProvider.java:L1 | neighbors=[BharatLoginProvider, e77f6ba Permanent backup of BharatMC V5…]
- "api_bharatloginproviderimpl_bharatloginproviderimpl_hasactivesession": ".hasActiveSession()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProviderImpl.java:L28 | neighbors=[BharatLoginProviderImpl, .isAuthenticated()]
- "api_bharatloginproviderimpl_bharatloginproviderimpl_isauthenticated": ".isAuthenticated()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/api/BharatLoginProviderImpl.java:L19 | neighbors=[BharatLoginProviderImpl, .hasActiveSession()]
- "api_socialapiclient_socialapiclient_acceptfriendrequest": ".acceptFriendRequest()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L166 | neighbors=[SocialApiClient, .post()]
- "api_socialapiclient_socialapiclient_blockplayer": ".blockPlayer()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L216 | neighbors=[SocialApiClient, .post()]
- "api_socialapiclient_socialapiclient_declinefriendrequest": ".declineFriendRequest()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L175 | neighbors=[SocialApiClient, .post()]
- "api_socialapiclient_socialapiclient_fetchpublickeys": ".fetchPublicKeys()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L59 | neighbors=[SocialApiClient, .get()]
- "api_socialapiclient_socialapiclient_generatelinkcode": ".generateLinkCode()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L346 | neighbors=[SocialApiClient, .post()]
- "api_socialapiclient_socialapiclient_getallplayernames": ".getAllPlayerNames()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L291 | neighbors=[SocialApiClient, .get()]
- "api_socialapiclient_socialapiclient_getblocklist": ".getBlockList()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L231 | neighbors=[SocialApiClient, .get()]
- "api_socialapiclient_socialapiclient_getfriendlist": ".getFriendList()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L190 | neighbors=[SocialApiClient, .get()]
- "api_socialapiclient_socialapiclient_getpendingrequests": ".getPendingRequests()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L202 | neighbors=[SocialApiClient, .get()]
- "api_socialapiclient_socialapiclient_getunreadmailcount": ".getUnreadMailCount()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L142 | neighbors=[SocialApiClient, .get()]
- "api_socialapiclient_socialapiclient_ispurged": ".isPurged()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L277 | neighbors=[SocialApiClient, .get()]
- "api_socialapiclient_socialapiclient_removefriend": ".removeFriend()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L184 | neighbors=[SocialApiClient, .delete()]
- "api_socialapiclient_socialapiclient_resolveplayer": ".resolvePlayer()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L312 | neighbors=[SocialApiClient, .get()]
- "api_socialapiclient_socialapiclient_sendencryptedmessage": ".sendEncryptedMessage()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L79 | neighbors=[SocialApiClient, .post()]
- "api_socialapiclient_socialapiclient_sendfriendrequest": ".sendFriendRequest()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L156 | neighbors=[SocialApiClient, .post()]
- "api_socialapiclient_socialapiclient_sendmail": ".sendMail()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L126 | neighbors=[SocialApiClient, .post()]
- "api_socialapiclient_socialapiclient_sendreport": ".sendReport()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L259 | neighbors=[SocialApiClient, .post()]
- "api_socialapiclient_socialapiclient_unblockplayer": ".unblockPlayer()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L225 | neighbors=[SocialApiClient, .delete()]
- "api_socialapiclient_socialapiclient_updatestatus": ".updateStatus()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L245 | neighbors=[SocialApiClient, .post()]
- "api_socialapiclient_socialapiclient_uploadpublickey": ".uploadPublicKey()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L42 | neighbors=[SocialApiClient, .post()]
- "arena_arenamanager_arenamanager_handleincomingredismatch": ".handleIncomingRedisMatch()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/ArenaManager.java:L30 | neighbors=[ArenaManager, .prepareSlimeWorldAsync()]
- "arena_arenamanager_arenamanager_prepareslimeworldasync": ".prepareSlimeWorldAsync()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/ArenaManager.java:L67 | neighbors=[ArenaManager, .handleIncomingRedisMatch()]
- "arena_arenamanager_worldcallback": "WorldCallback" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/ArenaManager.java:L72 | neighbors=[ArenaManager.java, .onWorldReady()]
- "arena_combatmanager_combatmanager_combatmanager": ".CombatManager()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatManager.java:L31 | neighbors=[CombatManager, .startBoundsTask()]
- "arena_combatmanager_combatmanager_getmatch": ".getMatch()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatManager.java:L734 | neighbors=[CombatManager, .endMatch()]
- "arena_combatmanager_combatmanager_handleforfeit": ".handleForfeit()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatManager.java:L713 | neighbors=[CombatManager, .endMatch()]
- "arena_combatmanager_combatmanager_handlejoin": ".handleJoin()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatManager.java:L175 | neighbors=[CombatManager, .startMatch()]
- "arena_combatmanager_combatmanager_isinside": ".isInside()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatManager.java:L100 | neighbors=[CombatManager, .startBoundsTask()]
- "arena_combattagmanager_combattagmanager_gettagger": ".getTagger()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatTagManager.java:L49 | neighbors=[CombatTagManager, .isTagged()]
- "arena_combattagmanager_combattagmanager_istagged": ".isTagged()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatTagManager.java:L28 | neighbors=[CombatTagManager, .getTagger()]
- "arena_inventorysnapshot": "InventorySnapshot.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/InventorySnapshot.java:L1 | neighbors=[ItemStack, e77f6ba Permanent backup of BharatMC V5…]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-071.json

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
