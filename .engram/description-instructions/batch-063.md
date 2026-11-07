# Node Description Batch 64 of 118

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

- "util_debuglogger_debuglogger_loginfowithcontext": ".logInfoWithContext()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L335 | neighbors=[DebugLogger, .info()]
- "util_debuglogger_debuglogger_loglifecycle": ".logLifecycle()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L283 | neighbors=[DebugLogger, .info()]
- "util_debuglogger_debuglogger_logperformance": ".logPerformance()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L135 | neighbors=[DebugLogger, .info()]
- "util_debuglogger_debuglogger_logplayerevent": ".logPlayerEvent()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L215 | neighbors=[DebugLogger, .info()]
- "util_debuglogger_debuglogger_logpluginmessage": ".logPluginMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L182 | neighbors=[DebugLogger, .info()]
- "util_debuglogger_debuglogger_logsecurity": ".logSecurity()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L123 | neighbors=[DebugLogger, .warning()]
- "util_debuglogger_debuglogger_logsession": ".logSession()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L100 | neighbors=[DebugLogger, .info()]
- "util_debuglogger_debuglogger_logsuccesswithcontext": ".logSuccessWithContext()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L311 | neighbors=[DebugLogger, .info()]
- "util_debuglogger_debuglogger_logsystem": ".logSystem()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L238 | neighbors=[DebugLogger, .info()]
- "util_debuglogger_debuglogger_logtracewithcontext": ".logTraceWithContext()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L361 | neighbors=[DebugLogger, .info()]
- "util_debuglogger_debuglogger_logwarningwithcontext": ".logWarningWithContext()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L323 | neighbors=[DebugLogger, .warning()]
- "util_debuglogger_debuglogger_logwebsocket": ".logWebSocket()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L194 | neighbors=[DebugLogger, .info()]
- "util_debuglogger_debuglogger_performance": ".performance()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L452 | neighbors=[DebugLogger, .info()]
- "util_debuglogger_debuglogger_placeholder": ".placeholder()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L418 | neighbors=[DebugLogger, .info()]
- "util_debuglogger_debuglogger_proxy": ".proxy()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/util/DebugLogger.java:L217 | neighbors=[DebugLogger, .info()]
- "util_debuglogger_debuglogger_security": ".security()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L484 | neighbors=[DebugLogger, .warning()]
- "util_debuglogger_debuglogger_serverdetection": ".serverDetection()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/util/DebugLogger.java:L210 | neighbors=[DebugLogger, .info()]
- "util_debuglogger_debuglogger_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L499 | neighbors=[DebugLogger, .info()]
- "util_debuglogger_debuglogger_startup": ".startup()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L491 | neighbors=[DebugLogger, .info()]
- "util_debuglogger_debuglogger_trace": ".trace()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L67 | neighbors=[DebugLogger, .info()]
- "util_debuglogger_debuglogger_websocket": ".websocket()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L427 | neighbors=[DebugLogger, .info()]
- "util_debuglogger_debuglogger_websocketmessage": ".websocketMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/DebugLogger.java:L434 | neighbors=[DebugLogger, .info()]
- "util_messagemanager_messagemanager_messagemanager": ".MessageManager()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L25 | neighbors=[MessageManager, .loadMessages()]
- "util_messagemanager_messagemanager_reload": ".reload()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L709 | neighbors=[MessageManager, .loadMessages()]
- "util_messagemanager_messagemanager_reloadmessages": ".reloadMessages()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/util/MessageManager.java:L91 | neighbors=[MessageManager, .loadMessages()]
- "util_minimessageutil_minimessageutil_parse": ".parse()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MiniMessageUtil.java:L34 | neighbors=[MiniMessageUtil, .parseLegacyOrMiniMessage()]
- "util_minimessageutil_minimessageutil_sendtitlecomponents": ".sendTitleComponents()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MiniMessageUtil.java:L937 | neighbors=[MiniMessageUtil, .sendTitle()]
- "util_redirectutil_redirectutil_buildcandidatelist": ".buildCandidateList()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/RedirectUtil.java:L60 | neighbors=[RedirectUtil, .releaseAndRedirect()]
- "util_redirectutil_redirectutil_trynextcandidate": ".tryNextCandidate()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/RedirectUtil.java:L109 | neighbors=[RedirectUtil, .releaseAndRedirect()]
- "util_redisnumberutils": "RedisNumberUtils.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/RedisNumberUtils.java:L1 | neighbors=[f95cf5d feat(social): shared redis conn…, RedisNumberUtils]
- "util_redisnumberutils_redisnumberutils": "RedisNumberUtils" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/RedisNumberUtils.java:L3 | neighbors=[RedisNumberUtils.java, .toLong()]
- "util_scheduler_scheduler_runtask": ".runTask()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Scheduler.java:L32 | neighbors=[Scheduler, .runTaskForEntity()]
- "util_scheduler_scheduler_runtaskforentity": ".runTaskForEntity()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Scheduler.java:L92 | neighbors=[Scheduler, .runTask()]
- "util_text_text_color": ".color()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Text.java:L14 | neighbors=[Text, .strip()]
- "util_text_text_strip": ".strip()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Text.java:L18 | neighbors=[Text, .color()]
- "utils_actionutils_actionutils_getsoundbyname": ".getSoundByName()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ActionUtils.java:L57 | neighbors=[ActionUtils, .playSound()]
- "utils_actionutils_actionutils_playsound": ".playSound()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ActionUtils.java:L39 | neighbors=[ActionUtils, .getSoundByName()]
- "utils_bharatmcbanner_bharatmcbanner_displaymainbanner": ".displayMainBanner()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/utils/BharatMCBanner.java:L27 | neighbors=[BharatMCBanner, .displayFullStartupSequence()]
- "utils_bharatmcbanner_bharatmcbanner_displaystartupbanner": ".displayStartupBanner()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/utils/BharatMCBanner.java:L79 | neighbors=[BharatMCBanner, .displayFullStartupSequence()]
- "utils_bharatmcbanner_bharatmcbanner_displayversionbanner": ".displayVersionBanner()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/utils/BharatMCBanner.java:L59 | neighbors=[BharatMCBanner, .displayFullStartupSequence()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-063.json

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
