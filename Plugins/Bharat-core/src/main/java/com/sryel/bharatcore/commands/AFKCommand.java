package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;

public class AFKCommand {

    private final BharatCore plugin;

    public AFKCommand(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Command("afk")
    @Description("Teleport to the AFK zone")
    public void afk(Player p) {
        if (!plugin.isModuleEnabled("shards")) {
            CC.send(p, "<error>The AFK zone module is disabled.");
            return;
        }

        // Try to teleport to the 'afk' warp first
        Location warpLoc = plugin.getWarpsManager().getWarp("afk");
        if (warpLoc != null) {
            plugin.getWarpsManager().teleportWithDelay(p, warpLoc);
            return;
        }

        // Fallback: Teleport to the first AFK region found
        if (plugin.getAfkZoneManager().getRegions().isEmpty()) {
            CC.send(p, "<error>No AFK zones are currently configured. Please contact an admin.");
            return;
        }

        // Get the first region
        var region = plugin.getAfkZoneManager().getRegions().values().iterator().next();
        
        // Calculate center for fallback
        Location center = new Location(
            org.bukkit.Bukkit.getWorld(region.world),
            (region.minX + region.maxX) / 2.0 + 0.5,
            region.minY + 1.0,
            (region.minZ + region.maxZ) / 2.0 + 0.5
        );

        plugin.getWarpsManager().teleportWithDelay(p, center);
    }
}
