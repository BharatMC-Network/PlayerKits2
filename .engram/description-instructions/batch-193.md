# Node Description Batch 194 of 206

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

- "scheduler_pluginscheduler_pluginscheduler_runtask": ".runTask()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/PluginScheduler.java:L31 | neighbors=[PluginScheduler]
- "scheduler_pluginscheduler_pluginscheduler_runtaskforentity": ".runTaskForEntity()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/PluginScheduler.java:L39 | neighbors=[PluginScheduler]
- "scheduler_pluginscheduler_pluginscheduler_runtasklater": ".runTaskLater()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/PluginScheduler.java:L24 | neighbors=[PluginScheduler]
- "scheduler_pluginscheduler_pluginscheduler_runtasktimer": ".runTaskTimer()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/PluginScheduler.java:L15 | neighbors=[PluginScheduler]
- "scheduler_taskhandle_taskhandle_cancel": ".cancel()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/TaskHandle.java:L10 | neighbors=[TaskHandle]
- "scheduler_tickmanager_tickmanager_getcurrenttick": ".getCurrentTick()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/scheduler/TickManager.java:L117 | neighbors=[TickManager]
- "scheduler_tickmanager_tickmanager_registerlistener": ".registerListener()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/scheduler/TickManager.java:L63 | neighbors=[TickManager]
- "scheduler_tickmanager_tickmanager_shouldrun": ".shouldRun()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/scheduler/TickManager.java:L103 | neighbors=[TickManager]
- "scheduler_tickmanager_tickmanager_start": ".start()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/scheduler/TickManager.java:L32 | neighbors=[TickManager]
- "scheduler_tickmanager_tickmanager_stop": ".stop()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/scheduler/TickManager.java:L49 | neighbors=[TickManager]
- "scheduler_tickmanager_tickmanager_tickmanager": ".TickManager()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/scheduler/TickManager.java:L25 | neighbors=[TickManager]
- "scheduler_tickmanager_tickmanager_unregisterlistener": ".unregisterListener()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/scheduler/TickManager.java:L72 | neighbors=[TickManager]
- "security_malwarescannermanager_detectionhit_detectionhit": ".DetectionHit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/security/MalwareScannerManager.java:L37 | neighbors=[DetectionHit]
- "security_malwarescannermanager_detectionresult_detectionresult": ".DetectionResult()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/security/MalwareScannerManager.java:L49 | neighbors=[DetectionResult]
- "security_malwarescannermanager_malwarescannermanager_malwarescannermanager": ".MalwareScannerManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/security/MalwareScannerManager.java:L64 | neighbors=[MalwareScannerManager]
- "security_securitymanager_securitymanager_clearsecuritydata": ".clearSecurityData()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L198 | neighbors=[SecurityManager]
- "security_securitymanager_securitymanager_generateapikey": ".generateApiKey()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L92 | neighbors=[SecurityManager]
- "security_securitymanager_securitymanager_getsecuritystats": ".getSecurityStats()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L190 | neighbors=[SecurityManager]
- "security_securitymanager_securitymanager_iscommandsecure": ".isCommandSecure()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L158 | neighbors=[SecurityManager]
- "security_securitymanager_securitymanager_sanitizeapikeyforlogging": ".sanitizeApiKeyForLogging()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L101 | neighbors=[SecurityManager]
- "security_securitymanager_securitymanager_securitymanager": ".SecurityManager()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L31 | neighbors=[SecurityManager]
- "serveranalyticstask": "ServerAnalyticsTask" | kind=code-symbol | neighbors=[BharatLogin]
- "serverdetector": "ServerDetector" | kind=code-symbol | neighbors=[ConfigManager]
- "service_bountyservice_bountyservice_acquireclaimlock": ".acquireClaimLock()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L45 | neighbors=[BountyService]
- "service_bountyservice_bountyservice_bounty": ".bounty()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L108 | neighbors=[BountyService]
- "service_bountyservice_bountyservice_bountyservice": ".BountyService()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L38 | neighbors=[BountyService]
- "service_bountyservice_bountyservice_newestbounties": ".newestBounties()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L130 | neighbors=[BountyService]
- "service_bountyservice_bountyservice_recentclaims": ".recentClaims()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L289 | neighbors=[BountyService]
- "service_bountyservice_bountyservice_removebounty": ".removeBounty()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L96 | neighbors=[BountyService]
- "service_bountyservice_bountyservice_topbounties": ".topBounties()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L119 | neighbors=[BountyService]
- "service_bountyservice_bountyservice_tophunters": ".topHunters()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L141 | neighbors=[BountyService]
- "service_bountyservice_bountyservice_wantedlevel": ".wantedLevel()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L300 | neighbors=[BountyService]
- "service_coinflipmanager_coinflipmanager_clearcooldown": ".clearCooldown()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L72 | neighbors=[CoinFlipManager]
- "service_coinflipmanager_coinflipmanager_coinflipmanager": ".CoinFlipManager()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L45 | neighbors=[CoinFlipManager]
- "service_coinflipmanager_coinflipmanager_getactivecoinflips": ".getActiveCoinFlips()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L271 | neighbors=[CoinFlipManager]
- "service_coinflipmanager_coinflipmanager_getcoinflip": ".getCoinFlip()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L267 | neighbors=[CoinFlipManager]
- "service_coinflipmanager_coinflipmanager_getcooldownseconds": ".getCooldownSeconds()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L64 | neighbors=[CoinFlipManager]
- "service_coinflipmanager_joinresult_coinflip": ".coinFlip()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L497 | neighbors=[JoinResult]
- "service_coinflipmanager_joinresult_joinresult": ".JoinResult()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L464 | neighbors=[JoinResult]
- "service_coinflipmanager_joinresult_state": ".state()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L493 | neighbors=[JoinResult]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-193.json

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
