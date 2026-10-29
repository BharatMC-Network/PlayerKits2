package net.bharatmc.vote.velocity;

import io.lettuce.core.RedisClient;
import io.lettuce.core.RedisURI;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.api.async.RedisAsyncCommands;
import org.slf4j.Logger;

import java.time.Duration;

/**
 * VoteRedisManager — Pure Redis connection manager for BharatMCVoteVelocity.
 * Connects directly to Redis to publish votes to 'bharatmc:votes:ingest' channel.
 */
public class VoteRedisManager {

    private final BharatMCVoteVelocity plugin;
    private final Logger logger;
    private RedisClient redisClient;
    private StatefulRedisConnection<String, String> connection;
    private RedisAsyncCommands<String, String> asyncCommands;
    private volatile boolean connected = false;

    public VoteRedisManager(BharatMCVoteVelocity plugin, Logger logger) {
        this.plugin = plugin;
        this.logger = logger;
    }

    public synchronized void connect(String host, int port, String password) {
        try {
            RedisURI.Builder builder = RedisURI.builder()
                    .withHost(host)
                    .withPort(port)
                    .withTimeout(Duration.ofSeconds(5));

            if (password != null && !password.isBlank()) {
                builder.withPassword(password.toCharArray());
            }

            this.redisClient = RedisClient.create(builder.build());
            this.connection = redisClient.connect();
            this.asyncCommands = connection.async();
            this.connected = true;
            logger.info("[BharatMCVoteVelocity] ⚡ Redis connected successfully to {}:{}", host, port);
        } catch (Exception e) {
            this.connected = false;
            logger.warn("[BharatMCVoteVelocity] ⚠️ Failed to connect to Redis ({}:{}): {}", host, port, e.getMessage());
        }
    }

    public boolean isConnected() {
        return connected && connection != null && connection.isOpen();
    }

    public void publishVote(String jsonPayload) {
        if (!isConnected()) {
            logger.warn("[BharatMCVoteVelocity] Redis not connected. Attempting reconnection...");
            reconnect();
        }

        if (isConnected()) {
            asyncCommands.publish("bharatmc:votes:ingest", jsonPayload)
                    .thenAccept(receivers -> {
                        logger.info("[BharatMCVoteVelocity] 🚀 Vote published via Redis (channel: bharatmc:votes:ingest, receivers: {})", receivers);
                    })
                    .exceptionally(ex -> {
                        logger.error("[BharatMCVoteVelocity] Failed to publish vote to Redis channel: {}", ex.getMessage());
                        return null;
                    });
        } else {
            logger.error("[BharatMCVoteVelocity] Cannot publish vote via Redis: client is disconnected");
        }
    }

    private synchronized void reconnect() {
        try {
            if (connection != null && connection.isOpen()) return;
            if (redisClient != null) {
                this.connection = redisClient.connect();
                this.asyncCommands = connection.async();
                this.connected = true;
                logger.info("[BharatMCVoteVelocity] Redis reconnected successfully");
            }
        } catch (Exception e) {
            logger.warn("[BharatMCVoteVelocity] Redis reconnection failed: {}", e.getMessage());
        }
    }

    public synchronized void shutdown() {
        try {
            connected = false;
            if (connection != null) {
                connection.close();
            }
            if (redisClient != null) {
                redisClient.shutdown();
            }
            logger.info("[BharatMCVoteVelocity] Redis connection closed");
        } catch (Exception e) {
            logger.error("[BharatMCVoteVelocity] Error shutting down Redis client", e);
        }
    }
}

