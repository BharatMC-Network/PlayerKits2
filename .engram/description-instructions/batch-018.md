# Node Description Batch 19 of 121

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

- "edit_inventoryeditactionseditmanager_inventoryeditactionseditmanager_alternateexecutionbeforegivingitems": ".alternateExecutionBeforeGivingItems()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsEditManager.java:L120 | neighbors=[InventoryEditActionsEditManager, .getActionSlot(), .getType(), .openInventory(), .clickInventory()]
- "edit_inventoryeditactionseditmanager_inventoryeditactionseditmanager_getactionslot": ".getActionSlot()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsEditManager.java:L171 | neighbors=[InventoryEditActionsEditManager, .alternateCountAsItem(), .alternateExecutionBeforeGivingItems(), .clickEditAction(), .clickInventory()]
- "edit_inventoryeditactionseditmanager_inventoryeditactionseditmanager_gettype": ".getType()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsEditManager.java:L167 | neighbors=[InventoryEditActionsEditManager, .alternateCountAsItem(), .alternateExecutionBeforeGivingItems(), .clickEditAction(), .clickInventory()]
- "edit_inventoryeditactionseditmanager_inventoryeditactionseditmanager_openinventory": ".openInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsEditManager.java:L31 | neighbors=[InventoryEditActionsEditManager, .alternateCountAsItem(), .alternateExecutionBeforeGivingItems(), .clickInventory(), .editAction()]
- "edit_inventoryeditactionsmanager_inventoryeditactionsmanager_openinventory": ".openInventory()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsManager.java:L32 | neighbors=[InventoryEditActionsManager, .addAction(), .clickInventory(), .getKitActionsFromType(), .removeAction()]
- "embedded_embeddedauthchannelinitializer_embeddedauthchannelinitializer": "EmbeddedAuthChannelInitializer" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthChannelInitializer.java:L32 | neighbors=[EmbeddedAuthChannelInitializer.java, ChannelInitializer, .EmbeddedAuthChannelInitializer(), .initChannel(), EmbeddedAuthServer]
- "embedded_embeddedauthcoordinator_embeddedauthcoordinator_cancelauthtimeout": ".cancelAuthTimeout()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthCoordinator.java:L541 | neighbors=[EmbeddedAuthCoordinator, .cleanup(), .cleanupWaiting(), .onPlayReady(), .transitionToWaiting()]
- "embedded_embeddedauthsession_embeddedauthsession_advancestate": ".advanceState()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L412 | neighbors=[EmbeddedAuthSession, .handleFinishedUpdate(), .handleHandshake(), .handleLoginAcknowledged(), .handleLoginPluginResponseDirect()]
- "embedded_embeddedauthsession_embeddedauthsession_enterplay": ".enterPlay()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L722 | neighbors=[EmbeddedAuthSession, .placeBookInHand(), .readVarInt(), .handleFinishedUpdate(), .handleLoginPluginResponseDirect()]
- "embedded_embeddedauthsession_embeddedauthsession_sendconfigurationdata": ".sendConfigurationData()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L640 | neighbors=[EmbeddedAuthSession, .handleKnownPacks(), .handleLoginAcknowledged(), .getCodecResource(), .getTagsResource()]
- "embedded_minecraftframedecoder": "MinecraftFrameDecoder.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/MinecraftFrameDecoder.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ByteBuf, ByteToMessageDecoder, MinecraftFrameDecoder, f05fa83 fix(protocol): resolve 1.21.11 …]
- "embedded_minecraftframeencoder": "MinecraftFrameEncoder.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/MinecraftFrameEncoder.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ByteBuf, MinecraftFrameEncoder, MessageToByteEncoder, f05fa83 fix(protocol): resolve 1.21.11 …]
- "embedded_packetreader": "PacketReader.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/PacketReader.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ByteBuf, PacketReader, b420254 Fix 1.21.11 Auth-Limbo visual p…, f05fa83 fix(protocol): resolve 1.21.11 …]
- "embedded_packetwriter": "PacketWriter.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/PacketWriter.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ByteBuf, PacketWriter, c3dabcb fix(protocol): remove redundant…, f05fa83 fix(protocol): resolve 1.21.11 …]
- "gui_bountymenuholder": "BountyMenuHolder.java" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/BountyMenuHolder.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BountyMenuHolder, Inventory, InventoryHolder, 85d4ed9 Add Data Import/Export feature]
- "gui_guimanager_guimanager_coinflipitem": ".coinFlipItem()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L237 | neighbors=[GuiManager, .head(), .replace(), .openConfirm(), .openMain()]
- "gui_guimanager_guimanager_nameditem": ".namedItem()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L260 | neighbors=[GuiManager, .createAnimationInventory(), .fill(), .openConfirm(), .openMain()]
- "gui_guimanager_guimanager_navigation": ".navigation()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L318 | neighbors=[GuiManager, .isBountyPage(), .openBounties(), .openHistory(), .openHunters()]
- "gui_guimanager_guimanager_safeset": ".safeSet()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L279 | neighbors=[GuiManager, .createAnimationInventory(), .openConfirm(), .openMain(), .updateAnimation()]
- "gui_guimanager_guimanager_wantedlabel": ".wantedLabel()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L353 | neighbors=[GuiManager, .openBedrockSearch(), .openBounties(), .openSearch(), .wantedStars()]
- "hooks_playerkits2hook_playerkits2hook_isenabled": ".isEnabled()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/hooks/PlayerKits2Hook.java:L89 | neighbors=[PlayerKits2Hook, .getKitItems(), .getKitNames(), .giveKit(), .initialize()]
- "http_bmccoinapiclient_bmccoinapiclient_handleerrorresponse": ".handleErrorResponse()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/http/BMCCoinApiClient.java:L295 | neighbors=[BMCCoinApiClient, .get(), .getAsync(), .post(), .postAsync()]
- "http_bmccoinapiclient_bmccoinapiclient_robustlyencodeendpoint": ".robustlyEncodeEndpoint()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/http/BMCCoinApiClient.java:L43 | neighbors=[BMCCoinApiClient, .get(), .getAsync(), .post(), .postAsync()]
- "impl_premiumcommand_premiumcommand": "PremiumCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/PremiumCommand.java:L11 | neighbors=[PremiumCommand.java, BaseAuthCommand, .checkMojang(), .executeCommand(), .PremiumCommand()]
- "impl_supportcommand": "SupportCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/SupportCommand.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, SupportCommand, Player, SimpleCommand, b420254 Fix 1.21.11 Auth-Limbo visual p…]
- "impl_supportcommand_supportcommand": "SupportCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/SupportCommand.java:L10 | neighbors=[SupportCommand.java, .execute(), .hasPermission(), .suggest(), SimpleCommand]
- "integrations_kitintegrationmanager_kitintegrationmanager_givekit": ".giveKit()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitIntegrationManager.java:L31 | neighbors=[KitIntegrationManager, .isInventoryFull(), .fail(), .fallback(), .success()]
- "integrations_kitsyncmanager_kitsyncmanager_savelinks": ".saveLinks()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/integrations/KitSyncManager.java:L60 | neighbors=[KitSyncManager, .linkKit(), .removeSlotOverride(), .setSlotOverride(), .unlinkKit()]
- "inventory_inventoryplayer": "InventoryPlayer.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/inventory/InventoryPlayer.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, InventoryPlayer, ItemStack, Player, e77f6ba Permanent backup of BharatMC V5…]
- "itemkitinventory": "ItemKitInventory" | kind=code-symbol | neighbors=[InventoryConfigManager.java, InventoryEditPositionManager.java, KitInventory, InventoryManager.java, VerifyManager.java]
- "jobs_commandjob": "CommandJob.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJob.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, CommandJob, JsonObject, 67bc0ce feat: implement force_execute f…, e77f6ba Permanent backup of BharatMC V5…]
- "jobs_commandjobmanager_commandjobmanager_cleanupoldofflinejobs": ".cleanupOldOfflineJobs()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L1070 | neighbors=[CommandJobManager, .getJob(), .getQueuedTime(), .forceCleanup(), .performCleanupIfNeeded()]
- "jobs_commandjobmanager_commandjobmanager_onserverswitch": ".onServerSwitch()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L532 | neighbors=[CommandJobManager, .checkPendingCommandsForPlayer(), .findPlayerWithVariations(), .processCommandJob(), .getJob()]
- "kitrequirements": "KitRequirements" | kind=code-symbol | neighbors=[KitsConfigManager.java, InventoryEditRequirementsManager.java, InventoryRequirementsManager.java, KitsManager.java, Kit]
- "lang_langmanager": "LangManager.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, LangManager, LegacyComponentSerializer, Logger, e77f6ba Permanent backup of BharatMC V5…]
- "lang_langmanager_langmanager_load": ".load()" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/lang/LangManager.java:L54 | neighbors=[LangManager, .exportResource(), .flatten(), .reload(), .setLanguage()]
- "listeners_diagnosticdisconnectlistener": "DiagnosticDisconnectListener.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/listeners/DiagnosticDisconnectListener.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, BharatLogin, DiagnosticDisconnectListener, 404265d feat(diagnostics): add Diagnost…, 8020bf4 feat(core): implement vanish pr…]
- "listeners_diagnosticdisconnectlistener_diagnosticdisconnectlistener": "DiagnosticDisconnectListener" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/listeners/DiagnosticDisconnectListener.java:L8 | neighbors=[DiagnosticDisconnectListener.java, BharatLogin, .DiagnosticDisconnectListener(), .onDisconnectEarly(), .onDisconnectLate()]
- "listeners_otherlistener": "OtherListener.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/listeners/OtherListener.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, Listener, OtherListener, Player, e77f6ba Permanent backup of BharatMC V5…]
- "location": "Location" | kind=code-symbol | neighbors=[DatabaseManager.java, PlayerListener.java, PinataConfigManager.java, PinataManager.java, TrackingService.java]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-018.json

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
