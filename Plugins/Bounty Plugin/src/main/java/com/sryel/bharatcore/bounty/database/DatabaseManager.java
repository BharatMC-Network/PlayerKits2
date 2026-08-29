package com.sryel.bharatcore.bounty.database;

import com.sryel.bharatcore.bounty.model.Bounty;
import com.sryel.bharatcore.bounty.model.ClaimRecord;
import com.sryel.bharatcore.bounty.model.Contract;
import com.sryel.bharatcore.bounty.model.DailyMission;
import com.sryel.bharatcore.bounty.model.HunterStats;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class DatabaseManager {
    private final JavaPlugin plugin;
    private HikariDataSource dataSource;
    private boolean mysql;

    public DatabaseManager(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    public void connect() {
        FileConfiguration config = plugin.getConfig();
        String type = config.getString("database.type", "sqlite").toLowerCase();
        mysql = "mysql".equals(type);
        HikariConfig hikari = new HikariConfig();
        if (mysql) {
            String host = config.getString("database.mysql.host", "localhost");
            int port = config.getInt("database.mysql.port", 3306);
            String database = config.getString("database.mysql.database", "bmcbounty");
            boolean ssl = config.getBoolean("database.mysql.useSSL", false);
            hikari.setJdbcUrl("jdbc:mysql://" + host + ":" + port + "/" + database + "?useSSL=" + ssl + "&characterEncoding=utf8&useUnicode=true");
            hikari.setUsername(config.getString("database.mysql.username", "root"));
            hikari.setPassword(config.getString("database.mysql.password", ""));
            hikari.setMaximumPoolSize(config.getInt("database.mysql.pool-size", 10));
        } else {
            File file = new File(plugin.getDataFolder(), "bmc-bounty.db");
            hikari.setJdbcUrl("jdbc:sqlite:" + file.getAbsolutePath());
            hikari.setMaximumPoolSize(1);
        }
        hikari.setPoolName("BMC-Bounty");
        hikari.setConnectionTimeout(10_000L);
        hikari.setLeakDetectionThreshold(20_000L);
        dataSource = new HikariDataSource(hikari);
        migrate();
    }

    public void close() {
        if (dataSource != null) {
            dataSource.close();
        }
    }

    public Connection connection() throws SQLException {
        return dataSource.getConnection();
    }

    private void migrate() {
        execute("CREATE TABLE IF NOT EXISTS bounties (" +
                "target_id VARCHAR(36) PRIMARY KEY, target_name VARCHAR(16) NOT NULL, amount DOUBLE NOT NULL, updated_at BIGINT NOT NULL)");
        execute("CREATE TABLE IF NOT EXISTS contributions (" +
                idColumn() + ", target_id VARCHAR(36) NOT NULL, target_name VARCHAR(16) NOT NULL, " +
                "placer_id VARCHAR(36) NOT NULL, placer_name VARCHAR(16) NOT NULL, amount DOUBLE NOT NULL, created_at BIGINT NOT NULL)");
        execute("CREATE TABLE IF NOT EXISTS claims (" +
                idColumn() + ", killer_id VARCHAR(36) NOT NULL, killer_name VARCHAR(16) NOT NULL, " +
                "target_id VARCHAR(36) NOT NULL, target_name VARCHAR(16) NOT NULL, amount DOUBLE NOT NULL, created_at BIGINT NOT NULL)");
        execute("CREATE TABLE IF NOT EXISTS stats (" +
                "player_id VARCHAR(36) PRIMARY KEY, player_name VARCHAR(16) NOT NULL, kills INTEGER NOT NULL, streak INTEGER NOT NULL, " +
                "best_streak INTEGER NOT NULL, earned DOUBLE NOT NULL, biggest_claim DOUBLE NOT NULL, updated_at BIGINT NOT NULL)");
        execute("CREATE TABLE IF NOT EXISTS contracts (" +
                idColumn() + ", hunter_id VARCHAR(36) NOT NULL, target_id VARCHAR(36) NOT NULL, target_name VARCHAR(16) NOT NULL, " +
                "bonus DOUBLE NOT NULL, expires_at BIGINT NOT NULL, completed BOOLEAN NOT NULL DEFAULT 0)");
        execute("CREATE TABLE IF NOT EXISTS daily_missions (" +
                "player_id VARCHAR(36) NOT NULL, day DATE NOT NULL, progress INTEGER NOT NULL, claimed BOOLEAN NOT NULL DEFAULT 0, PRIMARY KEY(player_id, day))");
    }

    private void execute(String sql) {
        try (Connection connection = connection(); Statement statement = connection.createStatement()) {
            statement.executeUpdate(sql);
        } catch (SQLException exception) {
            throw new IllegalStateException("Database migration failed", exception);
        }
    }

    private String idColumn() {
        return mysql ? "id INTEGER PRIMARY KEY AUTO_INCREMENT" : "id INTEGER PRIMARY KEY AUTOINCREMENT";
    }

    public Optional<Bounty> findBounty(UUID targetId) throws SQLException {
        try (Connection connection = connection();
             PreparedStatement statement = connection.prepareStatement("SELECT * FROM bounties WHERE target_id = ?")) {
            statement.setString(1, targetId.toString());
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return Optional.of(readBounty(result));
                }
                return Optional.empty();
            }
        }
    }

    public List<Bounty> topBounties(int limit) throws SQLException {
        try (Connection connection = connection();
             PreparedStatement statement = connection.prepareStatement("SELECT b.*, " +
                     "(SELECT c.placer_name FROM contributions c WHERE c.target_id = b.target_id ORDER BY c.created_at ASC LIMIT 1) AS creator_name, " +
                     "(SELECT MIN(c.created_at) FROM contributions c WHERE c.target_id = b.target_id) AS created_at, " +
                     "(SELECT s.kills FROM stats s WHERE s.player_id = b.target_id) AS target_kills " +
                     "FROM bounties b ORDER BY b.amount DESC LIMIT ?")) {
            statement.setInt(1, limit);
            try (ResultSet result = statement.executeQuery()) {
                List<Bounty> bounties = new ArrayList<>();
                while (result.next()) {
                    bounties.add(readBounty(result));
                }
                return bounties;
            }
        }
    }

    public List<Bounty> newestBounties(int limit) throws SQLException {
        try (Connection connection = connection();
             PreparedStatement statement = connection.prepareStatement("SELECT b.*, " +
                     "(SELECT c.placer_name FROM contributions c WHERE c.target_id = b.target_id ORDER BY c.created_at ASC LIMIT 1) AS creator_name, " +
                     "(SELECT MIN(c.created_at) FROM contributions c WHERE c.target_id = b.target_id) AS created_at, " +
                     "(SELECT s.kills FROM stats s WHERE s.player_id = b.target_id) AS target_kills " +
                     "FROM bounties b ORDER BY b.updated_at DESC LIMIT ?")) {
            statement.setInt(1, limit);
            try (ResultSet result = statement.executeQuery()) {
                List<Bounty> bounties = new ArrayList<>();
                while (result.next()) {
                    bounties.add(readBounty(result));
                }
                return bounties;
            }
        }
    }

    public void saveBounty(Bounty bounty) throws SQLException {
        try (Connection connection = connection();
             PreparedStatement statement = connection.prepareStatement("REPLACE INTO bounties(target_id, target_name, amount, updated_at) VALUES(?,?,?,?)")) {
            statement.setString(1, bounty.getTargetId().toString());
            statement.setString(2, bounty.getTargetName());
            statement.setDouble(3, bounty.getAmount());
            statement.setLong(4, bounty.getUpdatedAt());
            statement.executeUpdate();
        }
    }

    public void addContribution(UUID targetId, String targetName, UUID placerId, String placerName, double amount) throws SQLException {
        try (Connection connection = connection();
             PreparedStatement statement = connection.prepareStatement(
                     "INSERT INTO contributions(target_id, target_name, placer_id, placer_name, amount, created_at) VALUES(?,?,?,?,?,?)")) {
            statement.setString(1, targetId.toString());
            statement.setString(2, targetName);
            statement.setString(3, placerId.toString());
            statement.setString(4, placerName);
            statement.setDouble(5, amount);
            statement.setLong(6, System.currentTimeMillis());
            statement.executeUpdate();
        }
    }

    public void deleteBounty(UUID targetId) throws SQLException {
        try (Connection connection = connection();
             PreparedStatement statement = connection.prepareStatement("DELETE FROM bounties WHERE target_id = ?")) {
            statement.setString(1, targetId.toString());
            statement.executeUpdate();
        }
    }

    public void saveClaim(UUID killerId, String killerName, UUID targetId, String targetName, double amount) throws SQLException {
        try (Connection connection = connection();
             PreparedStatement statement = connection.prepareStatement(
                     "INSERT INTO claims(killer_id, killer_name, target_id, target_name, amount, created_at) VALUES(?,?,?,?,?,?)")) {
            statement.setString(1, killerId.toString());
            statement.setString(2, killerName);
            statement.setString(3, targetId.toString());
            statement.setString(4, targetName);
            statement.setDouble(5, amount);
            statement.setLong(6, System.currentTimeMillis());
            statement.executeUpdate();
        }
    }

    public List<ClaimRecord> recentClaims(int limit) throws SQLException {
        try (Connection connection = connection();
             PreparedStatement statement = connection.prepareStatement("SELECT * FROM claims ORDER BY created_at DESC LIMIT ?")) {
            statement.setInt(1, limit);
            try (ResultSet result = statement.executeQuery()) {
                List<ClaimRecord> claims = new ArrayList<>();
                while (result.next()) {
                    claims.add(new ClaimRecord(
                            result.getLong("id"),
                            UUID.fromString(result.getString("killer_id")),
                            result.getString("killer_name"),
                            UUID.fromString(result.getString("target_id")),
                            result.getString("target_name"),
                            result.getDouble("amount"),
                            result.getLong("created_at")));
                }
                return claims;
            }
        }
    }

    public int countClaims(UUID killerId, UUID targetId, long since) throws SQLException {
        try (Connection connection = connection();
             PreparedStatement statement = connection.prepareStatement(
                     "SELECT COUNT(*) FROM claims WHERE killer_id = ? AND target_id = ? AND created_at >= ?")) {
            statement.setString(1, killerId.toString());
            statement.setString(2, targetId.toString());
            statement.setLong(3, since);
            try (ResultSet result = statement.executeQuery()) {
                return result.next() ? result.getInt(1) : 0;
            }
        }
    }

    public int countRecentKillerClaims(UUID killerId, long since) throws SQLException {
        try (Connection connection = connection();
             PreparedStatement statement = connection.prepareStatement(
                     "SELECT COUNT(*) FROM claims WHERE killer_id = ? AND created_at >= ?")) {
            statement.setString(1, killerId.toString());
            statement.setLong(2, since);
            try (ResultSet result = statement.executeQuery()) {
                return result.next() ? result.getInt(1) : 0;
            }
        }
    }

    public HunterStats findStats(UUID playerId, String fallbackName) throws SQLException {
        try (Connection connection = connection();
             PreparedStatement statement = connection.prepareStatement("SELECT * FROM stats WHERE player_id = ?")) {
            statement.setString(1, playerId.toString());
            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) {
                    return new HunterStats(playerId, fallbackName);
                }
                HunterStats stats = new HunterStats(playerId, result.getString("player_name"));
                stats.setKills(result.getInt("kills"));
                stats.setStreak(result.getInt("streak"));
                stats.setBestStreak(result.getInt("best_streak"));
                stats.setEarned(result.getDouble("earned"));
                stats.setBiggestClaim(result.getDouble("biggest_claim"));
                stats.setUpdatedAt(result.getLong("updated_at"));
                return stats;
            }
        }
    }

    public void saveStats(HunterStats stats) throws SQLException {
        try (Connection connection = connection();
             PreparedStatement statement = connection.prepareStatement(
                     "REPLACE INTO stats(player_id, player_name, kills, streak, best_streak, earned, biggest_claim, updated_at) VALUES(?,?,?,?,?,?,?,?)")) {
            statement.setString(1, stats.getPlayerId().toString());
            statement.setString(2, stats.getPlayerName());
            statement.setInt(3, stats.getKills());
            statement.setInt(4, stats.getStreak());
            statement.setInt(5, stats.getBestStreak());
            statement.setDouble(6, stats.getEarned());
            statement.setDouble(7, stats.getBiggestClaim());
            statement.setLong(8, System.currentTimeMillis());
            statement.executeUpdate();
        }
    }

    public List<HunterStats> topStats(String column, int limit) throws SQLException {
        if (!List.of("earned", "kills", "streak", "best_streak", "biggest_claim").contains(column)) {
            column = "earned";
        }
        try (Connection connection = connection();
             PreparedStatement statement = connection.prepareStatement("SELECT * FROM stats ORDER BY " + column + " DESC LIMIT ?")) {
            statement.setInt(1, limit);
            try (ResultSet result = statement.executeQuery()) {
                List<HunterStats> stats = new ArrayList<>();
                while (result.next()) {
                    HunterStats row = new HunterStats(UUID.fromString(result.getString("player_id")), result.getString("player_name"));
                    row.setKills(result.getInt("kills"));
                    row.setStreak(result.getInt("streak"));
                    row.setBestStreak(result.getInt("best_streak"));
                    row.setEarned(result.getDouble("earned"));
                    row.setBiggestClaim(result.getDouble("biggest_claim"));
                    row.setUpdatedAt(result.getLong("updated_at"));
                    stats.add(row);
                }
                return stats;
            }
        }
    }

    public void resetPlayer(UUID playerId) throws SQLException {
        try (Connection connection = connection()) {
            for (String table : List.of("bounties", "stats", "daily_missions")) {
                try (PreparedStatement statement = connection.prepareStatement(
                        "DELETE FROM " + table + " WHERE " + ("bounties".equals(table) ? "target_id" : "player_id") + " = ?")) {
                    statement.setString(1, playerId.toString());
                    statement.executeUpdate();
                }
            }
        }
    }

    public void saveContract(Contract contract) throws SQLException {
        try (Connection connection = connection();
             PreparedStatement statement = connection.prepareStatement(
                     "INSERT INTO contracts(hunter_id, target_id, target_name, bonus, expires_at, completed) VALUES(?,?,?,?,?,?)")) {
            statement.setString(1, contract.getHunterId().toString());
            statement.setString(2, contract.getTargetId().toString());
            statement.setString(3, contract.getTargetName());
            statement.setDouble(4, contract.getBonus());
            statement.setLong(5, contract.getExpiresAt());
            statement.setBoolean(6, contract.isCompleted());
            statement.executeUpdate();
        }
    }

    public Optional<Contract> activeContract(UUID hunterId, UUID targetId) throws SQLException {
        try (Connection connection = connection();
             PreparedStatement statement = connection.prepareStatement(
                     "SELECT * FROM contracts WHERE hunter_id = ? AND target_id = ? AND completed = 0 AND expires_at > ? ORDER BY expires_at DESC LIMIT 1")) {
            statement.setString(1, hunterId.toString());
            statement.setString(2, targetId.toString());
            statement.setLong(3, System.currentTimeMillis());
            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) {
                    return Optional.empty();
                }
                return Optional.of(new Contract(result.getLong("id"), hunterId, targetId, result.getString("target_name"), result.getDouble("bonus"), result.getLong("expires_at"), result.getBoolean("completed")));
            }
        }
    }

    public void completeContract(long id) throws SQLException {
        try (Connection connection = connection();
             PreparedStatement statement = connection.prepareStatement("UPDATE contracts SET completed = 1 WHERE id = ?")) {
            statement.setLong(1, id);
            statement.executeUpdate();
        }
    }

    public DailyMission dailyMission(UUID playerId) throws SQLException {
        LocalDate today = LocalDate.now();
        try (Connection connection = connection();
             PreparedStatement statement = connection.prepareStatement("SELECT * FROM daily_missions WHERE player_id = ? AND day = ?")) {
            statement.setString(1, playerId.toString());
            statement.setDate(2, Date.valueOf(today));
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return new DailyMission(playerId, today, result.getInt("progress"), result.getBoolean("claimed"));
                }
            }
        }
        DailyMission mission = new DailyMission(playerId, today, 0, false);
        saveDailyMission(mission);
        return mission;
    }

    public void saveDailyMission(DailyMission mission) throws SQLException {
        try (Connection connection = connection();
             PreparedStatement statement = connection.prepareStatement(
                     "REPLACE INTO daily_missions(player_id, day, progress, claimed) VALUES(?,?,?,?)")) {
            statement.setString(1, mission.getPlayerId().toString());
            statement.setDate(2, Date.valueOf(mission.getDay()));
            statement.setInt(3, mission.getProgress());
            statement.setBoolean(4, mission.isClaimed());
            statement.executeUpdate();
        }
    }

    private Bounty readBounty(ResultSet result) throws SQLException {
        Bounty bounty = new Bounty(
                UUID.fromString(result.getString("target_id")),
                result.getString("target_name"),
                result.getDouble("amount"),
                result.getLong("updated_at"));
        try {
            long createdAt = result.getLong("created_at");
            bounty.setCreatedAt(createdAt == 0L ? bounty.getUpdatedAt() : createdAt);
            bounty.setCreatorName(result.getString("creator_name"));
            bounty.setTargetKills(result.getInt("target_kills"));
        } catch (SQLException ignored) {
            bounty.setCreatedAt(bounty.getUpdatedAt());
        }
        return bounty;
    }
}
