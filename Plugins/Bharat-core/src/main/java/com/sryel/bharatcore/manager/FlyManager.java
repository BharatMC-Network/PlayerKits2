package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.model.PlayerProfile;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.SchedulerUtil;

import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.scheduler.BukkitTask;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class FlyManager implements Listener {

    private final BharatCore plugin;
    
    // Integrations
    private boolean landsEnabled;
    private LandsHelper landsHelper; // only non-null when Lands is present

    // Flight state
    private final Set<UUID> flyingPlayers = ConcurrentHashMap.newKeySet();
    private final Map<UUID, BukkitTask> countdowns = new ConcurrentHashMap<>();
    private final Set<UUID> fallProtection = ConcurrentHashMap.newKeySet();
    private final Map<UUID, Long> combatLog = new ConcurrentHashMap<>();
    final Set<UUID> flightDisabledPreference = ConcurrentHashMap.newKeySet();
    private final Set<UUID> quotaCutoff = ConcurrentHashMap.newKeySet();
    
    private BukkitTask flightTrackingTask;
    private BukkitTask actionBarTask;
    private BukkitTask particleTask;

    // Settings
    private final int graceSeconds = 3;
    private final int fallProtTimeout = 15;
    private final int combatDuration = 10;
    private final boolean disableInCombat = true;
    
    public FlyManager(BharatCore plugin) {
        this.plugin = plugin;
        
        landsEnabled = Bukkit.getPluginManager().isPluginEnabled("Lands");
        if (landsEnabled) {
            landsHelper = new LandsHelper(plugin);
            // Register Lands events separately to avoid ClassNotFoundException when Lands is absent
            plugin.getServer().getPluginManager().registerEvents(new LandsListener(this), plugin);
        }
        
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
        
        startTasks();
    }

    public void shutdown() {
        if (flightTrackingTask != null) flightTrackingTask.cancel();
        if (actionBarTask != null) actionBarTask.cancel();
        if (particleTask != null) particleTask.cancel();
        
        countdowns.values().forEach(BukkitTask::cancel);
        countdowns.clear();
        
        flyingPlayers.forEach(uuid -> {
            Player p = Bukkit.getPlayer(uuid);
            if (p != null) {
                p.setAllowFlight(false);
                p.setFlying(false);
            }
        });
        flyingPlayers.clear();
    }

    private void startTasks() {
        flightTrackingTask = Bukkit.getScheduler().runTaskTimerAsynchronously(plugin, () -> {
            for (UUID uuid : new HashSet<>(flyingPlayers)) {
                Player p = Bukkit.getPlayer(uuid);
                if (p == null || !p.isOnline()) continue;
                
                if (p.isFlying()) {
                    PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
                    if (profile == null) continue;
                    
                    profile.addFlyTimeElapsed(1);
                    long limit = profile.getFlyTimeLimit();
                    
                    if (limit >= 0) {
                        long remaining = limit - profile.getFlyTimeElapsed();
                        if (remaining <= 0) {
                            Bukkit.getScheduler().runTask(plugin, () -> {
                                disableFly(p);
                                quotaCutoff.add(uuid);
                                actionBar(p, "<red>✈ <dark_red>Daily flight limit reached!");
                                CC.send(p, "<red>Your daily flight limit has been reached!");
                            });
                        }
                    }
                }
            }
        }, 20L, 20L);

        actionBarTask = Bukkit.getScheduler().runTaskTimer(plugin, () -> {
            for (UUID uuid : new HashSet<>(flyingPlayers)) {
                Player p = Bukkit.getPlayer(uuid);
                if (p == null || !p.isOnline() || !p.isFlying()) continue;
                if (countdowns.containsKey(uuid)) continue;
                
                if (plugin.getCombatManager() != null && plugin.getCombatManager().isInCombat(uuid)) {
                    continue;
                }
                
                PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
                if (profile == null) continue;

                StringBuilder sb = new StringBuilder();
                boolean isGod = plugin.getGodManager() != null && plugin.getGodManager().isGod(uuid);
                if (isGod) {
                    sb.append("§eGodmode: §f").append(plugin.getGodManager().formatTime(profile.getGodTimeSeconds()));
                }

                String flyStr;
                long limit = profile.getFlyTimeLimit();
                if (limit >= 0) {
                    long remaining = limit - profile.getFlyTimeElapsed();
                    if (remaining <= 300) {
                        flyStr = "§c✈ §4" + formatTime(remaining) + " §cof flight left!";
                    } else {
                        flyStr = "§7✈ §b" + formatTime(remaining) + " §7remaining";
                    }
                } else {
                    flyStr = "§7✈ §b" + formatTime(profile.getFlyTimeElapsed());
                }

                if (isGod) {
                    sb.append(" §7| §bFlytime: §f").append(net.md_5.bungee.api.ChatColor.stripColor(flyStr).replace("✈", "").trim());
                } else {
                    sb.append(flyStr);
                }

                actionBar(p, sb.toString());
            }
        }, 20L, 20L);

        particleTask = Bukkit.getScheduler().runTaskTimerAsynchronously(plugin, () -> {
            for (UUID uuid : new HashSet<>(flyingPlayers)) {
                Player p = Bukkit.getPlayer(uuid);
                if (p != null && p.isOnline() && p.isFlying()) {
                    p.getWorld().spawnParticle(Particle.CLOUD, p.getLocation().add(0, -0.2, 0), 2, 0.1, 0.1, 0.1, 0.02);
                }
            }
        }, 0L, 2L);
    }
    
    public void toggleFly(Player p) {
        if (p.getAllowFlight()) {
            disableFly(p);
            flightDisabledPreference.add(p.getUniqueId());
            CC.send(p, "<red>Fly disabled!");
        } else {
            if (isInCombat(p)) {
                CC.send(p, "<red>Flight disabled - combat!");
                return;
            }
            PlayerProfile profile = plugin.getProfileManager().getProfile(p.getUniqueId());
            if (profile != null && profile.getFlyTimeLimit() >= 0 && profile.getFlyTimeLimit() - profile.getFlyTimeElapsed() <= 0) {
                CC.send(p, "<red>Your daily flight limit has been reached!");
                return;
            }
            if (canFlyAt(p)) {
                flightDisabledPreference.remove(p.getUniqueId());
                quotaCutoff.remove(p.getUniqueId());
                enableFly(p);
                CC.send(p, "<green>Fly enabled!");
            } else {
                CC.send(p, "<red>You cannot fly here!");
            }
        }
    }
    
    public void checkFly(Player p) {
        if (isInCombat(p) || flightDisabledPreference.contains(p.getUniqueId())) {
            cancelCountdown(p, true);
            disableFly(p);
            return;
        }
        
        PlayerProfile profile = plugin.getProfileManager().getProfile(p.getUniqueId());
        if (profile == null) return;
        
        if (profile.getFlyTimeLimit() >= 0 && profile.getFlyTimeLimit() - profile.getFlyTimeElapsed() <= 0) {
            disableFly(p);
            return;
        }
        
        if (canFlyAt(p)) {
            cancelCountdown(p, false);
            enableFly(p);
        } else if (flyingPlayers.contains(p.getUniqueId()) && !countdowns.containsKey(p.getUniqueId())) {
            startGracePeriod(p);
        }
    }
    
    private void startGracePeriod(Player p) {
        UUID uuid = p.getUniqueId();
        BukkitTask task = Bukkit.getScheduler().runTaskTimer(plugin, new Runnable() {
            int left = graceSeconds;
            
            public void run() {
                if (!p.isOnline()) {
                    cancelCountdown(p, true);
                    return;
                }
                if (left <= 0) {
                    disableFly(p);
                    actionBar(p, "<red>Flight cut off!");
                    fallProtection.add(uuid);
                    Bukkit.getScheduler().runTaskLater(plugin, () -> fallProtection.remove(uuid), fallProtTimeout * 20L);
                    p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1f, 0.5f);
                    cancelCountdown(p, true);
                    return;
                }
                actionBar(p, "<yellow>Leaving area! Fly off in <red>" + left + "s");
                p.playSound(p.getLocation(), Sound.UI_BUTTON_CLICK, 0.5f, 1f);
                left--;
            }
        }, 0L, 20L);
        countdowns.put(uuid, task);
    }
    
    private void cancelCountdown(Player p, boolean silent) {
        BukkitTask t = countdowns.remove(p.getUniqueId());
        if (t != null) {
            t.cancel();
            if (!silent) {
                actionBar(p, "<green>Flight stabilized!");
                p.playSound(p.getLocation(), Sound.ENTITY_ARROW_HIT_PLAYER, 0.5f, 1.5f);
            }
        }
    }
    
    private void enableFly(Player p) {
        if (!p.getAllowFlight()) {
            p.setAllowFlight(true);
            flyingPlayers.add(p.getUniqueId());
            quotaCutoff.remove(p.getUniqueId());
            p.playSound(p.getLocation(), Sound.ENTITY_BAT_TAKEOFF, 0.8f, 1.2f);
        }
    }

    private void disableFly(Player p) {
        if (p.getAllowFlight()) {
            p.setAllowFlight(false);
            p.setFlying(false);
            flyingPlayers.remove(p.getUniqueId());
            p.playSound(p.getLocation(), Sound.ENTITY_BAT_DEATH, 0.8f, 0.8f);
        }
    }

    private boolean canFlyAt(Player p) {
        if (p.hasPermission("tempfly.admin")) return true;
        
        if (!p.hasPermission("tempfly.use") && 
            !p.hasPermission("tempfly.own") && 
            !p.hasPermission("tempfly.others") && 
            !p.hasPermission("tempfly.wilderness")) {
            return false;
        }

        if (landsEnabled && landsHelper != null) {
            return landsHelper.canFly(p);
        }
        
        return p.hasPermission("tempfly.use");
    }

    private boolean isInCombat(Player p) {
        if (!disableInCombat) return false;
        if (plugin.getCombatManager() != null) {
            return plugin.getCombatManager().isInCombat(p.getUniqueId());
        }
        Long exp = combatLog.get(p.getUniqueId());
        return exp != null && System.currentTimeMillis() < exp;
    }

    private void tagCombat(Player p) {
        combatLog.put(p.getUniqueId(), System.currentTimeMillis() + combatDuration * 1000L);
        if (p.getAllowFlight()) {
            disableFly(p);
            CC.send(p, "<red>Flight disabled - combat!");
            p.playSound(p.getLocation(), Sound.ENTITY_ITEM_BREAK, 1f, 0.5f);
        }
    }
    
    public void resetAll() {
        Bukkit.getOnlinePlayers().forEach(p -> {
            PlayerProfile profile = plugin.getProfileManager().getProfile(p.getUniqueId());
            if (profile != null) {
                profile.setFlyTimeElapsed(0);
            }
        });
        Bukkit.getOnlinePlayers().forEach(this::checkFly);
    }
    
    // --- Events ---
    
    // Lands events are in LandsListener (registered separately only if Lands is loaded)

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onTeleport(PlayerTeleportEvent event) {
        Player p = event.getPlayer();
        Bukkit.getScheduler().runTaskLater(plugin, () -> {
            if (p.isOnline()) checkFly(p);
        }, 1L);
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onWorldChange(PlayerChangedWorldEvent event) {
        checkFly(event.getPlayer());
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onMove(PlayerMoveEvent event) {
        if (event.getFrom().getBlockX() == event.getTo().getBlockX() &&
            event.getFrom().getBlockY() == event.getTo().getBlockY() &&
            event.getFrom().getBlockZ() == event.getTo().getBlockZ()) {
            return;
        }
        
        Player p = event.getPlayer();
        if (flyingPlayers.contains(p.getUniqueId())) {
            if (!canFlyAt(p)) {
                checkFly(p);
            }
        }
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        checkFly(event.getPlayer());
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        Player p = event.getPlayer();
        UUID uuid = p.getUniqueId();
        flyingPlayers.remove(uuid);
        fallProtection.remove(uuid);
        combatLog.remove(uuid);
        quotaCutoff.remove(uuid);
        cancelCountdown(p, true);
    }

    @EventHandler
    public void onFallDamage(EntityDamageEvent event) {
        if (!(event.getEntity() instanceof Player)) return;
        if (event.getCause() != EntityDamageEvent.DamageCause.FALL) return;
        Player p = (Player) event.getEntity();
        if (fallProtection.remove(p.getUniqueId())) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onCombat(EntityDamageByEntityEvent event) {
        if (!disableInCombat) return;
        Player victim = event.getEntity() instanceof Player ? (Player) event.getEntity() : null;
        Player attacker = event.getDamager() instanceof Player ? (Player) event.getDamager() : null;
        
        if (attacker == null && event.getDamager() instanceof org.bukkit.entity.Projectile) {
            org.bukkit.entity.Projectile proj = (org.bukkit.entity.Projectile) event.getDamager();
            if (proj.getShooter() instanceof Player) {
                attacker = (Player) proj.getShooter();
            }
        }
        
        if (victim != null && attacker != null && victim != attacker) {
            tagCombat(victim);
            tagCombat(attacker);
        }
    }
    
    // --- Utilities ---
    
    private void actionBar(Player p, String msg) {
        p.spigot().sendMessage(ChatMessageType.ACTION_BAR, new TextComponent(CC.translate(msg)));
    }

    public static String formatTime(long totalSec) {
        if (totalSec < 0) return "∞";
        long h = totalSec / 3600, m = (totalSec % 3600) / 60, s = totalSec % 60;
        if (h > 0) return h + "h " + m + "m " + s + "s";
        if (m > 0) return m + "m " + s + "s";
        return s + "s";
    }

    /**
     * Separate listener class for Lands integration.
     * Only registered when Lands plugin is present to avoid ClassNotFoundException.
     */
    public static class LandsListener implements Listener {
        private final FlyManager flyManager;

        public LandsListener(FlyManager flyManager) {
            this.flyManager = flyManager;
        }

        @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
        public void onEntry(me.angeschossen.lands.api.events.player.area.PlayerAreaEnterEvent event) {
            Player p = event.getLandPlayer().getPlayer();
            if (p != null && !flyManager.flightDisabledPreference.contains(p.getUniqueId())) flyManager.checkFly(p);
        }

        @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
        public void onLeave(me.angeschossen.lands.api.events.player.area.PlayerAreaLeaveEvent event) {
            Player p = event.getLandPlayer().getPlayer();
            if (p == null) return;
            Bukkit.getScheduler().runTaskLater(flyManager.plugin, () -> {
                if (p.isOnline()) flyManager.checkFly(p);
            }, 1L);
        }
    }
}
