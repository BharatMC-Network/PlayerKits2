package net.bharatmc.pvp;

import org.bukkit.plugin.java.JavaPlugin;
import net.bharatmc.pvp.cosmetics.CosmeticManager;
import net.bharatmc.pvp.database.DatabaseManager;
import net.bharatmc.pvp.redis.RedisManager;
import net.bharatmc.pvp.ranking.RankingManager;
import net.bharatmc.pvp.arena.MapManager;
import net.bharatmc.pvp.kits.KitManager;
import org.bukkit.Bukkit;

public class BharatPVP extends JavaPlugin {

    private CosmeticManager cosmeticManager;
    private static BharatPVP instance;
    private net.bharatmc.pvp.kits.KitEditorManager kitEditorManager;
    private DatabaseManager databaseManager;
    private RedisManager redisManager;
    private RankingManager rankingManager;
    private net.bharatmc.pvp.matchmaking.QueueManager queueManager;
    private net.bharatmc.pvp.network.ProxyManager proxyManager;
    private net.bharatmc.pvp.arena.CombatManager combatManager;
    private KitManager kitManager;
    private MapManager mapManager;
    private net.bharatmc.pvp.party.PartyManager partyManager;
    private net.bharatmc.pvp.spectate.SpectateManager spectateManager;
    private net.bharatmc.pvp.ffa.FFAManager ffaManager;
    private net.bharatmc.pvp.ui.LobbyHotbarManager lobbyHotbarManager;
    private net.bharatmc.pvp.arena.CombatTagManager combatTagManager;
    private net.bharatmc.pvp.kb.KnockbackManager knockbackManager;
    private net.bharatmc.pvp.matchmaking.RematchManager rematchManager;
    private net.bharatmc.pvp.ffa.BountyManager bountyManager;
    private net.bharatmc.pvp.matchmaking.DuelRequestManager duelRequestManager;
    private net.bharatmc.pvp.integration.LuckPermsHook luckPermsHook;
    private net.bharatmc.pvp.ui.LeaderboardManager leaderboardManager;

    private String serverType;
    private String serverId;

    @Override
    public void onEnable() {
        instance = this;
        this.saveDefaultConfig();
        
        // Force IP resolution BEFORE anything else
        getLogger().info("[!] Resolving Network Identity...");
        getResolvedIp();

        // 1. Check System Properties (-Dserver.type=ARENA -Dserver.id=arena-1)
        // 2. Fallback to config.yml
        String typeFlag = System.getProperty("server.type");
        String idFlag = System.getProperty("server.id");

        this.serverType = (typeFlag != null ? typeFlag : getConfig().getString("server.type", "ARENA")).toUpperCase();
        this.serverId = (idFlag != null ? idFlag : getConfig().getString("server.id", "pvp-" + serverType.toLowerCase() + "-" + (System.currentTimeMillis() % 10000)));




        
        getLogger().info("Cloud-Native mode: " + serverId + " (" + serverType + ")");

        // Initialize CORE dependencies first
        this.databaseManager = new DatabaseManager(this);
        this.databaseManager.connect();
        this.databaseManager.createTables();

        this.redisManager = new RedisManager(this);
        this.redisManager.connect();

        // Initialize dependent managers
        this.cosmeticManager = new CosmeticManager(this);
        this.kitEditorManager = new net.bharatmc.pvp.kits.KitEditorManager(this);


        this.rankingManager = new RankingManager(this.databaseManager);
        this.proxyManager = new net.bharatmc.pvp.network.ProxyManager(this);
        this.combatManager = new net.bharatmc.pvp.arena.CombatManager(this);
        this.kitManager = new KitManager(this);
        this.mapManager = new MapManager(this);
        this.partyManager = new net.bharatmc.pvp.party.PartyManager(this);
        this.spectateManager = new net.bharatmc.pvp.spectate.SpectateManager(this);
        this.ffaManager = new net.bharatmc.pvp.ffa.FFAManager(this);
        this.lobbyHotbarManager = new net.bharatmc.pvp.ui.LobbyHotbarManager(this);
        this.combatTagManager = new net.bharatmc.pvp.arena.CombatTagManager(this);
        this.knockbackManager = new net.bharatmc.pvp.kb.KnockbackManager(this);
        this.rematchManager = new net.bharatmc.pvp.matchmaking.RematchManager(this);
        this.bountyManager = new net.bharatmc.pvp.ffa.BountyManager(this);
        this.duelRequestManager = new net.bharatmc.pvp.matchmaking.DuelRequestManager(this);
        this.luckPermsHook = new net.bharatmc.pvp.integration.LuckPermsHook(this);
        
        if (Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
            new net.bharatmc.pvp.integration.PlaceholderHook(this).register();
        }
        new net.bharatmc.pvp.ranking.EloDecayTask(this).schedule();
        

        if ("LOBBY".equalsIgnoreCase(this.serverType)) {
            this.queueManager = new net.bharatmc.pvp.matchmaking.QueueManager(this);
            this.leaderboardManager = new net.bharatmc.pvp.ui.LeaderboardManager(this);
        }

        new net.bharatmc.pvp.ui.ScoreboardManager(this);

        // PlaceholderAPI Expansion
        if (getServer().getPluginManager().isPluginEnabled("PlaceholderAPI")) {
            new net.bharatmc.pvp.placeholder.BharatPVPExpansion(this).register();
        }

        // Initialize Modern Command Engine (Lamp v4)
        var lamp = revxrsal.commands.bukkit.BukkitLamp.builder(this)
                .suggestionProviders(providers -> {
                    providers.addProvider(org.bukkit.entity.Player.class, context -> this.redisManager.getGlobalPlayerNames());
                    providers.addProviderForAnnotation(revxrsal.commands.annotation.Suggest.class, suggest -> context -> {

                        if (suggest.value().length == 0) return java.util.Collections.emptyList();
                        String value = suggest.value()[0];
                         if ("templates".equals(value)) return this.mapManager.getTemplates().keySet();
                         if ("modes".equals(value)) return java.util.List.of("NoDebuff", "Debuff", "Boxing", "Sumo", "Gapple", "Combo");
                         if ("kits".equals(value)) return this.kitManager.getKits();
                         if ("materials".equals(value)) {
                             return java.util.Arrays.stream(org.bukkit.Material.values())
                                     .filter(org.bukkit.Material::isItem)
                                     .map(m -> m.name().toLowerCase())
                                     .collect(java.util.stream.Collectors.toList());
                         }
                         return java.util.Collections.emptyList();
                    });
                })
                .build();




        // --- GLOBAL COMMANDS (Available everywhere) ---
        lamp.register(new net.bharatmc.pvp.commands.HelpCommand(this));
        lamp.register(new net.bharatmc.pvp.commands.AdminCommand(this));
        lamp.register(new net.bharatmc.pvp.commands.ArenaCommand(this));
        lamp.register(new net.bharatmc.pvp.commands.NetworkCommand(this));
        lamp.register(new net.bharatmc.pvp.commands.BuildCommand(this));
        lamp.register(new net.bharatmc.pvp.commands.BattleKitCommand(this));
        lamp.register(new net.bharatmc.pvp.commands.LeaveCommand(this));
        lamp.register(new net.bharatmc.pvp.commands.LobbyItemCommand(this));
        lamp.register(new net.bharatmc.pvp.commands.MiscCommand());


        // --- LOBBY-ONLY COMMANDS ---
        if ("LOBBY".equalsIgnoreCase(this.serverType)) {
            lamp.register(new net.bharatmc.pvp.commands.UnrankedCommand(this));
            lamp.register(new net.bharatmc.pvp.commands.RankedCommand(this));
            lamp.register(new net.bharatmc.pvp.commands.TiersCommand(this));
            lamp.register(new net.bharatmc.pvp.commands.KitEditorCommand());
            lamp.register(new net.bharatmc.pvp.commands.CosmeticsCommand());
            lamp.register(new net.bharatmc.pvp.commands.PartyCommand(this));
            lamp.register(new net.bharatmc.pvp.commands.FFACommand(this));
            lamp.register(new net.bharatmc.pvp.commands.SpectateCommand(this));
            lamp.register(new net.bharatmc.pvp.commands.HistoryCommand(this));
            lamp.register(new net.bharatmc.pvp.commands.StatsCommand(this));
            lamp.register(new net.bharatmc.pvp.commands.SettingsCommand());
            lamp.register(new net.bharatmc.pvp.commands.DuelCommand(this));
        }

        // --- ARENA-ONLY COMMANDS ---
        if ("ARENA".equalsIgnoreCase(this.serverType)) {
            lamp.register(new net.bharatmc.pvp.commands.RematchCommand(this));
            lamp.register(new net.bharatmc.pvp.commands.ViewInvCommand(this));
            lamp.register(new net.bharatmc.pvp.commands.KitSaveCommand(this));
        }
        getServer().getPluginManager().registerEvents(new net.bharatmc.pvp.listeners.PlayerConnectionListener(this), this);
        getServer().getPluginManager().registerEvents(new net.bharatmc.pvp.listeners.CombatListener(this, this.combatManager), this);
        getServer().getPluginManager().registerEvents(this.combatManager, this);
        getServer().getPluginManager().registerEvents(this.lobbyHotbarManager, this);
        getServer().getPluginManager().registerEvents(new net.bharatmc.pvp.listeners.ProtectionListener(this), this);
        getServer().getPluginManager().registerEvents(new net.bharatmc.pvp.listeners.PlayerInteractionListener(this), this);
        getServer().getPluginManager().registerEvents(new net.bharatmc.pvp.listeners.KitEditorListener(this), this);
        getServer().getPluginManager().registerEvents(new net.bharatmc.pvp.listeners.SettingsListener(), this);
        getServer().getPluginManager().registerEvents(new net.bharatmc.pvp.listeners.FFAListener(this), this);
        getServer().getPluginManager().registerEvents(new net.bharatmc.pvp.listeners.KnockbackListener(this), this);
        getServer().getPluginManager().registerEvents(new net.bharatmc.pvp.listeners.PearlProtectionListener(this), this);
        getServer().getPluginManager().registerEvents(new net.bharatmc.pvp.listeners.PearlCooldownListener(this), this);
        getServer().getPluginManager().registerEvents(new net.bharatmc.pvp.listeners.KillEffectListener(this), this);

        Bukkit.getPluginManager().registerEvents(new net.bharatmc.pvp.listeners.ArenaAdminListener(), this);
        Bukkit.getPluginManager().registerEvents(new net.bharatmc.pvp.lobby.LobbyListener(this), this);
        
        
        getLogger().info("BharatPVP v" + getDescription().getVersion() + " initialized.");
    }

    @Override
    public void onDisable() {
        if (this.redisManager != null) {
            this.redisManager.cleanup();
        }
        if (this.databaseManager != null) {
            this.databaseManager.disconnect();
        }
        getLogger().info("BharatPVP disabled and unregistered.");
    }

    public CosmeticManager getCosmeticManager() {
        return cosmeticManager;
    }

    public static BharatPVP getInstance() { return instance; }
    public DatabaseManager getDatabaseManager() { return databaseManager; }
    public RedisManager getRedisManager() { return redisManager; }
    public RankingManager getRankingManager() { return rankingManager; }
    public net.bharatmc.pvp.matchmaking.QueueManager getQueueManager() { return queueManager; }
    public String getServerType() { return serverType; }
    public net.bharatmc.pvp.network.ProxyManager getProxyManager() { return proxyManager; }
    public net.bharatmc.pvp.kits.KitManager getKitManager() { return kitManager; }
    public net.bharatmc.pvp.arena.MapManager getMapManager() { return mapManager; }
    public net.bharatmc.pvp.party.PartyManager getPartyManager() { return partyManager; }
    public net.bharatmc.pvp.spectate.SpectateManager getSpectateManager() { return spectateManager; }
    public net.bharatmc.pvp.kits.KitEditorManager getKitEditorManager() { return kitEditorManager; }
    public net.bharatmc.pvp.arena.CombatManager getCombatManager() { return combatManager; }
    public net.bharatmc.pvp.ffa.FFAManager getFfaManager() { return ffaManager; }
    public net.bharatmc.pvp.ui.LobbyHotbarManager getLobbyHotbarManager() { return lobbyHotbarManager; }
    public net.bharatmc.pvp.arena.CombatTagManager getCombatTagManager() { return combatTagManager; }
    public net.bharatmc.pvp.kb.KnockbackManager getKnockbackManager() { return knockbackManager; }
    public net.bharatmc.pvp.matchmaking.RematchManager getRematchManager() { return rematchManager; }
    public net.bharatmc.pvp.ffa.BountyManager getBountyManager() { return bountyManager; }
    public net.bharatmc.pvp.matchmaking.DuelRequestManager getDuelRequestManager() { return duelRequestManager; }
    public net.bharatmc.pvp.integration.LuckPermsHook getLuckPermsHook() { return luckPermsHook; }
    public String getServerId() { return serverId; }
    public net.bharatmc.pvp.ui.LeaderboardManager getLeaderboardManager() { return leaderboardManager; }

    private String cachedIp = null;

    public String getResolvedIp() {
        if (cachedIp != null) return cachedIp;
        
        // 1. Check System Property (-Dserver.ip=...)
        String flagIp = System.getProperty("server.ip");
        if (flagIp != null && !flagIp.isEmpty() && !flagIp.equals("0.0.0.0")) {
            cachedIp = flagIp;
            getLogger().info("[!] Using Public IP from Startup Flag: " + cachedIp);
            return cachedIp;
        }

        // 2. Check config.yml
        String configIp = getConfig().getString("server.ip", "0.0.0.0");
        if (configIp == null || configIp.equals("0.0.0.0") || configIp.isEmpty()) {
            String[] services = {"https://checkip.amazonaws.com", "https://ident.me", "https://api.ipify.org"};
            for (String service : services) {
                try (java.util.Scanner s = new java.util.Scanner(new java.net.URL(service).openStream(), "UTF-8").useDelimiter("\\A")) {
                    cachedIp = s.next().trim();
                    getLogger().info("[!] Identified Public IP: " + cachedIp);
                    return cachedIp;
                } catch (Exception ignored) {}
            }
            cachedIp = "127.0.0.1";
            getLogger().warning("[!] All IP detection services failed! Using 127.0.0.1");
            return cachedIp;
        }
        cachedIp = configIp;
        return cachedIp;
    }
}
