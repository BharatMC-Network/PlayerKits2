package com.sryel.bharatcore.utils;

import com.sryel.bharatcore.BharatCore;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;


public class SchedulerUtil {

    /**
     * Unified task interface for both Paper and Folia.
     */
    /**
     * Executes a task asynchronously. Works on both standard Paper and Folia.
     */
    public static void runAsync(Runnable runnable) {
        if (BharatCore.isFolia()) {
            Bukkit.getAsyncScheduler().runNow(BharatCore.getInstance(), task -> runnable.run());
        } else {
            Bukkit.getScheduler().runTaskAsynchronously(BharatCore.getInstance(), runnable);
        }
    }

    /**
     * Executes a task asynchronously as a timer.
     */
    public static BCTask runAsyncTimer(Runnable runnable, long delayTicks, long periodTicks) {
        if (BharatCore.isFolia()) {
            io.papermc.paper.threadedregions.scheduler.ScheduledTask task = Bukkit.getAsyncScheduler().runAtFixedRate(
                BharatCore.getInstance(),
                t -> runnable.run(),
                Math.max(1, delayTicks) * 50L,
                periodTicks * 50L,
                java.util.concurrent.TimeUnit.MILLISECONDS
            );
            return task::cancel;
        } else {
            org.bukkit.scheduler.BukkitTask task = Bukkit.getScheduler().runTaskTimerAsynchronously(BharatCore.getInstance(), runnable, delayTicks, periodTicks);
            return task::cancel;
        }
    }

    /**
     * Executes a task on the main thread (Global Region on Folia).
     */
    public static void runSync(Runnable runnable) {
        if (BharatCore.isFolia()) {
            Bukkit.getGlobalRegionScheduler().run(BharatCore.getInstance(), task -> runnable.run());
        } else {
            Bukkit.getScheduler().runTask(BharatCore.getInstance(), runnable);
        }
    }

    /**
     * Executes a task globally after a delay.
     */
    public static BCTask runGlobalDelayed(Runnable runnable, long delayTicks) {
        if (BharatCore.isFolia()) {
            io.papermc.paper.threadedregions.scheduler.ScheduledTask task = Bukkit.getGlobalRegionScheduler().runDelayed(BharatCore.getInstance(), t -> runnable.run(), Math.max(1, delayTicks));
            return task::cancel;
        } else {
            org.bukkit.scheduler.BukkitTask task = Bukkit.getScheduler().runTaskLater(BharatCore.getInstance(), runnable, delayTicks);
            return task::cancel;
        }
    }

    /**
     * Executes a task globally. Useful for server-wide actions (not entity-specific).
     */
    public static void runGlobalTask(Runnable runnable) {
        runSync(runnable);
    }

    /**
     * Executes a task globally as a timer.
     */
    public static BCTask runGlobalTimer(Runnable runnable, long delayTicks, long periodTicks) {
        if (BharatCore.isFolia()) {
            io.papermc.paper.threadedregions.scheduler.ScheduledTask task = Bukkit.getGlobalRegionScheduler().runAtFixedRate(BharatCore.getInstance(), t -> runnable.run(), Math.max(1, delayTicks), periodTicks);
            return task::cancel;
        } else {
            org.bukkit.scheduler.BukkitTask task = Bukkit.getScheduler().runTaskTimer(BharatCore.getInstance(), runnable, delayTicks, periodTicks);
            return task::cancel;
        }
    }

    /**
     * Executes a task on an entity's scheduler. Returns the task object for cancellation.
     */
    public static BCTask runEntityTimer(Entity entity, Runnable runnable, long delayTicks, long periodTicks) {
        if (BharatCore.isFolia()) {
            io.papermc.paper.threadedregions.scheduler.ScheduledTask task = entity.getScheduler().runAtFixedRate(BharatCore.getInstance(), t -> runnable.run(), null, Math.max(1, delayTicks), periodTicks);
            return task::cancel;
        } else {
            org.bukkit.scheduler.BukkitTask task = Bukkit.getScheduler().runTaskTimer(BharatCore.getInstance(), runnable, delayTicks, periodTicks);
            return task::cancel;
        }
    }

    /**
     * Executes a task on an entity's scheduler once after a delay.
     */
    public static BCTask runEntityDelayed(Entity entity, Runnable runnable, long delayTicks) {
        if (BharatCore.isFolia()) {
            io.papermc.paper.threadedregions.scheduler.ScheduledTask task = entity.getScheduler().runDelayed(BharatCore.getInstance(), t -> runnable.run(), null, Math.max(1, delayTicks));
            return task::cancel;
        } else {
            org.bukkit.scheduler.BukkitTask task = Bukkit.getScheduler().runTaskLater(BharatCore.getInstance(), runnable, delayTicks);
            return task::cancel;
        }
    }

    /**
     * Executes a task on an entity's scheduler as soon as possible.
     */
    public static void runEntityTask(Entity entity, Runnable runnable) {
        if (BharatCore.isFolia()) {
            entity.getScheduler().run(BharatCore.getInstance(), task -> runnable.run(), null);
        } else {
            Bukkit.getScheduler().runTask(BharatCore.getInstance(), runnable);
        }
    }

    /**
     * Specialized task for Team Home teleportation with warmup.
     */
    public static class TeamHomeTask {
        private final org.bukkit.entity.Player player;
        private final org.bukkit.Location target;
        private org.bukkit.Location startLoc;
        private int remaining;
        private int secondsPassed = 0;
        private BCTask task;

        public TeamHomeTask(org.bukkit.entity.Player player, org.bukkit.Location target, org.bukkit.Location startLoc, int warmupSeconds) {
            this.player = player;
            this.target = target;
            this.startLoc = startLoc;
            this.remaining = warmupSeconds;
        }

        public void start() {
            if (remaining <= 0) {
                teleport();
                return;
            }

            player.sendActionBar(CC.parseMixed("<#00fbff>Teleporting in <white>" + remaining + "s<#00fbff>... Don't move!"));
            
            task = runGlobalTimer(() -> {
                if (!player.isOnline()) {
                    cancel();
                    return;
                }

                secondsPassed++;

                // Movement Grace Period: 2 seconds
                if (secondsPassed <= 2) {
                    // Update startLoc during grace period to allow stopping
                    startLoc = player.getLocation().clone();
                } else {
                    // Strict Move Check
                    if (player.getLocation().distanceSquared(startLoc) > 0.25) {
                        player.sendActionBar(CC.parseMixed("<error>✖ Teleportation Cancelled (Movement)"));
                        cancel();
                        return;
                    }
                }

                remaining--;
                if (remaining <= 0) {
                    teleport();
                    cancel();
                } else {
                    player.sendActionBar(CC.parseMixed("<#00fbff>Teleporting in: <white>" + remaining + "s"));
                }
            }, 20L, 20L);
        }

        private void teleport() {
            runEntityTask(player, () -> {
                player.teleport(target);
                player.sendActionBar(CC.parseMixed("<#00fbff>✔ Teleported to team home!"));
                player.playSound(player.getLocation(), org.bukkit.Sound.ENTITY_ENDERMAN_TELEPORT, 1f, 1f);
            });
        }

        private void cancel() {
            if (task != null) task.cancel();
        }
    }

    /**
     * Safely refreshes the player's command tree.
     * Uses reflection to maintain compatibility across various Spigot/Paper versions.
     */
    public static void syncCommands(org.bukkit.entity.Player player) {
        try {
            java.lang.reflect.Method m = player.getClass().getMethod("updateCommands");
            m.invoke(player);
        } catch (Exception ignored) {}
    }
}

