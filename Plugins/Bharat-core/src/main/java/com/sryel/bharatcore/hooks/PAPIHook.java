package com.sryel.bharatcore.hooks;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.List;

public class PAPIHook {

    private static boolean isEnabled() {
        return Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI");
    }

    public static String parse(Player player, String text) {
        if (text == null || text.isEmpty()) return text;
        if (isEnabled()) {
            return me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(player, text);
        }
        return text;
    }

    public static List<String> parse(Player player, List<String> lines) {
        if (lines == null || lines.isEmpty()) return lines;
        if (isEnabled()) {
            return me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(player, lines);
        }
        return lines;
    }
}
