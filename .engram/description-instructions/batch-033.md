# Node Description Batch 34 of 115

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
- "embedded_embeddedauthsession_embeddedauthsession_gettutorialpages": ".getTutorialPages()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L963 | neighbors=[EmbeddedAuthSession, .placeBookInHand(), .sendTutorialBook()]
- "embedded_embeddedauthsession_embeddedauthsession_handleknownpacks": ".handleKnownPacks()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L632 | neighbors=[EmbeddedAuthSession, .channelRead(), .sendConfigurationData()]
- "embedded_embeddedauthsession_embeddedauthsession_handleloginpluginresponse": ".handleLoginPluginResponse()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L584 | neighbors=[EmbeddedAuthSession, .channelRead(), .handleLoginPluginResponseDirect()]
- "embedded_embeddedauthsession_embeddedauthsession_handleloginstartdirect": ".handleLoginStartDirect()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L455 | neighbors=[EmbeddedAuthSession, .handleLoginStart(), .handleLoginPluginResponseDirect()]
- "embedded_embeddedauthsession_embeddedauthsession_placebookinhand": ".placeBookInHand()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L1038 | neighbors=[EmbeddedAuthSession, .enterPlay(), .getTutorialPages()]
- "embedded_embeddedauthsession_embeddedauthsession_readstring": ".readString()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L1221 | neighbors=[EmbeddedAuthSession, .handleLoginPluginResponseDirect(), .readVarInt()]
- "embedded_embeddedauthsession_embeddedauthsession_sendtutorialbook": ".sendTutorialBook()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L1067 | neighbors=[EmbeddedAuthSession, .getTutorialPages(), .triggerTutorialBook()]
- "embedded_embeddedauthsession_embeddedauthsession_triggerdiscordbook": ".triggerDiscordBook()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L360 | neighbors=[EmbeddedAuthSession, .handlePlayRawPacket(), .sendDiscordBook()]
- "embedded_embeddedauthsession_embeddedauthsession_triggertutorialbook": ".triggerTutorialBook()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L342 | neighbors=[EmbeddedAuthSession, .handlePlayRawPacket(), .sendTutorialBook()]
- "embedded_embeddedauthsession_embeddedauthsession_triggerwebsitebook": ".triggerWebsiteBook()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L351 | neighbors=[EmbeddedAuthSession, .handlePlayRawPacket(), .sendWebsiteBook()]
- "embedded_packetwriter_packetwriter_writebyte": ".writeByte()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/PacketWriter.java:L68 | neighbors=[PacketWriter, .writeVarInt(), .writeVarLong()]
- "embedded_packetwriter_packetwriter_writestring": ".writeString()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/PacketWriter.java:L51 | neighbors=[PacketWriter, .writeBytes(), .writeVarInt()]
- "error_errorhandler_errorhandler_geterrorstats": ".getErrorStats()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/error/ErrorHandler.java:L149 | neighbors=[ErrorHandler, .getCount(), .getLastErrorTime()]
- "exceptions_insufficientbalanceexception": "InsufficientBalanceException.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/exceptions/InsufficientBalanceException.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, InsufficientBalanceException, e77f6ba Permanent backup of BharatMC V5…]
- "gui_guimanager_guimanager_isbountypage": ".isBountyPage()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L311 | neighbors=[GuiManager, .handleClick(), .navigation()]
- "gui_guimanager_guimanager_openadmin": ".openAdmin()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L214 | neighbors=[GuiManager, .decorate(), .sound()]
- "gui_guitype": "GuiType.java" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiType.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, 85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…]
- "hooks_bharatcorehook_bharatcorehook_setup": ".setup()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/hooks/BharatCoreHook.java:L25 | neighbors=[BharatCoreHook, .BharatCoreHook(), .isEnabled()]
- "hooks_excellentcrateshook_excellentcrateshook_initialize": ".initialize()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/hooks/ExcellentCratesHook.java:L39 | neighbors=[ExcellentCratesHook, .ExcellentCratesHook(), .isEnabled()]
- "hooks_playerkits2hook_playerkits2hook_getkitnames": ".getKitNames()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/hooks/PlayerKits2Hook.java:L96 | neighbors=[PlayerKits2Hook, .getKitItems(), .isEnabled()]
- "hooks_playerkits2hook_playerkits2hook_initialize": ".initialize()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/hooks/PlayerKits2Hook.java:L45 | neighbors=[PlayerKits2Hook, .isEnabled(), .PlayerKits2Hook()]
- "http_bmccoinapiclient_bmccoinapiclient_getasync": ".getAsync()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/http/BMCCoinApiClient.java:L144 | neighbors=[BMCCoinApiClient, .handleErrorResponse(), .robustlyEncodeEndpoint()]
- "http_bmccoinapiclient_bmccoinapiclient_post": ".post()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/http/BMCCoinApiClient.java:L191 | neighbors=[BMCCoinApiClient, .handleErrorResponse(), .robustlyEncodeEndpoint()]
- "http_bmccoinapiclient_bmccoinapiclient_postasync": ".postAsync()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/http/BMCCoinApiClient.java:L235 | neighbors=[BMCCoinApiClient, .handleErrorResponse(), .robustlyEncodeEndpoint()]
- "impl_twofactorcommand_twofactorcommand_executecommand": ".executeCommand()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/TwoFactorCommand.java:L40 | neighbors=[TwoFactorCommand, .resolveSecret(), .sendFallbackQR()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-033.json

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
