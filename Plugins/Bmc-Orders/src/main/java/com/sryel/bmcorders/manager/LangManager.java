package com.sryel.bmcorders.manager;

import com.sryel.bmcorders.BMCOrders;
import com.sryel.bmcorders.utils.ColorUtil;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;

public class LangManager {

    private final BMCOrders plugin;
    private FileConfiguration lang;

    public LangManager(BMCOrders plugin) {
        this.plugin = plugin;
        load();
    }

    public void load() {
        File file = new File(plugin.getDataFolder(), "lang.yml");
        if (!file.exists()) plugin.saveResource("lang.yml", false);
        lang = YamlConfiguration.loadConfiguration(file);
    }

    public String get(String key) {
        String prefix = lang.getBoolean("prefix-enable", true)
                ? lang.getString("prefix", "&#00fc88Orders &7» ") : "";
        if (key.equals("prefix")) return ColorUtil.color(prefix);
        String msg = lang.getString("messages." + key, "&c[BMCOrders] Missing message: " + key);
        return ColorUtil.color(prefix + msg);
    }

    public String getRaw(String key) {
        return ColorUtil.color(lang.getString("messages." + key, key));
    }
}
