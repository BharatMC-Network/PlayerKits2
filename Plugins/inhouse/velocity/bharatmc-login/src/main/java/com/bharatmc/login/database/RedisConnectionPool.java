package com.bharatmc.login.database;

import java.time.Duration;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;

/**
 * High-performance, zero-dependency thread-safe connection pool for Lettuce Redis connections.
 * Completely eliminates any dependency on Apache Commons Pool2, avoiding all Velocity / Pterodactyl
 * class loader issues on modern Java runtimes (Java 21 / 25).
 *
 * @param <T> Connection type (e.g. StatefulRedisConnection)
 */
public class RedisConnectionPool<T extends io.lettuce.core.api.StatefulConnection<?, ?>> implements AutoCloseable {

    private final Supplier<T> connectionFactory;
    private final int maxTotal;
    private final Duration maxWait;
    private final BlockingQueue<T> available;
    private final AtomicInteger createdCount = new AtomicInteger(0);
    private volatile boolean closed = false;

    public RedisConnectionPool(Supplier<T> connectionFactory, int maxTotal, Duration maxWait) {
        this.connectionFactory = connectionFactory;
        this.maxTotal = Math.max(1, maxTotal);
        this.maxWait = maxWait != null ? maxWait : Duration.ofSeconds(5);
        this.available = new ArrayBlockingQueue<>(this.maxTotal);
    }

    /**
     * Borrows a connection from the pool.
     * Reuses an active idle connection, creates a new one up to maxTotal, or waits up to maxWait.
     */
    public T borrowObject() throws Exception {
        if (closed) {
            throw new IllegalStateException("RedisConnectionPool is closed");
        }

        // 1. Fast path: try to grab an existing idle connection
        T conn;
        while ((conn = available.poll()) != null) {
            if (conn.isOpen()) {
                return conn;
            }
            // Stale or dead connection: discard and decrement
            try {
                conn.close();
            } catch (Exception ignored) {}
            createdCount.decrementAndGet();
        }

        // 2. Can we create a new connection without exceeding maxTotal?
        while (true) {
            int current = createdCount.get();
            if (current < maxTotal) {
                if (createdCount.compareAndSet(current, current + 1)) {
                    try {
                        return connectionFactory.get();
                    } catch (Throwable t) {
                        createdCount.decrementAndGet();
                        if (t instanceof Exception) throw (Exception) t;
                        throw new RuntimeException("Failed to establish Redis connection", t);
                    }
                }
            } else {
                break;
            }
        }

        // 3. Pool is at capacity: wait for a connection to be returned
        long waitMillis = Math.max(100, maxWait.toMillis());
        long deadline = System.currentTimeMillis() + waitMillis;
        while (System.currentTimeMillis() < deadline) {
            long remaining = Math.max(10, deadline - System.currentTimeMillis());
            conn = available.poll(remaining, TimeUnit.MILLISECONDS);
            if (conn != null) {
                if (conn.isOpen()) {
                    return conn;
                }
                try {
                    conn.close();
                } catch (Exception ignored) {}
                createdCount.decrementAndGet();
            }
        }

        throw new RuntimeException("Redis connection pool exhausted (timeout=" + waitMillis + "ms, active=" + getNumActive() + "/" + maxTotal + ")");
    }

    /**
     * Returns a borrowed connection back to the pool.
     */
    public void returnObject(T conn) {
        if (conn == null) return;
        if (closed || !conn.isOpen() || !available.offer(conn)) {
            // Pool closed, dead connection, or pool full: safely close the connection
            try {
                conn.close();
            } catch (Exception ignored) {}
            createdCount.decrementAndGet();
        }
    }

    public int getNumActive() {
        return Math.max(0, createdCount.get() - available.size());
    }

    public int getMaxTotal() {
        return maxTotal;
    }

    public boolean isClosed() {
        return closed;
    }

    @Override
    public void close() {
        this.closed = true;
        T conn;
        while ((conn = available.poll()) != null) {
            try {
                conn.close();
            } catch (Exception ignored) {}
            createdCount.decrementAndGet();
        }
    }
}
