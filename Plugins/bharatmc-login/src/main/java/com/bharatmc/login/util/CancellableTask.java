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
     * If the player disconnects, you can cancel it via cancelTask(uuid).
     */
    public static void runAsync(BharatLogin plugin, UUID playerUuid, Runnable task) {
        // Cancel any existing task for this player to prevent spam abuse
        cancelTask(playerUuid);

        ScheduledTask scheduledTask = plugin.getServer().getScheduler().buildTask(plugin, () -> {
            try {
                task.run();
            } finally {
                // Remove self when done
                pendingTasks.remove(playerUuid);
            }
        }).schedule();

        pendingTasks.put(playerUuid, scheduledTask);
    }

    /**
     * Cancel a player's pending database task (e.g. called on DisconnectEvent).
     */
    public static void cancelTask(UUID playerUuid) {
        ScheduledTask task = pendingTasks.remove(playerUuid);
        if (task != null && task.status() == com.velocitypowered.api.scheduler.TaskStatus.SCHEDULED) {
            task.cancel();
        }
    }
}
