# Node Description Batch 193 of 206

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

- "redis_socialeventenvelope_socialeventenvelope_tostring": ".toString()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialEventEnvelope.java:L125 | neighbors=[SocialEventEnvelope]
- "redis_socialredismanager_socialredismanager_connect": ".connect()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialRedisManager.java:L52 | neighbors=[SocialRedisManager]
- "redis_socialredismanager_socialredismanager_getclient": ".getClient()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialRedisManager.java:L210 | neighbors=[SocialRedisManager]
- "redis_socialredismanager_socialredismanager_getconsumerconnection": ".getConsumerConnection()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialRedisManager.java:L175 | neighbors=[SocialRedisManager]
- "redis_socialredismanager_socialredismanager_isclosed": ".isClosed()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialRedisManager.java:L208 | neighbors=[SocialRedisManager]
- "redis_socialredismanager_socialredismanager_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialRedisManager.java:L182 | neighbors=[SocialRedisManager]
- "redis_socialredismanager_socialredismanager_socialredismanager": ".SocialRedisManager()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialRedisManager.java:L41 | neighbors=[SocialRedisManager]
- "redis_socialstreamconsumer_socialstreamconsumer_getmetrics": ".getMetrics()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L208 | neighbors=[SocialStreamConsumer]
- "redis_socialstreamconsumer_socialstreamconsumer_socialstreamconsumer": ".SocialStreamConsumer()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L62 | neighbors=[SocialStreamConsumer]
- "redis_socialstreamconsumer_socialstreamconsumer_start": ".start()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L71 | neighbors=[SocialStreamConsumer]
- "redis_socialstreamconsumer_socialstreamconsumer_stop": ".stop()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L86 | neighbors=[SocialStreamConsumer]
- "reflection_actionbar_actionbar_sendactionbarwhile": ".sendActionBarWhile()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/reflection/ActionBar.java:L159 | neighbors=[ActionBar]
- "reflection_armorstandname_armorstandname_getname": ".getName()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/reflection/ArmorStandName.java:L7 | neighbors=[ArmorStandName]
- "reflection_reflectionutils_reflectionutils_getconnection": ".getConnection()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/reflection/ReflectionUtils.java:L178 | neighbors=[ReflectionUtils]
- "reflection_reflectionutils_reflectionutils_getcraftclass": ".getCraftClass()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/reflection/ReflectionUtils.java:L197 | neighbors=[ReflectionUtils]
- "reflection_reflectionutils_reflectionutils_gethandle": ".getHandle()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/reflection/ReflectionUtils.java:L167 | neighbors=[ReflectionUtils]
- "reflection_reflectionutils_reflectionutils_getnmsclass": ".getNMSClass()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/reflection/ReflectionUtils.java:L116 | neighbors=[ReflectionUtils]
- "reflection_reflectionutils_reflectionutils_reflectionutils": ".ReflectionUtils()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/reflection/ReflectionUtils.java:L106 | neighbors=[ReflectionUtils]
- "reflection_titles_titles_cleartitle": ".clearTitle()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/reflection/Titles.java:L136 | neighbors=[Titles]
- "reflection_titles_titles_sendtitle": ".sendTitle()" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/reflection/Titles.java:L113 | neighbors=[Titles]
- "rematchmanager": "RematchManager" | kind=code-symbol | neighbors=[BharatPVP]
- "reportdata": "ReportData" | kind=code-symbol | neighbors=[ReportManager]
- "repository_databaserepository_databaserepository_databaserepository": ".DatabaseRepository()" | kind=code-symbol | source=Plugins/BMCCoinFlip/src/main/java/com/sryel/bmccoinflip/repository/DatabaseRepository.java:L18 | neighbors=[DatabaseRepository]
- "return": "return" | kind=code-symbol | neighbors=[ChatListener]
- "roleflag": "RoleFlag" | kind=code-symbol | neighbors=[LandsIntegrationHandler]
- "routing_externallimboroutingtest_externallimboroutingtest_testauthcommandsinterceptedanddeniedfrombackend": ".testAuthCommandsInterceptedAndDeniedFromBackend()" | kind=code-symbol | source=Plugins/bharatmc-login/src/test/java/com/bharatmc/login/routing/ExternalLimboRoutingTest.java:L164 | neighbors=[ExternalLimboRoutingTest]
- "routing_externallimboroutingtest_externallimboroutingtest_testbedrockplayerbypasseslimbo": ".testBedrockPlayerBypassesLimbo()" | kind=code-symbol | source=Plugins/bharatmc-login/src/test/java/com/bharatmc/login/routing/ExternalLimboRoutingTest.java:L122 | neighbors=[ExternalLimboRoutingTest]
- "routing_externallimboroutingtest_externallimboroutingtest_testfailclosedgatedenieswhenlimbounavailable": ".testFailClosedGateDeniesWhenLimboUnavailable()" | kind=code-symbol | source=Plugins/bharatmc-login/src/test/java/com/bharatmc/login/routing/ExternalLimboRoutingTest.java:L150 | neighbors=[ExternalLimboRoutingTest]
- "routing_externallimboroutingtest_externallimboroutingtest_testfailclosedgateredirectstolimbo": ".testFailClosedGateRedirectsToLimbo()" | kind=code-symbol | source=Plugins/bharatmc-login/src/test/java/com/bharatmc/login/routing/ExternalLimboRoutingTest.java:L135 | neighbors=[ExternalLimboRoutingTest]
- "routing_externallimboroutingtest_externallimboroutingtest_testpremiumplayerbypasseslimbo": ".testPremiumPlayerBypassesLimbo()" | kind=code-symbol | source=Plugins/bharatmc-login/src/test/java/com/bharatmc/login/routing/ExternalLimboRoutingTest.java:L109 | neighbors=[ExternalLimboRoutingTest]
- "routing_externallimboroutingtest_externallimboroutingtest_testunauthenticatedplayerroutedtolimbo": ".testUnauthenticatedPlayerRoutedToLimbo()" | kind=code-symbol | source=Plugins/bharatmc-login/src/test/java/com/bharatmc/login/routing/ExternalLimboRoutingTest.java:L95 | neighbors=[ExternalLimboRoutingTest]
- "savetask": "SaveTask" | kind=code-symbol | neighbors=[AsyncSaver]
- "scheduler_bukkitschedulerimpl_bukkitschedulerimpl_bukkitschedulerimpl": ".BukkitSchedulerImpl()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/BukkitSchedulerImpl.java:L13 | neighbors=[BukkitSchedulerImpl]
- "scheduler_bukkitschedulerimpl_bukkitschedulerimpl_runtasklater": ".runTaskLater()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/BukkitSchedulerImpl.java:L23 | neighbors=[BukkitSchedulerImpl]
- "scheduler_bukkitschedulerimpl_bukkitschedulerimpl_runtasktimer": ".runTaskTimer()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/BukkitSchedulerImpl.java:L17 | neighbors=[BukkitSchedulerImpl]
- "scheduler_foliaschedulerimpl_foliaschedulerimpl_foliaschedulerimpl": ".FoliaSchedulerImpl()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/FoliaSchedulerImpl.java:L13 | neighbors=[FoliaSchedulerImpl]
- "scheduler_foliaschedulerimpl_foliaschedulerimpl_runtask": ".runTask()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/FoliaSchedulerImpl.java:L41 | neighbors=[FoliaSchedulerImpl]
- "scheduler_foliaschedulerimpl_foliaschedulerimpl_runtaskforentity": ".runTaskForEntity()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/FoliaSchedulerImpl.java:L49 | neighbors=[FoliaSchedulerImpl]
- "scheduler_foliaschedulerimpl_foliaschedulerimpl_runtasklater": ".runTaskLater()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/FoliaSchedulerImpl.java:L30 | neighbors=[FoliaSchedulerImpl]
- "scheduler_foliaschedulerimpl_foliaschedulerimpl_runtasktimer": ".runTaskTimer()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/FoliaSchedulerImpl.java:L17 | neighbors=[FoliaSchedulerImpl]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-192.json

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
