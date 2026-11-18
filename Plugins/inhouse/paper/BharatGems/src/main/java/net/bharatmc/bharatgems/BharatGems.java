package net.bharatmc.bharatgems;

import org.bukkit.Bukkit;
import org.bukkit.command.PluginCommand;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.logging.Level;

/**
 * BharatGems main plugin class for Minecraft Paper 1.21+.
 * Manages four authentic gems: Speed, Strength, Fire Resistance, and Regeneration.
 */
public final class BharatGems extends JavaPlugin {

    private static BharatGems instance;

    private GemManager gemManager;
    private GemItemFactory gemItemFactory;
    private GemEffectManager gemEffectManager;
    private GemPreviewGUI previewGUI;

    @Override
    public void onEnable() {
        instance = this;

        // Ensure default config exists
        saveDefaultConfig();

        // Initialize core subsystems
        this.gemManager = new GemManager(this);
        this.gemManager.loadConfig();

        this.gemItemFactory = new GemItemFactory(this);
        this.gemEffectManager = new GemEffectManager(this);
        this.previewGUI = new GemPreviewGUI(this);

        // Register event listeners
        getServer().getPluginManager().registerEvents(new OffHandListener(this), this);
        getServer().getPluginManager().registerEvents(new GemGuiListener(this), this);

        // Register commands & tab completers
        BharatGemsCommand adminCommand = new BharatGemsCommand(this);
        PluginCommand bgCmd = getCommand("bharatgems");
        if (bgCmd != null) {
            bgCmd.setExecutor(adminCommand);
            bgCmd.setTabCompleter(adminCommand);
        } else {
            getLogger().log(Level.SEVERE, "Failed to register /bharatgems command from plugin.yml!");
        }

        GemsCommand gemsCommand = new GemsCommand(this);
        PluginCommand gCmd = getCommand("gems");
        if (gCmd != null) {
            gCmd.setExecutor(gemsCommand);
            gCmd.setTabCompleter(gemsCommand);
        } else {
            getLogger().log(Level.SEVERE, "Failed to register /gems command from plugin.yml!");
        }

        // Start the single centralized effect scheduler
        gemEffectManager.startScheduler();

        // Apply effects to any players already online (e.g. during /reload or server startup)
        for (Player player : Bukkit.getOnlinePlayers()) {
            gemEffectManager.updatePlayer(player);
        }

        getLogger().info("==========================================");
        getLogger().info(" BharatGems v" + getDescription().getVersion() + " successfully enabled!");
        getLogger().info(" Exactly 4 gems active: Speed, Strength, Fire Resistance, Regeneration.");
        getLogger().info(" Target Server: PLAY.BHARATMC.NET");
        getLogger().info("==========================================");
    }

    @Override
    public void onDisable() {
        // Close preview GUI for any viewing players to prevent any edge-case item dropping
        for (Player player : Bukkit.getOnlinePlayers()) {
            if (player.getOpenInventory().getTopInventory().getHolder() instanceof GemPreviewGUI.GemGuiHolder) {
                player.closeInventory();
            }
        }

        // Safely remove managed effects and stop the centralized scheduler
        if (gemEffectManager != null) {
            gemEffectManager.clearAllEffects();
        }

        getLogger().info("BharatGems disabled safely.");
        instance = null;
    }

    public static BharatGems getInstance() {
        return instance;
    }

    public GemManager getGemManager() {
        return gemManager;
    }

    public GemItemFactory getGemItemFactory() {
        return gemItemFactory;
    }

    public GemEffectManager getGemEffectManager() {
        return gemEffectManager;
    }

    public GemPreviewGUI getPreviewGUI() {
        return previewGUI;
    }
}
