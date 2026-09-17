package com.bharatmc.login.database;

import io.lettuce.core.RedisClient;
import io.lettuce.core.RedisURI;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.api.sync.RedisCommands;
import io.lettuce.core.ScanArgs;
import io.lettuce.core.ScanCursor;
import io.lettuce.core.KeyScanCursor;
import io.lettuce.core.support.ConnectionPoolSupport;
import org.apache.commons.pool2.impl.GenericObjectPool;
import org.apache.commons.pool2.impl.GenericObjectPoolConfig;
import lombok.Getter;
import com.bharatmc.login.BharatLogin;
import com.bharatmc.login.api.events.PlayerAuthSuccessEvent;
import io.lettuce.core.pubsub.StatefulRedisPubSubConnection;
import io.lettuce.core.pubsub.api.sync.RedisPubSubCommands;
import io.lettuce.core.pubsub.RedisPubSubAdapter;

import java.time.Duration;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;
import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;

/**
 * Redis manager with a full connection pool for high-concurrency safety.
 * Using a single shared synchronous connection is not thread-safe under load —
 * concurrent PreLoginEvent threads can clobber each other's Redis calls.
 *
 * Pattern: borrow a connection → run commands → return to pool.
 */
public class RedisManager {

    @Getter private final RedisClient redisClient;
    private final GenericObjectPool<StatefulRedisConnection<String, String>> pool;
    private volatile boolean closed = false;
    
    // In-memory fallback cache (Caffeine) in case Redis goes offline
    private final Cache<String, String> fallbackCache = Caffeine.newBuilder()
            .expireAfterWrite(Duration.ofHours(24))
            .maximumSize(100_000)
            .build();

    public boolean isClosed() {
        return closed || (pool != null && pool.isClosed());
    }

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
        if (isClosed() || (BharatLogin.getInstance() != null && BharatLogin.getInstance().isShuttingDown())) {
            return null;
        }
        long start = System.currentTimeMillis();
        try (StatefulRedisConnection<String, String> conn = pool.borrowObject()) {
            T result = fn.apply(conn.sync());
            long elapsed = System.currentTimeMillis() - start;
            if (elapsed > 1500) {
                if (BharatLogin.getInstance() != null && !BharatLogin.getInstance().isShuttingDown() && BharatLogin.getInstance().getServerAnalyticsTask() != null) {
                    com.google.gson.JsonObject details = new com.google.gson.JsonObject();
                    details.addProperty("subsystem", "Redis (withCommands)");
                    details.addProperty("latency_ms", elapsed);
                    details.addProperty("active_connections", pool.getNumActive());
                    details.addProperty("max_connections", pool.getMaxTotal());

                    BharatLogin.getInstance().getServerAnalyticsTask().recordAlert("LATENCY_SPIKE", "WARNING", details);
                }
            }
            return result;
        } catch (Exception e) {
            if (isClosed() || (BharatLogin.getInstance() != null && BharatLogin.getInstance().isShuttingDown())) {
                return null;
            }
            long elapsed = System.currentTimeMillis() - start;
            if (elapsed > 1500 && BharatLogin.getInstance() != null && !BharatLogin.getInstance().isShuttingDown() && BharatLogin.getInstance().getServerAnalyticsTask() != null) {
                com.google.gson.JsonObject details = new com.google.gson.JsonObject();
                details.addProperty("subsystem", "Redis Exception (withCommands)");
                details.addProperty("latency_ms", elapsed);
                details.addProperty("active_connections", pool.getNumActive());
                details.addProperty("max_connections", pool.getMaxTotal());
                details.addProperty("error", e.getMessage());

                BharatLogin.getInstance().getServerAnalyticsTask().recordAlert("LATENCY_SPIKE", "WARNING", details);
            }
            BharatLogin.getInstance().getLogger().error("[BharatLogin] Redis pool error: " + e.getMessage() + ". Using fallback cache.");
            return null;
        }
    }

    /**
     * Executes the given function, falling back to local Caffeine cache if Redis is down.
     */
    public String getWithFallback(String key) {
        if (isClosed() || (BharatLogin.getInstance() != null && BharatLogin.getInstance().isShuttingDown())) {
            return fallbackCache.getIfPresent(key);
        }
        long start = System.currentTimeMillis();
        try (StatefulRedisConnection<String, String> conn = pool.borrowObject()) {
            String value = conn.sync().get(key);
            long elapsed = System.currentTimeMillis() - start;
            if (elapsed > 1500) {
                if (BharatLogin.getInstance() != null && !BharatLogin.getInstance().isShuttingDown() && BharatLogin.getInstance().getServerAnalyticsTask() != null) {
                    com.google.gson.JsonObject details = new com.google.gson.JsonObject();
                    details.addProperty("subsystem", "Redis (getWithFallback)");
                    details.addProperty("latency_ms", elapsed);
                    details.addProperty("active_connections", pool.getNumActive());
                    details.addProperty("max_connections", pool.getMaxTotal());

                    BharatLogin.getInstance().getServerAnalyticsTask().recordAlert("LATENCY_SPIKE", "WARNING", details);
                }
            }
            if (value != null) {
                fallbackCache.put(key, value); // Sync to local cache just in case it drops later
            }
            return value;
        } catch (Exception e) {
            return fallbackCache.getIfPresent(key);
        }
    }

    /**
     * Convenience method for void operations (set, del, publish, etc.)
     */
    public void execute(Consumer<RedisCommands<String, String>> fn) {
        if (isClosed() || (BharatLogin.getInstance() != null && BharatLogin.getInstance().isShuttingDown())) {
            return;
        }
        long start = System.currentTimeMillis();
        try (StatefulRedisConnection<String, String> conn = pool.borrowObject()) {
            fn.accept(conn.sync());
            long elapsed = System.currentTimeMillis() - start;
            if (elapsed > 1500) {
                if (BharatLogin.getInstance() != null && !BharatLogin.getInstance().isShuttingDown() && BharatLogin.getInstance().getServerAnalyticsTask() != null) {
                    com.google.gson.JsonObject details = new com.google.gson.JsonObject();
                    details.addProperty("subsystem", "Redis (execute)");
                    details.addProperty("latency_ms", elapsed);
                    details.addProperty("active_connections", pool.getNumActive());
                    details.addProperty("max_connections", pool.getMaxTotal());

                    BharatLogin.getInstance().getServerAnalyticsTask().recordAlert("LATENCY_SPIKE", "WARNING", details);
                }
            }
        } catch (Exception e) {
            if (isClosed() || (BharatLogin.getInstance() != null && BharatLogin.getInstance().isShuttingDown())) {
                return;
            }
            BharatLogin.getInstance().getLogger().error("[BharatLogin] Redis pool error (execute): " + e.getMessage() + ". Ignoring or falling back.");
        }
    }

    public void setWithFallback(String key, String value, long ttlSeconds) {
        fallbackCache.put(key, value);
        if (isClosed() || (BharatLogin.getInstance() != null && BharatLogin.getInstance().isShuttingDown())) {
            return;
        }
        try (StatefulRedisConnection<String, String> conn = pool.borrowObject()) {
            conn.sync().setex(key, ttlSeconds, value);
        } catch (Exception e) {
            if (!isClosed() && !(BharatLogin.getInstance() != null && BharatLogin.getInstance().isShuttingDown())) {
                BharatLogin.getInstance().getLogger().error("[BharatLogin] Redis pool error (set): " + e.getMessage() + ". Value cached locally.");
            }
        }
    }

    public void delWithFallback(String key) {
        fallbackCache.invalidate(key);
        if (isClosed() || (BharatLogin.getInstance() != null && BharatLogin.getInstance().isShuttingDown())) {
            return;
        }
        try (StatefulRedisConnection<String, String> conn = pool.borrowObject()) {
            conn.sync().del(key);
        } catch (Exception e) {
            if (!isClosed() && !(BharatLogin.getInstance() != null && BharatLogin.getInstance().isShuttingDown())) {
                BharatLogin.getInstance().getLogger().error("[BharatLogin] Redis pool error (del): " + e.getMessage() + ". Value deleted locally.");
            }
        }
    }



    /**
     * Executes commands in a pipeline (batch mode) to minimize network round-trips.
     */
    public void pipeline(Consumer<io.lettuce.core.api.async.RedisAsyncCommands<String, String>> fn) {
        if (isClosed() || (BharatLogin.getInstance() != null && BharatLogin.getInstance().isShuttingDown())) {
            return;
        }
        try (StatefulRedisConnection<String, String> conn = pool.borrowObject()) {
            conn.setAutoFlushCommands(false);
            try {
                fn.accept(conn.async());
            } finally {
                conn.flushCommands();
                conn.setAutoFlushCommands(true);
            }
        } catch (Exception e) {
            if (!isClosed() && !(BharatLogin.getInstance() != null && BharatLogin.getInstance().isShuttingDown())) {
                BharatLogin.getInstance().getLogger().error("[BharatLogin] Redis pool error (Pipeline): " + e.getMessage() + ".");
            }
        }
    }
    // ─────────────────────────────────────────────────────────────

    private long sessionExpirySeconds = 86400L;

    public void setSessionExpirySeconds(long sessionExpirySeconds) {
        this.sessionExpirySeconds = sessionExpirySeconds;
    }

    public long getSessionExpirySeconds() {
        return this.sessionExpirySeconds;
    }

    /** Refreshes the session expiry to start the 24h countdown upon disconnect */
    public void refreshSessionExpiry(String username) {
        if (username == null || isClosed()) return;
        execute(cmd -> {
            String key = "auth:session:" + username.toLowerCase();
            if (cmd.exists(key) > 0) {
                cmd.expire(key, sessionExpirySeconds);
            }
        });
    }

    /** Stores a session in Redis with a configurable expiry. */
    public void setSession(String username, String ip) {
        setWithFallback("auth:session:" + username.toLowerCase(), ip, sessionExpirySeconds);
        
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
        return getWithFallback("auth:session:" + username.toLowerCase());
    }

    public void deleteSession(String username) {
        delWithFallback("auth:session:" + username.toLowerCase());
    }

    public void clear2FAPending(UUID uuid) {
        execute(cmd -> cmd.del("auth:2fa_pending:" + uuid));
    }

    /**
     * Clears all active sessions. Called on proxy startup so restarts
     * force all players to re-authenticate.
     */
    public void clearAllSessions() {
        execute(cmd -> {
            ScanCursor cursor = ScanCursor.INITIAL;
            ScanArgs args = ScanArgs.Builder.matches("auth:session:*").limit(500);
            do {
                KeyScanCursor<String> scanResult = cmd.scan(cursor, args);
                List<String> keys = scanResult.getKeys();
                if (!keys.isEmpty()) {
                    cmd.del(keys.toArray(new String[0]));
                }
                cursor = scanResult;
            } while (!cursor.isFinished());
        });
    }

    // ─────────────────────────────────────────────────────────────
    //  Real-Time Player Server Routing
    // ─────────────────────────────────────────────────────────────

    /**
     * Atomically sets the player's current active server in Redis keys and the network:player_servers hash.
     * Keeps Velocity, Spigot, backend, and dashboard routing perfectly synchronized.
     */
    public void setPlayerServer(String username, UUID uuid, String serverName) {
        if (closed || isClosed() || username == null || serverName == null) return;
        String lowerUser = username.toLowerCase();
        
        // Strip trailing numbers/hyphens or dynamic hex for canonical group
        String groupName = serverName.replaceAll("([\\d\\-]+|[0-9a-f]{4,8})$", "");
        if (groupName.isEmpty()) groupName = serverName;

        final String finalGroup = groupName;

        // 1. Update in-memory fallback cache
        fallbackCache.put("player:current_server:" + lowerUser, serverName);
        if (uuid != null) {
            fallbackCache.put("player:current_server:" + uuid, serverName);
            fallbackCache.put("player:last_group:" + uuid, finalGroup);
        }

        // 2. Persist to Redis
        execute(cmd -> {
            cmd.setex("player:current_server:" + lowerUser, 86400L, serverName);
            cmd.hset("network:player_servers", lowerUser, serverName);
            if (uuid != null) {
                cmd.setex("player:current_server:" + uuid, 86400L, serverName);
                cmd.set("player:last_group:" + uuid, finalGroup);
            }
        });
    }

    /**
     * Gets the player's active server from Redis or fallback cache.
     */
    public String getPlayerServer(String username) {
        if (username == null) return null;
        return getWithFallback("player:current_server:" + username.toLowerCase());
    }

    /**
     * Removes the player's active server routing keys from Redis upon disconnect.
     */
    public void removePlayerServer(String username, UUID uuid) {
        if (closed || isClosed() || username == null) return;
        String lowerUser = username.toLowerCase();

        fallbackCache.invalidate("player:current_server:" + lowerUser);
        if (uuid != null) {
            fallbackCache.invalidate("player:current_server:" + uuid);
        }

        execute(cmd -> {
            cmd.del("player:current_server:" + lowerUser);
            cmd.hdel("network:player_servers", lowerUser);
            if (uuid != null) {
                cmd.del("player:current_server:" + uuid);
            }
        });
    }

    // ─────────────────────────────────────────────────────────────
    //  Grace Period (last server fast-reconnect)
    // ─────────────────────────────────────────────────────────────

    /**
     * Saves the player's last server for the grace period.
     * Called on disconnect. TTL = grace period seconds from config.
     */
    public void saveGracePeriod(String username, String serverName, long ttlSeconds) {
        setWithFallback("auth:grace:" + username.toLowerCase(), serverName, ttlSeconds);
    }

    /**
     * Gets the grace period server for a player, if still active.
     * Returns null if grace period has expired or was never set.
     */
    public String getGracePeriodServer(String username) {
        return getWithFallback("auth:grace:" + username.toLowerCase());
    }

    /**
     * Clears the grace period after the redirect has been consumed.
     * Called immediately after the player is redirected to prevent double-use.
     */
    public void clearGracePeriod(String username) {
        delWithFallback("auth:grace:" + username.toLowerCase());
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
        Long attempts = withCommands(cmd -> cmd.incr(key));
        if (attempts == null) return false; // If Redis is offline, fallback to not blocking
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
        Long attempts = withCommands(cmd -> cmd.incr(key));
        if (attempts == null) return false; // If Redis is offline, block mode switches for security
        if (attempts == 1) {
            execute(cmd -> cmd.expire(key, 43200L)); // 12-hour cooldown
        }
        return attempts <= 3;
    }

    // ─────────────────────────────────────────────────────────────
    //  TOTP replay protection
    // ─────────────────────────────────────────────────────────────

    /**
     * Marks a TOTP code as used for this username. Expires after 31 seconds
     * (one 30-second window + 1 second safety buffer), ensuring the same code
     * cannot be replayed within its validity window.
     *
     * @param username lowercase Minecraft username
     * @param code     the 6-digit TOTP code that was just validated
     */
    public void markTotpCodeUsed(String username, int code) {
        String key = "auth:totp_used:" + username.toLowerCase() + ":" + code;
        setWithFallback(key, "1", 31L);
    }

    /**
     * Returns {@code true} if this exact TOTP code was already used by this player
     * within the current 30-second window (replay attack detected).
     *
     * @param username lowercase Minecraft username
     * @param code     the 6-digit code the player is trying to use
     */
    public boolean isTotpCodeUsed(String username, int code) {
        String key = "auth:totp_used:" + username.toLowerCase() + ":" + code;
        return getWithFallback(key) != null;
    }

    // ─────────────────────────────────────────────────────────────
    //  Lifecycle
    // ─────────────────────────────────────────────────────────────

    public void close() {
        this.closed = true;
        try { if (pool != null && !pool.isClosed()) pool.close(); } catch (Exception ignored) {}
        try { if (redisClient != null) redisClient.shutdown(); } catch (Exception ignored) {}
    }
}
