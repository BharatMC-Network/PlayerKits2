# Node Description Batch 19 of 127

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
For an entity node (any other kind — e.g. a person, place, event, object),
describe what the entity is and its role, grounded in its type, its
relations (neighbors) and the provided citations/evidence — e.g.
"Lady Carfax, a wealthy heiress who disappears en route to Lausanne.".
Ground entity descriptions in the citations/evidence when present; do not
speculate beyond the context, so a node with no supporting context may be
left out of the reply.
Write every description in English (en). Do not switch languages.
No marketing language.
Respond ONLY with a JSON object mapping each node id (as a string) to its
one-sentence description — no prose, no markdown fences.

- "commit:repo:github.com/brdshado/BharatMC@f0bd1f37e23061cbf7a50097bfab22d60959ab01": "f0bd1f3 chore: organize root scripts into scripts/temp and update BharatCore su…" | kind=Commit | source=git | neighbors=[BharatMC, c1c35a8 feat(core): implement hierarchi…, EmbeddedAuthSession.java, BharatLogin.java, f95cf5d feat(social): shared redis conn…]
- "config_pluginconfig_pluginconfig_color": ".color()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/config/PluginConfig.java:L135 | neighbors=[PluginConfig, .lore(), .message(), .rawMessage(), .text()]
- "config_serverdetector_serverdetector_initialize": ".initialize()" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/config/ServerDetector.java:L35 | neighbors=[ServerDetector, .detectCurrentServer(), .loadServerMappingsFromConfig(), .logServerInfo(), .reload()]
- "config_settings": "Settings.java" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/config/Settings.java:L1 | neighbors=[9265454 feat(store): debounce reward re…, Settings, FileConfiguration, 756b8cd docs: add comprehensive documen…, 85d4ed9 Add Data Import/Export feature]
- "config_socialconfig": "SocialConfig.java" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L1 | neighbors=[SocialConfig, Logger, 756b8cd docs: add comprehensive documen…, 57f7de0 Phase 2A: BharatMCSocial - Lett…, e77f6ba Permanent backup of BharatMC V5…]
- "configs_datafolderconfigmanager": "DataFolderConfigManager.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/configs/DataFolderConfigManager.java:L1 | neighbors=[CommonConfig, DataFolderConfigManager, PlayerKits2, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "database_databasemanager_databasemanager_checkpoolstarvation": ".checkPoolStarvation()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L142 | neighbors=[DatabaseManager, .getActiveConnections(), .getAwaitingThreads(), .getMaximumPoolSize(), .getConnection()]
- "database_databasemanager_databasemanager_getiphistory": ".getIpHistory()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1214 | neighbors=[DatabaseManager, .getIpHistoryPaginated(), .err(), .getConnection(), .getSafeTimestamp()]
- "database_databasemanager_databasemanager_getiphistorypaginated": ".getIpHistoryPaginated()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/DatabaseManager.java:L1185 | neighbors=[DatabaseManager, .getIpHistory(), .err(), .getConnection(), .getSafeTimestamp()]
- "database_hikariconnection": "HikariConnection.java" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/database/HikariConnection.java:L1 | neighbors=[HikariConnection, FileConfiguration, HikariDataSource, 756b8cd docs: add comprehensive documen…, e77f6ba Permanent backup of BharatMC V5…]
- "database_hikariconnection_hikariconnection": "HikariConnection" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/database/HikariConnection.java:L7 | neighbors=[HikariConnection.java, .disable(), .getHikari(), .HikariConnection(), HikariDataSource]
- "database_redismanager_redismanager_getwithfallback": ".getWithFallback()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java:L132 | neighbors=[RedisManager, .getGracePeriodServer(), .getPlayerServer(), .isClosed(), .isTotpCodeUsed()]
- "economy": "Economy" | kind=code-symbol | neighbors=[EconomyHook.java, EconomyHook, DependencyManager.java, DependencyManager, KitsManager.java]
- "economymanager": "EconomyManager" | kind=code-symbol | neighbors=[BmcBountyPlugin.java, BmcBountyPlugin, BountyService.java, BountyService, CoinFlipManager.java]
- "edit_inventoryeditactionseditmanager_inventoryeditactionseditmanager_alternatecountasitem": ".alternateCountAsItem()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditActionsEditManager.java:L132 | neighbors=[InventoryEditActionsEditManager, .getActionSlot(), .getType(), .openInventory(), .clickInventory()]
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
- "embedded_minecraftframedecoder": "MinecraftFrameDecoder.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/MinecraftFrameDecoder.java:L1 | neighbors=[ByteBuf, ByteToMessageDecoder, MinecraftFrameDecoder, 756b8cd docs: add comprehensive documen…, f05fa83 fix(protocol): resolve 1.21.11 …]
- "embedded_minecraftframeencoder": "MinecraftFrameEncoder.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/MinecraftFrameEncoder.java:L1 | neighbors=[ByteBuf, MinecraftFrameEncoder, MessageToByteEncoder, 756b8cd docs: add comprehensive documen…, f05fa83 fix(protocol): resolve 1.21.11 …]
- "embedded_packetreader": "PacketReader.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/PacketReader.java:L1 | neighbors=[ByteBuf, PacketReader, 756b8cd docs: add comprehensive documen…, b420254 Fix 1.21.11 Auth-Limbo visual p…, f05fa83 fix(protocol): resolve 1.21.11 …]
- "embedded_packetwriter": "PacketWriter.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/PacketWriter.java:L1 | neighbors=[ByteBuf, PacketWriter, 756b8cd docs: add comprehensive documen…, c3dabcb fix(protocol): remove redundant…, f05fa83 fix(protocol): resolve 1.21.11 …]
- "gui_bountymenuholder": "BountyMenuHolder.java" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/BountyMenuHolder.java:L1 | neighbors=[BountyMenuHolder, Inventory, InventoryHolder, 756b8cd docs: add comprehensive documen…, 85d4ed9 Add Data Import/Export feature]
- "gui_guimanager_guimanager_coinflipitem": ".coinFlipItem()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L237 | neighbors=[GuiManager, .head(), .replace(), .openConfirm(), .openMain()]
- "gui_guimanager_guimanager_nameditem": ".namedItem()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L260 | neighbors=[GuiManager, .createAnimationInventory(), .fill(), .openConfirm(), .openMain()]
- "gui_guimanager_guimanager_navigation": ".navigation()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L318 | neighbors=[GuiManager, .isBountyPage(), .openBounties(), .openHistory(), .openHunters()]
- "gui_guimanager_guimanager_safeset": ".safeSet()" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/gui/GuiManager.java:L279 | neighbors=[GuiManager, .createAnimationInventory(), .openConfirm(), .openMain(), .updateAnimation()]
- "gui_guimanager_guimanager_wantedlabel": ".wantedLabel()" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/gui/GuiManager.java:L353 | neighbors=[GuiManager, .openBedrockSearch(), .openBounties(), .openSearch(), .wantedStars()]
- "hooks_playerkits2hook_playerkits2hook_isenabled": ".isEnabled()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/hooks/PlayerKits2Hook.java:L89 | neighbors=[PlayerKits2Hook, .getKitItems(), .getKitNames(), .giveKit(), .initialize()]
- "http_bmccoinapiclient_bmccoinapiclient_handleerrorresponse": ".handleErrorResponse()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/http/BMCCoinApiClient.java:L295 | neighbors=[BMCCoinApiClient, .get(), .getAsync(), .post(), .postAsync()]
- "http_bmccoinapiclient_bmccoinapiclient_robustlyencodeendpoint": ".robustlyEncodeEndpoint()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/http/BMCCoinApiClient.java:L43 | neighbors=[BMCCoinApiClient, .get(), .getAsync(), .post(), .postAsync()]
- "impl_premiumcommand_premiumcommand": "PremiumCommand" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/PremiumCommand.java:L11 | neighbors=[PremiumCommand.java, BaseAuthCommand, .checkMojang(), .executeCommand(), .PremiumCommand()]
- "impl_supportcommand": "SupportCommand.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/impl/SupportCommand.java:L1 | neighbors=[SupportCommand, Player, SimpleCommand, 756b8cd docs: add comprehensive documen…, b420254 Fix 1.21.11 Auth-Limbo visual p…]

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
