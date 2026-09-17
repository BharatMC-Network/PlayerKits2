package com.bharatmc.login.util;

import com.bharatmc.login.BharatLogin;
import com.velocitypowered.api.scheduler.ScheduledTask;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * A utility to run database operations asynchronously while ensuring they can be 
 * instantly aborted if the player disconnects, preventing memory leaks and zombie tasks.
 */
public class CancellableTask {

    private static final ConcurrentHashMap<UUID, ScheduledTask> pendingTasks = new ConcurrentHashMap<>();

    /**
     * Run an async task that is bound to a player's UUID.
     * If a task is already executing for this player, it will return false to prevent DoS via connection exhaustion.
     */
    public static boolean runAsync(BharatLogin plugin, UUID playerUuid, Runnable task) {
        if (plugin.isShuttingDown() || pendingTasks.containsKey(playerUuid)) {
            return false;
        }

        ScheduledTask scheduledTask = plugin.getServer().getScheduler().buildTask(plugin, () -> {
            try {
                if (plugin.isShuttingDown()) return;
                task.run();
            } finally {
                // Remove self when done
                pendingTasks.remove(playerUuid);
            }
        }).schedule();

        pendingTasks.put(playerUuid, scheduledTask);
        return true;
    }

    /**
     * Cancel a player's pending database task (e.g. called on DisconnectEvent).
     */
    public static void cancelTask(UUID playerUuid) {
        ScheduledTask task = pendingTasks.remove(playerUuid);
        if (task != null && task.status() == com.velocitypowered.api.scheduler.TaskStatus.SCHEDULED) {
            try {
                task.cancel();
            } catch (Exception ignored) {}
        }
    }

    /**
     * Cancel all active cancellable tasks during proxy shutdown.
     */
    public static void cancelAll() {
        for (ScheduledTask task : pendingTasks.values()) {
            if (task != null && task.status() == com.velocitypowered.api.scheduler.TaskStatus.SCHEDULED) {
                try {
                    task.cancel();
                } catch (Exception ignored) {}
            }
        }
        pendingTasks.clear();
    }
}
