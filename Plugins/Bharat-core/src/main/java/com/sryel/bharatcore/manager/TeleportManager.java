package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.SchedulerUtil;
import com.sryel.bharatcore.utils.BCTask;
import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.Map;
import java.util.UUID;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;

public class TeleportManager {

    private final BharatCore plugin;
    private final Map<UUID, BCTask> activeWarmups = new ConcurrentHashMap<>();
    private final Map<UUID, Long> teleportInvulnerability = new ConcurrentHashMap<>();
    private final Map<UUID, LinkedList<com.sryel.bharatcore.model.SavedLocation>> lastLocations = new ConcurrentHashMap<>();

    public TeleportManager(BharatCore plugin) {
        this.plugin = plugin;
    }

    public void handleQuit(UUID uuid) {
        lastLocations.remove(uuid);
        teleportInvulnerability.remove(uuid);
        cancelWarmup(uuid);
    }

    public void setLastLocation(UUID uuid, Location loc) {
        setLastLocation(uuid, loc, "Teleport");
    }

    public void setLastLocation(UUID uuid, Location loc, String context) {
        LinkedList<com.sryel.bharatcore.model.SavedLocation> list = lastLocations.computeIfAbsent(uuid, k -> new LinkedList<>());
        list.removeIf(l -> l.getLocation().getWorld().equals(loc.getWorld()) && l.getLocation().distanceSquared(loc) < 1.0);
        list.addFirst(new com.sryel.bharatcore.model.SavedLocation(loc, System.currentTimeMillis(), context));
        while (list.size() > 15) {
            list.removeLast();
        }
        
        // Save to Profile Metadata for persistence
        com.sryel.bharatcore.model.PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
        if (profile != null) {
            StringBuilder sb = new StringBuilder();
            for (com.sryel.bharatcore.model.SavedLocation l : list) {
                if (sb.length() > 0) sb.append(";");
                sb.append(l.serialize());
            }
            profile.setMetadata("teleport_history", sb.toString());
        }
    }

    public void loadHistory(UUID uuid) {
        com.sryel.bharatcore.model.PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
        if (profile == null) return;
        
        String history = profile.getMetadata("teleport_history");
        if (history != null && !history.isEmpty()) {
            LinkedList<com.sryel.bharatcore.model.SavedLocation> list = new LinkedList<>();
            for (String locStr : history.split(";")) {
                String[] parts = locStr.split(",");
                if (parts.length == 6) {
                    try {
                        org.bukkit.World world = org.bukkit.Bukkit.getWorld(parts[0]);
                        if (world != null) {
                            double x = Double.parseDouble(parts[1]);
                            double y = Double.parseDouble(parts[2]);
                            double z = Double.parseDouble(parts[3]);
                            float yaw = Float.parseFloat(parts[4]);
                            float pitch = Float.parseFloat(parts[5]);
                            list.add(new com.sryel.bharatcore.model.SavedLocation(new Location(world, x, y, z, yaw, pitch), System.currentTimeMillis(), "Legacy History"));
                        }
                    } catch (Exception ignored) {}
                }
            }
            if (!list.isEmpty()) {
                lastLocations.put(uuid, list);
            }
        }
    }

    public LinkedList<com.sryel.bharatcore.model.SavedLocation> getHistory(UUID uuid) {
        return lastLocations.get(uuid);
    }

    public com.sryel.bharatcore.model.SavedLocation getLastLocation(UUID uuid) {
        return getLastLocation(uuid, 1);
    }

    public com.sryel.bharatcore.model.SavedLocation getLastLocation(UUID uuid, int index) {
        LinkedList<com.sryel.bharatcore.model.SavedLocation> list = lastLocations.get(uuid);
        if (list == null || list.isEmpty()) return null;
        if (index < 1 || index > list.size()) return null;
        return list.get(index - 1);
    }

    public void teleportWithWarmup(Player player, Location target, int seconds) {
        teleportWithWarmup(player, target, null, seconds);
    }

    public void teleportWithWarmup(Player player, Player targetPlayer, int seconds) {
        teleportWithWarmup(player, null, targetPlayer, seconds);
    }

    private void teleportWithWarmup(Player player, Location target, Player targetPlayer, int seconds) {
        if (seconds <= 0 || player.hasPermission("bharatcore.teleport.bypass")) {
            performTeleport(player, targetPlayer != null ? targetPlayer.getLocation() : target);
            return;
        }

        cancelWarmup(player.getUniqueId()); // Cancel any existing warmup

        BCTask task = SchedulerUtil.runEntityTimer(player, new WarmupTask(player, target, targetPlayer, seconds), 0L, 20L);
        activeWarmups.put(player.getUniqueId(), task);
    }

    public void cancelWarmup(UUID uuid) {
        BCTask task = activeWarmups.remove(uuid);
        if (task != null)
            task.cancel();
    }

    public void performTeleport(Player p, Location loc) {
        if (loc == null)
            return;

        // Track last location for /back (HuskHomes Logic)
        setLastLocation(p.getUniqueId(), p.getLocation());

        // Safety Check (HuskHomes Logic)
        Location safeLoc = findSafeLocation(loc);

        if (BharatCore.isFolia()) {
            p.teleportAsync(safeLoc).thenAccept(success -> {
                if (success)
                    applyProtection(p);
            });
        } else {
            p.teleport(safeLoc);
            applyProtection(p);
        }

        p.sendActionBar(CC.parseMixed("<#7AFB00>âœ” Teleportation Successful"));
    }

    private void applyProtection(Player p) {
        int duration = plugin.getConfig().getInt("teleport-settings.protection-seconds", 3);
        if (duration > 0) {
            teleportInvulnerability.put(p.getUniqueId(), System.currentTimeMillis() + (duration * 1000L));
            p.sendActionBar(CC.parseMixed("<#fdd835>ðŸ›¡ Teleport Protection Active (" + duration + "s)"));

            // Cleanup task
            SchedulerUtil.runEntityDelayed(p, () -> teleportInvulnerability.remove(p.getUniqueId()), duration * 20L);
        }
    }

    public boolean isInvulnerable(UUID uuid) {
        Long expiry = teleportInvulnerability.get(uuid);
        return expiry != null && expiry > System.currentTimeMillis();
    }

    private Location findSafeLocation(Location loc) {
        // Simple safe spot logic: Check if foot and head blocks are air, and floor is
        // solid.
        if (isSafe(loc))
            return loc;

        // Try shifting up/down slightly
        for (int yOffset : new int[] { 1, -1, 2, -2 }) {
            Location trial = loc.clone().add(0, yOffset, 0);
            if (isSafe(trial))
                return trial;
        }
        return loc; // Fallback to original if no safe spot found nearby
    }

    private boolean isSafe(Location loc) {
        org.bukkit.block.Block block = loc.getBlock();
        org.bukkit.block.Block head = loc.clone().add(0, 1, 0).getBlock();
        org.bukkit.block.Block ground = loc.clone().add(0, -1, 0).getBlock();

        return block.getType().isAir() &&
                head.getType().isAir() &&
                ground.getType().isSolid() &&
                !ground.isLiquid();
    }

    private class WarmupTask implements Runnable {
        private final Player player;
        private final Location target;
        private final Player targetPlayer; // Dynamic target to prevent trapping
        private Location startLoc;
        private int remainingSeconds;
        private int secondsPassed = 0;

        public WarmupTask(Player player, Location target, Player targetPlayer, int seconds) {
            this.player = player;
            this.target = target;
            this.targetPlayer = targetPlayer;
            this.startLoc = player.getLocation().clone();
            this.remainingSeconds = seconds;
        }

        @Override
        public void run() {
            if (!player.isOnline()) {
                cancelWarmup(player.getUniqueId());
                return;
            }

            secondsPassed++;

            // Movement Grace Period: 2 seconds
            // Allows players to come to a stop if they were moving when the request was accepted
            if (secondsPassed <= 2) {
                // Update starting location until grace period ends to handle momentum
                startLoc = player.getLocation().clone();
            } else {
                // Strict Move Check after grace period
                if (!player.getWorld().equals(startLoc.getWorld())
                        || player.getLocation().distanceSquared(startLoc) > 0.1) {
                    player.sendActionBar(CC.parseMixed("<error>âœ– Teleportation Cancelled (Movement)"));
                    cancelWarmup(player.getUniqueId());
                    return;
                }
            }

            if (remainingSeconds <= 0) {
                Location destination = (targetPlayer != null && targetPlayer.isOnline()) 
                    ? targetPlayer.getLocation() 
                    : target;
                
                if (destination == null) {
                    player.sendActionBar(CC.parseMixed("<error>âœ– Teleportation Failed (Target Offline)"));
                } else {
                    performTeleport(player, destination);
                }
                
                cancelWarmup(player.getUniqueId());
                return;
            }

            player.sendActionBar(CC.parseMixed("<gray>Teleporting in <gradient:#7AFB00:#DFFF00><bold>"
                    + remainingSeconds + "</bold></gradient> seconds..."));
            remainingSeconds--;
        }
    }
}









