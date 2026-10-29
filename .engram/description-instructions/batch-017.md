# Node Description Batch 18 of 206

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

- "jobs_commandjobmanager_commandjobmanager_processbroadcastannouncement": ".processBroadcastAnnouncement()" | kind=code-symbol | source=Plugins/BharatSyncVelocity/src/main/java/net/bharatmc/sync/velocity/jobs/CommandJobManager.java:L623 | neighbors=[CommandJobManager, .processAnnouncementNotification(), .processChangelogNotification(), .processDonorAnnouncement(), .processMilestone(), .processPackageReceived()]
- "jobs_commandjobmanager_commandjobmanager_processcommandjob": ".processCommandJob()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/jobs/CommandJobManager.java:L167 | neighbors=[CommandJobManager, .checkPendingCommandsForPlayer(), .fetchAndProcessJobs(), .onPlayerJoin(), .onServerSwitch(), .executeCommand()]
- "kitaction": "KitAction" | kind=code-symbol | neighbors=[KitsConfigManager.java, InventoryEditActionsEditManager.java, InventoryEditActionsManager.java, InventoryEditDisplayManager.java, InventoryEditManager.java, InventoryManager.java]
- "kits_playerkits2hook_playerkits2hook": "PlayerKits2Hook" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/store/kits/PlayerKits2Hook.java:L18 | neighbors=[PlayerKits2Hook.java, BharatCore, .getKitNames(), .giveKit(), .initialize(), .isEnabled()]
- "listeners_antiexploitlistener_antiexploitlistener_kickplayer": ".kickPlayer()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/AntiExploitListener.java:L512 | neighbors=[AntiExploitListener, .handlePunishment(), .onAsyncChat(), .onBlockBreak(), .onChannelRegister(), .onPlayerMove()]
- "listeners_deathlistener": "DeathListener.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/DeathListener.java:L1 | neighbors=[166e706 Fix missing listener block for …, e77f6ba Permanent backup of BharatMC V5…, BharatCore, bukkit, Listener, DeathListener]
- "listeners_ffalistener_ffalistener": "FFAListener" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/FFAListener.java:L14 | neighbors=[FFAListener.java, BharatPVP, Listener, .FFAListener(), .onCommand(), .onDamage()]
- "listeners_guilistener_guilistener": "GuiListener" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/listeners/GuiListener.java:L15 | neighbors=[GuiListener.java, BharatRTP, Listener, .getGuiTitle(), .GuiListener(), .handleConfirmGuiClick()]
- "listeners_inventoryeditlistener": "InventoryEditListener.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/listeners/InventoryEditListener.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BukkitRunnable, ChatColor, InventoryEditManager, InventoryPlayer, Listener]
- "listeners_inventorylistener_inventorylistener": "InventoryListener" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/InventoryListener.java:L20 | neighbors=[InventoryListener.java, BharatCore, Listener, .InventoryListener(), .onClick(), .onDrag()]
- "listeners_pearlpedalhandler_pearlpedalhandler_oninteract": ".onInteract()" | kind=code-symbol | source=Plugins/BMC TOOLS/BMC TOOLS/src/main/java/net/bharatmc/bmctools/listeners/PearlPedalHandler.java:L81 | neighbors=[PearlPedalHandler, .isCooldownActive(), .isDoubleFire(), .isLocked(), .isPearlPedal(), .lock()]
- "listeners_protectionlistener_protectionlistener": "ProtectionListener" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/listeners/ProtectionListener.java:L15 | neighbors=[ProtectionListener.java, BharatPVP, Listener, .onBreak(), .onExplode(), .onMobSpawn()]
- "listeners_teleportlistener_teleportlistener": "TeleportListener" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/TeleportListener.java:L18 | neighbors=[TeleportListener.java, BharatCore, Listener, .onDamage(), .onDeath(), .onJoin()]
- "listeners_voidlistener_voidlistener": "VoidListener" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/listeners/VoidListener.java:L15 | neighbors=[VoidListener.java, BharatCore, Listener, .findSafeLocation(), .isSafeBlock(), .onVoidFall()]
- "login_bharatlogin_bharatlogin_isplayerinlimbo": ".isPlayerInLimbo()" | kind=code-symbol | source=Plugins/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java:L1422 | neighbors=[BharatLogin, .getLimboServerName(), .getPlayer(), .isAuthenticated(), .onChat(), .onCommandExecute()]
- "manager_commandguardmanager_commandguardmanager": "CommandGuardManager" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CommandGuardManager.java:L14 | neighbors=[CommandGuardManager.java, BharatCore, FileConfiguration, .CommandGuardManager(), .getBlockedCommands(), .getBlockedMessage()]
- "manager_customcommandmanager": "CustomCommandManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/CustomCommandManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, CommandExecutor, ConfigurationSection, FileConfiguration]
- "manager_economymanager": "EconomyManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/EconomyManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, DecimalFormat, EconomyManager]
- "manager_flymanager_flymanager_starttasks": ".startTasks()" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/FlyManager.java:L156 | neighbors=[FlyManager, .FlyManager(), .actionBar(), .buildFlyActionBar(), .disableFly(), .formatTime()]
- "manager_godmanager": "GodManager.java" | kind=code-symbol | source=Plugins/Bharat-core/src/main/java/com/sryel/bharatcore/manager/GodManager.java:L1 | neighbors=[166e706 Fix missing listener block for …, b228fc5 Sync: SEO improvements and vari…, f18bed0 feat(ticketing): unified multi-…, BharatCore, bukkit, GodManager]
- "manager_keyallmanager_keyallmanager_broadcastapproach": ".broadcastApproach()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L445 | neighbors=[KeyallManager, .format(), .getApproachBroadcast(), .getApproachPitch(), .getApproachSound(), .getApproachSubtitle()]
- "manager_keyallmanager_keyallmanager_startperiodictask": ".startPeriodicTask()" | kind=code-symbol | source=Plugins/BharatKeyall/src/main/java/com/sryel/bharatkeyall/manager/KeyallManager.java:L128 | neighbors=[KeyallManager, .loadConfig(), .checkMilestones(), .format(), .getNextAvailableTarget(), .getValidPlayerCount()]
- "manager_policemanager_policemanager": "PoliceManager" | kind=code-symbol | source=Plugins/BharatPolice/src/main/java/com/sryel/bharatpolice/manager/PoliceManager.java:L19 | neighbors=[PoliceManager.java, BharatPolice, .fromBase64(), .isOnDuty(), .PoliceManager(), .restoreInventory()]
- "managers_friendmanager_friendmanager": "FriendManager" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/FriendManager.java:L12 | neighbors=[FriendManager.java, Cache, JsonArray, Logger, .FriendManager(), .getFriendCount()]
- "managers_inventoryrequirementsmanager": "InventoryRequirementsManager.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/InventoryRequirementsManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, InventoryPlayer, ItemMeta, ItemStack, Kit, KitRequirements]
- "managers_kititemmanager_kititemmanager": "KitItemManager" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/KitItemManager.java:L26 | neighbors=[KitItemManager.java, .createItemFromKitItem(), .createKitItemFromItemStack(), .getKitItemFromConfig(), .getKitItemFromV1Config(), .KitItemManager()]
- "managers_matchmakingmanager": "MatchmakingManager.java" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/MatchmakingManager.java:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…, BharatRTP, bukkit, BukkitRunnable, Location, MatchmakingManager]
- "managers_migrationmanager": "MigrationManager.java" | kind=code-symbol | source=Plugins/PlayerKits2/src/main/java/pk/ajneb97/managers/MigrationManager.java:L1 | neighbors=[e77f6ba Permanent backup of BharatMC V5…, BukkitRunnable, KitItem, KitItemSkullData, KitsConfigManager, MigrationManager]
- "managers_playercachemanager_playercachemanager": "PlayerCacheManager" | kind=code-symbol | source=Plugins/BharatMCSocial/src/main/java/net/bharatmc/social/managers/PlayerCacheManager.java:L19 | neighbors=[PlayerCacheManager.java, BharatMCSocial, Logger, .getSuggestions(), .PlayerCacheManager(), .startTask()]
- "managers_teleportmanager_teleportmanager": "TeleportManager" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/TeleportManager.java:L10 | neighbors=[TeleportManager.java, BharatRTP, BukkitRunnable, .executeTeleport(), .getDelayTime(), .getRadiusRange()]
- "managers_visualmanager_visualmanager": "VisualManager" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/VisualManager.java:L17 | neighbors=[VisualManager.java, ArmorStand, BharatRTP, BukkitTask, .clearAll(), .spawnVisuals()]
- "managers_zonemanager_zonemanager_getzones": ".getZones()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/ZoneManager.java:L225 | neighbors=[ZoneManager, .addTriggerBlock(), .clearTriggerBlocks(), .createZone(), .deleteZone(), .loadZones()]
- "managers_zonemanager_zonemanager_loadzones": ".loadZones()" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/ZoneManager.java:L25 | neighbors=[ZoneManager, .addTriggerBlock(), .clearTriggerBlocks(), .createZone(), .deleteZone(), .ensureDefaultZone()]
- "managers_zoneportalmanager": "ZonePortalManager.java" | kind=code-symbol | source=Plugins/BharatRTP/BharatRTP/src/main/java/net/bharatmc/ayush/bharatrtp/managers/ZonePortalManager.java:L1 | neighbors=[b228fc5 Sync: SEO improvements and vari…, BharatRTP, bukkit, BukkitRunnable, Location, ZonePortalManager]
- "mapmanager": "MapManager" | kind=code-symbol | neighbors=[FFACommand.java, PartyCommand.java, RematchCommand.java, CombatListener.java, FFAListener.java, ProtectionListener.java]
- "matchmaking_rematchmanager_rematchmanager": "RematchManager" | kind=code-symbol | source=Plugins/BharatPVP/src/main/java/net/bharatmc/pvp/matchmaking/RematchManager.java:L10 | neighbors=[RematchManager.java, BharatPVP, .clear(), .getLastMode(), .getLastRanked(), .hasRequested()]
- "mcp_command_npx": "npx" | kind=code-symbol | source=.agents/mcp.json:L1 | neighbors=[context7, filesystem, github, memory-bank, playwright, postgres]
- "messages_backendmessagesender": "BackendMessageSender.java" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/messages/BackendMessageSender.java:L1 | neighbors=[166e706 Fix missing listener block for …, 85d4ed9 Add Data Import/Export feature, e77f6ba Permanent backup of BharatMC V5…, bukkit, BukkitRunnable, MessageManager]
- "minimessage": "MiniMessage" | kind=code-symbol | neighbors=[BroadcastManager.java, BroadcastManager, LeaderboardManager.java, AuthUtils, MiniMessageUtil.java, MiniMessageUtil]
- "placeholders_comprehensiveplaceholderexpansion_comprehensiveplaceholderexpansion_getcacheduration": ".getCacheDuration()" | kind=code-symbol | source=Plugins/BharatSync/src/main/java/net/bharatmc/sync/placeholders/ComprehensivePlaceholderExpansion.java:L28 | neighbors=[ComprehensivePlaceholderExpansion, .getCachedData(), .getGlobalVotes(), .getPlayerBalance(), .getPlayerPackages(), .getPlayerVotes()]

## Instructions

Write a single JSON object mapping each node id to a one-sentence description
to: D:\BharatMC\BharatMC V5.0\.engram\description-instructions\batch-017.json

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
