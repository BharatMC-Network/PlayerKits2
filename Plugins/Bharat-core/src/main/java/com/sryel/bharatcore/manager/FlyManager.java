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
import org.bukkit.permissions.PermissionAttachmentInfo;
import com.sryel.bharatcore.utils.BCTask;
import com.sryel.bharatcore.utils.SchedulerUtil;

import java.time.ZoneId;
import java.time.ZonedDateTime;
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
    private final Map<UUID, BCTask> countdowns = new ConcurrentHashMap<>();
    private final Set<UUID> fallProtection = ConcurrentHashMap.newKeySet();
    private final Map<UUID, Long> combatLog = new ConcurrentHashMap<>();
    final Set<UUID> flightDisabledPreference = ConcurrentHashMap.newKeySet();
    private final Set<UUID> quotaCutoff = ConcurrentHashMap.newKeySet();

    private BCTask flightTrackingTask;
    private BCTask actionBarTask;

    private BCTask dailyResetTask;

    // Settings
    private final int graceSeconds = 3;
    private final int fallProtTimeout = 15;
    private final int combatDuration = 10;
    private final boolean disableInCombat = true;

    /** Sentinel value: returned by getPermissionDailyLimit() when the player has unlimited fly */
    public static final long UNLIMITED = Long.MAX_VALUE;

    /** IST timezone for 4am daily reset */
    private static final ZoneId IST = ZoneId.of("Asia/Kolkata");

    public FlyManager(BharatCore plugin) {
        this.plugin = plugin;

        landsEnabled = plugin.getServer().getPluginManager().isPluginEnabled("Lands");
        if (landsEnabled) {
            landsHelper = new LandsHelper(plugin);
        }

        plugin.getServer().getPluginManager().registerEvents(this, plugin);

        startTasks();
        scheduleDailyReset();
    }

    public void shutdown() {
        if (flightTrackingTask != null) flightTrackingTask.cancel();
        if (actionBarTask != null) actionBarTask.cancel();

        if (dailyResetTask != null) dailyResetTask.cancel();

        countdowns.values().forEach(BCTask::cancel);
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

    // ─────────────────────────────────────────────────────────────
    // Permission helpers
    // ─────────────────────────────────────────────────────────────

    /**
     * Returns the player's effective daily fly limit in seconds.
     * <ul>
     *   <li>{@link #UNLIMITED} — has {@code bharatcore.staff.fly} or {@code bharatcore.fly.time.unlimited}</li>
     *   <li>N — highest numeric value from {@code bharatcore.fly.time.N} nodes</li>
     *   <li>0 — no time permission at all</li>
     * </ul>
     */
    public long getPermissionDailyLimit(Player p) {
        if (p.hasPermission("bharatcore.staff.fly") || p.hasPermission("bharatcore.admin")) {
            return UNLIMITED;
        }
        if (p.hasPermission("bharatcore.fly.time.unlimited")) {
            return UNLIMITED;
        }
        long best = 0;
        for (PermissionAttachmentInfo pai : p.getEffectivePermissions()) {
            if (!pai.getValue()) continue;
            String name = pai.getPermission().toLowerCase();
            if (name.startsWith("bharatcore.fly.time.")) {
                String suffix = name.substring("bharatcore.fly.time.".length());
                try {
                    long val = Long.parseLong(suffix);
                    if (val > best) best = val;
                } catch (NumberFormatException ignored) {}
            }
        }
        return best;
    }

    /**
     * Returns total seconds the player can still fly right now:
     * (daily allowance remaining) + (bank).
     * Returns {@link #UNLIMITED} if the player is unlimited.
     */
    public long getTotalRemaining(Player p, PlayerProfile profile) {
        long daily = getPermissionDailyLimit(p);
        if (daily == UNLIMITED) return UNLIMITED;
        long elapsed = profile.getFlyTimeElapsed();
        long dailyRemaining = Math.max(0L, daily - elapsed);
        long bank = profile.getFlyTimeBank();
        return dailyRemaining + bank;
    }

    // ─────────────────────────────────────────────────────────────
    // Task scheduling
    // ─────────────────────────────────────────────────────────────

    private void startTasks() {
        // Flight tracking — ticks every second (20 ticks)
        flightTrackingTask = SchedulerUtil.runAsyncTimer(() -> {
            for (UUID uuid : new HashSet<>(flyingPlayers)) {
                Player p = Bukkit.getPlayer(uuid);
                if (p == null || !p.isOnline()) continue;

                if (p.isFlying()) {
                    if (p.getGameMode() == org.bukkit.GameMode.CREATIVE || p.getGameMode() == org.bukkit.GameMode.SPECTATOR) continue;
                    long daily = getPermissionDailyLimit(p);
                    if (daily == UNLIMITED) continue; // Staff / unlimited player — skip

                    PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
                    if (profile == null) continue;

                    profile.addFlyTimeElapsed(1);
                    long remaining = getTotalRemaining(p, profile);

                    if (remaining <= 0) {
                        SchedulerUtil.runGlobalTask(() -> {
                            disableFly(p);
                            quotaCutoff.add(uuid);
                            actionBar(p, "<error>✈ <dark_red>Daily flight limit reached! Buy more time.");
                            CC.send(p, "<error>Your daily flight time has run out! Purchase more from /coinshop.");
                        });
                    }
                }
            }
        }, 20L, 20L);

        // Action bar — updates every second
        actionBarTask = SchedulerUtil.runGlobalTimer(() -> {
            for (UUID uuid : new HashSet<>(flyingPlayers)) {
                Player p = Bukkit.getPlayer(uuid);
                if (p == null || !p.isOnline() || !p.isFlying()) continue;
                if (countdowns.containsKey(uuid)) continue;
                
                // Permission to hide the constant flight action bar
                if (p.hasPermission("bharatcore.actionbar.hide")) continue;

                if (plugin.getCombatManager() != null && plugin.getCombatManager().isInCombat(uuid)) {
                    continue;
                }

                PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
                if (profile == null) continue;

                StringBuilder sb = new StringBuilder();
                boolean isGod = plugin.getGodManager() != null && plugin.getGodManager().isGod(uuid);
                if (isGod) {
                    sb.append("<warning>Godmode: <highlight>").append(plugin.getGodManager().formatTime(profile.getGodTimeSeconds()));
                }

                String flyStr = buildFlyActionBar(p, profile);

                if (isGod) {
                    sb.append(" <neutral>| §b").append(net.md_5.bungee.api.ChatColor.stripColor(flyStr).replace("✈", "").trim());
                } else {
                    sb.append(flyStr);
                }

                actionBar(p, sb.toString());
            }
        }, 20L, 20L);


    }

    /**
     * Builds the action bar fly status string based on daily limit, elapsed, and bank.
     * - Staff / unlimited: "<neutral>✈ §bUnlimited"
     * - Daily ok:          "<neutral>✈ §bDaily: 8m 30s <neutral>| Bank: 2h 15m"
     * - On bank:           "<error>✈ <warning>Bank: 2h 15m <neutral>remaining"
     * - Both low (≤5 min): "<error>✈ §4Xm Xs <error>— Buy more time!"
     * - Empty:             "<error>✈ §4No time left!"
     */
    private String buildFlyActionBar(Player p, PlayerProfile profile) {
        long daily = getPermissionDailyLimit(p);
        if (daily == UNLIMITED) return "<neutral>✈ §bUnlimited";

        long elapsed = profile.getFlyTimeElapsed();
        long bank = profile.getFlyTimeBank();
        long dailyRemaining = Math.max(0L, daily - elapsed);
        long total = dailyRemaining + bank;

        if (total <= 0) return "<error>✈ §4No time left!";

        boolean usingBank = dailyRemaining <= 0;
        boolean lowWarning = total <= 300; // ≤ 5 minutes

        if (lowWarning) {
            return "<error>✈ §4" + formatTime(total) + " <error>— Buy more time!";
        }

        if (usingBank) {
            return "<error>✈ <warning>Bank: §b" + formatTime(bank) + " <neutral>remaining";
        }

        // Both daily + bank available — show both if bank > 0
        String dailyPart = "<neutral>✈ §bDaily: " + formatTime(dailyRemaining);
        if (bank > 0) {
            return dailyPart + " <neutral>| Bank: §b" + formatTime(bank);
        }
        return dailyPart;
    }

    /**
     * Schedules the daily 4am IST reset.
     * Calculates ticks until next 4:00am IST, then repeats every 24 hours.
     */
    private void scheduleDailyReset() {
        ZonedDateTime now = ZonedDateTime.now(IST);
        ZonedDateTime next4am = now.toLocalDate().atTime(4, 0).atZone(IST);
        if (!now.isBefore(next4am)) {
            next4am = next4am.plusDays(1);
        }
        long delayMillis = java.time.Duration.between(now, next4am).toMillis();
        long delayTicks = delayMillis / 50L; // 50ms per tick
        long periodTicks = 24L * 60L * 60L * 20L; // 24h in ticks

        dailyResetTask = SchedulerUtil.runAsyncTimer(() -> {
            plugin.getLogger().info("[FlyManager] Running 4am IST daily flight reset...");
            performDailyReset();
        }, delayTicks, periodTicks);
    }

    /**
     * Performs the daily reset:
     * 1. For all loaded (online) profiles: deduct bank for seconds flown past daily limit, then reset elapsed.
     * 2. Bulk-update all offline players in DB (just reset elapsed to 0 — bank deduction for offline
     *    players happens on next login via migratedBank pattern, but offline players' bank overage
     *    is handled by a DB UPDATE).
     * 3. Re-checkFly for all online players.
     */
    public void performDailyReset() {
        // Step 1: Process online players
        for (Player p : Bukkit.getOnlinePlayers()) {
            PlayerProfile profile = plugin.getProfileManager().getProfile(p.getUniqueId());
            if (profile == null) continue;

            long daily = getPermissionDailyLimit(p);
            if (daily != UNLIMITED) {
                long elapsed = profile.getFlyTimeElapsed();
                long bankConsumed = Math.max(0L, elapsed - daily);
                if (bankConsumed > 0) {
                    profile.setFlyTimeBank(Math.max(0L, profile.getFlyTimeBank() - bankConsumed));
                }
            }
            profile.setFlyTimeElapsed(0);
        }

        // Step 2: Reset elapsed for ALL offline players in DB (bank deduction for offline
        // players can't be done precisely without their permission — just reset elapsed)
        try (java.sql.Connection con = plugin.getDatabaseManager().getConnection();
             java.sql.Statement stmt = con.createStatement()) {
            stmt.executeUpdate("UPDATE bharat_stats SET fly_time_elapsed = 0");
            plugin.getLogger().info("[FlyManager] Daily reset: fly_time_elapsed cleared for all players.");
        } catch (java.sql.SQLException e) {
            plugin.getLogger().severe("[FlyManager] Failed to reset fly_time_elapsed in DB: " + e.getMessage());
        }

        // Step 3: Re-check fly for all online players on main thread
        SchedulerUtil.runGlobalTask(() -> {
            quotaCutoff.clear();
            Bukkit.getOnlinePlayers().forEach(this::checkFly);
        });
    }

    // ─────────────────────────────────────────────────────────────
    // Public API
    // ─────────────────────────────────────────────────────────────

    public void toggleFly(Player p) {
        if (p.getAllowFlight()) {
            disableFly(p);
            flightDisabledPreference.add(p.getUniqueId());
            CC.send(p, "<error>Fly disabled!");
        } else {
            if (isInCombat(p)) {
                CC.send(p, "<error>Flight disabled - combat!");
                return;
            }
            long daily = getPermissionDailyLimit(p);
            if (daily != UNLIMITED) {
                PlayerProfile profile = plugin.getProfileManager().getProfile(p.getUniqueId());
                if (profile != null && getTotalRemaining(p, profile) <= 0) {
                    CC.send(p, "<error>Your flight time has run out! Buy more time from <warning>/coinshop<error>.");
                    return;
                }
            }
            if (canFlyAt(p)) {
                flightDisabledPreference.remove(p.getUniqueId());
                quotaCutoff.remove(p.getUniqueId());
                enableFly(p);
                CC.send(p, "<success>Fly enabled!");
            } else {
                CC.send(p, "<error>You cannot fly here!");
            }
        }
    }

    public void checkFly(Player p) {
        if (p.getGameMode() == org.bukkit.GameMode.CREATIVE || p.getGameMode() == org.bukkit.GameMode.SPECTATOR) {
            return;
        }

        if (isInCombat(p) || flightDisabledPreference.contains(p.getUniqueId())) {
            cancelCountdown(p, true);
            disableFly(p);
            return;
        }

        long daily = getPermissionDailyLimit(p);
        if (daily != UNLIMITED) {
            PlayerProfile profile = plugin.getProfileManager().getProfile(p.getUniqueId());
            if (profile != null && getTotalRemaining(p, profile) <= 0) {
                disableFly(p);
                return;
            }
        }

        if (canFlyAt(p)) {
            cancelCountdown(p, false);
            enableFly(p);
        } else if (p.getAllowFlight()) {
            if (p.isFlying()) {
                if (!countdowns.containsKey(p.getUniqueId())) {
                    startGracePeriod(p);
                }
            } else {
                cancelCountdown(p, true);
                disableFly(p);
            }
        }
    }

    public void resetAll() {
        performDailyReset();
    }

    // ─────────────────────────────────────────────────────────────
    // Internal helpers
    // ─────────────────────────────────────────────────────────────

    private void startGracePeriod(Player p) {
        UUID uuid = p.getUniqueId();
        BCTask task = SchedulerUtil.runGlobalTimer(new Runnable() {
            int left = graceSeconds;

            public void run() {
                if (!p.isOnline() || !p.getAllowFlight() || !p.isFlying()) {
                    cancelCountdown(p, true);
                    return;
                }
                if (left <= 0) {
                    disableFly(p);
                    actionBar(p, "<error>Flight cut off!");
                    fallProtection.add(uuid);
                    SchedulerUtil.runGlobalDelayed(() -> fallProtection.remove(uuid), fallProtTimeout * 20L);
                    p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1f, 0.5f);
                    cancelCountdown(p, true);
                    return;
                }
                actionBar(p, "<warning>Leaving area! Fly off in <error>" + left + "s");
                p.playSound(p.getLocation(), Sound.UI_BUTTON_CLICK, 0.5f, 1f);
                left--;
            }
        }, 0L, 20L);
        countdowns.put(uuid, task);
    }

    private void cancelCountdown(Player p, boolean silent) {
        BCTask t = countdowns.remove(p.getUniqueId());
        if (t != null) {
            t.cancel();
            if (!silent) {
                actionBar(p, "<success>Flight stabilized!");
                p.playSound(p.getLocation(), Sound.ENTITY_ARROW_HIT_PLAYER, 0.5f, 1.5f);
            }
        }
    }

    private void enableFly(Player p) {
        if (!p.getAllowFlight() || !flyingPlayers.contains(p.getUniqueId())) {
            p.setAllowFlight(true);
            flyingPlayers.add(p.getUniqueId());
            quotaCutoff.remove(p.getUniqueId());
            p.playSound(p.getLocation(), Sound.ENTITY_BAT_TAKEOFF, 0.8f, 1.2f);
        }
    }

    private void disableFly(Player p) {
        p.setAllowFlight(false);
        p.setFlying(false);
        flyingPlayers.remove(p.getUniqueId());
        p.playSound(p.getLocation(), Sound.ENTITY_BAT_DEATH, 0.8f, 0.8f);
    }

    private boolean canFlyAt(Player p) {
        if (p.getGameMode() == org.bukkit.GameMode.CREATIVE || p.getGameMode() == org.bukkit.GameMode.SPECTATOR) return true;

        // Staff bypass — skip all zone/time checks
        if (p.hasPermission("bharatcore.staff.fly") || p.hasPermission("bharatcore.admin")) return true;

        // Must have at least one fly-access permission
        if (!p.hasPermission("bharatcore.fly.use")
                && !p.hasPermission("bharatcore.fly.own")
                && !p.hasPermission("bharatcore.fly.others.land")
                && !p.hasPermission("bharatcore.fly.wilderness")
                && !p.hasPermission("bharatcore.fly.time.unlimited")) {
            return false;
        }

        // Lands integration — zone checks
        if (landsEnabled && landsHelper != null) {
            return landsHelper.canFly(p);
        }

        return true;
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
        if (p.hasPermission("bharatcore.combat.bypass")) return;
        
        combatLog.put(p.getUniqueId(), System.currentTimeMillis() + combatDuration * 1000L);
        if (p.getAllowFlight()) {
            disableFly(p);
            CC.send(p, "<error>Flight disabled - combat!");
            p.playSound(p.getLocation(), Sound.ENTITY_ITEM_BREAK, 1f, 0.5f);
        }
    }

    // ─────────────────────────────────────────────────────────────
    // Events
    // ─────────────────────────────────────────────────────────────

    // Lands events are in LandsListener (registered separately only if Lands is loaded)

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onTeleport(PlayerTeleportEvent event) {
        Player p = event.getPlayer();
        SchedulerUtil.runGlobalDelayed(() -> {
            if (p.isOnline()) checkFly(p);
        }, 1L);
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onWorldChange(PlayerChangedWorldEvent event) {
        checkFly(event.getPlayer());
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onMove(PlayerMoveEvent event) {
        if (event.getFrom().getBlockX() == event.getTo().getBlockX()
                && event.getFrom().getBlockY() == event.getTo().getBlockY()
                && event.getFrom().getBlockZ() == event.getTo().getBlockZ()) {
            return;
        }

        Player p = event.getPlayer();
        if (p.getGameMode() == org.bukkit.GameMode.CREATIVE || p.getGameMode() == org.bukkit.GameMode.SPECTATOR) return;

        // Only perform zone/flight checks when the player is actively flying
        if (p.isFlying()) {
            if (!canFlyAt(p)) {
                checkFly(p);
            }
        }
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player p = event.getPlayer();
        boolean wasFlying = p.isFlying();
        SchedulerUtil.runGlobalDelayed(() -> {
            if (!p.isOnline()) return;
            checkFly(p);
            if (p.getAllowFlight() && wasFlying) {
                p.setFlying(true);
            }
        }, 5L);
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        Player p = event.getPlayer();
        UUID uuid = p.getUniqueId();
        flyingPlayers.remove(uuid);
        fallProtection.remove(uuid);
        combatLog.remove(uuid);
        quotaCutoff.remove(uuid);
        flightDisabledPreference.remove(uuid);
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

    // ─────────────────────────────────────────────────────────────
    // Utilities
    // ─────────────────────────────────────────────────────────────

    private void actionBar(Player p, String msg) {
        if (p.hasPermission("bharatcore.fly.actionbar.hide")) return;
        p.sendActionBar(CC.parseMixed(msg));
    }

    public static String formatTime(long totalSec) {
        if (totalSec < 0 || totalSec == Long.MAX_VALUE) return "∞";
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
            SchedulerUtil.runGlobalDelayed(() -> {
                if (p.isOnline()) flyManager.checkFly(p);
            }, 1L);
        }
    }
}

