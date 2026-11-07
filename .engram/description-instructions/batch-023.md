# Node Description Batch 24 of 118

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

- "dependencies_metrics_advancedbarchart": "AdvancedBarChart" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L539 | neighbors=[Metrics.java, .AdvancedBarChart(), .getChartData(), CustomChart]
- "dependencies_metrics_advancedpie": "AdvancedPie" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L649 | neighbors=[Metrics.java, .AdvancedPie(), .getChartData(), CustomChart]
- "dependencies_metrics_customchart_getrequestjsonobject": ".getRequestJsonObject()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L446 | neighbors=[CustomChart, .appendField(), .build(), .submitData()]
- "dependencies_metrics_drilldownpie": "DrilldownPie" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L495 | neighbors=[Metrics.java, CustomChart, .DrilldownPie(), .getChartData()]
- "dependencies_metrics_jsonobjectbuilder_appendfieldunescaped": ".appendFieldUnescaped()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L843 | neighbors=[JsonObjectBuilder, .appendField(), .escape(), .appendNull()]
- "dependencies_metrics_jsonobjectbuilder_escape": ".escape()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L880 | neighbors=[JsonObjectBuilder, .appendField(), .appendFieldUnescaped(), .toString()]
- "dependencies_metrics_metricsbase_senddata": ".sendData()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L365 | neighbors=[MetricsBase, .toString(), .compress(), .submitData()]
- "dependencies_metrics_multilinechart": "MultiLineChart" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L609 | neighbors=[Metrics.java, CustomChart, .getChartData(), .MultiLineChart()]
- "dependencies_metrics_simplebarchart": "SimpleBarChart" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L579 | neighbors=[Metrics.java, CustomChart, .getChartData(), .SimpleBarChart()]
- "dependencies_metrics_simplepie": "SimplePie" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L689 | neighbors=[Metrics.java, CustomChart, .getChartData(), .SimplePie()]
- "dependencies_metrics_singlelinechart": "SingleLineChart" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/dependencies/Metrics.java:L469 | neighbors=[Metrics.java, CustomChart, .getChartData(), .SingleLineChart()]
- "economyhook": "EconomyHook" | kind=code-symbol | neighbors=[CoinFlipPlugin.java, CoinFlipPlugin, CoinFlipManager.java, CoinFlipManager]
- "edit_inventoryeditactionseditmanager_inventoryeditactionseditmanager_clickeditaction": ".clickEditAction()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsEditManager.java:L144 | neighbors=[InventoryEditActionsEditManager, .getActionSlot(), .getType(), .clickInventory()]
- "edit_inventoryeditactionsmanager_inventoryeditactionsmanager_clickinventory": ".clickInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsManager.java:L133 | neighbors=[InventoryEditActionsManager, .clickAddAction(), .openInventory(), .removeAction()]
- "edit_inventoryeditactionsmanager_inventoryeditactionsmanager_getkitactionsfromtype": ".getKitActionsFromType()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsManager.java:L148 | neighbors=[InventoryEditActionsManager, .addAction(), .openInventory(), .removeAction()]
- "edit_inventoryeditactionsmanager_inventoryeditactionsmanager_removeaction": ".removeAction()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsManager.java:L98 | neighbors=[InventoryEditActionsManager, .clickInventory(), .getKitActionsFromType(), .openInventory()]
- "edit_inventoryeditkititemsmanager_inventoryeditkititemsmanager_clickinventory": ".clickInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditKitItemsManager.java:L180 | neighbors=[InventoryEditKitItemsManager, .clickOffHand(), .openInventory(), .saveKitItems()]
- "edit_inventoryeditkititemsmanager_inventoryeditkititemsmanager_clickoffhand": ".clickOffHand()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditKitItemsManager.java:L86 | neighbors=[InventoryEditKitItemsManager, .clickInventory(), .removeItemOffHand(), .setItemOffHand()]
- "edit_inventoryeditmanager_inventoryeditmanager_setcooldown": ".setCooldown()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditManager.java:L329 | neighbors=[InventoryEditManager, .openInventory(), .removeInventoryPlayer(), .writeChat()]
- "edit_inventoryeditrequirementsmanager_inventoryeditrequirementsmanager_clickinventory": ".clickInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditRequirementsManager.java:L118 | neighbors=[InventoryEditRequirementsManager, .clickPrice(), .openInventory(), .setOneTimeRequirements()]
- "edit_inventoryeditrequirementsmanager_inventoryeditrequirementsmanager_openinventory": ".openInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditRequirementsManager.java:L28 | neighbors=[InventoryEditRequirementsManager, .clickInventory(), .setOneTimeRequirements(), .setPrice()]
- "embedded_embeddedauthcoordinator_embeddedauthcoordinator_cleanup": ".cleanup()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthCoordinator.java:L549 | neighbors=[EmbeddedAuthCoordinator, .cancelAuthTimeout(), .cleanupWaiting(), .releaseAndRedirect()]
- "embedded_embeddedauthcoordinator_embeddedauthcoordinator_getserver": ".getServer()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthCoordinator.java:L66 | neighbors=[EmbeddedAuthCoordinator, .onPlayReady(), .resolvePlayer(), .transitionToWaiting()]
- "embedded_embeddedauthcoordinator_embeddedauthcoordinator_isauthenticated": ".isAuthenticated()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthCoordinator.java:L275 | neighbors=[EmbeddedAuthCoordinator, .onPlayReady(), .releaseAndRedirect(), .transitionToWaiting()]
- "embedded_embeddedauthcoordinator_embeddedauthcoordinator_sendmessage": ".sendMessage()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthCoordinator.java:L297 | neighbors=[EmbeddedAuthCoordinator, .onPlayReady(), .releaseAndRedirect(), .transitionToWaiting()]
- "embedded_embeddedauthsession_embeddedauthsession_handlefinishedupdate": ".handleFinishedUpdate()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L710 | neighbors=[EmbeddedAuthSession, .channelRead(), .advanceState(), .enterPlay()]
- "embedded_embeddedauthsession_embeddedauthsession_handlehandshake": ".handleHandshake()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L436 | neighbors=[EmbeddedAuthSession, .channelRead(), .advanceState(), .getProtocolVersion()]
- "embedded_embeddedauthsession_embeddedauthsession_handleloginacknowledged": ".handleLoginAcknowledged()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L592 | neighbors=[EmbeddedAuthSession, .channelRead(), .advanceState(), .sendConfigurationData()]
- "embedded_embeddedauthsession_embeddedauthsession_handleloginstart": ".handleLoginStart()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L483 | neighbors=[EmbeddedAuthSession, .channelRead(), .getUsername(), .handleLoginStartDirect()]
- "embedded_embeddedauthsession_embeddedauthsession_readvarint": ".readVarInt()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L1217 | neighbors=[EmbeddedAuthSession, .enterPlay(), .handleLoginPluginResponseDirect(), .readString()]
- "embedded_minecraftframedecoder_minecraftframedecoder": "MinecraftFrameDecoder" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/MinecraftFrameDecoder.java:L10 | neighbors=[MinecraftFrameDecoder.java, ByteToMessageDecoder, .decode(), .readVarInt()]
- "embedded_minecraftframeencoder_minecraftframeencoder": "MinecraftFrameEncoder" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/MinecraftFrameEncoder.java:L10 | neighbors=[MinecraftFrameEncoder.java, .encode(), .writeVarInt(), MessageToByteEncoder]
- "embedded_packetwriter_packetwriter_writevarint": ".writeVarInt()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/PacketWriter.java:L27 | neighbors=[PacketWriter, .PacketWriter(), .writeString(), .writeByte()]
- "embeddedauthserver": "EmbeddedAuthServer" | kind=code-symbol | neighbors=[EmbeddedAuthChannelInitializer, EmbeddedAuthCoordinator, EmbeddedAuthSession, BharatLogin]
- "events_playerauthsuccessevent": "PlayerAuthSuccessEvent.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerAuthSuccessEvent.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, PlayerAuthSuccessEvent, Player, e77f6ba Permanent backup of BharatMC V5…]
- "events_playerauthsuccessevent_playerauthsuccessevent": "PlayerAuthSuccessEvent" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerAuthSuccessEvent.java:L9 | neighbors=[PlayerAuthSuccessEvent.java, .getPlayer(), .PlayerAuthSuccessEvent(), Player]
- "events_playerlogoutevent": "PlayerLogoutEvent.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerLogoutEvent.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, PlayerLogoutEvent, Player, e77f6ba Permanent backup of BharatMC V5…]
- "events_playerlogoutevent_playerlogoutevent": "PlayerLogoutEvent" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerLogoutEvent.java:L8 | neighbors=[PlayerLogoutEvent.java, .getPlayer(), .PlayerLogoutEvent(), Player]
- "events_playerregisterevent": "PlayerRegisterEvent.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerRegisterEvent.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, PlayerRegisterEvent, Player, e77f6ba Permanent backup of BharatMC V5…]
- "events_playerregisterevent_playerregisterevent": "PlayerRegisterEvent" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerRegisterEvent.java:L8 | neighbors=[PlayerRegisterEvent.java, .getPlayer(), .PlayerRegisterEvent(), Player]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-023.json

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
