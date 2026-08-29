package com.sryel.bharatpolice.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatpolice.BharatPolice;
import org.bukkit.Bukkit;
import org.bukkit.Location;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class FirManager {

    private final BharatPolice plugin;
    private Location policeStationLocation;

    public FirManager(BharatPolice plugin) {
        this.plugin = plugin;
        initTable();
        loadStationLocation();
    }

    private void initTable() {
        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            try (Connection con = BharatCore.getInstance().getDatabaseManager().getConnection();
                 Statement stmt = con.createStatement()) {
                
                String storageType = BharatCore.getInstance().getConfig().getString("storage.type", "H2").toUpperCase();
                if (storageType.equals("POSTGRES")) {
                    stmt.execute("CREATE TABLE IF NOT EXISTS bharat_police_fir (" +
                            "id SERIAL PRIMARY KEY, " +
                            "reporter_uuid VARCHAR(36), " +
                            "suspect_name VARCHAR(16), " +
                            "reason TEXT, " +
                            "timestamp BIGINT, " +
                            "status VARCHAR(16) DEFAULT 'PENDING')");
                } else {
                    stmt.execute("CREATE TABLE IF NOT EXISTS bharat_police_fir (" +
                            "id INT AUTO_INCREMENT PRIMARY KEY, " +
                            "reporter_uuid VARCHAR(36), " +
                            "suspect_name VARCHAR(16), " +
                            "reason TEXT, " +
                            "timestamp BIGINT, " +
                            "status VARCHAR(16) DEFAULT 'PENDING')");
                }
            } catch (SQLException e) {
                plugin.getLogger().severe("Failed to initialize FIR table: " + e.getMessage());
            }
        });
    }

    private void loadStationLocation() {
        if (plugin.getConfig().contains("station.world")) {
            String world = plugin.getConfig().getString("station.world");
            double x = plugin.getConfig().getDouble("station.x");
            double y = plugin.getConfig().getDouble("station.y");
            double z = plugin.getConfig().getDouble("station.z");
            float yaw = (float) plugin.getConfig().getDouble("station.yaw");
            float pitch = (float) plugin.getConfig().getDouble("station.pitch");
            if (Bukkit.getWorld(world) != null) {
                policeStationLocation = new Location(Bukkit.getWorld(world), x, y, z, yaw, pitch);
            }
        }
    }

    public void setStationLocation(Location loc) {
        this.policeStationLocation = loc;
        plugin.getConfig().set("station.world", loc.getWorld().getName());
        plugin.getConfig().set("station.x", loc.getX());
        plugin.getConfig().set("station.y", loc.getY());
        plugin.getConfig().set("station.z", loc.getZ());
        plugin.getConfig().set("station.yaw", loc.getYaw());
        plugin.getConfig().set("station.pitch", loc.getPitch());
        plugin.saveConfig();
    }

    public Location getStationLocation() {
        return policeStationLocation;
    }

    public boolean isAtStation(Location loc) {
        if (policeStationLocation == null) return false;
        if (!loc.getWorld().equals(policeStationLocation.getWorld())) return false;
        return loc.distanceSquared(policeStationLocation) <= 25 * 25; // 25 block radius
    }

    public void fileFir(UUID reporter, String suspectName, String reason) {
        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            try (Connection con = BharatCore.getInstance().getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement("INSERT INTO bharat_police_fir (reporter_uuid, suspect_name, reason, timestamp, status) VALUES (?, ?, ?, ?, ?)")) {
                ps.setString(1, reporter.toString());
                ps.setString(2, suspectName);
                ps.setString(3, reason);
                ps.setLong(4, System.currentTimeMillis());
                ps.setString(5, "PENDING");
                ps.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        });
    }
}
