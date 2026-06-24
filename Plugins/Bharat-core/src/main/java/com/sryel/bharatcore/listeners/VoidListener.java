package com.sryel.bharatcore.listeners;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

import java.util.List;

public class VoidListener implements Listener {

    private final BharatCore plugin;

    public VoidListener(BharatCore plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onVoidFall(PlayerMoveEvent event) {
        if (!plugin.getConfig().getBoolean("modules.void-spawn", true)) return;
        
        Player player = event.getPlayer();
        Location to = event.getTo();
        
        double voidY = plugin.getConfig().getDouble("void-spawn-settings.void-y-level", 0.0);
        // We only care about Y level changes
        if (to.getY() >= voidY) return;

        String worldName = player.getWorld().getName();
        
        List<String> blacklistedWorlds = plugin.getConfig().getStringList("void-spawn-settings.blacklisted-worlds");
        if (blacklistedWorlds.contains(worldName)) {
            return; // Normal void behavior
        }

        List<String> enabledWorlds = plugin.getConfig().getStringList("void-spawn-settings.enabled-worlds");
        
        if (enabledWorlds.contains("*") || enabledWorlds.contains(worldName)) {
            // Teleport back to spawn
            Location spawnLoc = null;
            if (plugin.getConfig().getBoolean("void-spawn-settings.use-main-spawn", true)) {
                spawnLoc = plugin.getConfigManager().getSpawnLocation();
            }
            
            if (spawnLoc == null) {
                spawnLoc = player.getWorld().getSpawnLocation();
            }

            if (spawnLoc.getY() < voidY) {
                plugin.getLogger().warning("Void teleportation aborted for " + player.getName() + " because target spawn Y level (" + spawnLoc.getY() + ") is below void Y level (" + voidY + "). Fix your config to avoid infinite loop freeze!");
                return;
            }

            player.setFallDistance(0.0f);
            player.setVelocity(new org.bukkit.util.Vector(0, 0, 0));
            player.teleport(spawnLoc);
            
            // Effects
            playSoundAndMessage(player, "void-spawn-settings.sound", "void-spawn-settings.message");
            plugin.getLogger().info("Player " + player.getName() + " fell into the void in world '" + worldName + "' and was teleported to spawn.");
            return;
        }

        // Non-whitelisted and non-blacklisted world logic
        Location safeLoc = findSafeLocation(player.getLocation());
        
        if (safeLoc != null) {
            if (safeLoc.getY() < voidY) {
                plugin.getLogger().warning("Void teleportation aborted for " + player.getName() + " because safe location Y level (" + safeLoc.getY() + ") is below void Y level (" + voidY + ").");
                return;
            }
            player.setFallDistance(0.0f);
            player.setVelocity(new org.bukkit.util.Vector(0, 0, 0));
            player.teleport(safeLoc);
            playSoundAndMessage(player, "void-spawn-settings.sound", "void-spawn-settings.safe-location-message");
            plugin.getLogger().info("Player " + player.getName() + " fell into the void in world '" + worldName + "' and was teleported to a safe location.");
        } else {
            // No safe location found within 100 blocks, fallback to world spawn or ignore
            Location worldSpawn = player.getWorld().getSpawnLocation();
            if (worldSpawn.getY() < voidY) {
                plugin.getLogger().warning("Void teleportation aborted for " + player.getName() + " because world spawn Y level (" + worldSpawn.getY() + ") is below void Y level (" + voidY + ").");
                return;
            }
            player.setFallDistance(0.0f);
            player.setVelocity(new org.bukkit.util.Vector(0, 0, 0));
            player.teleport(worldSpawn);
            playSoundAndMessage(player, "void-spawn-settings.sound", "void-spawn-settings.safe-location-message");
            plugin.getLogger().info("Player " + player.getName() + " fell into the void in world '" + worldName + "' and was teleported to world spawn as no safe location was found.");
        }
    }

    private void playSoundAndMessage(Player player, String soundPath, String messagePath) {
        String soundKey = plugin.getConfig().getString(soundPath, "ENTITY_ENDERMAN_TELEPORT");
        try {
            player.playSound(player.getLocation(), Sound.valueOf(soundKey.toUpperCase()), 1.0f, 1.0f);
        } catch (Exception ignored) {}

        String message = plugin.getConfig().getString(messagePath, "");
        if (message != null && !message.isEmpty()) {
            CC.send(player, message);
        }
    }

    private Location findSafeLocation(Location origin) {
        org.bukkit.World world = origin.getWorld();
        int cx = origin.getBlockX();
        int cz = origin.getBlockZ();
        
        // Exact location
        org.bukkit.block.Block exactHighest = world.getHighestBlockAt(cx, cz);
        if (isSafeBlock(exactHighest)) {
            return exactHighest.getLocation().add(0.5, 1, 0.5);
        }
        
        // Search in 50 radius
        Location safe = searchRadius(world, cx, cz, 2, 50, 4);
        if (safe != null) return safe;
        
        // Search in 100 radius
        return searchRadius(world, cx, cz, 52, 100, 5);
    }
    
    private Location searchRadius(org.bukkit.World world, int cx, int cz, int startRadius, int maxRadius, int step) {
        for (int r = startRadius; r <= maxRadius; r += step) {
            for (int x = cx - r; x <= cx + r; x += step) {
                for (int z = cz - r; z <= cz + r; z += step) {
                    if (Math.abs(x - cx) < r && Math.abs(z - cz) < r) continue; // Only check the perimeter
                    
                    org.bukkit.block.Block highest = world.getHighestBlockAt(x, z);
                    if (isSafeBlock(highest)) {
                        return highest.getLocation().add(0.5, 1, 0.5);
                    }
                }
            }
        }
        return null;
    }
    
    private boolean isSafeBlock(org.bukkit.block.Block block) {
        return block.getY() > 0 && block.getType().isSolid() && 
               block.getType() != org.bukkit.Material.LAVA && 
               block.getType() != org.bukkit.Material.MAGMA_BLOCK;
    }
}
