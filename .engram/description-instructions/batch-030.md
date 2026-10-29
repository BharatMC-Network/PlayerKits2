# Node Description Batch 31 of 206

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

- "manager_auditmanager_auditmanager": "AuditManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AuditManager.java:L18 | neighbors=[AuditManager.java, BharatCore, .AuditManager(), .ensureFileExists(), .log(), SimpleDateFormat]
- "manager_configmanager_configmanager_loadconfig": ".loadConfig()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ConfigManager.java:L64 | neighbors=[ConfigManager, .ConfigManager(), .autoMerge(), .loadLocations(), .loadTeamSettings(), .reload()]
- "manager_customcommandmanager_customcommandmanager": "CustomCommandManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CustomCommandManager.java:L19 | neighbors=[CustomCommandManager.java, BharatCore, FileConfiguration, .CustomCommandManager(), .load(), .registerAll()]
- "manager_dailyrewardmanager_dailyrewardmanager": "DailyRewardManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/DailyRewardManager.java:L11 | neighbors=[DailyRewardManager.java, BharatCore, .canClaim(), .checkAndGiveReward(), .DailyRewardManager(), .getTodayString()]
- "manager_economymanager_economymanager_getbalance": ".getBalance()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/EconomyManager.java:L37 | neighbors=[EconomyManager, .deposit(), .getBalanceFromDb(), .getBalanceAsync(), .has(), .withdraw()]
- "manager_firmanager": "FirManager.java" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/FirManager.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, BharatCore, BharatPolice, bukkit, Location, FirManager]
- "manager_flymanager_landslistener": "LandsListener" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L610 | neighbors=[FlyManager.java, Listener, FlyManager, .LandsListener(), .onEntry(), .onLeave()]
- "manager_glowmanager_glowmanager_enableglow": ".enableGlow()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GlowManager.java:L81 | neighbors=[GlowManager, .applyGlow(), .updateMirrorTeam(), .updateTabGlow(), .handleJoin(), .restoreGlow()]
- "manager_keyallmanager_keyallmanager_runtimedcountdown": ".runTimedCountdown()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L224 | neighbors=[KeyallManager, .format(), .getValidPlayers(), .parseSound(), .triggerTimedKeyall(), .startTimedKeyallLogic()]
- "manager_landshelper": "LandsHelper.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsHelper.java:L1 | neighbors=[166e706 Fix missing listener block for …, 8fcf5af chore: cleanup scrap files, upd…, b228fc5 Sync: SEO improvements and vari…, LandsHelper, Player, Plugin]
- "manager_landsintegrationmanager_landseventlistener": "LandsEventListener" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/LandsIntegrationManager.java:L218 | neighbors=[LandsIntegrationManager.java, BharatCore, Listener, .LandsEventListener(), .onAreaEnter(), .onAreaLeave()]
- "manager_ordermanager_ordermanager_matches": ".matches()" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/OrderManager.java:L370 | neighbors=[OrderManager, .countMatchingItems(), .getEnchantments(), .hasContainerContents(), .isContainer(), .removeItems()]
- "manager_perkcooldownmanager": "PerkCooldownManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/PerkCooldownManager.java:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, PerkCooldownManager, Player]
- "manager_reportmanager_reportdata": "ReportData" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ReportManager.java:L185 | neighbors=[ReportManager.java, .getReason(), .getReporter(), .getTarget(), .getTimestamp(), .ReportData()]
- "manager_spectatemanager_spectatemanager_isspectating": ".isSpectating()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SpectateManager.java:L217 | neighbors=[SpectateManager, .onGameModeChange(), .onJoin(), .onTargetQuit(), .onWorldChange(), .toggleSpectate()]
- "manager_storecommandmanager": "StoreCommandManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/StoreCommandManager.java:L1 | neighbors=[8020bf4 feat(core): implement vanish pr…, 89322c9 fix(core): migrate to native pr…, BharatCore, bukkit, JsonObject, StoreCommandManager]
- "manager_teammanager_teammanager_transferleadership": ".transferLeadership()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L694 | neighbors=[TeamManager, .addLog(), .addMember(), .getBaseLimit(), .removeAlly(), .saveTeamSync()]
- "manager_teleportmanager_teleportmanager_performteleport": ".performTeleport()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeleportManager.java:L126 | neighbors=[TeleportManager, .applyProtection(), .findSafeLocation(), .setLastLocation(), .teleportWithWarmup(), .run()]
- "manager_teleportmanager_warmuptask": "WarmupTask" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeleportManager.java:L191 | neighbors=[TeleportManager.java, Location, .run(), .WarmupTask(), Player, Runnable]
- "manager_thememanager_thememanager": "ThemeManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/ThemeManager.java:L9 | neighbors=[ThemeManager.java, BharatCore, .applyTheme(), .loadTheme(), .reload(), .ThemeManager()]
- "manager_tpamanager": "TpaManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TpaManager.java:L1 | neighbors=[166e706 Fix missing listener block for …, e77f6ba Permanent backup of BharatMC V5…, BharatCore, TpaManager, TpaRequest, Player]
- "manager_worldmanager": "WorldManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WorldManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatCore, bukkit, WorldManager, World, YamlConfiguration]
- "manager_worldmanager_worldmanager_getmanagedworlds": ".getManagedWorlds()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/WorldManager.java:L256 | neighbors=[WorldManager, .getImportableWorlds(), .getUnloadedManagedWorlds(), .importWorld(), .isManaged(), .loadWorld()]
- "managers_cachemanager_cachemanager": "CacheManager" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/CacheManager.java:L26 | neighbors=[CacheManager.java, BharatRTP, Location, .CacheManager(), .getCachedLocation(), .startCaching()]
- "managers_friendmanager": "FriendManager.java" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/FriendManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, Cache, JsonArray, Logger, FriendManager, SocialApiClient]
- "managers_kitsmanager_kitsmanager_givekit": ".giveKit()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/KitsManager.java:L153 | neighbors=[KitsManager, .giveFirstJoinKit(), .executeAction(), .getKitByName(), .passPrice(), .sendKitActions()]
- "managers_messagerouter_messagerouter_sendchat": ".sendChat()" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MessageRouter.java:L275 | neighbors=[MessageRouter, .deliverDecryptedMessageToPlayer(), .deliverUnencryptedMessage(), .routePrivateMessage(), .routeReply(), .sendActionBarAndChat()]
- "managers_teleportmanager": "TeleportManager.java" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/TeleportManager.java:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…, BharatRTP, BukkitRunnable, Location, TeleportManager, Player]
- "model_customcommandmeta_customcommandmeta": "CustomCommandMeta" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/CustomCommandMeta.java:L5 | neighbors=[CustomCommandMeta.java, .CustomCommandMeta(), .getAliases(), .getMessages(), .getName(), .getPermission()]
- "model_team": "Team.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/model/Team.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, bukkit, Inventory, Location, MemberStats, Team]
- "network_proxymanager_proxymanager": "ProxyManager" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/network/ProxyManager.java:L11 | neighbors=[ProxyManager.java, BharatPVP, .onPluginMessageReceived(), .ProxyManager(), .sendToServer(), PluginMessageListener]
- "party_party_party": "Party" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/party/Party.java:L7 | neighbors=[Party.java, .addMember(), .getLeader(), .getMembers(), .Party(), .removeMember()]
- "pinata_pinataconfigmanager_pinataconfigmanager_saveconfig": ".saveConfig()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/pinata/PinataConfigManager.java:L108 | neighbors=[PinataConfigManager, .getConfig(), .setPos1(), .setPos2(), .setRadius(), .toggleEnabled()]
- "placeholder_bharatpvpexpansion": "BharatPVPExpansion.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/placeholder/BharatPVPExpansion.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, OfflinePlayer, BharatPVPExpansion, PlaceholderExpansion, PlayerProfile]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getvotepartystatus": ".getVotePartyStatus()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L786 | neighbors=[ComprehensivePlaceholderExpansion, .getVotePartyProgressBar(), .extractVotePartyField(), .getCacheDuration(), .triggerBackgroundVotePartyRefresh(), .onRequest()]
- "policemanager": "PoliceManager" | kind=code-symbol | neighbors=[BharatPolice.java, BharatPolice, BlackMarketCommand.java, BlackMarketCommand, PoliceCommand.java, PoliceCommand]
- "presentation_generateauthimages_generateauthimages": "GenerateAuthImages" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/presentation/GenerateAuthImages.java:L9 | neighbors=[GenerateAuthImages.java, .createAuthImage(), .drawCommandBox(), .drawCompactKeybind(), .drawInfoBadge(), .main()]
- "protocol_classicprotocoladapter": "ClassicProtocolAdapter.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/ClassicProtocolAdapter.java:L1 | neighbors=[b420254 Fix 1.21.11 Auth-Limbo visual p…, c3dabcb fix(protocol): remove redundant…, f05fa83 fix(protocol): resolve 1.21.11 …, ByteBuf, ClassicProtocolAdapter, ProtocolVersion]
- "protocol_legacyprotocoladapter": "LegacyProtocolAdapter.java" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/embedded/protocol/LegacyProtocolAdapter.java:L1 | neighbors=[b420254 Fix 1.21.11 Auth-Limbo visual p…, c3dabcb fix(protocol): remove redundant…, f05fa83 fix(protocol): resolve 1.21.11 …, ByteBuf, LegacyProtocolAdapter, ProtocolVersion]
- "ranking_rankingmanager": "RankingManager.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/ranking/RankingManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, Cache, DatabaseManager, Player, RankingManager]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-030.json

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
