package net.bharatmc.ayush.bharatrtp.managers;

import net.bharatmc.ayush.bharatrtp.BharatRTP;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.EntityType;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class VisualManager {
    private final BharatRTP plugin;
    private final List<ArmorStand> activeHolograms = new ArrayList<>();
    private BukkitTask particleTask;

    public VisualManager(BharatRTP plugin) {
        this.plugin = plugin;
    }

    public void spawnVisuals(Zone zone) {
        spawnVisuals(zone, zone.queueTime());
    }

    public void spawnVisuals(Zone zone, long secondsLeft) {
        try {
            if (zone.getHologramLocation() != null) {
                org.bukkit.World world = zone.getHologramLocation().getWorld();
                Location loc = zone.getHologramLocation();
                
                if (world != null) {
                    // Clean up any duplicate/stuck armor stands at this exact location from previous runs or crashes
                    world.getNearbyEntities(loc, 1.5, 1.5, 1.5).forEach(entity -> {
                        if (entity instanceof ArmorStand) {
                            entity.remove();
                        }
                    });
                    
                    ArmorStand as = (ArmorStand) world.spawnEntity(loc, EntityType.ARMOR_STAND);
                    as.setVisible(false);
                    as.setCustomNameVisible(true);
                    as.setCustomName("§b§lRTP Drop: §e" + secondsLeft + "s");
                    as.setGravity(false);
                    as.setMarker(true);
                    as.setPersistent(false);
                    activeHolograms.add(as);
                }
            }
        } catch (Exception e) {
            plugin.getLogger().severe("Error inside spawnVisuals for zone " + zone.id() + ": " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void updateHologram(Zone zone, long secondsLeft) {
        try {
            if (zone.getHologramLocation() == null) return;
            
            // Remove dead/unloaded armor stand references
            activeHolograms.removeIf(as -> as == null || !as.isValid());
            
            ArmorStand found = null;
            Location zoneLoc = zone.getHologramLocation();
            org.bukkit.World zoneWorld = zoneLoc.getWorld();
            
            if (zoneWorld != null) {
                for (ArmorStand as : activeHolograms) {
                    Location asLoc = as.getLocation();
                    org.bukkit.World asWorld = asLoc.getWorld();
                    
                    // Safely check for non-null worlds and compare by name string
                    if (asWorld != null && asWorld.getName().equalsIgnoreCase(zoneWorld.getName())) {
                        // Calculate coordinate distance manually to bypass Bukkit's o.getWorld() != this.getWorld() reference check
                        double dx = asLoc.getX() - zoneLoc.getX();
                        double dy = asLoc.getY() - zoneLoc.getY();
                        double dz = asLoc.getZ() - zoneLoc.getZ();
                        double distSq = (dx * dx) + (dy * dy) + (dz * dz);
                        
                        if (distSq < 4.0) {
                            found = as;
                            break;
                        }
                    }
                }
            }
            
            if (found != null) {
                found.setCustomName("§b§lRTP Drop: §e" + secondsLeft + "s");
            } else {
                // Re-spawn safely if the chunk was reloaded or the entity was cleared
                spawnVisuals(zone, secondsLeft);
            }
        } catch (Exception e) {
            plugin.getLogger().severe("Error inside updateHologram for zone " + zone.id() + ": " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void startParticles() {
        if (particleTask != null) particleTask.cancel();
        
        particleTask = new BukkitRunnable() {
            @Override
            public void run() {
                try {
                    boolean enableParticles = plugin.getConfigManager().getConfig().getBoolean("effects.zone-particles", true);
                    if (!enableParticles) return;

                    if (org.bukkit.Bukkit.getOnlinePlayers().isEmpty()) return;

                    for (Zone zone : plugin.getZoneManager().getZones().values()) {
                        org.bukkit.World world = Bukkit.getWorld(zone.worldName());
                        if (world == null) continue;

                        int minX = zone.minX();
                        int maxX = zone.maxX();
                        int minZ = zone.minZ();
                        int maxZ = zone.maxZ();

                        // Skip physical particles if the zone bounds are massive (it's used as a generic queue zone)
                        if (Math.abs(maxX - minX) > 100 || Math.abs(maxZ - minZ) > 100) continue;

                        // Spawn particles around the border, but ONLY if the chunk is already loaded!
                        // Calling getHighestBlockYAt on unloaded chunks causes massive memory leaks and TPS drops.
                        for (int x = minX; x <= maxX; x++) {
                            if (world.isChunkLoaded(x >> 4, minZ >> 4)) {
                                world.spawnParticle(org.bukkit.Particle.FLAME, x + 0.5, world.getHighestBlockYAt(x, minZ) + 1, minZ + 0.5, 1, 0, 0, 0, 0);
                            }
                            if (world.isChunkLoaded(x >> 4, maxZ >> 4)) {
                                world.spawnParticle(org.bukkit.Particle.FLAME, x + 0.5, world.getHighestBlockYAt(x, maxZ) + 1, maxZ + 0.5, 1, 0, 0, 0, 0);
                            }
                        }
                        for (int z = minZ; z <= maxZ; z++) {
                            if (world.isChunkLoaded(minX >> 4, z >> 4)) {
                                world.spawnParticle(org.bukkit.Particle.FLAME, minX + 0.5, world.getHighestBlockYAt(minX, z) + 1, z + 0.5, 1, 0, 0, 0, 0);
                            }
                            if (world.isChunkLoaded(maxX >> 4, z >> 4)) {
                                world.spawnParticle(org.bukkit.Particle.FLAME, maxX + 0.5, world.getHighestBlockYAt(maxX, z) + 1, z + 0.5, 1, 0, 0, 0, 0);
                            }
                        }
                    }
                } catch (Exception ignored) {}
            }
        }.runTaskTimer(plugin, 0L, 20L);
    }

    public void clearAll() {
        for (ArmorStand as : activeHolograms) {
            if (as != null && as.isValid()) {
                as.remove();
            }
        }
        activeHolograms.clear();
        if (particleTask != null) {
            particleTask.cancel();
            particleTask = null;
        }
    }
}
