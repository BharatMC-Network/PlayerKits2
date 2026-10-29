package net.bharatmc.sync.util;

import net.bharatmc.sync.BharatSync;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Utility to handle debounced, asynchronous saving of configuration files
 * to prevent disk I/O bottlenecks.
 */
public class AsyncSaver {

    private final BharatSync plugin;
    private final Map<String, SaveTask> pendingSaves = new ConcurrentHashMap<>();
    private static final long DEBOUNCE_DELAY_TICKS = 100L; // 5 seconds

    public AsyncSaver(BharatSync plugin) {
        this.plugin = plugin;
    }

    /**
     * Schedule a save for a configuration file.
     * If a save is already scheduled, it will be delayed (debounced).
     */
    public void scheduleSave(String identifier, FileConfiguration config, File file) {
        SaveTask task = pendingSaves.computeIfAbsent(identifier, k -> new SaveTask(identifier, config, file));
        task.schedule();
    }

    /**
     * Force a save of all pending configurations (e.g., on plugin disable).
     */
    public void flushAll() {
        for (SaveTask task : pendingSaves.values()) {
            task.saveNow();
        }
        pendingSaves.clear();
    }

    private class SaveTask {
        private final String identifier;
        private final FileConfiguration config;
        private final File file;
        private final AtomicBoolean isScheduled = new AtomicBoolean(false);
        private com.tcoded.folialib.wrapper.task.WrappedTask foliaTask = null;

        public SaveTask(String identifier, FileConfiguration config, File file) {
            this.identifier = identifier;
            this.config = config;
            this.file = file;
        }

        public void schedule() {
            if (isScheduled.getAndSet(true)) {
                // Already scheduled, cancel the old one if it's still pending
                if (foliaTask != null && !foliaTask.isCancelled()) {
                    foliaTask.cancel();
                }
            }

            foliaTask = plugin.getFoliaLib().getImpl().runLaterAsync(() -> {
                saveNow();
                isScheduled.set(false);
                pendingSaves.remove(identifier);
            }, DEBOUNCE_DELAY_TICKS);
        }

        public void saveNow() {
            long startTime = System.currentTimeMillis();
            try {
                config.save(file);
                long duration = System.currentTimeMillis() - startTime;
                if (duration > 50) { // Log if save takes longer than 50ms
                    plugin.getDebugLogger().performance("Disk Save (" + file.getName() + ")", duration);
                }
            } catch (IOException e) {
                plugin.getLogger().severe("❌ Could not save " + file.getName() + ": " + e.getMessage());
            }
        }
    }
}

