package com.sryel.bmcorders;

import com.sryel.bmcorders.commands.OrderCommand;
import com.sryel.bmcorders.commands.OrderTabCompleter;
import com.sryel.bmcorders.listeners.MenuListener;
import com.sryel.bmcorders.listeners.ChatInputListener;
import com.sryel.bmcorders.manager.ConfigManager;
import com.sryel.bmcorders.manager.GUIManager;
import com.sryel.bmcorders.manager.LangManager;
import com.sryel.bmcorders.manager.OrderManager;
import com.sryel.bmcorders.manager.OrderLogger;
import com.sryel.bmcorders.storage.OrderDatabase;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;

public class BMCOrders extends JavaPlugin {

    private static BMCOrders instance;
    private Economy economy;
    private ConfigManager configManager;
    private LangManager langManager;
    private OrderManager orderManager;
    private GUIManager guiManager;
    private OrderDatabase database;
    private OrderLogger orderLogger;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();

        // Setup managers
        this.configManager = new ConfigManager(this);
        this.langManager   = new LangManager(this);
        this.orderLogger   = new OrderLogger(this);
        this.database      = new OrderDatabase(this);
        this.orderManager  = new OrderManager(this);
        this.guiManager    = new GUIManager(this);

        // Economy hook
        if (!setupEconomy()) {
            getLogger().severe("Vault not found! Disabling BMC-Orders.");
            Bukkit.getPluginManager().disablePlugin(this);
            return;
        }

        // Register listeners
        Bukkit.getPluginManager().registerEvents(new MenuListener(this), this);
        Bukkit.getPluginManager().registerEvents(new ChatInputListener(this), this);

        // Register commands
        getCommand("order").setExecutor(new OrderCommand(this));
        getCommand("order").setTabCompleter(new OrderTabCompleter());

        // Load active orders from DB
        orderManager.loadAll();

        // Start expiry checker (every 5 min)
        Bukkit.getScheduler().runTaskTimerAsynchronously(this,
                () -> orderManager.checkExpiry(), 20L * 60 * 5, 20L * 60 * 5);

        getLogger().info("BMC-Orders v" + getDescription().getVersion() + " enabled!");
    }

    @Override
    public void onDisable() {
        if (database != null) database.close();
        getLogger().info("BMC-Orders disabled.");
    }

    private boolean setupEconomy() {
        if (getServer().getPluginManager().getPlugin("Vault") == null) return false;
        RegisteredServiceProvider<Economy> rsp =
                getServer().getServicesManager().getRegistration(Economy.class);
        if (rsp == null) return false;
        economy = rsp.getProvider();
        return economy != null;
    }

    public static BMCOrders getInstance() { return instance; }
    public Economy getEconomy()           { return economy; }
    public ConfigManager getConfigManager() { return configManager; }
    public LangManager getLangManager()   { return langManager; }
    public OrderManager getOrderManager() { return orderManager; }
    public GUIManager getGuiManager()     { return guiManager; }
    public OrderDatabase getDatabase()    { return database; }
    public OrderLogger getOrderLogger()   { return orderLogger; }
}
