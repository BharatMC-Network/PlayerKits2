# Node Description Batch 25 of 127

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
- "events_playerauthsuccessevent": "PlayerAuthSuccessEvent.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerAuthSuccessEvent.java:L1 | neighbors=[PlayerAuthSuccessEvent, Player, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "events_playerauthsuccessevent_playerauthsuccessevent": "PlayerAuthSuccessEvent" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerAuthSuccessEvent.java:L9 | neighbors=[PlayerAuthSuccessEvent.java, .getPlayer(), .PlayerAuthSuccessEvent(), Player]
- "events_playerlogoutevent": "PlayerLogoutEvent.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerLogoutEvent.java:L1 | neighbors=[PlayerLogoutEvent, Player, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "events_playerlogoutevent_playerlogoutevent": "PlayerLogoutEvent" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerLogoutEvent.java:L8 | neighbors=[PlayerLogoutEvent.java, .getPlayer(), .PlayerLogoutEvent(), Player]
- "events_playerregisterevent": "PlayerRegisterEvent.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerRegisterEvent.java:L1 | neighbors=[PlayerRegisterEvent, Player, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "events_playerregisterevent_playerregisterevent": "PlayerRegisterEvent" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/api/events/PlayerRegisterEvent.java:L8 | neighbors=[PlayerRegisterEvent.java, .getPlayer(), .PlayerRegisterEvent(), Player]
- "exceptions_apiexception": "ApiException.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/exceptions/ApiException.java:L1 | neighbors=[ApiException, JsonObject, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "exceptions_apiexception_apiexception_getuserfriendlymessage": ".getUserFriendlyMessage()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/exceptions/ApiException.java:L70 | neighbors=[ApiException, .getCurrentBalance(), .getRequestedAmount(), .isInsufficientBalance()]
- "find_text": "find_text.js" | kind=code-symbol | source=find_text.js:L1 | neighbors=[13fe33d chore: update bharatmc-docs and…, fs, path, searchDir()]
- "friendmanager": "FriendManager" | kind=code-symbol | neighbors=[PlayerConnectionListener.java, PlayerConnectionListener, BharatMCSocial.java, BharatMCSocial]
- "genericobjectpool": "GenericObjectPool" | kind=code-symbol | neighbors=[RedisManager.java, RedisManager, SocialRedisManager.java, SocialRedisManager]
- "gui_guimanager_guimanager_contentslots": ".contentSlots()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L330 | neighbors=[GuiManager, .openBounties(), .openHistory(), .openHunters()]
- "gui_guimanager_guimanager_fill": ".fill()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L272 | neighbors=[GuiManager, .createAnimationInventory(), .namedItem(), .openConfirm()]
- "gui_guimanager_guimanager_formattime": ".formatTime()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L357 | neighbors=[GuiManager, .openBounties(), .openHistory(), .openSearch()]
- "gui_guimanager_guimanager_head": ".head()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L246 | neighbors=[GuiManager, .coinFlipItem(), .updateAnimation(), .openConfirm()]
- "gui_guimanager_guimanager_openbedrocksearch": ".openBedrockSearch()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L437 | neighbors=[GuiManager, .value(), .wantedLabel(), .openSearch()]
- "gui_guimanager_guimanager_opennewestbounties": ".openNewestBounties()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L62 | neighbors=[GuiManager, .handleClick(), .openBounties(), .reopenPaged()]
- "gui_guimanager_guimanager_openselfbountymenu": ".openSelfBountyMenu()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L215 | neighbors=[GuiManager, .handleClick(), .decorate(), .sound()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-024.json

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
