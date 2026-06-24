package net.sryel.tempfly;

import me.angeschossen.lands.api.LandsIntegration;
import me.angeschossen.lands.api.events.player.area.PlayerAreaEnterEvent;
import me.angeschossen.lands.api.events.player.area.PlayerAreaLeaveEvent;
import me.angeschossen.lands.api.land.Area;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.*;
import org.bukkit.command.*;
import org.bukkit.entity.Player;
import org.bukkit.event.*;
import org.bukkit.event.entity.*;
import org.bukkit.event.player.*;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.*;
import net.sryel.tempfly.manager.LicenseManager;

import java.util.*;

public class TempFly extends JavaPlugin implements Listener, CommandExecutor {

    // ── Integrations ──────────────────────────────────────────────────────────
    private boolean landsEnabled, worldguardEnabled;
    private LandsIntegration landsIntegration;

    // ── Flight state ──────────────────────────────────────────────────────────
    private final Set<UUID> flyingPlayers = new HashSet<>();
    private final Map<UUID, BukkitTask> countdowns = new HashMap<>();
    private final Set<UUID> fallProtection = new HashSet<>();
    private final Map<UUID, Long> combatLog = new HashMap<>();
    private final Set<UUID> flightDisabledPreference = new HashSet<>();
    private final Set<UUID> quotaCutoff = new HashSet<>();

    // ── Flight time ───────────────────────────────────────────────────────────
    FlightTimeManager ftm;
    private LicenseManager licenseManager;
    private BukkitTask actionBarTask;

    // ── Messages ──────────────────────────────────────────────────────────────
    private String msgEnabled, msgDisabled, msgGrace, msgStabilized, msgCutoff,
            msgCombat, msgWilderness, msgTimeElapsed, msgTimeRemaining,
            msgTimeLow, msgTimeExpired;

    // ── Settings ──────────────────────────────────────────────────────────────
    private int graceSeconds, fallProtTimeout, combatDuration, lowTimeWarning;
    private boolean disableInCombat, playSounds, showParticles, showFlightTime;
    private List<String> blacklistedWorlds, wgAllowedWorlds, wgAllowedRegions;

    // ─────────────────────────────────────────────────────────────────────────

    @Override
    public void onEnable() {
        saveDefaultConfig();
        loadConfigValues();
        detectIntegrations();

        ftm = new FlightTimeManager(this);
        ftm.load();

        licenseManager = new LicenseManager(this);
        licenseManager.checkLicense();

        getServer().getPluginManager().registerEvents(this, this);
        getCommand("tempfly").setExecutor(this);
        getCommand("fly").setExecutor(this);

        startFlightTrackingTask();
        startParticleTask();
        startActionBarTask();

        getLogger().info("  _____ __  __ ____    _____ _  __   __");
        getLogger().info(" |_   _|  \\/  |  _ \\  |  ___| | \\ \\ / /");
        getLogger().info("   | | | |\\/| | |_) | | |_  | |  \\ V / ");
        getLogger().info("   | | | |  | |  __/  |  _| | |___| |  ");
        getLogger().info("   |_| |_|  |_|_|     |_|   |_____|_|  ");
        getLogger().info("  TempFly Premium | Sryel Studios");
        getLogger().info("  Lands: " + (landsEnabled ? "ACTIVE" : "OFF") +
                " | WG: " + (worldguardEnabled ? "ACTIVE" : "OFF") +
                " | Limits: " + (ftm.isLimitsEnabled() ? "ACTIVE" : "OFF"));
    }

    @Override
    public void onDisable() {
        if (actionBarTask != null)
            actionBarTask.cancel();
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
        ftm.shutdown();
    }

    // ── Config ────────────────────────────────────────────────────────────────

    private void loadConfigValues() {
        reloadConfig();
        msgEnabled = c(getConfig().getString("messages.fly-enabled", "&aTempFly enabled!"));
        msgDisabled = c(getConfig().getString("messages.fly-disabled", "&cTempFly disabled!"));
        msgGrace = c(getConfig().getString("messages.grace-period", "&eLeaving area! Fly off in &c{seconds}s"));
        msgStabilized = c(getConfig().getString("messages.flight-stabilized", "&aFlight stabilized!"));
        msgCutoff = c(getConfig().getString("messages.flight-cutoff", "&cFlight cut off!"));
        msgCombat = c(getConfig().getString("messages.combat-disabled", "&cFlight disabled - combat!"));
        msgWilderness = c(getConfig().getString("messages.wilderness-denied", "&cYou cannot fly here!"));
        msgTimeElapsed = c(getConfig().getString("messages.flight-time-elapsed", "&7✈ &b{time}"));
        msgTimeRemaining = c(getConfig().getString("messages.flight-time-remaining", "&7✈ &b{remaining} &7remaining"));
        msgTimeLow = c(getConfig().getString("messages.flight-time-low", "&c✈ &4{remaining} &cof flight left!"));
        msgTimeExpired = c(getConfig().getString("messages.flight-time-expired", "&c✈ &4Daily flight limit reached!"));

        graceSeconds = getConfig().getInt("settings.grace-period", 3);
        fallProtTimeout = getConfig().getInt("settings.fall-protection-timeout", 15);
        combatDuration = getConfig().getInt("settings.combat-duration", 10);
        lowTimeWarning = getConfig().getInt("settings.low-time-warning", 300);
        disableInCombat = getConfig().getBoolean("settings.disable-in-combat", true);
        playSounds = getConfig().getBoolean("settings.play-sounds", true);
        showParticles = getConfig().getBoolean("settings.show-particles", true);
        showFlightTime = getConfig().getBoolean("settings.show-flight-time", true);
        blacklistedWorlds = getConfig().getStringList("settings.blacklisted-worlds");
        wgAllowedWorlds = getConfig().getStringList("worldguard-fallback.allowed-worlds");
        wgAllowedRegions = getConfig().getStringList("worldguard-fallback.allowed-regions");
    }

    private void detectIntegrations() {
        landsEnabled = Bukkit.getPluginManager().isPluginEnabled("Lands");
        if (landsEnabled)
            landsIntegration = LandsIntegration.of(this);
        worldguardEnabled = Bukkit.getPluginManager().isPluginEnabled("WorldGuard");
    }

    // ── Commands ──────────────────────────────────────────────────────────────

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "Players only.");
            return true;
        }
        Player player = (Player) sender;

        // /fly
        if (cmd.getName().equalsIgnoreCase("fly")) {
            if (!player.hasPermission("tempfly.command.fly")) {
                player.sendMessage(ChatColor.RED + "No permission.");
                return true;
            }
            if (isBlacklisted(player)) {
                player.sendMessage(ChatColor.RED + "Flight disabled in this world.");
                return true;
            }

            if (player.getAllowFlight()) {
                disableFly(player);
                flightDisabledPreference.add(player.getUniqueId());
                player.sendMessage(msgDisabled);
            } else {
                if (isInCombat(player)) {
                    player.sendMessage(msgCombat);
                    return true;
                }
                if (!ftm.hasTimeRemaining(player)) {
                    player.sendMessage(c("&cYour daily flight limit has been reached!"));
                    return true;
                }
                if (canFlyAt(player)) {
                    flightDisabledPreference.remove(player.getUniqueId());
                    quotaCutoff.remove(player.getUniqueId());
                    enableFly(player);
                    player.sendMessage(msgEnabled);
                } else {
                    player.sendMessage(msgWilderness);
                }
            }
            return true;
        }

        // /tempfly <sub>
        String sub = args.length > 0 ? args[0].toLowerCase() : "";

        switch (sub) {
            case "reload":
                if (!player.hasPermission("tempfly.admin")) {
                    player.sendMessage(ChatColor.RED + "No permission.");
                    return true;
                }
                loadConfigValues();
                ftm.load();
                player.sendMessage(ChatColor.GREEN + "TempFly config reloaded!");
                return true;

            case "checktime": {
                Player target = args.length > 1 ? Bukkit.getPlayerExact(args[1]) : player;
                if (target == null) {
                    player.sendMessage(ChatColor.RED + "Player not found.");
                    return true;
                }
                if (target != player && !player.hasPermission("tempfly.admin")) {
                    player.sendMessage(ChatColor.RED + "No permission.");
                    return true;
                }
                int limit = ftm.getLimit(target);
                long remaining = ftm.getRemainingSeconds(target);
                if (limit < 0) {
                    player.sendMessage(c("&b" + target.getName() + " &7has &aunlimited &7flight time."));
                } else {
                    player.sendMessage(c("&b" + target.getName() + " &7— Remaining: &a" + formatTime(remaining)
                            + " &7/ &f" + formatTime(limit)));
                }
                return true;
            }

            case "addtime": {
                if (!player.hasPermission("tempfly.admin")) {
                    player.sendMessage(ChatColor.RED + "No permission.");
                    return true;
                }
                if (args.length < 3) {
                    player.sendMessage(ChatColor.RED + "Usage: /tempfly addtime <player> <time>  (e.g. 30m, 1h)");
                    return true;
                }
                Player target = Bukkit.getPlayerExact(args[1]);
                if (target == null) {
                    player.sendMessage(ChatColor.RED + "Player not found.");
                    return true;
                }
                try {
                    long secs = parseTime(args[2]);
                    ftm.addTime(target.getUniqueId(), secs);
                    // Re-enable flight if they were quota-cut
                    if (quotaCutoff.contains(target.getUniqueId()))
                        checkFly(target);
                    player.sendMessage(
                            c("&aAdded &f" + formatTime(secs) + " &ato &b" + target.getName() + "&a's flight time."));
                    target.sendMessage(c("&a+" + formatTime(secs) + " &aflight time added by admin."));
                } catch (NumberFormatException e) {
                    player.sendMessage(ChatColor.RED + "Invalid time format. Use: 30s, 5m, 2h");
                }
                return true;
            }

            case "resettime": {
                if (!player.hasPermission("tempfly.admin")) {
                    player.sendMessage(ChatColor.RED + "No permission.");
                    return true;
                }
                if (args.length > 1 && args[1].equalsIgnoreCase("all")) {
                    ftm.resetAll();
                    Bukkit.getOnlinePlayers().forEach(this::checkFly);
                    player.sendMessage(c("&aReset flight time for ALL players."));
                } else {
                    Player target = args.length > 1 ? Bukkit.getPlayerExact(args[1]) : player;
                    if (target == null) {
                        player.sendMessage(ChatColor.RED + "Player not found.");
                        return true;
                    }
                    ftm.resetPlayer(target.getUniqueId());
                    quotaCutoff.remove(target.getUniqueId());
                    checkFly(target);
                    player.sendMessage(c("&aReset flight time for &b" + target.getName() + "&a."));
                }
                return true;
            }

            default:
                player.sendMessage(c("&6=== TempFly Premium ==="));
                player.sendMessage(c("&e/fly &7- Toggle flight"));
                player.sendMessage(c("&e/tempfly checktime [player] &7- Check remaining time"));
                if (player.hasPermission("tempfly.admin")) {
                    player.sendMessage(c("&6/tempfly addtime <player> <time>"));
                    player.sendMessage(c("&6/tempfly resettime <player|all>"));
                    player.sendMessage(c("&6/tempfly reload"));
                }
        }
        return true;
    }

    // ── Events ────────────────────────────────────────────────────────────────

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onEntry(PlayerAreaEnterEvent event) {
        if (!landsEnabled)
            return;
        Player p = event.getLandPlayer().getPlayer();
        if (p != null && !flightDisabledPreference.contains(p.getUniqueId()))
            checkFly(p);
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onLeave(PlayerAreaLeaveEvent event) {
        if (!landsEnabled)
            return;
        Player p = event.getLandPlayer().getPlayer();
        if (p == null)
            return;
        Bukkit.getScheduler().runTaskLater(this, () -> {
            if (p.isOnline())
                checkFly(p);
        }, 1L);
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onTeleport(PlayerTeleportEvent event) {
        Player p = event.getPlayer();
        Bukkit.getScheduler().runTaskLater(this, () -> {
            if (p.isOnline()) checkFly(p);
        }, 1L);
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onWorldChange(PlayerChangedWorldEvent event) {
        checkFly(event.getPlayer());
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onMove(PlayerMoveEvent event) {
        // Only check if moving to a new block to save performance
        if (event.getFrom().getBlockX() == event.getTo().getBlockX() &&
            event.getFrom().getBlockY() == event.getTo().getBlockY() &&
            event.getFrom().getBlockZ() == event.getTo().getBlockZ()) {
            return;
        }
        
        Player p = event.getPlayer();
        // Only verify if they are actively in the flying list, to avoid spam checking everyone
        if (flyingPlayers.contains(p.getUniqueId())) {
            if (!canFlyAt(p)) {
                checkFly(p); // Triggers the cutoff/grace period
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
        ftm.onPlayerQuit(p);
        flyingPlayers.remove(uuid);
        fallProtection.remove(uuid);
        combatLog.remove(uuid);
        quotaCutoff.remove(uuid);
        cancelCountdown(p, true);
    }

    @EventHandler
    public void onFallDamage(EntityDamageEvent event) {
        if (!(event.getEntity() instanceof Player))
            return;
        if (event.getCause() != EntityDamageEvent.DamageCause.FALL)
            return;
        Player p = (Player) event.getEntity();
        if (fallProtection.remove(p.getUniqueId()))
            event.setCancelled(true);
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onCombat(EntityDamageByEntityEvent event) {
        if (!disableInCombat)
            return;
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

    // ── Combat ────────────────────────────────────────────────────────────────

    private void tagCombat(Player p) {
        combatLog.put(p.getUniqueId(), System.currentTimeMillis() + combatDuration * 1000L);
        if (p.getAllowFlight()) {
            disableFly(p);
            p.sendMessage(msgCombat);
            if (playSounds)
                p.playSound(p.getLocation(), Sound.ENTITY_ITEM_BREAK, 1f, 0.5f);
        }
    }

    private boolean isInCombat(Player p) {
        if (!disableInCombat)
            return false;
        Long exp = combatLog.get(p.getUniqueId());
        if (exp != null && System.currentTimeMillis() < exp)
            return true;
        if (Bukkit.getPluginManager().isPluginEnabled("CombatLogX")) {
            try {
                Object clx = Bukkit.getPluginManager().getPlugin("CombatLogX");
                Object mgr = clx.getClass().getMethod("getCombatManager").invoke(clx);
                if ((boolean) mgr.getClass().getMethod("isInCombat", Player.class).invoke(mgr, p))
                    return true;
            } catch (Exception ignored) {
            }
        }
        if (Bukkit.getPluginManager().isPluginEnabled("PvPManager")) {
            try {
                Object pvp = Bukkit.getPluginManager().getPlugin("PvPManager");
                Object handler = pvp.getClass().getMethod("getPlayerHandler").invoke(pvp);
                Object pp = handler.getClass().getMethod("get", Player.class).invoke(handler, p);
                if ((boolean) pp.getClass().getMethod("isInCombat").invoke(pp))
                    return true;
            } catch (Exception ignored) {
            }
        }
        return false;
    }

    // ── Fly permission resolution ──────────────────────────────────────────────

    private boolean isBlacklisted(Player p) {
        return blacklistedWorlds.contains(p.getWorld().getName());
    }

    private boolean canFlyAt(Player p) {
        if (!licenseManager.isValidated() && !p.hasPermission("tempfly.admin"))
            return false;
            
        if (p.hasPermission("tempfly.admin"))
            return true;
        
        // Strict permission check: must have at least one flight permission
        if (!p.hasPermission("tempfly.use") && 
            !p.hasPermission("tempfly.own") && 
            !p.hasPermission("tempfly.others") && 
            !p.hasPermission("tempfly.wilderness")) {
            return false;
        }

        if (landsEnabled)
            return canFlyInLands(p, landsIntegration.getArea(p.getLocation()));
        if (worldguardEnabled)
            return canFlyInWorldGuard(p);
        return p.hasPermission("tempfly.use");
    }

    private boolean canFlyInLands(Player p, Area area) {
        if (area == null)
            return p.hasPermission("tempfly.wilderness");
        boolean own = area.getOwnerUID().equals(p.getUniqueId());
        return own ? (p.hasPermission("tempfly.own") || p.hasPermission("tempfly.use"))
                : (p.hasPermission("tempfly.others") || p.hasPermission("tempfly.use"));
    }

    private boolean canFlyInWorldGuard(Player p) {
        // WorldGuard fallback still requires tempfly.use or wilderness permission
        if (!p.hasPermission("tempfly.use") && !p.hasPermission("tempfly.wilderness"))
            return false;

        if (wgAllowedWorlds.contains(p.getWorld().getName()))
            return true;
        if (p.hasPermission("tempfly.wilderness"))
            return true;
        if (!wgAllowedRegions.isEmpty()) {
            Set<String> standing = getWGRegions(p);
            for (String r : wgAllowedRegions)
                if (standing.contains(r))
                    return true;
        }
        return false;
    }

    @SuppressWarnings("unchecked")
    private Set<String> getWGRegions(Player p) {
        try {
            Class<?> wg = Class.forName("com.sk89q.worldguard.WorldGuard");
            Object inst = wg.getMethod("getInstance").invoke(null);
            Object platform = inst.getClass().getMethod("getPlatform").invoke(inst);
            Object rc = platform.getClass().getMethod("getRegionContainer").invoke(platform);
            Class<?> adapter = Class.forName("com.sk89q.worldguard.bukkit.BukkitAdapter");
            Object wgWorld = adapter.getMethod("adapt", org.bukkit.World.class).invoke(null, p.getWorld());
            Object rm = rc.getClass().getMethod("get", wgWorld.getClass().getInterfaces()[0]).invoke(rc, wgWorld);
            if (rm == null)
                return Collections.emptySet();
            Object wgLoc = adapter.getMethod("adapt", org.bukkit.Location.class).invoke(null, p.getLocation());
            Object query = rm.getClass().getMethod("getApplicableRegions", wgLoc.getClass()).invoke(rm, wgLoc);
            Set<String> ids = new HashSet<>();
            for (Object r : (Iterable<?>) query.getClass().getMethod("getRegions").invoke(query))
                ids.add((String) r.getClass().getMethod("getId").invoke(r));
            return ids;
        } catch (Exception e) {
            return Collections.emptySet();
        }
    }

    // ── Fly state machine ─────────────────────────────────────────────────────

    void checkFly(Player p) {
        if (isBlacklisted(p) || isInCombat(p) || flightDisabledPreference.contains(p.getUniqueId())) {
            cancelCountdown(p, true);
            disableFly(p);
            return;
        }
        if (!ftm.hasTimeRemaining(p)) {
            disableFly(p);
            return;
        }
        if (canFlyAt(p)) {
            cancelCountdown(p, false);
            enableFly(p);
        } else if (flyingPlayers.contains(p.getUniqueId()) && !countdowns.containsKey(p.getUniqueId()))
            startGracePeriod(p);
    }

    private void startGracePeriod(Player player) {
        UUID uuid = player.getUniqueId();
        BukkitTask task = Bukkit.getScheduler().runTaskTimer(this, new Runnable() {
            int left = graceSeconds;

            public void run() {
                if (!player.isOnline()) {
                    cancelCountdown(player, true);
                    return;
                }
                if (left <= 0) {
                    disableFly(player);
                    actionBar(player, msgCutoff);
                    fallProtection.add(uuid);
                    Bukkit.getScheduler().runTaskLater(TempFly.this, () -> fallProtection.remove(uuid),
                            fallProtTimeout * 20L);
                    if (playSounds)
                        player.playSound(player.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1f, 0.5f);
                    cancelCountdown(player, true);
                    return;
                }
                actionBar(player, msgGrace.replace("{seconds}", String.valueOf(left)));
                if (playSounds)
                    player.playSound(player.getLocation(), Sound.UI_BUTTON_CLICK, 0.5f, 1f);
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
                actionBar(p, msgStabilized);
                if (playSounds)
                    p.playSound(p.getLocation(), Sound.ENTITY_ARROW_HIT_PLAYER, 0.5f, 1.5f);
            }
        }
    }

    private void enableFly(Player p) {
        if (!p.getAllowFlight()) {
            p.setAllowFlight(true);
            flyingPlayers.add(p.getUniqueId());
            quotaCutoff.remove(p.getUniqueId());
            ftm.onFlightStart(p);
            if (playSounds)
                p.playSound(p.getLocation(), Sound.ENTITY_BAT_TAKEOFF, 0.8f, 1.2f);
        }
    }

    private void disableFly(Player p) {
        if (p.getAllowFlight()) {
            p.setAllowFlight(false);
            p.setFlying(false);
            flyingPlayers.remove(p.getUniqueId());
            ftm.onFlightStop(p);
            if (playSounds)
                p.playSound(p.getLocation(), Sound.ENTITY_BAT_DEATH, 0.8f, 0.8f);
        }
    }

    // ── Flight tracking task ──────────────────────────────────────────────────

    private void startFlightTrackingTask() {
        new BukkitRunnable() {
            public void run() {
                for (UUID uuid : new HashSet<>(flyingPlayers)) {
                    Player p = Bukkit.getPlayer(uuid);
                    if (p == null || !p.isOnline()) continue;
                    
                    // Only consume time if they are physically flying in the air
                    if (p.isFlying()) {
                        ftm.tick(p);
                        
                        // Check limits if enabled
                        if (ftm.isLimitsEnabled() && ftm.getLimit(p) >= 0) {
                            long remaining = ftm.getRemainingSeconds(p);
                            if (remaining <= 0) {
                                disableFly(p);
                                quotaCutoff.add(uuid);
                                actionBar(p, msgTimeExpired);
                                p.sendMessage(msgTimeExpired);
                            }
                        }
                    }
                }
            }
        }.runTaskTimer(this, 20L, 20L);
    }

    // ── Action bar task ───────────────────────────────────────────────────────

    private void startActionBarTask() {
        actionBarTask = new BukkitRunnable() {
            public void run() {
                if (!showFlightTime)
                    return;
                for (UUID uuid : new HashSet<>(flyingPlayers)) {
                    Player p = Bukkit.getPlayer(uuid);
                    // Only show action bar if they are actively in the air, or just show when enabled?
                    // We stick to the original logic: only show when isFlying is true
                    if (p == null || !p.isOnline() || !p.isFlying())
                        continue;
                    if (countdowns.containsKey(uuid))
                        continue; // grace period has priority

                    if (ftm.isLimitsEnabled() && ftm.getLimit(p) >= 0) {
                        long remaining = ftm.getRemainingSeconds(p);
                        if (remaining > 0) {
                            String msg = remaining <= 300 ? msgTimeLow : msgTimeRemaining;
                            actionBar(p, msg.replace("{remaining}", formatTime(remaining))
                                    .replace("{limit}", formatTime(ftm.getLimit(p))));
                        }
                    } else {
                        long elapsed = ftm.getElapsedSeconds(uuid);
                        actionBar(p, msgTimeElapsed.replace("{time}", formatTime(elapsed)));
                    }
                }
            }
        }.runTaskTimer(this, 20L, 20L);
    }

    // ── Particle task ─────────────────────────────────────────────────────────

    private void startParticleTask() {
        new BukkitRunnable() {
            public void run() {
                if (!showParticles)
                    return;
                for (UUID uuid : new HashSet<>(flyingPlayers)) {
                    Player p = Bukkit.getPlayer(uuid);
                    if (p != null && p.isOnline() && p.isFlying())
                        p.getWorld().spawnParticle(Particle.CLOUD, p.getLocation().add(0, -0.2, 0), 2, 0.1, 0.1, 0.1,
                                0.02);
                }
            }
        }.runTaskTimer(this, 0L, 2L);
    }

    // ── Utilities ─────────────────────────────────────────────────────────────

    private void actionBar(Player p, String msg) {
        p.spigot().sendMessage(ChatMessageType.ACTION_BAR, new TextComponent(msg));
    }

    private String c(String s) {
        return ChatColor.translateAlternateColorCodes('&', s);
    }

    static String formatTime(long totalSec) {
        if (totalSec < 0)
            return "∞";
        long h = totalSec / 3600, m = (totalSec % 3600) / 60, s = totalSec % 60;
        if (h > 0)
            return h + "h " + m + "m " + s + "s";
        if (m > 0)
            return m + "m " + s + "s";
        return s + "s";
    }

    private long parseTime(String input) {
        input = input.toLowerCase().trim();
        if (input.endsWith("h"))
            return Long.parseLong(input.replace("h", "")) * 3600;
        if (input.endsWith("m"))
            return Long.parseLong(input.replace("m", "")) * 60;
        if (input.endsWith("s"))
            return Long.parseLong(input.replace("s", ""));
        return Long.parseLong(input);
    }
}
