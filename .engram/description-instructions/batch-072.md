# Node Description Batch 73 of 127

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

- "bharatmcsocial_encode_encoded": "encoded" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/encode.js:L14 | neighbors=[encode.js]
- "bounty_bmcbountyplugin_bmcbountyplugin_bountyservice": ".bountyService()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L146 | neighbors=[BmcBountyPlugin]
- "bounty_bmcbountyplugin_bmcbountyplugin_configs": ".configs()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L134 | neighbors=[BmcBountyPlugin]
- "bounty_bmcbountyplugin_bmcbountyplugin_database": ".database()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L138 | neighbors=[BmcBountyPlugin]
- "bounty_bmcbountyplugin_bmcbountyplugin_databaseexecutor": ".databaseExecutor()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L142 | neighbors=[BmcBountyPlugin]
- "bounty_bmcbountyplugin_bmcbountyplugin_economy": ".economy()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L154 | neighbors=[BmcBountyPlugin]
- "bounty_bmcbountyplugin_bmcbountyplugin_ondisable": ".onDisable()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L78 | neighbors=[BmcBountyPlugin]
- "bounty_bmcbountyplugin_bmcbountyplugin_reloadall": ".reloadAll()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L98 | neighbors=[BmcBountyPlugin]
- "bounty_bmcbountyplugin_bmcbountyplugin_trackingservice": ".trackingService()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/BmcBountyPlugin.java:L150 | neighbors=[BmcBountyPlugin]
- "broadcast_broadcastmanager_broadcastmanager_getactiveevents": ".getActiveEvents()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L60 | neighbors=[BroadcastManager]
- "broadcast_broadcastmanager_broadcastmanager_loadeventsfromfile": ".loadEventsFromFile()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L82 | neighbors=[BroadcastManager]
- "broadcast_broadcastmanager_broadcastmanager_sendeventtoplayer": ".sendEventToPlayer()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L261 | neighbors=[BroadcastManager]
- "broadcast_broadcastmanager_broadcastmanager_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L110 | neighbors=[BroadcastManager]
- "broadcast_broadcastmanager_cachedevent_cachedevent": ".CachedEvent()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/broadcast/BroadcastManager.java:L38 | neighbors=[CachedEvent]
- "broadcastmanager": "BroadcastManager" | kind=code-symbol | neighbors=[BharatSync]
- "bukkittask": "BukkitTask" | kind=code-symbol | neighbors=[BukkitSchedulerImpl.java]
- "capture_guide_capture": "capture()" | kind=code-symbol | source=capture_guide.js:L7 | neighbors=[capture_guide.py]
- "capture_guide_chromium": "{ chromium }" | kind=code-symbol | source=capture_guide.js:L1 | neighbors=[capture_guide.py]
- "capture_guide_fs": "fs" | kind=code-symbol | source=capture_guide.js:L3 | neighbors=[capture_guide.py]
- "capture_guide_path": "path" | kind=code-symbol | source=capture_guide.js:L2 | neighbors=[capture_guide.py]
- "check_account_rows_checkaccountrows": "checkAccountRows()" | kind=code-symbol | source=check_account_rows.js:L3 | neighbors=[check_account_rows.js]
- "check_account_rows_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_account_rows.js:L1 | neighbors=[check_account_rows.js]
- "check_backend_config_main": "main()" | kind=code-symbol | source=check_backend_config.js:L3 | neighbors=[check_backend_config.js]
- "check_backend_config_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_backend_config.js:L1 | neighbors=[check_backend_config.js]
- "check_bundle_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_bundle.js:L1 | neighbors=[check_bundle.js]
- "check_bundle_path": "path" | kind=code-symbol | source=check_bundle.js:L2 | neighbors=[check_bundle.js]
- "check_bundle_test": "test()" | kind=code-symbol | source=check_bundle.js:L3 | neighbors=[check_bundle.js]
- "check_caddy_main": "main()" | kind=code-symbol | source=check_caddy.js:L3 | neighbors=[check_caddy.js]
- "check_caddy_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_caddy.js:L1 | neighbors=[check_caddy.js]
- "check_coupon_debug": "check_coupon_debug.py" | kind=code-symbol | source=check_coupon_debug.py:L1 | neighbors=[9265454 feat(store): debounce reward re…]
- "check_creator_status_main": "main()" | kind=code-symbol | source=check_creator_status.js:L3 | neighbors=[check_creator_status.js]
- "check_creator_status_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_creator_status.js:L1 | neighbors=[check_creator_status.js]
- "check_frontend_bundle_main": "main()" | kind=code-symbol | source=check_frontend_bundle.js:L3 | neighbors=[check_frontend_bundle.js]
- "check_frontend_bundle_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_frontend_bundle.js:L1 | neighbors=[check_frontend_bundle.js]
- "check_frontend_port_main": "main()" | kind=code-symbol | source=check_frontend_port.js:L3 | neighbors=[check_frontend_port.js]
- "check_frontend_port_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_frontend_port.js:L1 | neighbors=[check_frontend_port.js]
- "check_guest_stats_main": "main()" | kind=code-symbol | source=check_guest_stats.js:L3 | neighbors=[check_guest_stats.js]
- "check_guest_stats_nodessh": "{ NodeSSH }" | kind=code-symbol | source=check_guest_stats.js:L1 | neighbors=[check_guest_stats.js]
- "check_missing_usecallback_allfiles": "allFiles" | kind=code-symbol | source=check_missing_usecallback.js:L19 | neighbors=[check_missing_usecallback.js]
- "check_missing_usecallback_fs": "fs" | kind=code-symbol | source=check_missing_usecallback.js:L1 | neighbors=[check_missing_usecallback.js]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-072.json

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
