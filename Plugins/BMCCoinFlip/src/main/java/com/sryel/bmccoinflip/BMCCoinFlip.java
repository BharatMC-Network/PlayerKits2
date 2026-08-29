package com.sryel.bmccoinflip;

import com.sryel.bmccoinflip.api.CoinFlipApi;
import com.sryel.bmccoinflip.command.CoinFlipCommand;
import com.sryel.bmccoinflip.config.PluginConfig;
import com.sryel.bmccoinflip.gui.GuiManager;
import com.sryel.bmccoinflip.listener.GuiListener;
import com.sryel.bmccoinflip.repository.DatabaseRepository;
import com.sryel.bmccoinflip.service.CoinFlipManager;
import org.bukkit.Bukkit;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.logging.Level;

public final class BMCCoinFlip extends JavaPlugin {
    private PluginConfig pluginConfig;
    private CoinFlipManager coinFlipManager;
    private GuiManager guiManager;
    private CoinFlipApi api;
    private DatabaseRepository databaseRepository;

    public DatabaseRepository getDatabaseRepository() {
        return databaseRepository;
    }

    @Override
    public void onEnable() {
        getLogger().info("========================================");
        getLogger().info("   Initializing BMCCoinFlip Plugin      ");
        getLogger().info("========================================");

        // Check BharatCore dependency
        if (Bukkit.getPluginManager().getPlugin("Bharatcore") == null) {
            getLogger().severe("BharatCore not found! Disabling BMCCoinFlip.");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        try {
            getLogger().info("[1/5] Loading configuration files...");
            saveDefaultConfig();
            pluginConfig = new PluginConfig(this);
            getLogger().info("[1/5] Configuration files loaded successfully.");
        } catch (Throwable t) {
            getLogger().log(Level.SEVERE, "CRITICAL ERROR: Failed to load configuration files!", t);
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        try {
            getLogger().info("[2/5] Loading plugin managers & API services...");
            databaseRepository = new DatabaseRepository(this);
            databaseRepository.createTables();
            coinFlipManager = new CoinFlipManager(this, pluginConfig, databaseRepository);
            guiManager = new GuiManager(this, pluginConfig, coinFlipManager);
            api = new CoinFlipApi(coinFlipManager);
            getLogger().info("[2/5] Managers and API services loaded successfully.");
        } catch (Throwable t) {
            getLogger().log(Level.SEVERE, "CRITICAL ERROR: Failed to load managers or services!", t);
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        try {
            getLogger().info("[3/5] Registering commands...");
            CoinFlipCommand command = new CoinFlipCommand(this, pluginConfig, coinFlipManager, guiManager);
            PluginCommand pluginCommand = getCommand("cf");
            if (pluginCommand != null) {
                pluginCommand.setExecutor(command);
                pluginCommand.setTabCompleter(command);
                getLogger().info("[3/5] Commands registered successfully.");
            } else {
                getLogger().warning("[3/5] Warning: Command '/cf' is not declared in plugin.yml! Command execution will not work.");
            }
        } catch (Throwable t) {
            getLogger().log(Level.SEVERE, "CRITICAL ERROR: Failed to register plugin commands!", t);
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        try {
            getLogger().info("[4/5] Registering GUI event listeners...");
            getServer().getPluginManager().registerEvents(new GuiListener(pluginConfig, coinFlipManager, guiManager), this);
            getLogger().info("[4/5] Event listeners registered successfully.");
        } catch (Throwable t) {
            getLogger().log(Level.SEVERE, "CRITICAL ERROR: Failed to register event listeners!", t);
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        try {
            getLogger().info("[5/5] Checking for outstanding CoinFlips to refund...");
            coinFlipManager.loadAndRefundPreviousFlips();
            getLogger().info("[5/5] Outstandings checked and refunded successfully.");
        } catch (Throwable t) {
            getLogger().log(Level.SEVERE, "CRITICAL ERROR: Failed to load and refund previous coinflips!", t);
        }

        getLogger().info("========================================");
        getLogger().info("  BMCCoinFlip enabled successfully!     ");
        getLogger().info("========================================");
    }

    @Override
    public void onDisable() {
        if (coinFlipManager != null) {
            coinFlipManager.shutdown();
        }
    }

    public void reloadCoinFlip() {
        reloadConfig();
        pluginConfig.reload();
        if (guiManager != null) {
            guiManager.closeAll();
        }
    }

    public CoinFlipApi getApi() {
        return api;
    }
}
