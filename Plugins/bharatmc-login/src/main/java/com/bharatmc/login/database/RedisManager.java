package com.bharatmc.login.database;

import io.lettuce.core.RedisClient;
import io.lettuce.core.RedisURI;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.api.sync.RedisCommands;
import io.lettuce.core.pubsub.StatefulRedisPubSubConnection;
import io.lettuce.core.pubsub.RedisPubSubAdapter;
import io.lettuce.core.support.ConnectionPoolSupport;
import org.apache.commons.pool2.impl.GenericObjectPool;
import org.apache.commons.pool2.impl.GenericObjectPoolConfig;
import lombok.Getter;
import com.bharatmc.login.BharatLogin;
import com.bharatmc.login.api.events.PlayerAuthSuccessEvent;

import java.time.Duration;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;

/**
 * Redis manager with a full connection pool for high-concurrency safety.
 * Using a single shared synchronous connection is not thread-safe under load —
 * concurrent PreLoginEvent threads can clobber each other's Redis calls.
 *
 * Pattern: borrow a connection → run commands → return to pool.
 * A dedicated pub/sub connection is kept alive permanently for Discord 2FA.
 */
public class RedisManager {

    @Getter private final RedisClient redisClient;
    private final GenericObjectPool<StatefulRedisConnection<String, String>> pool;
    /** Dedicated persistent connection for Pub/Sub subscriptions. */
    private StatefulRedisPubSubConnection<String, String> pubSubConn;

    public RedisManager(String host, int port, String password) {
        RedisURI.Builder builder = RedisURI.builder()
                .withHost(host)
                .withPort(port)
                .withTimeout(Duration.ofSeconds(5));
        if (password != null && !password.isEmpty()) {
            builder.withPassword(password.toCharArray());
        }
        RedisURI uri = builder.build();

        this.redisClient = RedisClient.create(uri);

        // Connection pool: up to 16 connections, keeps 2 idle, validates on borrow
        GenericObjectPoolConfig<StatefulRedisConnection<String, String>> poolConfig = new GenericObjectPoolConfig<>();
        poolConfig.setMaxTotal(16);
        poolConfig.setMinIdle(2);
        poolConfig.setMaxIdle(8);
        poolConfig.setTestOnBorrow(true);
        poolConfig.setTestWhileIdle(true);

        this.pool = ConnectionPoolSupport.createGenericObjectPool(
                () -> redisClient.connect(), poolConfig);
    }

    /**
     * Borrows a connection from the pool, executes the given function, and returns it.
     * This is the correct thread-safe way to run Redis commands.
     */
    public <T> T withCommands(java.util.function.Function<RedisCommands<String, String>, T> fn) {
        try (StatefulRedisConnection<String, String> conn = pool.borrowObject()) {
            return fn.apply(conn.sync());
        } catch (Exception e) {
            throw new RuntimeException("[BharatLogin] Redis pool error: " + e.getMessage(), e);
        }
    }

    /**
     * Convenience method for void operations (set, del, publish, etc.)
     */
    public void execute(Consumer<RedisCommands<String, String>> fn) {
        try (StatefulRedisConnection<String, String> conn = pool.borrowObject()) {
            fn.accept(conn.sync());
        } catch (Exception e) {
            throw new RuntimeException("[BharatLogin] Redis pool error: " + e.getMessage(), e);
        }
    }



    // ─────────────────────────────────────────────────────────────
    //  Session management
    // ─────────────────────────────────────────────────────────────

    private long sessionExpirySeconds = 86400L;

    public void setSessionExpirySeconds(long sessionExpirySeconds) {
        this.sessionExpirySeconds = sessionExpirySeconds;
    }

    /** Stores a session in Redis with a configurable expiry. */
    public void setSession(String username, String ip) {
        execute(cmd -> cmd.setex("auth:session:" + username.toLowerCase(), sessionExpirySeconds, ip));
        
        // Fire Auth Success Event for other plugins
        try {
            BharatLogin plugin = BharatLogin.getInstance();
            if (plugin != null && plugin.getServer() != null) {
                plugin.getServer().getPlayer(username).ifPresent(player -> {
                    plugin.getServer().getEventManager().fire(new PlayerAuthSuccessEvent(player));
                });
            }
        } catch (Exception ignored) {
            // Safe to ignore, occurs if called before plugin fully initialized
        }
    }

    /** Gets the IP of the last session for a player. Returns null if no session. */
    public String getSessionIp(String username) {
        return withCommands(cmd -> cmd.get("auth:session:" + username.toLowerCase()));
    }

    public void deleteSession(String username) {
        execute(cmd -> cmd.del("auth:session:" + username.toLowerCase()));
    }

    public void clear2FAPending(UUID uuid) {
        execute(cmd -> cmd.del("auth:2fa_pending:" + uuid));
    }

    /**
     * Clears all active sessions. Called on proxy startup so restarts
     * force all players to re-authenticate.
     */
    public void clearAllSessions() {
        List<String> keys = withCommands(cmd -> cmd.keys("auth:session:*"));
        if (!keys.isEmpty()) {
            execute(cmd -> cmd.del(keys.toArray(new String[0])));
        }
    }

    // ─────────────────────────────────────────────────────────────
    //  Grace Period (last server fast-reconnect)
    // ─────────────────────────────────────────────────────────────

    /**
     * Saves the player's last server for the grace period.
     * Called on disconnect. TTL = grace period seconds from config.
     */
    public void saveGracePeriod(String username, String serverName, long ttlSeconds) {
        execute(cmd -> cmd.setex("auth:grace:" + username.toLowerCase(), ttlSeconds, serverName));
    }

    /**
     * Gets the grace period server for a player, if still active.
     * Returns null if grace period has expired or was never set.
     */
    public String getGracePeriodServer(String username) {
        return withCommands(cmd -> cmd.get("auth:grace:" + username.toLowerCase()));
    }

    /**
     * Clears the grace period after the redirect has been consumed.
     * Called immediately after the player is redirected to prevent double-use.
     */
    public void clearGracePeriod(String username) {
        execute(cmd -> cmd.del("auth:grace:" + username.toLowerCase()));
    }

    // ─────────────────────────────────────────────────────────────
    //  Rate limiting and IP blocking
    // ─────────────────────────────────────────────────────────────

    /**
     * Increments the login attempt count for an IP.
     * @return true if the IP is now blocked (too many attempts).
     */
    public boolean incrementLoginAttempts(String ip) {
        String key = "auth:limit:" + ip;
        long attempts = withCommands(cmd -> cmd.incr(key));
        if (attempts == 1) {
            execute(cmd -> cmd.expire(key, 600L)); // 10 minute window
        } else if (attempts >= 4) {
            execute(cmd -> cmd.expire(key, 900L)); // 15 minute block
        }
        return attempts >= 4; // Block if 4 or more failed attempts
    }

    /** Checks if an IP is currently blocked due to excessive failed attempts. */
    public boolean isIPBlocked(String ip) {
        String val = withCommands(cmd -> cmd.get("auth:limit:" + ip));
        if (val == null) return false;
        try { return Integer.parseInt(val) >= 4; } catch (NumberFormatException e) { return false; }
    }

    // ─────────────────────────────────────────────────────────────
    //  Mode switch cooldown (/premium, /cracked)
    // ─────────────────────────────────────────────────────────────

    /**
     * Checks and applies a cooldown for /premium or /cracked switching.
     * Allows up to 3 switches per 12 hours per player.
     * @return true if the switch is allowed, false if on cooldown.
     */
    public boolean canSwitchMode(String username) {
        String key = "auth:mode_switch_cooldown:" + username.toLowerCase();
        long attempts = withCommands(cmd -> cmd.incr(key));
        if (attempts == 1) {
            execute(cmd -> cmd.expire(key, 43200L)); // 12-hour cooldown
        }
        return attempts <= 3;
    }

    // ─────────────────────────────────────────────────────────────
    //  Discord 2FA bridge (Pub/Sub)
    // ─────────────────────────────────────────────────────────────

    /** Publishes an auth request to the Discord bot via Redis Pub/Sub. */
    public void sendDiscordAuthRequest(String uuid, String username, String ip, String discordId) {
        String payload = String.format("%s:%s:%s:%s", uuid, username, ip, discordId);
        execute(cmd -> cmd.publish("auth:discord:request", payload));
    }

    /** Publishes a Discord account link request. */
    public void sendDiscordLinkRequest(String uuid, String username, String discordUser) {
        String payload = String.format("%s:%s:%s", uuid, username, discordUser);
        execute(cmd -> cmd.publish("auth:discord:link", payload));
    }

    /**
     * Subscribes to responses from the Discord bot.
     * Uses a dedicated persistent pub/sub connection (not from the pool).
     */
    public void subscribeToDiscordResponses(Consumer<String> callback) {
        this.pubSubConn = redisClient.connectPubSub();
        pubSubConn.addListener(new RedisPubSubAdapter<String, String>() {
            @Override
            public void message(String channel, String message) {
                if ("auth:discord:response".equals(channel)) {
                    callback.accept(message);
                }
            }
        });
        pubSubConn.async().subscribe("auth:discord:response");
    }

    // ─────────────────────────────────────────────────────────────
    //  Lifecycle
    // ─────────────────────────────────────────────────────────────

    public void close() {
        try { if (pool != null) pool.close(); } catch (Exception ignored) {}
        try { if (pubSubConn != null) pubSubConn.close(); } catch (Exception ignored) {}
        try { if (redisClient != null) redisClient.shutdown(); } catch (Exception ignored) {}
    }
}
