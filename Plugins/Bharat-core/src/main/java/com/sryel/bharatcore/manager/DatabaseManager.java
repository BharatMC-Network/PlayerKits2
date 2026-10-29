package com.sryel.bharatcore.manager;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import com.sryel.bharatcore.BharatCore;
import org.sqlite.SQLiteConfig;

import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.UUID;

public class DatabaseManager {

    private final BharatCore plugin;
    private HikariDataSource dataSource;
    private String storageType;
    private boolean initializing = false;
    private final java.util.concurrent.ExecutorService dbExecutor;

    public DatabaseManager(BharatCore plugin) {
        this.plugin = plugin;
        this.storageType = plugin.getConfig().getString("storage.type", "H2").toUpperCase();
        
        // Dedicated high-performance thread pool for DB operations
        this.dbExecutor = java.util.concurrent.Executors.newFixedThreadPool(4, runnable -> {
            Thread thread = new Thread(runnable, "BharatCore-DB-Pool");
            thread.setDaemon(true);
            return thread;
        });
        
        preLoadClasses();
        initializeStorage();
    }

    private void preLoadClasses() {
        try {
            // Pre-load H2 classes (NOT relocated - H2 must use its real package names
            // because it stores class names as raw strings inside .mv.db binary files).
            Class.forName("org.h2.Driver");
            Class.forName("org.h2.jdbc.JdbcConnection");
            Class.forName("org.h2.engine.Session");
            Class.forName("org.h2.message.DbException");
            Class.forName("org.h2.mvstore.MVStore");
            Class.forName("org.h2.mvstore.db.NullValueDataType");
            Class.forName("org.sqlite.JDBC");
            
            // Relocated Hikari
            String hikariBase = "com.sryel.bharatcore.lib.hikari.";
            Class.forName(hikariBase + "HikariConfig");
            Class.forName(hikariBase + "HikariDataSource");
            Class.forName(hikariBase + "pool.HikariPool");
            Class.forName(hikariBase + "pool.PoolBase");
            Class.forName(hikariBase + "util.DriverDataSource");
            Class.forName(hikariBase + "pool.PoolEntry");
        } catch (Exception ignored) {
            // Some might not be present if shaded differently
        }
    }

    private void initializeStorage() {
        if (storageType.equals("H2") || storageType.equals("MYSQL") || storageType.equals("POSTGRES") || storageType.equals("SQLITE")) {
            setupSql();
            createTables();
        } else {
            plugin.getLogger().warning("Unknown or unsupported storage type '" + storageType + "'. Falling back to H2.");
            this.storageType = "H2";
            setupSql();
            createTables();
        }
    }

    private void setupSql() {
        HikariConfig config = new HikariConfig();
        String host = plugin.getConfig().getString("storage.host", "localhost");
        String port = plugin.getConfig().getString("storage.port", "5432");
        String database = plugin.getConfig().getString("storage.name", "bharatmc");
        String user = plugin.getConfig().getString("storage.user", "postgres");
        String pass = plugin.getConfig().getString("storage.password", "");

        if (storageType.equals("H2")) {
            File dbFile = new File(plugin.getDataFolder(), "storage/data");
            if (!dbFile.getParentFile().exists()) dbFile.getParentFile().mkdirs();
            config.setJdbcUrl("jdbc:h2:" + dbFile.getAbsolutePath() + ";AUTO_SERVER=TRUE;DB_CLOSE_DELAY=-1");
            config.setDriverClassName("org.h2.Driver");
        } else if (storageType.equals("SQLITE")) {
            File dbFile = new File(plugin.getDataFolder(), "storage/data.db");
            if (!dbFile.getParentFile().exists()) dbFile.getParentFile().mkdirs();
            SQLiteConfig sqliteConfig = new SQLiteConfig();
            sqliteConfig.setJournalMode(SQLiteConfig.JournalMode.WAL);
            sqliteConfig.setSynchronous(SQLiteConfig.SynchronousMode.NORMAL);
            sqliteConfig.setBusyTimeout(30000);
            config.setJdbcUrl("jdbc:sqlite:" + dbFile.getAbsolutePath());
            config.setDataSourceProperties(sqliteConfig.toProperties());
            config.setDriverClassName("org.sqlite.JDBC");
        } else if (storageType.equals("POSTGRES")) {
            config.setJdbcUrl("jdbc:postgresql://" + host + ":" + port + "/" + database);
            config.setDriverClassName("org.postgresql.Driver");
        } else {
            config.setJdbcUrl("jdbc:mysql://" + host + ":" + port + "/" + database);
            config.setDriverClassName("com.mysql.cj.jdbc.Driver");
        }

        config.setUsername(user);
        config.setPassword(pass);
        
        // Premium Optimizations
        config.addDataSourceProperty("cachePrepStmts", "true");
        config.addDataSourceProperty("prepStmtCacheSize", "250");
        config.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");
        
        int poolSize = plugin.getConfig().getInt("storage.pool-size", 15);
        int connTimeout = plugin.getConfig().getInt("storage.connection-timeout-ms", 15000);
        if (storageType.equals("SQLITE")) {
            config.setMaximumPoolSize(1);
            config.setMinimumIdle(1);
            config.setMaxLifetime(0);
            config.setIdleTimeout(0);
            config.setKeepaliveTime(0);
        } else {
            config.setMaximumPoolSize(poolSize);
        }
        config.setConnectionTimeout(connTimeout);

        try {
            this.initializing = true;
            this.dataSource = new HikariDataSource(config);
            this.initializing = false;
            plugin.getLogger().info("Successfully initialized " + storageType + " storage engine.");
        } catch (Exception e) {
            this.initializing = false;
            plugin.getLogger().severe("Failed to initialize " + storageType + " storage: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void createTables() {
        if (dataSource == null) return;
        try (Connection con = dataSource.getConnection();
             Statement stmt = con.createStatement()) {
            
            stmt.execute("CREATE TABLE IF NOT EXISTS bharat_stats (" +
                    "uuid VARCHAR(36) PRIMARY KEY, " +
                    "player_name VARCHAR(16), " +
                    "kills INT DEFAULT 0, " +
                    "deaths INT DEFAULT 0, " +
                    "spear_kills INT DEFAULT 0, " +
                    "is_nicked BOOLEAN DEFAULT FALSE, " +
                    "last_join TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");

            stmt.execute("CREATE TABLE IF NOT EXISTS bharat_profiles (" +
                    "uuid VARCHAR(36) PRIMARY KEY, " +
                    "name VARCHAR(16) NOT NULL, " +
                    "first_login BIGINT NOT NULL, " +
                    "last_login BIGINT NOT NULL, " +
                    "playtime BIGINT DEFAULT 0, " +
                    "tokens BIGINT DEFAULT 0, " +
                    "jail_count INT DEFAULT 0" +
                    ")");
            
            // Add jail_count and last_jailed_at if missing
            try {
                stmt.execute("ALTER TABLE bharat_profiles ADD COLUMN jail_count INT DEFAULT 0");
            } catch (SQLException ignored) {}
            try {
                stmt.execute("ALTER TABLE bharat_profiles ADD COLUMN last_jailed_at BIGINT DEFAULT 0");
            } catch (SQLException ignored) {}

            // Table Updates & Migrations
            executeAlter(stmt, "bharat_stats", "ADD COLUMN spear_kills INT DEFAULT 0");
            executeAlter(stmt, "bharat_stats", "ADD COLUMN mentions_enabled BOOLEAN DEFAULT TRUE");
            executeAlter(stmt, "bharat_stats", "ADD COLUMN playtime_seconds BIGINT DEFAULT 0");
            executeAlter(stmt, "bharat_stats", "ADD COLUMN tpa_enabled BOOLEAN DEFAULT TRUE");
            executeAlter(stmt, "bharat_stats", "ADD COLUMN public_chat_visible BOOLEAN DEFAULT TRUE");
            executeAlter(stmt, "bharat_stats", "ADD COLUMN dms_enabled BOOLEAN DEFAULT TRUE");
            executeAlter(stmt, "bharat_stats", "ADD COLUMN death_messages_enabled BOOLEAN DEFAULT TRUE");
            executeAlter(stmt, "bharat_stats", "ADD COLUMN balance DOUBLE DEFAULT 0.0");
            executeAlter(stmt, "bharat_stats", "ADD COLUMN shards DOUBLE DEFAULT 0.0");
            executeAlter(stmt, "bharat_stats", "ADD COLUMN is_nicked BOOLEAN DEFAULT FALSE");
            executeAlter(stmt, "bharat_stats", "ADD COLUMN metadata TEXT");
            executeAlter(stmt, "bharat_stats", "ADD COLUMN payments_enabled BOOLEAN DEFAULT TRUE");
            executeAlter(stmt, "bharat_stats", "ADD COLUMN inventory_data TEXT");
            executeAlter(stmt, "bharat_stats", "ADD COLUMN enderchest_data TEXT");
            executeAlter(stmt, "bharat_stats", "ADD COLUMN night_vision_enabled BOOLEAN DEFAULT FALSE");
            executeAlter(stmt, "bharat_stats", "ADD COLUMN social_spy_enabled BOOLEAN DEFAULT FALSE");
            executeAlter(stmt, "bharat_stats", "ADD COLUMN glow_color VARCHAR(32)");
            executeAlter(stmt, "bharat_stats", "ADD COLUMN equipped_tag VARCHAR(32)");
            executeAlter(stmt, "bharat_stats", "ADD COLUMN equipped_name_color VARCHAR(32)");
            executeAlter(stmt, "bharat_stats", "ADD COLUMN equipped_chat_color VARCHAR(32)");
            executeAlter(stmt, "bharat_stats", "ADD COLUMN unlocked_chat_colors TEXT");
            executeAlter(stmt, "bharat_stats", "ADD COLUMN claimed_playtime_levels TEXT");
            executeAlter(stmt, "bharat_stats", "ADD COLUMN last_claimed_date VARCHAR(10)");
            executeAlter(stmt, "bharat_stats", "ADD COLUMN web_role VARCHAR(255) DEFAULT 'user'");
            executeAlter(stmt, "bharat_stats", "ADD COLUMN god_time_seconds BIGINT DEFAULT 0");
            executeAlter(stmt, "bharat_stats", "ADD COLUMN fly_time_limit BIGINT DEFAULT -1");
            executeAlter(stmt, "bharat_stats", "ADD COLUMN fly_time_elapsed BIGINT DEFAULT 0");
            executeAlter(stmt, "bharat_stats", "ADD COLUMN fly_time_bank BIGINT DEFAULT 0");
            executeAlter(stmt, "bharat_stats", "ADD COLUMN team_cooldown_expiry BIGINT DEFAULT 0");
            executeAlter(stmt, "bharat_stats", "ADD COLUMN auto_vanish_enabled BOOLEAN DEFAULT TRUE");

            // Shard Shop Table
            stmt.execute("CREATE TABLE IF NOT EXISTS bharat_shard_shop (" +
                         "slot INT PRIMARY KEY, " +
                         "material VARCHAR(64), " +
                         "price DOUBLE, " +
                         "commands TEXT, " +
                         "display_name VARCHAR(128))");

            // Team Tables
            stmt.execute("CREATE TABLE IF NOT EXISTS bharat_teams (" +
                    "leader_uuid VARCHAR(36) PRIMARY KEY, " +
                    "name VARCHAR(16) UNIQUE, " +
                    "home_world VARCHAR(64), " +
                    "home_x DOUBLE, " +
                    "home_y DOUBLE, " +
                    "home_z DOUBLE, " +
                    "is_open BOOLEAN DEFAULT FALSE, " +
                    "friendly_fire BOOLEAN DEFAULT FALSE, " +
                    "ec_data TEXT, " +
                    "kills INT DEFAULT 0, " +
                    "deaths INT DEFAULT 0, " +
                    "team_level INT DEFAULT 1, " +
                    "experience DOUBLE DEFAULT 0.0, " +
                    "balance DOUBLE DEFAULT 0.0)");
            
            executeAlter(stmt, "bharat_teams", "ADD COLUMN team_level INT DEFAULT 1");
            executeAlter(stmt, "bharat_teams", "ADD COLUMN experience DOUBLE DEFAULT 0.0");
            executeAlter(stmt, "bharat_teams", "ADD COLUMN balance DOUBLE DEFAULT 0.0");
            executeAlter(stmt, "bharat_teams", "ADD COLUMN description VARCHAR(128) DEFAULT 'No description set.'");
            executeAlter(stmt, "bharat_teams", "ADD COLUMN extra_slots INT DEFAULT 0");
            executeAlter(stmt, "bharat_teams", "ADD COLUMN extra_allies INT DEFAULT 0");
            executeAlter(stmt, "bharat_teams", "ADD COLUMN extra_warps INT DEFAULT 0");
            executeAlter(stmt, "bharat_teams", "ADD COLUMN extra_homes INT DEFAULT 0");
            executeAlter(stmt, "bharat_teams", "ADD COLUMN kick_timestamp BIGINT DEFAULT 0");
            executeAlter(stmt, "bharat_teams", "ADD COLUMN team_color VARCHAR(32) DEFAULT '<gray>'");

            // Team Warps Table
            stmt.execute("CREATE TABLE IF NOT EXISTS bharat_team_warps (" +
                    "leader_uuid VARCHAR(36), " +
                    "name VARCHAR(32), " +
                    "world VARCHAR(64), " +
                    "x DOUBLE, " +
                    "y DOUBLE, " +
                    "z DOUBLE, " +
                    "yaw FLOAT, " +
                    "pitch FLOAT, " +
                    "PRIMARY KEY (leader_uuid, name))");

            // Team Homes Table
            stmt.execute("CREATE TABLE IF NOT EXISTS bharat_team_homes (" +
                    "leader_uuid VARCHAR(36), " +
                    "name VARCHAR(32), " +
                    "world VARCHAR(64), " +
                    "x DOUBLE, " +
                    "y DOUBLE, " +
                    "z DOUBLE, " +
                    "yaw FLOAT, " +
                    "pitch FLOAT, " +
                    "PRIMARY KEY (leader_uuid, name))");

            // Team Logs Table
            stmt.execute("CREATE TABLE IF NOT EXISTS bharat_team_logs (" +
                    "leader_uuid VARCHAR(36), " +
                    "log_entry TEXT, " +
                    "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
            stmt.execute("CREATE INDEX IF NOT EXISTS idx_team_logs_leader ON bharat_team_logs (leader_uuid)");

            // Homes Table
            stmt.execute("CREATE TABLE IF NOT EXISTS bharat_homes (" +
                    "uuid VARCHAR(36), " +
                    "name VARCHAR(32), " +
                    "world VARCHAR(64), " +
                    "x DOUBLE, " +
                    "y DOUBLE, " +
                    "z DOUBLE, " +
                    "yaw FLOAT, " +
                    "pitch FLOAT, " +
                    "is_public BOOLEAN DEFAULT FALSE, " +
                    "PRIMARY KEY (uuid, name))");

            executeAlter(stmt, "bharat_homes", "ADD COLUMN is_public BOOLEAN DEFAULT FALSE");

            stmt.execute("CREATE TABLE IF NOT EXISTS bharat_team_members (" +
                    "leader_uuid VARCHAR(36), " +
                    "member_uuid VARCHAR(36), " +
                    "role VARCHAR(16) DEFAULT 'MEMBER', " +
                    "joined_at BIGINT DEFAULT 0, " +
                    "PRIMARY KEY (leader_uuid, member_uuid))");

            executeAlter(stmt, "bharat_team_members", "ADD COLUMN role VARCHAR(16) DEFAULT 'MEMBER'");
            executeAlter(stmt, "bharat_team_members", "ADD COLUMN joined_at BIGINT DEFAULT 0");
            executeAlter(stmt, "bharat_team_members", "ADD COLUMN mobs_killed INT DEFAULT 0");
            executeAlter(stmt, "bharat_team_members", "ADD COLUMN blocks_placed BIGINT DEFAULT 0");
            executeAlter(stmt, "bharat_team_members", "ADD COLUMN blocks_broken BIGINT DEFAULT 0");
            executeAlter(stmt, "bharat_team_members", "ADD COLUMN playtime_seconds BIGINT DEFAULT 0");

            // Team Mailbox Table
            if (storageType.equals("POSTGRES")) {
                stmt.execute("CREATE TABLE IF NOT EXISTS bharat_team_mailbox (" +
                        "id SERIAL PRIMARY KEY, " +
                        "team_id VARCHAR(36), " +
                        "sender_name VARCHAR(16), " +
                        "item_data TEXT, " +
                        "sent_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
            } else if (storageType.equals("SQLITE")) {
                stmt.execute("CREATE TABLE IF NOT EXISTS bharat_team_mailbox (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "team_id VARCHAR(36) NOT NULL, " +
                    "sender_name VARCHAR(16) NOT NULL, " +
                    "item_data TEXT NOT NULL, " +
                    "sent_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                    "FOREIGN KEY (team_id) REFERENCES bharat_teams(leader_uuid) ON DELETE CASCADE" +
                    ")");
            } else {
                stmt.execute("CREATE TABLE IF NOT EXISTS bharat_team_mailbox (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "team_id VARCHAR(36) NOT NULL, " +
                    "sender_name VARCHAR(16) NOT NULL, " +
                    "item_data TEXT NOT NULL, " +
                    "sent_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                    "FOREIGN KEY (team_id) REFERENCES bharat_teams(leader_uuid) ON DELETE CASCADE" +
                    ")");
            }
            stmt.execute("CREATE INDEX IF NOT EXISTS idx_team_mailbox_team ON bharat_team_mailbox (team_id)");

            // Jail Module
            stmt.execute("CREATE TABLE IF NOT EXISTS bharat_jails (" +
                    "name VARCHAR(32) PRIMARY KEY, " +
                    "world VARCHAR(64), " +
                    "min_x DOUBLE PRECISION, min_y DOUBLE PRECISION, min_z DOUBLE PRECISION, " +
                    "max_x DOUBLE PRECISION, max_y DOUBLE PRECISION, max_z DOUBLE PRECISION, " +
                    "spawn_x DOUBLE PRECISION, spawn_y DOUBLE PRECISION, spawn_z DOUBLE PRECISION, " +
                    "spawn_yaw FLOAT, spawn_pitch FLOAT" +
                    ")");

            stmt.execute("CREATE TABLE IF NOT EXISTS bharat_jail_data (" +
                    "uuid VARCHAR(36) PRIMARY KEY, " +
                    "jail_name VARCHAR(32) NOT NULL, " +
                    "time_left BIGINT NOT NULL, " +
                    "initial_time BIGINT NOT NULL, " +
                    "blocks_left INT DEFAULT 0, " +
                    "reason VARCHAR(255), " +
                    "jailed_by VARCHAR(36), " +
                    "jailed_at BIGINT NOT NULL, " +
                    "previous_inventory TEXT, " +
                    "FOREIGN KEY (uuid) REFERENCES bharat_profiles(uuid) ON DELETE CASCADE" +
                    ")");

            // Team Ally Table
            stmt.execute("CREATE TABLE IF NOT EXISTS bharat_team_allies (" +
                    "leader_a VARCHAR(36), " +
                    "leader_b VARCHAR(36), " +
                    "PRIMARY KEY (leader_a, leader_b))");
            stmt.execute("CREATE INDEX IF NOT EXISTS idx_team_allies_a ON bharat_team_allies (leader_a)");

            // Social Tables
            stmt.execute("CREATE TABLE IF NOT EXISTS bharat_ignores (" +
                    "uuid VARCHAR(36), " +
                    "ignored_uuid VARCHAR(36), " +
                    "PRIMARY KEY (uuid, ignored_uuid))");

            if (storageType.equals("POSTGRES")) {
                stmt.execute("CREATE TABLE IF NOT EXISTS bharat_mail (" +
                        "id SERIAL PRIMARY KEY, " +
                        "receiver_uuid VARCHAR(36), " +
                        "sender_name VARCHAR(16), " +
                        "message TEXT, " +
                        "sent_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
            } else if (storageType.equals("SQLITE")) {
                stmt.execute("CREATE TABLE IF NOT EXISTS bharat_mail (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "receiver_uuid VARCHAR(36), " +
                        "sender_name VARCHAR(16), " +
                        "message TEXT, " +
                        "sent_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
            } else {
                stmt.execute("CREATE TABLE IF NOT EXISTS bharat_mail (" +
                        "id INT AUTO_INCREMENT PRIMARY KEY, " +
                        "receiver_uuid VARCHAR(36), " +
                        "sender_name VARCHAR(16), " +
                        "message TEXT, " +
                        "sent_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
            }

            // Economy History Table
            if (storageType.equals("POSTGRES")) {
                stmt.execute("CREATE TABLE IF NOT EXISTS bharat_economy_history (" +
                        "id SERIAL PRIMARY KEY, " +
                        "sender_uuid VARCHAR(36), " +
                        "receiver_uuid VARCHAR(36), " +
                        "amount DOUBLE PRECISION, " +
                        "type VARCHAR(16), " +
                        "details TEXT, " +
                        "timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
            } else if (storageType.equals("SQLITE")) {
                stmt.execute("CREATE TABLE IF NOT EXISTS bharat_economy_history (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "sender_uuid VARCHAR(36), " +
                        "receiver_uuid VARCHAR(36), " +
                        "amount DOUBLE, " +
                        "type VARCHAR(16), " +
                        "details TEXT, " +
                        "timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
            } else {
                stmt.execute("CREATE TABLE IF NOT EXISTS bharat_economy_history (" +
                        "id INT AUTO_INCREMENT PRIMARY KEY, " +
                        "sender_uuid VARCHAR(36), " +
                        "receiver_uuid VARCHAR(36), " +
                        "amount DOUBLE, " +
                        "type VARCHAR(16), " +
                        "details TEXT, " +
                        "timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
            }

            executeAlter(stmt, "bharat_economy_history", "ADD COLUMN details TEXT");

            // AFK Zones Table
            if (storageType.equals("POSTGRES")) {
                stmt.execute("CREATE TABLE IF NOT EXISTS bharat_afk_zones (" +
                        "name VARCHAR(64) PRIMARY KEY, " +
                        "world VARCHAR(64), " +
                        "minX INT, minY INT, minZ INT, " +
                        "maxX INT, maxY INT, maxZ INT, " +
                        "reward DOUBLE PRECISION, " +
                        "commands TEXT)");
            } else {
                stmt.execute("CREATE TABLE IF NOT EXISTS bharat_afk_zones (" +
                    "name VARCHAR(36) PRIMARY KEY, " +
                    "world VARCHAR(64), " +
                    "minX INT, minY INT, minZ INT, " +
                    "maxX INT, maxY INT, maxZ INT, " +
                    "reward DOUBLE, " +
                    "commands TEXT)");
            }
            // Migration: add commands column to existing servers that were created before it was added
            executeAlter(stmt, "bharat_afk_zones", "ADD COLUMN commands TEXT");


            // Add Indices for performance optimization (HuskHomes Logic)
            stmt.execute("CREATE INDEX IF NOT EXISTS idx_team_members_member ON bharat_team_members (member_uuid)");
            stmt.execute("CREATE INDEX IF NOT EXISTS idx_homes_uuid ON bharat_homes (uuid)");
            stmt.execute("CREATE INDEX IF NOT EXISTS idx_ignores_uuid ON bharat_ignores (uuid)");
            stmt.execute("CREATE INDEX IF NOT EXISTS idx_mail_receiver ON bharat_mail (receiver_uuid)");
            
            if (storageType.equals("POSTGRES")) {
                stmt.execute("CREATE INDEX IF NOT EXISTS idx_eco_history_sender ON bharat_economy_history (sender_uuid)");
                stmt.execute("CREATE INDEX IF NOT EXISTS idx_eco_history_receiver ON bharat_economy_history (receiver_uuid)");
            }

        } catch (SQLException e) {
            plugin.getLogger().severe("Error creating SQL tables or indices: " + e.getMessage());
        }
    }

    private void executeAlter(Statement stmt, String table, String alter) {
        try {
            stmt.execute("ALTER TABLE " + table + " " + alter);
        } catch (SQLException e) {
            // Check if error is "Column already exists"
            String state = e.getSQLState();
            String msg = e.getMessage().toLowerCase();
            if (msg.contains("duplicate") || msg.contains("already exists") || state.equals("42S21") || state.equals("42701")) {
                return;
            }
            plugin.getLogger().warning("Failed to alter table " + table + " (" + alter + "): " + e.getMessage());
        }
    }

    public java.util.concurrent.CompletableFuture<Integer> getUniqueJoinCount() {
        return java.util.concurrent.CompletableFuture.supplyAsync(() -> {
            if (dataSource == null) return 0;
            try (Connection con = dataSource.getConnection();
                 Statement stmt = con.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM bharat_stats")) {
                if (rs.next()) return rs.getInt(1);
            } catch (SQLException e) {
                plugin.getLogger().severe("Error counting unique joins: " + e.getMessage());
            }
            return 0;
        }, dbExecutor);
    }

    public java.util.concurrent.ExecutorService getExecutor() {
        return dbExecutor;
    }

    public Connection getConnection() throws SQLException {
        if (dataSource == null) {
            if (initializing) {
                throw new SQLException("SQL DataSource is still initializing. Please wait.");
            }
            // Attempt one-time emergency re-init if it's null but not initializing
            setupSql();
            if (dataSource == null) {
                throw new SQLException("SQL DataSource not initialized and failed to recover.");
            }
        }
        
        if (dataSource.isClosed()) {
            setupSql(); // Try to restart the pool
            if (dataSource == null || dataSource.isClosed()) {
                throw new SQLException("SQL DataSource is closed and could not be restarted.");
            }
        }
        
        return dataSource.getConnection();
    }

    public void shutdown() {
        plugin.getLogger().info("Shutting down database executor...");
        dbExecutor.shutdown();
        try {
            if (!dbExecutor.awaitTermination(10, java.util.concurrent.TimeUnit.SECONDS)) {
                plugin.getLogger().warning("Database executor did not terminate in 10s. Forcing shutdown...");
                dbExecutor.shutdownNow();
            }
        } catch (InterruptedException e) {
            dbExecutor.shutdownNow();
        }
        
        plugin.getLogger().info("Closing database connection pool...");
        if (dataSource != null) dataSource.close();
        plugin.getLogger().info("Storage system shutdown complete.");
    }
    public void runQuery(String sql, java.util.function.Consumer<ResultSet> action, Object... params) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }
            try (ResultSet rs = ps.executeQuery()) {
                action.accept(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public UUID getUUIDFromName(String name) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT uuid FROM bharat_stats WHERE player_name = ? COLLATE NOCASE")) {
            ps.setString(1, name);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return UUID.fromString(rs.getString("uuid"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public String getNameFromUUID(UUID uuid) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT player_name FROM bharat_stats WHERE uuid = ?")) {
            ps.setString(1, uuid.toString());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("player_name");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
