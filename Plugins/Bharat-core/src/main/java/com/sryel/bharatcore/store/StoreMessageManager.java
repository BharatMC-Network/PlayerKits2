package com.sryel.bharatcore.store;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Manages store & vote messages loaded from store_messages.yml
 */
public class StoreMessageManager {

    private final BharatCore plugin;
    private FileConfiguration messagesConfig;
    private File messagesFile;

    public StoreMessageManager(BharatCore plugin) {
        this.plugin = plugin;
        load();
    }

    public void load() {
        this.messagesFile = new File(plugin.getDataFolder(), "store.yml");
        if (!messagesFile.exists()) {
            // Check legacy store_messages.yml fallback or save store.yml
            File legacy = new File(plugin.getDataFolder(), "store_messages.yml");
            if (legacy.exists()) {
                this.messagesFile = legacy;
            } else {
                plugin.saveResource("store.yml", false);
            }
        }
        this.messagesConfig = YamlConfiguration.loadConfiguration(messagesFile);
    }

    public String getPrefix() {
        return messagesConfig.getString("prefix", "<gradient:#FF9100:#FFBA00><bold>BHARATMC</bold></gradient> <dark_gray>➥</dark_gray> ");
    }

    public String getRaw(String path) {
        return messagesConfig.getString(path, "");
    }

    public List<String> getStringList(String path) {
        return messagesConfig.getStringList(path);
    }

    public void send(CommandSender sender, String path) {
        send(sender, path, Collections.emptyMap());
    }

    public void send(CommandSender sender, String path, Map<String, String> placeholders) {
        if (messagesConfig.isList(path)) {
            List<String> lines = messagesConfig.getStringList(path);
            for (String line : lines) {
                sendFormattedLine(sender, line, placeholders);
            }
        } else {
            String single = messagesConfig.getString(path, null);
            if (single != null && !single.isEmpty()) {
                String prefix = getPrefix();
                sendFormattedLine(sender, prefix + single, placeholders);
            }
        }
    }

    public void sendFormattedLine(CommandSender sender, String text, Map<String, String> placeholders) {
        String formatted = text;
        if (placeholders != null) {
            for (Map.Entry<String, String> entry : placeholders.entrySet()) {
                formatted = formatted.replace(entry.getKey(), entry.getValue());
            }
        }

        if (sender instanceof Player player && plugin.getServer().getPluginManager().isPluginEnabled("PlaceholderAPI")) {
            formatted = PlaceholderAPI.setPlaceholders(player, formatted);
        }

        CC.send(sender, formatted);
    }
}
