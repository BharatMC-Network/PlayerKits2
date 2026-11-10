# Node Description Batch 112 of 120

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
- "util_scheduler_scheduler_isclasspresent": ".isClassPresent()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Scheduler.java:L16 | neighbors=[Scheduler]
- "util_scheduler_scheduler_isfolia": ".isFolia()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Scheduler.java:L25 | neighbors=[Scheduler]
- "util_scheduler_scheduler_runtaskasync": ".runTaskAsync()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Scheduler.java:L112 | neighbors=[Scheduler]
- "util_scheduler_scheduler_runtasklater": ".runTaskLater()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Scheduler.java:L50 | neighbors=[Scheduler]
- "util_scheduler_scheduler_runtasktimer": ".runTaskTimer()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Scheduler.java:L71 | neighbors=[Scheduler]
- "util_text_text_money": ".money()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Text.java:L22 | neighbors=[Text]
- "util_text_text_placeholders": ".placeholders()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Text.java:L26 | neighbors=[Text]
- "util_text_text_text": ".Text()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/util/Text.java:L11 | neighbors=[Text]
- "util_threadmanager_threadmanager_runasync": ".runAsync()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/ThreadManager.java:L36 | neighbors=[ThreadManager]
- "util_threadmanager_threadmanager_schedule": ".schedule()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/ThreadManager.java:L43 | neighbors=[ThreadManager]
- "util_threadmanager_threadmanager_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/ThreadManager.java:L50 | neighbors=[ThreadManager]
- "util_threadmanager_threadmanager_threadmanager": ".ThreadManager()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/ThreadManager.java:L19 | neighbors=[ThreadManager]
- "utils_actionutils_actionutils_actionbar": ".actionbar()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ActionUtils.java:L67 | neighbors=[ActionUtils]
- "utils_actionutils_actionutils_closeinventory": ".closeInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ActionUtils.java:L142 | neighbors=[ActionUtils]
- "utils_actionutils_actionutils_consolecommand": ".consoleCommand()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ActionUtils.java:L30 | neighbors=[ActionUtils]
- "utils_actionutils_actionutils_firework": ".firework()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ActionUtils.java:L91 | neighbors=[ActionUtils]
- "utils_actionutils_actionutils_message": ".message()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ActionUtils.java:L22 | neighbors=[ActionUtils]
- "utils_actionutils_actionutils_playercommand": ".playerCommand()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ActionUtils.java:L35 | neighbors=[ActionUtils]
- "utils_actionutils_actionutils_title": ".title()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ActionUtils.java:L74 | neighbors=[ActionUtils]
- "utils_bharatmcbanner_bharatmcbanner_bharatmcbanner": ".BharatMCBanner()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/utils/BharatMCBanner.java:L17 | neighbors=[BharatMCBanner]
- "utils_bharatmcbanner_bharatmcbanner_displaycompletionbanner": ".displayCompletionBanner()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/utils/BharatMCBanner.java:L86 | neighbors=[BharatMCBanner]
- "utils_bharatmcbanner_bharatmcbanner_displayerrorbanner": ".displayErrorBanner()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/utils/BharatMCBanner.java:L94 | neighbors=[BharatMCBanner]
- "utils_bharatmcbanner_bharatmcbanner_displaymessagebanner": ".displayMessageBanner()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/utils/BharatMCBanner.java:L101 | neighbors=[BharatMCBanner]
- "utils_bharatmcbanner_bharatmcbanner_displayprogressstep": ".displayProgressStep()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/utils/BharatMCBanner.java:L108 | neighbors=[BharatMCBanner]
- "utils_bharatmcbanner_bharatmcbanner_forbackend": ".forBackend()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/utils/BharatMCBanner.java:L130 | neighbors=[BharatMCBanner]
- "utils_bharatmcbanner_bharatmcbanner_forvelocity": ".forVelocity()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/utils/BharatMCBanner.java:L123 | neighbors=[BharatMCBanner]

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
