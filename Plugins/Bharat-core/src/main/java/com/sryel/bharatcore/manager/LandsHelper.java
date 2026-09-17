package com.sryel.bharatcore.manager;

import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

/**
 * Legacy helper maintained for backward compatibility.
 * Delegates all operations to {@link LandsIntegrationManager}.
 */
public class LandsHelper {

    public LandsHelper(Plugin plugin) {
    }

    public boolean canFly(Player p) {
        return LandsIntegrationManager.getInstance().canFly(p);
    }
}
