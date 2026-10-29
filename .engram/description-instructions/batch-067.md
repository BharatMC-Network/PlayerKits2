# Node Description Batch 68 of 206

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

- "security_malwarescannermanager_detectionhit": "DetectionHit" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/security/MalwareScannerManager.java:L32 | neighbors=[MalwareScannerManager.java, .DetectionHit(), DetectionResult]
- "security_malwarescannermanager_detectionresult": "DetectionResult" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/security/MalwareScannerManager.java:L44 | neighbors=[MalwareScannerManager.java, DetectionHit, .DetectionResult()]
- "security_malwarescannermanager_malwarescannermanager_scanallpluginsjars": ".scanAllPluginsJars()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/security/MalwareScannerManager.java:L116 | neighbors=[MalwareScannerManager, .scanJar(), .scanAndQuarantineOnStartup()]
- "security_malwarescannermanager_malwarescannermanager_scanjar": ".scanJar()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/security/MalwareScannerManager.java:L150 | neighbors=[MalwareScannerManager, .scanAllPluginsJars(), .extractEvidence()]
- "security_securitymanager_failedattempt_getcount": ".getCount()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/security/SecurityManager.java:L216 | neighbors=[FailedAttempt, .isRateLimited(), .recordFailedAttempt()]
- "serverinfo": "ServerInfo" | kind=code-symbol | neighbors=[EmbeddedAuthServer.java, EmbeddedAuthServer, ExternalLimboRoutingTest.java]
- "service_bountyservice_bountyservice_addbounty": ".addBounty()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L53 | neighbors=[BountyService, .broadcastAdded(), .safeName()]
- "service_bountyservice_bountyservice_broadcastadded": ".broadcastAdded()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L338 | neighbors=[BountyService, .addBounty(), .safeName()]
- "service_bountyservice_bountyservice_checkclaimeligibility": ".checkClaimEligibility()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L249 | neighbors=[BountyService, .sameAddress(), .processBountyClaim()]
- "service_bountyservice_bountyservice_finishclaim": ".finishClaim()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L311 | neighbors=[BountyService, .releaseClaimLock(), .processBountyClaim()]
- "service_bountyservice_bountyservice_releaseclaimlock": ".releaseClaimLock()" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/service/BountyService.java:L49 | neighbors=[BountyService, .finishClaim(), .processBountyClaim()]
- "service_coinflipmanager_coinflipmanager_cancel": ".cancel()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L232 | neighbors=[CoinFlipManager, .refund(), .saveActiveFlips()]
- "service_coinflipmanager_coinflipmanager_cancelallfor": ".cancelAllFor()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L246 | neighbors=[CoinFlipManager, .refund(), .saveActiveFlips()]
- "service_coinflipmanager_coinflipmanager_isoncooldown": ".isOnCooldown()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L55 | neighbors=[CoinFlipManager, .create(), .reserveForJoin()]
- "service_coinflipmanager_coinflipmanager_readstoredflips": ".readStoredFlips()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L379 | neighbors=[CoinFlipManager, .loadActiveFlips(), .loadAndRefundPreviousFlips()]
- "service_coinflipmanager_coinflipmanager_shutdown": ".shutdown()" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L293 | neighbors=[CoinFlipManager, .refund(), .saveActiveFlips()]
- "servicelocator": "ServiceLocator" | kind=code-symbol | neighbors=[BMCVCommand.java, BharatSyncVelocity.java, BharatSyncVelocity]
- "socialredismanager": "SocialRedisManager" | kind=code-symbol | neighbors=[SocialStreamConsumer, BharatMCSocial.java, BharatMCSocial]
- "storage_orderdatabase_orderdatabase_createtables": ".createTables()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/storage/OrderDatabase.java:L107 | neighbors=[OrderDatabase, .getConnection(), .OrderDatabase()]
- "storage_orderdatabase_orderdatabase_fromresultset": ".fromResultSet()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/storage/OrderDatabase.java:L238 | neighbors=[OrderDatabase, .loadByOwner(), .loadWithQuery()]
- "storage_orderdatabase_orderdatabase_loadbyowner": ".loadByOwner()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/storage/OrderDatabase.java:L211 | neighbors=[OrderDatabase, .fromResultSet(), .getConnection()]
- "storage_orderdatabase_orderdatabase_orderdatabase": ".OrderDatabase()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/storage/OrderDatabase.java:L24 | neighbors=[OrderDatabase, .createTables(), .initializeConnection()]
- "store_storemodule_storemodule_handleadmincheck": ".handleAdminCheck()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/StoreModule.java:L321 | neighbors=[StoreModule, .handleBalance(), .onCommand()]
- "store_storemodule_storemodule_handlebalance": ".handleBalance()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/StoreModule.java:L138 | neighbors=[StoreModule, .handleAdminCheck(), .onCommand()]
- "store_storemodule_storemodule_handlepinata": ".handlePinata()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/StoreModule.java:L333 | neighbors=[StoreModule, .isEnabled(), .onCommand()]
- "sync_bharatsync_bharatsync_onenable": ".onEnable()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L73 | neighbors=[BharatSync, .registerServer(), .startScheduledTask()]
- "sync_bharatsync_bharatsync_startscheduledtask": ".startScheduledTask()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L288 | neighbors=[BharatSync, .onEnable(), .reloadPluginConfig()]
- "teamrole": "TeamRole" | kind=code-symbol | neighbors=[TeamCommands.java, TeamSnapshot, Team]
- "titles_titleapi_titleapi_getnmsclass": ".getNMSClass()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/libs/titles/TitleAPI.java:L27 | neighbors=[TitleAPI, .sendPacket(), .sendTitle()]
- "titles_titleapi_titleapi_sendpacket": ".sendPacket()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/libs/titles/TitleAPI.java:L17 | neighbors=[TitleAPI, .getNMSClass(), .sendTitle()]
- "titles_titleapi_titleapi_sendtitle": ".sendTitle()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/libs/titles/TitleAPI.java:L37 | neighbors=[TitleAPI, .getNMSClass(), .sendPacket()]
- "tracking_expirationtracker_expirationtracker_scandroppeditems": ".scanDroppedItems()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/tracking/ExpirationTracker.java:L129 | neighbors=[ExpirationTracker, .scanDroppedItem(), .start()]
- "tracking_expirationtracker_expirationtracker_scaninventory": ".scanInventory()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/tracking/ExpirationTracker.java:L87 | neighbors=[ExpirationTracker, .validateStack(), .scanPlayer()]
- "tracking_expirationtracker_expirationtracker_scanplayer": ".scanPlayer()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/tracking/ExpirationTracker.java:L96 | neighbors=[ExpirationTracker, .scanInventory(), .start()]
- "ui_cosmeticsgui_cosmeticsgui_openkilleffects": ".openKillEffects()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/CosmeticsGui.java:L81 | neighbors=[CosmeticsGui, .createCosmeticItem(), .openMain()]
- "ui_cosmeticsgui_cosmeticsgui_openkillmessages": ".openKillMessages()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/CosmeticsGui.java:L119 | neighbors=[CosmeticsGui, .createCosmeticItem(), .openMain()]
- "ui_cosmeticsgui_cosmeticsgui_openmatchintros": ".openMatchIntros()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/CosmeticsGui.java:L45 | neighbors=[CosmeticsGui, .createCosmeticItem(), .openMain()]
- "ui_duelkitselectorgui_duelkitselectorgui": "DuelKitSelectorGui" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/DuelKitSelectorGui.java:L12 | neighbors=[DuelKitSelectorGui.java, LegacyComponentSerializer, .open()]
- "ui_duelroundselectorgui_duelroundselectorgui": "DuelRoundSelectorGui" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/DuelRoundSelectorGui.java:L11 | neighbors=[DuelRoundSelectorGui.java, LegacyComponentSerializer, .open()]
- "ui_ffasectorgui_ffasectorgui": "FFASectorGui" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ui/FFASectorGui.java:L13 | neighbors=[FFASectorGui.java, LegacyComponentSerializer, .open()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-067.json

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
