# Node Description Batch 192 of 206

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

- "ranking_playerprofile_playerprofile_getarmortrim": ".getArmorTrim()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L164 | neighbors=[PlayerProfile]
- "ranking_playerprofile_playerprofile_getarmortrimsmap": ".getArmorTrimsMap()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L186 | neighbors=[PlayerProfile]
- "ranking_playerprofile_playerprofile_getbaselineelo": ".getBaselineElo()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L56 | neighbors=[PlayerProfile]
- "ranking_playerprofile_playerprofile_getcosmetic": ".getCosmetic()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L180 | neighbors=[PlayerProfile]
- "ranking_playerprofile_playerprofile_getcosmeticsmap": ".getCosmeticsMap()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L187 | neighbors=[PlayerProfile]
- "ranking_playerprofile_playerprofile_getcustomlayout": ".getCustomLayout()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L156 | neighbors=[PlayerProfile]
- "ranking_playerprofile_playerprofile_getcustomlayoutsmap": ".getCustomLayoutsMap()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L185 | neighbors=[PlayerProfile]
- "ranking_playerprofile_playerprofile_getmodestatsmap": ".getModeStatsMap()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L140 | neighbors=[PlayerProfile]
- "ranking_playerprofile_playerprofile_getplaystyle": ".getPlaystyle()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L148 | neighbors=[PlayerProfile]
- "ranking_playerprofile_playerprofile_getsetting": ".getSetting()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L168 | neighbors=[PlayerProfile]
- "ranking_playerprofile_playerprofile_getsettingsmap": ".getSettingsMap()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L184 | neighbors=[PlayerProfile]
- "ranking_playerprofile_playerprofile_getunrankedmatches": ".getUnrankedMatches()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L191 | neighbors=[PlayerProfile]
- "ranking_playerprofile_playerprofile_getuuid": ".getUuid()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L144 | neighbors=[PlayerProfile]
- "ranking_playerprofile_playerprofile_incrementunrankedmatches": ".incrementUnrankedMatches()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L199 | neighbors=[PlayerProfile]
- "ranking_playerprofile_playerprofile_savecustomlayout": ".saveCustomLayout()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L152 | neighbors=[PlayerProfile]
- "ranking_playerprofile_playerprofile_setarmortrim": ".setArmorTrim()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L160 | neighbors=[PlayerProfile]
- "ranking_playerprofile_playerprofile_setcosmetic": ".setCosmetic()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L176 | neighbors=[PlayerProfile]
- "ranking_playerprofile_playerprofile_setplaystyle": ".setPlaystyle()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L88 | neighbors=[PlayerProfile]
- "ranking_playerprofile_playerprofile_setsetting": ".setSetting()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L172 | neighbors=[PlayerProfile]
- "ranking_playerprofile_playerprofile_setstats": ".setStats()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L84 | neighbors=[PlayerProfile]
- "ranking_playerprofile_playerprofile_setunrankedmatches": ".setUnrankedMatches()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L195 | neighbors=[PlayerProfile]
- "ranking_rankingmanager_rankingmanager_evictprofile": ".evictProfile()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/RankingManager.java:L248 | neighbors=[RankingManager]
- "ranking_rankingmanager_rankingmanager_loadprofile": ".loadProfile()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/RankingManager.java:L31 | neighbors=[RankingManager]
- "ranking_rankingmanager_rankingmanager_rankingmanager": ".RankingManager()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/RankingManager.java:L21 | neighbors=[RankingManager]
- "redis_redismanager_redismanager_disconnect": ".disconnect()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/RedisManager.java:L192 | neighbors=[RedisManager]
- "redis_redismanager_redismanager_findbestffaserver": ".findBestFFAServer()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/RedisManager.java:L418 | neighbors=[RedisManager]
- "redis_redismanager_redismanager_getpubsubconnection": ".getPubSubConnection()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/RedisManager.java:L36 | neighbors=[RedisManager]
- "redis_redismanager_redismanager_redismanager": ".RedisManager()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/RedisManager.java:L31 | neighbors=[RedisManager]
- "redis_redissyncmanager_redissyncmanager_handlemessage": ".handleMessage()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/redis/RedisSyncManager.java:L176 | neighbors=[RedisSyncManager]
- "redis_redissyncmanager_redissyncmanager_processbroadcastmessage": ".processBroadcastMessage()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/redis/RedisSyncManager.java:L69 | neighbors=[RedisSyncManager]
- "redis_redissyncmanager_redissyncmanager_processredismessage": ".processRedisMessage()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/redis/RedisSyncManager.java:L83 | neighbors=[RedisSyncManager]
- "redis_redissyncmanager_redissyncmanager_requesteventsync": ".requestEventSync()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/redis/RedisSyncManager.java:L143 | neighbors=[RedisSyncManager]
- "redis_redissyncmanager_redissyncmanager_requestvotestatus": ".requestVoteStatus()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/redis/RedisSyncManager.java:L158 | neighbors=[RedisSyncManager]
- "redis_redissyncmanager_redissyncmanager_senddeliveryconfirmation": ".sendDeliveryConfirmation()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/redis/RedisSyncManager.java:L313 | neighbors=[RedisSyncManager]
- "redis_redissyncmanager_redissyncmanager_sendglobalbroadcast": ".sendGlobalBroadcast()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/redis/RedisSyncManager.java:L347 | neighbors=[RedisSyncManager]
- "redis_redissyncmanager_redissyncmanager_sendpersonalmessageacrossnetwork": ".sendPersonalMessageAcrossNetwork()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/redis/RedisSyncManager.java:L363 | neighbors=[RedisSyncManager]
- "redis_redissyncmanager_redissyncmanager_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/redis/RedisSyncManager.java:L381 | neighbors=[RedisSyncManager]
- "redis_socialeventenvelope_socialeventenvelope_istargetedtoproxy": ".isTargetedToProxy()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialEventEnvelope.java:L121 | neighbors=[SocialEventEnvelope]
- "redis_socialeventenvelope_socialeventenvelope_parse": ".parse()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialEventEnvelope.java:L79 | neighbors=[SocialEventEnvelope]
- "redis_socialeventenvelope_socialeventenvelope_socialeventenvelope": ".SocialEventEnvelope()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialEventEnvelope.java:L56 | neighbors=[SocialEventEnvelope]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-191.json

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
