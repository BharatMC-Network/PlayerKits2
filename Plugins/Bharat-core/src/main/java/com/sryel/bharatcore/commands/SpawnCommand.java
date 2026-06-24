package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.bukkit.annotation.CommandPermission;

public class SpawnCommand {

    private final BharatCore plugin;

    public SpawnCommand(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Command("setspawn")
    @Description("Set the server spawn location")
    @CommandPermission("bharatcore.spawn.set")
    public void setSpawn(Player p) {
        Location loc = p.getLocation();
        Location exactSpawn = new Location(
            loc.getWorld(),
            loc.getBlockX() + 0.5,
            loc.getY(),
            loc.getBlockZ() + 0.5,
            loc.getYaw(),
            loc.getPitch()
        );

        plugin.getConfigManager().setSpawn(exactSpawn);
        if (loc.getWorld() != null) {
            loc.getWorld().setSpawnLocation(exactSpawn);
        }
        CC.send(p, "<#7AFB00>Spawn was set exactly to your location!");
    }

    @Command("spawn")
    @Description("Teleport to the server spawn")
    public void spawn(Player p) {
        Location spawn = plugin.getConfigManager().getSpawnLocation();
        if (spawn == null) {
            CC.send(p, "<#ff4d4d>Spawn is not set yet!");
            return;
        }
        
        int warmUp = plugin.getConfig().getInt("teleport-settings.spawn-warmup", 5);
        if (warmUp <= 0 || p.hasPermission("bharatcore.teleport.bypass")) {
            if (BharatCore.isFolia()) p.teleportAsync(spawn); else p.teleport(spawn);
            return;
        }
        // Teleport task logic would normally go here (SharedTeleportTask)
        // For simplicity in this move, we call the core helper if integrated
        plugin.getTeleportManager().teleportWithWarmup(p, spawn, warmUp);
    }
}
