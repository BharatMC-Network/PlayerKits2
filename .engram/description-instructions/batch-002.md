# Node Description Batch 3 of 206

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

- "config_socialconfig_socialconfig": "SocialConfig" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/config/SocialConfig.java:L13 | neighbors=[SocialConfig.java, .getApiBaseUrl(), .getApiKey(), .getApiSecret(), .getApiTimeoutSeconds(), .getEmoteCooldown()]
- "manager_keyallmanager_milestonetier": "MilestoneTier" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L663 | neighbors=[KeyallManager.java, .getAnnounceWhenRemaining(), .getApproachBroadcast(), .getApproachPitch(), .getApproachSound(), .getApproachSubtitle()]
- "pinata_pinatamanager_pinatamanager": "PinataManager" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L31 | neighbors=[PinataManager.java, BCTask, BharatCore, BharatSync, ItemStack, Listener]
- "api_socialapiclient_socialapiclient": "SocialApiClient" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/api/SocialApiClient.java:L23 | neighbors=[SocialApiClient.java, .acceptFriendRequest(), .blockPlayer(), .declineFriendRequest(), .delete(), .fetchPublicKeys()]
- "tabcompleter": "TabCompleter" | kind=code-symbol | neighbors=[MainCommand.java, MainCommand, BountyCommand.java, BountyCommand, CoinFlipCommand.java, CoinFlipCommand]
- "bharathub_deluxehubplugin_deluxehubplugin": "DeluxeHubPlugin" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/DeluxeHubPlugin.java:L43 | neighbors=[DeluxeHubPlugin.java, ActionManager, .getActionManager(), .getCommandManager(), .getConfigManager(), .getCooldownManager()]
- "bharatrtp_bharatrtp_bharatrtp": "BharatRTP" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/BharatRTP.java:L24 | neighbors=[BharatRTP.java, .getCacheManager(), .getConfigManager(), .getCooldownManager(), .getGuiManager(), .getMatchmakingManager()]
- "redis_redismanager_redismanager": "RedisManager" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/RedisManager.java:L13 | neighbors=[RedisManager.java, BharatPVP, Gson, .announcePresence(), .cleanup(), .connect()]
- "service_coinflipmanager_coinflipmanager": "CoinFlipManager" | kind=code-symbol | source=Plugins/coinFlip/coinFlip/src/main/java/com/example/coinflip/service/CoinFlipManager.java:L32 | neighbors=[CoinFlipManager.java, BMCCoinFlip, CoinFlip, CoinFlipPlugin, DatabaseRepository, EconomyHook]
- "utils_itemutils_itemutils": "ItemUtils" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/utils/ItemUtils.java:L43 | neighbors=[ItemUtils.java, LegacyComponentSerializer, .addDummyAttribute(), .create(), .createItemFromID(), .getArmorTrimData()]
- "embedded_embeddedauthcoordinator_embeddedauthcoordinator": "EmbeddedAuthCoordinator" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/EmbeddedAuthCoordinator.java:L30 | neighbors=[EmbeddedAuthCoordinator.java, BharatLogin, .attachSession(), .cancelAuthTimeout(), .cleanup(), .cleanupWaiting()]
- "hotbar_hotbaritem_hotbaritem": "HotbarItem" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/hotbar/HotbarItem.java:L26 | neighbors=[HotbarItem.java, ConfigurationSection, .getConfigurationSection(), .getHotbarManager(), .getItem(), .getKey()]
- "manager_jailmanager_jailmanager": "JailManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/JailManager.java:L24 | neighbors=[JailManager.java, BharatCore, Jail, JailedPlayer, Location, .createJail()]
- "protocol_modern26xprotocoladapter_modern26xprotocoladapter": "Modern26xProtocolAdapter" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern26xProtocolAdapter.java:L11 | neighbors=[Modern26xProtocolAdapter.java, AbstractProtocolAdapter, .createJoinGame(), .createPlayerPositionAndLook(), .fallbackJoinGamePacketId(), .getCenterChunkPacketId()]
- "velocity_bharatmcvotevelocity_bharatmcvotevelocity": "BharatMCVoteVelocity" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/BharatMCVoteVelocity.java:L29 | neighbors=[BharatMCVoteVelocity.java, Gson, HttpClient, Logger, ProxyServer, .BharatMCVoteVelocity()]
- "velocity_websocketclient_websocketclient": "WebSocketClient" | kind=code-symbol | source=Plugins/BharatMCVoteVelocity/src/main/java/net/bharatmc/vote/velocity/WebSocketClient.java:L21 | neighbors=[WebSocketClient.java, BharatMCVoteVelocity, Gson, HttpClient, Listener, Logger]
- "command_authcommand_authcommand_execute": ".execute()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/command/AuthCommand.java:L81 | neighbors=[AuthCommand, .handle2FAOff(), .handleAlts(), .handleDebugToggle(), .handleForceAccountType(), .handleForceAntiVpn()]
- "commands_arenacommand_arenacommand": "ArenaCommand" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/commands/ArenaCommand.java:L17 | neighbors=[ArenaCommand.java, BharatPVP, .ArenaCommand(), .createArena(), .deleteArena(), .help()]
- "commands_bmccommand_bmccommand_oncommand": ".onCommand()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/commands/BMCCommand.java:L57 | neighbors=[BMCCommand, .handleAddVoteCommand(), .handleBalanceCommand(), .handleBroadcastCommand(), .handleCheckBalance(), .handleEventsCommand()]
- "hooks_vaulteconomyprovider_vaulteconomyprovider": "VaultEconomyProvider" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/hooks/VaultEconomyProvider.java:L13 | neighbors=[VaultEconomyProvider.java, BharatCore, Economy, .bankBalance(), .bankDeposit(), .bankHas()]
- "listeners_combatlistener_combatlistener": "CombatListener" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/CombatListener.java:L14 | neighbors=[CombatListener.java, BharatCore, BharatPVP, CombatManager, Listener, .CombatListener()]
- "managers_zone_zone": "Zone" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/Zone.java:L7 | neighbors=[Zone.java, Location, .centerX(), .centerZ(), .dropRadius(), .getHologramLocation()]
- "messages_backendmessagesender_backendmessagesender": "BackendMessageSender" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L19 | neighbors=[BackendMessageSender.java, BharatSync, MessageManager, .BackendMessageSender(), .broadcastMessage(), .broadcastMessages()]
- "offlineplayer": "OfflinePlayer" | kind=code-symbol | neighbors=[BountyCommand.java, EconomyCommands.java, MailCommands.java, PlaytimeCommand.java, ShardsCommands.java, TeamCommands.java]
- "pinata_pinataconfigmanager_pinataconfigmanager_getconfig": ".getConfig()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataConfigManager.java:L33 | neighbors=[PinataConfigManager, .reloadConfig(), .getDeathBroadcastMessage(), .getHitPitch(), .getHitSound(), .getHitVolume()]
- "protocol_modern12111protocoladapter_modern12111protocoladapter": "Modern12111ProtocolAdapter" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern12111ProtocolAdapter.java:L11 | neighbors=[Modern12111ProtocolAdapter.java, AbstractProtocolAdapter, .createJoinGame(), .createPlayerPositionAndLook(), .fallbackJoinGamePacketId(), .getCenterChunkPacketId()]
- "velocity_bharatsyncvelocity_bharatsyncvelocity": "BharatSyncVelocity" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/BharatSyncVelocity.java:L36 | neighbors=[BharatSyncVelocity.java, ChannelIdentifier, DebugLogger, Logger, MessageManager, ProxyServer]
- "arena_combatmanager_combatmanager": "CombatManager" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/arena/CombatManager.java:L23 | neighbors=[CombatManager.java, .captureSnapshot(), .CombatManager(), .endMatch(), .getActiveMatchCount(), .getActiveMatches()]
- "bmcorders": "BMCOrders" | kind=code-symbol | neighbors=[OrderCommand.java, OrderCommand, BaseMenu.java, BaseMenu, ConfirmCancelMenu.java, ConfirmDeliverMenu.java]
- "commands_perkcommands_perkcommands_oncooldown": ".onCooldown()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/commands/PerkCommands.java:L49 | neighbors=[PerkCommands, .anvil(), .cartography(), .clearInventory(), .condense(), .craft()]
- "commit:repo:github.com/brdshado/BharatMC@89322c9769902ba077876f0ad1ebcab416865d11": "89322c9 fix(core): migrate to native prisma transactions, resolve stuck queued …" | kind=Commit | source=git | neighbors=[build.gradle, BharatMC, e031f66 chore(submodule): update bmc re…, DatabaseManager.java, RedisManager.java, EmbeddedAuthChannelInitializer.java]
- "commit:repo:github.com/brdshado/BharatMC@c3dabcb534058fcf8dba12b785eb863864eb3c58": "c3dabcb fix(protocol): remove redundant UpdateTime packet and synchronize Chang…" | kind=Commit | source=git | neighbors=[b420254 Fix 1.21.11 Auth-Limbo visual p…, BharatMC, d4183b8 Fix 1.20.2-1.21.4 LEVEL_CHUNK_W…, EmbeddedAuthCoordinator.java, EmbeddedAuthPacketCodec.java, EmbeddedAuthSession.java]
- "configmanager": "ConfigManager" | kind=code-symbol | neighbors=[BharatCore.java, BharatCore, DeluxeHubPlugin.java, DeluxeHubPlugin, BharatPolice.java, BharatPolice]
- "edit_inventoryeditmanager_inventoryeditmanager": "InventoryEditManager" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/edit/InventoryEditManager.java:L22 | neighbors=[InventoryEditManager.java, .clickCooldown(), .clickInventory(), .getInventoryEditActionsManager(), .getInventoryEditDisplayManager(), .getInventoryEditKitItemsManager()]
- "item_kititem_kititem_clone": ".clone()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/item/KitItem.java:L302 | neighbors=[KitItem, .setAmount(), .setAttributes(), .setBannerData(), .setBookData(), .setBookEnchants()]
- "managers_messagerouter_messagerouter": "MessageRouter" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L28 | neighbors=[MessageRouter.java, BharatMCSocial, ECDHKeyManager, Logger, .cleanup(), .createFallbackEncryption()]
- "module": "Module" | kind=code-symbol | neighbors=[CommandManager.java, CommandManager, CustomCommandHandler.java, CustomCommandHandler, HotbarManager.java, HotbarManager]
- "plugin": "Plugin" | kind=code-symbol | neighbors=[Metrics.java, Metrics, BharatCoreHook.java, ExcellentCratesHook.java, PlayerKits2Hook.java, PlayerKits2Hook.java]
- "protocol_config1202protocoladapter_config1202protocoladapter": "Config1202ProtocolAdapter" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Config1202ProtocolAdapter.java:L11 | neighbors=[Config1202ProtocolAdapter.java, AbstractProtocolAdapter, .Config1202ProtocolAdapter(), .createJoinGame(), .fallbackJoinGamePacketId(), .getCenterChunkPacketId()]
- "protocol_config1205protocoladapter_config1205protocoladapter": "Config1205ProtocolAdapter" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Config1205ProtocolAdapter.java:L11 | neighbors=[Config1205ProtocolAdapter.java, AbstractProtocolAdapter, .Config1205ProtocolAdapter(), .createJoinGame(), .fallbackJoinGamePacketId(), .getCenterChunkPacketId()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-002.json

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
