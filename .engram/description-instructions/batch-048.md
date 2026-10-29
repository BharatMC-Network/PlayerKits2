# Node Description Batch 49 of 206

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

- "manager_staffmanager_staffmanager_handlejoin": ".handleJoin()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/StaffManager.java:L178 | neighbors=[StaffManager, .isAutoVanishEnabled(), .setVanish(), .hasAutoVanishDisabled()]
- "manager_staffmanager_staffmanager_setvanish": ".setVanish()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/StaffManager.java:L171 | neighbors=[StaffManager, .handleJoin(), .setVanishState(), .toggleVanish()]
- "manager_staffmanager_staffmanager_toggleautovanishpreference": ".toggleAutoVanishPreference()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/StaffManager.java:L128 | neighbors=[StaffManager, .isAutoVanishEnabled(), .setAutoVanishPreference(), .saveData()]
- "manager_teammanager_teammanager_checkgraceperiods": ".checkGracePeriods()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L887 | neighbors=[TeamManager, .addLog(), .getTotalLimit(), .removeMember()]
- "manager_teammanager_teammanager_removeally": ".removeAlly()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L620 | neighbors=[TeamManager, .disbandTeam(), .deleteAllyRelationship(), .transferLeadership()]
- "manager_teammanager_teammanager_savesnapshotsync": ".saveSnapshotSync()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L226 | neighbors=[TeamManager, .saveSnapshotInternal(), .saveTeam(), .saveTeamSync()]
- "manager_teamsnapshot": "TeamSnapshot.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamSnapshot.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Location, TeamSnapshot, Team]
- "manager_teleportmanager_teleportmanager_cancelwarmup": ".cancelWarmup()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeleportManager.java:L120 | neighbors=[TeleportManager, .handleQuit(), .teleportWithWarmup(), .run()]
- "manager_thememanager": "ThemeManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ThemeManager.java:L1 | neighbors=[f18bed0 feat(ticketing): unified multi-…, BharatCore, FileConfiguration, ThemeManager]
- "manager_tpamanager_tparequest": "TpaRequest" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TpaManager.java:L104 | neighbors=[TpaManager.java, .isExpired(), .TpaRequest(), Type]
- "manager_warpsmanager_warpsmanager_save": ".save()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WarpsManager.java:L154 | neighbors=[WarpsManager, .deleteWarp(), .saveSync(), .setWarp()]
- "manager_worldmanager_worldmanager_loadworldfromconfig": ".loadWorldFromConfig()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WorldManager.java:L60 | neighbors=[WorldManager, .load(), .loadWorld(), .createWorld()]
- "manager_worldmanager_worldmanager_removeworld": ".removeWorld()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WorldManager.java:L224 | neighbors=[WorldManager, .deleteWorld(), .save(), .unloadWorld()]
- "managers_inventorymanager_inventorymanager_clickinventory": ".clickInventory()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L192 | neighbors=[InventoryManager, .clickOnActionItem(), .clickOnKitItem(), .clickOnOpenInventoryItem()]
- "managers_kitsmanager_kitsmanager_getkitbyname": ".getKitByName()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/KitsManager.java:L50 | neighbors=[KitsManager, .createKit(), .deleteKit(), .giveKit()]
- "managers_messagerouter_messagerouter_deliverdecryptedmessagetoplayer": ".deliverDecryptedMessageToPlayer()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L242 | neighbors=[MessageRouter, .isPurged(), .sendActionBar(), .sendChat()]
- "managers_messagerouter_messagerouter_ispurged": ".isPurged()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L295 | neighbors=[MessageRouter, .deliverDecryptedMessageToPlayer(), .deliverUnencryptedMessage(), .routePrivateMessage()]
- "managers_messagesmanager": "MessagesManager.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/MessagesManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, ChatColor, MessagesManager, Pattern]
- "managers_movementtracker": "MovementTracker.java" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/MovementTracker.java:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…, Location, MovementTracker, Player]
- "managers_playerdatamanager_playerdatamanager_getplayerbyuuid": ".getPlayerByUUID()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L56 | neighbors=[PlayerDataManager, .getKitCooldown(), .isKitBought(), .isKitOneTime()]
- "managers_playerdatamanager_playerdatamanager_managejoin": ".manageJoin()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L186 | neighbors=[PlayerDataManager, .addPlayer(), .getPlayer(), .updatePlayerName()]
- "managers_updatecheckermanager_updatecheckermanager": "UpdateCheckerManager" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/UpdateCheckerManager.java:L11 | neighbors=[UpdateCheckerManager.java, .check(), .getLatestVersion(), .UpdateCheckerManager()]
- "managers_verifymanager_verifymanager_verifykit": ".verifyKit()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/VerifyManager.java:L72 | neighbors=[VerifyManager, .verify(), .verifyActions(), .verifyItem()]
- "matchmaking_queuemanager_queuemanager_startqueuetickheartbeat": ".startQueueTickHeartbeat()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/matchmaking/QueueManager.java:L111 | neighbors=[QueueManager, .QueueManager(), .createMatch(), .remove()]
- "matchmaking_rematchmanager": "RematchManager.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/matchmaking/RematchManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, RematchManager, Player]
- "messages_velocitymessagesender_velocitymessagesender_broadcastmessage": ".broadcastMessage()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L108 | neighbors=[VelocityMessageSender, .replaceDonorPlaceholders(), .sendMessage(), .broadcastMessages()]
- "messages_velocitymessagesender_velocitymessagesender_sendmessagetoallplayersonserver": ".sendMessageToAllPlayersOnServer()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L295 | neighbors=[VelocityMessageSender, .sendMessagesToAllPlayersOnServerDelaye…, .sendMessage(), .sendMessageToAllPlayersOnServerDelayed…]
- "minecraftchannelidentifier": "MinecraftChannelIdentifier" | kind=code-symbol | neighbors=[BharatLogin, VelocityMessageSender.java, VelocityMessageSender, BharatSyncVelocity.java]
- "model_playerprofile": "PlayerProfile.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerProfile.java:L1 | neighbors=[166e706 Fix missing listener block for …, b228fc5 Sync: SEO improvements and vari…, e77f6ba Permanent backup of BharatMC V5…, PlayerProfile]
- "model_playerresolution": "PlayerResolution.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/PlayerResolution.java:L1 | neighbors=[8020bf4 feat(core): implement vanish pr…, PlayerResolution, OfflinePlayer, Player]
- "model_savedlocation": "SavedLocation.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/SavedLocation.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, bukkit, Location, SavedLocation]
- "node_bharatnode_bharatnode_loadpluginconfig": ".loadPluginConfig()" | kind=code-symbol | source=Plugins/BharatNode/src/main/java/com/bharatmc/node/BharatNode.java:L190 | neighbors=[BharatNode, .fetchPublicIp(), .onCommand(), .onEnable()]
- "party_partymanager": "PartyManager.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/party/PartyManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, PartyManager, Player]
- "patterns_hexutils": "HexUtils.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/color/patterns/HexUtils.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, ChatColor, Pattern, HexUtils]
- "patterns_hexutils_hexutils": "HexUtils" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/color/patterns/HexUtils.java:L8 | neighbors=[HexUtils.java, Pattern, .colorize(), .translateHexColorCodes()]
- "pinata_pinataconfigmanager_pinataconfigmanager_toggleenabled": ".toggleEnabled()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataConfigManager.java:L53 | neighbors=[PinataConfigManager, .getConfig(), .isEnabled(), .saveConfig()]
- "pinata_pinatamanager_pinatamanager_onpinatadamage": ".onPinataDamage()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L282 | neighbors=[PinataManager, .despawnPinata(), .giveLoot(), .processHit()]
- "placeholdermanager": "PlaceholderManager" | kind=code-symbol | neighbors=[BMCCommand.java, BMCCommand, MessageManager.java, MessageManager]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getglobalvotes": ".getGlobalVotes()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L512 | neighbors=[ComprehensivePlaceholderExpansion, .getCacheDuration(), .triggerBackgroundGlobalVotesRefresh(), .onRequest()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getplayerpackages": ".getPlayerPackages()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L622 | neighbors=[ComprehensivePlaceholderExpansion, .getCacheDuration(), .triggerBackgroundPackagesRefresh(), .onRequest()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-048.json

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
