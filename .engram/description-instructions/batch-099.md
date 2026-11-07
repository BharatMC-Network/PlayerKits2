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
For an entity node (any other kind — e.g. a person, place, event, object),
describe what the entity is and its role, grounded in its type, its
relations (neighbors) and the provided citations/evidence — e.g.
"Lady Carfax, a wealthy heiress who disappears en route to Lausanne.".
Ground entity descriptions in the citations/evidence when present; do not
speculate beyond the context, so a node with no supporting context may be
left out of the reply.
Write every description in English (en). Do not switch languages.
No marketing language.
Respond ONLY with a JSON object mapping each node id (as a string) to its
one-sentence description — no prose, no markdown fences.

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
- "scheduler_taskhandle_taskhandle_cancel": ".cancel()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/TaskHandle.java:L10 | neighbors=[TaskHandle]
- "scripts_core_bm25_init": ".__init__()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L285 | neighbors=[BM25]
- "scripts_core_rationale_274": "Apply longest-first synonym substitution at token boundaries." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L274 | neighbors=[_normalize()]
- "scripts_core_rationale_283": "BM25 ranking algorithm for text search" | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L283 | neighbors=[BM25]
- "scripts_core_rationale_297": "Lowercase, normalize synonyms, split, remove punctuation, filter stopwords" | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L297 | neighbors=[.tokenize()]
- "scripts_core_rationale_303": "Build BM25 index from documents" | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L303 | neighbors=[.fit()]
- "scripts_core_rationale_324": "Score all documents against query" | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L324 | neighbors=[.score()]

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
