package net.bharatmc.ayush.bharatrtp;

import net.bharatmc.ayush.bharatrtp.commands.RtpCommand;
import net.bharatmc.ayush.bharatrtp.commands.ZoneCommand;
import net.bharatmc.ayush.bharatrtp.commands.QueueCommand;
import net.bharatmc.ayush.bharatrtp.commands.WildCommand;
import net.bharatmc.ayush.bharatrtp.gui.RtpGui;
import net.bharatmc.ayush.bharatrtp.listeners.GuiListener;
import net.bharatmc.ayush.bharatrtp.listeners.PlayerListener;
import net.bharatmc.ayush.bharatrtp.listeners.WandListener;
import net.bharatmc.ayush.bharatrtp.managers.CacheManager;
import net.bharatmc.ayush.bharatrtp.managers.ConfigManager;
import net.bharatmc.ayush.bharatrtp.managers.CooldownManager;
import net.bharatmc.ayush.bharatrtp.managers.MatchmakingManager;
import net.bharatmc.ayush.bharatrtp.managers.VisualManager;
import net.bharatmc.ayush.bharatrtp.managers.WandManager;
import net.bharatmc.ayush.bharatrtp.managers.ZoneManager;
import net.bharatmc.ayush.bharatrtp.managers.ZonePortalManager;
import net.bharatmc.ayush.bharatrtp.managers.MovementTracker;
import net.bharatmc.ayush.bharatrtp.utils.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class BharatRTP extends JavaPlugin {
    private ConfigManager configManager;
    private VisualManager visualManager;
    private ZoneManager zoneManager;
    private MessageUtil messageUtil;
    private CacheManager cacheManager;
    private MatchmakingManager matchmakingManager;
    private CooldownManager cooldownManager;
    private ZonePortalManager zonePortalManager;
    private RtpGui guiManager;
    private WandManager wandManager;
    private MovementTracker movementTracker;
    private net.bharatmc.ayush.bharatrtp.managers.TeleportManager teleportManager;

    @Override
    public void onEnable() {
        // Initialize managers
        this.configManager = new ConfigManager(this);
        this.visualManager = new VisualManager(this);
        this.zoneManager = new ZoneManager(this);
        this.messageUtil = new MessageUtil(this);
        this.cacheManager = new CacheManager(this);
        this.matchmakingManager = new MatchmakingManager(this);
        this.cooldownManager = new CooldownManager(this);
        this.zonePortalManager = new ZonePortalManager(this);
        this.guiManager = new RtpGui(this);
        this.wandManager = new WandManager();
        this.movementTracker = new MovementTracker();
        this.teleportManager = new net.bharatmc.ayush.bharatrtp.managers.TeleportManager(this);
        
        this.visualManager.startParticles();

        // Register Commands
        if (getCommand("brtp") != null) {
            RtpCommand rtpCommand = new RtpCommand(this);
            getCommand("brtp").setExecutor(rtpCommand);
            getCommand("brtp").setTabCompleter(rtpCommand);
        }
        if (getCommand("rtpzone") != null) {
            ZoneCommand zoneCommand = new ZoneCommand(this);
            getCommand("rtpzone").setExecutor(zoneCommand);
            getCommand("rtpzone").setTabCompleter(zoneCommand);
        }
        if (getCommand("rtpqueue") != null) {
            net.bharatmc.ayush.bharatrtp.commands.QueueCommand queueCommand = new net.bharatmc.ayush.bharatrtp.commands.QueueCommand(this);
            getCommand("rtpqueue").setExecutor(queueCommand);
            getCommand("rtpqueue").setTabCompleter(queueCommand);
        }
        if (getCommand("wild") != null) {
            WildCommand wildCommand = new WildCommand(this);
            getCommand("wild").setExecutor(wildCommand);
            getCommand("wild").setTabCompleter(wildCommand);
        }

        // Register Listeners
        getServer().getPluginManager().registerEvents(new GuiListener(this), this);
        getServer().getPluginManager().registerEvents(new PlayerListener(this), this);
        getServer().getPluginManager().registerEvents(new WandListener(this), this);

        // Register PlaceholderAPI Expansion if enabled
        if (getServer().getPluginManager().isPluginEnabled("PlaceholderAPI")) {
            new net.bharatmc.ayush.bharatrtp.utils.BharatRTPExtension(this).register();
            getLogger().info("Successfully registered PlaceholderAPI expansion!");
        }

        printWatermark();
    }

    @Override
    public void onDisable() {
        if (this.visualManager != null) {
            this.visualManager.clearAll();
        }
        if (teleportManager != null) {
            teleportManager.onDisable();
        }
        getLogger().info("BharatRTP has been disabled!");
    }

    private void printWatermark() {
        String[] ascii = {
            "§b██████╗ ██╗  ██╗█████╗ ██████╗  █████╗ ████████╗",
            "§b██╔══██╗██║  ██║██╔══██╗██╔══██╗██╔══██╗╚══██╔══╝",
            "§b██████╔╝███████║███████║██████╔╝███████║   ██║   ",
            "§b██╔══██╗██╔══██║██╔══██║██╔══██╗██╔══██║   ██║   ",
            "§b██████╔╝██║  ██║██║  ██║██║  ██║██║  ██║   ██║   ",
            "§b╚═════╝ ╚═╝  ╚═╝╚═╝  ╚═╝╚═╝  ╚═╝╚═╝  ╚═╝   ╚═╝   ",
            "§b██████╗ ████████╗██████╗ ",
            "§b██╔══██╗╚══██╔══╝██╔══██╗",
            "§b██████╔╝   ██║   ██████╔╝",
            "§b██╔══██╗   ██║   ██╔═══╝ ",
            "§b██║  ██║   ██║   ██║     ",
            "§b╚═╝  ╚═╝   ╚═╝   ╚═╝     ",
            "§f          Author: §aAYUSH   §fVersion: §e" + getDescription().getVersion()
        };

        for (String line : ascii) {
            Bukkit.getConsoleSender().sendMessage(line);
        }
    }

    public ConfigManager getConfigManager() { return configManager; }
    public VisualManager getVisualManager() { return visualManager; }
    public ZoneManager getZoneManager() { return zoneManager; }
    public MessageUtil getMessageUtil() { return messageUtil; }
    public CacheManager getCacheManager() { return cacheManager; }
    public MatchmakingManager getMatchmakingManager() { return matchmakingManager; }
    public ZonePortalManager getZonePortalManager() { return zonePortalManager; }
    public RtpGui getGuiManager() { return guiManager; }
    public CooldownManager getCooldownManager() { return cooldownManager; }
    public WandManager getWandManager() { return wandManager; }
    public MovementTracker getMovementTracker() { return movementTracker; }
    public net.bharatmc.ayush.bharatrtp.managers.TeleportManager getTeleportManager() { return teleportManager; }
}
