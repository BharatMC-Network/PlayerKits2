package com.sryel.bharatcore.hooks;

import me.neznamy.tab.api.TabAPI;
import me.neznamy.tab.api.TabPlayer;
import org.bukkit.Bukkit;

import java.util.UUID;

public class TabHook {

    public static boolean isTabEnabled() {
        return Bukkit.getPluginManager().getPlugin("TAB") != null;
    }

    public static void setTemporaryGroup(UUID uuid, String group) {
        if (!isTabEnabled()) return;
        try {
            TabPlayer tabPlayer = TabAPI.getInstance().getPlayer(uuid);
            if (tabPlayer != null) {
                tabPlayer.setTemporaryGroup(group);
            }
        } catch (Exception e) {
            // Ignore if TAB API isn't loaded correctly
        }
    }

    public static void clearTemporaryGroup(UUID uuid) {
        if (!isTabEnabled()) return;
        try {
            TabPlayer tabPlayer = TabAPI.getInstance().getPlayer(uuid);
            if (tabPlayer != null) {
                // Setting to null or an empty string removes the temporary group in TAB API 5.x
                tabPlayer.setTemporaryGroup(null);
            }
        } catch (Exception e) {
            // Ignore
        }
    }
}
