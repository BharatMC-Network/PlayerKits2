package com.bharatmc.login.util;

import com.bharatmc.login.BharatLogin;
import com.velocitypowered.api.scheduler.ScheduledTask;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/**
 * A utility to run database operations asynchronously while ensuring they can be 
 * instantly aborted if the player disconnects, preventing memory leaks and zombie tasks.
 */
public class CancellableTask {

    private static final ConcurrentHashMap<UUID, AtomicReference<ScheduledTask>> pendingTasks = new ConcurrentHashMap<>();

    /**
     * Run an async task that is bound to a player's UUID.
     * If a task is already executing for this player, it will return false to prevent DoS via connection exhaustion.
     */
    public static boolean runAsync(BharatLogin plugin, UUID playerUuid, Runnable task) {
        if (plugin.isShuttingDown()) {
            return false;
        }

        AtomicReference<ScheduledTask> holder = new AtomicReference<>();
        if (pendingTasks.putIfAbsent(playerUuid, holder) != null) {
            // Already a pending task active for this player
            return false;
        }

        try {
            ScheduledTask scheduledTask = plugin.getServer().getScheduler().buildTask(plugin, () -> {
                try {
                    if (plugin.isShuttingDown()) return;
                    task.run();
                } finally {
                    // Only remove self if this holder is still the mapped instance for playerUuid
                    pendingTasks.remove(playerUuid, holder);
                }
            }).schedule();

            holder.set(scheduledTask);

            // If player was cancelled/disconnected in the tiny window before holder.set, cancel the task now
            if (!pendingTasks.containsKey(playerUuid) || pendingTasks.get(playerUuid) != holder) {
                try {
                    scheduledTask.cancel();
                } catch (Exception ignored) {}
            }
            return true;
        } catch (Throwable t) {
            pendingTasks.remove(playerUuid, holder);
            throw t;
        }
    }

    /**
     * Cancel a player's pending database task (e.g. called on DisconnectEvent).
     */
    public static void cancelTask(UUID playerUuid) {
        AtomicReference<ScheduledTask> holder = pendingTasks.remove(playerUuid);
        if (holder != null) {
            ScheduledTask task = holder.get();
            if (task != null) {
                try {
                    task.cancel();
                } catch (Exception ignored) {}
            }
        }
    }

    /**
     * Cancel all active cancellable tasks during proxy shutdown.
     */
    public static void cancelAll() {
        for (AtomicReference<ScheduledTask> holder : pendingTasks.values()) {
            if (holder != null) {
                ScheduledTask task = holder.get();
                if (task != null) {
                    try {
                        task.cancel();
                    } catch (Exception ignored) {}
                }
            }
        }
        pendingTasks.clear();
    }
}
