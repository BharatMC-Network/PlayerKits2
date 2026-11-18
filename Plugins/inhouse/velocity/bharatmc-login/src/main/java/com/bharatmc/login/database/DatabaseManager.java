package com.bharatmc.login.database;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import lombok.Getter;

import java.sql.*;
import java.util.*;
import java.util.logging.Logger;
import com.bharatmc.login.BharatLogin;
import com.bharatmc.login.api.events.PlayerRegisterEvent;

/**
 * DatabaseManager — thread-safe, production-grade PostgreSQL layer.
 *
 * Key design decisions:
 *  - Every ResultSet is explicitly closed with try-with-resources (Connection → Statement → ResultSet)
 *  - register() uses a single atomic UPSERT (no race condition between SELECT + INSERT)
 *  - HikariCP is tuned for high-concurrency Velocity proxy (keepalive, timeouts, maxLifetime)
 *  - e.printStackTrace() replaced with proper SLF4J logging
 *  - Dead methods removed
 */
public class DatabaseManager {
    private final HikariDataSource dataSource;
    private final java.util.concurrent.atomic.AtomicBoolean databaseOffline = new java.util.concurrent.atomic.AtomicBoolean(false);
    private long lastOfflineCheck = 0;
    // SLF4J via the plugin logger — injected from BharatLogin
    private static org.slf4j.Logger log;

    public static void setLogger(org.slf4j.Logger logger) {
        log = logger;
    }

    private static void err(String context, Throwable e) {
        if (log != null) log.error("[BharatLogin] DB error in {}: {}", context, e.getMessage(), e);
        else e.printStackTrace();
        throw new RuntimeException("Database error in " + context, e);
    }

    private static Object getSafeTimestamp(ResultSet rs, String column) {
        try {
            String str = rs.getString(column);
            if (str == null || str.trim().isEmpty()) return null;
            // Trim timezone or format if needed, Timestamp.valueOf handles "yyyy-[m]m-[d]d hh:mm:ss[.f...]"
            try {
                if (str.contains("T")) {
                    str = str.replace("T", " ");
                }
                int plusIdx = str.indexOf('+');
                if (plusIdx != -1) {
                    str = str.substring(0, plusIdx).trim();
                }
                return Timestamp.valueOf(str);
            } catch (Exception ex) {
                return str;
            }
        } catch (Throwable t) {
            return null;
        }
    }

    public DatabaseManager(String host, int port, String database, String username, String password) {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:postgresql://" + host + ":" + port + "/" + database);
        config.setUsername(username);
        config.setPassword(password);

        // Relocate driver set explicitly because of shading
        config.setDriverClassName("com.bharatmc.login.libs.postgresql.Driver");

        // ── Pool sizing ────────────────────────────────────────────────────────
        // 10 connections is enough for a Velocity proxy. 30 was wasting DB RAM.
        config.setMaximumPoolSize(10);
        config.setMinimumIdle(2);

        // ── Timeouts ───────────────────────────────────────────────────────────
        // connectionTimeout: how long to wait for a connection from the pool
        config.setConnectionTimeout(4_000);      // 4 s (fail fast on DB down)
        // idleTimeout: how long an idle connection stays in pool before eviction
        config.setIdleTimeout(120_000);          // 2 min
        // maxLifetime: recycle before remote PostgreSQL kills idle TCP sockets (prevents "This connection has been closed")
        config.setMaxLifetime(600_000);          // 10 min
        // keepaliveTime: send heartbeats frequently to keep firewall/stateful NAT socket alive
        config.setKeepaliveTime(30_000);         // every 30 s
        // validationTimeout: max time to check if a borrowed connection is alive
        config.setValidationTimeout(2_500);
        // leakDetectionThreshold: log a warning if a thread holds a connection > 10 seconds
        config.setLeakDetectionThreshold(10_000);

        // ── Statement cache & TCP settings (PgSQL driver) ─────────────────────
        config.addDataSourceProperty("tcpKeepAlive", "true");
        config.addDataSourceProperty("cachePrepStmts", "true");
        config.addDataSourceProperty("prepStmtCacheSize", "250");
        config.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");
        config.addDataSourceProperty("useServerPrepStmts", "true");  // PgSQL server-side cache

        // ── Pool name for JMX / debug logs ────────────────────────────────────
        config.setPoolName("BharatLogin-Pool");

        this.dataSource = new HikariDataSource(config);
        initializeTables();
    }

    public boolean isDatabaseOffline() {
        if (databaseOffline.get()) {
            if (System.currentTimeMillis() - lastOfflineCheck > 10000) {
                // Try to check every 10 seconds without hanging all threads
                lastOfflineCheck = System.currentTimeMillis();
                try (Connection c = dataSource.getConnection()) {
                    databaseOffline.set(false);
                    return false;
                } catch (SQLException e) {
                    return true;
                }
            }
            return true;
        }
        return false;
    }

    public int getActiveConnections() {
        if (dataSource != null && dataSource.getHikariPoolMXBean() != null) {
            return dataSource.getHikariPoolMXBean().getActiveConnections();
        }
        return 0;
    }

    public int getMaximumPoolSize() {
        if (dataSource != null) {
            return dataSource.getMaximumPoolSize();
        }
        return 10;
    }

    public int getAwaitingThreads() {
        if (dataSource != null && dataSource.getHikariPoolMXBean() != null) {
            return dataSource.getHikariPoolMXBean().getThreadsAwaitingConnection();
        }
        return 0;
    }

    public void checkPoolStarvation() {
        if (dataSource == null) return;
        try {
            int active = getActiveConnections();
            int max = getMaximumPoolSize();
            int awaiting = getAwaitingThreads();

            if (awaiting > 0 || (active >= max && max > 0)) {
                if (BharatLogin.getInstance() != null && BharatLogin.getInstance().getServerAnalyticsTask() != null) {
                    com.google.gson.JsonObject details = new com.google.gson.JsonObject();
                    details.addProperty("subsystem", "PostgreSQL");
                    details.addProperty("active_connections", active);
                    details.addProperty("max_connections", max);
                    details.addProperty("awaiting_threads", awaiting);
                    details.addProperty("thread", Thread.currentThread().getName());
                    details.addProperty("message", "Database pool near or at capacity");

                    BharatLogin.getInstance().getServerAnalyticsTask().recordAlert("POOL_STARVATION", "CRITICAL", details);
                }
            }
        } catch (Throwable ignored) {}
    }

    public Connection getConnection() throws SQLException {
        if (dataSource == null || dataSource.isClosed()) {
            throw new SQLException("Database connection pool is closed or shutting down.");
        }
        if (databaseOffline.get() && isDatabaseOffline()) {
            throw new SQLException("Database is marked offline (fast-fail mode)");
        }

        checkPoolStarvation();
        long start = System.currentTimeMillis();

        try {
            Connection conn = dataSource.getConnection();
            databaseOffline.set(false);

            long elapsed = System.currentTimeMillis() - start;
            if (elapsed > 1500) {
                if (BharatLogin.getInstance() != null && BharatLogin.getInstance().getServerAnalyticsTask() != null) {
                    com.google.gson.JsonObject details = new com.google.gson.JsonObject();
                    details.addProperty("subsystem", "PostgreSQL (Borrow Connection)");
                    details.addProperty("latency_ms", elapsed);
                    details.addProperty("active_connections", getActiveConnections());
                    details.addProperty("max_connections", getMaximumPoolSize());

                    BharatLogin.getInstance().getServerAnalyticsTask().recordAlert("LATENCY_SPIKE", "WARNING", details);
                }
            }

            return conn;
        } catch (SQLException e) {
            long elapsed = System.currentTimeMillis() - start;
            int active = getActiveConnections();
            int max = getMaximumPoolSize();
            int awaiting = getAwaitingThreads();

            if (BharatLogin.getInstance() != null && BharatLogin.getInstance().getServerAnalyticsTask() != null) {
                com.google.gson.JsonObject details = new com.google.gson.JsonObject();
                details.addProperty("subsystem", "PostgreSQL");
                details.addProperty("latency_ms", elapsed);
                details.addProperty("active_connections", active);
                details.addProperty("max_connections", max);
                details.addProperty("awaiting_threads", awaiting);
                details.addProperty("thread", Thread.currentThread().getName());
                details.addProperty("error", e.getMessage());

                BharatLogin.getInstance().getServerAnalyticsTask().recordAlert("POOL_STARVATION", "CRITICAL", details);
            }

            if (e instanceof java.sql.SQLTransientConnectionException) {
                databaseOffline.set(true);
                lastOfflineCheck = System.currentTimeMillis();
                if (log != null) log.error("[BharatLogin] Database connection pool exhausted or database offline! Entering fast-fail mode.");
            }
            throw e;
        }
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  Schema migrations (idempotent — safe on every startup)
    // ──────────────────────────────────────────────────────────────────────────

    private void initializeTables() {
        // Each migration is executed independently so one failure doesn't break
        // subsequent migrations (fixes: all-in-one Statement reuse bug).
        String[] renames = {
            "ALTER TABLE users RENAME COLUMN username TO minecraft_username;",
            "ALTER TABLE users RENAME COLUMN password_hash TO web_password;",
            "ALTER TABLE users RENAME COLUMN hashed_password TO web_password;"
        };

        String[] migrations = {
            // Remove duplicate UUIDs (keep the one with the most recent last_login)
            "DELETE FROM users WHERE id NOT IN (SELECT id FROM (SELECT id, ROW_NUMBER() OVER (PARTITION BY uuid ORDER BY COALESCE(last_login, created_at) DESC) as row_num FROM users WHERE uuid IS NOT NULL) t WHERE t.row_num = 1) AND uuid IS NOT NULL;",
            // Remove duplicate minecraft_username rows — keep premium > bedrock > cracked, then most recent
            // This fixes the root cause of /forcepremium being forgotten: two rows for same username
            "DELETE FROM users WHERE status != 'deleted' AND id NOT IN (SELECT id FROM (SELECT id, ROW_NUMBER() OVER (PARTITION BY LOWER(minecraft_username) ORDER BY CASE player_type WHEN 'premium' THEN 0 WHEN 'bedrock' THEN 1 ELSE 2 END ASC, COALESCE(last_login, created_at) DESC) as rn FROM users WHERE status != 'deleted' AND minecraft_username IS NOT NULL) t WHERE t.rn = 1) AND minecraft_username IS NOT NULL;",
            // Core table
            "CREATE TABLE IF NOT EXISTS users (id SERIAL PRIMARY KEY, uuid VARCHAR(36) UNIQUE);",
            "ALTER TABLE users ADD CONSTRAINT users_uuid_key UNIQUE (uuid);",
            "ALTER TABLE users ADD COLUMN IF NOT EXISTS minecraft_username VARCHAR(255);",
            "ALTER TABLE users ADD COLUMN IF NOT EXISTS original_case_username VARCHAR(255);",
            "ALTER TABLE users ADD COLUMN IF NOT EXISTS web_password VARCHAR(255);",
            "ALTER TABLE users ADD COLUMN IF NOT EXISTS ingame_password VARCHAR(255);",
            "ALTER TABLE users ADD COLUMN IF NOT EXISTS totp_secret VARCHAR(255);",
            "ALTER TABLE users ADD COLUMN IF NOT EXISTS discord_id VARCHAR(255);",
            "ALTER TABLE users ADD COLUMN IF NOT EXISTS email VARCHAR(255);",
            "ALTER TABLE users ADD COLUMN IF NOT EXISTS premium_uuid VARCHAR(36);",
            // player_type is plain VARCHAR — do NOT cast to an enum
            "ALTER TABLE users ADD COLUMN IF NOT EXISTS player_type VARCHAR(16) DEFAULT 'java';",
            "ALTER TABLE users ALTER COLUMN player_type TYPE VARCHAR(16) USING player_type::text;",
            "ALTER TABLE users ADD COLUMN IF NOT EXISTS ip_address VARCHAR(45);",
            "ALTER TABLE users ADD COLUMN IF NOT EXISTS created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP;",
            "ALTER TABLE users ADD COLUMN IF NOT EXISTS updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP;",
            "ALTER TABLE users ADD COLUMN IF NOT EXISTS last_login TIMESTAMP DEFAULT CURRENT_TIMESTAMP;",
            // status: 'active' | 'deleted'
            "ALTER TABLE users ADD COLUMN IF NOT EXISTS status VARCHAR(16) DEFAULT 'active';",
            "UPDATE users SET status = 'active' WHERE status IS NULL;",
            // role column
            "ALTER TABLE users ADD COLUMN IF NOT EXISTS role VARCHAR(64) DEFAULT 'default';",
            "ALTER TABLE users ADD COLUMN IF NOT EXISTS profile_data JSONB;",
            // first_address: IP at first registration — never changed after INSERT
            "ALTER TABLE users ADD COLUMN IF NOT EXISTS first_address VARCHAR(45);",
            // IP history table (must exist before the backfill below)
            "CREATE TABLE IF NOT EXISTS user_ips (id SERIAL PRIMARY KEY, user_id INT REFERENCES users(id) ON DELETE CASCADE, ip_address VARCHAR(45), first_seen TIMESTAMP DEFAULT CURRENT_TIMESTAMP, last_seen TIMESTAMP DEFAULT CURRENT_TIMESTAMP, UNIQUE(user_id, ip_address));",
            "CREATE INDEX IF NOT EXISTS idx_user_ips_ip ON user_ips (ip_address);",
            // Backfill historical IPs from users table
            "INSERT INTO user_ips (user_id, ip_address) SELECT id, ip_address FROM users WHERE ip_address IS NOT NULL ON CONFLICT DO NOTHING;",
            // Backfill first_address from user_ips (oldest recorded IP per user)
            "UPDATE users u SET first_address = (SELECT ui.ip_address FROM user_ips ui WHERE ui.user_id = u.id ORDER BY ui.first_seen ASC LIMIT 1) WHERE u.first_address IS NULL;",
            // Indexes
            "CREATE INDEX IF NOT EXISTS idx_users_minecraft_username ON users (LOWER(minecraft_username));",
            "CREATE INDEX IF NOT EXISTS idx_users_status ON users (status);",
            "CREATE INDEX IF NOT EXISTS idx_users_ip_last_login ON users (ip_address, last_login DESC);",
            // Social purge tracker
            "CREATE TABLE IF NOT EXISTS social_purged_users (uuid VARCHAR(36) PRIMARY KEY, purged_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP);",
            // LibreLogin Migration: Convert sentinels and 'java' default into explicit player_types
            "UPDATE users SET player_type = 'premium', ingame_password = NULL WHERE ingame_password = 'PREMIUM_NO_HASH';",
            "UPDATE users SET player_type = 'bedrock', ingame_password = NULL WHERE ingame_password = 'BEDROCK_NO_HASH';",
            "UPDATE users SET player_type = 'cracked' WHERE player_type = 'java';",
            // Self-heal historical Bedrock misidentifications: revert non-Floodgate UUIDs back to premium or cracked
            "UPDATE users SET player_type = CASE WHEN premium_uuid IS NOT NULL THEN 'premium' ELSE 'cracked' END WHERE player_type = 'bedrock' AND (uuid IS NULL OR uuid NOT LIKE '00000000-0000-0000-%');",
            // Persistent Blacklists
            "CREATE TABLE IF NOT EXISTS blacklists (target VARCHAR(255) PRIMARY KEY, target_type VARCHAR(64), reason VARCHAR(255), created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP);",
            // Passive Intelligence
            "ALTER TABLE user_ips ADD COLUMN IF NOT EXISTS masked_ip VARCHAR(45);",
            "UPDATE user_ips SET masked_ip = ip_address WHERE masked_ip IS NULL;",
            "CREATE INDEX IF NOT EXISTS idx_user_ips_masked ON user_ips (masked_ip);",
            // Unregistered Connection Logs
            "CREATE TABLE IF NOT EXISTS connection_logs (id SERIAL PRIMARY KEY, username VARCHAR(64), ip_address VARCHAR(45), masked_ip VARCHAR(45), connected_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP);",
            // IP Account-Limit Whitelist (family/verified multi-account exemptions)
            "CREATE TABLE IF NOT EXISTS ip_whitelist (username VARCHAR(255) PRIMARY KEY, whitelisted_by VARCHAR(255) NOT NULL, reason VARCHAR(500), whitelisted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP);",
            // Linked sibling/family account column (optional, for audit records only)
            "ALTER TABLE ip_whitelist ADD COLUMN IF NOT EXISTS linked_with VARCHAR(255);",
            // Anti-VPN Bypass Whitelist (players permitted to bypass all VPN / Proxy checks)
            "CREATE TABLE IF NOT EXISTS vpn_whitelist (username VARCHAR(255) PRIMARY KEY, whitelisted_by VARCHAR(255) NOT NULL, reason VARCHAR(500), whitelisted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP);"
        };

        // Renames: run silently (will fail on fresh installs, that's OK)
        try (Connection conn = getConnection()) {
            for (String rename : renames) {
                try (Statement stmt = conn.createStatement()) {
                    stmt.execute(rename);
                } catch (SQLException ignored) {}
            }
        } catch (SQLException e) {
            err("initializeTables/renames", e);
        }

        // Migrations: each in its own connection borrow + statement
        for (String sql : migrations) {
            try (Connection conn = getConnection();
                 Statement stmt = conn.createStatement()) {
                stmt.execute(sql);
            } catch (SQLException e) {
                String msg = e.getMessage();
                if (log != null && msg != null && !msg.contains("already exists") && !msg.contains("multiple primary keys")) {
                    log.warn("[BharatLogin] Migration note: {} — {}", sql.substring(0, Math.min(60, sql.length())), msg);
                }
            }
        }
    }

        public boolean isAvailable() {
        return dataSource != null && !dataSource.isClosed();
    }

    public void close() {
        if (dataSource != null && !dataSource.isClosed()) {
            dataSource.close();
        }
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  Core read operations
    // ──────────────────────────────────────────────────────────────────────────

        public String getUsernameByUUID(UUID uuid) {
        if (uuid == null) return null;
        String sql = "SELECT minecraft_username FROM users WHERE uuid = ? AND status != 'deleted' LIMIT 1";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, uuid.toString());
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return rs.getString("minecraft_username");
            }
        } catch (SQLException e) {
            err("getUsernameByUUID", e);
        }
        return null;
    }

public UUID getUUIDByUsername(String username) {
        String sql = "SELECT uuid FROM users WHERE LOWER(minecraft_username) = LOWER(?) AND status != 'deleted'";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    String uuidStr = rs.getString("uuid");
                    if (uuidStr != null) {
                        return UUID.fromString(uuidStr);
                    }
                }
            }
        } catch (SQLException e) {
            err("getUUIDByUsername", e);
        }
        return null;
    }

    public boolean isRegistered(String username) {
        // If they are CRACKED they must have a password, otherwise they are premium/bedrock.
        String sql = "SELECT 1 FROM users WHERE LOWER(minecraft_username) = LOWER(?) AND status != 'deleted' AND (player_type != 'cracked' OR ingame_password IS NOT NULL)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            err("isRegistered", e);
            return false;
        }
    }

    public String getPasswordHash(String username) {
        String sql = "SELECT ingame_password FROM users WHERE LOWER(minecraft_username) = LOWER(?) AND status != 'deleted'";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return rs.getString("ingame_password");
            }
        } catch (SQLException e) {
            err("getPasswordHash", e);
        }
        return null;
    }

    public String getOriginalCaseUsername(String username) {
        String sql = "SELECT original_case_username FROM users WHERE LOWER(minecraft_username) = LOWER(?) AND status != 'deleted'";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return rs.getString("original_case_username");
            }
        } catch (SQLException e) {
            err("getOriginalCaseUsername", e);
        }
        return null;
    }

    public void updatePremiumUUID(String username, UUID premiumUuid) {
        String sql = "UPDATE users SET premium_uuid = ? WHERE LOWER(minecraft_username) = LOWER(?) AND status != 'deleted'";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, premiumUuid.toString());
            pstmt.setString(2, username);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            err("updatePremiumUUID", e);
        }
    }

    public UUID getPremiumUUID(String username) {
        // ORDER BY ensures the premium row is always returned first if duplicate username rows exist
        String sql = "SELECT premium_uuid FROM users WHERE LOWER(minecraft_username) = LOWER(?) AND status != 'deleted' " +
                     "ORDER BY CASE player_type WHEN 'premium' THEN 0 WHEN 'bedrock' THEN 1 ELSE 2 END ASC " +
                     "LIMIT 1";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    String uuidStr = rs.getString("premium_uuid");
                    if (uuidStr != null && !uuidStr.isEmpty()) {
                        try { return UUID.fromString(uuidStr); } catch (Exception ignored) {}
                    }
                }
            }
        } catch (SQLException e) {
            err("getPremiumUUID", e);
        }
        return null;
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  Web Account Credential Initialization (AUTH-001 Scoped Row Update)
    // ──────────────────────────────────────────────────────────────────────────

    public record WebAccountRecord(long id, String uuid, String webPassword, String ingamePassword) {}

    /**
     * Retrieves an active web account row for credential verification during /login.
     * Rejects ambiguous states if multiple active rows match the lowercase username.
     */
    public WebAccountRecord getWebAccountForInitialization(String username) {
        String sql = "SELECT id, uuid, web_password, ingame_password FROM users " +
                     "WHERE LOWER(minecraft_username) = LOWER(?) AND status != 'deleted' " +
                     "LIMIT 2";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    long id = rs.getLong("id");
                    String uuid = rs.getString("uuid");
                    String webPass = rs.getString("web_password");
                    String ingamePass = rs.getString("ingame_password");
                    // Guard against ambiguous duplicate username rows: if a 2nd row exists, reject
                    if (rs.next()) {
                        if (log != null) log.error("[Security] Multiple active rows detected for username '{}'. Rejecting initialization.", username);
                        return null;
                    }
                    return new WebAccountRecord(id, uuid, webPass, ingamePass);
                }
            }
        } catch (SQLException e) {
            err("getWebAccountForInitialization", e);
        }
        return null;
    }

    /**
     * Atomically sets the in-game Argon2id password for an existing web account by exact row ID.
     * Binds the offline UUID if the row has uuid IS NULL, but refuses to silently overwrite a different non-null UUID.
     * Fails if ingame_password was already set concurrently.
     */
    public boolean initializeWebAccountPassword(long id, UUID playerUuid, String newArgonHash, String ip) {
        String sql = "UPDATE users SET " +
                     "  uuid = COALESCE(uuid, ?), " +
                     "  ingame_password = ?, " +
                     "  ip_address = ?, " +
                     "  updated_at = CURRENT_TIMESTAMP, " +
                     "  last_login = CURRENT_TIMESTAMP " +
                     "WHERE id = ? AND ingame_password IS NULL AND (uuid IS NULL OR uuid = ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, playerUuid.toString());
            pstmt.setString(2, newArgonHash);
            pstmt.setString(3, ip);
            pstmt.setLong(4, id);
            pstmt.setString(5, playerUuid.toString());
            int affected = pstmt.executeUpdate();
            if (affected == 1) {
                if (ip != null) logHistoricalIp(playerUuid, ip);
                return true;
            }
        } catch (SQLException e) {
            err("initializeWebAccountPassword", e);
        }
        return false;
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  register() — fully atomic UPSERT (fixes race condition C2)
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * Atomically registers a player or updates their existing record.
     *
     * Uses PostgreSQL INSERT ... ON CONFLICT (upsert) so two threads registering
     * the same username simultaneously cannot both insert — one wins, one updates.
     * This eliminates the SELECT + INSERT/UPDATE race condition.
     *
     * first_address is only set on insert, never on update (immutable registration IP).
     */
    public void register(UUID uuid, String username, String hash, String ip, String playerType) {
        if (playerType == null) playerType = "cracked";
        String sql = "INSERT INTO users " +
                     "(uuid, minecraft_username, original_case_username, ingame_password, ip_address, first_address, player_type, status, created_at, updated_at, last_login) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?::varchar, 'active', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP) " +
                     "ON CONFLICT (uuid) DO UPDATE SET " +
                     "  original_case_username = EXCLUDED.original_case_username, " +
                     "  ingame_password        = COALESCE(EXCLUDED.ingame_password, users.ingame_password), " +
                     "  player_type            = EXCLUDED.player_type, " +
                     "  ip_address             = EXCLUDED.ip_address, " +
                     "  status                 = 'active', " +
                     "  updated_at             = CURRENT_TIMESTAMP, " +
                     "  last_login             = CURRENT_TIMESTAMP " +
                     "  -- first_address is intentionally NOT updated (immutable)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, uuid.toString());
            pstmt.setString(2, username.toLowerCase());
            pstmt.setString(3, username);          // original case
            pstmt.setString(4, hash);
            pstmt.setString(5, ip);
            pstmt.setString(6, ip);                // first_address (only used on INSERT path)
            pstmt.setString(7, playerType);
            pstmt.executeUpdate();
            logHistoricalIp(uuid, ip);
            
            // Fire register event
            try {
                BharatLogin plugin = BharatLogin.getInstance();
                if (plugin != null && plugin.getServer() != null) {
                    plugin.getServer().getPlayer(uuid).ifPresent(player -> {
                        plugin.getServer().getEventManager().fire(new PlayerRegisterEvent(player));
                    });
                }
            } catch (Exception ignored) {}
        } catch (SQLException e) {
            err("register", e);
        }
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  IP history
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * Logs a player's IP into user_ips.
     * Uses UUID directly to avoid a sub-select, eliminating a redundant DB round-trip.
     * ON CONFLICT updates last_seen so the most recent login is always fresh.
     */
    private void logHistoricalIp(UUID uuid, String ip) {
        if (ip == null) return;
        String maskedIp = com.bharatmc.login.util.AuthUtils.getMaskedIP(ip);
        String sql = "INSERT INTO user_ips (user_id, ip_address, masked_ip) " +
                     "VALUES ((SELECT id FROM users WHERE uuid = ? LIMIT 1), ?, ?) " +
                     "ON CONFLICT (user_id, ip_address) DO UPDATE SET last_seen = CURRENT_TIMESTAMP, masked_ip = EXCLUDED.masked_ip";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, uuid.toString());
            pstmt.setString(2, ip);
            pstmt.setString(3, maskedIp);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            err("logHistoricalIp", e);
        }
    }

    public void logHistoricalIp(String username, String ip) {
        if (ip == null) return;
        String maskedIp = com.bharatmc.login.util.AuthUtils.getMaskedIP(ip);
        String sql = "INSERT INTO user_ips (user_id, ip_address, masked_ip) " +
                     "VALUES ((SELECT id FROM users WHERE LOWER(minecraft_username) = LOWER(?) AND status != 'deleted' LIMIT 1), ?, ?) " +
                     "ON CONFLICT (user_id, ip_address) DO UPDATE SET last_seen = CURRENT_TIMESTAMP, masked_ip = EXCLUDED.masked_ip";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, ip);
            pstmt.setString(3, maskedIp);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            err("logHistoricalIp(name)", e);
        }
    }

    public void logConnection(String username, String ip) {
        if (ip == null) return;
        String maskedIp = com.bharatmc.login.util.AuthUtils.getMaskedIP(ip);
        String sql = "INSERT INTO connection_logs (username, ip_address, masked_ip) VALUES (?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, ip);
            pstmt.setString(3, maskedIp);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            err("logConnection", e);
        }
    }

    public List<String> getRecentConnectionsByIP(String ip, int hours) {
        List<String> players = new ArrayList<>();
        String maskedIp = com.bharatmc.login.util.AuthUtils.getMaskedIP(ip);
        String sql = "SELECT DISTINCT username FROM connection_logs WHERE masked_ip = ? AND connected_at >= NOW() - INTERVAL '" + hours + " hours'";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, maskedIp);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    players.add(rs.getString("username"));
                }
            }
        } catch (SQLException e) {
            err("getRecentConnectionsByIP", e);
        }
        return players;
    }

    public void updateLogin(String username, UUID uuid, String ip) {
        if (uuid == null) return;
        // Primary update strictly by uuid so an account can never overwrite another player's row
        String sql = ip != null
            ? "UPDATE users SET original_case_username = ?, last_login = CURRENT_TIMESTAMP, ip_address = ? " +
              "WHERE uuid = ? AND status != 'deleted'"
            : "UPDATE users SET original_case_username = ?, last_login = CURRENT_TIMESTAMP " +
              "WHERE uuid = ? AND status != 'deleted'";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            if (ip != null) {
                pstmt.setString(2, ip);
                pstmt.setString(3, uuid.toString());
            } else {
                pstmt.setString(2, uuid.toString());
            }
            int updated = pstmt.executeUpdate();
            if (updated == 0) {
                // If not matched by UUID, update only if username matches AND uuid IS NULL / matches
                String fallbackSql = ip != null
                    ? "UPDATE users SET uuid = ?, original_case_username = ?, last_login = CURRENT_TIMESTAMP, ip_address = ? " +
                      "WHERE LOWER(minecraft_username) = LOWER(?) AND (uuid IS NULL OR uuid = ?) AND status != 'deleted'"
                    : "UPDATE users SET uuid = ?, original_case_username = ?, last_login = CURRENT_TIMESTAMP " +
                      "WHERE LOWER(minecraft_username) = LOWER(?) AND (uuid IS NULL OR uuid = ?) AND status != 'deleted'";
                try (PreparedStatement fallbackPstmt = conn.prepareStatement(fallbackSql)) {
                    fallbackPstmt.setString(1, uuid.toString());
                    fallbackPstmt.setString(2, username);
                    if (ip != null) {
                        fallbackPstmt.setString(3, ip);
                        fallbackPstmt.setString(4, username);
                        fallbackPstmt.setString(5, uuid.toString());
                    } else {
                        fallbackPstmt.setString(3, username);
                        fallbackPstmt.setString(4, uuid.toString());
                    }
                    fallbackPstmt.executeUpdate();
                }
            }
            if (ip != null) logHistoricalIp(uuid, ip);
        } catch (SQLException e) {
            err("updateLogin", e);
        }
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  2FA
    // ──────────────────────────────────────────────────────────────────────────

    public String get2FASecret(String username) {
        String sql = "SELECT totp_secret FROM users WHERE LOWER(minecraft_username) = LOWER(?) AND status != 'deleted'";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return rs.getString("totp_secret");
            }
        } catch (SQLException e) {
            err("get2FASecret", e);
        }
        return null;
    }

    public void set2FASecret(UUID uuid, String secret) {
        String sql = "UPDATE users SET totp_secret = ? WHERE uuid = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, secret);
            pstmt.setString(2, uuid.toString());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            err("set2FASecret", e);
        }
    }

    public boolean has2FA(String username) {
        return get2FASecret(username) != null;
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  Account lifecycle
    // ──────────────────────────────────────────────────────────────────────────

    public void unregister(UUID uuid) {
        String sql = "UPDATE users SET status = 'deleted', updated_at = CURRENT_TIMESTAMP WHERE uuid = ? AND status != 'deleted'";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, uuid.toString());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            err("unregister", e);
        }
    }

    public void unregisterByUsername(String username) {
        String sql = "UPDATE users SET status = 'deleted', updated_at = CURRENT_TIMESTAMP WHERE LOWER(minecraft_username) = LOWER(?) AND status != 'deleted'";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            err("unregisterByUsername", e);
        }
    }

    public void purge(UUID uuid) {
        String sql = "DELETE FROM users WHERE uuid = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, uuid.toString());
            pstmt.executeUpdate();
            wipeSocialData(uuid);
        } catch (SQLException e) {
            err("purge", e);
        }
    }

    public void wipeSocialData(UUID uuid) {
        // Each statement and its exact param count is explicit here.
        // The old "count '?' chars" trick misfired on queries like ?::text.
        record SqlParams(String sql, int paramCount) {}

        SqlParams[] ops = {
            new SqlParams("DELETE FROM social_mail WHERE receiver_uuid = ?", 1),
            new SqlParams("DELETE FROM social_friends WHERE requester = ? OR receiver = ?", 2),
            new SqlParams("DELETE FROM social_block WHERE blocker = ? OR blocked = ?", 2),
            new SqlParams("DELETE FROM social_status WHERE uuid = ?", 1),
            new SqlParams("DELETE FROM social_keys WHERE uuid = ?", 1),
            new SqlParams("INSERT INTO social_purged_users (uuid) VALUES (?) ON CONFLICT DO NOTHING", 1),
            // deleted_for is a jsonb array; append the uuid string to it for all messages involving this player
            new SqlParams("UPDATE social_messages SET deleted_for = COALESCE(deleted_for, '[]'::jsonb) || to_jsonb(?::text) WHERE sender_uuid = ? OR receiver_uuid = ?", 3),
            new SqlParams("UPDATE social_messages SET sender_name = 'Deleted User (' || sender_name || ')' WHERE sender_uuid = ?", 1),
            new SqlParams("UPDATE social_messages SET receiver_name = 'Deleted User (' || receiver_name || ')' WHERE receiver_uuid = ?", 1),
            new SqlParams("UPDATE social_mail SET sender_name = 'Deleted User (' || sender_name || ')' WHERE sender_uuid = ?", 1)
        };

        try (Connection conn = getConnection()) {
            conn.setAutoCommit(false);
            try {
                for (SqlParams op : ops) {
                    try (PreparedStatement pstmt = conn.prepareStatement(op.sql())) {
                        String id = uuid.toString();
                        for (int i = 1; i <= op.paramCount(); i++) {
                            pstmt.setString(i, id);
                        }
                        pstmt.executeUpdate();
                    }
                }
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                err("wipeSocialData", e);
            } finally {
                conn.setAutoCommit(true);
            }
        } catch (SQLException e) {
            err("wipeSocialData/conn", e);
        }
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  Setters
    // ──────────────────────────────────────────────────────────────────────────

    public void setPassword(UUID uuid, String newHash) {
        String sql;
        if (newHash == null) {
            // When switching to premium, clear BOTH passwords. Premium players use Mojang auth in-game 
            // and Login with Microsoft/Xbox on the website.
            sql = "UPDATE users SET ingame_password = NULL, web_password = NULL, updated_at = CURRENT_TIMESTAMP WHERE uuid = ? AND status != 'deleted'";
        } else {
            // When setting or changing a password, ONLY sync it to in-game. Web password should be managed separately.
            sql = "UPDATE users SET ingame_password = ?, updated_at = CURRENT_TIMESTAMP WHERE uuid = ? AND status != 'deleted'";
        }

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            if (newHash == null) {
                pstmt.setString(1, uuid.toString());
            } else {
                pstmt.setString(1, newHash);
                pstmt.setString(2, uuid.toString());
            }
            pstmt.executeUpdate();
        } catch (SQLException e) {
            err("setPassword", e);
        }
    }

    public void setEmail(UUID uuid, String email) {
        String sql = "UPDATE users SET email = ?, updated_at = CURRENT_TIMESTAMP WHERE uuid = ? AND status != 'deleted'";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, email);
            pstmt.setString(2, uuid.toString());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            err("setEmail", e);
        }
    }



    public void updateProfileData(UUID uuid, String fingerprintJson) {
        String sql = "UPDATE users SET profile_data = COALESCE(profile_data, '{}'::jsonb) || ?::jsonb, updated_at = CURRENT_TIMESTAMP WHERE uuid = ? AND status != 'deleted'";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setObject(1, fingerprintJson);
            pstmt.setString(2, uuid.toString());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            err("updateProfileData", e);
        }
    }

    public String getProfileData(UUID uuid) {
        String sql = "SELECT profile_data FROM users WHERE uuid = ? AND status != 'deleted'";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, uuid.toString());
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("profile_data");
                }
            }
        } catch (SQLException e) {
            err("getProfileData", e);
        }
        return null;
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  Account type
    // ──────────────────────────────────────────────────────────────────────────

    public void setAccountType(UUID uuid, String type) {
        String sql = "UPDATE users SET player_type = ?, updated_at = CURRENT_TIMESTAMP WHERE uuid = ? AND status != 'deleted'";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, type);
            pstmt.setString(2, uuid.toString());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            err("setAccountType", e);
        }
    }

    public String getAccountType(String username) {
        if (username == null) return null;
        boolean isBedrockName = username.startsWith(".");
        // If username starts with '.', prioritize 'bedrock'. Otherwise prioritize 'premium' > 'cracked' > 'bedrock'
        String sql = isBedrockName
            ? "SELECT player_type FROM users " +
              "WHERE LOWER(minecraft_username) = LOWER(?) AND status = 'active' " +
              "ORDER BY CASE player_type WHEN 'bedrock' THEN 0 WHEN 'premium' THEN 1 ELSE 2 END ASC LIMIT 1"
            : "SELECT player_type FROM users " +
              "WHERE LOWER(minecraft_username) = LOWER(?) AND status = 'active' " +
              "ORDER BY CASE player_type WHEN 'premium' THEN 0 WHEN 'cracked' THEN 1 ELSE 2 END ASC LIMIT 1";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    String playerType = rs.getString("player_type");
                    if (playerType != null) {
                        return playerType.toLowerCase();
                    }
                    return "cracked";
                }
            }
        } catch (SQLException e) {
            err("getAccountType", e);
        }
        return null; // Not registered
    }

    public String getAccountTypeByUUID(UUID uuid) {
        if (uuid == null) return null;
        String sql = "SELECT player_type FROM users WHERE uuid = ? AND status = 'active' LIMIT 1";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, uuid.toString());
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    String playerType = rs.getString("player_type");
                    if (playerType != null) {
                        return playerType.toLowerCase();
                    }
                    return "cracked";
                }
            }
        } catch (SQLException e) {
            err("getAccountTypeByUUID", e);
        }
        return null;
    }

    /**
     * Deletes any stale row(s) for the given username that use a DIFFERENT uuid.
     * Called by /forcepremium before switching a player's UUID to their real Mojang UUID,
     * preventing duplicate rows that cause getAccountType to randomly return the wrong type.
     */
    public void deleteStaleUsernameRows(String username, UUID keepUuid) {
        String sql = "DELETE FROM users WHERE LOWER(minecraft_username) = LOWER(?) AND uuid != ? AND status != 'deleted'";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, keepUuid.toString());
            int deleted = pstmt.executeUpdate();
            if (deleted > 0 && log != null) {
                log.info("[BharatLogin] deleteStaleUsernameRows: removed {} stale row(s) for {} (kept uuid={})", deleted, username, keepUuid);
            }
        } catch (SQLException e) {
            err("deleteStaleUsernameRows", e);
        }
    }

    /**
     * Purges duplicate Bedrock entries across dot-prefixed and bare usernames
     * (e.g. .windybat2403 vs windybat2403) so only the active player session's format is retained.
     * CRITICAL SECURITY GUARD: Must ONLY delete rows marked as player_type = 'bedrock' or having
     * a Floodgate UUID (MSB == 0L). It must NEVER touch a Java player row!
     */
    public void cleanupBedrockDuplicates(String currentUsername, UUID currentUuid) {
        if (currentUuid == null) return;
        String cleanName = com.bharatmc.login.util.AuthUtils.stripBedrockPrefix(currentUsername);
        String dotName = "." + cleanName;
        String oppositeName = currentUsername.startsWith(".") ? cleanName : dotName;

        // SOFT-DELETE instead of hard DELETE.
        // Hard DELETE fails with FK constraint violations from tables like push_subscriptions,
        // orders, cart_items etc. that have userId/user_id REFERENCES users(id).
        // Soft-delete (status='deleted') is safe — all lookup queries already filter
        // `status != 'deleted'` so the ghost row becomes invisible without touching FK children.
        // SECURITY: We explicitly restrict to player_type = 'bedrock' AND uuid != ? so legitimate Java accounts
        // (who have player_type 'cracked' or 'premium') can NEVER be deleted by a Bedrock connection!
        String sql = "UPDATE users SET status = 'deleted', updated_at = NOW() " +
                     "WHERE LOWER(minecraft_username) = LOWER(?) AND uuid != ? " +
                     "AND (player_type = 'bedrock' OR uuid LIKE '00000000-0000-0000-%') " +
                     "AND status != 'deleted'";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, oppositeName);
            pstmt.setString(2, currentUuid.toString());
            int updated = pstmt.executeUpdate();
            if (updated > 0 && log != null) {
                log.info("[BharatLogin] cleanupBedrockDuplicates: soft-deleted {} Bedrock ghost row(s) for '{}' (kept={}, bedrockUuid={})",
                    updated, oppositeName, currentUsername, currentUuid);
            }
        } catch (SQLException e) {
            err("cleanupBedrockDuplicates", e);
        }
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  Profile & Discord
    // ──────────────────────────────────────────────────────────────────────────

    public Map<String, Object> getProfile(UUID uuid) {
        String sql = "SELECT * FROM users WHERE uuid = ? AND status != 'deleted'";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, uuid.toString());
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Map<String, Object> profile = new HashMap<>();
                    String originalUsername = rs.getString("original_case_username");
                    if (originalUsername == null || originalUsername.isEmpty()) {
                        originalUsername = rs.getString("minecraft_username");
                    }
                    profile.put("username",           originalUsername);
                    profile.put("email",              rs.getString("email"));
                    profile.put("account_type",       rs.getString("player_type"));
                    profile.put("ip_address",         rs.getString("ip_address"));
                    profile.put("first_address",      rs.getString("first_address"));
                    profile.put("registration_date",  getSafeTimestamp(rs, "created_at"));
                    profile.put("last_login",         getSafeTimestamp(rs, "last_login"));
                    profile.put("discord_id",         rs.getString("discord_id"));
                    profile.put("premium_uuid",       rs.getString("premium_uuid"));
                    return profile;
                }
            }
        } catch (SQLException e) {
            err("getProfile", e);
        }
        return null;
    }



    // ──────────────────────────────────────────────────────────────────────────
    //  IP / Alt lookups
    // ──────────────────────────────────────────────────────────────────────────

    public List<String> getActivePlayersByIP(String ip) {
        List<String> players = new ArrayList<>();
        String maskedIp = com.bharatmc.login.util.AuthUtils.getMaskedIP(ip);
        String sql = "SELECT DISTINCT COALESCE(u.original_case_username, u.minecraft_username) AS display_name " +
                     "FROM users u JOIN user_ips ui ON u.id = ui.user_id " +
                     "WHERE ui.masked_ip = ? AND u.status != 'deleted'";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, maskedIp);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) players.add(rs.getString("display_name"));
            }
        } catch (SQLException e) {
            err("getActivePlayersByIP", e);
        }
        return players;
    }

    public List<String> getActiveCrackedPlayersByIP(String ip) {
        List<String> players = new ArrayList<>();
        String maskedIp = com.bharatmc.login.util.AuthUtils.getMaskedIP(ip);
        String sql = "SELECT DISTINCT COALESCE(u.original_case_username, u.minecraft_username) AS display_name " +
                     "FROM users u JOIN user_ips ui ON u.id = ui.user_id " +
                     "WHERE ui.masked_ip = ? AND u.status != 'deleted' " +
                     "AND u.player_type = 'cracked'";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, maskedIp);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) players.add(rs.getString("display_name"));
            }
        } catch (SQLException e) {
            err("getActiveCrackedPlayersByIP", e);
        }
        return players;
    }

    public List<String> getAllPlayersByIP(String ip) {
        List<String> players = new ArrayList<>();
        String maskedIp = com.bharatmc.login.util.AuthUtils.getMaskedIP(ip);
        String sql = "SELECT DISTINCT COALESCE(u.original_case_username, u.minecraft_username) AS display_name " +
                     "FROM users u JOIN user_ips ui ON u.id = ui.user_id WHERE ui.masked_ip = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, maskedIp);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) players.add(rs.getString("display_name"));
            }
        } catch (SQLException e) {
            err("getAllPlayersByIP", e);
        }
        return players;
    }

    public Map<String, List<String>> getAltNetworkBreakdown(UUID uuid) {
        Map<String, List<String>> network = new LinkedHashMap<>();
        // Use a Recursive CTE to find the full network of connected alt accounts (transitive closure)
        String sql = "WITH RECURSIVE AltNetwork AS (" +
                     "    SELECT id, 1 as depth FROM users WHERE uuid = ? " +
                     "    UNION " +
                     "    SELECT u.id, depth + 1 " +
                     "    FROM users u " +
                     "    JOIN user_ips ui1 ON u.id = ui1.user_id " +
                     "    JOIN user_ips ui2 ON ui1.masked_ip = ui2.masked_ip " +
                     "    JOIN AltNetwork an ON ui2.user_id = an.id " +
                     "    WHERE depth < 3" +
                     ") " +
                     "SELECT ui.ip_address, COALESCE(u.original_case_username, u.minecraft_username) AS display_name " +
                     "FROM users u " +
                     "JOIN AltNetwork an ON u.id = an.id " +
                     "JOIN user_ips ui ON u.id = ui.user_id " +
                     "ORDER BY ui.ip_address, display_name";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, uuid.toString());
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    String ip = rs.getString("ip_address");
                    String name = rs.getString("display_name");
                    network.computeIfAbsent(ip, k -> new ArrayList<>()).add(name);
                }
            }
        } catch (SQLException e) {
            err("getAltNetworkBreakdown", e);
        }
        return network;
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  History & Statistics
    // ──────────────────────────────────────────────────────────────────────────

    public int getAccountsLoggedFromIpInLast12Hours(String ip) {
        String sql = "SELECT COUNT(DISTINCT user_id) FROM user_ips WHERE ip_address = ? AND last_seen >= NOW() - INTERVAL '12 hours'";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, ip);
            try (ResultSet rs = pstmt.executeQuery()) {   // RS now explicitly closed
                if (rs.next()) return rs.getInt(1);
            }
        } catch (SQLException e) {
            err("getAccountsLoggedFromIpInLast12Hours", e);
        }
        return 0;
    }

    public List<Map<String, Object>> getAccountHistory(String username) {
        List<Map<String, Object>> history = new ArrayList<>();
        String sql = "SELECT id, status, created_at, updated_at FROM users WHERE LOWER(minecraft_username) = LOWER(?) ORDER BY created_at ASC";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Map<String, Object> record = new HashMap<>();
                    record.put("id",         rs.getInt("id"));
                    record.put("status",     rs.getString("status"));
                    record.put("created_at", getSafeTimestamp(rs, "created_at"));
                    record.put("updated_at", getSafeTimestamp(rs, "updated_at"));
                    history.add(record);
                }
            }
        } catch (SQLException e) {
            err("getAccountHistory", e);
        }
        return history;
    }

    public int getIpHistoryCount(String username) {
        String sql = "SELECT COUNT(*) FROM users u JOIN user_ips i ON u.id = i.user_id WHERE LOWER(u.minecraft_username) = LOWER(?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        } catch (SQLException e) {
            err("getIpHistoryCount", e);
        }
        return 0;
    }

    public List<Map<String, Object>> getIpHistoryPaginated(String username, int limit, int offset) {
        List<Map<String, Object>> history = new ArrayList<>();
        String sql = "SELECT u.id AS user_id, u.status, i.ip_address, i.first_seen, i.last_seen, i.masked_ip " +
                     "FROM users u JOIN user_ips i ON u.id = i.user_id " +
                     "WHERE LOWER(u.minecraft_username) = LOWER(?) " +
                     "ORDER BY i.last_seen DESC LIMIT ? OFFSET ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setInt(2, Math.max(1, limit));
            pstmt.setInt(3, Math.max(0, offset));
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Map<String, Object> record = new HashMap<>();
                    record.put("user_id",    rs.getInt("user_id"));
                    record.put("status",     rs.getString("status"));
                    record.put("ip_address", rs.getString("ip_address"));
                    record.put("masked_ip",  rs.getString("masked_ip"));
                    record.put("first_seen", getSafeTimestamp(rs, "first_seen"));
                    record.put("last_seen",  getSafeTimestamp(rs, "last_seen"));
                    history.add(record);
                }
            }
        } catch (SQLException e) {
            err("getIpHistoryPaginated", e);
        }
        return history;
    }

    public List<Map<String, Object>> getIpHistory(String username) {
        return getIpHistoryPaginated(username, 50, 0);
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  Role & Web
    // ──────────────────────────────────────────────────────────────────────────

    public String getRole(String username) {
        String sql = "SELECT role FROM users WHERE LOWER(minecraft_username) = LOWER(?) AND status != 'deleted' LIMIT 1";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    String role = rs.getString("role");
                    return role != null ? role : "default";
                }
            }
        } catch (SQLException e) {
            // Column may not exist on very old installs — return safe default
            if (log != null) log.warn("[BharatLogin] getRole failed for {}: {}", username, e.getMessage());
        }
        return "default";
    }



    public String getWebPasswordHash(String username) {
        String sql = "SELECT web_password FROM users WHERE LOWER(minecraft_username) = LOWER(?) AND status != 'deleted'";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return rs.getString("web_password");
            }
        } catch (SQLException e) {
            err("getWebPasswordHash", e);
        }
        return null;
    }

    public boolean hasWebAccount(String username) {
        return getWebPasswordHash(username) != null;
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  IP Account-Limit Whitelist
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * Adds or updates an IP-limit whitelist exemption for a username.
     * Upsert: if already whitelisted, updates the admin/reason/linkedWith/timestamp.
     *
     * @param linkedWith optional username this player is sharing an IP with (e.g. sibling) — null if not specified
     */
    public void addIpWhitelist(String username, String whitelistedBy, String linkedWith, String reason) {
        String sql = "INSERT INTO ip_whitelist (username, whitelisted_by, linked_with, reason, whitelisted_at) " +
                     "VALUES (LOWER(?), ?, ?, ?, CURRENT_TIMESTAMP) " +
                     "ON CONFLICT (username) DO UPDATE SET " +
                     "  whitelisted_by = EXCLUDED.whitelisted_by, " +
                     "  linked_with    = EXCLUDED.linked_with, " +
                     "  reason         = EXCLUDED.reason, " +
                     "  whitelisted_at = CURRENT_TIMESTAMP";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, whitelistedBy);
            pstmt.setString(3, linkedWith);   // nullable — fine to pass null here
            pstmt.setString(4, reason != null ? reason : "No reason provided");
            pstmt.executeUpdate();
        } catch (SQLException e) {
            err("addIpWhitelist", e);
        }
    }

    /**
     * Removes a username from the IP-limit whitelist.
     * Returns true if a row was actually deleted.
     */
    public boolean removeIpWhitelist(String username) {
        String sql = "DELETE FROM ip_whitelist WHERE username = LOWER(?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            err("removeIpWhitelist", e);
            return false;
        }
    }

    /**
     * Returns audit info for a whitelisted username, or null if not whitelisted.
     * Keys: whitelisted_by, linked_with (nullable), reason, whitelisted_at
     */
    public Map<String, Object> getIpWhitelistInfo(String username) {
        String sql = "SELECT whitelisted_by, linked_with, reason, whitelisted_at FROM ip_whitelist WHERE username = LOWER(?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Map<String, Object> info = new HashMap<>();
                    info.put("whitelisted_by", rs.getString("whitelisted_by"));
                    info.put("linked_with",    rs.getString("linked_with"));   // may be null
                    info.put("reason",         rs.getString("reason"));
                    info.put("whitelisted_at", getSafeTimestamp(rs, "whitelisted_at"));
                    return info;
                }
            }
        } catch (SQLException e) {
            err("getIpWhitelistInfo", e);
        }
        return null;
    }

    /**
     * Returns all whitelisted usernames with their audit data.
     * Keys per entry: username, whitelisted_by, linked_with (nullable), reason, whitelisted_at
     */
    public List<Map<String, Object>> getAllIpWhitelisted() {
        List<Map<String, Object>> list = new ArrayList<>();
        String sql = "SELECT username, whitelisted_by, linked_with, reason, whitelisted_at FROM ip_whitelist ORDER BY whitelisted_at DESC";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                Map<String, Object> info = new HashMap<>();
                info.put("username",       rs.getString("username"));
                info.put("whitelisted_by", rs.getString("whitelisted_by"));
                info.put("linked_with",    rs.getString("linked_with"));   // may be null
                info.put("reason",         rs.getString("reason"));
                info.put("whitelisted_at", getSafeTimestamp(rs, "whitelisted_at"));
                list.add(info);
            }
        } catch (SQLException e) {
            err("getAllIpWhitelisted", e);
        }
        return list;
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  Anti-VPN Bypass Whitelist
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * Whitelists a Minecraft username (case-insensitive) to bypass all VPN/proxy checks.
     * Works for both Java Premium and Cracked players.
     */
    public void addVpnWhitelist(String username, String whitelistedBy, String reason) {
        String sql = "INSERT INTO vpn_whitelist (username, whitelisted_by, reason, whitelisted_at) " +
                     "VALUES (LOWER(?), ?, ?, CURRENT_TIMESTAMP) " +
                     "ON CONFLICT (username) DO UPDATE SET " +
                     "  whitelisted_by = EXCLUDED.whitelisted_by, " +
                     "  reason         = EXCLUDED.reason, " +
                     "  whitelisted_at = CURRENT_TIMESTAMP";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, whitelistedBy);
            pstmt.setString(3, reason != null ? reason : "No reason provided");
            pstmt.executeUpdate();
        } catch (SQLException e) {
            err("addVpnWhitelist", e);
        }
    }

    /**
     * Removes a Minecraft username from the Anti-VPN bypass whitelist.
     */
    public boolean removeVpnWhitelist(String username) {
        String sql = "DELETE FROM vpn_whitelist WHERE username = LOWER(?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            err("removeVpnWhitelist", e);
            return false;
        }
    }

    /**
     * Returns true if the player username is whitelisted to bypass all VPN checks.
     */
    public boolean isVpnWhitelisted(String username) {
        if (username == null || username.isBlank()) return false;
        String sql = "SELECT 1 FROM vpn_whitelist WHERE username = LOWER(?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            err("isVpnWhitelisted", e);
            return false;
        }
    }

    /**
     * Returns audit info for a VPN-whitelisted user, or null if not whitelisted.
     */
    public Map<String, Object> getVpnWhitelistInfo(String username) {
        if (username == null || username.isBlank()) return null;
        String sql = "SELECT username, whitelisted_by, reason, whitelisted_at FROM vpn_whitelist WHERE username = LOWER(?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Map<String, Object> info = new HashMap<>();
                    info.put("username", rs.getString("username"));
                    info.put("whitelisted_by", rs.getString("whitelisted_by"));
                    info.put("reason", rs.getString("reason"));
                    info.put("whitelisted_at", getSafeTimestamp(rs, "whitelisted_at"));
                    return info;
                }
            }
        } catch (SQLException e) {
            err("getVpnWhitelistInfo", e);
        }
        return null;
    }

    /**
     * Returns all VPN-whitelisted players.
     */
    public List<Map<String, Object>> getAllVpnWhitelisted() {
        List<Map<String, Object>> list = new ArrayList<>();
        String sql = "SELECT username, whitelisted_by, reason, whitelisted_at FROM vpn_whitelist ORDER BY whitelisted_at DESC";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                Map<String, Object> info = new HashMap<>();
                info.put("username", rs.getString("username"));
                info.put("whitelisted_by", rs.getString("whitelisted_by"));
                info.put("reason", rs.getString("reason"));
                info.put("whitelisted_at", getSafeTimestamp(rs, "whitelisted_at"));
                list.add(info);
            }
        } catch (SQLException e) {
            err("getAllVpnWhitelisted", e);
        }
        return list;
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  Blacklists
    // ──────────────────────────────────────────────────────────────────────────

    public void addBlacklist(String target, String targetType, String reason) {
        String sql = "INSERT INTO blacklists (target, target_type, reason) VALUES (?, ?, ?) ON CONFLICT (target) DO UPDATE SET reason = EXCLUDED.reason, created_at = CURRENT_TIMESTAMP";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, target.toLowerCase());
            pstmt.setString(2, targetType);
            pstmt.setString(3, reason);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            err("addBlacklist", e);
        }
    }

    public void removeBlacklist(String target) {
        String sql = "DELETE FROM blacklists WHERE target = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, target.toLowerCase());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            err("removeBlacklist", e);
        }
    }

    public String isBlacklisted(String target) {
        String sql = "SELECT reason FROM blacklists WHERE target = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, target.toLowerCase());
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("reason");
                }
            }
        } catch (SQLException e) {
            err("isBlacklisted", e);
        }
        return null;
    }
}
