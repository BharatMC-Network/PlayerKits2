package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import org.bukkit.configuration.file.FileConfiguration;

import java.util.HashMap;
import java.util.Map;

public class ThemeManager {
    
    private final BharatCore plugin;
    private final Map<String, String> themeVariables = new HashMap<>();

    public ThemeManager(BharatCore plugin) {
        this.plugin = plugin;
        loadTheme();
    }

    public void reload() {
        loadTheme();
    }

    private void loadTheme() {
        themeVariables.clear();
        FileConfiguration config = plugin.getConfig();
        
        // Defaults: If not configured, use BharatMC standard color palette so MiniMessage parses them
        String primary = config.getString("theme.primary", "<gold>");
        String secondary = config.getString("theme.secondary", "<yellow>");
        String success = config.getString("theme.success", "<green>");
        String error = config.getString("theme.error", "<red>");
        String warning = config.getString("theme.warning", "<yellow>");
        String neutral = config.getString("theme.neutral", "<gray>");
        String highlight = config.getString("theme.highlight", "<white>");

        themeVariables.put("<primary>", primary);
        themeVariables.put("<secondary>", secondary);
        themeVariables.put("<success>", success);
        themeVariables.put("<error>", error);
        themeVariables.put("<warning>", warning);
        themeVariables.put("<neutral>", neutral);
        themeVariables.put("<highlight>", highlight);
        
        // Let CC know about this manager
        com.sryel.bharatcore.utils.CC.setThemeManager(this);
    }
    
    /**
     * Replaces theme placeholders in a string with their corresponding tags.
     */
    public String applyTheme(String text) {
        if (text == null || text.isEmpty()) return text;
        
        for (Map.Entry<String, String> entry : themeVariables.entrySet()) {
            text = text.replace(entry.getKey(), entry.getValue());
        }
        return text;
    }
}
