package com.sryel.bharatcore.bounty.config;

import com.sryel.bharatcore.bounty.util.Text;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.util.List;
import java.util.Map;

public class ConfigManager {
    private final JavaPlugin plugin;
    private FileConfiguration messages;
    private FileConfiguration gui;
    private Settings settings;

    public ConfigManager(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    public void load() {
        plugin.saveDefaultConfig();
        saveResource("messages.yml");
        saveResource("gui.yml");
        saveResource("commands.yml");
        plugin.reloadConfig();
        messages = YamlConfiguration.loadConfiguration(new File(plugin.getDataFolder(), "messages.yml"));
        gui = YamlConfiguration.loadConfiguration(new File(plugin.getDataFolder(), "gui.yml"));
        settings = new Settings(plugin.getConfig());
    }

    private void saveResource(String name) {
        File file = new File(plugin.getDataFolder(), name);
        if (!file.exists()) plugin.saveResource(name, false);
    }

    public Settings settings() { return settings; }
    public FileConfiguration gui() { return gui; }

    public String prefix() {
        return Text.color(plugin.getConfig().getString("prefix", "&6&lBMC-Bounty &8» "));
    }

    public String message(String key) {
        return prefix() + Text.color(messages.getString(key, "&cMissing message: " + key));
    }

    public String message(String key, Map<String, String> replacements) {
        return Text.placeholders(message(key), replacements);
    }

    public List<String> help() {
        return messages.getStringList("help").stream().map(Text::color).toList();
    }
}
