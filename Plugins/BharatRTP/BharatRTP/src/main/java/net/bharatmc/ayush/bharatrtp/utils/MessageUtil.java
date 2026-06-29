package net.bharatmc.ayush.bharatrtp.utils;

import net.bharatmc.ayush.bharatrtp.BharatRTP;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.Map;

public class MessageUtil {
    private final BharatRTP plugin;
    private String prefix;

    public MessageUtil(BharatRTP plugin) {
        this.plugin = plugin;
        loadPrefix();
    }

    public void loadPrefix() {
        this.prefix = plugin.getConfigManager().getMessages().getString("prefix", "&8[&bBharatRTP&8] &r");
    }

    public String getPrefix() {
        return prefix;
    }

    public void sendMessage(Player player, String key, Map<String, String> placeholders) {
        String message = plugin.getConfigManager().getMessages().getString(key);
        if (message == null || message.isEmpty()) return;

        message = prefix + message;
        
        if (placeholders != null) {
            for (Map.Entry<String, String> entry : placeholders.entrySet()) {
                message = message.replace("%" + entry.getKey() + "%", entry.getValue());
            }
        }

        if (Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
            message = PAPIHook.setPlaceholders(player, message);
        }

        player.sendMessage(ColorUtil.color(message));
    }

    public void sendMessage(Player player, String key) {
        sendMessage(player, key, null);
    }

    public void sendTitle(Player player, String configPath) {
        sendTitle(player, configPath, null, null);
    }

    public void sendTitle(Player player, String configPath, String placeholder, String replacement) {
        org.bukkit.configuration.file.FileConfiguration config = plugin.getConfigManager().getMessages();
        boolean enabled = config.getBoolean(configPath + ".enabled", true);
        if (!enabled) return;

        String titlePattern = config.getString(configPath + ".title", "");
        String subtitlePattern = config.getString(configPath + ".subtitle", "");
        int fadeIn = config.getInt(configPath + ".fadeIn", 0);
        int stay = config.getInt(configPath + ".stay", 40);
        int fadeOut = config.getInt(configPath + ".fadeOut", 10);

        if (placeholder != null && replacement != null) {
            titlePattern = titlePattern.replace(placeholder, replacement);
            subtitlePattern = subtitlePattern.replace(placeholder, replacement);
        }

        // Apply general placeholders (like PAPI if enabled)
        if (Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
            titlePattern = PAPIHook.setPlaceholders(player, titlePattern);
            subtitlePattern = PAPIHook.setPlaceholders(player, subtitlePattern);
        }

        String finalTitle = ColorUtil.color(titlePattern);
        String finalSubtitle = ColorUtil.color(subtitlePattern);

        player.sendTitle(finalTitle, finalSubtitle, fadeIn, stay, fadeOut);
    }
}
