package net.bharatmc.sync.util;

import net.bharatmc.sync.BharatSync;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * Modern Thread Management using Java 21 Virtual Threads
 * Provides extremely lightweight threading for I/O bound tasks.
 */
public class ThreadManager {

    private final BharatSync plugin;
    private final ExecutorService virtualExecutor;
    private final ScheduledExecutorService scheduler;

    public ThreadManager(BharatSync plugin) {
        this.plugin = plugin;
        
        // Using Java 21 Virtual Threads - optimized for high-volume I/O
        this.virtualExecutor = Executors.newVirtualThreadPerTaskExecutor();
        
        // Standard scheduler for timed tasks
        this.scheduler = Executors.newSingleThreadScheduledExecutor(r -> {
            Thread t = new Thread(r, "BharatSync-Scheduler");
            t.setDaemon(true);
            return t;
        });
    }

    /**
     * Run a task asynchronously using a virtual thread
     */
    public void runAsync(Runnable task) {
        virtualExecutor.submit(task);
    }

    /**
     * Run a task with a delay
     */
    public void schedule(Runnable task, long delay, TimeUnit unit) {
        scheduler.schedule(task, delay, unit);
    }

    /**
     * Shutdown all executors
     */
    public void shutdown() {
        virtualExecutor.shutdown();
        scheduler.shutdown();
        try {
            if (!virtualExecutor.awaitTermination(5, TimeUnit.SECONDS)) {
                virtualExecutor.shutdownNow();
            }
            if (!scheduler.awaitTermination(5, TimeUnit.SECONDS)) {
                scheduler.shutdownNow();
            }
        } catch (InterruptedException e) {
            virtualExecutor.shutdownNow();
            scheduler.shutdownNow();
        }
    }
}
