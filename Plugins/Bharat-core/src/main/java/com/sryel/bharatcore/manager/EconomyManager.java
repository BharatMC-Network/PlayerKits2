package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.model.PlayerProfile;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public class EconomyManager {

    private static final TreeMap<Long, String> SUFFIXES = new TreeMap<>();
    private static final DecimalFormat DECIMAL_FORMAT = new DecimalFormat("#.##");

    static {
        SUFFIXES.put(1_000L,          "K");
        SUFFIXES.put(1_000_000L,      "M");
        SUFFIXES.put(1_000_000_000L,  "B");
        SUFFIXES.put(1_000_000_000_000L, "T");
    }

    private final BharatCore plugin;

    public EconomyManager(BharatCore plugin) {
        this.plugin = plugin;
    }


    public double getBalance(UUID uuid) {
        PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
        if (profile != null) {
            return profile.getBalance();
        }
        // Fallback to DB if offline (Blocking - use getBalanceAsync where possible)
        return getBalanceFromDb(uuid);
    }

    public CompletableFuture<Double> getBalanceAsync(UUID uuid) {
        PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
        if (profile != null) {
            return CompletableFuture.completedFuture(profile.getBalance());
        }
        return CompletableFuture.supplyAsync(() -> getBalanceFromDb(uuid), plugin.getDatabaseManager().getExecutor());
    }

    public void deposit(UUID uuid, double amount) {
        deposit(uuid, amount, "DEPOSIT", null);
    }

    public void deposit(UUID uuid, double amount, String type, UUID sender) {
        if (Double.isNaN(amount) || Double.isInfinite(amount) || amount <= 0.0) {
            plugin.getLogger().warning("Rejected invalid deposit amount of " + amount + " for player: " + uuid + " (Type: " + type + ")");
            return;
        }

        // Apply Team Eco Boost Multiplier
        if (!"PAY".equalsIgnoreCase(type) && !"REVERT".equalsIgnoreCase(type) && !"GIVEALL".equalsIgnoreCase(type) && plugin.getTeamManager() != null) {
            com.sryel.bharatcore.model.Team team = plugin.getTeamManager().getTeam(uuid);
            if (team != null) {
                com.sryel.bharatcore.model.TeamLevel tl = plugin.getConfigManager().teamLevels.get(team.getLevel());
                if (tl != null && tl.getEcoBoostMultiplier() > 1.0) {
                    amount = amount * tl.getEcoBoostMultiplier();
                }
            }
        }

        PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
        double prev = getBalance(uuid);
        if (profile != null) {
            profile.addBalance(amount);
        } else {
            updateBalanceInDb(uuid, amount, true);
        }
        logTransaction(sender, uuid, amount, type, "prev_bal:" + prev);
    }

    public void withdraw(UUID uuid, double amount) {
        withdraw(uuid, amount, "WITHDRAW", null);
    }

    public void withdraw(UUID uuid, double amount, String type, UUID receiver) {
        if (Double.isNaN(amount) || Double.isInfinite(amount) || amount <= 0.0) {
            plugin.getLogger().warning("Rejected invalid withdraw amount of " + amount + " for player: " + uuid + " (Type: " + type + ")");
            return;
        }
        PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
        double prev = getBalance(uuid);
        if (profile != null) {
            profile.withdrawBalance(amount);
        } else {
            updateBalanceInDb(uuid, amount, false);
        }
        logTransaction(uuid, receiver, amount, type, "prev_bal:" + prev);
    }

    public boolean has(UUID uuid, double amount) {
        return getBalance(uuid) >= amount;
    }

    private double getBalanceFromDb(UUID uuid) {
        try (Connection con = plugin.getDatabaseManager().getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT balance FROM bharat_stats WHERE uuid = ?")) {
            ps.setString(1, uuid.toString());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getDouble("balance");
            }
        } catch (SQLException e) {
            plugin.getLogger().severe("Error getting balance from DB for " + uuid + ": " + e.getMessage());
        }
        return 0;
    }

    private void updateBalanceInDb(UUID uuid, double amount, boolean deposit) {
        CompletableFuture.runAsync(() -> {
            String sql = deposit ? 
                "UPDATE bharat_stats SET balance = balance + ? WHERE uuid = ?" :
                "UPDATE bharat_stats SET balance = balance - ? WHERE uuid = ?";
            
            try (Connection con = plugin.getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setDouble(1, amount);
                ps.setString(2, uuid.toString());
                ps.executeUpdate();
            } catch (SQLException e) {
                plugin.getLogger().severe("Error updating balance in DB for " + uuid + ": " + e.getMessage());
            }
        }, plugin.getDatabaseManager().getExecutor());
    }

    public void logTransaction(UUID sender, UUID receiver, double amount, String type, String details) {
        CompletableFuture.runAsync(() -> {
            try (Connection con = plugin.getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement("INSERT INTO bharat_economy_history (sender_uuid, receiver_uuid, amount, type, details) VALUES (?, ?, ?, ?, ?)")) {
                ps.setString(1, sender != null ? sender.toString() : "SYSTEM");
                ps.setString(2, receiver != null ? receiver.toString() : "SYSTEM");
                ps.setDouble(3, amount);
                ps.setString(4, type);
                ps.setString(5, details);
                ps.executeUpdate();
            } catch (SQLException e) {
                plugin.getLogger().severe("Error logging transaction: " + e.getMessage());
            }
        }, plugin.getDatabaseManager().getExecutor());
    }

    public void logTransaction(UUID sender, UUID receiver, double amount, String type) {
        logTransaction(sender, receiver, amount, type, null);
    }

    public CompletableFuture<java.util.List<String>> getHistory(UUID uuid, int limit) {
        return CompletableFuture.supplyAsync(() -> {
            java.util.List<String> list = new java.util.ArrayList<>();
            try (Connection con = plugin.getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement("SELECT * FROM bharat_economy_history WHERE sender_uuid = ? OR receiver_uuid = ? ORDER BY timestamp DESC LIMIT ?")) {
                ps.setString(1, uuid.toString());
                ps.setString(2, uuid.toString());
                ps.setInt(3, limit);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        String type = rs.getString("type");
                        double amount = rs.getDouble("amount");
                        String sender = rs.getString("sender_uuid");
                        String receiver = rs.getString("receiver_uuid");
                        String timestamp = rs.getTimestamp("timestamp").toString();
                        
                        if (type.equalsIgnoreCase("PAY")) {
                            if (sender.equals(uuid.toString())) {
                                list.add("<error>[" + timestamp + "] SENT " + format(amount) + " to " + getPlayerName(receiver));
                            } else {
                                list.add("<success>[" + timestamp + "] RECEIVED " + format(amount) + " from " + getPlayerName(sender));
                            }
                        } else {
                            list.add("<warning>[" + timestamp + "] " + type + " " + format(amount));
                        }
                    }
                }
            } catch (SQLException e) {
                plugin.getLogger().severe("Error getting history: " + e.getMessage());
            }
            return list;
        }, plugin.getDatabaseManager().getExecutor());
    }

    public CompletableFuture<java.util.List<TopEntry>> getTopBalances(int limit) {
        return CompletableFuture.supplyAsync(() -> {
            java.util.List<TopEntry> list = new java.util.ArrayList<>();
            try (Connection con = plugin.getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement("SELECT uuid, balance FROM bharat_stats ORDER BY balance DESC LIMIT ?")) {
                ps.setInt(1, limit);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        list.add(new TopEntry(UUID.fromString(rs.getString("uuid")), rs.getDouble("balance")));
                    }
                }
            } catch (SQLException e) {
                plugin.getLogger().severe("Error getting top balances: " + e.getMessage());
            }
            return list;
        }, plugin.getDatabaseManager().getExecutor());
    }

    public record TopEntry(UUID uuid, double balance) {}

    private String getPlayerName(String uuidStr) {
        if (uuidStr.equals("SYSTEM")) return "SYSTEM";
        try {
            UUID uuid = UUID.fromString(uuidStr);
            OfflinePlayer op = Bukkit.getOfflinePlayer(uuid);
            return op.getName() != null ? op.getName() : "Unknown";
        } catch (Exception e) {
            return "Unknown";
        }
    }

    public CompletableFuture<Integer> reverseLastTransactions(UUID uuid, int count, String filterType) {
        return CompletableFuture.supplyAsync(() -> {
            int reversed = 0;
            try (Connection con = plugin.getDatabaseManager().getConnection()) {
                // Get the transactions
                java.util.List<Transaction> transactions = new java.util.ArrayList<>();
                String sql = "SELECT * FROM bharat_economy_history WHERE (sender_uuid = ? OR receiver_uuid = ?) AND type != 'REVERT'";
                if (filterType != null && !filterType.equalsIgnoreCase("ALL")) {
                    sql += " AND type = ?";
                }
                sql += " ORDER BY timestamp DESC LIMIT ?";

                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, uuid.toString());
                    ps.setString(2, uuid.toString());
                    int paramIdx = 3;
                    if (filterType != null && !filterType.equalsIgnoreCase("ALL")) {
                        ps.setString(paramIdx++, filterType.toUpperCase());
                    }
                    ps.setInt(paramIdx, count);
                    try (ResultSet rs = ps.executeQuery()) {
                        while (rs.next()) {
                            transactions.add(new Transaction(
                                rs.getInt("id"),
                                rs.getString("sender_uuid"),
                                rs.getString("receiver_uuid"),
                                rs.getDouble("amount"),
                                rs.getString("type"),
                                rs.getString("details")
                            ));
                        }
                    }
                }

                for (Transaction tx : transactions) {
                    if (tx.type.equalsIgnoreCase("PAY")) {
                        // Reverse A paid B -> B pays A
                        UUID sender = UUID.fromString(tx.sender);
                        UUID receiver = UUID.fromString(tx.receiver);
                        deposit(sender, tx.amount, "REVERT", receiver);
                        withdraw(receiver, tx.amount, "REVERT", sender);
                    } else if (tx.type.equalsIgnoreCase("DEPOSIT")) {
                        // Reverse deposit -> withdraw
                        withdraw(UUID.fromString(tx.receiver), tx.amount, "REVERT", null);
                    } else if (tx.type.equalsIgnoreCase("WITHDRAW")) {
                        // Reverse withdraw -> deposit
                        deposit(UUID.fromString(tx.sender), tx.amount, "REVERT", null);
                    } else if (tx.type.equalsIgnoreCase("RESET") || tx.type.equalsIgnoreCase("SET")) {
                        // Reverse to previous balance
                        if (tx.details != null && tx.details.startsWith("prev_bal:")) {
                            double prevBal = Double.parseDouble(tx.details.split(":")[1]);
                            UUID target = UUID.fromString(tx.receiver);
                            PlayerProfile profile = plugin.getProfileManager().getProfile(target);
                            if (profile != null) profile.setBalance(prevBal);
                            else updateBalanceDirectly(target, prevBal);
                            logTransaction(null, target, prevBal, "REVERT", "restored_from_id:" + tx.id);
                        }
                    }
                    
                    // Mark original as reverted? Or just delete? Better to just keep it and add REVERT logs.
                    // To prevent double reversal, we filter out type='REVERT' in the query above.
                    reversed++;
                }
            } catch (Exception e) {
                plugin.getLogger().severe("Error reversing transactions for " + uuid + ": " + e.getMessage());
            }
            return reversed;
        }, plugin.getDatabaseManager().getExecutor());
    }

    private void updateBalanceDirectly(UUID uuid, double amount) {
        try (var con = plugin.getDatabaseManager().getConnection();
             var ps = con.prepareStatement("UPDATE bharat_stats SET balance = ? WHERE uuid = ?")) {
            ps.setDouble(1, amount);
            ps.setString(2, uuid.toString());
            ps.executeUpdate();
        } catch (Exception e) {
            plugin.getLogger().severe("Error setting balance for " + uuid + ": " + e.getMessage());
        }
    }

    private static class Transaction {
        int id;
        String sender, receiver, type, details;
        double amount;

        public Transaction(int id, String sender, String receiver, double amount, String type, String details) {
            this.id = id;
            this.sender = sender;
            this.receiver = receiver;
            this.amount = amount;
            this.type = type;
            this.details = details;
        }
    }

    public String format(double amount) {
        String symbol = plugin.getConfig().getString("economy-settings.symbol", "$");
        if (amount < 1000) return symbol + String.format("%.2f", amount);
        
        long val = (long) amount;
        Map.Entry<Long, String> entry = SUFFIXES.floorEntry(val);
        Long divideBy = entry.getKey();
        String suffix = entry.getValue();

        double truncated = (double) val / divideBy;
        return symbol + DECIMAL_FORMAT.format(truncated) + suffix;
    }

    public String formatNumber(double amount) {
        if (amount < 1000) return DECIMAL_FORMAT.format(amount);
        
        long val = (long) amount;
        Map.Entry<Long, String> entry = SUFFIXES.floorEntry(val);
        Long divideBy = entry.getKey();
        String suffix = entry.getValue();

        double truncated = (double) val / divideBy;
        return DECIMAL_FORMAT.format(truncated) + suffix;
    }

    public double parse(String s) {
        if (s == null) return -1;
        s = s.toUpperCase().trim();
        if (s.isEmpty()) return -1;
        try {
            double value;
            if (s.endsWith("K") && s.length() > 1) value = Double.parseDouble(s.substring(0, s.length() - 1)) * 1_000;
            else if (s.endsWith("M") && s.length() > 1) value = Double.parseDouble(s.substring(0, s.length() - 1)) * 1_000_000;
            else if (s.endsWith("B") && s.length() > 1) value = Double.parseDouble(s.substring(0, s.length() - 1)) * 1_000_000_000;
            else if (s.endsWith("T") && s.length() > 1) value = Double.parseDouble(s.substring(0, s.length() - 1)) * 1_000_000_000_000L;
            else if (s.endsWith("Q") && s.length() > 1) value = Double.parseDouble(s.substring(0, s.length() - 1)) * 1_000_000_000_000_000L;
            else value = Double.parseDouble(s);

            if (Double.isNaN(value) || Double.isInfinite(value) || value < 0) {
                return -1;
            }
            return value;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public String getCurrencyNamePlural() {
        return plugin.getConfig().getString("economy-settings.currency-name-plural", "Money");
    }

    public String getCurrencyNameSingular() {
        return plugin.getConfig().getString("economy-settings.currency-name-singular", "Money");
    }
}
