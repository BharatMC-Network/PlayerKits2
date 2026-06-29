package net.bharatmc.ayush.bharatrtp.managers;

import net.bharatmc.ayush.bharatrtp.BharatRTP;
import net.bharatmc.ayush.bharatrtp.utils.LocationUtil;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ZonePortalManager {
    private final BharatRTP plugin;
    private final Map<String, Long> zoneTimers = new HashMap<>();
    private final Map<java.util.UUID, Long> warnedPlayers = new HashMap<>();

    public ZonePortalManager(BharatRTP plugin) {
        this.plugin = plugin;
        startPortalLoops();
    }

    private void startPortalLoops() {
        new BukkitRunnable() {
            @Override
            public void run() {
                try {
                    if (org.bukkit.Bukkit.getOnlinePlayers().isEmpty()) return;

                    long now = System.currentTimeMillis();

                    for (Zone zone : plugin.getZoneManager().getZones().values()) {
                        long timer = zoneTimers.computeIfAbsent(zone.id(), k -> now + (zone.queueTime() * 1000L));
                        long secondsLeft = Math.max(0, (timer - now) / 1000);

                        // Update Hologram
                        plugin.getVisualManager().updateHologram(zone, secondsLeft);

                        // If it's a huge generic zone (not a small portal box), don't scan for players inside it
                        if (Math.abs(zone.maxX() - zone.minX()) > 100 || Math.abs(zone.maxZ() - zone.minZ()) > 100) continue;

                        List<Player> playersInZone = getPlayersInZone(zone);
                        
                        if (secondsLeft <= 0) {
                            zoneTimers.put(zone.id(), now + (zone.queueTime() * 1000L)); // Reset timer
                            
                            if (!playersInZone.isEmpty()) {
                                massTeleport(playersInZone, zone);
                            }
                        } else if (!playersInZone.isEmpty()) {
                            boolean titleEnabled = plugin.getConfigManager().getMessages().getBoolean("rtpzone-title.enabled", true);
                            if (titleEnabled) {
                                for (Player p : playersInZone) {
                                    plugin.getMessageUtil().sendTitle(p, "rtpzone-title", "%seconds%", String.valueOf(secondsLeft));
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    plugin.getLogger().severe("Error inside startPortalLoops task thread: " + e.getMessage());
                    e.printStackTrace();
                }
            }
        }.runTaskTimer(plugin, 20L, 20L); // Run every second
    }

    private List<Player> getPlayersInZone(Zone zone) {
        List<Player> list = new ArrayList<>();
        World world = Bukkit.getWorld(zone.worldName());
        if (world == null) return list;

        for (Player p : world.getPlayers()) {
            Location loc = p.getLocation();
            if (loc.getBlockX() >= zone.minX() && loc.getBlockX() <= zone.maxX() &&
                loc.getBlockZ() >= zone.minZ() && loc.getBlockZ() <= zone.maxZ()) {
                
                // If trigger blocks are configured, only trigger when stepping directly on one of them
                if (zone.triggerBlocks() != null && !zone.triggerBlocks().isEmpty()) {
                    String feetBlock = loc.getBlock().getType().name().toUpperCase();
                    String belowBlock = loc.getBlock().getRelative(org.bukkit.block.BlockFace.DOWN).getType().name().toUpperCase();
                    
                    boolean matched = false;
                    for (String trigger : zone.triggerBlocks()) {
                        String cleanTrigger = trigger.toUpperCase();
                        if (feetBlock.equals(cleanTrigger) || belowBlock.equals(cleanTrigger)) {
                            matched = true;
                            break;
                        }
                    }
                    if (!matched) continue; // Skip since they are not stepping on a trigger block
                }
                if (!zone.queueEnabled() && !p.hasPermission("bharatrtp.bypass." + zone.id())) {
                    if (!warnedPlayers.containsKey(p.getUniqueId()) || warnedPlayers.get(p.getUniqueId()) + 3000 < System.currentTimeMillis()) {
                        plugin.getMessageUtil().sendMessage(p, "zone-disabled");
                        warnedPlayers.put(p.getUniqueId(), System.currentTimeMillis());
                    }
                    continue; // They cannot enter the queue for this physical portal
                }
                
                list.add(p);
            }
        }
        return list;
    }

    private void massTeleport(List<Player> players, Zone zone) {
        World targetWorld = Bukkit.getWorld(zone.targetWorld());
        
        for (Player p : players) {
            p.playSound(p.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 1f, 1f);
            
            Location cached = plugin.getCacheManager().getCachedLocation(zone);
            if (cached != null) {
                p.teleportAsync(cached);
            } else {
                LocationUtil.findSafeLocation(plugin, targetWorld, zone, 20).thenAccept(loc -> {
                    if (loc != null && p.isOnline()) {
                        p.teleportAsync(loc);
                    }
                });
            }
        }
    }

    public long getSecondsLeft(String zoneId) {
        Long timer = zoneTimers.get(zoneId.toLowerCase());
        if (timer == null) {
            Zone zone = plugin.getZoneManager().getZone(zoneId);
            return zone != null ? zone.queueTime() : 0;
        }
        return Math.max(0, (timer - System.currentTimeMillis()) / 1000);
    }

    public int getPlayerCountInZone(String zoneId) {
        Zone zone = plugin.getZoneManager().getZone(zoneId);
        if (zone == null) return 0;
        return getPlayersInZone(zone).size();
    }
}
