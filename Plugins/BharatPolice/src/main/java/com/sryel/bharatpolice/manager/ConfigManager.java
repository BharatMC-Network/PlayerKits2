package com.sryel.bharatpolice.manager;

import com.sryel.bharatpolice.BharatPolice;
import org.bukkit.configuration.file.FileConfiguration;

import java.util.List;

public class ConfigManager {

    private final BharatPolice plugin;
    private FileConfiguration config;

    public ConfigManager(BharatPolice plugin) {
        this.plugin = plugin;
        plugin.saveDefaultConfig();
        this.config = plugin.getConfig();
    }

    public void reloadConfig() {
        plugin.reloadConfig();
        this.config = plugin.getConfig();
    }

    public List<String> getCopDenialMessages() {
        return config.getStringList("blackmarket.cop-denial-messages");
    }

    public boolean isBlackMarketEnabled() {
        return config.getBoolean("blackmarket.enabled", true);
    }

    public int getMinPlaytimeHours() {
        return config.getInt("police-requirements.minimum-playtime-hours", 100);
    }

    public int getShardCost() {
        return config.getInt("police-requirements.shard-cost", 500);
    }

    public int getCleanRecordDays() {
        return config.getInt("police-requirements.clean-record-days", 30);
    }
}
