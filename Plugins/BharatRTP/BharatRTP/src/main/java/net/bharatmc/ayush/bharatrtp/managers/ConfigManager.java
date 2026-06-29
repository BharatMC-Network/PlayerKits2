package net.bharatmc.ayush.bharatrtp.managers;

import net.bharatmc.ayush.bharatrtp.BharatRTP;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;

public class ConfigManager {
    private final BharatRTP plugin;
    private FileConfiguration config, zones, gui, messages;
    private File configFile, zonesFile, guiFile, messagesFile;

    public ConfigManager(BharatRTP plugin) {
        this.plugin = plugin;
        loadConfigs();
    }

    public void loadConfigs() {
        configFile = new File(plugin.getDataFolder(), "config.yml");
        zonesFile = new File(plugin.getDataFolder(), "zones.yml");
        guiFile = new File(plugin.getDataFolder(), "gui.yml");
        messagesFile = new File(plugin.getDataFolder(), "messages.yml");

        if (!configFile.exists()) plugin.saveResource("config.yml", false);
        if (!zonesFile.exists()) plugin.saveResource("zones.yml", false);
        if (!guiFile.exists()) plugin.saveResource("gui.yml", false);
        if (!messagesFile.exists()) plugin.saveResource("messages.yml", false);

        config = YamlConfiguration.loadConfiguration(configFile);
        zones = YamlConfiguration.loadConfiguration(zonesFile);
        gui = YamlConfiguration.loadConfiguration(guiFile);
        messages = YamlConfiguration.loadConfiguration(messagesFile);
    }

    public FileConfiguration getConfig() { return config; }
    public FileConfiguration getZones() { return zones; }
    public FileConfiguration getGui() { return gui; }
    public FileConfiguration getMessages() { return messages; }

    public void saveConfig() {
        try {
            config.save(configFile);
        } catch (IOException e) {
            plugin.getLogger().severe("Could not save config.yml!");
        }
    }
}
