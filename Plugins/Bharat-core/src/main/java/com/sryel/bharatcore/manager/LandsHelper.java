package com.sryel.bharatcore.manager;

import me.angeschossen.lands.api.LandsIntegration;
import me.angeschossen.lands.api.land.Area;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

/**
 * ALL Lands API references isolated here.
 * This class is ONLY instantiated when Lands plugin is present,
 * so FlyManager itself has zero Lands imports and will load cleanly without Lands.
 */
public class LandsHelper {

    private final LandsIntegration integration;

    public LandsHelper(Plugin plugin) {
        this.integration = LandsIntegration.of(plugin);
    }

    public boolean canFly(Player p) {
        Area area = integration.getArea(p.getLocation());
        if (area == null) return p.hasPermission("tempfly.wilderness");
        boolean own = area.getOwnerUID().equals(p.getUniqueId());
        return own
            ? (p.hasPermission("tempfly.own") || p.hasPermission("tempfly.use"))
            : (p.hasPermission("tempfly.others") || p.hasPermission("tempfly.use"));
    }
}
