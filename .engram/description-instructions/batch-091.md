# Node Description Batch 92 of 206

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

- "item_kititemtrimdata": "KitItemTrimData.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItemTrimData.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, KitItemTrimData]
- "items_customitemservice_customitemservice_enchantmentbyname": ".enchantmentByName()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/items/CustomItemService.java:L280 | neighbors=[CustomItemService, .configuredEnchantments()]
- "items_customitemservice_customitemservice_formatexpirationdate": ".formatExpirationDate()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/items/CustomItemService.java:L298 | neighbors=[CustomItemService, .refreshLore()]
- "items_customitemservice_customitemservice_getdurationtext": ".getDurationText()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/items/CustomItemService.java:L127 | neighbors=[CustomItemService, .refreshLore()]
- "items_customitemservice_customitemservice_iscustomtool": ".isCustomTool()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/items/CustomItemService.java:L107 | neighbors=[CustomItemService, .getToolType()]
- "items_customitemservice_customitemservice_material": ".material()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/items/CustomItemService.java:L208 | neighbors=[CustomItemService, .createTool()]
- "items_customitemservice_customitemservice_message": ".message()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/items/CustomItemService.java:L200 | neighbors=[CustomItemService, .expireEffects()]
- "items_customitemservice_customitemservice_removeexactfrominventory": ".removeExactFromInventory()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/items/CustomItemService.java:L242 | neighbors=[CustomItemService, .consumeIfExpired()]
- "jailedplayer": "JailedPlayer" | kind=code-symbol | neighbors=[JailMenu, JailManager]
- "jobs_commandjobmanager_commandjobmanager_executeinstantcommandforplayer": ".executeInstantCommandForPlayer()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L870 | neighbors=[CommandJobManager, .executeCommand()]
- "jobs_commandjobmanager_commandjobmanager_extractvoteid": ".extractVoteId()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1219 | neighbors=[CommandJobManager, .buildSuccessMessageKey()]
- "jobs_commandjobmanager_commandjobmanager_getonlineplayersdata": ".getOnlinePlayersData()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L934 | neighbors=[CommandJobManager, .fetchAndProcessJobs()]
- "jobs_commandjobmanager_commandjobmanager_getqueuedjobscountforplayer": ".getQueuedJobsCountForPlayer()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1001 | neighbors=[CommandJobManager, .getJob()]
- "jobs_commandjobmanager_commandjobmanager_processannouncementnotification": ".processAnnouncementNotification()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L1027 | neighbors=[CommandJobManager, .processBroadcastAnnouncement()]
- "jobs_commandjobmanager_commandjobmanager_processchangelognotification": ".processChangelogNotification()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L1103 | neighbors=[CommandJobManager, .processBroadcastAnnouncement()]
- "jobs_commandjobmanager_commandjobmanager_processmilestone": ".processMilestone()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L810 | neighbors=[CommandJobManager, .processBroadcastAnnouncement()]
- "jobs_commandjobmanager_commandjobmanager_processpackagereceived": ".processPackageReceived()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L830 | neighbors=[CommandJobManager, .processBroadcastAnnouncement()]
- "jobs_commandjobmanager_commandjobmanager_processserverevent": ".processServerEvent()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L793 | neighbors=[CommandJobManager, .processBroadcastAnnouncement()]
- "jobs_commandjobmanager_commandjobmanager_routebroadcasttoallservers": ".routeBroadcastToAllServers()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L390 | neighbors=[CommandJobManager, .executeCommandOnServer()]
- "jobs_commandjobmanager_commandjobmanager_safeparseint": ".safeParseInt()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1177 | neighbors=[CommandJobManager, .executeCommand()]
- "jobs_commandjobmanager_commandjobmanager_sanitizecommand": ".sanitizeCommand()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1118 | neighbors=[CommandJobManager, .executeCommand()]
- "jobs_commandjobmanager_commandjobmanager_sanitizeplayername": ".sanitizePlayerName()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1145 | neighbors=[CommandJobManager, .executeCommand()]
- "jobs_commandjobmanager_commandjobmanager_sendbroadcastmessagetoserver": ".sendBroadcastMessageToServer()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L699 | neighbors=[CommandJobManager, .routeBroadcastToRegisteredServers()]
- "jobs_commandjobmanager_commandjobmanager_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1189 | neighbors=[CommandJobManager, .getJob()]
- "jobs_commandjobmanager_offlineplayerjob_getqueuedtime": ".getQueuedTime()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1026 | neighbors=[.cleanupOldOfflineJobs(), OfflinePlayerJob]
- "jobs_commandjobmanager_offlineplayerjob_incrementretry": ".incrementRetry()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1028 | neighbors=[.onPlayerJoin(), OfflinePlayerJob]
- "jobs_commandjobmanager_playerdata": "PlayerData" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L921 | neighbors=[CommandJobManager.java, .PlayerData()]
- "jobs_orderinfo": "OrderInfo.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/OrderInfo.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, OrderInfo]
- "kb_knockbackmanager_knockbackmanager_knockbackmanager": ".KnockbackManager()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/kb/KnockbackManager.java:L15 | neighbors=[KnockbackManager, .loadDefaults()]
- "kb_knockbackmanager_knockbackmanager_loaddefaults": ".loadDefaults()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/kb/KnockbackManager.java:L20 | neighbors=[KnockbackManager, .KnockbackManager()]
- "kitmanager": "KitManager" | kind=code-symbol | neighbors=[BharatPVP.java, BharatPVP]
- "kits_kitintegrationmanager_kitintegrationmanager_isinventoryfull": ".isInventoryFull()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/kits/KitIntegrationManager.java:L39 | neighbors=[KitIntegrationManager, .giveKit()]
- "kits_kitintegrationmanager_kitresult_fail": ".fail()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/kits/KitIntegrationManager.java:L55 | neighbors=[.giveKit(), KitResult]
- "kits_kitintegrationmanager_kitresult_fallback": ".fallback()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/kits/KitIntegrationManager.java:L56 | neighbors=[.giveKit(), KitResult]
- "kits_kitintegrationmanager_kitresult_success": ".success()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/kits/KitIntegrationManager.java:L54 | neighbors=[.giveKit(), KitResult]
- "kits_kitmanager_kitmanager_applysumo": ".applySumo()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/kits/KitManager.java:L182 | neighbors=[KitManager, .applyKit()]
- "kits_kitmanager_kitmanager_applytrims": ".applyTrims()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/kits/KitManager.java:L229 | neighbors=[KitManager, .applyKit()]
- "kits_kitmanager_kitmanager_deserializeitems": ".deserializeItems()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/kits/KitManager.java:L298 | neighbors=[KitManager, .applyKit()]
- "kits_kitmanager_kitmanager_getkitdata": ".getKitData()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/kits/KitManager.java:L50 | neighbors=[KitManager, .applyKit()]
- "kits_kitmanager_kitmanager_kitmanager": ".KitManager()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/kits/KitManager.java:L18 | neighbors=[KitManager, .loadKits()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-091.json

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
