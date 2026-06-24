package com.sryel.bmcorders.manager;

import com.sryel.bmcorders.BMCOrders;
import org.bukkit.configuration.file.FileConfiguration;

public class ConfigManager {
    private final BMCOrders plugin;

    public ConfigManager(BMCOrders plugin) {
        this.plugin = plugin;
    }

    public void reload() {
        plugin.reloadConfig();
        plugin.getLangManager().load();
    }

    public FileConfiguration get() {
        return plugin.getConfig();
    }

    public int getMinAmount()     { return get().getInt("minimum-items-per-order", 1); }
    public int getMaxAmount()     { return get().getInt("maximum-items-per-order", -1); }
    public double getMinPrice()   { return get().getDouble("minimum-price-per-item", 1); }
    public double getMaxPrice()   { return get().getDouble("maximum-price-per-item", -1); }
}
