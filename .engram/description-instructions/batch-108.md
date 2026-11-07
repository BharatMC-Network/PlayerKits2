# Node Description Batch 109 of 118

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

- "util_authdebug_authdebug_authdebug": ".AuthDebug()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthDebug.java:L14 | neighbors=[AuthDebug]
- "util_authdebug_authdebug_invariantviolation": ".invariantViolation()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthDebug.java:L85 | neighbors=[AuthDebug]
- "util_authdebug_authdebug_isdebugenabled": ".isDebugEnabled()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthDebug.java:L20 | neighbors=[AuthDebug]
- "util_authdebug_authdebug_log": ".log()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthDebug.java:L52 | neighbors=[AuthDebug]
- "util_authdebug_authdebug_logbedrockdebug": ".logBedrockDebug()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthDebug.java:L68 | neighbors=[AuthDebug]
- "util_authdebug_authdebug_setdebugenabled": ".setDebugEnabled()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthDebug.java:L16 | neighbors=[AuthDebug]
- "util_authutils_authutils_color": ".color()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthUtils.java:L57 | neighbors=[AuthUtils]
- "util_authutils_authutils_generateconnectionid": ".generateConnectionId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthUtils.java:L271 | neighbors=[AuthUtils]
- "util_authutils_authutils_getbedrockdeviceid": ".getBedrockDeviceId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthUtils.java:L256 | neighbors=[AuthUtils]
- "util_authutils_authutils_getmaskedip": ".getMaskedIP()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthUtils.java:L239 | neighbors=[AuthUtils]
- "util_authutils_authutils_isofflineuuid": ".isOfflineUuid()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthUtils.java:L279 | neighbors=[AuthUtils]
- "util_authutils_authutils_shutdowncryptopool": ".shutdownCryptoPool()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthUtils.java:L43 | neighbors=[AuthUtils]
- "util_authutils_authutils_stripbedrockprefix": ".stripBedrockPrefix()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthUtils.java:L173 | neighbors=[AuthUtils]
- "util_cancellabletask_cancellabletask_cancelall": ".cancelAll()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/CancellableTask.java:L77 | neighbors=[CancellableTask]
- "util_cancellabletask_cancellabletask_canceltask": ".cancelTask()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/CancellableTask.java:L62 | neighbors=[CancellableTask]
- "util_cancellabletask_cancellabletask_runasync": ".runAsync()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/CancellableTask.java:L22 | neighbors=[CancellableTask]
- "util_cooldowns_cooldowns_clear": ".clear()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Cooldowns.java:L28 | neighbors=[Cooldowns]
- "util_cooldowns_cooldowns_iscooling": ".isCooling()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Cooldowns.java:L10 | neighbors=[Cooldowns]
- "util_cooldowns_cooldowns_mark": ".mark()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Cooldowns.java:L24 | neighbors=[Cooldowns]
- "util_cooldowns_cooldowns_remaining": ".remaining()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Cooldowns.java:L16 | neighbors=[Cooldowns]
- "util_debuglogger_debuglogger_debuglogger": ".DebugLogger()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L17 | neighbors=[DebugLogger]
- "util_debuglogger_debuglogger_error": ".error()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L41 | neighbors=[DebugLogger]
- "util_debuglogger_debuglogger_logerrorwithcontext": ".logErrorWithContext()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L295 | neighbors=[DebugLogger]
- "util_items_items_head": ".head()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Items.java:L31 | neighbors=[Items]
- "util_items_items_item": ".item()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Items.java:L16 | neighbors=[Items]
- "util_items_items_items": ".Items()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Items.java:L13 | neighbors=[Items]
- "util_loggerutil_loggerutil_createdebuglogger": ".createDebugLogger()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/LoggerUtil.java:L10 | neighbors=[LoggerUtil]
- "util_loggerutil_loggerutil_createerrorlogger": ".createErrorLogger()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/LoggerUtil.java:L14 | neighbors=[LoggerUtil]
- "util_messagemanager_messagemanager_getglobalprefix": ".getGlobalPrefix()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L697 | neighbors=[MessageManager]
- "util_minimessageutil_minimessageutil_convertlegacytominimessage": ".convertLegacyToMiniMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MiniMessageUtil.java:L410 | neighbors=[MiniMessageUtil]
- "util_minimessageutil_minimessageutil_getexamples": ".getExamples()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MiniMessageUtil.java:L1004 | neighbors=[MiniMessageUtil]
- "util_minimessageutil_minimessageutil_initialize": ".initialize()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MiniMessageUtil.java:L27 | neighbors=[MiniMessageUtil]
- "util_minimessageutil_minimessageutil_legacytocomponent": ".legacyToComponent()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MiniMessageUtil.java:L55 | neighbors=[MiniMessageUtil]
- "util_minimessageutil_minimessageutil_legacytominimessage": ".legacyToMiniMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MiniMessageUtil.java:L114 | neighbors=[MiniMessageUtil]
- "util_playerutil_playerutil_getbarename": ".getBareName()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/PlayerUtil.java:L79 | neighbors=[PlayerUtil]
- "util_playerutil_playerutil_getplayerwithvariations": ".getPlayerWithVariations()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/PlayerUtil.java:L13 | neighbors=[PlayerUtil]
- "util_playerutil_playerutil_isplayermatching": ".isPlayerMatching()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/PlayerUtil.java:L61 | neighbors=[PlayerUtil]
- "util_ratelimiter_ratelimiter_tryconsume": ".tryConsume()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/RateLimiter.java:L24 | neighbors=[RateLimiter]
- "util_redisnumberutils_redisnumberutils_tolong": ".toLong()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/RedisNumberUtils.java:L4 | neighbors=[RedisNumberUtils]
- "util_scheduler_scheduler_canceltask": ".cancelTask()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Scheduler.java:L132 | neighbors=[Scheduler]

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
