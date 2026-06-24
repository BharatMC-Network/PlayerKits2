package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.model.PlayerProfile;
import org.bukkit.Bukkit;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public class ShardsManager {

    private final BharatCore plugin;

    public ShardsManager(BharatCore plugin) {
        this.plugin = plugin;
    }

    public double getShards(UUID uuid) {
        PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
        if (profile != null) {
            return profile.getShards();
        }
        return getShardsFromDb(uuid);
    }

    public CompletableFuture<Double> getShardsAsync(UUID uuid) {
        PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
        if (profile != null) {
            return CompletableFuture.completedFuture(profile.getShards());
        }
        return CompletableFuture.supplyAsync(() -> getShardsFromDb(uuid), plugin.getDatabaseManager().getExecutor());
    }

    public synchronized void addShards(UUID uuid, double amount) {
        PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
        if (profile != null) {
            profile.addShards(amount);
            // No direct DB update needed for online players, ProfileManager handles persistence
        } else {
            updateShardsInDb(uuid, amount, true);
        }
    }

    public synchronized void takeShards(UUID uuid, double amount) {
        PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
        if (profile != null) {
            if (profile.getShards() < amount) return;
            profile.withdrawShards(amount);
            // No direct DB update needed for online players
        } else {
            updateShardsInDb(uuid, amount, false);
        }
    }

    public void setShards(UUID uuid, double amount) {
        PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
        if (profile != null) {
            profile.setShards(amount);
        } else {
            setShardsInDb(uuid, amount);
        }
    }

    public boolean hasShards(UUID uuid, double amount) {
        return getShards(uuid) >= amount;
    }

    private double getShardsFromDb(UUID uuid) {
        try (Connection con = plugin.getDatabaseManager().getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT shards FROM bharat_stats WHERE uuid = ?")) {
            ps.setString(1, uuid.toString());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getDouble("shards");
            }
        } catch (SQLException e) {
            plugin.getLogger().severe("Error getting shards from DB for " + uuid + ": " + e.getMessage());
        }
        return 0;
    }

    private void updateShardsInDb(UUID uuid, double amount, boolean add) {
        if (!plugin.isEnabled()) return;
        CompletableFuture.runAsync(() -> {
            if (!plugin.isEnabled()) return;
            String sql = add ? 
                "UPDATE bharat_stats SET shards = shards + ? WHERE uuid = ?" :
                "UPDATE bharat_stats SET shards = shards - ? WHERE uuid = ?";
            
            try (Connection con = plugin.getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setDouble(1, amount);
                ps.setString(2, uuid.toString());
                ps.executeUpdate();
            } catch (SQLException e) {
                plugin.getLogger().severe("Error updating shards in DB for " + uuid + ": " + e.getMessage());
            }
        }, plugin.getDatabaseManager().getExecutor());
    }

    private void setShardsInDb(UUID uuid, double amount) {
        if (!plugin.isEnabled()) return;
        CompletableFuture.runAsync(() -> {
            if (!plugin.isEnabled()) return;
            try (Connection con = plugin.getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement("UPDATE bharat_stats SET shards = ? WHERE uuid = ?")) {
                ps.setDouble(1, amount);
                ps.setString(2, uuid.toString());
                ps.executeUpdate();
            } catch (SQLException e) {
                plugin.getLogger().severe("Error setting shards in DB for " + uuid + ": " + e.getMessage());
            }
        }, plugin.getDatabaseManager().getExecutor());
    }

    public String format(double n) {
        if (n < 1000) {
            // If it's a whole number, show no decimals. If it has decimals, show up to 2.
            if (n == (long) n) return String.format("%d", (long) n);
            return String.format("%.2f", n).replaceAll("\\.?0+$", "");
        }
        
        String[] units = new String[]{"K", "M", "B", "T", "Q", "QT"};
        for (int i = units.length - 1; i >= 0; i--) {
            double divisor = Math.pow(10, (i + 1) * 3);
            if (n >= divisor) {
                double result = n / divisor;
                // If it's a whole number after division (e.g. 1.0), show "1K"
                if (Math.abs(result - Math.round(result)) < 0.0001) {
                    return String.format("%d%s", Math.round(result), units[i]);
                }
                // Otherwise show 1 decimal place (e.g. 1.2K)
                return String.format("%.1f%s", result, units[i]);
            }
        }
        return String.format("%d", (long) n);
    }
}
