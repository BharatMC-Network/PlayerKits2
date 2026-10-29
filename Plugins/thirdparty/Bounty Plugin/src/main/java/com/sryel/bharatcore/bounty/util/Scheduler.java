package com.sryel.bharatcore.bounty.util;

import com.sryel.bharatcore.bounty.BmcBountyPlugin;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import java.lang.reflect.Method;
import java.util.logging.Level;

/**
 * Utility to support both Folia region-threaded schedulers and Spigot's standard scheduler.
 * Uses reflection dynamically to ensure absolute compatibility and prevent NoClassDefFoundErrors.
 */
public class Scheduler {
    private static final boolean IS_FOLIA = isClassPresent("io.papermc.paper.threadedregions.scheduler.GlobalRegionScheduler");

    private static boolean isClassPresent(String className) {
        try {
            Class.forName(className);
            return true;
        } catch (ClassNotFoundException e) {
            return false;
        }
    }

    public static boolean isFolia() {
        return IS_FOLIA;
    }

    /**
     * Executes a task globally on the next tick.
     */
    public static void runTask(BmcBountyPlugin plugin, Runnable runnable) {
        if (IS_FOLIA) {
            try {
                Object scheduler = Bukkit.class.getMethod("getGlobalRegionScheduler").invoke(null);
                Method execute = scheduler.getClass().getMethod("execute", org.bukkit.plugin.Plugin.class, Runnable.class);
                execute.invoke(scheduler, plugin, runnable);
            } catch (Exception e) {
                plugin.getLogger().log(Level.SEVERE, "Folia global scheduling failed, falling back to Bukkit", e);
                Bukkit.getScheduler().runTask(plugin, runnable);
            }
        } else {
            Bukkit.getScheduler().runTask(plugin, runnable);
        }
    }

    /**
     * Runs a task globally after the specified delay in ticks.
     */
    public static void runTaskLater(BmcBountyPlugin plugin, Runnable runnable, long delayTicks) {
        if (IS_FOLIA) {
            try {
                Object scheduler = Bukkit.class.getMethod("getGlobalRegionScheduler").invoke(null);
                Class<?> consumerClass = Class.forName("java.util.function.Consumer");
                Method runDelayed = scheduler.getClass().getMethod("runDelayed", org.bukkit.plugin.Plugin.class, consumerClass, long.class);
                
                java.util.function.Consumer<?> consumer = task -> runnable.run();
                runDelayed.invoke(scheduler, plugin, consumer, delayTicks);
            } catch (Exception e) {
                plugin.getLogger().log(Level.SEVERE, "Folia delayed global scheduling failed, falling back to Bukkit", e);
                Bukkit.getScheduler().runTaskLater(plugin, runnable, delayTicks);
            }
        } else {
            Bukkit.getScheduler().runTaskLater(plugin, runnable, delayTicks);
        }
    }

    /**
     * Runs a repeating global task. Returns the task object (Integer for Bukkit, ScheduledTask for Folia).
     */
    public static Object runTaskTimer(BmcBountyPlugin plugin, Runnable runnable, long delayTicks, long periodTicks) {
        if (IS_FOLIA) {
            try {
                Object scheduler = Bukkit.class.getMethod("getGlobalRegionScheduler").invoke(null);
                Class<?> consumerClass = Class.forName("java.util.function.Consumer");
                Method runAtFixedRate = scheduler.getClass().getMethod("runAtFixedRate", org.bukkit.plugin.Plugin.class, consumerClass, long.class, long.class);
                
                java.util.function.Consumer<?> consumer = task -> runnable.run();
                return runAtFixedRate.invoke(scheduler, plugin, consumer, delayTicks, periodTicks);
            } catch (Exception e) {
                plugin.getLogger().log(Level.SEVERE, "Folia global timer scheduling failed, falling back to Bukkit", e);
                return Bukkit.getScheduler().scheduleSyncRepeatingTask(plugin, runnable, delayTicks, periodTicks);
            }
        } else {
            return Bukkit.getScheduler().scheduleSyncRepeatingTask(plugin, runnable, delayTicks, periodTicks);
        }
    }

    /**
     * Runs a task on the region thread of the specified entity.
     */
    public static void runTaskForEntity(BmcBountyPlugin plugin, Entity entity, Runnable runnable) {
        if (IS_FOLIA) {
            try {
                Object scheduler = entity.getClass().getMethod("getScheduler").invoke(entity);
                Class<?> consumerClass = Class.forName("java.util.function.Consumer");
                Method run = scheduler.getClass().getMethod("run", org.bukkit.plugin.Plugin.class, consumerClass, Runnable.class);
                java.util.function.Consumer<?> consumer = task -> runnable.run();
                run.invoke(scheduler, plugin, consumer, null);
            } catch (Exception e) {
                plugin.getLogger().log(Level.SEVERE, "Folia entity scheduling failed, falling back to Bukkit", e);
                Bukkit.getScheduler().runTask(plugin, runnable);
            }
        } else {
            Bukkit.getScheduler().runTask(plugin, runnable);
        }
    }

    /**
     * Runs a task asynchronously.
     */
    public static void runTaskAsync(BmcBountyPlugin plugin, Runnable runnable) {
        if (IS_FOLIA) {
            try {
                Object scheduler = Bukkit.class.getMethod("getAsyncScheduler").invoke(null);
                Class<?> consumerClass = Class.forName("java.util.function.Consumer");
                Method runNow = scheduler.getClass().getMethod("runNow", org.bukkit.plugin.Plugin.class, consumerClass);
                java.util.function.Consumer<?> consumer = task -> runnable.run();
                runNow.invoke(scheduler, plugin, consumer);
            } catch (Exception e) {
                plugin.getLogger().log(Level.SEVERE, "Folia async scheduling failed, falling back to Bukkit", e);
                Bukkit.getScheduler().runTaskAsynchronously(plugin, runnable);
            }
        } else {
            Bukkit.getScheduler().runTaskAsynchronously(plugin, runnable);
        }
    }

    /**
     * Cancels a scheduled repeating/delayed task.
     */
    public static void cancelTask(Object taskObj) {
        if (taskObj == null) {
            return;
        }
        if (taskObj instanceof Integer spigotId) {
            if (spigotId != -1) {
                Bukkit.getScheduler().cancelTask(spigotId);
            }
        } else {
            try {
                taskObj.getClass().getMethod("cancel").invoke(taskObj);
            } catch (Exception e) {
                // ignore
            }
        }
    }
}
