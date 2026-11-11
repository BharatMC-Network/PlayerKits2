package com.sryel.bharatcore.bounty;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.bounty.command.BountyCommand;
import com.sryel.bharatcore.bounty.config.ConfigManager;
import com.sryel.bharatcore.bounty.contract.ContractService;
import com.sryel.bharatcore.bounty.database.DatabaseManager;
import com.sryel.bharatcore.bounty.gui.GuiManager;
import com.sryel.bharatcore.bounty.listener.CombatListener;
import com.sryel.bharatcore.bounty.listener.GuiListener;
import com.sryel.bharatcore.bounty.listener.PlayerListener;
import com.sryel.bharatcore.bounty.placeholder.BountyExpansion;
import com.sryel.bharatcore.bounty.service.BountyService;
import com.sryel.bharatcore.bounty.service.TrackingService;
import com.sryel.bharatcore.manager.EconomyManager;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.logging.Level;

public class BmcBountyPlugin extends JavaPlugin {
    private ConfigManager configs;
    private DatabaseManager database;
    private EconomyManager economy;
    private BountyService bountyService;
    private TrackingService trackingService;
    private ContractService contractService;
    private GuiManager guiManager;
    private ExecutorService databaseExecutor;

    @Override
    public void onEnable() {
        // Verify BharatCore is loaded
        BharatCore core = BharatCore.getInstance();
        if (core == null) {
            getLogger().severe("BharatCore is not loaded! BMC-Bounty requires BharatCore. Disabling.");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        databaseExecutor = Executors.newFixedThreadPool(2, runnable -> {
            Thread thread = new Thread(runnable, "BMC-Bounty-Database");
            thread.setDaemon(true);
            return thread;
        });

        configs = new ConfigManager(this);
        configs.load();

        database = new DatabaseManager(this);
        database.connect();

        // Use BharatCore's native EconomyManager - no Vault needed
        economy = core.getEconomyManager();
        if (economy == null) {
            getLogger().severe("BharatCore EconomyManager is null! Is the economy module enabled? Disabling BMC-Bounty.");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }
        getLogger().info("Hooked into BharatCore EconomyManager successfully.");

        bountyService = new BountyService(this, database, economy, configs);
        trackingService = new TrackingService(this);
        contractService = new ContractService(this);
        guiManager = new GuiManager(this, bountyService);

        registerCommands();
        registerListeners();
        registerPlaceholderApi();
        trackingService.start();
        contractService.start();
        bountyService.startSelfBountyTask();
        getLogger().info("BMC-Bounty enabled.");
    }

    @Override
    public void onDisable() {
        if (bountyService != null) {
            bountyService.stopSelfBountyTask();
        }
        if (contractService != null) {
            contractService.stop();
        }
        if (trackingService != null) {
            trackingService.stop();
        }
        if (database != null) {
            database.close();
        }
        if (databaseExecutor != null) {
            databaseExecutor.shutdownNow();
        }
        getLogger().info("BMC-Bounty disabled.");
    }

    public void reloadAll() {
        configs.load();
        trackingService.start();
        contractService.start();
        bountyService.startSelfBountyTask();
    }

    private void registerCommands() {
        PluginCommand command = getCommand("bounty");
        if (command == null) {
            getLogger().severe("Command /bounty is missing from plugin.yml.");
            return;
        }
        BountyCommand bountyCommand = new BountyCommand(this, bountyService, guiManager);
        command.setExecutor(bountyCommand);
        command.setTabCompleter(bountyCommand);
    }

    private void registerListeners() {
        getServer().getPluginManager().registerEvents(new CombatListener(this), this);
        getServer().getPluginManager().registerEvents(new GuiListener(guiManager), this);
        getServer().getPluginManager().registerEvents(new PlayerListener(this), this);
    }

    private void registerPlaceholderApi() {
        if (getServer().getPluginManager().getPlugin("PlaceholderAPI") == null) {
            return;
        }
        try {
            new BountyExpansion(this).register();
            getLogger().info("Registered PlaceholderAPI expansion.");
        } catch (Exception exception) {
            getLogger().log(Level.WARNING, "Could not register PlaceholderAPI expansion", exception);
        }
    }

    public ConfigManager configs() {
        return configs;
    }

    public DatabaseManager database() {
        return database;
    }

    public ExecutorService databaseExecutor() {
        return databaseExecutor;
    }

    public BountyService bountyService() {
        return bountyService;
    }

    public TrackingService trackingService() {
        return trackingService;
    }

    public EconomyManager economy() {
        return economy;
    }
}
