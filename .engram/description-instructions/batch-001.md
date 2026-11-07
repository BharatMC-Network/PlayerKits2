# Node Description Batch 2 of 118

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

- "commit:repo:github.com/brdshado/BharatMC@b4202546710c918291179eac71186f9b83b0f0e2": "b420254 Fix 1.21.11 Auth-Limbo visual presentation, chunks, and entity metadata" | kind=Commit | source=git | neighbors=[BharatMC, c3dabcb fix(protocol): remove redundant…, f05fa83 fix(protocol): resolve 1.21.11 …, BharatLoginProviderImpl.java, build.gradle, AuthCommand.java]
- "config_socialconfig_socialconfig": "SocialConfig" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L13 | neighbors=[SocialConfig.java, .getApiBaseUrl(), .getApiKey(), .getApiSecret(), .getApiTimeoutSeconds(), .getEmoteCooldown()]
- "fileconfiguration": "FileConfiguration" | kind=code-symbol | neighbors=[MainCommand.java, BroadcastManager.java, BroadcastManager, ConfigManager.java, ConfigManager, PluginConfig.java]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity": "BharatMCVoteVelocity" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L30 | neighbors=[BharatMCVoteVelocity.java, Gson, HttpClient, Logger, ProxyServer, .BharatMCVoteVelocity()]
- "itemstack": "ItemStack" | kind=code-symbol | neighbors=[InventoryEditActionsEditManager.java, InventoryEditActionsManager.java, InventoryEditDisplayManager.java, InventoryEditKitItemsManager.java, InventoryEditManager.java, InventoryEditPositionManager.java]
- "embedded_embeddedauthcoordinator_embeddedauthcoordinator": "EmbeddedAuthCoordinator" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthCoordinator.java:L30 | neighbors=[EmbeddedAuthCoordinator.java, BharatLogin, .attachSession(), .cancelAuthTimeout(), .cleanup(), .cleanupWaiting()]
- "pinata_pinatamanager_pinatamanager": "PinataManager" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L31 | neighbors=[PinataManager.java, BharatSync, ItemStack, Listener, Llama, NamespacedKey]
- "protocol_modern26xprotocoladapter_modern26xprotocoladapter": "Modern26xProtocolAdapter" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern26xProtocolAdapter.java:L11 | neighbors=[Modern26xProtocolAdapter.java, AbstractProtocolAdapter, .createJoinGame(), .createPlayerPositionAndLook(), .fallbackJoinGamePacketId(), .getCenterChunkPacketId()]
- "scripts_jq_shim": "jq-shim.mjs" | kind=code-symbol | source=.agents/skills/minecraft-world-generation/scripts/jq-shim.mjs:L1 | neighbors=[756b8cd docs: add comprehensive documen…, args, collectBlockstateModels(), collectCustomModelDataSelectCases(), collectItemDefinitionModels(), collectModelTextureEntries()]
- "service_coinflipmanager_coinflipmanager": "CoinFlipManager" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L32 | neighbors=[CoinFlipManager.java, CoinFlip, CoinFlipPlugin, EconomyHook, PluginConfig, SecureRandom]
- "utils_itemutils_itemutils": "ItemUtils" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L43 | neighbors=[ItemUtils.java, .addDummyAttribute(), .createItemFromID(), .getArmorTrimData(), .getAttributeByName(), .getAttributeName()]
- "scripts_design_system": "design_system.py" | kind=code-symbol | source=.agents/skills/ui-ux-pro-max/scripts/design_system.py:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ansi_ljust(), _button_outline_text_color(), _contrast_ratio(), _derive_dark_palette(), DesignSystemGenerator]
- "command_authcommand_authcommand_execute": ".execute()" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L81 | neighbors=[AuthCommand, .handle2FAOff(), .handleAlts(), .handleDebugToggle(), .handleForceAccountType(), .handleForceAntiVpn()]
- "commands_bmccommand_bmccommand_oncommand": ".onCommand()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L57 | neighbors=[BMCCommand, .handleAddVoteCommand(), .handleBalanceCommand(), .handleBroadcastCommand(), .handleCheckBalance(), .handleEventsCommand()]
- "commit:repo:github.com/brdshado/BharatMC@8020bf46ae2e48f88b62330028edbfc4e4ced2f4": "8020bf4 feat(core): implement vanish privacy tab/mention protection, persistent…" | kind=Commit | source=git | neighbors=[BharatMC, 57f7de0 Phase 2A: BharatMCSocial - Lett…, 8fcf5af chore: cleanup scrap files, upd…, BharatLoginProviderImpl.java, BharatMCAPI.java, TransactionResult.java]
- "embedded_embeddedauthsession": "EmbeddedAuthSession.java" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthSession.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, f0bd1f3 chore: organize root scripts in…, ByteBuf, Channel, ChannelInboundHandlerAdapter, EmbeddedAuthSession]
- "jsonobject": "JsonObject" | kind=code-symbol | neighbors=[BharatMCAPIImpl.java, ClusterCoordinator.java, BMCCommand.java, StaffProofCommand.java, DonationManager.java, ApiException.java]
- "messages_backendmessagesender_backendmessagesender": "BackendMessageSender" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L19 | neighbors=[BackendMessageSender.java, BharatSync, MessageManager, .BackendMessageSender(), .broadcastMessage(), .broadcastMessages()]
- "pinata_pinataconfigmanager_pinataconfigmanager_getconfig": ".getConfig()" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataConfigManager.java:L33 | neighbors=[PinataConfigManager, .reloadConfig(), .getDeathBroadcastMessage(), .getHitPitch(), .getHitSound(), .getHitVolume()]
- "protocol_modern12111protocoladapter_modern12111protocoladapter": "Modern12111ProtocolAdapter" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern12111ProtocolAdapter.java:L11 | neighbors=[Modern12111ProtocolAdapter.java, AbstractProtocolAdapter, .createJoinGame(), .createPlayerPositionAndLook(), .fallbackJoinGamePacketId(), .getCenterChunkPacketId()]
- "velocity_bharatsyncvelocity_bharatsyncvelocity": "BharatSyncVelocity" | kind=code-symbol | source=Plugins/archived/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/BharatSyncVelocity.java:L36 | neighbors=[BharatSyncVelocity.java, ChannelIdentifier, DebugLogger, Logger, MessageManager, ProxyServer]
- "commit:repo:github.com/brdshado/BharatMC@c3dabcb534058fcf8dba12b785eb863864eb3c58": "c3dabcb fix(protocol): remove redundant UpdateTime packet and synchronize Chang…" | kind=Commit | source=git | neighbors=[b420254 Fix 1.21.11 Auth-Limbo visual p…, BharatMC, d4183b8 Fix 1.20.2-1.21.4 LEVEL_CHUNK_W…, EmbeddedAuthCoordinator.java, EmbeddedAuthPacketCodec.java, EmbeddedAuthSession.java]
- "edit_inventoryeditmanager_inventoryeditmanager": "InventoryEditManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditManager.java:L22 | neighbors=[InventoryEditManager.java, .clickCooldown(), .clickInventory(), .getInventoryEditActionsManager(), .getInventoryEditDisplayManager(), .getInventoryEditKitItemsManager()]
- "item_kititem_kititem_clone": ".clone()" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L302 | neighbors=[KitItem, .setAmount(), .setAttributes(), .setBannerData(), .setBookData(), .setBookEnchants()]
- "managers_messagerouter_messagerouter": "MessageRouter" | kind=code-symbol | source=Plugins/inhouse/velocity/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L30 | neighbors=[MessageRouter.java, BharatMCSocial, ECDHKeyManager, Logger, .cleanup(), .createFallbackEncryption()]
- "protocol_config1202protocoladapter_config1202protocoladapter": "Config1202ProtocolAdapter" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Config1202ProtocolAdapter.java:L11 | neighbors=[Config1202ProtocolAdapter.java, AbstractProtocolAdapter, .Config1202ProtocolAdapter(), .createJoinGame(), .fallbackJoinGamePacketId(), .getCenterChunkPacketId()]
- "protocol_config1205protocoladapter_config1205protocoladapter": "Config1205ProtocolAdapter" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Config1205ProtocolAdapter.java:L11 | neighbors=[Config1205ProtocolAdapter.java, AbstractProtocolAdapter, .Config1205ProtocolAdapter(), .createJoinGame(), .fallbackJoinGamePacketId(), .getCenterChunkPacketId()]
- "sync_bharatsync": "BharatSync.java" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/BharatSync.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, ApiClient, AsyncSaver, BackendMessageSender, BharatMCAPI, CommandJobManager]
- "util_authutils_authutils": "AuthUtils" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/util/AuthUtils.java:L11 | neighbors=[AuthUtils.java, Argon2, MiniMessage, ThreadPoolExecutor, .checkBedrockDetailed(), .color()]
- "util_messagemanager_messagemanager": "MessageManager" | kind=code-symbol | source=Plugins/archived/BharatSync/src/main/java/net/bharatmc/sync/util/MessageManager.java:L19 | neighbors=[MessageManager.java, BharatSync, BharatSyncVelocity, LegacyComponentSerializer, PlaceholderManager, .broadcastMessage()]
- "command_bountycommand_bountycommand": "BountyCommand" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/command/BountyCommand.java:L25 | neighbors=[BountyCommand.java, BmcBountyPlugin, BountyService, .add(), .admin(), .BountyCommand()]
- "commit:repo:github.com/brdshado/BharatMC@89322c9769902ba077876f0ad1ebcab416865d11": "89322c9 fix(core): migrate to native prisma transactions, resolve stuck queued …" | kind=Commit | source=git | neighbors=[BharatMC, e031f66 chore(submodule): update bmc re…, a848100 fix(login): add 400ms fail-safe…, build.gradle, DatabaseManager.java, RedisManager.java]
- "config_pluginconfig_pluginconfig": "PluginConfig" | kind=code-symbol | source=Plugins/archived/coinFlip/coinFlip/src/main/java/com/example/coinflip/config/PluginConfig.java:L14 | neighbors=[PluginConfig.java, .animationSize(), .applyPlaceholders(), .color(), .confirmSize(), .getBoolean()]
- "embedded_embeddedauthpacketcodec_embeddedauthpacketcodec": "EmbeddedAuthPacketCodec" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthPacketCodec.java:L34 | neighbors=[EmbeddedAuthPacketCodec.java, .createActionBarPacket(), .createChunkBatchFinished(), .createChunkBatchStart(), .createJoinGame(), .createKnownPacks()]
- "listener": "Listener" | kind=code-symbol | neighbors=[CombatListener.java, CombatListener, GuiListener.java, GuiListener, PlayerListener.java, PlayerListener]
- "managers_playerdatamanager_playerdatamanager": "PlayerDataManager" | kind=code-symbol | source=Plugins/thirdparty/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L19 | neighbors=[PlayerDataManager.java, .addPlayer(), .getKitCooldown(), .getKitCooldownString(), .getPlayer(), .getPlayerByName()]
- "protocol_preconfigprotocoladapter_preconfigprotocoladapter": "PreConfigProtocolAdapter" | kind=code-symbol | source=Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/PreConfigProtocolAdapter.java:L18 | neighbors=[PreConfigProtocolAdapter.java, AbstractProtocolAdapter, .createJoinGame(), .fallbackJoinGamePacketId(), .getCenterChunkPacketId(), .getChangeGameStatePacketId()]
- "bytebuf": "ByteBuf" | kind=code-symbol | neighbors=[EmbeddedAuthChannelInitializer.java, EmbeddedAuthCoordinator.java, EmbeddedAuthPacketCodec.java, EmbeddedAuthSession.java, MinecraftFrameDecoder.java, MinecraftFrameEncoder.java]
- "commit:repo:github.com/brdshado/BharatMC@f05fa8371de53ffd3e0de0e4be182dc655295c90": "f05fa83 fix(protocol): resolve 1.21.11 open_screen DecoderException and impleme…" | kind=Commit | source=git | neighbors=[2a26f59 chore(submodule): update bmc po…, BharatMC, b420254 Fix 1.21.11 Auth-Limbo visual p…, EmbeddedAuthChannelInitializer.java, EmbeddedAuthCoordinator.java, EmbeddedAuthPacketCodec.java]
- "database_databasemanager": "DatabaseManager.java" | kind=code-symbol | source=Plugins/thirdparty/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/database/DatabaseManager.java:L1 | neighbors=[756b8cd docs: add comprehensive documen…, c4b99a3 fix(login): guard isVpnWhitelis…, f95cf5d feat(social): shared redis conn…, BharatLogin, Bounty, DatabaseManager]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-001.json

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
