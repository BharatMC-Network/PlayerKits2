package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.SchedulerUtil;
import com.sryel.bharatcore.utils.BCTask;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.io.IOException;
import java.sql.*;
import java.util.Collections;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class HomesManager {

    private final BharatCore plugin;
    // Cache to prevent frequent disk reads. Using ConcurrentHashMap for thread safety.
    // Inner maps are also ConcurrentHashMap to allow safe async reads (PAPI, etc) during modifications.
    public final Map<UUID, Map<String, Location>> homesCache = new ConcurrentHashMap<>();
    public final Map<String, PublicHome> publicHomes = new ConcurrentHashMap<>();

    public static class PublicHome {
        public UUID owner;
        public String ownerName;
        public String homeName;
        public Location location;
        
        public PublicHome(UUID owner, String ownerName, String homeName, Location location) {
            this.owner = owner;
            this.ownerName = ownerName;
            this.homeName = homeName;
            this.location = location;
        }
    }

    public HomesManager(BharatCore plugin) {
        this.plugin = plugin;
    }

    /**
     * Loads homes for a specific player into memory.
     * Should be called ASYNC during join.
     */
    public void loadPlayerHomes(UUID uuid) {
        plugin.getDatabaseManager().getExecutor().execute(() -> {
            Map<String, Location> locs = new ConcurrentHashMap<>();
            
            // 1. Try loading from SQL
            try (Connection con = plugin.getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement("SELECT * FROM bharat_homes WHERE uuid = ?")) {
                ps.setString(1, uuid.toString());
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        String worldName = rs.getString("world");
                        org.bukkit.World world = Bukkit.getWorld(worldName);
                        if (world != null) {
                            Location loc = new Location(world, rs.getDouble("x"), rs.getDouble("y"), rs.getDouble("z"), rs.getFloat("yaw"), rs.getFloat("pitch"));
                            locs.put(rs.getString("name").toLowerCase(), loc);
                        }
                    }
                }
            } catch (SQLException e) {
                plugin.getLogger().severe("Failed to load homes for " + uuid + " from SQL: " + e.getMessage());
            }

            homesCache.put(uuid, locs);
        });
    }

    public void unloadPlayerHomes(UUID uuid) {
        homesCache.remove(uuid);
    }

    public void setHome(UUID uuid, String name, Location loc) {
        homesCache.computeIfAbsent(uuid, k -> new ConcurrentHashMap<>()).put(name.toLowerCase(), loc);
        
        SchedulerUtil.runAsync(() -> {
            try (Connection con = plugin.getDatabaseManager().getConnection()) {
                String sql;
                String storageType = plugin.getConfig().getString("storage.type", "H2").toUpperCase();
                if (storageType.equals("POSTGRES")) {
                    sql = "INSERT INTO bharat_homes (uuid, name, world, x, y, z, yaw, pitch) VALUES (?, ?, ?, ?, ?, ?, ?, ?) " +
                          "ON CONFLICT(uuid, name) DO UPDATE SET world = excluded.world, x = excluded.x, y = excluded.y, z = excluded.z, yaw = excluded.yaw, pitch = excluded.pitch";
                } else if (storageType.equals("MYSQL")) {
                    sql = "INSERT INTO bharat_homes (uuid, name, world, x, y, z, yaw, pitch) VALUES (?, ?, ?, ?, ?, ?, ?, ?) " +
                          "ON DUPLICATE KEY UPDATE world = VALUES(world), x = VALUES(x), y = VALUES(y), z = VALUES(z), yaw = VALUES(yaw), pitch = VALUES(pitch)";
                } else if (storageType.equals("SQLITE")) {
                    sql = "REPLACE INTO bharat_homes (uuid, name, world, x, y, z, yaw, pitch) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
                } else {
                    sql = "MERGE INTO bharat_homes (uuid, name, world, x, y, z, yaw, pitch) KEY(uuid, name) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
                }
                
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, uuid.toString());
                    ps.setString(2, name.toLowerCase());
                    ps.setString(3, loc.getWorld().getName());
                    ps.setDouble(4, loc.getX());
                    ps.setDouble(5, loc.getY());
                    ps.setDouble(6, loc.getZ());
                    ps.setFloat(7, loc.getYaw());
                    ps.setFloat(8, loc.getPitch());
                    ps.executeUpdate();
                }
            } catch (SQLException e) {
                plugin.getLogger().severe("Error saving home to SQL: " + e.getMessage());
            }
        });
    }

    public void deleteHome(UUID uuid, String name) {
        Map<String, Location> playerHomes = homesCache.get(uuid);
        if (playerHomes != null) {
            playerHomes.remove(name.toLowerCase());
            plugin.getDatabaseManager().getExecutor().execute(() -> {
                try (Connection con = plugin.getDatabaseManager().getConnection();
                     PreparedStatement ps = con.prepareStatement("DELETE FROM bharat_homes WHERE uuid = ? AND name = ?")) {
                    ps.setString(1, uuid.toString());
                    ps.setString(2, name.toLowerCase());
                    ps.executeUpdate();
                } catch (SQLException e) {
                    plugin.getLogger().severe("Error deleting home from SQL: " + e.getMessage());
                }
            });
        }
    }

    public void setHomePublic(UUID uuid, String name, boolean isPublic) {
        plugin.getDatabaseManager().getExecutor().execute(() -> {
            try (Connection con = plugin.getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement("UPDATE bharat_homes SET is_public = ? WHERE uuid = ? AND name = ?")) {
                ps.setBoolean(1, isPublic);
                ps.setString(2, uuid.toString());
                ps.setString(3, name.toLowerCase());
                ps.executeUpdate();
            } catch (SQLException e) {
                plugin.getLogger().severe("Error updating home privacy: " + e.getMessage());
            }
        });
    }

    public void loadPublicHomes() {
        plugin.getDatabaseManager().getExecutor().execute(() -> {
            try (Connection con = plugin.getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement("SELECT h.*, s.player_name FROM bharat_homes h JOIN bharat_stats s ON h.uuid = s.uuid WHERE h.is_public = TRUE")) {
                ResultSet rs = ps.executeQuery();
                publicHomes.clear();
                while (rs.next()) {
                    String worldName = rs.getString("world");
                    org.bukkit.World world = Bukkit.getWorld(worldName);
                    if (world != null) {
                        Location loc = new Location(world, rs.getDouble("x"), rs.getDouble("y"), rs.getDouble("z"), rs.getFloat("yaw"), rs.getFloat("pitch"));
                        UUID uuid = UUID.fromString(rs.getString("uuid"));
                        String ownerName = rs.getString("player_name");
                        String homeName = rs.getString("name");
                        publicHomes.put(ownerName.toLowerCase() + ":" + homeName.toLowerCase(), new PublicHome(uuid, ownerName, homeName, loc));
                    }
                }
            } catch (SQLException e) {
                plugin.getLogger().severe("Error loading public homes: " + e.getMessage());
            }
        });
    }

    public Location getHome(UUID uuid, String name) {
        Map<String, Location> playerHomes = homesCache.get(uuid);
        return (playerHomes != null) ? playerHomes.get(name.toLowerCase()) : null;
    }

    public Map<String, Location> getHomes(UUID uuid) {
        return homesCache.getOrDefault(uuid, Collections.emptyMap());
    }



    public void teleportWithDelay(Player player, Location loc) {
        int delay = plugin.getConfig().getInt("teleport-settings.home-warmup", 5);
        plugin.getTeleportManager().teleportWithWarmup(player, loc, delay);
    }

    public int getMaxHomes(Player player) {
        if (player.hasPermission("bharatcore.homes.unlimited") || player.hasPermission("bharatcore.homes.*") || player.isOp()) {
            return 100; // Cap at 100 for GUI stability, even if 'unlimited'
        }

        int defaultLimit = plugin.getConfig().getInt("home-settings.default-max-homes", 1);
        boolean stacking = plugin.getConfig().getBoolean("home-settings.permission-stacking", false);

        int limit = defaultLimit;
        int highestPerm = 0;
        int stackedPerm = 0;

        for (org.bukkit.permissions.PermissionAttachmentInfo permInfo : player.getEffectivePermissions()) {
            String perm = permInfo.getPermission().toLowerCase();
            if (perm.startsWith("bharatcore.homes.") || perm.startsWith("bmccore.homes.")) {
                try {
                    String valueStr = perm.contains("bharatcore.homes.") 
                        ? perm.substring("bharatcore.homes.".length())
                        : perm.substring("bmccore.homes.".length());
                    
                    int value = Integer.parseInt(valueStr);
                    if (value > highestPerm) highestPerm = value;
                    stackedPerm += value;
                } catch (NumberFormatException ignored) {}
            }
        }

        if (stacking) {
            limit += stackedPerm;
        } else {
            limit = Math.max(limit, highestPerm);
        }

        return limit;
    }

    public int getHomesCount(UUID uuid) {
        return getHomes(uuid).size();
    }
}
