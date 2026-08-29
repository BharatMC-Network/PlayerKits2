package com.sryel.bmccoinflip.repository;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bmccoinflip.BMCCoinFlip;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public class DatabaseRepository {
    private final BMCCoinFlip plugin;

    public DatabaseRepository(BMCCoinFlip plugin) {
        this.plugin = plugin;
    }

    private Connection getConnection() throws SQLException {
        return BharatCore.getInstance().getDatabaseManager().getConnection();
    }

    public void createTables() {
        CompletableFuture.runAsync(() -> {
            try (Connection conn = getConnection()) {
                String createStats = "CREATE TABLE IF NOT EXISTS bmc_coinflip_stats (" +
                        "uuid VARCHAR(36) PRIMARY KEY, " +
                        "name VARCHAR(16), " +
                        "wins INT DEFAULT 0, " +
                        "losses INT DEFAULT 0, " +
                        "total_profit DOUBLE DEFAULT 0, " +
                        "total_wagered DOUBLE DEFAULT 0)";
                
                String createHistory = "CREATE TABLE IF NOT EXISTS bmc_coinflip_history (" +
                        "id VARCHAR(36) PRIMARY KEY, " +
                        "winner_uuid VARCHAR(36), " +
                        "loser_uuid VARCHAR(36), " +
                        "amount DOUBLE, " +
                        "pot DOUBLE, " +
                        "tax DOUBLE, " +
                        "created_at BIGINT)";

                try (PreparedStatement ps = conn.prepareStatement(createStats)) {
                    ps.executeUpdate();
                }
                try (PreparedStatement ps = conn.prepareStatement(createHistory)) {
                    ps.executeUpdate();
                }
            } catch (SQLException e) {
                plugin.getLogger().severe("Failed to create tables: " + e.getMessage());
            }
        });
    }

    public void logFlip(UUID flipId, UUID winner, String winnerName, UUID loser, String loserName, double amount, double pot, double tax, long createdAt) {
        CompletableFuture.runAsync(() -> {
            try (Connection conn = getConnection()) {
                String insertHistory = "INSERT INTO bmc_coinflip_history (id, winner_uuid, loser_uuid, amount, pot, tax, created_at) VALUES (?, ?, ?, ?, ?, ?, ?)";
                try (PreparedStatement ps = conn.prepareStatement(insertHistory)) {
                    ps.setString(1, flipId.toString());
                    ps.setString(2, winner.toString());
                    ps.setString(3, loser.toString());
                    ps.setDouble(4, amount);
                    ps.setDouble(5, pot);
                    ps.setDouble(6, tax);
                    ps.setLong(7, createdAt);
                    ps.executeUpdate();
                }

                updateStats(conn, winner, winnerName, true, amount, (pot - tax) - amount);
                updateStats(conn, loser, loserName, false, amount, -amount);
            } catch (SQLException e) {
                plugin.getLogger().severe("Failed to log flip: " + e.getMessage());
            }
        });
    }

    private void updateStats(Connection conn, UUID uuid, String name, boolean won, double wagered, double profit) throws SQLException {
        String select = "SELECT wins, losses, total_profit, total_wagered FROM bmc_coinflip_stats WHERE uuid = ?";
        boolean exists = false;
        int wins = 0;
        int losses = 0;
        double totalProfit = 0;
        double totalWagered = 0;

        try (PreparedStatement ps = conn.prepareStatement(select)) {
            ps.setString(1, uuid.toString());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    exists = true;
                    wins = rs.getInt("wins");
                    losses = rs.getInt("losses");
                    totalProfit = rs.getDouble("total_profit");
                    totalWagered = rs.getDouble("total_wagered");
                }
            }
        }

        wins += (won ? 1 : 0);
        losses += (won ? 0 : 1);
        totalProfit += profit;
        totalWagered += wagered;

        if (exists) {
            String update = "UPDATE bmc_coinflip_stats SET name = ?, wins = ?, losses = ?, total_profit = ?, total_wagered = ? WHERE uuid = ?";
            try (PreparedStatement ps = conn.prepareStatement(update)) {
                ps.setString(1, name);
                ps.setInt(2, wins);
                ps.setInt(3, losses);
                ps.setDouble(4, totalProfit);
                ps.setDouble(5, totalWagered);
                ps.setString(6, uuid.toString());
                ps.executeUpdate();
            }
        } else {
            String insert = "INSERT INTO bmc_coinflip_stats (uuid, name, wins, losses, total_profit, total_wagered) VALUES (?, ?, ?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(insert)) {
                ps.setString(1, uuid.toString());
                ps.setString(2, name);
                ps.setInt(3, wins);
                ps.setInt(4, losses);
                ps.setDouble(5, totalProfit);
                ps.setDouble(6, totalWagered);
                ps.executeUpdate();
            }
        }
    }

    public CompletableFuture<String> getStats(UUID uuid) {
        return CompletableFuture.supplyAsync(() -> {
            try (Connection conn = getConnection()) {
                String select = "SELECT wins, losses, total_profit, total_wagered FROM bmc_coinflip_stats WHERE uuid = ?";
                try (PreparedStatement ps = conn.prepareStatement(select)) {
                    ps.setString(1, uuid.toString());
                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) {
                            return String.format("&aWins: &f%d &7| &cLosses: &f%d &7| &eProfit: &f$%.2f &7| &bWagered: &f$%.2f",
                                    rs.getInt("wins"), rs.getInt("losses"), rs.getDouble("total_profit"), rs.getDouble("total_wagered"));
                        }
                    }
                }
            } catch (SQLException e) {
                plugin.getLogger().severe("Failed to get stats: " + e.getMessage());
            }
            return "&cNo stats found.";
        });
    }

    public CompletableFuture<List<String>> getTop() {
        return CompletableFuture.supplyAsync(() -> {
            List<String> top = new ArrayList<>();
            try (Connection conn = getConnection()) {
                String select = "SELECT name, total_profit FROM bmc_coinflip_stats ORDER BY total_profit DESC LIMIT 10";
                try (PreparedStatement ps = conn.prepareStatement(select);
                     ResultSet rs = ps.executeQuery()) {
                    int rank = 1;
                    while (rs.next()) {
                        top.add(String.format("&e%d. &f%s &7- &a$%.2f", rank++, rs.getString("name"), rs.getDouble("total_profit")));
                    }
                }
            } catch (SQLException e) {
                plugin.getLogger().severe("Failed to get top: " + e.getMessage());
            }
            if (top.isEmpty()) {
                top.add("&cNo data available.");
            }
            return top;
        });
    }

    public CompletableFuture<List<String>> getHistory(UUID uuid) {
        return CompletableFuture.supplyAsync(() -> {
            List<String> history = new ArrayList<>();
            try (Connection conn = getConnection()) {
                String select = "SELECT winner_uuid, amount, pot, tax, created_at FROM bmc_coinflip_history WHERE winner_uuid = ? OR loser_uuid = ? ORDER BY created_at DESC LIMIT 10";
                try (PreparedStatement ps = conn.prepareStatement(select)) {
                    ps.setString(1, uuid.toString());
                    ps.setString(2, uuid.toString());
                    try (ResultSet rs = ps.executeQuery()) {
                        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                        while (rs.next()) {
                            boolean won = rs.getString("winner_uuid").equals(uuid.toString());
                            double amount = rs.getDouble("amount");
                            double pot = rs.getDouble("pot");
                            history.add(String.format("&8[%s] %s &7- Wagered: &f$%.2f &7| Pot: &a$%.2f",
                                    sdf.format(new java.util.Date(rs.getLong("created_at"))), won ? "&aWON" : "&cLOST", amount, pot));
                        }
                    }
                }
            } catch (SQLException e) {
                plugin.getLogger().severe("Failed to get history: " + e.getMessage());
            }
            if (history.isEmpty()) {
                history.add("&cNo history found.");
            }
            return history;
        });
    }
}
