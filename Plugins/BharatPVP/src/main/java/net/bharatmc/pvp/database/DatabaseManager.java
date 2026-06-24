package net.bharatmc.pvp.database;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import net.bharatmc.pvp.BharatPVP;
import org.bukkit.Location;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

public class DatabaseManager {

    private final BharatPVP plugin;
    private HikariDataSource dataSource;

    public DatabaseManager(BharatPVP plugin) {
        this.plugin = plugin;
    }

    public void connect() {
        String host = plugin.getConfig().getString("database.host", "localhost");
        int port = plugin.getConfig().getInt("database.port", 5432);
        String database = plugin.getConfig().getString("database.database", "bharatpvp");
        String username = plugin.getConfig().getString("database.username", "postgres");
        String password = plugin.getConfig().getString("database.password", "password");

        // --- BOOTSTRAP: Try to create database if it doesn't exist ---
        // We try connecting to common default databases to run the CREATE command
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        String[] fallbacks = {"postgres", "template1", username};

        for (String fallback : fallbacks) {
            try (java.sql.Connection bootstrap = java.sql.DriverManager.getConnection(
                    "jdbc:postgresql://" + host + ":" + port + "/" + fallback, username, password)) {
                try (java.sql.Statement stmt = bootstrap.createStatement()) {
                    stmt.executeUpdate("CREATE DATABASE " + database);
                    plugin.getLogger().info("Successfully created database: " + database);
                    break;
                }
            } catch (java.sql.SQLException ignored) {
                // Ignore errors here: either DB exists or no permission to create
            }
        }

        HikariConfig config = new HikariConfig();

        config.setDriverClassName("org.postgresql.Driver");
        config.setJdbcUrl("jdbc:postgresql://" + host + ":" + port + "/" + database); 
        config.setUsername(username);
        config.setPassword(password);



        config.setMaximumPoolSize(10);
        config.setMinimumIdle(2);
        config.setConnectionTimeout(10000);
        config.setIdleTimeout(600000);
        config.setMaxLifetime(1800000);

        config.addDataSourceProperty("cachePrepStmts", "true");
        config.addDataSourceProperty("prepStmtCacheSize", "250");
        config.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");

        this.dataSource = new HikariDataSource(config);
    }

    public void createTables() {
        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            try (Connection conn = getConnection()) {
                String createProfilesTable = "CREATE TABLE IF NOT EXISTS player_profiles (" +
                        "uuid VARCHAR(36) PRIMARY KEY, " +
                        "playstyle VARCHAR(32), " +
                        "custom_kits JSONB DEFAULT '{}', " +
                        "armor_trims JSONB DEFAULT '{}', " +
                        "settings JSONB DEFAULT '{}', " +
                        "cosmetics JSONB DEFAULT '{}'" +
                        ");";

                String createStatsTable = "CREATE TABLE IF NOT EXISTS player_mode_stats (" +
                        "uuid VARCHAR(36), " +
                        "mode VARCHAR(32), " +
                        "elo INT DEFAULT 1000, " +
                        "tier INT DEFAULT 0, " +
                        "matches INT DEFAULT 0, " +
                        "wins INT DEFAULT 0, " +
                        "PRIMARY KEY (uuid, mode)" +
                        ");";

                String createKitsTable = "CREATE TABLE IF NOT EXISTS server_kits (" +
                        "name VARCHAR(32) PRIMARY KEY, " +
                        "display_name TEXT, " +
                        "icon_material TEXT DEFAULT 'DIAMOND_SWORD', " +
                        "kit_type TEXT DEFAULT 'NORMAL', " +
                        "gui_slot INT DEFAULT -1, " +
                        "trims_allowed BOOLEAN DEFAULT TRUE, " +
                        "auto_pots BOOLEAN DEFAULT FALSE, " +
                        "ranked_enabled BOOLEAN DEFAULT FALSE, " +
                        "data TEXT NOT NULL" +
                        ");";

                String createArenaMetaTable = "CREATE TABLE IF NOT EXISTS arena_meta (" +
                        "name VARCHAR(32) PRIMARY KEY, " +
                        "modes TEXT, " +
                        "spawn1 TEXT, spawn2 TEXT, corner1 TEXT, corner2 TEXT, center TEXT, " +
                        "author TEXT DEFAULT 'BharatMC Staff', " +
                        "display_name TEXT, " +
                        "icon_material TEXT DEFAULT 'GRASS_BLOCK', " +
                        "arena_type TEXT DEFAULT 'NORMAL', " +
                        "safezone_radius DOUBLE PRECISION DEFAULT 0, " +
                        "safezone_height DOUBLE PRECISION DEFAULT 0, " +
                        "safezone_depth DOUBLE PRECISION DEFAULT 0, " +
                        "cinematic_paths JSONB DEFAULT '{}'" +
                        ");";

                String createLocationsTable = "CREATE TABLE IF NOT EXISTS global_locations (" +
                        "name VARCHAR(32) PRIMARY KEY, " +
                        "world TEXT, " +
                        "x DOUBLE PRECISION, y DOUBLE PRECISION, z DOUBLE PRECISION, " +
                        "yaw REAL, pitch REAL" +
                        ");";

                String createLobbyItemsTable = "CREATE TABLE IF NOT EXISTS lobby_items (" +
                        "slot INT PRIMARY KEY, " +
                        "material TEXT, " +
                        "name TEXT, " +
                        "command TEXT, " +
                        "lore TEXT, " +
                        "glow BOOLEAN DEFAULT FALSE" +
                        ");";


                String createMatchHistoryTable = "CREATE TABLE IF NOT EXISTS pvp_match_history (" +
                        "match_id UUID PRIMARY KEY, " +
                        "winner_uuid VARCHAR(36), " +
                        "loser_uuid VARCHAR(36), " +
                        "kit_id VARCHAR(32), " +
                        "arena_id VARCHAR(32), " +
                        "elo_change INT, " +
                        "duration INT, " +
                        "timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                        ");";

                String createCoinsTable = "CREATE TABLE IF NOT EXISTS player_coins (" +
                        "uuid VARCHAR(36) PRIMARY KEY, " +
                        "coins INT DEFAULT 0" +
                        ");";

                String createAnticheatTable = "CREATE TABLE IF NOT EXISTS anticheat_logs (" +
                        "id SERIAL PRIMARY KEY, " +
                        "uuid VARCHAR(36), " +
                        "check_name TEXT, " +
                        "v_level INT, " +
                        "timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                        ");";

                try (PreparedStatement ps1 = conn.prepareStatement(createProfilesTable);
                     PreparedStatement ps2 = conn.prepareStatement(createStatsTable);
                     PreparedStatement ps3 = conn.prepareStatement(createKitsTable);
                     PreparedStatement ps4 = conn.prepareStatement(createArenaMetaTable);
                     PreparedStatement ps5 = conn.prepareStatement(createLocationsTable);
                     PreparedStatement ps6 = conn.prepareStatement(createLobbyItemsTable);
                     PreparedStatement ps7 = conn.prepareStatement(createMatchHistoryTable);
                     PreparedStatement ps8 = conn.prepareStatement(createCoinsTable);
                     PreparedStatement ps9 = conn.prepareStatement(createAnticheatTable)) {
                    ps1.executeUpdate();
                    ps2.executeUpdate();
                    ps3.executeUpdate();
                    ps4.executeUpdate();
                    ps5.executeUpdate();
                    ps6.executeUpdate();
                    ps7.executeUpdate();
                    ps8.executeUpdate();
                    ps9.executeUpdate();
                }

                // Migrations
                try (PreparedStatement m1 = conn.prepareStatement("ALTER TABLE arena_meta ADD COLUMN IF NOT EXISTS safezone_radius DOUBLE PRECISION DEFAULT 0;");
                     PreparedStatement m2 = conn.prepareStatement("ALTER TABLE arena_meta ADD COLUMN IF NOT EXISTS safezone_height DOUBLE PRECISION DEFAULT 0;");
                     PreparedStatement m3 = conn.prepareStatement("ALTER TABLE arena_meta ADD COLUMN IF NOT EXISTS safezone_depth DOUBLE PRECISION DEFAULT 0;");
                     PreparedStatement m4 = conn.prepareStatement("ALTER TABLE player_mode_stats ADD COLUMN IF NOT EXISTS last_match TIMESTAMP DEFAULT CURRENT_TIMESTAMP;");
                     PreparedStatement m5 = conn.prepareStatement("ALTER TABLE lobby_items ADD COLUMN IF NOT EXISTS lore TEXT;");
                     PreparedStatement m6 = conn.prepareStatement("ALTER TABLE server_kits ADD COLUMN IF NOT EXISTS gui_slot INT DEFAULT -1;");
                     PreparedStatement m7 = conn.prepareStatement("ALTER TABLE server_kits ADD COLUMN IF NOT EXISTS trims_allowed BOOLEAN DEFAULT TRUE;");
                     PreparedStatement m8 = conn.prepareStatement("ALTER TABLE server_kits ADD COLUMN IF NOT EXISTS auto_pots BOOLEAN DEFAULT FALSE;");
                     PreparedStatement m9 = conn.prepareStatement("ALTER TABLE lobby_items ADD COLUMN IF NOT EXISTS glow BOOLEAN DEFAULT FALSE;");
                     PreparedStatement m10 = conn.prepareStatement("ALTER TABLE player_profiles ADD COLUMN IF NOT EXISTS cosmetics JSONB DEFAULT '{}';");
                     PreparedStatement m11 = conn.prepareStatement("ALTER TABLE player_mode_stats ADD COLUMN IF NOT EXISTS kills INT DEFAULT 0;");
                     PreparedStatement m12 = conn.prepareStatement("ALTER TABLE player_mode_stats ADD COLUMN IF NOT EXISTS deaths INT DEFAULT 0;");
                     PreparedStatement m13 = conn.prepareStatement("ALTER TABLE player_profiles ADD COLUMN IF NOT EXISTS username VARCHAR(16);");
                     PreparedStatement m14 = conn.prepareStatement("ALTER TABLE server_kits ADD COLUMN IF NOT EXISTS ranked_enabled BOOLEAN DEFAULT FALSE;");
                     PreparedStatement m15 = conn.prepareStatement("ALTER TABLE server_kits ADD COLUMN IF NOT EXISTS build_enabled BOOLEAN DEFAULT FALSE;");
                     PreparedStatement m16 = conn.prepareStatement("ALTER TABLE server_kits ADD COLUMN IF NOT EXISTS arena_destruction_enabled BOOLEAN DEFAULT FALSE;");
                     PreparedStatement m17 = conn.prepareStatement("ALTER TABLE player_profiles ADD COLUMN IF NOT EXISTS unranked_matches INT DEFAULT 0;")) {
                    m1.executeUpdate();
                    m2.executeUpdate();
                    m3.executeUpdate();
                    m4.executeUpdate();
                    m5.executeUpdate();
                    m6.executeUpdate();
                    m7.executeUpdate();
                    m8.executeUpdate();
                    m9.executeUpdate();
                    m10.executeUpdate();
                    m11.executeUpdate();
                    m12.executeUpdate();
                    m13.executeUpdate();
                    m14.executeUpdate();
                    m15.executeUpdate();
                    m16.executeUpdate();
                    m17.executeUpdate();
                }



                plugin.getLogger().info("Database tables verified and initialized.");
            } catch (SQLException e) {
                plugin.getLogger().severe("Failed to create database tables!");
                e.printStackTrace();
            }
        });
    }

    /** Fetches aggregated stats (kills, deaths, wins) across all modes. */
    public java.util.List<net.bharatmc.pvp.ui.LeaderboardManager.LeaderboardEntry> getTopPlayers(int limit) {
        return getTopStats("elo", limit);
    }

    public java.util.List<net.bharatmc.pvp.ui.LeaderboardManager.LeaderboardEntry> getTopStats(String stat, int limit) {
        java.util.List<net.bharatmc.pvp.ui.LeaderboardManager.LeaderboardEntry> list = new java.util.ArrayList<>();
        String column = switch (stat.toLowerCase()) {
            case "kills" -> "kills";
            case "deaths" -> "deaths";
            case "wins" -> "wins";
            default -> "elo";
        };

        // For ELO, we just want the 'global' mode ELO, not sum of all modes. Wait, previously it was SUM(s.elo). 
        // A player could have 3000 ELO in global. We can just sum them up or use 'global'. Let's sum to be safe or use global.
        // Actually since we now maintain 'global' mode stats, we should just query where mode='global'.
        String sql;
        if (column.equals("elo")) {
             sql = "SELECT p.username, s.elo as total " +
                   "FROM player_mode_stats s " +
                   "JOIN player_profiles p ON s.uuid = p.uuid " +
                   "WHERE s.mode = 'global' " +
                   "ORDER BY total DESC LIMIT ?";
        } else {
             sql = "SELECT p.username, SUM(s." + column + ") as total " +
                   "FROM player_mode_stats s " +
                   "JOIN player_profiles p ON s.uuid = p.uuid " +
                   "WHERE s.mode != 'global' " + // Avoid double counting
                   "GROUP BY p.uuid, p.username " +
                   "ORDER BY total DESC LIMIT ?";
        }
        
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, limit);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String name = rs.getString("username");
                    if (name == null) name = "Unknown";
                    list.add(new net.bharatmc.pvp.ui.LeaderboardManager.LeaderboardEntry(name, (int) rs.getLong("total")));
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public List<ArenaMeta> loadAllArenas() {
        List<ArenaMeta> list = new ArrayList<>();
        String sql = "SELECT * FROM arena_meta";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ArenaMeta meta = new ArenaMeta(rs.getString("name"));
                meta.setModes(Arrays.asList(rs.getString("modes").split(",")));
                meta.setSpawn1(deserializeLoc(rs.getString("spawn1")));
                meta.setSpawn2(deserializeLoc(rs.getString("spawn2")));
                meta.setCorner1(deserializeLoc(rs.getString("corner1")));
                meta.setCorner2(deserializeLoc(rs.getString("corner2")));
                meta.setCenter(deserializeLoc(rs.getString("center")));
                meta.setAuthor(rs.getString("author"));
                meta.setDisplayName(rs.getString("display_name"));
                meta.setIconMaterial(rs.getString("icon_material"));
                meta.setArenaType(rs.getString("arena_type"));
                meta.setSafezoneRadius(rs.getDouble("safezone_radius"));
                meta.setSafezoneHeight(rs.getDouble("safezone_height"));
                meta.setSafezoneDepth(rs.getDouble("safezone_depth"));
                meta.setCinematicPaths(rs.getString("cinematic_paths"));
                list.add(meta);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public void updateArenaSafezone(String name, double radius, double height, double depth) {
        String sql = "UPDATE arena_meta SET safezone_radius = ?, safezone_height = ?, safezone_depth = ? WHERE name = ?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, radius);
            ps.setDouble(2, height);
            ps.setDouble(3, depth);
            ps.setString(4, name.toLowerCase());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private Location deserializeLoc(String s) {
        if (s == null || s.isEmpty()) return null;
        String[] parts = s.split(":");
        return new Location(org.bukkit.Bukkit.getWorlds().get(0), 
            Double.parseDouble(parts[0]), Double.parseDouble(parts[1]), Double.parseDouble(parts[2]), 
            Float.parseFloat(parts[3]), Float.parseFloat(parts[4]));
    }

    public Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }

    public void saveServerKit(String name, String displayName, String icon, String type, String data) {
        String sql = "INSERT INTO server_kits (name, display_name, icon_material, kit_type, data) VALUES (?, ?, ?, ?, ?) " +
                     "ON CONFLICT (name) DO UPDATE SET display_name = EXCLUDED.display_name, icon_material = EXCLUDED.icon_material, " +
                     "kit_type = EXCLUDED.kit_type, data = EXCLUDED.data;";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name.toLowerCase());
            ps.setString(2, displayName);
            ps.setString(3, icon);
            ps.setString(4, type);
            ps.setString(5, data);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ServerKitData loadServerKit(String name) {
        String sql = "SELECT * FROM server_kits WHERE name = ?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name.toLowerCase());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new ServerKitData(
                            rs.getString("name"),
                            rs.getString("display_name"),
                            rs.getString("icon_material"),
                            rs.getString("kit_type"),
                            rs.getInt("gui_slot"),
                            rs.getBoolean("trims_allowed"),
                            rs.getBoolean("auto_pots"),
                            rs.getBoolean("ranked_enabled"),
                            rs.getBoolean("build_enabled"),
                            rs.getBoolean("arena_destruction_enabled"),
                            rs.getString("data")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static record ServerKitData(String name, String displayName, String icon, String type, int guiSlot, boolean trimsAllowed, boolean autoPots, boolean rankedEnabled, boolean buildEnabled, boolean arenaDestructionEnabled, String data) {}

    public void saveArenaMeta(String name, List<String> modes, Location s1, Location s2, Location c1, Location c2, Location center) {
        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            String sql = "INSERT INTO arena_meta (name, modes, spawn1, spawn2, corner1, corner2, center) VALUES (?, ?, ?, ?, ?, ?, ?) " +
                         "ON CONFLICT (name) DO UPDATE SET modes = EXCLUDED.modes, spawn1 = EXCLUDED.spawn1, spawn2 = EXCLUDED.spawn2, " +
                         "corner1 = EXCLUDED.corner1, corner2 = EXCLUDED.corner2, center = EXCLUDED.center;";
            try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, name.toLowerCase());
                ps.setString(2, String.join(",", modes));
                ps.setString(3, serializeLoc(s1));
                ps.setString(4, serializeLoc(s2));
                ps.setString(5, serializeLoc(c1));
                ps.setString(6, serializeLoc(c2));
                ps.setString(7, serializeLoc(center));
                ps.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        });
    }

    private String serializeLoc(Location l) {
        if (l == null) return null;
        return l.getX() + ":" + l.getY() + ":" + l.getZ() + ":" + l.getYaw() + ":" + l.getPitch();
    }

    public void saveGlobalLocation(String name, Location loc) {
        String sql = "INSERT INTO global_locations (name, world, x, y, z, yaw, pitch) VALUES (?, ?, ?, ?, ?, ?, ?) " +
                    "ON CONFLICT (name) DO UPDATE SET world = EXCLUDED.world, x = EXCLUDED.x, y = EXCLUDED.y, z = EXCLUDED.z, yaw = EXCLUDED.yaw, pitch = EXCLUDED.pitch;";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name.toLowerCase());
            ps.setString(2, loc.getWorld().getName());
            ps.setDouble(3, loc.getX());
            ps.setDouble(4, loc.getY());
            ps.setDouble(5, loc.getZ());
            ps.setFloat(6, loc.getYaw());
            ps.setFloat(7, loc.getPitch());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public Location loadGlobalLocation(String name) {
        String sql = "SELECT * FROM global_locations WHERE name = ?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name.toLowerCase());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    org.bukkit.World world = org.bukkit.Bukkit.getWorld(rs.getString("world"));
                    if (world == null) world = org.bukkit.Bukkit.getWorlds().get(0);
                    return new Location(world, rs.getDouble("x"), rs.getDouble("y"), rs.getDouble("z"), rs.getFloat("yaw"), rs.getFloat("pitch"));
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public void loadGlobalLocations() {
        // This is a placeholder for any complex logic, but for now we just refresh 
        // the components that depend on it.
        if ("LOBBY".equalsIgnoreCase(plugin.getServerType())) {
             plugin.getKitEditorManager().setEditorLocation(loadGlobalLocation("kiteditor"));
        }
    }


    public String getArenaType(String name) {
        String sql = "SELECT arena_type FROM arena_meta WHERE name = ?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name.toLowerCase());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getString("arena_type");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "NORMAL";
    }

    public void disconnect() {
        if (dataSource != null && !dataSource.isClosed()) {
            dataSource.close();
        }
    }

    public void updateArenaMeta(String name, String displayName, String icon, String type, String author) {
        String sql = "UPDATE arena_meta SET display_name = ?, icon_material = ?, arena_type = ?, author = ? WHERE name = ?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, displayName);
            ps.setString(2, icon);
            ps.setString(3, type);
            ps.setString(4, author);
            ps.setString(5, name.toLowerCase());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void saveMatchHistory(UUID winner, UUID loser, String kitId, String arenaId, int eloChange, int duration) {
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "INSERT INTO pvp_match_history (match_id, winner_uuid, loser_uuid, kit_id, arena_id, elo_change, duration) " +
                             "VALUES (?, ?, ?, ?, ?, ?, ?)")) {
            
            ps.setObject(1, UUID.randomUUID());
            ps.setObject(2, winner);
            ps.setObject(3, loser);
            ps.setString(4, kitId);
            ps.setString(5, arenaId);
            ps.setInt(6, eloChange);
            ps.setInt(7, duration);
            
            ps.executeUpdate();
        } catch (SQLException e) {
            plugin.getLogger().severe("Failed to save match history: " + e.getMessage());
        }
    }

    public void updateArenaType(String arenaName, String type) {
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "UPDATE arena_meta SET arena_type = ? WHERE name = ?")) {
            ps.setString(1, type);
            ps.setString(2, arenaName.toLowerCase());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateArenaCorner(String arenaName, int cornerNum, String locString) {
        String column = cornerNum == 1 ? "corner1" : "corner2";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "UPDATE arena_meta SET " + column + " = ? WHERE name = ?")) {
            ps.setString(1, locString);
            ps.setString(2, arenaName.toLowerCase());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateArenaSpawn(String arenaName, int spawnNum, String locString) {
        String column = spawnNum == 1 ? "spawn1" : "spawn2";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "UPDATE arena_meta SET " + column + " = ? WHERE name = ?")) {
            ps.setString(1, locString);
            ps.setString(2, arenaName.toLowerCase());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void saveAnticheatLog(UUID uuid, String check, int level) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement("INSERT INTO anticheat_logs (uuid, check_name, v_level) VALUES (?, ?, ?)")) {
            ps.setString(1, uuid.toString());
            ps.setString(2, check);
            ps.setInt(3, level);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public ArenaMeta loadArena(String name) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM arena_meta WHERE name = ?")) {
            ps.setString(1, name.toLowerCase());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    ArenaMeta meta = new ArenaMeta(rs.getString("name"));
                    meta.setDisplayName(rs.getString("display_name"));
                    meta.setIconMaterial(rs.getString("icon_material"));
                    meta.setArenaType(rs.getString("arena_type"));
                    meta.setAuthor(rs.getString("author"));
                    meta.setSafezoneRadius(rs.getDouble("safezone_radius"));
                    meta.setSafezoneHeight(rs.getDouble("safezone_height"));
                    meta.setSafezoneDepth(rs.getDouble("safezone_depth"));
                    meta.setCenter(deserializeLoc(rs.getString("center")));
                    return meta;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }


    // ── Match History ──────────────────────────────────────────────────────────

    public record MatchRecord(
            java.util.UUID winnerId,
            java.util.UUID loserId,
            String winnerName,
            String loserName,
            String mode,
            String arenaName,
            int eloChange,
            int durationSeconds,
            String timestamp
    ) {}

    public List<MatchRecord> getMatchHistory(java.util.UUID uuid, int limit) {
        List<MatchRecord> records = new ArrayList<>();
        String sql = "SELECT h.*, " +
                "pw.playstyle AS winner_name, pl.playstyle AS loser_name " +
                "FROM pvp_match_history h " +
                "LEFT JOIN player_profiles pw ON pw.uuid = h.winner_uuid " +
                "LEFT JOIN player_profiles pl ON pl.uuid = h.loser_uuid " +
                "WHERE h.winner_uuid = ? OR h.loser_uuid = ? " +
                "ORDER BY h.timestamp DESC LIMIT ?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, uuid.toString());
            ps.setString(2, uuid.toString());
            ps.setInt(3, limit);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    records.add(new MatchRecord(
                            java.util.UUID.fromString(rs.getString("winner_uuid")),
                            java.util.UUID.fromString(rs.getString("loser_uuid")),
                            rs.getString("winner_name") != null ? rs.getString("winner_name") : "Unknown",
                            rs.getString("loser_name") != null ? rs.getString("loser_name") : "Unknown",
                            rs.getString("kit_id"),
                            rs.getString("arena_id"),
                            rs.getInt("elo_change"),
                            rs.getInt("duration"),
                            rs.getString("timestamp")
                    ));
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return records;
    }

    public java.util.UUID getUUIDByName(String name) {
        // player_profiles stores playstyle, not username — we look up from last known username
        // For now we query the offline player cache Bukkit provides
        org.bukkit.OfflinePlayer op = org.bukkit.Bukkit.getOfflinePlayerIfCached(name);
        return op != null ? op.getUniqueId() : null;
    }

    // ── Coins (Bounty System) ──────────────────────────────────────────────────

    public void addCoins(java.util.UUID uuid, int amount) {
        String sql = "INSERT INTO player_coins (uuid, coins) VALUES (?, ?) " +
                     "ON CONFLICT (uuid) DO UPDATE SET coins = player_coins.coins + EXCLUDED.coins";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, uuid.toString());
            ps.setInt(2, amount);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public int getCoins(java.util.UUID uuid) {
        String sql = "SELECT coins FROM player_coins WHERE uuid = ?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, uuid.toString());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt("coins");
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }
}
