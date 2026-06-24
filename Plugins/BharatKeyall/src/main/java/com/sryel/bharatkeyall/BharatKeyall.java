package com.sryel.bharatkeyall;

import com.sryel.bharatkeyall.commands.KeyallCommand;
import com.sryel.bharatkeyall.hooks.PAPIExpansion;
import com.sryel.bharatkeyall.listeners.PlayerJoinListener;
import com.sryel.bharatkeyall.manager.KeyallManager;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class BharatKeyall extends JavaPlugin {

    private static BharatKeyall instance;
    private KeyallManager keyallManager;
    private boolean bharatCoreEnabled = false;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();

        if (getServer().getPluginManager().getPlugin("Bharat-core") != null) {
            bharatCoreEnabled = true;
            getLogger().info("Successfully hooked into Bharat-core!");
        } else {
            getLogger().warning("BharatCore not found! Falling back to standard color codes and ignoring AFK checks.");
        }

        this.keyallManager = new KeyallManager(this);

        if (getServer().getPluginManager().getPlugin("PlaceholderAPI") != null) {
            new PAPIExpansion(this).register();
            getLogger().info("Successfully hooked into PlaceholderAPI!");
        }

        getCommand("keyall").setExecutor(new KeyallCommand(this));
        getServer().getPluginManager().registerEvents(new PlayerJoinListener(this), this);

        getLogger().info("BharatKeyall enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("BharatKeyall disabled!");
    }

    public static BharatKeyall getInstance() {
        return instance;
    }

    public KeyallManager getKeyallManager() {
        return keyallManager;
    }

    public boolean isBharatCoreEnabled() {
        return bharatCoreEnabled;
    }
}
