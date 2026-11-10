# Node Description Batch 103 of 120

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
LANGUAGE: each entry has a `lang=` marker giving the language of its source.
Write that entry's description in EXACTLY that language. Do not translate to
a single common language — match each node's source language individually.
No marketing language.
Respond ONLY with a JSON object mapping each node id (as a string) to its
one-sentence description — no prose, no markdown fences.

- "redis_socialstreamconsumer_socialstreamconsumer_gettotalreceived": ".getTotalReceived()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L283 | neighbors=[SocialStreamConsumer] | lang=en
- "redis_socialstreamconsumer_socialstreamconsumer_socialstreamconsumer": ".SocialStreamConsumer()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L40 | neighbors=[SocialStreamConsumer] | lang=en
- "redis_socialstreamconsumer_socialstreamconsumer_start": ".start()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L47 | neighbors=[SocialStreamConsumer] | lang=en
- "redis_socialstreamconsumer_socialstreamconsumer_stop": ".stop()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialStreamConsumer.java:L62 | neighbors=[SocialStreamConsumer] | lang=en
- "redisconnectionpool": "RedisConnectionPool" | kind=code-symbol | neighbors=[RedisManager] | lang=en
- "reportmanager": "ReportManager" | kind=code-symbol | neighbors=[ReportCommand.java] | lang=en
- "routing_externallimboroutingtest_externallimboroutingtest_testauthcommandsinterceptedanddeniedfrombackend": ".testAuthCommandsInterceptedAndDeniedFromBackend()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/routing/ExternalLimboRoutingTest.java:L164 | neighbors=[ExternalLimboRoutingTest] | lang=en
- "routing_externallimboroutingtest_externallimboroutingtest_testbedrockplayerbypasseslimbo": ".testBedrockPlayerBypassesLimbo()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/routing/ExternalLimboRoutingTest.java:L122 | neighbors=[ExternalLimboRoutingTest] | lang=en
- "routing_externallimboroutingtest_externallimboroutingtest_testfailclosedgatedenieswhenlimbounavailable": ".testFailClosedGateDeniesWhenLimboUnavailable()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/routing/ExternalLimboRoutingTest.java:L150 | neighbors=[ExternalLimboRoutingTest] | lang=en
- "routing_externallimboroutingtest_externallimboroutingtest_testfailclosedgateredirectstolimbo": ".testFailClosedGateRedirectsToLimbo()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/routing/ExternalLimboRoutingTest.java:L135 | neighbors=[ExternalLimboRoutingTest] | lang=en
- "routing_externallimboroutingtest_externallimboroutingtest_testpremiumplayerbypasseslimbo": ".testPremiumPlayerBypassesLimbo()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/routing/ExternalLimboRoutingTest.java:L109 | neighbors=[ExternalLimboRoutingTest] | lang=en
- "routing_externallimboroutingtest_externallimboroutingtest_testunauthenticatedplayerroutedtolimbo": ".testUnauthenticatedPlayerRoutedToLimbo()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/test/java/com/bharatmc/login/routing/ExternalLimboRoutingTest.java:L95 | neighbors=[ExternalLimboRoutingTest] | lang=en
- "savetask": "SaveTask" | kind=code-symbol | neighbors=[AsyncSaver] | lang=en
- "scheduler_bukkitschedulerimpl_bukkitschedulerimpl_bukkitschedulerimpl": ".BukkitSchedulerImpl()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/BukkitSchedulerImpl.java:L13 | neighbors=[BukkitSchedulerImpl] | lang=en
- "scheduler_bukkitschedulerimpl_bukkitschedulerimpl_runtasklater": ".runTaskLater()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/BukkitSchedulerImpl.java:L23 | neighbors=[BukkitSchedulerImpl] | lang=en
- "scheduler_bukkitschedulerimpl_bukkitschedulerimpl_runtasktimer": ".runTaskTimer()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/BukkitSchedulerImpl.java:L17 | neighbors=[BukkitSchedulerImpl] | lang=en
- "scheduler_foliaschedulerimpl_foliaschedulerimpl_foliaschedulerimpl": ".FoliaSchedulerImpl()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/FoliaSchedulerImpl.java:L13 | neighbors=[FoliaSchedulerImpl] | lang=en
- "scheduler_foliaschedulerimpl_foliaschedulerimpl_runtask": ".runTask()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/FoliaSchedulerImpl.java:L41 | neighbors=[FoliaSchedulerImpl] | lang=en
- "scheduler_foliaschedulerimpl_foliaschedulerimpl_runtaskforentity": ".runTaskForEntity()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/FoliaSchedulerImpl.java:L49 | neighbors=[FoliaSchedulerImpl] | lang=en
- "scheduler_foliaschedulerimpl_foliaschedulerimpl_runtasklater": ".runTaskLater()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/FoliaSchedulerImpl.java:L30 | neighbors=[FoliaSchedulerImpl] | lang=en
- "scheduler_foliaschedulerimpl_foliaschedulerimpl_runtasktimer": ".runTaskTimer()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/FoliaSchedulerImpl.java:L17 | neighbors=[FoliaSchedulerImpl] | lang=en
- "scheduler_pluginscheduler_pluginscheduler_runtask": ".runTask()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/PluginScheduler.java:L31 | neighbors=[PluginScheduler] | lang=en
- "scheduler_pluginscheduler_pluginscheduler_runtaskforentity": ".runTaskForEntity()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/PluginScheduler.java:L39 | neighbors=[PluginScheduler] | lang=en
- "scheduler_pluginscheduler_pluginscheduler_runtasklater": ".runTaskLater()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/PluginScheduler.java:L24 | neighbors=[PluginScheduler] | lang=en
- "scheduler_pluginscheduler_pluginscheduler_runtasktimer": ".runTaskTimer()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/PluginScheduler.java:L15 | neighbors=[PluginScheduler] | lang=en
- "scheduler_taskhandle_taskhandle_cancel": ".cancel()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/scheduler/TaskHandle.java:L10 | neighbors=[TaskHandle] | lang=en
- "scripts_core_bm25_init": ".__init__()" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L285 | neighbors=[BM25] | lang=en
- "scripts_core_rationale_274": "Apply longest-first synonym substitution at token boundaries." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L274 | neighbors=[_normalize()] | lang=en
- "scripts_core_rationale_283": "BM25 ranking algorithm for text search" | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L283 | neighbors=[BM25] | lang=en
- "scripts_core_rationale_297": "Lowercase, normalize synonyms, split, remove punctuation, filter stopwords" | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L297 | neighbors=[.tokenize()] | lang=en
- "scripts_core_rationale_303": "Build BM25 index from documents" | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L303 | neighbors=[.fit()] | lang=en
- "scripts_core_rationale_324": "Score all documents against query" | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L324 | neighbors=[.score()] | lang=en
- "scripts_core_rationale_346": "All indexed terms, for suggestion/typo-recovery purposes." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L346 | neighbors=[.vocabulary()] | lang=en
- "scripts_core_rationale_364": "Return rows and the verified signature of the bytes they came from." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L364 | neighbors=[_load_csv_snapshot()] | lang=en
- "scripts_core_rationale_382": "Load CSV rows from a stable, signature-verified snapshot." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L382 | neighbors=[_load_csv()] | lang=en
- "scripts_core_rationale_387": "Fitted index with cache identity covering fields and scorer version." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L387 | neighbors=[_get_bm25()] | lang=en
- "scripts_core_rationale_417": "Calibrated search returning results, index, and internal diagnostics." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L417 | neighbors=[_search_csv_detailed()] | lang=en
- "scripts_core_rationale_467": "Backward-compatible internal search tuple used by existing callers/tests." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L467 | neighbors=[_search_csv()] | lang=en
- "scripts_core_rationale_484": "Nearest known vocabulary terms for a query that returned 0 hits,\r     so the cal" | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L484 | neighbors=[_suggest_terms()] | lang=en
- "scripts_core_rationale_505": "Suggest complete public identities so a retry can bypass score thresholds." | kind=entity | source=.agents/skills/ui-ux-pro-max/scripts/core.py:L505 | neighbors=[_suggest_identities()] | lang=pt

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-102.json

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
