# Node Description Batch 100 of 118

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

- "redis_redissyncmanager_redissyncmanager_senddeliveryconfirmation": ".sendDeliveryConfirmation()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/redis/RedisSyncManager.java:L313 | neighbors=[RedisSyncManager]
- "redis_redissyncmanager_redissyncmanager_sendglobalbroadcast": ".sendGlobalBroadcast()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/redis/RedisSyncManager.java:L347 | neighbors=[RedisSyncManager]
- "redis_redissyncmanager_redissyncmanager_sendpersonalmessageacrossnetwork": ".sendPersonalMessageAcrossNetwork()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/redis/RedisSyncManager.java:L363 | neighbors=[RedisSyncManager]
- "redis_redissyncmanager_redissyncmanager_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/redis/RedisSyncManager.java:L381 | neighbors=[RedisSyncManager]
- "redis_socialeventenvelope_socialeventenvelope_istargetedtoproxy": ".isTargetedToProxy()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialEventEnvelope.java:L121 | neighbors=[SocialEventEnvelope]
- "redis_socialeventenvelope_socialeventenvelope_parse": ".parse()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialEventEnvelope.java:L79 | neighbors=[SocialEventEnvelope]
- "redis_socialeventenvelope_socialeventenvelope_socialeventenvelope": ".SocialEventEnvelope()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialEventEnvelope.java:L56 | neighbors=[SocialEventEnvelope]
- "redis_socialeventenvelope_socialeventenvelope_tostring": ".toString()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialEventEnvelope.java:L125 | neighbors=[SocialEventEnvelope]
- "redis_socialredismanager_socialredismanager_connect": ".connect()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialRedisManager.java:L28 | neighbors=[SocialRedisManager]
- "redis_socialredismanager_socialredismanager_isclosed": ".isClosed()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialRedisManager.java:L139 | neighbors=[SocialRedisManager]
- "redis_socialredismanager_socialredismanager_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialRedisManager.java:L134 | neighbors=[SocialRedisManager]
- "redis_socialredismanager_socialredismanager_socialredismanager": ".SocialRedisManager()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialRedisManager.java:L23 | neighbors=[SocialRedisManager]
- "redis_socialstreamconsumer_socialstreamconsumer_gettotalacked": ".getTotalAcked()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L284 | neighbors=[SocialStreamConsumer]
- "redis_socialstreamconsumer_socialstreamconsumer_gettotalnonfoundation": ".getTotalNonFoundation()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L286 | neighbors=[SocialStreamConsumer]
- "redis_socialstreamconsumer_socialstreamconsumer_gettotalparseerrors": ".getTotalParseErrors()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L285 | neighbors=[SocialStreamConsumer]
- "redis_socialstreamconsumer_socialstreamconsumer_gettotalreceived": ".getTotalReceived()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L283 | neighbors=[SocialStreamConsumer]
- "redis_socialstreamconsumer_socialstreamconsumer_socialstreamconsumer": ".SocialStreamConsumer()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L40 | neighbors=[SocialStreamConsumer]
- "redis_socialstreamconsumer_socialstreamconsumer_start": ".start()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L47 | neighbors=[SocialStreamConsumer]
- "redis_socialstreamconsumer_socialstreamconsumer_stop": ".stop()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L62 | neighbors=[SocialStreamConsumer]
- "redisconnectionpool": "RedisConnectionPool" | kind=code-symbol | neighbors=[RedisManager]
- "reportmanager": "ReportManager" | kind=code-symbol | neighbors=[ReportCommand.java]
- "routing_externallimboroutingtest_externallimboroutingtest_testauthcommandsinterceptedanddeniedfrombackend": ".testAuthCommandsInterceptedAndDeniedFromBackend()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/routing/ExternalLimboRoutingTest.java:L164 | neighbors=[ExternalLimboRoutingTest]
- "routing_externallimboroutingtest_externallimboroutingtest_testbedrockplayerbypasseslimbo": ".testBedrockPlayerBypassesLimbo()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/routing/ExternalLimboRoutingTest.java:L122 | neighbors=[ExternalLimboRoutingTest]
- "routing_externallimboroutingtest_externallimboroutingtest_testfailclosedgatedenieswhenlimbounavailable": ".testFailClosedGateDeniesWhenLimboUnavailable()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/routing/ExternalLimboRoutingTest.java:L150 | neighbors=[ExternalLimboRoutingTest]
- "routing_externallimboroutingtest_externallimboroutingtest_testfailclosedgateredirectstolimbo": ".testFailClosedGateRedirectsToLimbo()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/routing/ExternalLimboRoutingTest.java:L135 | neighbors=[ExternalLimboRoutingTest]
- "routing_externallimboroutingtest_externallimboroutingtest_testpremiumplayerbypasseslimbo": ".testPremiumPlayerBypassesLimbo()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/routing/ExternalLimboRoutingTest.java:L109 | neighbors=[ExternalLimboRoutingTest]
- "routing_externallimboroutingtest_externallimboroutingtest_testunauthenticatedplayerroutedtolimbo": ".testUnauthenticatedPlayerRoutedToLimbo()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/routing/ExternalLimboRoutingTest.java:L95 | neighbors=[ExternalLimboRoutingTest]
- "savetask": "SaveTask" | kind=code-symbol | neighbors=[AsyncSaver]
- "scheduler_bukkitschedulerimpl_bukkitschedulerimpl_bukkitschedulerimpl": ".BukkitSchedulerImpl()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/BukkitSchedulerImpl.java:L13 | neighbors=[BukkitSchedulerImpl]
- "scheduler_bukkitschedulerimpl_bukkitschedulerimpl_runtasklater": ".runTaskLater()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/BukkitSchedulerImpl.java:L23 | neighbors=[BukkitSchedulerImpl]
- "scheduler_bukkitschedulerimpl_bukkitschedulerimpl_runtasktimer": ".runTaskTimer()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/BukkitSchedulerImpl.java:L17 | neighbors=[BukkitSchedulerImpl]
- "scheduler_foliaschedulerimpl_foliaschedulerimpl_foliaschedulerimpl": ".FoliaSchedulerImpl()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/FoliaSchedulerImpl.java:L13 | neighbors=[FoliaSchedulerImpl]
- "scheduler_foliaschedulerimpl_foliaschedulerimpl_runtask": ".runTask()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/FoliaSchedulerImpl.java:L41 | neighbors=[FoliaSchedulerImpl]
- "scheduler_foliaschedulerimpl_foliaschedulerimpl_runtaskforentity": ".runTaskForEntity()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/FoliaSchedulerImpl.java:L49 | neighbors=[FoliaSchedulerImpl]
- "scheduler_foliaschedulerimpl_foliaschedulerimpl_runtasklater": ".runTaskLater()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/FoliaSchedulerImpl.java:L30 | neighbors=[FoliaSchedulerImpl]
- "scheduler_foliaschedulerimpl_foliaschedulerimpl_runtasktimer": ".runTaskTimer()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/FoliaSchedulerImpl.java:L17 | neighbors=[FoliaSchedulerImpl]
- "scheduler_pluginscheduler_pluginscheduler_runtask": ".runTask()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/PluginScheduler.java:L31 | neighbors=[PluginScheduler]
- "scheduler_pluginscheduler_pluginscheduler_runtaskforentity": ".runTaskForEntity()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/PluginScheduler.java:L39 | neighbors=[PluginScheduler]
- "scheduler_pluginscheduler_pluginscheduler_runtasklater": ".runTaskLater()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/PluginScheduler.java:L24 | neighbors=[PluginScheduler]
- "scheduler_pluginscheduler_pluginscheduler_runtasktimer": ".runTaskTimer()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/PluginScheduler.java:L15 | neighbors=[PluginScheduler]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-099.json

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
