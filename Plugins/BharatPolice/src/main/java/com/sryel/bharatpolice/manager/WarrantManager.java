package com.sryel.bharatpolice.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatpolice.BharatPolice;
import org.bukkit.Bukkit;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.UUID;

public class WarrantManager {

    private final BharatPolice plugin;

    public WarrantManager(BharatPolice plugin) {
        this.plugin = plugin;
        initTable();
    }

    private void initTable() {
        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            try (Connection con = BharatCore.getInstance().getDatabaseManager().getConnection();
                 Statement stmt = con.createStatement()) {
                
                stmt.execute("CREATE TABLE IF NOT EXISTS bharat_police_warrants (" +
                        "player_name VARCHAR(16) PRIMARY KEY, " +
                        "issued_by VARCHAR(36), " +
                        "reason TEXT, " +
                        "timestamp BIGINT)");
            } catch (SQLException e) {
                plugin.getLogger().severe("Failed to initialize Warrant table: " + e.getMessage());
            }
        });
    }

    public void issueWarrant(String suspectName, UUID judge, String reason) {
        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            try (Connection con = BharatCore.getInstance().getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement("INSERT INTO bharat_police_warrants (player_name, issued_by, reason, timestamp) VALUES (?, ?, ?, ?) ON DUPLICATE KEY UPDATE reason = ?, timestamp = ?")) {
                ps.setString(1, suspectName);
                ps.setString(2, judge.toString());
                ps.setString(3, reason);
                ps.setLong(4, System.currentTimeMillis());
                ps.setString(5, reason);
                ps.setLong(6, System.currentTimeMillis());
                ps.executeUpdate();
            } catch (SQLException e) {
                // If it's H2 or Postgres, ON DUPLICATE KEY UPDATE might not work. Use MERGE or standard ON CONFLICT
                try {
                    String storageType = BharatCore.getInstance().getConfig().getString("storage.type", "H2").toUpperCase();
                    Connection con2 = BharatCore.getInstance().getDatabaseManager().getConnection();
                    PreparedStatement ps2;
                    if (storageType.equals("POSTGRES")) {
                        ps2 = con2.prepareStatement("INSERT INTO bharat_police_warrants (player_name, issued_by, reason, timestamp) VALUES (?, ?, ?, ?) ON CONFLICT (player_name) DO UPDATE SET reason = EXCLUDED.reason, timestamp = EXCLUDED.timestamp");
                    } else if (storageType.equals("MYSQL")) {
                        ps2 = con2.prepareStatement("INSERT INTO bharat_police_warrants (player_name, issued_by, reason, timestamp) VALUES (?, ?, ?, ?) ON DUPLICATE KEY UPDATE reason = VALUES(reason), timestamp = VALUES(timestamp)");
                    } else if (storageType.equals("SQLITE")) {
                        ps2 = con2.prepareStatement("REPLACE INTO bharat_police_warrants (player_name, issued_by, reason, timestamp) VALUES (?, ?, ?, ?)");
                    } else { // H2 MERGE
                        ps2 = con2.prepareStatement("MERGE INTO bharat_police_warrants KEY(player_name) VALUES (?, ?, ?, ?)");
                    }
                    ps2.setString(1, suspectName);
                    ps2.setString(2, judge.toString());
                    ps2.setString(3, reason);
                    ps2.setLong(4, System.currentTimeMillis());
                    ps2.executeUpdate();
                    ps2.close();
                    con2.close();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        });
    }

    public void revokeWarrant(String suspectName) {
        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            try (Connection con = BharatCore.getInstance().getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement("DELETE FROM bharat_police_warrants WHERE player_name = ?")) {
                ps.setString(1, suspectName);
                ps.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        });
    }

    public boolean hasWarrant(String suspectName) {
        try (Connection con = BharatCore.getInstance().getDatabaseManager().getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM bharat_police_warrants WHERE player_name = ?")) {
            ps.setString(1, suspectName);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
