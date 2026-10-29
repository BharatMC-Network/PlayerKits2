# Node Description Batch 108 of 206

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

- "ranking_playerprofile_playerprofile_getgloballosses": ".getGlobalLosses()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L112 | neighbors=[PlayerProfile, .getStats()]
- "ranking_playerprofile_playerprofile_getglobalwins": ".getGlobalWins()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L111 | neighbors=[PlayerProfile, .getStats()]
- "ranking_playerprofile_playerprofile_getkills": ".getKills()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L73 | neighbors=[PlayerProfile, .getStats()]
- "ranking_playerprofile_playerprofile_getplacementmatchesplayed": ".getPlacementMatchesPlayed()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L80 | neighbors=[PlayerProfile, .getStats()]
- "ranking_playerprofile_playerprofile_gettier": ".getTier()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L75 | neighbors=[PlayerProfile, .getStats()]
- "ranking_playerprofile_playerprofile_gettiername": ".getTierName()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L118 | neighbors=[PlayerProfile, .getStats()]
- "ranking_playerprofile_playerprofile_playerprofile": ".PlayerProfile()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L92 | neighbors=[PlayerProfile, .setupDefaultSettings()]
- "ranking_playerprofile_playerprofile_setupdefaultsettings": ".setupDefaultSettings()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/PlayerProfile.java:L103 | neighbors=[PlayerProfile, .PlayerProfile()]
- "ranking_rankingmanager_rankingmanager_checkplacement": ".checkPlacement()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/RankingManager.java:L96 | neighbors=[RankingManager, .getProfile()]
- "ranking_rankingmanager_rankingmanager_gettopplayers": ".getTopPlayers()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/RankingManager.java:L207 | neighbors=[RankingManager, .getTopPlayersAsync()]
- "ranking_rankingmanager_rankingmanager_gettopplayersasync": ".getTopPlayersAsync()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/RankingManager.java:L192 | neighbors=[RankingManager, .getTopPlayers()]
- "ranking_rankingmanager_rankingmanager_playsound": ".playSound()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/RankingManager.java:L252 | neighbors=[RankingManager, .getProfile()]
- "ranking_rankingmanager_rankingmanager_saveprofile": ".saveProfile()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/RankingManager.java:L125 | neighbors=[RankingManager, .saveProfileSync()]
- "ranking_rankingmanager_rankingmanager_saveprofilesync": ".saveProfileSync()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/RankingManager.java:L135 | neighbors=[RankingManager, .saveProfile()]
- "rankingmanager": "RankingManager" | kind=code-symbol | neighbors=[BharatPVP.java, BharatPVP]
- "redis_redismanager_redismanager_cleanup": ".cleanup()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/RedisManager.java:L454 | neighbors=[RedisManager, .publish()]
- "redis_redismanager_redismanager_getglobalplayernames": ".getGlobalPlayerNames()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/RedisManager.java:L158 | neighbors=[RedisManager, .syncConnection()]
- "redis_redismanager_redismanager_getplayerserver": ".getPlayerServer()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/RedisManager.java:L153 | neighbors=[RedisManager, .syncConnection()]
- "redis_redismanager_redismanager_handlearenaconfirmationpayload": ".handleArenaConfirmationPayload()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/RedisManager.java:L356 | neighbors=[RedisManager, .message()]
- "redis_redismanager_redismanager_handlearenastatuspayload": ".handleArenaStatusPayload()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/RedisManager.java:L372 | neighbors=[RedisManager, .message()]
- "redis_redismanager_redismanager_handleduelrequest": ".handleDuelRequest()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/RedisManager.java:L284 | neighbors=[RedisManager, .message()]
- "redis_redismanager_redismanager_handleglobalalertpayload": ".handleGlobalAlertPayload()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/RedisManager.java:L376 | neighbors=[RedisManager, .message()]
- "redis_redismanager_redismanager_handleloginevent": ".handleLoginEvent()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/RedisManager.java:L252 | neighbors=[RedisManager, .message()]
- "redis_redismanager_redismanager_handlemetasync": ".handleMetaSync()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/RedisManager.java:L295 | neighbors=[RedisManager, .message()]
- "redis_redismanager_redismanager_handleprofilesync": ".handleProfileSync()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/RedisManager.java:L267 | neighbors=[RedisManager, .message()]
- "redis_redismanager_redismanager_publishprofilesync": ".publishProfileSync()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/RedisManager.java:L276 | neighbors=[RedisManager, .publish()]
- "redis_redismanager_redismanager_registerplayer": ".registerPlayer()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/RedisManager.java:L136 | neighbors=[RedisManager, .syncConnection()]
- "redis_redismanager_redismanager_startheartbeat": ".startHeartbeat()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/RedisManager.java:L84 | neighbors=[RedisManager, .connect()]
- "redis_redismanager_redismanager_unregisterplayer": ".unregisterPlayer()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/RedisManager.java:L146 | neighbors=[RedisManager, .syncConnection()]
- "redis_redissyncmanager_redissyncmanager_redissyncmanager": ".RedisSyncManager()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/redis/RedisSyncManager.java:L29 | neighbors=[RedisSyncManager, .initialize()]
- "redis_redissyncmanager_redissyncmanager_startlistener": ".startListener()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/redis/RedisSyncManager.java:L99 | neighbors=[RedisSyncManager, .initialize()]
- "redis_socialeventenvelope": "SocialEventEnvelope.java" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialEventEnvelope.java:L1 | neighbors=[57f7de0 Phase 2A: BharatMCSocial - Lett…, SocialEventEnvelope]
- "redis_socialredismanager_socialredismanager_ensureconsumergroupexists": ".ensureConsumerGroupExists()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialRedisManager.java:L128 | neighbors=[SocialRedisManager, .withConnection()]
- "redis_socialredismanager_socialredismanager_withconnection": ".withConnection()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialRedisManager.java:L155 | neighbors=[SocialRedisManager, .ensureConsumerGroupExists()]
- "redis_socialstreamconsumer_socialstreamconsumer_ack": ".ack()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L198 | neighbors=[SocialStreamConsumer, .processMessage()]
- "redis_socialstreamconsumer_socialstreamconsumer_consumeloop": ".consumeLoop()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L107 | neighbors=[SocialStreamConsumer, .processMessage()]
- "reentrantlock": "ReentrantLock" | kind=code-symbol | neighbors=[PinataManager.java, PinataManager]
- "reflection_actionbar_actionbar_sendactionbar": ".sendActionBar()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/reflection/ActionBar.java:L122 | neighbors=[ActionBar, .sendAllActionBar()]
- "reflection_actionbar_actionbar_sendallactionbar": ".sendAllActionBar()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/reflection/ActionBar.java:L142 | neighbors=[ActionBar, .sendActionBar()]
- "reflection_armorstandname_armorstandname": "ArmorStandName" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/reflection/ArmorStandName.java:L5 | neighbors=[ArmorStandName.java, .getName()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-107.json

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
