# Node Description Batch 109 of 206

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

- "reflection_reflectionutils_reflectionutils_sendpacket": ".sendPacket()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/reflection/ReflectionUtils.java:L136 | neighbors=[ReflectionUtils, .sendPacketSync()]
- "reflection_reflectionutils_reflectionutils_sendpacketsync": ".sendPacketSync()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/reflection/ReflectionUtils.java:L153 | neighbors=[ReflectionUtils, .sendPacket()]
- "relational": "Relational" | kind=code-symbol | neighbors=[PAPIExpansion.java, PAPIExpansion]
- "reportmanager": "ReportManager" | kind=code-symbol | neighbors=[BharatCore, ReportCommand.java]
- "repository_databaserepository_databaserepository_createtables": ".createTables()" | kind=code-symbol | source=Plugins/BMCCoinFlip/src/main/java/com/sryel/bmccoinflip/repository/DatabaseRepository.java:L26 | neighbors=[DatabaseRepository, .getConnection()]
- "repository_databaserepository_databaserepository_gethistory": ".getHistory()" | kind=code-symbol | source=Plugins/BMCCoinFlip/src/main/java/com/sryel/bmccoinflip/repository/DatabaseRepository.java:L174 | neighbors=[DatabaseRepository, .getConnection()]
- "repository_databaserepository_databaserepository_getstats": ".getStats()" | kind=code-symbol | source=Plugins/BMCCoinFlip/src/main/java/com/sryel/bmccoinflip/repository/DatabaseRepository.java:L132 | neighbors=[DatabaseRepository, .getConnection()]
- "repository_databaserepository_databaserepository_gettop": ".getTop()" | kind=code-symbol | source=Plugins/BMCCoinFlip/src/main/java/com/sryel/bmccoinflip/repository/DatabaseRepository.java:L152 | neighbors=[DatabaseRepository, .getConnection()]
- "repository_databaserepository_databaserepository_updatestats": ".updateStats()" | kind=code-symbol | source=Plugins/BMCCoinFlip/src/main/java/com/sryel/bmccoinflip/repository/DatabaseRepository.java:L81 | neighbors=[DatabaseRepository, .logFlip()]
- "routing_externallimboroutingtest_externallimboroutingtest_createmockplayer": ".createMockPlayer()" | kind=code-symbol | source=Plugins/bharatmc-login/src/test/java/com/bharatmc/login/routing/ExternalLimboRoutingTest.java:L73 | neighbors=[ExternalLimboRoutingTest, .setUp()]
- "routing_externallimboroutingtest_externallimboroutingtest_createmockserver": ".createMockServer()" | kind=code-symbol | source=Plugins/bharatmc-login/src/test/java/com/bharatmc/login/routing/ExternalLimboRoutingTest.java:L51 | neighbors=[ExternalLimboRoutingTest, .setUp()]
- "rtpgui": "RtpGui" | kind=code-symbol | neighbors=[BharatRTP.java, BharatRTP]
- "runnable": "Runnable" | kind=code-symbol | neighbors=[InventoryTask, WarmupTask]
- "savedlocation": "SavedLocation" | kind=code-symbol | neighbors=[TeleportCommands.java, TeleportManager]
- "scheduledfuture": "ScheduledFuture" | kind=code-symbol | neighbors=[EmbeddedAuthSession.java, EmbeddedAuthSession]
- "scheduler_bukkitschedulerimpl_bukkitschedulerimpl_runtask": ".runTask()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/BukkitSchedulerImpl.java:L29 | neighbors=[BukkitSchedulerImpl, .runTaskForEntity()]
- "scheduler_bukkitschedulerimpl_bukkitschedulerimpl_runtaskforentity": ".runTaskForEntity()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/BukkitSchedulerImpl.java:L34 | neighbors=[BukkitSchedulerImpl, .runTask()]
- "scheduler_pluginscheduler": "PluginScheduler.java" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/PluginScheduler.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, PluginScheduler]
- "scheduler_schedulerprovider_schedulerprovider_getscheduler": ".getScheduler()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/SchedulerProvider.java:L17 | neighbors=[SchedulerProvider, .isFolia()]
- "scheduler_schedulerprovider_schedulerprovider_isfolia": ".isFolia()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/SchedulerProvider.java:L35 | neighbors=[SchedulerProvider, .getScheduler()]
- "scheduler_taskhandle": "TaskHandle.java" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/TaskHandle.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, TaskHandle]
- "scheduler_taskhandle_taskhandle": "TaskHandle" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/TaskHandle.java:L6 | neighbors=[TaskHandle.java, .cancel()]
- "scheduler_tickmanager_ticklistener": "TickListener" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/scheduler/TickManager.java:L124 | neighbors=[TickManager.java, .onTick()]
- "scheduler_tickmanager_ticklistener_ontick": ".onTick()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/scheduler/TickManager.java:L125 | neighbors=[TickListener, .tick()]
- "scheduler_tickmanager_tickmanager_tick": ".tick()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/scheduler/TickManager.java:L79 | neighbors=[TickManager, .onTick()]
- "scoreboard": "Scoreboard" | kind=code-symbol | neighbors=[GlowManager.java, GlowManager]
- "security_malwarescannermanager_malwarescannermanager_extractevidence": ".extractEvidence()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/security/MalwareScannerManager.java:L222 | neighbors=[MalwareScannerManager, .scanJar()]
- "security_malwarescannermanager_malwarescannermanager_printconsolenofindings": ".printConsoleNoFindings()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/security/MalwareScannerManager.java:L344 | neighbors=[MalwareScannerManager, .scanAndQuarantineOnStartup()]
- "security_malwarescannermanager_malwarescannermanager_printconsolesummary": ".printConsoleSummary()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/security/MalwareScannerManager.java:L328 | neighbors=[MalwareScannerManager, .scanAndQuarantineOnStartup()]
- "security_malwarescannermanager_malwarescannermanager_quarantinedisable": ".quarantineDisable()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/security/MalwareScannerManager.java:L278 | neighbors=[MalwareScannerManager, .scanAndQuarantineOnStartup()]
- "security_malwarescannermanager_malwarescannermanager_writemalwarelog": ".writeMalwareLog()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/security/MalwareScannerManager.java:L235 | neighbors=[MalwareScannerManager, .scanAndQuarantineOnStartup()]
- "security_securitymanager_failedattempt_getlastattempt": ".getLastAttempt()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L220 | neighbors=[FailedAttempt, .isRateLimited()]
- "security_securitymanager_failedattempt_increment": ".increment()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L211 | neighbors=[FailedAttempt, .recordFailedAttempt()]
- "security_securitymanager_securitymanager_clearfailedattempts": ".clearFailedAttempts()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L143 | neighbors=[SecurityManager, .validateApiKey()]
- "security_securitymanager_securitymanager_getclientidentifier": ".getClientIdentifier()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L150 | neighbors=[SecurityManager, .validateApiKey()]
- "security_securitymanager_securitymanager_getinstance": ".getInstance()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L41 | neighbors=[SecurityManager, .hashApiKey()]
- "security_securitymanager_securitymanager_hashapikey": ".hashApiKey()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L78 | neighbors=[SecurityManager, .getInstance()]
- "serverkitdata": "ServerKitData" | kind=code-symbol | neighbors=[KitManager, ProtectionListener.java]
- "service_bountyservice_bountyservice_sameaddress": ".sameAddress()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L347 | neighbors=[BountyService, .checkClaimEligibility()]
- "service_bountyservice_bountyservice_stats": ".stats()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L152 | neighbors=[BountyService, .safeName()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-108.json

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
