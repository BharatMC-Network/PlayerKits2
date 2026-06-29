package net.bharatmc.ayush.bharatrtp.managers;

import net.bharatmc.ayush.bharatrtp.BharatRTP;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class TeleportManager {
    private final BharatRTP plugin;
    private final Set<BukkitRunnable> activeTasks = ConcurrentHashMap.newKeySet();

    public TeleportManager(BharatRTP plugin) {
        this.plugin = plugin;
    }

    public void processTeleport(Player player, Location targetLoc, Zone zone) {
        if (!org.bukkit.Bukkit.isPrimaryThread()) {
            org.bukkit.Bukkit.getScheduler().runTask(plugin, () -> processTeleport(player, targetLoc, zone));
            return;
        }

        boolean delayEnabled = plugin.getConfigManager().getConfig().getBoolean("delay.enabled", true);
        int delayTime = getDelayTime(player);

        if (!delayEnabled || delayTime <= 0) {
            executeTeleport(player, targetLoc, zone);
            return;
        }

        plugin.getMessageUtil().sendTitle(player, "rtp-delay-title", "%seconds%", String.valueOf(delayTime));
        java.util.Map<String, String> startPlaceholders = new java.util.HashMap<>();
        startPlaceholders.put("zone", zone.id());
        startPlaceholders.put("time", String.valueOf(delayTime));
        plugin.getMessageUtil().sendMessage(player, "teleport-delayed", startPlaceholders);

        if (plugin.getConfigManager().getConfig().getBoolean("cancel-on-move", true)) {
            plugin.getMovementTracker().registerSearch(player);
        }

        BukkitRunnable task = new BukkitRunnable() {
            int timeLeft = delayTime;

            @Override
            public void run() {
                if (!player.isOnline()) {
                    this.cancel();
                    activeTasks.remove(this);
                    if (plugin.getConfigManager().getConfig().getBoolean("cancel-on-move", true)) {
                        plugin.getMovementTracker().unregisterSearch(player);
                    }
                    return;
                }

                if (plugin.getConfigManager().getConfig().getBoolean("cancel-on-move", true)) {
                    if (plugin.getMovementTracker().isCancelled(player)) {
                        plugin.getMovementTracker().unregisterSearch(player);
                        this.cancel();
                        activeTasks.remove(this);
                        return;
                    }
                }

                timeLeft--;

                if (timeLeft <= 0) {
                    this.cancel();
                    activeTasks.remove(this);
                    if (plugin.getConfigManager().getConfig().getBoolean("cancel-on-move", true)) {
                        plugin.getMovementTracker().unregisterSearch(player);
                    }
                    
                    executeTeleport(player, targetLoc, zone);
                } else {
                    plugin.getMessageUtil().sendTitle(player, "rtp-delay-title", "%seconds%", String.valueOf(timeLeft));
                }
            }
        };
        
        activeTasks.add(task);
        task.runTaskTimer(plugin, 20L, 20L); // run every second
    }

    public void executeTeleport(Player player, Location loc, Zone zone) {
        if (!org.bukkit.Bukkit.isPrimaryThread()) {
            org.bukkit.Bukkit.getScheduler().runTask(plugin, () -> executeTeleport(player, loc, zone));
            return;
        }

        player.teleportAsync(loc);
        
        String teleportSound = plugin.getConfigManager().getConfig().getString("effects.teleport-sound");
        if (teleportSound != null && !teleportSound.isEmpty()) {
            try { player.playSound(player.getLocation(), org.bukkit.Sound.valueOf(teleportSound), 1f, 1f); } catch (Exception ignored) {}
        }
        
        String particleName = plugin.getConfigManager().getConfig().getString("effects.teleport-particle");
        if (particleName != null && !particleName.isEmpty()) {
            try { player.getWorld().spawnParticle(org.bukkit.Particle.valueOf(particleName), player.getLocation().add(0, 1, 0), 30, 0.5, 1, 0.5, 0.1); } catch (Exception ignored) {}
        }

        plugin.getMessageUtil().sendTitle(player, "rtp-success-title", "%zone%", zone.id());
        
        java.util.Map<String, String> successPlaceholders = new java.util.HashMap<>();
        successPlaceholders.put("zone", zone.id());
        plugin.getMessageUtil().sendMessage(player, "teleported", successPlaceholders);
        
        plugin.getCooldownManager().setCooldown(player);
    }

    public int[] getRadiusRange(Player player, Zone zone) {
        org.bukkit.configuration.ConfigurationSection groups = plugin.getConfigManager().getConfig().getConfigurationSection("radius.groups");
        if (groups != null) {
            for (String group : groups.getKeys(false)) {
                if (player.hasPermission("bharatrtp.radius." + group)) {
                    int min = groups.getInt(group + ".min", zone.minRadius());
                    int max = groups.getInt(group + ".max", zone.maxRadius());
                    return new int[]{min, max};
                }
            }
        }
        int min = plugin.getConfigManager().getConfig().getInt("radius.groups.default.min", zone.minRadius());
        int max = plugin.getConfigManager().getConfig().getInt("radius.groups.default.max", zone.maxRadius());
        return new int[]{min, max};
    }

    private int getDelayTime(Player player) {
        org.bukkit.configuration.ConfigurationSection groups = plugin.getConfigManager().getConfig().getConfigurationSection("delay.groups");
        if (groups != null) {
            for (String group : groups.getKeys(false)) {
                if (player.hasPermission("bharatrtp.delay." + group)) {
                    return groups.getInt(group);
                }
            }
        }
        return plugin.getConfigManager().getConfig().getInt("delay.groups.default", 5);
    }
    
    public void onDisable() {
        for (BukkitRunnable task : activeTasks) {
            try {
                task.cancel();
            } catch (Exception ignored) {}
        }
        activeTasks.clear();
    }
}
