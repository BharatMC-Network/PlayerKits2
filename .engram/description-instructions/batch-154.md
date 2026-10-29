# Node Description Batch 155 of 206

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

- "jobs_commandjob_commandjob_setsource": ".setSource()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJob.java:L159 | neighbors=[CommandJob]
- "jobs_commandjob_commandjob_tostring": ".toString()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJob.java:L105 | neighbors=[CommandJob]
- "jobs_commandjobmanager_commandjobmanager_commandjobmanager": ".CommandJobManager()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L51 | neighbors=[CommandJobManager]
- "jobs_commandjobmanager_commandjobmanager_extractmetadatavalue": ".extractMetadataValue()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L1292 | neighbors=[CommandJobManager]
- "jobs_commandjobmanager_commandjobmanager_getmemorystats": ".getMemoryStats()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1110 | neighbors=[CommandJobManager]
- "jobs_commandjobmanager_commandjobmanager_getqueuedjobscount": ".getQueuedJobsCount()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L994 | neighbors=[CommandJobManager]
- "jobs_commandjobmanager_commandjobmanager_updateapiclient": ".updateApiClient()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L66 | neighbors=[CommandJobManager]
- "jobs_commandjobmanager_offlineplayerjob_getretrycount": ".getRetryCount()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1027 | neighbors=[OfflinePlayerJob]
- "jobs_commandjobmanager_offlineplayerjob_offlineplayerjob": ".OfflinePlayerJob()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1020 | neighbors=[OfflinePlayerJob]
- "jobs_commandjobmanager_playerdata_playerdata": ".PlayerData()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L925 | neighbors=[PlayerData]
- "jobs_orderinfo_orderinfo_getamount": ".getAmount()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/OrderInfo.java:L58 | neighbors=[OrderInfo]
- "jobs_orderinfo_orderinfo_getcommands": ".getCommands()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/OrderInfo.java:L57 | neighbors=[OrderInfo]
- "jobs_orderinfo_orderinfo_getitemsdisplay": ".getItemsDisplay()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/OrderInfo.java:L29 | neighbors=[OrderInfo]
- "jobs_orderinfo_orderinfo_getorderid": ".getOrderId()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/OrderInfo.java:L54 | neighbors=[OrderInfo]
- "jobs_orderinfo_orderinfo_getplayername": ".getPlayerName()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/OrderInfo.java:L55 | neighbors=[OrderInfo]
- "jobs_orderinfo_orderinfo_getserver": ".getServer()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/OrderInfo.java:L56 | neighbors=[OrderInfo]
- "jobs_orderinfo_orderinfo_orderinfo": ".OrderInfo()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/OrderInfo.java:L17 | neighbors=[OrderInfo]
- "jobs_orderinfo_orderinfo_setamount": ".setAmount()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/OrderInfo.java:L59 | neighbors=[OrderInfo]
- "joinstate": "JoinState" | kind=code-symbol | neighbors=[JoinResult]
- "jsonobjectbuilder": "JsonObjectBuilder" | kind=code-symbol | neighbors=[MetricsBase]
- "kb_knockbackmanager_knockbackmanager_applyknockback": ".applyKnockback()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/kb/KnockbackManager.java:L26 | neighbors=[KnockbackManager]
- "kbprofile": "KBProfile" | kind=code-symbol | neighbors=[KnockbackManager]
- "keyallmode": "KeyallMode" | kind=code-symbol | neighbors=[KeyallManager]
- "keyfactory": "KeyFactory" | kind=code-symbol | neighbors=[ECDHKeyManager]
- "keypair": "KeyPair" | kind=code-symbol | neighbors=[ECDHKeyManager]
- "keypairgenerator": "KeyPairGenerator" | kind=code-symbol | neighbors=[ECDHKeyManager]
- "kiteditormanager": "KitEditorManager" | kind=code-symbol | neighbors=[BharatPVP]
- "kititembannerdata": "KitItemBannerData" | kind=code-symbol | neighbors=[KitItem]
- "kititembookdata": "KitItemBookData" | kind=code-symbol | neighbors=[KitItem]
- "kititemcustommodelcomponentdata": "KitItemCustomModelComponentData" | kind=code-symbol | neighbors=[KitItem]
- "kititemfireworkdata": "KitItemFireworkData" | kind=code-symbol | neighbors=[KitItem]
- "kititempotiondata": "KitItemPotionData" | kind=code-symbol | neighbors=[KitItem]
- "kititemtrimdata": "KitItemTrimData" | kind=code-symbol | neighbors=[KitItem]
- "kits_kiteditormanager_kiteditormanager_entereditor": ".enterEditor()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/kits/KitEditorManager.java:L21 | neighbors=[KitEditorManager]
- "kits_kiteditormanager_kiteditormanager_isediting": ".isEditing()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/kits/KitEditorManager.java:L55 | neighbors=[KitEditorManager]
- "kits_kiteditormanager_kiteditormanager_kiteditormanager": ".KitEditorManager()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/kits/KitEditorManager.java:L16 | neighbors=[KitEditorManager]
- "kits_kiteditormanager_kiteditormanager_leaveeditor": ".leaveEditor()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/kits/KitEditorManager.java:L46 | neighbors=[KitEditorManager]
- "kits_kiteditormanager_kiteditormanager_seteditorlocation": ".setEditorLocation()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/kits/KitEditorManager.java:L59 | neighbors=[KitEditorManager]
- "kits_kitintegrationmanager_kitintegrationmanager_getplayerkitshook": ".getPlayerKitsHook()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/kits/KitIntegrationManager.java:L20 | neighbors=[KitIntegrationManager]
- "kits_kitintegrationmanager_kitintegrationmanager_kitintegrationmanager": ".KitIntegrationManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/kits/KitIntegrationManager.java:L15 | neighbors=[KitIntegrationManager]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-154.json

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
