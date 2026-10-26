package net.bharatmc.social.redis;

import io.lettuce.core.RedisClient;
import io.lettuce.core.RedisURI;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.api.sync.RedisCommands;
import io.lettuce.core.support.ConnectionPoolSupport;
import net.bharatmc.social.config.SocialConfig;
import org.apache.commons.pool2.impl.GenericObjectPool;
import org.apache.commons.pool2.impl.GenericObjectPoolConfig;
import org.slf4j.Logger;

import java.time.Duration;

/**
 * Phase 2A — Redis connection manager for BharatMCSocial Velocity plugin.
 *
 * Provides:
 *  - A pooled synchronous connection for XADD / metadata lookups (future use).
 *  - A dedicated connection for XREADGROUP stream consumption (SocialStreamConsumer).
 *  - Graceful shutdown with pool draining.
 *
 * Uses Lettuce 6.3.2 + commons-pool2 2.12.0 (both shaded into the JAR).
 *
 * Thread safety: pool.borrowObject / returnObject is thread-safe by design.
 */
public class SocialRedisManager {

    private final Logger logger;
    private final SocialConfig config;

    private RedisClient redisClient;
    private GenericObjectPool<StatefulRedisConnection<String, String>> pool;

    // Dedicated single connection for the stream consumer thread (not pooled)
    private StatefulRedisConnection<String, String> consumerConnection;
    private io.lettuce.core.pubsub.StatefulRedisPubSubConnection<String, String> pubSubConnection;

    private volatile boolean closed = false;

    public SocialRedisManager(SocialConfig config, Logger logger) {
        this.config = config;
        this.logger = logger;
    }

    /**
     * Establishes the Redis client and connection pool.
     * Must be called once during plugin initialization (sync, on Velocity main thread).
     *
     * @throws Exception if connection cannot be established
     */
    public void connect() throws Exception {
        RedisURI.Builder builder = RedisURI.builder()
                .withHost(config.getRedisHost())
                .withPort(config.getRedisPort())
                .withTimeout(Duration.ofSeconds(5));

        String password = config.getRedisPassword();
        if (password != null && !password.isBlank()) {
            builder.withPassword(password.toCharArray());
        }
        RedisURI uri = builder.build();

        this.redisClient = RedisClient.create(uri);

        // Connection pool for general-purpose commands
        GenericObjectPoolConfig<StatefulRedisConnection<String, String>> poolConfig = new GenericObjectPoolConfig<>();
        poolConfig.setMaxTotal(config.getRedisPoolMax());
        poolConfig.setMinIdle(config.getRedisPoolMinIdle());
        poolConfig.setMaxIdle(config.getRedisPoolMax());
        poolConfig.setTestOnBorrow(true);
        poolConfig.setTestWhileIdle(true);
        poolConfig.setBlockWhenExhausted(true);
        poolConfig.setMaxWait(Duration.ofSeconds(3));

        this.pool = ConnectionPoolSupport.createGenericObjectPool(
                () -> redisClient.connect(),
                poolConfig
        );

        // Dedicated connection for the stream consumer thread
        this.consumerConnection = redisClient.connect();

        // Dedicated Pub/Sub connection for instant events (account link notifications, etc.)
        try {
            this.pubSubConnection = redisClient.connectPubSub();
            pubSubConnection.addListener(new io.lettuce.core.pubsub.RedisPubSubAdapter<>() {
                @Override
                public void message(String channel, String message) {
                    if ("bmc:discord:linked".equals(channel)) {
                        try {
                            com.google.gson.JsonObject json = com.google.gson.JsonParser.parseString(message).getAsJsonObject();
                            String username = json.has("username") ? json.get("username").getAsString() : null;
                            String discordTag = json.has("discordUsername") ? json.get("discordUsername").getAsString() : "Discord";
                            if (username != null) {
                                // Find player on velocity and notify them
                                net.bharatmc.social.BharatMCSocial.getInstance().getServer().getPlayer(username).ifPresent(p -> {
                                    p.sendMessage(net.kyori.adventure.text.Component.text()
                                        .append(net.kyori.adventure.text.Component.text("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n", net.kyori.adventure.text.format.NamedTextColor.DARK_GRAY))
                                        .append(net.kyori.adventure.text.Component.text("🎉 Account Successfully Linked!\n", net.kyori.adventure.text.format.NamedTextColor.GREEN, net.kyori.adventure.text.format.TextDecoration.BOLD))
                                        .append(net.kyori.adventure.text.Component.text("Your account is now linked with Discord: ", net.kyori.adventure.text.format.NamedTextColor.WHITE))
                                        .append(net.kyori.adventure.text.Component.text(discordTag, net.kyori.adventure.text.format.NamedTextColor.AQUA, net.kyori.adventure.text.format.TextDecoration.BOLD))
                                        .append(net.kyori.adventure.text.Component.text("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n", net.kyori.adventure.text.format.NamedTextColor.DARK_GRAY))
                                        .build()
                                    );
                                });
                            }
                        } catch (Exception e) {
                            logger.warn("[SocialRedisManager] Failed to parse PubSub message: {}", e.getMessage());
                        }
                    }
                }
            });
            pubSubConnection.sync().subscribe("bmc:discord:linked");
            logger.info("[SocialRedisManager] 📡 Subscribed to PubSub channel: bmc:discord:linked");
        } catch (Exception e) {
            logger.warn("[SocialRedisManager] Failed to initialize PubSub: {}", e.getMessage());
        }

        logger.info("[SocialRedisManager] ✅ Connected to Redis {}:{} (proxy-id: {})",
                config.getRedisHost(), config.getRedisPort(), config.getRedisProxyId());
    }

    /**
     * Ensures the grp:velocity consumer group exists on the stream.
     * Safe to call on restart (BUSYGROUP error is silently ignored).
     */
    public void ensureConsumerGroupExists() {
        withConnection(cmds -> {
            try {
                // Lettuce 6: xgroupCreate(XReadArgs.StreamOffset, String groupName, XGroupCreateArgs)
                cmds.xgroupCreate(
                        io.lettuce.core.XReadArgs.StreamOffset.from(config.getRedisStreamKey(), "0"),
                        config.getRedisConsumerGroup(),
                        io.lettuce.core.XGroupCreateArgs.Builder.mkstream()
                );
                logger.info("[SocialRedisManager] ✅ Consumer group '{}' created on '{}'",
                        config.getRedisConsumerGroup(), config.getRedisStreamKey());
            } catch (Exception e) {
                if (e.getMessage() != null && e.getMessage().contains("BUSYGROUP")) {
                    logger.info("[SocialRedisManager] ℹ️ Consumer group '{}' already exists",
                            config.getRedisConsumerGroup());
                } else {
                    logger.error("[SocialRedisManager] ❌ Failed to create consumer group: {}", e.getMessage());
                }
            }
            return null;
        });
    }

    /**
     * Borrow a connection from the pool, execute a function, and return it.
     * Callers must NOT store the connection — it must be used and released in the same call.
     */
    public <T> T withConnection(java.util.function.Function<RedisCommands<String, String>, T> action) {
        if (closed) throw new IllegalStateException("SocialRedisManager is closed");
        StatefulRedisConnection<String, String> conn = null;
        try {
            conn = pool.borrowObject();
            return action.apply(conn.sync());
        } catch (Exception e) {
            logger.error("[SocialRedisManager] Redis command error: {}", e.getMessage());
            throw new RuntimeException("Redis command failed", e);
        } finally {
            if (conn != null) {
                try { pool.returnObject(conn); } catch (Exception ignored) {}
            }
        }
    }

    /**
     * Returns the dedicated consumer connection for XREADGROUP use by SocialStreamConsumer.
     * This connection must NOT be closed by the caller — it is managed by this class.
     */
    public StatefulRedisConnection<String, String> getConsumerConnection() {
        return consumerConnection;
    }

    /**
     * Graceful shutdown: drains pool, closes dedicated consumer connection, shuts down client.
     */
    public void shutdown() {
        closed = true;
        logger.info("[SocialRedisManager] Shutting down...");
        try {
            if (pubSubConnection != null) pubSubConnection.close();
        } catch (Exception e) {
            logger.warn("[SocialRedisManager] Error closing pubSubConnection: {}", e.getMessage());
        }
        try {
            if (consumerConnection != null) consumerConnection.close();
        } catch (Exception e) {
            logger.warn("[SocialRedisManager] Error closing consumer connection: {}", e.getMessage());
        }
        try {
            if (pool != null) pool.close();
        } catch (Exception e) {
            logger.warn("[SocialRedisManager] Error closing pool: {}", e.getMessage());
        }
        try {
            if (redisClient != null) redisClient.shutdown();
        } catch (Exception e) {
            logger.warn("[SocialRedisManager] Error shutting down client: {}", e.getMessage());
        }
        logger.info("[SocialRedisManager] ✅ Shutdown complete");
    }

    public boolean isClosed() { return closed; }

    public RedisClient getClient() { return redisClient; }
}
