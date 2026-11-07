# Node Description Batch 36 of 118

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

- "dependencies_metrics_advancedpie_getchartdata": ".getChartData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L664 | neighbors=[AdvancedPie, .appendField(), .build()]
- "dependencies_metrics_drilldownpie_getchartdata": ".getChartData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L510 | neighbors=[DrilldownPie, .appendField(), .build()]
- "dependencies_metrics_jsonobject": "JsonObject" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L906 | neighbors=[Metrics.java, .JsonObject(), .toString()]
- "dependencies_metrics_metrics_appendplatformdata": ".appendPlatformData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L157 | neighbors=[Metrics, .appendField(), .getPlayerAmount()]
- "dependencies_metrics_metricsbase_metricsbase": ".MetricsBase()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L247 | neighbors=[MetricsBase, .checkRelocation(), .startSubmitting()]
- "dependencies_metrics_metricsbase_startsubmitting": ".startSubmitting()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L307 | neighbors=[MetricsBase, .MetricsBase(), .submitData()]
- "dependencies_metrics_multilinechart_getchartdata": ".getChartData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L624 | neighbors=[MultiLineChart, .appendField(), .build()]
- "dependencies_metrics_simplebarchart_getchartdata": ".getChartData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L594 | neighbors=[SimpleBarChart, .appendField(), .build()]
- "dependencies_metrics_simplepie_getchartdata": ".getChartData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L704 | neighbors=[SimplePie, .appendField(), .build()]
- "dependencies_metrics_singlelinechart_getchartdata": ".getChartData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L484 | neighbors=[SingleLineChart, .appendField(), .build()]
- "donation_donationmanager_donationmanager_processdonation": ".processDonation()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/donation/DonationManager.java:L27 | neighbors=[DonationManager, .processDonationFromJson(), .processDonationFromJsonObject()]
- "edit_inventoryeditactionsmanager_inventoryeditactionsmanager_addaction": ".addAction()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsManager.java:L121 | neighbors=[InventoryEditActionsManager, .getKitActionsFromType(), .openInventory()]
- "edit_inventoryeditdisplaymanager_inventoryeditdisplaymanager_clickinventory": ".clickInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditDisplayManager.java:L139 | neighbors=[InventoryEditDisplayManager, .openInventory(), .saveKitItem()]
- "edit_inventoryeditdisplaymanager_inventoryeditdisplaymanager_getkitactionsfromtype": ".getKitActionsFromType()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditDisplayManager.java:L188 | neighbors=[InventoryEditDisplayManager, .getKitDisplayItemFromType(), .saveKitItem()]
- "edit_inventoryeditdisplaymanager_inventoryeditdisplaymanager_getkitdisplayitemfromtype": ".getKitDisplayItemFromType()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditDisplayManager.java:L166 | neighbors=[InventoryEditDisplayManager, .getKitActionsFromType(), .openInventory()]
- "edit_inventoryeditdisplaymanager_inventoryeditdisplaymanager_openinventory": ".openInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditDisplayManager.java:L31 | neighbors=[InventoryEditDisplayManager, .clickInventory(), .getKitDisplayItemFromType()]
- "edit_inventoryeditdisplaymanager_inventoryeditdisplaymanager_savekititem": ".saveKitItem()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditDisplayManager.java:L107 | neighbors=[InventoryEditDisplayManager, .clickInventory(), .getKitActionsFromType()]
- "edit_inventoryeditkititemsmanager_inventoryeditkititemsmanager_openinventory": ".openInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditKitItemsManager.java:L30 | neighbors=[InventoryEditKitItemsManager, .clickInventory(), .setItemOffHand()]
- "edit_inventoryeditkititemsmanager_inventoryeditkititemsmanager_setitemoffhand": ".setItemOffHand()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditKitItemsManager.java:L119 | neighbors=[InventoryEditKitItemsManager, .clickOffHand(), .openInventory()]
- "edit_inventoryeditmanager_inventoryeditmanager_setautoarmor": ".setAutoArmor()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditManager.java:L313 | neighbors=[InventoryEditManager, .clickInventory(), .openInventory()]
- "edit_inventoryeditmanager_inventoryeditmanager_setonetime": ".setOneTime()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditManager.java:L306 | neighbors=[InventoryEditManager, .clickInventory(), .openInventory()]
- "edit_inventoryeditmanager_inventoryeditmanager_setpermissionrequired": ".setPermissionRequired()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditManager.java:L299 | neighbors=[InventoryEditManager, .clickInventory(), .openInventory()]
- "edit_inventoryeditpositionmanager_inventoryeditpositionmanager_clickinventory": ".clickInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditPositionManager.java:L140 | neighbors=[InventoryEditPositionManager, .openInventory(), .setPosition()]
- "edit_inventoryeditpositionmanager_inventoryeditpositionmanager_setposition": ".setPosition()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditPositionManager.java:L125 | neighbors=[InventoryEditPositionManager, .clickInventory(), .closeInventory()]
- "edit_inventoryeditrequirementsmanager_inventoryeditrequirementsmanager_setonetimerequirements": ".setOneTimeRequirements()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditRequirementsManager.java:L76 | neighbors=[InventoryEditRequirementsManager, .clickInventory(), .openInventory()]
- "embedded_embeddedauthcoordinator_embeddedauthcoordinator_resolveplayer": ".resolvePlayer()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthCoordinator.java:L136 | neighbors=[EmbeddedAuthCoordinator, .onPlayReady(), .getServer()]
- "embedded_embeddedauthpacketcodec_embeddedauthpacketcodec_getknownpackspacketid": ".getKnownPacksPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthPacketCodec.java:L45 | neighbors=[EmbeddedAuthPacketCodec, .createKnownPacks(), .getAdapter()]
- "embedded_embeddedauthpacketcodec_embeddedauthpacketcodec_getregistrysyncpacketid": ".getRegistrySyncPacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthPacketCodec.java:L52 | neighbors=[EmbeddedAuthPacketCodec, .createRegistrySyncPackets(), .getAdapter()]
- "embedded_embeddedauthpacketcodec_embeddedauthpacketcodec_gettagsupdatepacketid": ".getTagsUpdatePacketId()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthPacketCodec.java:L59 | neighbors=[EmbeddedAuthPacketCodec, .createTagsUpdate(), .getAdapter()]
- "embedded_embeddedauthsession_embeddedauthsession_channelinactive": ".channelInactive()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L163 | neighbors=[EmbeddedAuthSession, .cancelKeepAlive(), .cancelPositionLock()]
- "embedded_embeddedauthsession_embeddedauthsession_gettutorialpages": ".getTutorialPages()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L966 | neighbors=[EmbeddedAuthSession, .placeBookInHand(), .sendTutorialBook()]
- "embedded_embeddedauthsession_embeddedauthsession_handleknownpacks": ".handleKnownPacks()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L632 | neighbors=[EmbeddedAuthSession, .channelRead(), .sendConfigurationData()]
- "embedded_embeddedauthsession_embeddedauthsession_handleloginpluginresponse": ".handleLoginPluginResponse()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L584 | neighbors=[EmbeddedAuthSession, .channelRead(), .handleLoginPluginResponseDirect()]
- "embedded_embeddedauthsession_embeddedauthsession_handleloginstartdirect": ".handleLoginStartDirect()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L455 | neighbors=[EmbeddedAuthSession, .handleLoginStart(), .handleLoginPluginResponseDirect()]
- "embedded_embeddedauthsession_embeddedauthsession_placebookinhand": ".placeBookInHand()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L1041 | neighbors=[EmbeddedAuthSession, .enterPlay(), .getTutorialPages()]
- "embedded_embeddedauthsession_embeddedauthsession_readstring": ".readString()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L1224 | neighbors=[EmbeddedAuthSession, .handleLoginPluginResponseDirect(), .readVarInt()]
- "embedded_embeddedauthsession_embeddedauthsession_sendtutorialbook": ".sendTutorialBook()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L1070 | neighbors=[EmbeddedAuthSession, .getTutorialPages(), .triggerTutorialBook()]
- "embedded_embeddedauthsession_embeddedauthsession_triggerdiscordbook": ".triggerDiscordBook()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L360 | neighbors=[EmbeddedAuthSession, .handlePlayRawPacket(), .sendDiscordBook()]
- "embedded_embeddedauthsession_embeddedauthsession_triggertutorialbook": ".triggerTutorialBook()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L342 | neighbors=[EmbeddedAuthSession, .handlePlayRawPacket(), .sendTutorialBook()]
- "embedded_embeddedauthsession_embeddedauthsession_triggerwebsitebook": ".triggerWebsiteBook()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L351 | neighbors=[EmbeddedAuthSession, .handlePlayRawPacket(), .sendWebsiteBook()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-035.json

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
