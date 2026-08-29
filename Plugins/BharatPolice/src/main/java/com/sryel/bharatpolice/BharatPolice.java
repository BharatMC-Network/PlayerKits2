package com.sryel.bharatpolice;

import com.sryel.bharatcore.lib.lamp.Lamp;
import com.sryel.bharatcore.lib.lamp.bukkit.BukkitLamp;
import com.sryel.bharatcore.lib.lamp.bukkit.actor.BukkitCommandActor;
import com.sryel.bharatpolice.commands.BlackMarketCommand;
import com.sryel.bharatpolice.commands.FirCommand;
import com.sryel.bharatpolice.commands.PoliceCommand;
import com.sryel.bharatpolice.commands.WarrantCommand;
import com.sryel.bharatpolice.manager.BlackMarketManager;
import com.sryel.bharatpolice.manager.ConfigManager;
import com.sryel.bharatpolice.manager.FirManager;
import com.sryel.bharatpolice.manager.PoliceManager;
import com.sryel.bharatpolice.manager.WarrantManager;
import org.bukkit.plugin.java.JavaPlugin;

public class BharatPolice extends JavaPlugin {

    private static BharatPolice instance;
    private ConfigManager configManager;
    private PoliceManager policeManager;
    private FirManager firManager;
    private WarrantManager warrantManager;
    private BlackMarketManager blackMarketManager;
    private Lamp<BukkitCommandActor> lamp;

    @Override
    public void onEnable() {
        instance = this;

        // Ensure BharatCore is present
        if (getServer().getPluginManager().getPlugin("BharatCore") == null) {
            getLogger().severe("BharatCore is missing! Disabling BharatPolice.");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        // Initialize Managers
        this.configManager = new ConfigManager(this);
        this.policeManager = new PoliceManager(this);
        this.firManager = new FirManager(this);
        this.warrantManager = new WarrantManager(this);
        this.blackMarketManager = new BlackMarketManager(this);

        // Register Commands
        lamp = BukkitLamp.builder(this).build();
        lamp.register(new PoliceCommand(this, policeManager));
        lamp.register(new FirCommand(this, firManager));
        lamp.register(new WarrantCommand(this, warrantManager));
        lamp.register(new BlackMarketCommand(this, policeManager, configManager, blackMarketManager));

        getLogger().info("BharatPolice enabled! Roleplay module active.");
    }

    @Override
    public void onDisable() {
        getLogger().info("BharatPolice disabled.");
    }

    public static BharatPolice getInstance() {
        return instance;
    }

    public ConfigManager getConfigManager() {
        return configManager;
    }

    public PoliceManager getPoliceManager() {
        return policeManager;
    }

    public FirManager getFirManager() {
        return firManager;
    }

    public WarrantManager getWarrantManager() {
        return warrantManager;
    }

    public BlackMarketManager getBlackMarketManager() {
        return blackMarketManager;
    }
}
