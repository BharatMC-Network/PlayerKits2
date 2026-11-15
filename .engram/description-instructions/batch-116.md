# Node Description Batch 117 of 126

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

- "type": "Type" | kind=code-symbol | neighbors=[ItemUtils.java]
- "update_admin_nav_content": "content" | kind=code-symbol | source=update_admin_nav.js:L3 | neighbors=[update_admin_nav.js]
- "update_admin_nav_fs": "fs" | kind=code-symbol | source=update_admin_nav.js:L1 | neighbors=[update_admin_nav.js]
- "update_app_routes_content": "content" | kind=code-symbol | source=update_app_routes.js:L3 | neighbors=[update_app_routes.js]
- "update_app_routes_fs": "fs" | kind=code-symbol | source=update_app_routes.js:L1 | neighbors=[update_app_routes.js]
- "update_coupon_flag_main": "main()" | kind=code-symbol | source=update_coupon_flag.js:L4 | neighbors=[update_coupon_flag.js]
- "update_coupon_flag_nodessh": "{ NodeSSH }" | kind=code-symbol | source=update_coupon_flag.js:L1 | neighbors=[update_coupon_flag.js]
- "update_coupon_flag_path": "path" | kind=code-symbol | source=update_coupon_flag.js:L2 | neighbors=[update_coupon_flag.js]
- "update_db_quota_main": "main()" | kind=code-symbol | source=update_db_quota.js:L4 | neighbors=[update_db_quota.js]
- "update_db_quota_nodessh": "{ NodeSSH }" | kind=code-symbol | source=update_db_quota.js:L1 | neighbors=[update_db_quota.js]
- "update_db_quota_path": "path" | kind=code-symbol | source=update_db_quota.js:L2 | neighbors=[update_db_quota.js]
- "updatecheckermanager": "UpdateCheckerManager" | kind=code-symbol | neighbors=[PlayerKits2]
- "usercommandrouter": "UserCommandRouter" | kind=code-symbol | neighbors=[BharatLogin]
- "util_asynchelper_asynchelper_asynchelper": ".AsyncHelper()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/AsyncHelper.java:L21 | neighbors=[AsyncHelper]
- "util_asynchelper_asynchelper_run": ".run()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/AsyncHelper.java:L29 | neighbors=[AsyncHelper]
- "util_asynchelper_asynchelper_supply": ".supply()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/AsyncHelper.java:L24 | neighbors=[AsyncHelper]
- "util_asyncsaver_asyncsaver_asyncsaver": ".AsyncSaver()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/AsyncSaver.java:L23 | neighbors=[AsyncSaver]
- "util_asyncsaver_savetask_savetask": ".SaveTask()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/AsyncSaver.java:L53 | neighbors=[SaveTask]
- "util_authdebug_authdebug_authdebug": ".AuthDebug()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthDebug.java:L18 | neighbors=[AuthDebug]
- "util_authdebug_authdebug_invariantviolation": ".invariantViolation()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthDebug.java:L91 | neighbors=[AuthDebug]
- "util_authdebug_authdebug_isdebugenabled": ".isDebugEnabled()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthDebug.java:L24 | neighbors=[AuthDebug]
- "util_authdebug_authdebug_log": ".log()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthDebug.java:L56 | neighbors=[AuthDebug]
- "util_authdebug_authdebug_logbedrockdebug": ".logBedrockDebug()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthDebug.java:L73 | neighbors=[AuthDebug]
- "util_authdebug_authdebug_setdebugenabled": ".setDebugEnabled()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthDebug.java:L20 | neighbors=[AuthDebug]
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

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-116.json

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
