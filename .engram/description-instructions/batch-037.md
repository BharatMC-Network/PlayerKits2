# Node Description Batch 38 of 206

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

- "manager_policemanager": "PoliceManager.java" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/PoliceManager.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, BharatPolice, ItemStack, PoliceManager, Player]
- "manager_profilemanager_profilemanager_loadprofile": ".loadProfile()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ProfileManager.java:L42 | neighbors=[ProfileManager, .migratedBank(), .parseClaimedPlaytimeLevels(), .parseUnlocked(), .saveProfileSync()]
- "manager_profilemanager_profilemanager_saveprofilesync": ".saveProfileSync()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ProfileManager.java:L147 | neighbors=[ProfileManager, .loadProfile(), .saveProfile(), .getInsertSql(), .unloadProfile()]
- "manager_redismanager_redismanager_get": ".get()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/RedisManager.java:L561 | neighbors=[RedisManager, .handleGlobalBroadcastMessage(), .handleLoginEvent(), .handlePersonalMessage(), .validateSession()]
- "manager_shardsmanager": "ShardsManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ShardsManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatCore, bukkit, ShardsManager, PlayerProfile]
- "manager_shardsmanager_shardsmanager_getshards": ".getShards()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ShardsManager.java:L21 | neighbors=[ShardsManager, .getShardsFromDb(), .getShardsAsync(), .hasShards(), .takeShards()]
- "manager_storecommandmanager_storecommandmanager": "StoreCommandManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/StoreCommandManager.java:L12 | neighbors=[StoreCommandManager.java, BharatCore, .handleCommandPayload(), .sendResult(), .StoreCommandManager()]
- "manager_teamsnapshot_teamsnapshot": "TeamSnapshot" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamSnapshot.java:L9 | neighbors=[TeamSnapshot.java, Location, .TeamSnapshot(), MemberStats, TeamRole]
- "manager_warrantmanager": "WarrantManager.java" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/WarrantManager.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, BharatCore, BharatPolice, bukkit, WarrantManager]
- "manager_worldmanager_worldmanager_createworld": ".createWorld()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WorldManager.java:L101 | neighbors=[WorldManager, .registerInYml(), .save(), .importWorld(), .loadWorldFromConfig()]
- "manager_worldmanager_worldmanager_importworld": ".importWorld()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WorldManager.java:L125 | neighbors=[WorldManager, .createWorld(), .getManagedWorlds(), .registerInYml(), .save()]
- "manager_worldmanager_worldmanager_save": ".save()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WorldManager.java:L83 | neighbors=[WorldManager, .createWorld(), .importWorld(), .removeWorld(), .saveSync()]
- "managers_configmanager": "ConfigManager.java" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/ConfigManager.java:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…, BharatRTP, FileConfiguration, ConfigManager, YamlConfiguration]
- "managers_cooldownmanager": "CooldownManager.java" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/CooldownManager.java:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…, BharatRTP, ConfigurationSection, CooldownManager, Player]
- "managers_dependencymanager": "DependencyManager.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/DependencyManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, Economy, DependencyManager, PlayerKits2]
- "managers_ignoremanager": "IgnoreManager.java" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/IgnoreManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Cache, Logger, IgnoreManager, SocialApiClient]
- "managers_mailmanager": "MailManager.java" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MailManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Gson, Logger, MailManager, SocialApiClient]
- "managers_messagerouter_messagerouter_deliverunencryptedmessage": ".deliverUnencryptedMessage()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L322 | neighbors=[MessageRouter, .isPurged(), .sendActionBar(), .sendChat(), .routePrivateMessage()]
- "managers_messagerouter_messagerouter_sendactionbar": ".sendActionBar()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L279 | neighbors=[MessageRouter, .deliverDecryptedMessageToPlayer(), .deliverUnencryptedMessage(), .routePrivateMessage(), .sendActionBarAndChat()]
- "managers_zonemanager": "ZoneManager.java" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/ZoneManager.java:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…, BharatRTP, ConfigurationSection, Location, ZoneManager]
- "messages_backendmessagesender_backendmessagesender_sendmessagetoallonlineplayers": ".sendMessageToAllOnlinePlayers()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L159 | neighbors=[BackendMessageSender, .sendMessagesToAllOnlinePlayers(), .sendMessagesToAllOnlinePlayersDelayed(), .sendMessage(), .sendMessageToAllOnlinePlayersDelayed()]
- "model_commonconfig": "CommonConfig.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/configs/model/CommonConfig.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, FileConfiguration, CommonConfig, PlayerKits2, YamlConfiguration]
- "model_teamrole": "TeamRole.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/TeamRole.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, fromString(), getWeight(), isAtLeast(), TeamRole()]
- "network_proxymanager": "ProxyManager.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/network/ProxyManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, ProxyManager, Player, PluginMessageListener]
- "ordermanager": "OrderManager" | kind=code-symbol | neighbors=[BMCOrders.java, BMCOrders, ConfirmCancelMenu.java, ConfirmDeliverMenu.java, OrdersMenu.java]
- "permission": "Permission" | kind=code-symbol | neighbors=[ChatColorManager.java, NameColorManager.java, TagsManager.java, UpdateChecker.java, UpdateChecker]
- "pinata_pinatamanager_pinatamanager_despawnpinata": ".despawnPinata()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataManager.java:L187 | neighbors=[PinataManager, .cleanup(), .onPinataDamage(), .processHit(), .spawnPinata()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getplayerbalance": ".getPlayerBalance()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L417 | neighbors=[ComprehensivePlaceholderExpansion, .formatCoins(), .getCacheDuration(), .triggerBackgroundBalanceRefresh(), .onRequest()]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_gettopcoinholder": ".getTopCoinHolder()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L984 | neighbors=[ComprehensivePlaceholderExpansion, .getLeaderboardPlaceholder(), .formatCoins(), .getCacheDuration(), .triggerBackgroundLeaderboardCoinsRefre…]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_syncnpcs": ".syncNpcs()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L1280 | neighbors=[ComprehensivePlaceholderExpansion, .triggerBackgroundLeaderboardCoinsRefre…, .triggerBackgroundLeaderboardDonatorsRe…, .triggerBackgroundLeaderboardVotersRefr…, .triggerBackgroundMonthlyDonatorsRefres…]
- "placeholders_legacyplaceholderexpansion": "LegacyPlaceholderExpansion.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/LegacyPlaceholderExpansion.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatSync, OfflinePlayer, PlaceholderExpansion, LegacyPlaceholderExpansion]
- "placeholders_placeholdermanager_placeholdermanager_getcacheddata": ".getCachedData()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/PlaceholderManager.java:L344 | neighbors=[PlaceholderManager, .getPlayerPackages(), .getPlayerRank(), .getServerTotalCoins(), .getTotalPlayersWithCoins()]
- "player_playeroffhandswap": "PlayerOffHandSwap.java" | kind=code-symbol | source=Plugins/BharatHub/src/main/java/dev/strafbefehl/BharatHub/module/modules/player/PlayerOffHandSwap.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, DeluxeHubPlugin, Module, ModuleType, PlayerOffHandSwap]
- "pluginhook": "PluginHook" | kind=code-symbol | neighbors=[BaseHead.java, BaseHead, DatabaseHead.java, DatabaseHead, HooksManager]
- "pluginscheduler": "PluginScheduler" | kind=code-symbol | neighbors=[CoinFlipPlugin.java, CoinFlipPlugin, BukkitSchedulerImpl, FoliaSchedulerImpl, SchedulerProvider]
- "presentation_generateauthimages": "GenerateAuthImages.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/GenerateAuthImages.java:L1 | neighbors=[c3dabcb fix(protocol): remove redundant…, d4183b8 Fix 1.20.2-1.21.4 LEVEL_CHUNK_W…, BufferedImage, AuthScene, GenerateAuthImages]
- "presentation_generateauthimages_generateauthimages_createauthimage": ".createAuthImage()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/GenerateAuthImages.java:L157 | neighbors=[GenerateAuthImages, .drawCommandBox(), .drawCompactKeybind(), .drawInfoBadge(), .main()]
- "protocol_protocoladapterregistry_protocoladapterregistry": "ProtocolAdapterRegistry" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ProtocolAdapterRegistry.java:L15 | neighbors=[ProtocolAdapterRegistry.java, .get(), .ProtocolAdapterRegistry(), ProtocolAdapter, ProtocolVersion]
- "redis_redismanager_redismanager_publish": ".publish()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/RedisManager.java:L185 | neighbors=[RedisManager, .announcePresence(), .cleanup(), .handleMatchmakingPayload(), .publishProfileSync()]
- "redis_redismanager_redismanager_syncconnection": ".syncConnection()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/redis/RedisManager.java:L40 | neighbors=[RedisManager, .getGlobalPlayerNames(), .getPlayerServer(), .registerPlayer(), .unregisterPlayer()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-037.json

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
