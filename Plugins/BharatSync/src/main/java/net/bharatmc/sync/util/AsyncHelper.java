package net.bharatmc.sync.util;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.ForkJoinPool;
import java.util.function.Supplier;

/**
 * Platform-agnostic async utility.
 * Uses ForkJoinPool.commonPool() so it works on Spigot, Paper, Purpur AND Folia
 * without touching any server scheduler — meaning ZERO main-thread blocking.
 *
 * Usage:
 *   AsyncHelper.run(() -> apiClient.get("/endpoint"))
 *              .thenAccept(response -> cache.put(key, response));
 */
public final class AsyncHelper {

    private static final Executor POOL = ForkJoinPool.commonPool();

    private AsyncHelper() {}

    /** Run a blocking task on the common pool and return a CompletableFuture<T>. */
    public static <T> CompletableFuture<T> supply(Supplier<T> task) {
        return CompletableFuture.supplyAsync(task, POOL);
    }

    /** Run a fire-and-forget task on the common pool. */
    public static CompletableFuture<Void> run(Runnable task) {
        return CompletableFuture.runAsync(task, POOL);
    }
}
