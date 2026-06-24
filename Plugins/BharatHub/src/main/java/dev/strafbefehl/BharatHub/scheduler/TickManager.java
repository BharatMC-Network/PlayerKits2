package dev.strafbefehl.BharatHub.scheduler;

import dev.strafbefehl.BharatHub.DeluxeHubPlugin;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/**
 * Central scheduler for all plugin operations.
 * Replaces multiple runTaskTimer instances with a single efficient scheduler.
 * All modules that need periodic updates should implement TickListener.
 */
public class TickManager {

    private final DeluxeHubPlugin plugin;
    private final Set<TickListener> listeners = new LinkedHashSet<>();
    private final Map<String, Integer> lastTickRun = new HashMap<>();
    private int currentTick = 0;
    private int taskId = -1;

    public TickManager(DeluxeHubPlugin plugin) {
        this.plugin = plugin;
    }

    /**
     * Start the central tick manager. This runs every 1 tick (50ms).
     */
    public void start() {
        if (taskId != -1)
            return; // Already running

        taskId = new BukkitRunnable() {
            @Override
            public void run() {
                tick();
            }
        }.runTaskTimer(plugin, 0L, 1L).getTaskId();

        Bukkit.getLogger().info("TickManager started (1-tick precision)");
    }

    /**
     * Stop the central tick manager.
     */
    public void stop() {
        if (taskId != -1) {
            Bukkit.getScheduler().cancelTask(taskId);
            taskId = -1;
        }
        listeners.clear();
        Bukkit.getLogger().info("TickManager stopped");
    }

    /**
     * Register a listener for tick events.
     *
     * @param listener The listener to register
     */
    public void registerListener(TickListener listener) {
        listeners.add(listener);
    }

    /**
     * Unregister a listener from tick events.
     *
     * @param listener The listener to unregister
     */
    public void unregisterListener(TickListener listener) {
        listeners.remove(listener);
    }

    /**
     * Called every server tick (50ms)
     */
    private void tick() {
        currentTick++;

        // Call all registered listeners
        for (TickListener listener : listeners) {
            try {
                listener.onTick(currentTick);
            } catch (Exception e) {
                Bukkit.getLogger().severe("Error in TickListener " + listener.getClass().getSimpleName());
                e.printStackTrace();
            }
        }
    }

    /**
     * Check if a task should run at this tick interval.
     * Usage: if (tickManager.shouldRun("taskName", 20)) { ... }
     * This will return true every 20 ticks (1 second).
     *
     * @param taskName     The unique name of the task
     * @param tickInterval The interval in server ticks (1 tick = 50ms, 20 ticks = 1
     *                     second)
     * @return true if this task should run now
     */
    public boolean shouldRun(String taskName, int tickInterval) {
        int lastRun = lastTickRun.getOrDefault(taskName, -tickInterval);
        if (currentTick - lastRun >= tickInterval) {
            lastTickRun.put(taskName, currentTick);
            return true;
        }
        return false;
    }

    /**
     * Get the current tick count.
     *
     * @return The current tick
     */
    public int getCurrentTick() {
        return currentTick;
    }

    /**
     * Interface for listening to tick events.
     */
    public interface TickListener {
        void onTick(int currentTick);
    }
}

