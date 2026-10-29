# Node Description Batch 25 of 206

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

- "listeners_killeffectlistener_killeffectlistener": "KillEffectListener" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/KillEffectListener.java:L10 | neighbors=[KillEffectListener.java, BharatPVP, Listener, .applyKillEffect(), .getKillMessage(), .KillEffectListener()]
- "listeners_kiteditorlistener": "KitEditorListener.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/KitEditorListener.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, ItemStack, Listener, KitEditorListener, Material]
- "listeners_pearlcooldownlistener_pearlcooldownlistener": "PearlCooldownListener" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/PearlCooldownListener.java:L18 | neighbors=[PearlCooldownListener.java, BharatPVP, Listener, .clearCooldown(), .onPearlThrow(), .onQuit()]
- "listeners_pearlpedalhandler_pearlpedalhandler_reserveuse": ".reserveUse()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L272 | neighbors=[PearlPedalHandler, .onInteract(), .isInfinite(), .valueOrDefault(), .writeHand(), .allowed()]
- "listeners_pearlprotectionlistener": "PearlProtectionListener.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/PearlProtectionListener.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, ItemStack, Listener, PearlProtectionListener, Material]
- "listeners_settingslistener": "SettingsListener.java" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/SettingsListener.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatPVP, Listener, SettingsListener, Player, PlayerProfile]
- "listeners_teamstatslistener_teamstatslistener": "TeamStatsListener" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/TeamStatsListener.java:L15 | neighbors=[TeamStatsListener.java, BharatCore, Listener, .onBlockBreak(), .onBlockPlace(), .onEntityDeath()]
- "lobby_lobbylistener_lobbylistener_islobby": ".isLobby()" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/lobby/LobbyListener.java:L27 | neighbors=[LobbyListener, .onBreak(), .onDamage(), .onHunger(), .onJoin(), .onPlace()]
- "login_bharatlogin_bharatlogin_fetchpremiumuuid": ".fetchPremiumUUID()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L738 | neighbors=[BharatLogin, .doPreLogin(), .debug(), .queryAshcon(), .queryMojangAPI(), .queryPlayerDB()]
- "login_bharatlogin_bharatlogin_onplayerchooseinitialserver": ".onPlayerChooseInitialServer()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1263 | neighbors=[BharatLogin, .debug(), .findInitialServer(), .getLimboServerName(), .getPlayer(), .isEmbeddedAuthEnabled()]
- "login_bharatlogin_bharatlogin_onplayerdisconnect": ".onPlayerDisconnect()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1099 | neighbors=[BharatLogin, .cancelExternalLimboTimeout(), .debug(), .getMap(), .getPlayer(), .isPlayerInLimbo()]
- "login_bharatlogin_bharatlogin_onserverconnected": ".onServerConnected()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1607 | neighbors=[BharatLogin, .cancelExternalLimboTimeout(), .getLimboServerName(), .getPlayer(), .isEmbeddedAuthEnabled(), .isPlayerInLimbo()]
- "manager_afkmanager_afkmanager_updateactivity": ".updateActivity()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AFKManager.java:L35 | neighbors=[AFKManager, .onBreak(), .onChat(), .onInteract(), .onJoin(), .onMove()]
- "manager_auditmanager": "AuditManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/AuditManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, AuditManager, Player]
- "manager_blackmarketmanager": "BlackMarketManager.java" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/BlackMarketManager.java:L1 | neighbors=[85d4ed9 Add Data Import/Export feature, BharatCore, BharatPolice, BlackMarketItem, bukkit, ItemStack]
- "manager_dailyrewardmanager": "DailyRewardManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/DailyRewardManager.java:L1 | neighbors=[166e706 Fix missing listener block for …, e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, DailyRewardManager, Player]
- "manager_databasemanager": "DatabaseManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/DatabaseManager.java:L1 | neighbors=[166e706 Fix missing listener block for …, 85d4ed9 Add Data Import/Export feature, b228fc5 Sync: SEO improvements and vari…, e77f6ba Permanent backup of BharatMC V5…, BharatCore, HikariDataSource]
- "manager_databasemanager_databasemanager_getconnection": ".getConnection()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/DatabaseManager.java:L490 | neighbors=[DatabaseManager, .createTables(), .setupSql(), .getNameFromUUID(), .getUniqueJoinCount(), .getUUIDFromName()]
- "manager_flymanager_flymanager_getpermissiondailylimit": ".getPermissionDailyLimit()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L116 | neighbors=[FlyManager, .buildFlyActionBar(), .checkFly(), .getTotalRemaining(), .performDailyReset(), .startTasks()]
- "manager_flymanager_flymanager_togglefly": ".toggleFly()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L328 | neighbors=[FlyManager, .canFlyAt(), .disableFly(), .enableFly(), .getPermissionDailyLimit(), .getTotalRemaining()]
- "manager_glowmanager_glowmanager_glowmanager": ".GlowManager()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GlowManager.java:L37 | neighbors=[GlowManager, .getGlowColor(), .isGlowing(), .removeMirrorTeam(), .setupColorValues(), .updateMirrorTeam()]
- "manager_keyallmanager_keyallmanager_getvalidplayers": ".getValidPlayers()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L37 | neighbors=[KeyallManager, .checkMilestones(), .getValidPlayerCount(), .runCountdown(), .runTimedCountdown(), .triggerKeyall()]
- "manager_keyallmanager_keyallmanager_triggertimedkeyall": ".triggerTimedKeyall()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L260 | neighbors=[KeyallManager, .runTimedCountdown(), .startTimedKeyallLogic(), .executeCommandsStaggered(), .format(), .getValidPlayers()]
- "manager_langmanager_langmanager": "LangManager" | kind=code-symbol | source=Plugins/Bmc-Orders/src/main/java/com/sryel/bmcorders/manager/LangManager.java:L10 | neighbors=[LangManager.java, BMCOrders, FileConfiguration, .get(), .getRaw(), .LangManager()]
- "manager_namecolormanager_namecolormanager": "NameColorManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/NameColorManager.java:L19 | neighbors=[NameColorManager.java, BharatCore, .discoverPermissions(), .equip(), .getEquipped(), .NameColorManager()]
- "manager_redismanager": "RedisManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/RedisManager.java:L1 | neighbors=[8020bf4 feat(core): implement vanish pr…, 85d4ed9 Add Data Import/Export feature, f18bed0 feat(ticketing): unified multi-…, BharatCore, JedisPool, JedisPubSub]
- "manager_spectatemanager_spectatemanager_savetodisk": ".saveToDisk()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/SpectateManager.java:L64 | neighbors=[SpectateManager, .getOldGameMode(), .getOldLocation(), .isAllowFlight(), .isFlying(), .startSpectating()]
- "manager_tagsmanager_tagsmanager": "TagsManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TagsManager.java:L19 | neighbors=[TagsManager.java, BharatCore, .discoverPermissions(), .equip(), .getEquipped(), .TagsManager()]
- "manager_teammanager_teammanager_savesnapshotinternal": ".saveSnapshotInternal()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/TeamManager.java:L236 | neighbors=[TeamManager, .saveAllTeamsSync(), .saveHomes(), .saveLogs(), .saveMembers(), .saveWarps()]
- "manager_warrantmanager_warrantmanager": "WarrantManager" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/WarrantManager.java:L14 | neighbors=[WarrantManager.java, BharatPolice, .hasWarrant(), .initTable(), .issueWarrant(), .revokeWarrant()]
- "managers_cachemanager": "CacheManager.java" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/CacheManager.java:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…, BharatRTP, bukkit, BukkitRunnable, Location, CacheManager]
- "managers_cooldownmanager_cooldownmanager": "CooldownManager" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/CooldownManager.java:L11 | neighbors=[CooldownManager.java, BharatRTP, .CooldownManager(), .getPlayerCooldown(), .getRemainingCooldown(), .isOnCooldown()]
- "managers_dependencymanager_dependencymanager": "DependencyManager" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/DependencyManager.java:L8 | neighbors=[DependencyManager.java, Economy, .DependencyManager(), .getVaultEconomy(), .isPaper(), .isPlaceholderAPI()]
- "managers_inventorymanager_inventorymanager_openinventory": ".openInventory()" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryManager.java:L82 | neighbors=[InventoryManager, .clickOnKitItem(), .clickOnOpenInventoryItem(), .getInventory(), .setItemActions(), .setKit()]
- "managers_mailmanager_mailmanager": "MailManager" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/MailManager.java:L11 | neighbors=[MailManager.java, Logger, .clearInbox(), .getInbox(), .MailManager(), .markAllRead()]
- "managers_migrationmanager_migrationmanager": "MigrationManager" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/MigrationManager.java:L18 | neighbors=[MigrationManager.java, .getDisplayItem(), .migrate(), .migrateKits(), .migratePlayers(), .MigrationManager()]
- "managers_movementtracker_movementtracker": "MovementTracker" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/MovementTracker.java:L9 | neighbors=[MovementTracker.java, Location, .cancelSearch(), .isCancelled(), .isSearching(), .registerSearch()]
- "managers_playercachemanager": "PlayerCacheManager.java" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/PlayerCacheManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BharatMCSocial, Logger, PlayerCacheManager, Player, ProxyServer]
- "managers_redismanager": "RedisManager.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/managers/RedisManager.java:L1 | neighbors=[2a33a33 feat: redesign status monitor a…, e77f6ba Permanent backup of BharatMC V5…, BharatSync, JedisPool, JedisPubSub, JsonObject]
- "managers_wandmanager": "WandManager.java" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/WandManager.java:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…, ItemMeta, ItemStack, Location, WandManager, Material]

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
