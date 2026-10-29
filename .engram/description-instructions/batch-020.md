# Node Description Batch 21 of 206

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

- "manager_nickmanager": "NickManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/NickManager.java:L1 | neighbors=[8020bf4 feat(core): implement vanish pr…, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, NickManager]
- "manager_nightvisionmanager": "NightVisionManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/NightVisionManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, NightVisionManager, Player]
- "manager_perkcooldownmanager_perkcooldownmanager": "PerkCooldownManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/PerkCooldownManager.java:L33 | neighbors=[PerkCooldownManager.java, BharatCore, .clearPlayer(), .formatTime(), .getCooldownSeconds(), .isOnCooldown()]
- "manager_profilemanager": "ProfileManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ProfileManager.java:L1 | neighbors=[166e706 Fix missing listener block for …, 85d4ed9 Add Data Import/Export feature, b228fc5 Sync: SEO improvements and vari…, e77f6ba Permanent backup of BharatMC V5…, BharatCore, bukkit]
- "manager_reportmanager": "ReportManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ReportManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, JsonObject, ReportData]
- "manager_shardshopmanager_shardshopmanager": "ShardShopManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ShardShopManager.java:L16 | neighbors=[ShardShopManager.java, BharatCore, .getShopItems(), .handlePurchase(), .loadShopData(), .openShop()]
- "manager_spectatemanager_spectatedata": "SpectateData" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SpectateManager.java:L221 | neighbors=[SpectateManager.java, GameMode, Location, .getOldGameMode(), .getOldLocation(), .isAllowFlight()]
- "manager_spectatemanager_spectatemanager_stopspectating": ".stopSpectating()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SpectateManager.java:L181 | neighbors=[SpectateManager, .onTargetQuit(), .getOldGameMode(), .getOldLocation(), .isAllowFlight(), .isFlying()]
- "manager_staffmanager": "StaffManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/StaffManager.java:L1 | neighbors=[166e706 Fix missing listener block for …, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, StaffManager]
- "manager_tagsmanager": "TagsManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TagsManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatCore, bukkit, ConfigurationSection, FileConfiguration, TagsManager]
- "manager_teammanager_teammanager_teammanager": ".TeamManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L24 | neighbors=[TeamManager, .cleanupCooldowns(), .loadAllAllies(), .loadAllLogs(), .loadAllTeams(), .loadCooldowns()]
- "manager_warpsmanager": "WarpsManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WarpsManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BCTask, BharatCore, Listener, Location, WarpsManager]
- "managers_ignoremanager_ignoremanager": "IgnoreManager" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/IgnoreManager.java:L11 | neighbors=[IgnoreManager.java, Cache, Logger, .addToCache(), .IgnoreManager(), .isBlocked()]
- "managers_inventoryrequirementsmanager_inventoryrequirementsmanager": "InventoryRequirementsManager" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryRequirementsManager.java:L19 | neighbors=[InventoryRequirementsManager.java, InventoryManager, .configureRequirementsItem(), .InventoryRequirementsManager(), .replaceRequirementsMessageVariable(), .requirementsInventoryBuy()]
- "managers_messagerouter_messagerouter_routeprivatemessage": ".routePrivateMessage()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L65 | neighbors=[MessageRouter, .createFallbackEncryption(), .deliverUnencryptedMessage(), .isPurged(), .isRateLimited(), .sendActionBar()]
- "managers_playerdatamanager_playerdatamanager_getplayer": ".getPlayer()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/PlayerDataManager.java:L40 | neighbors=[PlayerDataManager, .addPlayer(), .manageJoin(), .manageLeave(), .resetKitForPlayer(), .setKitBought()]
- "managers_redismanager_redismanager": "RedisManager" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/managers/RedisManager.java:L17 | neighbors=[RedisManager.java, BharatSync, JedisPool, .connect(), .handleIncomingMessage(), .RedisManager()]
- "managers_visualmanager": "VisualManager.java" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/VisualManager.java:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…, ArmorStand, BharatRTP, bukkit, BukkitRunnable, BukkitTask]
- "managers_wandmanager_wandmanager": "WandManager" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/WandManager.java:L13 | neighbors=[WandManager.java, Location, .getPos1(), .getPos2(), .getWand(), .isWand()]
- "managers_zoneportalmanager_zoneportalmanager": "ZonePortalManager" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/ZonePortalManager.java:L17 | neighbors=[ZonePortalManager.java, BharatRTP, .getPlayerCountInZone(), .getPlayersInZone(), .getSecondsLeft(), .massTeleport()]
- "matchmaking_queuemanager": "QueueManager.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/matchmaking/QueueManager.java:L1 | neighbors=[166e706 Fix missing listener block for …, e77f6ba Permanent backup of BharatMC V5…, BharatPVP, QueueManager, NamedTextColor, Player]
- "messages_backendmessagesender_backendmessagesender_sendmessage": ".sendMessage()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L33 | neighbors=[BackendMessageSender, .broadcastMessage(), .sendDelayedMessage(), .sendDelayedMessages(), .sendMessages(), .sendMessagesWithDelay()]
- "messages_velocitymessagesender_velocitymessagesender_sendmessage": ".sendMessage()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/messages/VelocityMessageSender.java:L53 | neighbors=[VelocityMessageSender, .broadcastMessage(), .sendDelayedMessage(), .sendDelayedMessages(), .sendMessages(), .sendMessageToAllPlayersOnServer()]
- "methodhandle": "MethodHandle" | kind=code-symbol | neighbors=[EmbeddedAuthSession.java, EmbeddedAuthSession, ActionBar.java, ActionBar, ReflectionUtils.java, ReflectionUtils]
- "model_dailymission_dailymission": "DailyMission" | kind=code-symbol | source=Plugins/Bounty Plugin/src/main/java/com/sryel/bharatcore/bounty/model/DailyMission.java:L6 | neighbors=[DailyMission.java, .DailyMission(), .getDay(), .getPlayerId(), .getProgress(), .isClaimed()]
- "model_playerdata_playerdata_getkit": ".getKit()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/model/PlayerData.java:L57 | neighbors=[PlayerData, .getName(), .getKitCooldown(), .getKitHasBought(), .getKitOneTime(), .setKitBought()]
- "model_savedlocation_savedlocation": "SavedLocation" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/SavedLocation.java:L6 | neighbors=[SavedLocation.java, Location, .deserialize(), .getContext(), .getLocation(), .getTimestamp()]
- "moderation_staffproofcommand": "StaffProofCommand.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/moderation/StaffProofCommand.java:L1 | neighbors=[8020bf4 feat(core): implement vanish pr…, BharatCore, CommandExecutor, HttpClient, JsonObject, StaffProofCommand]
- "moderation_staffproofcommand_staffproofcommand": "StaffProofCommand" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/moderation/StaffProofCommand.java:L28 | neighbors=[StaffProofCommand.java, BharatCore, CommandExecutor, HttpClient, .onCommand(), .onTabComplete()]
- "pinata_pinatamanager_pinatamanager_processhit": ".processHit()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L334 | neighbors=[PinataManager, .onPinataDamage(), .createQuestScroll(), .despawnPinata(), .giveCash(), .giveCoins()]
- "pkbaseerror": "PKBaseError" | kind=code-symbol | neighbors=[VerifyManager, PKInvalidItem, PKInventoryDefaultNotExistsError, PKInventoryInvalidKitError, PKInventoryInvalidSlotError, PKInventoryNotExistsError]
- "pluginmessagelistener": "PluginMessageListener" | kind=code-symbol | neighbors=[CoinShopMessageListener.java, CoinShopMessageListener, AntiExploitListener, SyncMessageListener.java, SyncMessageListener, ProxyManager.java]
- "protocol_config1202protocoladapter": "Config1202ProtocolAdapter.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Config1202ProtocolAdapter.java:L1 | neighbors=[5b9f34e Fix ItemFrame entity IDs, metad…, 89322c9 fix(core): migrate to native pr…, b420254 Fix 1.21.11 Auth-Limbo visual p…, c3dabcb fix(protocol): remove redundant…, f05fa83 fix(protocol): resolve 1.21.11 …, ByteBuf]
- "protocol_config1205protocoladapter": "Config1205ProtocolAdapter.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Config1205ProtocolAdapter.java:L1 | neighbors=[5b9f34e Fix ItemFrame entity IDs, metad…, 89322c9 fix(core): migrate to native pr…, b420254 Fix 1.21.11 Auth-Limbo visual p…, c3dabcb fix(protocol): remove redundant…, f05fa83 fix(protocol): resolve 1.21.11 …, ByteBuf]
- "protocol_modern12111protocoladapter": "Modern12111ProtocolAdapter.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern12111ProtocolAdapter.java:L1 | neighbors=[5b9f34e Fix ItemFrame entity IDs, metad…, 89322c9 fix(core): migrate to native pr…, b420254 Fix 1.21.11 Auth-Limbo visual p…, c3dabcb fix(protocol): remove redundant…, f05fa83 fix(protocol): resolve 1.21.11 …, ByteBuf]
- "protocol_modern26xprotocoladapter": "Modern26xProtocolAdapter.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/Modern26xProtocolAdapter.java:L1 | neighbors=[84960bb Fix 1.21.2-1.21.4 held_item_slo…, 89322c9 fix(core): migrate to native pr…, b420254 Fix 1.21.11 Auth-Limbo visual p…, c3dabcb fix(protocol): remove redundant…, f05fa83 fix(protocol): resolve 1.21.11 …, ByteBuf]
- "protocol_protocoladapter": "ProtocolAdapter.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapter.java:L1 | neighbors=[44f2d67 fix(login): resolve auth-limbo …, 89322c9 fix(core): migrate to native pr…, b420254 Fix 1.21.11 Auth-Limbo visual p…, c3dabcb fix(protocol): remove redundant…, f05fa83 fix(protocol): resolve 1.21.11 …, ByteBuf]
- "redis_socialredismanager": "SocialRedisManager.java" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/redis/SocialRedisManager.java:L1 | neighbors=[57f7de0 Phase 2A: BharatMCSocial - Lett…, d4ba41e feat: pure redis social plugin,…, GenericObjectPool, Logger, SocialRedisManager, RedisClient]
- "redismanager": "RedisManager" | kind=code-symbol | neighbors=[BharatLoginProviderImpl.java, ArenaManager.java, BharatCore, BharatLogin.java, BharatLogin, QueueManager.java]
- "reflection_actionbar": "ActionBar.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/utility/reflection/ActionBar.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, BukkitRunnable, DeluxeHubPlugin, JavaPlugin, MethodHandle]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-020.json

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
