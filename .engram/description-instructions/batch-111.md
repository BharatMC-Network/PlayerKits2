# Node Description Batch 112 of 127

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

- "security_securitymanager_securitymanager_generateapikey": ".generateApiKey()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L92 | neighbors=[SecurityManager]
- "security_securitymanager_securitymanager_getsecuritystats": ".getSecurityStats()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L190 | neighbors=[SecurityManager]
- "security_securitymanager_securitymanager_iscommandsecure": ".isCommandSecure()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L158 | neighbors=[SecurityManager]
- "security_securitymanager_securitymanager_sanitizeapikeyforlogging": ".sanitizeApiKeyForLogging()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L101 | neighbors=[SecurityManager]
- "security_securitymanager_securitymanager_securitymanager": ".SecurityManager()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L31 | neighbors=[SecurityManager]
- "serveranalyticstask": "ServerAnalyticsTask" | kind=code-symbol | neighbors=[BharatLogin]
- "serverdetector": "ServerDetector" | kind=code-symbol | neighbors=[ConfigManager]
- "service_bountyservice_bountyservice_acquireclaimlock": ".acquireClaimLock()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L113 | neighbors=[BountyService]
- "service_bountyservice_bountyservice_bountyservice": ".BountyService()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L41 | neighbors=[BountyService]
- "service_bountyservice_bountyservice_isselfbountied": ".isSelfBountied()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L64 | neighbors=[BountyService]
- "service_bountyservice_bountyservice_newestbounties": ".newestBounties()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L265 | neighbors=[BountyService]
- "service_bountyservice_bountyservice_recentclaims": ".recentClaims()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L425 | neighbors=[BountyService]
- "service_bountyservice_bountyservice_topbounties": ".topBounties()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L254 | neighbors=[BountyService]
- "service_bountyservice_bountyservice_tophunters": ".topHunters()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L276 | neighbors=[BountyService]
- "service_bountyservice_bountyservice_wantedlevel": ".wantedLevel()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L436 | neighbors=[BountyService]
- "service_coinflipmanager_coinflipmanager_clearcooldown": ".clearCooldown()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L72 | neighbors=[CoinFlipManager]
- "service_coinflipmanager_coinflipmanager_coinflipmanager": ".CoinFlipManager()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L45 | neighbors=[CoinFlipManager]
- "service_coinflipmanager_coinflipmanager_getactivecoinflips": ".getActiveCoinFlips()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L271 | neighbors=[CoinFlipManager]
- "service_coinflipmanager_coinflipmanager_getcoinflip": ".getCoinFlip()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L267 | neighbors=[CoinFlipManager]
- "service_coinflipmanager_coinflipmanager_getcooldownseconds": ".getCooldownSeconds()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L64 | neighbors=[CoinFlipManager]
- "service_coinflipmanager_joinresult_coinflip": ".coinFlip()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L497 | neighbors=[JoinResult]
- "service_coinflipmanager_joinresult_joinresult": ".JoinResult()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L464 | neighbors=[JoinResult]
- "service_coinflipmanager_joinresult_state": ".state()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L493 | neighbors=[JoinResult]
- "service_trackingservice_trackingservice_target": ".target()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/TrackingService.java:L48 | neighbors=[TrackingService]
- "service_trackingservice_trackingservice_track": ".track()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/TrackingService.java:L44 | neighbors=[TrackingService]
- "service_trackingservice_trackingservice_trackingservice": ".TrackingService()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/TrackingService.java:L25 | neighbors=[TrackingService]
- "social_bharatmcsocial_bharatmcsocial_bharatmcsocial": ".BharatMCSocial()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L75 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getapiclient": ".getApiClient()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L293 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getconfig": ".getConfig()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L292 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getdatadirectory": ".getDataDirectory()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L291 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getfriendmanager": ".getFriendManager()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L295 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getignoremanager": ".getIgnoreManager()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L296 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getinstance": ".getInstance()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L83 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getkeymanager": ".getKeyManager()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L294 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getlang": ".getLang()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L300 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getlogger": ".getLogger()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L290 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getmailmanager": ".getMailManager()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L297 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getmessagerouter": ".getMessageRouter()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L298 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getplayercachemanager": ".getPlayerCacheManager()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L299 | neighbors=[BharatMCSocial]
- "social_bharatmcsocial_bharatmcsocial_getredismanager": ".getRedisManager()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/BharatMCSocial.java:L302 | neighbors=[BharatMCSocial]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-111.json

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
