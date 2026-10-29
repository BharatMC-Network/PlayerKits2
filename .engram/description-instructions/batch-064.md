# Node Description Batch 65 of 206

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

- "manager_worldmanager_worldmanager_registerinyml": ".registerInYml()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WorldManager.java:L320 | neighbors=[WorldManager, .createWorld(), .importWorld()]
- "managers_inventorymanager_inventorymanager_clickonkititem": ".clickOnKitItem()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L224 | neighbors=[InventoryManager, .clickInventory(), .openInventory()]
- "managers_inventorymanager_inventorymanager_clickonopeninventoryitem": ".clickOnOpenInventoryItem()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L276 | neighbors=[InventoryManager, .clickInventory(), .openInventory()]
- "managers_kitsmanager_kitsmanager_deletekit": ".deleteKit()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/KitsManager.java:L136 | neighbors=[KitsManager, .getKitByName(), .removeKit()]
- "managers_kitsmanager_kitsmanager_executeaction": ".executeAction()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/KitsManager.java:L385 | neighbors=[KitsManager, .giveKit(), .sendKitActions()]
- "managers_kitsmanager_kitsmanager_sendkitactions": ".sendKitActions()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/KitsManager.java:L420 | neighbors=[KitsManager, .giveKit(), .executeAction()]
- "managers_matchmakingmanager_matchmakingmanager_joinqueue": ".joinQueue()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/MatchmakingManager.java:L32 | neighbors=[MatchmakingManager, .getQueuePositionInZone(), .isInQueue()]
- "managers_messagerouter_messagerouter_routereply": ".routeReply()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L227 | neighbors=[MessageRouter, .routePrivateMessage(), .sendChat()]
- "managers_messagerouter_messagerouter_sendactionbarandchat": ".sendActionBarAndChat()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L270 | neighbors=[MessageRouter, .sendActionBar(), .sendChat()]
- "managers_playercachemanager_playercachemanager_starttask": ".startTask()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/PlayerCacheManager.java:L37 | neighbors=[PlayerCacheManager, .PlayerCacheManager(), .updateCache()]
- "managers_playerdatamanager_playerdatamanager_addplayer": ".addPlayer()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L35 | neighbors=[PlayerDataManager, .getPlayer(), .manageJoin()]
- "managers_playerdatamanager_playerdatamanager_getplayerbyname": ".getPlayerByName()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L64 | neighbors=[PlayerDataManager, .getPlayerUUID(), .resetKitForPlayer()]
- "managers_playerdatamanager_playerdatamanager_manageleave": ".manageLeave()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L230 | neighbors=[PlayerDataManager, .getPlayer(), .removePlayer()]
- "managers_playerdatamanager_playerdatamanager_resetkitforplayer": ".resetKitForPlayer()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L139 | neighbors=[PlayerDataManager, .getPlayer(), .getPlayerByName()]
- "managers_teleportmanager_teleportmanager_processteleport": ".processTeleport()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/TeleportManager.java:L18 | neighbors=[TeleportManager, .executeTeleport(), .getDelayTime()]
- "managers_verifymanager_verifymanager_verify": ".verify()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/VerifyManager.java:L42 | neighbors=[VerifyManager, .verifyInventory(), .verifyKit()]
- "managers_verifymanager_verifymanager_verifyinventory": ".verifyInventory()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/VerifyManager.java:L123 | neighbors=[VerifyManager, .verify(), .verifyItem()]
- "managers_verifymanager_verifymanager_verifyitem": ".verifyItem()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/VerifyManager.java:L172 | neighbors=[VerifyManager, .verifyInventory(), .verifyKit()]
- "managers_zone": "Zone.java" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/Zone.java:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…, Location, Zone]
- "managers_zonemanager_zonemanager_addtriggerblock": ".addTriggerBlock()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/ZoneManager.java:L181 | neighbors=[ZoneManager, .getZones(), .loadZones()]
- "managers_zonemanager_zonemanager_cleartriggerblocks": ".clearTriggerBlocks()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/ZoneManager.java:L210 | neighbors=[ZoneManager, .getZones(), .loadZones()]
- "managers_zonemanager_zonemanager_createzone": ".createZone()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/ZoneManager.java:L117 | neighbors=[ZoneManager, .getZones(), .loadZones()]
- "managers_zonemanager_zonemanager_deletezone": ".deleteZone()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/ZoneManager.java:L144 | neighbors=[ZoneManager, .getZones(), .loadZones()]
- "managers_zonemanager_zonemanager_getzone": ".getZone()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/ZoneManager.java:L221 | neighbors=[ZoneManager, .setQueueEnabled(), .setRtpEnabled()]
- "managers_zonemanager_zonemanager_removetriggerblock": ".removeTriggerBlock()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/ZoneManager.java:L196 | neighbors=[ZoneManager, .getZones(), .loadZones()]
- "managers_zonemanager_zonemanager_setqueueenabled": ".setQueueEnabled()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/ZoneManager.java:L169 | neighbors=[ZoneManager, .getZone(), .getZones()]
- "managers_zonemanager_zonemanager_setrtpenabled": ".setRtpEnabled()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/ZoneManager.java:L157 | neighbors=[ZoneManager, .getZone(), .getZones()]
- "matchmaking_queuemanager_queuemanager_creatematch": ".createMatch()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/matchmaking/QueueManager.java:L259 | neighbors=[QueueManager, .notifyMatchFound(), .startQueueTickHeartbeat()]
- "matchmaking_queuemanager_queuemanager_notifymatchfound": ".notifyMatchFound()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/matchmaking/QueueManager.java:L281 | neighbors=[QueueManager, .createMatch(), .dispatchDirectMatch()]
- "matchmaking_queuemanager_queuemanager_queuemanager": ".QueueManager()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/matchmaking/QueueManager.java:L32 | neighbors=[QueueManager, .startQueueTickHeartbeat(), .startQueueTimerTask()]
- "matchmaking_queuemanager_queuemanager_remove": ".remove()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/matchmaking/QueueManager.java:L92 | neighbors=[QueueManager, .removePlayerFromQueue(), .startQueueTickHeartbeat()]
- "messages_backendmessagesender_backendmessagesender_broadcastmessage": ".broadcastMessage()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L65 | neighbors=[BackendMessageSender, .sendMessage(), .broadcastMessages()]
- "messages_messagemanager_messagemanager_initializedefaultmessages": ".initializeDefaultMessages()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/store/common/messages/MessageManager.java:L33 | neighbors=[MessageManager, .clearMessages(), .MessageManager()]
- "model_blackmarketitem": "BlackMarketItem.java" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/model/BlackMarketItem.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, ItemStack, BlackMarketItem]
- "model_coinflip": "CoinFlip.java" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/model/CoinFlip.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…, CoinFlip]
- "model_kit": "Kit.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/Kit.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, KitItem, Kit]
- "model_kitaction": "KitAction.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/KitAction.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, KitItem, KitAction]
- "model_mail": "Mail.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Mail.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Mail, Timestamp]
- "model_playerdata_playerdata_getname": ".getName()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerData.java:L29 | neighbors=[PlayerData, .getKit(), .resetKit()]
- "model_team_team_getrole": ".getRole()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L116 | neighbors=[Team, .isAdmin(), .isModerator()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-064.json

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
