# Node Description Batch 84 of 118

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

- "item_kititemskulldata_kititemskulldata_getid": ".getId()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemSkullData.java:L26 | neighbors=[KitItemSkullData]
- "item_kititemskulldata_kititemskulldata_getowner": ".getOwner()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemSkullData.java:L14 | neighbors=[KitItemSkullData]
- "item_kititemskulldata_kititemskulldata_gettexture": ".getTexture()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemSkullData.java:L20 | neighbors=[KitItemSkullData]
- "item_kititemskulldata_kititemskulldata_kititemskulldata": ".KitItemSkullData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemSkullData.java:L8 | neighbors=[KitItemSkullData]
- "item_kititemskulldata_kititemskulldata_setid": ".setId()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemSkullData.java:L29 | neighbors=[KitItemSkullData]
- "item_kititemskulldata_kititemskulldata_setowner": ".setOwner()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemSkullData.java:L17 | neighbors=[KitItemSkullData]
- "item_kititemskulldata_kititemskulldata_settexture": ".setTexture()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemSkullData.java:L23 | neighbors=[KitItemSkullData]
- "item_kititemtrimdata_kititemtrimdata_clone": ".clone()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemTrimData.java:L29 | neighbors=[KitItemTrimData]
- "item_kititemtrimdata_kititemtrimdata_getmaterial": ".getMaterial()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemTrimData.java:L21 | neighbors=[KitItemTrimData]
- "item_kititemtrimdata_kititemtrimdata_getpattern": ".getPattern()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemTrimData.java:L13 | neighbors=[KitItemTrimData]
- "item_kititemtrimdata_kititemtrimdata_kititemtrimdata": ".KitItemTrimData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemTrimData.java:L8 | neighbors=[KitItemTrimData]
- "item_kititemtrimdata_kititemtrimdata_setmaterial": ".setMaterial()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemTrimData.java:L25 | neighbors=[KitItemTrimData]
- "item_kititemtrimdata_kititemtrimdata_setpattern": ".setPattern()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemTrimData.java:L17 | neighbors=[KitItemTrimData]
- "jobs_commandjob_commandjob_commandjob": ".CommandJob()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJob.java:L21 | neighbors=[CommandJob]
- "jobs_commandjob_commandjob_getcommand": ".getCommand()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJob.java:L146 | neighbors=[CommandJob]
- "jobs_commandjob_commandjob_getexecutecommand": ".getExecuteCommand()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJob.java:L147 | neighbors=[CommandJob]
- "jobs_commandjob_commandjob_getid": ".getId()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJob.java:L142 | neighbors=[CommandJob]
- "jobs_commandjob_commandjob_getmetadata": ".getMetadata()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJob.java:L150 | neighbors=[CommandJob]
- "jobs_commandjob_commandjob_getminecraftusername": ".getMinecraftUsername()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJob.java:L143 | neighbors=[CommandJob]
- "jobs_commandjob_commandjob_getorderid": ".getOrderId()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJob.java:L151 | neighbors=[CommandJob]
- "jobs_commandjob_commandjob_getpackagename": ".getPackageName()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJob.java:L149 | neighbors=[CommandJob]
- "jobs_commandjob_commandjob_getplayer": ".getPlayer()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJob.java:L144 | neighbors=[CommandJob]
- "jobs_commandjob_commandjob_getplayeruuid": ".getPlayerUuid()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJob.java:L97 | neighbors=[CommandJob]
- "jobs_commandjob_commandjob_getserver": ".getServer()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJob.java:L145 | neighbors=[CommandJob]
- "jobs_commandjob_commandjob_getsource": ".getSource()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJob.java:L152 | neighbors=[CommandJob]
- "jobs_commandjob_commandjob_getstatus": ".getStatus()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJob.java:L148 | neighbors=[CommandJob]
- "jobs_commandjob_commandjob_isforceexecute": ".isForceExecute()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJob.java:L153 | neighbors=[CommandJob]
- "jobs_commandjob_commandjob_setmetadata": ".setMetadata()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJob.java:L157 | neighbors=[CommandJob]
- "jobs_commandjob_commandjob_setorderid": ".setOrderId()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJob.java:L158 | neighbors=[CommandJob]
- "jobs_commandjob_commandjob_setpackagename": ".setPackageName()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJob.java:L156 | neighbors=[CommandJob]
- "jobs_commandjob_commandjob_setplayeruuid": ".setPlayerUuid()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJob.java:L101 | neighbors=[CommandJob]
- "jobs_commandjob_commandjob_setsource": ".setSource()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJob.java:L159 | neighbors=[CommandJob]
- "jobs_commandjob_commandjob_tostring": ".toString()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJob.java:L105 | neighbors=[CommandJob]
- "jobs_commandjobmanager_commandjobmanager_commandjobmanager": ".CommandJobManager()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L51 | neighbors=[CommandJobManager]
- "jobs_commandjobmanager_commandjobmanager_extractmetadatavalue": ".extractMetadataValue()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L1292 | neighbors=[CommandJobManager]
- "jobs_commandjobmanager_commandjobmanager_getmemorystats": ".getMemoryStats()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1110 | neighbors=[CommandJobManager]
- "jobs_commandjobmanager_commandjobmanager_getqueuedjobscount": ".getQueuedJobsCount()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L994 | neighbors=[CommandJobManager]
- "jobs_commandjobmanager_commandjobmanager_updateapiclient": ".updateApiClient()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L66 | neighbors=[CommandJobManager]
- "jobs_commandjobmanager_offlineplayerjob_getretrycount": ".getRetryCount()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1027 | neighbors=[OfflinePlayerJob]
- "jobs_commandjobmanager_offlineplayerjob_offlineplayerjob": ".OfflinePlayerJob()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1020 | neighbors=[OfflinePlayerJob]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-083.json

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
