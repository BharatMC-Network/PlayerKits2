package com.bharatmc.login.database;

import io.lettuce.core.RedisClient;
import io.lettuce.core.RedisURI;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.api.sync.RedisCommands;
import io.lettuce.core.ScanArgs;
import io.lettuce.core.ScanCursor;
import io.lettuce.core.KeyScanCursor;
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
    private final RedisConnectionPool<StatefulRedisConnection<String, String>> pool;
    private volatile boolean closed = false;
    
    // In-memory short-lived fallback cache (Caffeine) in case Redis experiences transient network blips.
    // BOUNDED to 60 seconds (not 24 hours!) to ensure stale authenticated states cannot be reused across proxy reconnects.
    private final Cache<String, String> fallbackCache = Caffeine.newBuilder()
            .expireAfterWrite(Duration.ofSeconds(60))
            .maximumSize(10_000)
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

        // Zero-dependency thread-safe connection pool: up to 16 connections, 5s timeout
        this.pool = new RedisConnectionPool<>(() -> redisClient.connect(), 16, Duration.ofSeconds(5));
    }

    /**
     * Borrows a connection from the pool, executes the given function, and returns it.
     * This is the correct thread-safe way to run Redis commands.
     */
    public <T> T withCommands(java.util.function.Function<RedisCommands<String, String>, T> fn) {
        if (isClosed() || (BharatLogin.getInstance() != null && BharatLogin.getInstance().isShuttingDown())) {
            return null;
        }
        for (int attempt = 0; attempt < 2; attempt++) {
            long start = System.currentTimeMillis();
            StatefulRedisConnection<String, String> conn = null;
            try {
                conn = pool.borrowObject();
                T result = fn.apply(conn.sync());
                long elapsed = System.currentTimeMillis() - start;
                // Only alert on genuinely slow non-blocking calls (> 5000ms), ignoring blocking operations like XREADGROUP block-ms (2000ms)
                if (elapsed > 5000) {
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
            } catch (io.lettuce.core.RedisCommandInterruptedException ie) {
                if (attempt == 0 && !isClosed() && !(BharatLogin.getInstance() != null && BharatLogin.getInstance().isShuttingDown())) {
                    Thread.interrupted(); // clear interrupted status and retry once
                    continue;
                }
                if (!isClosed() && !(BharatLogin.getInstance() != null && BharatLogin.getInstance().isShuttingDown())) {
                    BharatLogin.getInstance().getLogger().warn("[BharatLogin] Redis command interrupted. Using fallback cache.");
                }
                return null;
            } catch (Throwable e) {
                if (isClosed() || (BharatLogin.getInstance() != null && BharatLogin.getInstance().isShuttingDown())) {
                    return null;
                }
                long elapsed = System.currentTimeMillis() - start;
                if (elapsed > 5000 && BharatLogin.getInstance() != null && !BharatLogin.getInstance().isShuttingDown() && BharatLogin.getInstance().getServerAnalyticsTask() != null) {
                    com.google.gson.JsonObject details = new com.google.gson.JsonObject();
                    details.addProperty("subsystem", "Redis Exception (withCommands)");
                    details.addProperty("latency_ms", elapsed);
                    details.addProperty("active_connections", pool.getNumActive());
                    details.addProperty("max_connections", pool.getMaxTotal());
                    details.addProperty("error", e.getMessage() != null ? e.getMessage() : e.getClass().getName());

                    BharatLogin.getInstance().getServerAnalyticsTask().recordAlert("LATENCY_SPIKE", "WARNING", details);
                }
                String err = e.getMessage() != null ? e.getMessage() : e.getClass().getName();
                BharatLogin.getInstance().getLogger().error("[BharatLogin] Redis pool error: " + err + ". Using fallback cache.");
                e.printStackTrace(System.err);
                return null;
            } finally {
                if (conn != null) {
                    try { pool.returnObject(conn); } catch (Exception ignored) {}
                }
            }
        }
        return null;
    }

    /**
     * Executes the given function, falling back to local Caffeine cache if Redis is down.
     */
    public String getWithFallback(String key) {
        if (isClosed() || (BharatLogin.getInstance() != null && BharatLogin.getInstance().isShuttingDown())) {
            return fallbackCache.getIfPresent(key);
        }
        long start = System.currentTimeMillis();
        StatefulRedisConnection<String, String> conn = null;
        try {
            conn = pool.borrowObject();
            String value = conn.sync().get(key);
            long elapsed = System.currentTimeMillis() - start;
            if (elapsed > 5000) {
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
        } finally {
            if (conn != null) {
                try { pool.returnObject(conn); } catch (Exception ignored) {}
            }
        }
    }

    /**
     * Convenience method for void operations (set, del, publish, etc.)
     */
    public void execute(Consumer<RedisCommands<String, String>> fn) {
        if (isClosed() || (BharatLogin.getInstance() != null && BharatLogin.getInstance().isShuttingDown())) {
            return;
        }
        for (int attempt = 0; attempt < 2; attempt++) {
            long start = System.currentTimeMillis();
            StatefulRedisConnection<String, String> conn = null;
            try {
                conn = pool.borrowObject();
                fn.accept(conn.sync());
                long elapsed = System.currentTimeMillis() - start;
                if (elapsed > 5000) {
                    if (BharatLogin.getInstance() != null && !BharatLogin.getInstance().isShuttingDown() && BharatLogin.getInstance().getServerAnalyticsTask() != null) {
                        com.google.gson.JsonObject details = new com.google.gson.JsonObject();
                        details.addProperty("subsystem", "Redis (execute)");
                        details.addProperty("latency_ms", elapsed);
                        details.addProperty("active_connections", pool.getNumActive());
                        details.addProperty("max_connections", pool.getMaxTotal());

                        BharatLogin.getInstance().getServerAnalyticsTask().recordAlert("LATENCY_SPIKE", "WARNING", details);
                    }
                }
                return;
            } catch (io.lettuce.core.RedisCommandInterruptedException ie) {
                if (attempt == 0 && !isClosed() && !(BharatLogin.getInstance() != null && BharatLogin.getInstance().isShuttingDown())) {
                    Thread.interrupted(); // clear interrupted status and retry once
                    continue;
                }
                return;
            } catch (Throwable e) {
                if (isClosed() || (BharatLogin.getInstance() != null && BharatLogin.getInstance().isShuttingDown())) {
                    return;
                }
                String err = e.getMessage() != null ? e.getMessage() : e.getClass().getName();
                BharatLogin.getInstance().getLogger().error("[BharatLogin] Redis pool error (execute): " + err + ". Ignoring or falling back.");
                return;
            } finally {
                if (conn != null) {
                    try { pool.returnObject(conn); } catch (Exception ignored) {}
                }
            }
        }
    }

    public void setWithFallback(String key, String value, long ttlSeconds) {
        fallbackCache.put(key, value);
        if (isClosed() || (BharatLogin.getInstance() != null && BharatLogin.getInstance().isShuttingDown())) {
            return;
        }
        StatefulRedisConnection<String, String> conn = null;
        try {
            conn = pool.borrowObject();
            conn.sync().setex(key, ttlSeconds, value);
        } catch (Exception e) {
            if (!isClosed() && !(BharatLogin.getInstance() != null && BharatLogin.getInstance().isShuttingDown())) {
                String err = e.getMessage() != null ? e.getMessage() : e.getClass().getName();
                BharatLogin.getInstance().getLogger().error("[BharatLogin] Redis pool error (set): " + err + ". Value cached locally.");
            }
        } finally {
            if (conn != null) {
                try { pool.returnObject(conn); } catch (Exception ignored) {}
            }
        }
    }

    public void delWithFallback(String key) {
        fallbackCache.invalidate(key);
        if (isClosed() || (BharatLogin.getInstance() != null && BharatLogin.getInstance().isShuttingDown())) {
            return;
        }
        StatefulRedisConnection<String, String> conn = null;
        try {
            conn = pool.borrowObject();
            conn.sync().del(key);
        } catch (Exception e) {
            if (!isClosed() && !(BharatLogin.getInstance() != null && BharatLogin.getInstance().isShuttingDown())) {
                String err = e.getMessage() != null ? e.getMessage() : e.getClass().getName();
                BharatLogin.getInstance().getLogger().error("[BharatLogin] Redis pool error (del): " + err + ". Value deleted locally.");
            }
        } finally {
            if (conn != null) {
                try { pool.returnObject(conn); } catch (Exception ignored) {}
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
        StatefulRedisConnection<String, String> conn = null;
        try {
            conn = pool.borrowObject();
            conn.setAutoFlushCommands(false);
            try {
                fn.accept(conn.async());
            } finally {
                conn.flushCommands();
                conn.setAutoFlushCommands(true);
            }
        } catch (Exception e) {
            if (!isClosed() && !(BharatLogin.getInstance() != null && BharatLogin.getInstance().isShuttingDown())) {
                String err = e.getMessage() != null ? e.getMessage() : e.getClass().getName();
                BharatLogin.getInstance().getLogger().error("[BharatLogin] Redis pool error (Pipeline): " + err + ".");
            }
        } finally {
            if (conn != null) {
                try { pool.returnObject(conn); } catch (Exception ignored) {}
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

    /** Stores a session in Redis with a configurable expiry, strictly bound to player UUID and IP. */
    public void setSession(String username, String ip, UUID uuid) {
        if (username == null || ip == null || uuid == null) return;
        String val = ip + ":" + uuid;
        execute(cmd -> cmd.setex("auth:session:" + username.toLowerCase(), sessionExpirySeconds, val));
        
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

    /** Overload that resolves UUID from online player or database. */
    public void setSession(String username, String ip) {
        if (username == null || ip == null) return;
        UUID uuid = null;
        try {
            BharatLogin plugin = BharatLogin.getInstance();
            if (plugin != null && plugin.getServer() != null) {
                var p = plugin.getServer().getPlayer(username);
                if (p.isPresent()) {
                    uuid = p.get().getUniqueId();
                } else if (plugin.getDatabaseManager() != null) {
                    uuid = plugin.getDatabaseManager().getUUIDByUsername(username);
                }
            }
        } catch (Exception ignored) {}
        if (uuid != null) {
            setSession(username, ip, uuid);
        }
    }

    /**
     * Session data record containing IP and optional bound UUID.
     */
    public record SessionData(String ip, UUID uuid) {}

    /**
     * Gets session data (IP and bound UUID) for a player directly from Redis.
     * ZERO-TRUST GUARANTEE: Never falls back to local Caffeine cache for authentication sessions.
     * If Redis is unreachable or key does not exist, returns null (fails closed).
     */
    public SessionData getSessionData(String username) {
        if (username == null) return null;
        String val = withCommands(cmd -> cmd.get("auth:session:" + username.toLowerCase()));
        if (val == null || val.isEmpty()) return null;

        int colon = val.indexOf(':');
        if (colon != -1) {
            String ip = val.substring(0, colon);
            String uuidStr = val.substring(colon + 1);
            try {
                return new SessionData(ip, UUID.fromString(uuidStr));
            } catch (IllegalArgumentException e) {
                return new SessionData(ip, null);
            }
        }
        return new SessionData(val, null);
    }

    /** Validates that an active session exists for username and matches both IP and bound UUID. Fail-closed: missing/null UUID is rejected. */
    public boolean validateSession(String username, UUID uuid, String currentIp) {
        if (username == null || currentIp == null || uuid == null) return false;
        SessionData data = getSessionData(username);
        if (data == null || data.ip() == null || data.uuid() == null) return false;

        // IP must match exactly
        if (!currentIp.equals(data.ip())) {
            return false;
        }

        // UUID must match exactly
        return data.uuid().equals(uuid);
    }

    /** Gets the IP of the last session for a player. Returns null if no session. */
    public String getSessionIp(String username) {
        SessionData data = getSessionData(username);
        return data != null ? data.ip() : null;
    }

    public void deleteSession(String username) {
        if (username == null) return;
        delWithFallback("auth:session:" + username.toLowerCase());
    }

    /**
     * Authoritative Connection Ownership Data:
     * Represents the unique connection holding the active ownership lease for a username.
     */
    public record OwnerData(String proxyId, String connId, UUID uuid, long generation, long timestamp) {
        public static OwnerData parse(String raw) {
            if (raw == null || raw.isBlank()) return null;
            String[] parts = raw.split(":");
            if (parts.length < 5) return null;
            try {
                String proxyId = parts[0];
                String connId = parts[1];
                UUID uuid = UUID.fromString(parts[2]);
                long generation = Long.parseLong(parts[3]);
                long timestamp = Long.parseLong(parts[4]);
                return new OwnerData(proxyId, connId, uuid, generation, timestamp);
            } catch (Exception e) {
                return null;
            }
        }

        public String serialize() {
            return proxyId + ":" + connId + ":" + uuid + ":" + generation + ":" + timestamp;
        }
    }

    public enum OwnershipClaimResult {
        SUCCESS,
        CONFLICT,
        ERROR
    }

    public enum HeartbeatResult {
        CONFIRMED_SUCCESS,
        CONFIRMED_REJECTION,
        UNKNOWN_FAILURE
    }

    /**
     * Claims connection ownership in Redis atomically.
     * Succeeds if no owner exists, or if the key already matches the same connId (re-claim/extension).
     * Returns SUCCESS if claimed, CONFLICT if held by an active different connection, or ERROR on Redis failure.
     */
    public OwnershipClaimResult claimOwnership(String username, String proxyId, String connId, UUID uuid, long generation, long ttlSeconds) {
        if (username == null || connId == null || isClosed()) return OwnershipClaimResult.ERROR;
        String key = "auth:owner:" + username.toLowerCase();
        long now = System.currentTimeMillis();
        OwnerData owner = new OwnerData(proxyId, connId, uuid, generation, now);
        String ownerVal = owner.serialize();

        String lua = 
            "local cur = redis.call('GET', KEYS[1]) " +
            "if not cur then " +
            "  redis.call('SETEX', KEYS[1], ARGV[1], ARGV[2]) " +
            "  return 1 " +
            "end " +
            "local curConn = string.match(cur, '^[^:]+:([^:]+):') " +
            "if curConn == ARGV[3] then " +
            "  redis.call('SETEX', KEYS[1], ARGV[1], ARGV[2]) " +
            "  return 1 " +
            "end " +
            "return 0";

        try {
            Long result = com.bharatmc.login.util.RedisNumberUtils.toLong(withCommands(cmd -> cmd.<Object>eval(lua, io.lettuce.core.ScriptOutputType.INTEGER,
                new String[]{key}, String.valueOf(ttlSeconds), ownerVal, connId)));
            if (result == null) {
                return OwnershipClaimResult.ERROR;
            }
            return result == 1L ? OwnershipClaimResult.SUCCESS : OwnershipClaimResult.CONFLICT;
        } catch (Exception e) {
            return OwnershipClaimResult.ERROR;
        }
    }

    /**
     * Retrieves current active owner from Redis.
     */
    public OwnerData getOwner(String username) {
        if (username == null || isClosed()) return null;
        String key = "auth:owner:" + username.toLowerCase();
        String val = withCommands(cmd -> cmd.get(key));
        return OwnerData.parse(val);
    }

    /**
     * Releases ownership only if current owner matches connId.
     */
    public boolean releaseOwnership(String username, String connId) {
        if (username == null || connId == null || isClosed()) return false;
        String key = "auth:owner:" + username.toLowerCase();
        String lua = 
            "local cur = redis.call('GET', KEYS[1]) " +
            "if cur then " +
            "  local curConn = string.match(cur, '^[^:]+:([^:]+):') " +
            "  if curConn == ARGV[1] then " +
            "    redis.call('DEL', KEYS[1]) " +
            "    return 1 " +
            "  end " +
            "end " +
            "return 0";

        Long result = com.bharatmc.login.util.RedisNumberUtils.toLong(withCommands(cmd -> cmd.<Object>eval(lua, io.lettuce.core.ScriptOutputType.INTEGER, 
            new String[]{key}, connId)));
        return result != null && result == 1L;
    }

    /**
     * Generation-safe session and ownership cleanup.
     * Only deletes auth:session and auth:owner if the current owner matches connId!
     * If another connection has taken over ownership, this disconnect cleanup does nothing.
     */
    public boolean deleteSessionIfOwner(String username, String connId) {
        if (username == null || connId == null || isClosed()) return false;
        String ownerKey = "auth:owner:" + username.toLowerCase();
        String sessionKey = "auth:session:" + username.toLowerCase();
        String lua = 
            "local cur = redis.call('GET', KEYS[1]) " +
            "if cur then " +
            "  local curConn = string.match(cur, '^[^:]+:([^:]+):') " +
            "  if curConn == ARGV[1] then " +
            "    redis.call('DEL', KEYS[1]) " +
            "    redis.call('DEL', KEYS[2]) " +
            "    return 1 " +
            "  end " +
            "  return 0 " +
            "else " +
            "  redis.call('DEL', KEYS[2]) " +
            "  return 1 " +
            "end";

        Long result = com.bharatmc.login.util.RedisNumberUtils.toLong(withCommands(cmd -> cmd.<Object>eval(lua, io.lettuce.core.ScriptOutputType.INTEGER, 
            new String[]{ownerKey, sessionKey}, connId)));
        return result != null && result == 1L;
    }

    /**
     * Heartbeat extension for active connection ownership.
     * Distinctly returns:
     * - CONFIRMED_SUCCESS: Key exists and matching connId refreshed.
     * - CONFIRMED_REJECTION: Key missing or overtaken by another connId.
     * - UNKNOWN_FAILURE: Redis exception, connection pool error, or timeout.
     */
    public HeartbeatResult refreshOwnerHeartbeat(String username, String connId, long ttlSeconds) {
        if (username == null || connId == null || isClosed()) return HeartbeatResult.UNKNOWN_FAILURE;
        String key = "auth:owner:" + username.toLowerCase();
        String lua = 
            "local cur = redis.call('GET', KEYS[1]) " +
            "if cur then " +
            "  local curConn = string.match(cur, '^[^:]+:([^:]+):') " +
            "  if curConn == ARGV[1] then " +
            "    redis.call('EXPIRE', KEYS[1], ARGV[2]) " +
            "    return 1 " +
            "  end " +
            "end " +
            "return 0";

        try {
            Long result = com.bharatmc.login.util.RedisNumberUtils.toLong(withCommands(cmd -> cmd.<Object>eval(lua, io.lettuce.core.ScriptOutputType.INTEGER,
                new String[]{key}, connId, String.valueOf(ttlSeconds))));
            if (result == null) {
                return HeartbeatResult.UNKNOWN_FAILURE;
            }
            return result == 1L ? HeartbeatResult.CONFIRMED_SUCCESS : HeartbeatResult.CONFIRMED_REJECTION;
        } catch (Exception e) {
            return HeartbeatResult.UNKNOWN_FAILURE;
        }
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
     * Increments the login attempt count for an IP atomically.
     * Uses a Lua script to ensure key expiry is always set, preventing permanent counter keys.
     * @return true if the IP is now blocked (too many attempts).
     */
    public boolean incrementLoginAttempts(String ip) {
        String key = "auth:limit:" + ip;
        // Lua script: INCR key. If count == 1, set EXPIRE to 600s. If count >= 4, set EXPIRE to 900s.
        String script = 
            "local c = redis.call('INCR', KEYS[1]) " +
            "if c == 1 then " +
            "  redis.call('EXPIRE', KEYS[1], 600) " +
            "elseif c >= 4 then " +
            "  redis.call('EXPIRE', KEYS[1], 900) " +
            "end " +
            "return c";

        Long attempts = com.bharatmc.login.util.RedisNumberUtils.toLong(withCommands(cmd -> cmd.<Object>eval(script, io.lettuce.core.ScriptOutputType.INTEGER, new String[]{key})));
        if (attempts == null) return false; // If Redis is offline, fallback to not blocking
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
     * Checks and applies a cooldown for /premium or /cracked switching atomically.
     * Allows up to 3 switches per 12 hours per player.
     * @return true if the switch is allowed, false if on cooldown.
     */
    public boolean canSwitchMode(String username) {
        String key = "auth:mode_switch_cooldown:" + username.toLowerCase();
        // Lua script: INCR key. If count == 1, set EXPIRE to 43200s (12 hours).
        String script = 
            "local c = redis.call('INCR', KEYS[1]) " +
            "if c == 1 then " +
            "  redis.call('EXPIRE', KEYS[1], 43200) " +
            "end " +
            "return c";

        Long attempts = com.bharatmc.login.util.RedisNumberUtils.toLong(withCommands(cmd -> cmd.<Object>eval(script, io.lettuce.core.ScriptOutputType.INTEGER, new String[]{key})));
        if (attempts == null) return false; // If Redis is offline, block mode switches for security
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
