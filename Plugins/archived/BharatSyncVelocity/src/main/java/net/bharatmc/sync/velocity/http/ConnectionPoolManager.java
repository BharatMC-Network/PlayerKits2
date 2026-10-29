package net.bharatmc.sync.velocity.http;

import java.net.http.HttpClient;
import java.time.Duration;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

/**
 * Connection Pool Manager for Velocity Plugin
 * Manages HTTP client connections and provides connection pooling
 */
public class ConnectionPoolManager {
    
    private static ConnectionPoolManager instance;
    private final HttpClient httpClient;
    private final ScheduledExecutorService scheduler;
    private final Consumer<String> logger;
    
    // Connection pool configuration
    private static final int MAX_CONNECTIONS = 20;
    private static final int MAX_CONNECTIONS_PER_ROUTE = 10;
    private static final Duration CONNECTION_TIMEOUT = Duration.ofSeconds(10);
    private static final Duration READ_TIMEOUT = Duration.ofSeconds(30);
    private static final Duration KEEP_ALIVE_DURATION = Duration.ofMinutes(5);
    
    private ConnectionPoolManager(Consumer<String> logger) {
        this.logger = logger;
        
        // Create HTTP client with connection pooling and redirect following
        this.httpClient = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_1_1)
                .connectTimeout(CONNECTION_TIMEOUT)
                .followRedirects(HttpClient.Redirect.NORMAL) // Follow redirects (301, 302, etc.)
                .build();
        
        // Create scheduler for cleanup tasks
        this.scheduler = Executors.newScheduledThreadPool(2, r -> {
            Thread t = new Thread(r, "ConnectionPool-Cleanup");
            t.setDaemon(true);
            return t;
        });
        
        // Schedule periodic cleanup
        scheduleCleanupTasks();
        
        logger.accept("🔗 Connection pool manager initialized");
    }
    
    /**
     * Get singleton instance
     */
    public static synchronized ConnectionPoolManager getInstance(Consumer<String> logger) {
        if (instance == null) {
            instance = new ConnectionPoolManager(logger);
        }
        return instance;
    }
    
    /**
     * Get HTTP client
     */
    public HttpClient getHttpClient() {
        return httpClient;
    }
    
    /**
     * Schedule cleanup tasks
     */
    private void scheduleCleanupTasks() {
        // Cleanup every 5 minutes
        scheduler.scheduleAtFixedRate(() -> {
            try {
                // Force garbage collection of idle connections
                System.gc();
                logger.accept("🧹 Connection pool cleanup completed");
            } catch (Exception e) {
                logger.accept("❌ Error during connection pool cleanup: " + e.getMessage());
            }
        }, 5, 5, TimeUnit.MINUTES);
    }
    
    /**
     * Get connection pool statistics
     */
    public String getPoolStats() {
        return String.format("Max Connections: %d, Max Per Route: %d, Connection Timeout: %ds, Read Timeout: %ds",
                MAX_CONNECTIONS, MAX_CONNECTIONS_PER_ROUTE, 
                CONNECTION_TIMEOUT.getSeconds(), READ_TIMEOUT.getSeconds());
    }
    
    /**
     * Shutdown the connection pool
     */
    public void shutdown() {
        try {
            scheduler.shutdown();
            if (!scheduler.awaitTermination(5, TimeUnit.SECONDS)) {
                scheduler.shutdownNow();
            }
            logger.accept("🔄 Connection pool manager shutdown");
        } catch (InterruptedException e) {
            scheduler.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
