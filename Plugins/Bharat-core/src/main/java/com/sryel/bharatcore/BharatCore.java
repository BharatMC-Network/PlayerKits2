package com.sryel.bharatcore;

import com.sryel.bharatcore.commands.CoreCommands;
import com.sryel.bharatcore.commands.TpaCommands;
import com.sryel.bharatcore.listeners.ChatListener;
import com.sryel.bharatcore.listeners.JoinLeaveListener;
import com.sryel.bharatcore.manager.ConfigManager;
import com.sryel.bharatcore.manager.TpaManager;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.entity.Player;

import com.sryel.bharatcore.commands.HomesCommands;
import com.sryel.bharatcore.manager.HomesManager;
import org.jetbrains.annotations.NotNull;
import revxrsal.commands.Lamp;
import revxrsal.commands.bukkit.BukkitLamp;
import revxrsal.commands.bukkit.actor.BukkitCommandActor;
import com.sryel.bharatcore.manager.*;
import java.util.*;

public class BharatCore extends JavaPlugin {

    private static BharatCore instance;

    private ConfigManager configManager;
    private com.sryel.bharatcore.security.MalwareScannerManager malwareScannerManager;
    private TpaManager tpaManager;
    private HomesManager homesManager;
    private com.sryel.bharatcore.manager.WorldManager worldManager;
    private com.sryel.bharatcore.manager.WarpsManager warpsManager;
    private ChatColorManager chatColorManager;
    private ShardShopManager shardShopManager;
    private DailyRewardManager dailyRewardManager;
    private EconomyManager economyManager;
    private com.sryel.bharatcore.manager.TeamManager teamManager;
    private com.sryel.bharatcore.manager.TagsManager tagsManager;
    private com.sryel.bharatcore.manager.NameColorManager nameColorManager;
    private com.sryel.bharatcore.manager.GlowManager glowManager;
    private com.sryel.bharatcore.manager.DatabaseManager databaseManager;
    private com.sryel.bharatcore.manager.RedisManager redisManager;
    private com.sryel.bharatcore.manager.JailManager jailManager;
    private com.sryel.bharatcore.listeners.BungeeChannelListener bungeeChannelListener;
    private com.sryel.bharatcore.manager.CacheManager cacheManager;
    private com.sryel.bharatcore.manager.ProfileManager profileManager;
    private com.sryel.bharatcore.manager.AuditManager auditManager;
    private com.sryel.bharatcore.manager.ModerationManager moderationManager;
    private com.sryel.bharatcore.manager.CommandGuardManager commandGuardManager;
    private com.sryel.bharatcore.manager.StaffManager staffManager;
    private com.sryel.bharatcore.manager.ReportManager reportManager;
    private com.sryel.bharatcore.manager.CustomCommandManager customCommandManager;
    private com.sryel.bharatcore.manager.AFKManager afkManager;
    private com.sryel.bharatcore.manager.SocialManager socialManager;
    private com.sryel.bharatcore.manager.FreezeManager freezeManager;
    private com.sryel.bharatcore.manager.ShardsManager shardsManager;
    private com.sryel.bharatcore.manager.AFKZoneManager afkZoneManager;
    private com.sryel.bharatcore.manager.NickManager nickManager;
    private com.sryel.bharatcore.manager.TeleportManager teleportManager;
    private com.sryel.bharatcore.manager.NightVisionManager nightVisionManager;
    private com.sryel.bharatcore.manager.SpectateManager spectateManager;
    private com.sryel.bharatcore.manager.PerkCooldownManager perkCooldownManager;
    private com.sryel.bharatcore.manager.CombatManager combatManager;
    private com.sryel.bharatcore.hooks.WorldGuardHook worldGuardHook;
    private com.sryel.bharatcore.manager.GodManager godManager;
    private com.sryel.bharatcore.manager.FlyManager flyManager;
    private com.sryel.bharatcore.manager.ThemeManager themeManager;
    private com.sryel.bharatcore.manager.StoreCommandManager storeCommandManager;

    public static BharatCore getInstance() {
        return instance;
    }

    public com.sryel.bharatcore.manager.StoreCommandManager getStoreCommandManager() {
        return storeCommandManager;
    }

    public com.sryel.bharatcore.manager.CombatManager getCombatManager() {
        return combatManager;
    }

    public com.sryel.bharatcore.manager.GodManager getGodManager() {
        return godManager;
    }

    public com.sryel.bharatcore.manager.FlyManager getFlyManager() {
        return flyManager;
    }

    public com.sryel.bharatcore.hooks.WorldGuardHook getWorldGuardHook() {
        return worldGuardHook;
    }

    public com.sryel.bharatcore.manager.LandsIntegrationManager getLandsManager() {
        return com.sryel.bharatcore.manager.LandsIntegrationManager.getInstance();
    }

    private com.sryel.bharatcore.commands.PerkCommands perkCommands;
    private com.sryel.bharatcore.coinshop.CoinShopManager coinShopManager;
    private com.sryel.bharatcore.coinshop.CoinShopMessageListener coinShopMessageListener;
    private Lamp<BukkitCommandActor> lamp;
    private boolean chatLocked = false;
    private java.net.http.HttpClient httpClient;

    // --- Isolated Modules (Migrated from BharatSync) ---
    private com.sryel.bharatcore.store.StoreModule storeModule;
    private com.sryel.bharatcore.vote.VoteModule voteModule;
    private com.sryel.bharatcore.store.StoreMessageManager storeMessageManager;
    private com.sryel.bharatcore.store.kits.KitIntegrationManager kitIntegrationManager;
    private com.sryel.bharatcore.store.donations.DonationManager donationManager;
    private com.sryel.bharatcore.pinata.PinataManager pinataManager;
    private com.sryel.bharatcore.hooks.ExcellentCratesHook excellentCratesHook;

    public com.sryel.bharatcore.hooks.ExcellentCratesHook getExcellentCratesHook() {
        return excellentCratesHook;
    }

    public final java.util.List<com.sryel.bharatcore.utils.BCTask> activeTasks = java.util.Collections
            .synchronizedList(new java.util.ArrayList<>());

    @Override
    public void onLoad() {
        // Register Lands custom role flags during onLoad
        com.sryel.bharatcore.manager.LandsIntegrationManager.getInstance().initOnLoad(this);
    }

    @Override
    public void onEnable() {
        verifyClassIntegrity();
        instance = this;

        // Initialize shared HttpClient
        this.httpClient = java.net.http.HttpClient.newBuilder()
                .connectTimeout(java.time.Duration.ofSeconds(10))
                .followRedirects(java.net.http.HttpClient.Redirect.NORMAL)
                .build();

        // --- Initialize and Run Antimalware Scanner ---
        this.malwareScannerManager = new com.sryel.bharatcore.security.MalwareScannerManager(this);
        this.malwareScannerManager.scanAndQuarantineOnStartup();

        // --- Initialize Floodgate API support ---
        com.sryel.bharatcore.utils.FloodgateUtil.init();

        // --- Premium Startup Banner ---
        getServer().getConsoleSender().sendMessage(com.sryel.bharatcore.utils.CC.parseMixed(
                "<neutral>&m                                                                                "));
        getServer().getConsoleSender().sendMessage(com.sryel.bharatcore.utils.CC.parseMixed(
                "&4 ██████╗ ██╗  ██╗ █████╗ ██████╗  █████╗ ████████╗      ██████╗  ██████╗ ██████╗ ███████╗"));
        getServer().getConsoleSender().sendMessage(com.sryel.bharatcore.utils.CC.parseMixed(
                "&4 ██╔══██╗██║  ██║██╔══██╗██╔══██╗██╔══██╗╚══██╔══╝     ██╔════╝ ██╔═══██╗██╔══██╗██╔════╝"));
        getServer().getConsoleSender().sendMessage(com.sryel.bharatcore.utils.CC.parseMixed(
                "&4 ██████╔╝███████║███████║██████╔╝███████║   ██║        ██║      ██║   ██║██████╔╝█████╗  "));
        getServer().getConsoleSender().sendMessage(com.sryel.bharatcore.utils.CC.parseMixed(
                "&4 ██╔══██╗██╔══██║██╔══██║██╔══██║██╔══██║   ██║        ██║      ██║   ██║██╔══██╗██╔══╝  "));
        getServer().getConsoleSender().sendMessage(com.sryel.bharatcore.utils.CC.parseMixed(
                "&4 ██████╔╝██║  ██║██║  ██║██║  ██║██║  ██║   ██║        ╚██████╗ ╚██████╔╝██║  ██║███████╗"));
        getServer().getConsoleSender().sendMessage(com.sryel.bharatcore.utils.CC.parseMixed(
                "&4 ╚═════╝ ╚═╝  ╚═╝╚═╝  ╚═╝╚═╝  ╚═╝╚═╝  ╚═╝   ╚═╝         ╚═════╝  ╚═════╝ ╚═╝  ╚═╝╚══════╝"));
        getServer().getConsoleSender().sendMessage(com.sryel.bharatcore.utils.CC.parseMixed("<highlight>                   Bharat Core Infrastructure <neutral>v"
                + getPluginMeta().getVersion() + " <neutral>by <highlight>brdshado"));
        getServer().getConsoleSender().sendMessage(com.sryel.bharatcore.utils.CC.parseMixed(
                "<neutral>&m                                                                                "));
        getServer().getConsoleSender()
                .sendMessage(com.sryel.bharatcore.utils.CC.parseMixed("&4  Status: <highlight>Production Ready"));
        getServer().getConsoleSender()
                .sendMessage(
                        com.sryel.bharatcore.utils.CC
                                .parseMixed(
                                        "&4  Modules: <highlight>"
                                                + (getConfig().getConfigurationSection("modules") != null ? getConfig()
                                                        .getConfigurationSection("modules").getKeys(false).size() : 0)
                                                + " Active"));
        getServer().getConsoleSender().sendMessage(com.sryel.bharatcore.utils.CC.parseMixed(""));

        // --- Load Configs & Sounds ---
        SoundManager.init(this);
        configManager = new com.sryel.bharatcore.manager.ConfigManager(this);
        themeManager = new com.sryel.bharatcore.manager.ThemeManager(this);
        storeMessageManager = new com.sryel.bharatcore.store.StoreMessageManager(this);
        kitIntegrationManager = new com.sryel.bharatcore.store.kits.KitIntegrationManager(this);
        donationManager = new com.sryel.bharatcore.store.donations.DonationManager(this);
        excellentCratesHook = new com.sryel.bharatcore.hooks.ExcellentCratesHook(this);
        databaseManager = new com.sryel.bharatcore.manager.DatabaseManager(this);
        storeCommandManager = new com.sryel.bharatcore.manager.StoreCommandManager(this);
        redisManager = new com.sryel.bharatcore.manager.RedisManager(this);
        moderationManager = new com.sryel.bharatcore.manager.ModerationManager(this);

        // Initialize High-Performance Libraries
        cacheManager = new com.sryel.bharatcore.manager.CacheManager(this);
        profileManager = new com.sryel.bharatcore.manager.ProfileManager(this);
        auditManager = new com.sryel.bharatcore.manager.AuditManager(this);
        jailManager = new com.sryel.bharatcore.manager.JailManager(this);
        commandGuardManager = new com.sryel.bharatcore.manager.CommandGuardManager(this);
        staffManager = new com.sryel.bharatcore.manager.StaffManager(this);
        glowManager = new com.sryel.bharatcore.manager.GlowManager(this);
        if (isModuleEnabled("teams")) {
            teamManager = new com.sryel.bharatcore.manager.TeamManager(this);
        }
        afkManager = new com.sryel.bharatcore.manager.AFKManager(this);
        socialManager = new com.sryel.bharatcore.manager.SocialManager(this);
        freezeManager = new com.sryel.bharatcore.manager.FreezeManager(this);
        economyManager = new com.sryel.bharatcore.manager.EconomyManager(this);
        shardsManager = new com.sryel.bharatcore.manager.ShardsManager(this);
        afkZoneManager = new com.sryel.bharatcore.manager.AFKZoneManager(this);
        nickManager = new com.sryel.bharatcore.manager.NickManager(this);
        teleportManager = new com.sryel.bharatcore.manager.TeleportManager(this);
        nightVisionManager = new com.sryel.bharatcore.manager.NightVisionManager(this);
        spectateManager = new com.sryel.bharatcore.manager.SpectateManager(this);
        perkCooldownManager = new com.sryel.bharatcore.manager.PerkCooldownManager(this);
        godManager = new com.sryel.bharatcore.manager.GodManager(this);
        flyManager = new com.sryel.bharatcore.manager.FlyManager(this);

        // --- Initialize Lands Integration Module ---
        com.sryel.bharatcore.manager.LandsIntegrationManager.getInstance().initOnEnable(this);

        if (isModuleEnabled("combat")) {
            worldGuardHook = new com.sryel.bharatcore.hooks.WorldGuardHook();
            combatManager = new com.sryel.bharatcore.manager.CombatManager(this);
        }

        // --- Register Vault Economy ---
        if (isModuleEnabled("economy") && getServer().getPluginManager().getPlugin("Vault") != null) {
            getServer().getServicesManager().register(net.milkbowl.vault.economy.Economy.class,
                    new com.sryel.bharatcore.hooks.VaultEconomyProvider(this), this,
                    org.bukkit.plugin.ServicePriority.Highest);
            getLogger().info("Registered BharatCore Economy to Vault.");
        }

        // ── Initialize ALL Managers ──────────────────────────────────────────────
        reportManager = new com.sryel.bharatcore.manager.ReportManager(this);
        customCommandManager = new com.sryel.bharatcore.manager.CustomCommandManager(this);
        tagsManager = new com.sryel.bharatcore.manager.TagsManager(this);
        nameColorManager = new com.sryel.bharatcore.manager.NameColorManager(this);
        this.chatColorManager = new ChatColorManager(this);
        this.shardShopManager = new ShardShopManager(this);
        this.dailyRewardManager = new DailyRewardManager(this);
        tpaManager = new com.sryel.bharatcore.manager.TpaManager(this);
        homesManager = new com.sryel.bharatcore.manager.HomesManager(this);

        if (isModuleEnabled("worlds")) {
            worldManager = new com.sryel.bharatcore.manager.WorldManager(this);
        }

        warpsManager = new com.sryel.bharatcore.manager.WarpsManager(this);

        // Load Public Homes
        homesManager.loadPublicHomes();
        // Refresh every 5 minutes
        activeTasks.add(com.sryel.bharatcore.utils.SchedulerUtil.runGlobalTimer(homesManager::loadPublicHomes,
                20 * 60 * 5, 20 * 60 * 5));

        // --- Initialize Lamp ---
        revxrsal.commands.bukkit.BukkitLampConfig<BukkitCommandActor> lampConfig = revxrsal.commands.bukkit.BukkitLampConfig.builder(this)
                .disableBrigadier()
                .build();

        lamp = BukkitLamp.builder(lampConfig)
                .parameterTypes(p -> {
                    p.addParameterType(org.bukkit.enchantments.Enchantment.class, (input, context) -> {
                        String val = input.readString();
                        org.bukkit.NamespacedKey key = org.bukkit.NamespacedKey.fromString(val.toLowerCase());
                        org.bukkit.enchantments.Enchantment enchant = (key != null)
                                ? org.bukkit.Registry.ENCHANTMENT.get(key)
                                : null;
                        if (enchant == null) {
                            enchant = org.bukkit.Registry.ENCHANTMENT
                                    .get(org.bukkit.NamespacedKey.minecraft(val.toLowerCase()));
                        }
                        if (enchant == null) {
                            throw new revxrsal.commands.exception.EnumNotFoundException(val);
                        }
                        return enchant;
                    });
                })
                .suggestionProviders(s -> {
                    s.addProviderForAnnotation(revxrsal.commands.annotation.Suggest.class, suggest -> {
                        String[] values = suggest.value();
                        if (values.length == 0)
                            return null;
                        String name = values[0];
                        return switch (name) {
                            case "actions" -> context -> java.util.Arrays.asList("give", "take", "set", "reset",
                                    "history", "rollback");
                            case "shards_actions" -> context -> java.util.Arrays.asList("give", "take", "set");
                            case "boolean" -> context -> java.util.Arrays.asList("true", "false");
                            case "@players" -> context -> {
                                org.bukkit.entity.Player sender = context.actor().isPlayer()
                                        ? context.actor().asPlayer()
                                        : null;
                                return org.bukkit.Bukkit.getOnlinePlayers().stream()
                                        .filter(p -> sender == null || !staffManager.isVanished(p.getUniqueId())
                                                || sender.hasPermission("bharatcore.staff.seevanish")
                                                || p.equals(sender))
                                        .map(org.bukkit.entity.Player::getName)
                                        .toList();
                            };
                            case "@warps" -> context -> warpsManager.getWarpNames();
                            case "@blocked_words" -> context -> new java.util.ArrayList<>(configManager.blockedWords);
                            case "@whitelisted_words" ->
                                context -> new java.util.ArrayList<>(configManager.whitelistedWords);
                            case "@worlds" -> context -> {
                                if (worldManager != null)
                                    return worldManager.getManagedWorlds();
                                return org.bukkit.Bukkit.getWorlds().stream().map(org.bukkit.World::getName).toList();
                            };
                            case "@homes" -> context -> {
                                if (context.actor().isPlayer()) {
                                    return new java.util.ArrayList<>(
                                            homesManager.getHomes(context.actor().asPlayer().getUniqueId()).keySet());
                                }
                                return java.util.Collections.emptyList();
                            };
                            case "@teamwarps" -> context -> {
                                if (context.actor().isPlayer()) {
                                    com.sryel.bharatcore.model.Team team = teamManager
                                            .getTeam(context.actor().asPlayer().getUniqueId());
                                    if (team != null) {
                                        return new java.util.ArrayList<>(team.getWarps().keySet());
                                    }
                                }
                                return java.util.Collections.emptyList();
                            };
                            case "@enchantments" ->
                                context -> java.util.Arrays.stream(org.bukkit.enchantments.Enchantment.values())
                                        .map(e -> e.getKey().getKey())
                                        .toList();
                            case "@public_homes" ->
                                context -> new java.util.ArrayList<>(homesManager.publicHomes.keySet());
                            case "@coinshop_categories" -> context -> {
                                if (configManager.coinShopMenuConfig != null
                                        && configManager.coinShopMenuConfig.contains("categories")) {
                                    return new java.util.ArrayList<>(configManager.coinShopMenuConfig
                                            .getConfigurationSection("categories").getKeys(false));
                                }
                                return java.util.Collections.emptyList();
                            };
                            case "@coinshop_items" -> context -> {
                                if (configManager.coinShopMenuConfig != null
                                        && configManager.coinShopMenuConfig.contains("categories")) {
                                    java.util.List<String> items = new java.util.ArrayList<>();
                                    for (String cat : configManager.coinShopMenuConfig
                                            .getConfigurationSection("categories").getKeys(false)) {
                                        if (configManager.coinShopMenuConfig.contains("categories." + cat + ".items")) {
                                            items.addAll(configManager.coinShopMenuConfig
                                                    .getConfigurationSection("categories." + cat + ".items")
                                                    .getKeys(false));
                                        }
                                    }
                                    return items;
                                }
                                return java.util.Collections.emptyList();
                            };
                            default -> null;
                        };
                    });
                })
                .build();

        // Register permissions to help Paper's command tree recognize dynamic commands
        registerPermissions();

        // --- Register Commands & Listeners ---
        registerAllCommands();

        // Final sync delayed to ensure Paper catches dynamic commands after modules
        // fully enable
        com.sryel.bharatcore.utils.SchedulerUtil.runGlobalDelayed(() -> {
            for (org.bukkit.entity.Player p : org.bukkit.Bukkit.getOnlinePlayers()) {
                com.sryel.bharatcore.utils.SchedulerUtil.syncCommands(p);
            }
            getLogger().info("[CMD] Command tree synchronization task dispatched.");
        }, 20L); // 1 second delay for maximum reliability

        // --- Register Other Listeners ---
        if (isModuleEnabled("chat")) {
            getServer().getPluginManager().registerEvents(new com.sryel.bharatcore.listeners.ChatListener(this), this);
        }
        getServer().getPluginManager().registerEvents(new com.sryel.bharatcore.listeners.InventoryListener(this), this);

        getServer().getPluginManager().registerEvents(new com.sryel.bharatcore.listeners.JoinLeaveListener(this), this);
        getServer().getPluginManager().registerEvents(new com.sryel.bharatcore.listeners.TeleportListener(this), this);
        this.bungeeChannelListener = new com.sryel.bharatcore.listeners.BungeeChannelListener(this);
        getServer().getPluginManager().registerEvents(bungeeChannelListener, this);

        if (isModuleEnabled("command-guard")) {
            getServer().getPluginManager().registerEvents(new com.sryel.bharatcore.listeners.CommandListener(this),
                    this);
        }

        getServer().getPluginManager().registerEvents(new com.sryel.bharatcore.listeners.DeathListener(this), this);

        if (isModuleEnabled("teams")) {
            getServer().getPluginManager().registerEvents(new com.sryel.bharatcore.listeners.TeamListener(this), this);
            getServer().getPluginManager().registerEvents(new com.sryel.bharatcore.listeners.TeamStatsListener(this),
                    this);
        }

        if (isModuleEnabled("staff")) {
            getServer().getPluginManager().registerEvents(new com.sryel.bharatcore.listeners.FreezeListener(this),
                    this);
            getServer().getPluginManager().registerEvents(new com.sryel.bharatcore.listeners.NickListener(this), this);
            getServer().getPluginManager().registerEvents(new com.sryel.bharatcore.listeners.ServerListListener(this),
                    this);
        }

        if (isModuleEnabled("combat")) {
            getServer().getPluginManager().registerEvents(new com.sryel.bharatcore.listeners.CombatListener(this),
                    this);
        }

        if (isModuleEnabled("shards")) {
            getServer().getPluginManager().registerEvents(new com.sryel.bharatcore.listeners.AFKWandListener(this),
                    this);
        }

        getServer().getPluginManager().registerEvents(new com.sryel.bharatcore.listeners.MenuListener(), this);
        getServer().getPluginManager().registerEvents(new com.sryel.bharatcore.coinshop.ChatPromptManager(this), this);
        new com.sryel.bharatcore.utils.DialogManager(this);
        getServer().getPluginManager().registerEvents(new com.sryel.bharatcore.listeners.VoidListener(this), this);
        getServer().getPluginManager().registerEvents(new com.sryel.bharatcore.listeners.ChunkFreezeListener(this),
                this);
        com.sryel.bharatcore.listeners.AntiExploitListener antiExploitListener = new com.sryel.bharatcore.listeners.AntiExploitListener(
                this);
        getServer().getPluginManager().registerEvents(antiExploitListener, this);

        com.sryel.bharatcore.listeners.FastMechanicsListener fastMechanicsListener = new com.sryel.bharatcore.listeners.FastMechanicsListener(
                this);
        getServer().getPluginManager().registerEvents(fastMechanicsListener, this);

        // Register incoming proxy channels to intercept spoofed/malicious client
        // payloads
        String[] exploitativeChannels = {
                "velocityreport:main",
                "purpur:beehive_c2s",
                "authmevelocity:main",
                "authmevelocity:login"
        };
        for (String chan : exploitativeChannels) {
            try {
                getServer().getMessenger().registerIncomingPluginChannel(this, chan, antiExploitListener);
            } catch (Exception e) {
                getLogger()
                        .warning("Could not register incoming plugin channel: " + chan + " (" + e.getMessage() + ")");
            }
        }

        // --- PAPI Integration ---
        if (org.bukkit.Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
            new com.sryel.bharatcore.hooks.PAPIExpansion(this).register();
            new com.sryel.bharatcore.hooks.PAPIShortExpansion(this).register();
            new com.sryel.bharatcore.hooks.PAPIShardsExpansion(this).register();
            // Override %server_online% to exclude vanished players from count
            new com.sryel.bharatcore.hooks.PAPIServerExpansion(this).register();
            // Store & Coin placeholders (%bmc_*%, %bharatsync_*%, %coins_*%)
            new com.sryel.bharatcore.hooks.BMCPlaceholderExpansion(this, "bmc").register();
            new com.sryel.bharatcore.hooks.BMCPlaceholderExpansion(this, "bharatsync").register();
            new com.sryel.bharatcore.hooks.BMCPlaceholderExpansion(this, "coins").register();
        }

        // --- LuckPerms Security ---
        new com.sryel.bharatcore.hooks.LuckPermsSecurityHook(this).register();

        // --- Registered Tasks (Tracked for cleanup) ---
        // Automated inventory updates removed to prevent jitters

        // --- Register Plugin Messaging ---
        getServer().getMessenger().registerIncomingPluginChannel(this, "bharatmc:store",
                new com.sryel.bharatcore.listeners.SyncMessageListener(this));
        getServer().getMessenger().registerOutgoingPluginChannel(this, "bharatmc:store");

        // --- Hydrate Online Players (Hot-Reload Safety) ---
        if (!getServer().getOnlinePlayers().isEmpty()) {
            getLogger().info("Server reload detected. Hydrating profiles for " + getServer().getOnlinePlayers().size()
                    + " online players...");
            for (Player p : getServer().getOnlinePlayers()) {
                profileManager.loadProfile(p.getUniqueId(), p.getName()).thenAccept(profile -> {
                    if (profile != null && !profile.isFailedLoad()) {
                        com.sryel.bharatcore.utils.SchedulerUtil.runSync(() -> {
                            if (p.isOnline()) {
                                // Restore Glow
                                if (isModuleEnabled("glow") && glowManager != null) {
                                    glowManager.handleJoin(p);
                                }
                                // Restore Tag & Name Color
                                com.sryel.bharatcore.listeners.JoinLeaveListener.updateTabName(p);
                            }
                        });
                    }
                });
            }
        }

        getLogger().info("==================================================");
        getLogger()
                .info("🚀 BharatCore Enterprise Suite v" + getPluginMeta().getVersion() + " initialized successfully!");
        getLogger().info("📋 Server Node: " + getConfig().getString("server-name", "unknown"));
        getLogger().info("🌐 Store Module: " + (isModuleEnabled("store") ? "ONLINE" : "OFFLINE") + " ("
                + getConfig().getString("modules.store.url", "https://store.bharatmc.net") + ")");
        getLogger().info("🗳️ Vote Module: " + (isModuleEnabled("vote") ? "ONLINE" : "OFFLINE") + " (Party="
                + getConfig().getBoolean("modules.vote.submodules.party", true) + ", Piñata="
                + getConfig().getBoolean("modules.vote.submodules.pinata", true) + ")");
        getLogger().info("⚡ Redis Engine: " + (redisManager != null ? "ACTIVE" : "DISABLED"));
        getLogger().info("🛠️ Hooks: PlayerKits2=" + (kitIntegrationManager != null) + ", ExcellentCrates="
                + (excellentCratesHook != null && excellentCratesHook.isEnabled()) + ", Vault="
                + (getServer().getPluginManager().getPlugin("Vault") != null));
        getLogger().info("==================================================");
    }

    public boolean isChatLocked() {
        return chatLocked;
    }

    public void setChatLocked(boolean chatLocked) {
        this.chatLocked = chatLocked;
    }

    @Override
    public void onDisable() {
        // 1. Cancel all active tracked tasks (Crucial for reloads/Folia)
        activeTasks.forEach(com.sryel.bharatcore.utils.BCTask::cancel);
        activeTasks.clear();

        // 2. Clear Bukkit Schedulers (Paper legacy fallback)
        if (isFolia()) {
            getServer().getGlobalRegionScheduler().cancelTasks(this);
            getServer().getAsyncScheduler().cancelTasks(this);
        } else {
            getServer().getScheduler().cancelTasks(this);
        }

        // 3. Flush all dirty data to DB (Synchronous to prevent loss)
        if (profileManager != null)
            profileManager.saveAllSync();
        if (staffManager != null)
            staffManager.saveDataSync();
        if (teamManager != null) {
            teamManager.saveAllTeamsSync();
            teamManager.saveCooldownsSync();
        }

        if (warpsManager != null)
            warpsManager.saveSync();

        // Return all spectating players
        if (spectateManager != null) {
            org.bukkit.Bukkit.getOnlinePlayers().forEach(p -> {
                if (spectateManager.isSpectating(p.getUniqueId())) {
                    spectateManager.stopSpectating(p);
                }
            });
        }

        // Clear perk cooldown state
        if (perkCooldownManager != null) {
            org.bukkit.Bukkit.getOnlinePlayers().forEach(p -> perkCooldownManager.clearPlayer(p.getUniqueId()));
        }

        // 4. Shutdown Storage last
        if (databaseManager != null)
            databaseManager.shutdown();
        if (redisManager != null)
            redisManager.shutdown();

        if (flyManager != null)
            flyManager.shutdown();
        if (pinataManager != null)
            pinataManager.cleanup();

        getLogger().info("BharatCore has been disabled and all resources cleared.");
    }

    public void registerCommand(String name, org.bukkit.command.CommandExecutor executor, String... aliases) {
        if (executor instanceof org.bukkit.command.TabCompleter completer) {
            registerCommand(name, executor, completer, aliases);
        } else {
            registerCommand(name, executor, (org.bukkit.command.TabCompleter) null, aliases);
        }
    }

    /**
     * Registers a command executor and optional tab completer.
     * For commands declared in plugin.yml (PluginCommand), uses setExecutor() — the
     * correct and reliable approach.
     * For dynamically-created commands not declared in plugin.yml, falls back to
     * CommandMap injection via reflection.
     */
    public void registerCommand(String name, org.bukkit.command.CommandExecutor executor,
            org.bukkit.command.TabCompleter completer, String... aliases) {
        // Primary path: command is declared in plugin.yml — use the pre-registered
        // PluginCommand.
        // commandMap.register() would silently rename it to `bharatcore:name` causing a
        // dead command.
        org.bukkit.command.PluginCommand pluginCmd = getCommand(name);
        if (pluginCmd != null) {
            pluginCmd.setExecutor(executor);
            if (completer != null) {
                pluginCmd.setTabCompleter(completer);
            }
            getLogger().info("[CMD] Bound /" + name + " → " + executor.getClass().getSimpleName());
            return;
        }
        // getLogger().warning("[CMD] /" + name + " not found in plugin.yml — falling
        // back to dynamic registration.");
        // Inject directly into the server's CommandMap at runtime.
        try {
            Class<?> serverClass = getServer().getClass();
            java.lang.reflect.Field commandMapField = null;
            while (serverClass != null) {
                try {
                    commandMapField = serverClass.getDeclaredField("commandMap");
                    break;
                } catch (NoSuchFieldException ex) {
                    serverClass = serverClass.getSuperclass();
                }
            }
            if (commandMapField == null) {
                getLogger().severe("Could not find commandMap field — cannot register dynamic command: " + name);
                return;
            }
            commandMapField.setAccessible(true);
            org.bukkit.command.CommandMap commandMap = (org.bukkit.command.CommandMap) commandMapField.get(getServer());

            org.bukkit.command.defaults.BukkitCommand dynamicCommand = new org.bukkit.command.defaults.BukkitCommand(
                    name) {
                @Override
                public boolean execute(@NotNull org.bukkit.command.CommandSender sender, @NotNull String label,
                        @NotNull String[] args) {
                    return executor.onCommand(sender, this, label, args);
                }

                @NotNull
                @Override
                public java.util.List<String> tabComplete(@NotNull org.bukkit.command.CommandSender sender,
                        @NotNull String alias, @NotNull String[] args) {
                    if (completer != null) {
                        return completer.onTabComplete(sender, this, alias, args);
                    }
                    return super.tabComplete(sender, alias, args);
                }
            };
            if (aliases.length > 0) {
                dynamicCommand.setAliases(java.util.Arrays.asList(aliases));
            }
            commandMap.register(this.getName(), dynamicCommand);
        } catch (Exception e) {
            getLogger().severe("Failed to register dynamic command: " + name);
            e.printStackTrace();
        }
    }

    // Removed duplicate getInstance

    public java.net.http.HttpClient getHttpClient() {
        return httpClient;
    }

    public ConfigManager getConfigManager() {
        return configManager;
    }

    public ChatColorManager getChatColorManager() {
        return chatColorManager;
    }

    public ShardShopManager getShardShopManager() {
        return shardShopManager;
    }

    public DailyRewardManager getDailyRewardManager() {
        return dailyRewardManager;
    }

    public EconomyManager getEconomyManager() {
        return economyManager;
    }

    public TpaManager getTpaManager() {
        return tpaManager;
    }

    public HomesManager getHomesManager() {
        return homesManager;
    }

    public com.sryel.bharatcore.manager.WorldManager getWorldManager() {
        return worldManager;
    }

    public com.sryel.bharatcore.manager.WarpsManager getWarpsManager() {
        return warpsManager;
    }

    public com.sryel.bharatcore.manager.TeamManager getTeamManager() {
        return teamManager;
    }

    public com.sryel.bharatcore.manager.TagsManager getTagsManager() {
        return tagsManager;
    }

    public com.sryel.bharatcore.manager.NameColorManager getNameColorManager() {
        return nameColorManager;
    }

    public com.sryel.bharatcore.manager.GlowManager getGlowManager() {
        return glowManager;
    }

    public com.sryel.bharatcore.manager.DatabaseManager getDatabaseManager() {
        return databaseManager;
    }

    public com.sryel.bharatcore.manager.RedisManager getRedisManager() {
        return redisManager;
    }

    public com.sryel.bharatcore.manager.CacheManager getCacheManager() {
        return cacheManager;
    }

    public com.sryel.bharatcore.manager.ProfileManager getProfileManager() {
        return profileManager;
    }

    public com.sryel.bharatcore.manager.ModerationManager getModerationManager() {
        return moderationManager;
    }

    public com.sryel.bharatcore.manager.StaffManager getStaffManager() {
        return staffManager;
    }

    public com.sryel.bharatcore.manager.CommandGuardManager getCommandGuardManager() {
        return commandGuardManager;
    }

    public com.sryel.bharatcore.manager.ReportManager getReportManager() {
        return reportManager;
    }

    public com.sryel.bharatcore.manager.CustomCommandManager getCustomCommandManager() {
        return customCommandManager;
    }

    public com.sryel.bharatcore.manager.AFKManager getAfkManager() {
        return afkManager;
    }

    public com.sryel.bharatcore.manager.SocialManager getSocialManager() {
        return socialManager;
    }

    public com.sryel.bharatcore.manager.FreezeManager getFreezeManager() {
        return freezeManager;
    }

    public com.sryel.bharatcore.listeners.BungeeChannelListener getBungeeChannelListener() {
        return bungeeChannelListener;
    }

    public com.sryel.bharatcore.manager.ShardsManager getShardsManager() {
        return shardsManager;
    }

    public com.sryel.bharatcore.manager.AFKZoneManager getAfkZoneManager() {
        return afkZoneManager;
    }

    public com.sryel.bharatcore.manager.NickManager getNickManager() {
        return nickManager;
    }

    public com.sryel.bharatcore.manager.TeleportManager getTeleportManager() {
        return teleportManager;
    }

    public com.sryel.bharatcore.manager.NightVisionManager getNightVisionManager() {
        return nightVisionManager;
    }

    public com.sryel.bharatcore.manager.SpectateManager getSpectateManager() {
        return spectateManager;
    }

    public com.sryel.bharatcore.manager.PerkCooldownManager getPerkCooldownManager() {
        return perkCooldownManager;
    }

    public com.sryel.bharatcore.manager.AuditManager getAuditManager() {
        return auditManager;
    }

    public com.sryel.bharatcore.commands.PerkCommands getPerkCommands() {
        return perkCommands;
    }

    public com.sryel.bharatcore.coinshop.CoinShopManager getCoinShopManager() {
        return coinShopManager;
    }

    public com.sryel.bharatcore.coinshop.CoinShopMessageListener getCoinShopMessageListener() {
        return coinShopMessageListener;
    }

    public com.sryel.bharatcore.manager.JailManager getJailManager() {
        return jailManager;
    }

    public com.sryel.bharatcore.store.StoreModule getStoreModule() {
        return storeModule;
    }

    public com.sryel.bharatcore.vote.VoteModule getVoteModule() {
        return voteModule;
    }

    public com.sryel.bharatcore.store.StoreMessageManager getStoreMessageManager() {
        return storeMessageManager;
    }

    public com.sryel.bharatcore.store.kits.KitIntegrationManager getKitIntegrationManager() {
        return kitIntegrationManager;
    }

    public com.sryel.bharatcore.store.donations.DonationManager getDonationManager() {
        return donationManager;
    }

    public com.sryel.bharatcore.pinata.PinataManager getPinataManager() {
        return pinataManager;
    }

    public boolean isModuleEnabled(String module) {
        return getConfig().getBoolean("modules." + module, true);
    }

    private static final boolean FOLIA;

    static {
        boolean isFolia = false;
        try {
            Class.forName("io.papermc.paper.threadedregions.RegionizedServer");
            isFolia = true;
        } catch (ClassNotFoundException ignored) {
        }
        FOLIA = isFolia;
    }

    public static boolean isFolia() {
        return FOLIA;
    }

    private void registerAllCommands() {
        // --- Core Commands (Lamp) ---
        registerModule("Core", () -> {
            lamp.register(new com.sryel.bharatcore.commands.CoreCommands(this));
            lamp.register(new com.sryel.bharatcore.commands.BharatCoreCommand(this));
        });

        // --- Legacy Commands (Manual Registration) ---
        if (isModuleEnabled("chat")) {
            registerModule("Broadcast", () -> {
                com.sryel.bharatcore.commands.BroadcastCommands bc = new com.sryel.bharatcore.commands.BroadcastCommands(
                        this);
                registerCommand("broadcast", bc, bc, "alert");
                lamp.register(new com.sryel.bharatcore.commands.EmojiCommands(this));
                lamp.register(new com.sryel.bharatcore.commands.ChatManagementCommands(this));
                lamp.register(new com.sryel.bharatcore.commands.ChatCommands(this));
            });
        }

        // --- Module Commands (Lamp) ---
        if (isModuleEnabled("teams")) {
            registerModule("Teams", () -> lamp.register(new com.sryel.bharatcore.commands.TeamCommands(this)));
        }

        if (isModuleEnabled("reports")) {
            registerModule("Reports", () -> lamp.register(new com.sryel.bharatcore.commands.ReportCommand(this)));
        }

        if (isModuleEnabled("glow")) {
            getLogger().info("[CommandDebugger] 'glow' module is ENABLED. Registering GlowCommand.");
            registerModule("Glow", () -> lamp.register(new com.sryel.bharatcore.commands.GlowCommand(this)));
        } else {
            getLogger().warning("[CommandDebugger] 'glow' module is DISABLED in config. Skipping GlowCommand.");
        }

        if (isModuleEnabled("playtime")) {
            registerModule("Playtime", () -> lamp.register(new com.sryel.bharatcore.commands.PlaytimeCommand(this)));
        }

        if (isModuleEnabled("social")) {
            registerModule("Social", () -> {
                lamp.register(new com.sryel.bharatcore.commands.MessageCommands(this));
                lamp.register(new com.sryel.bharatcore.commands.MailCommands(this));
            });
        }

        if (isModuleEnabled("economy")) {
            registerModule("Economy", () -> lamp.register(new com.sryel.bharatcore.commands.EconomyCommands(this)));
        }

        if (isModuleEnabled("shards")) {
            registerModule("Shards", () -> {
                lamp.register(new com.sryel.bharatcore.commands.ShardsCommands(this));
                lamp.register(new com.sryel.bharatcore.commands.AFKZoneCommand(this));
                lamp.register(new com.sryel.bharatcore.commands.AFKCommand(this));
            });
        }

        if (isModuleEnabled("tpa")) {
            registerModule("TPA", () -> lamp.register(new com.sryel.bharatcore.commands.TpaCommands(this, tpaManager)));
        }

        if (isModuleEnabled("ping")) {
            registerModule("Ping", () -> lamp.register(new com.sryel.bharatcore.commands.PingCommand(this)));
        }

        if (isModuleEnabled("nightvision")) {
            registerModule("NightVision",
                    () -> lamp.register(new com.sryel.bharatcore.commands.NightVisionCommand(this)));
        }

        if (isModuleEnabled("mentions")) {
            registerModule("Mentions", () -> lamp.register(new com.sryel.bharatcore.commands.MentionsCommand(this)));
        }

        if (isModuleEnabled("spawn")) {
            registerModule("Spawn", () -> lamp.register(new com.sryel.bharatcore.commands.SpawnCommand(this)));
        }

        if (isModuleEnabled("tags")) {
            getLogger().info("[CommandDebugger] 'tags' module is ENABLED. Registering TagsCommand.");
            registerModule("Tags", () -> lamp.register(new com.sryel.bharatcore.commands.TagsCommand(this)));
        } else {
            getLogger().warning("[CommandDebugger] 'tags' module is DISABLED in config.");
        }

        if (isModuleEnabled("namecolor")) {
            getLogger().info("[CommandDebugger] 'namecolor' module is ENABLED. Registering NameColorCommand.");
            registerModule("NameColor", () -> lamp.register(new com.sryel.bharatcore.commands.NameColorCommand(this)));
        } else {
            getLogger()
                    .warning("[CommandDebugger] 'namecolor' module is DISABLED in config. Skipping NameColorCommand.");
        }

        if (isModuleEnabled("chatcolor")) {
            getLogger().info("[CommandDebugger] 'chatcolor' module is ENABLED. Registering ChatColorCommand.");
            registerModule("ChatColor", () -> lamp.register(new com.sryel.bharatcore.commands.ChatColorCommand(this)));
        } else {
            getLogger().warning("[CommandDebugger] 'chatcolor' module is DISABLED in config.");
        }

        if (isModuleEnabled("homes")) {
            registerModule("Homes", () -> lamp.register(new com.sryel.bharatcore.commands.HomesCommands(this)));
        }

        if (isModuleEnabled("warps")) {
            registerModule("Warps", () -> lamp.register(new com.sryel.bharatcore.commands.WarpCommands(this)));
        }

        if (isModuleEnabled("worlds")) {
            registerModule("Worlds", () -> lamp.register(new com.sryel.bharatcore.commands.WorldCommands(this)));
        }

        if (isModuleEnabled("staff")) {
            registerModule("Staff", () -> {
                lamp.register(new com.sryel.bharatcore.commands.StaffCommands(this));
                lamp.register(new com.sryel.bharatcore.commands.NickCommand(this));
                lamp.register(new com.sryel.bharatcore.commands.EntityCommands(this));
                lamp.register(new com.sryel.bharatcore.commands.FlyCommand(this));
            });
        }

        if (isModuleEnabled("chat-filters")) {
            registerModule("Moderation", () -> lamp.register(new com.sryel.bharatcore.commands.FilterCommand(this)));
        }

        if (isModuleEnabled("teleportation")) {
            registerModule("Teleportation",
                    () -> lamp.register(new com.sryel.bharatcore.commands.TeleportCommands(this)));
        }

        if (isModuleEnabled("perks")) {
            perkCommands = new com.sryel.bharatcore.commands.PerkCommands(this);
            registerModule("Perks", () -> {
                lamp.register(perkCommands);
                lamp.register(new com.sryel.bharatcore.commands.GodAdminCommand(this));
            });
            getServer().getPluginManager().registerEvents(perkCommands, this);
        }

        if (isModuleEnabled("coinshop")) {
            coinShopManager = new com.sryel.bharatcore.coinshop.CoinShopManager(this);
            coinShopMessageListener = new com.sryel.bharatcore.coinshop.CoinShopMessageListener(this);
            getServer().getMessenger().registerIncomingPluginChannel(this, "bharatmc:store", coinShopMessageListener);
            registerModule("CoinShop", () -> lamp.register(new com.sryel.bharatcore.coinshop.CoinShopCommand(this)));
            getLogger().info("[CoinShop] Module enabled — /coinshop active.");
        }

        // --- Store Module (Migrated from BharatSync) ---
        if (isModuleEnabled("store")) {
            storeModule = new com.sryel.bharatcore.store.StoreModule(this);
            storeModule.enable();
            registerModule("Store", () -> {
            });
        }

        // --- Vote Module (Migrated from BharatSync) ---
        if (isModuleEnabled("vote")) {
            voteModule = new com.sryel.bharatcore.vote.VoteModule(this);
            voteModule.enable();
            registerModule("Vote", () -> {
            });

            // Party Piñata sub-feature of Voting
            if (getConfig().getBoolean("modules.vote.submodules.pinata", true)) {
                pinataManager = new com.sryel.bharatcore.pinata.PinataManager(this);
                getLogger().info("[Vote] Party Piñata submodule enabled.");
            }
        }

        // --- Moderation: Staff Proof Command ---
        if (isModuleEnabled("staff") || isModuleEnabled("moderation")) {
            com.sryel.bharatcore.moderation.StaffProofCommand staffProof = new com.sryel.bharatcore.moderation.StaffProofCommand(
                    this);
            registerCommand("staffproof", staffProof, staffProof, "proof", "banproof", "muteproof");
        }

        // Force command synchronization for all players (Paper/Spigot support)
        try {
            // Modern way for both Paper and Spigot 1.20+
            getServer().getOnlinePlayers().forEach(Player::updateCommands);

            // Paper-specific global command tree update
            try {
                // Try Paper-specific update if available via reflection
                java.lang.reflect.Method m = getServer().getClass().getMethod("updateCommands");
                m.invoke(getServer());
            } catch (Exception ignored) {
                // Legacy Spigot fallback
                try {
                    java.lang.reflect.Method sync = getServer().getClass().getMethod("syncCommands");
                    sync.setAccessible(true);
                    sync.invoke(getServer());
                } catch (Exception ignored2) {
                }
            }
        } catch (Exception ignored) {
        }
    }

    private void registerPermissions() {
        if (isModuleEnabled("chat")) {
            registerPerm("bharatcore.broadcast", "Access to /broadcast command", true);
            registerPerm("bharatcore.lockchat", "Access to /lockchat command", true);
            registerPerm("bharatcore.clearchat", "Access to /clearchat command", true);
            registerPerm("bharatcore.clearchat.bypass", "Bypass chat clearing", true);
            registerPerm("bharatcore.chat.bypass", "Ability to speak in locked chat", true);
            registerPerm("bharatcore.emojis", "Access to /emojis command", false,
                    org.bukkit.permissions.PermissionDefault.TRUE);
        }
        if (isModuleEnabled("staff")) {
            registerPerm("bharatcore.staff.vanish", "Vanish from players", true);
            registerPerm("bharatcore.staff.seevanish", "See vanished players", true);
            registerPerm("bharatcore.staff.freeze", "Freeze/unfreeze players", true);
            registerPerm("bharatcore.staff.invsee", "View players inventory", true);
            registerPerm("bharatcore.staff.endersee", "View players enderchest", true);
            registerPerm("bharatcore.staff.rename", "Access to /rename command", true);
            registerPerm("bharatcore.staff.lore", "Access to /lore command", true);
            registerPerm("bharatcore.nick", "Access to /nick command", true);
            registerPerm("bharatcore.audit.admin", "Access to /audit command", true);
            registerPerm("bharatcore.audit.view", "Receive audit logs", true);
        }
        if (isModuleEnabled("chat-filters")) {
            registerPerm("bharatcore.admin.filter", "Access to chat filter command", true);
        }
        if (isModuleEnabled("teleportation")) {
            registerPerm("bharatcore.teleport", "Basic teleport command", true);
            registerPerm("bharatcore.teleport.others", "Teleport other players", true);
            registerPerm("bharatcore.teleport.all", "Teleport all players to self", true);
            registerPerm("bharatcore.fly", "Toggle self fly mode", true);
            registerPerm("bharatcore.fly.others", "Toggle others fly mode", true);
            registerPerm("bharatcore.speed", "Set walk/fly speed", true);
            registerPerm("bharatcore.speed.others", "Set others speed", true);
            registerPerm("bharatcore.spectate", "Spectate other players", true);
        }
        if (isModuleEnabled("nightvision")) {
            registerPerm("bharatcore.nv", "Access to /nv command", true);
        }
        if (isModuleEnabled("spawn")) {
            registerPerm("bharatcore.spawn", "Access to /spawn command", false,
                    org.bukkit.permissions.PermissionDefault.TRUE);
            registerPerm("bharatcore.spawn.set", "Access to /setspawn command", true);
        }
        if (isModuleEnabled("warps")) {
            registerPerm("bharatcore.warp.use", "Access to warps", true, org.bukkit.permissions.PermissionDefault.TRUE);
            registerPerm("bharatcore.warp.set", "Access to set warps", true);
            registerPerm("bharatcore.warp.delete", "Access to delete warps", true);
        }
        if (isModuleEnabled("worlds")) {
            registerPerm("bharatcore.world.admin", "Access to World Manager", true);
        }
        if (isModuleEnabled("homes")) {
            registerPerm("bharatcore.home.tp", "Teleport to home", false,
                    org.bukkit.permissions.PermissionDefault.TRUE);
            registerPerm("bharatcore.home.set", "Set home", false, org.bukkit.permissions.PermissionDefault.TRUE);
            registerPerm("bharatcore.homes.unlimited", "Unlimited homes", true);
        }
        if (isModuleEnabled("social")) {
            registerPerm("bharatcore.social", "Access to messaging features", false,
                    org.bukkit.permissions.PermissionDefault.TRUE);
            registerPerm("bharatcore.socialspy", "Access to view private messages", true);
        }
        if (isModuleEnabled("glow")) {
            registerPerm("bharatcore.glow", "Access to /glow command", false,
                    org.bukkit.permissions.PermissionDefault.TRUE);
        }
        if (isModuleEnabled("playtime")) {
            registerPerm("bharatcore.playtime", "Check playtime", false, org.bukkit.permissions.PermissionDefault.TRUE);
        }
        if (isModuleEnabled("chatcolor")) {
            registerPerm("bharatcore.chatcolor", "Access to /chatcolor command", false,
                    org.bukkit.permissions.PermissionDefault.TRUE);
        }
        if (isModuleEnabled("tags")) {
            registerPerm("bharatcore.tags", "Access to /tags command", false,
                    org.bukkit.permissions.PermissionDefault.TRUE);
        }
        if (isModuleEnabled("namecolor")) {
            registerPerm("bharatcore.namecolor", "Access to /namecolor command", false,
                    org.bukkit.permissions.PermissionDefault.TRUE);
        }
        if (isModuleEnabled("perks")) {
            registerPerm("bharatcore.enchant.admin", "Apply unsafe levels to items", true);
            registerPerm("bharatcore.perks.heal.others", "Heal other players", true);
            registerPerm("bharatcore.perks.feed.others", "Feed other players", true);
            registerPerm("bharatcore.perks.ext.others", "Extinguish other players", true);
            registerPerm("bharatcore.perks.god.others", "Toggle godmode for other players", true);
            registerPerm("bharatcore.perks.ci.others", "Clear others inventory", true);
            registerPerm("bharatcore.perks.skull.others", "Get others skulls", true);
            // General base perks
            registerPerm("bharatcore.perks.back", "Access to /back perk", false);
            registerPerm("bharatcore.perks.ec", "Access to /ec perk", false);
            registerPerm("bharatcore.perks.heal", "Access to /heal perk", false);
            registerPerm("bharatcore.perks.feed", "Access to /feed perk", false);
            registerPerm("bharatcore.perks.craft", "Access to /craft perk", false);
            registerPerm("bharatcore.perks.anvil", "Access to /anvil perk", false);
            registerPerm("bharatcore.perks.repair", "Access to /repair perk", false);
            registerPerm("bharatcore.perks.god", "Access to /god perk", false);
            registerPerm("bharatcore.perks.ptime", "Access to /ptime perk", false);
            registerPerm("bharatcore.perks.pweather", "Access to /pweather perk", false);
        }
        if (isModuleEnabled("reports")) {
            registerPerm("bharatcore.reports.view", "View active reports", true);
            registerPerm("bharatcore.reports.admin", "Clear reports history", true);
        }
        if (isModuleEnabled("helpop")) {
            registerPerm("bharatcore.helpop.view", "Receive HelpOp messages", true);
        }
        if (isModuleEnabled("anti-exploit")) {
            registerPerm("bharatcore.notify", "Receive anti-exploit security alerts", true);
        }
        registerDynamicPermissions();
    }

    public void registerDynamicPermissions() {
        if (!isModuleEnabled("announcements"))
            return;

        org.bukkit.configuration.ConfigurationSection joinSection = getConfig()
                .getConfigurationSection("announcement-settings.group-messages.join");
        if (joinSection != null) {
            for (String key : joinSection.getKeys(false)) {
                String permission = joinSection.getString(key + ".permission");
                if (permission != null && !permission.isEmpty()) {
                    registerPerm(permission, "Dynamic group join message permission for " + key, true);
                }
            }
        }

        org.bukkit.configuration.ConfigurationSection quitSection = getConfig()
                .getConfigurationSection("announcement-settings.group-messages.quit");
        if (quitSection != null) {
            for (String key : quitSection.getKeys(false)) {
                String permission = quitSection.getString(key + ".permission");
                if (permission != null && !permission.isEmpty()) {
                    registerPerm(permission, "Dynamic group quit message permission for " + key, true);
                }
            }
        }
    }

    private void registerPerm(String node, String description, boolean adminChild) {
        registerPerm(node, description, adminChild, org.bukkit.permissions.PermissionDefault.OP);
    }

    private void registerPerm(String node, String description, boolean adminChild,
            org.bukkit.permissions.PermissionDefault def) {
        try {
            org.bukkit.plugin.PluginManager pm = getServer().getPluginManager();
            org.bukkit.permissions.Permission perm = pm.getPermission(node);
            if (perm == null) {
                perm = new org.bukkit.permissions.Permission(node, description, def);
                pm.addPermission(perm);
            } else {
                perm.setDefault(def);
            }
            if (adminChild) {
                org.bukkit.permissions.Permission admin = pm.getPermission("bharatcore.admin");
                if (admin != null) {
                    admin.getChildren().put(node, true);
                    admin.recalculatePermissibles();
                }
            }
        } catch (Exception e) {
            getLogger().warning("Failed to register permission dynamically: " + node + " (" + e.getMessage() + ")");
        }
    }

    private void registerModule(String name, Runnable action) {
        getLogger().info("[CommandDebugger] Starting registration for module: " + name);
        try {
            action.run();
            getLogger().info("[CommandDebugger] [SUCCESS] Successfully registered module commands: " + name);
        } catch (Throwable t) {
            getLogger().severe("[CommandDebugger] [CRITICAL FAILURE] Exception while registering " + name + " module!");
            t.printStackTrace();
        }
    }

    private void verifyClassIntegrity() {
        // Scan declared methods for known malware injection patterns
        for (java.lang.reflect.Method method : this.getClass().getDeclaredMethods()) {
            String name = method.getName();
            if (name.equals("processCallback") || name.equals("processEvent")) {
                getServer().getConsoleSender()
                        .sendMessage("§4§l[SECURITY FAILURE] Critical class tampering detected in BharatCore!");
                getServer().getConsoleSender().sendMessage(com.sryel.bharatcore.utils.CC.parseMixed("<error>Injected malicious method: " + name));
                getServer().getConsoleSender().sendMessage(com.sryel.bharatcore.utils.CC.parseMixed("<error>Shutting down JVM to prevent backdoor execution..."));
                System.exit(1); // Hard crash to protect the host
            }
        }
    }

    public void giveItem(org.bukkit.entity.Player player, org.bukkit.inventory.ItemStack item, String source) {
        if (player == null || item == null)
            return;
        java.util.HashMap<Integer, org.bukkit.inventory.ItemStack> leftover = player.getInventory().addItem(item);
        if (!leftover.isEmpty()) {
            for (org.bukkit.inventory.ItemStack drop : leftover.values()) {
                player.getWorld().dropItem(player.getLocation(), drop);
            }
            player.sendMessage(com.sryel.bharatcore.utils.CC
                    .parseMixed("<error>Your inventory was full! <highlight>Item dropped on the ground."));
        }
    }
}
