package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.SchedulerUtil;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.util.io.BukkitObjectInputStream;
import org.bukkit.util.io.BukkitObjectOutputStream;
import org.yaml.snakeyaml.external.biz.base64Coder.Base64Coder;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

public class JailManager {
    private final BharatCore plugin;
    private final Map<String, Jail> jails = new HashMap<>();
    private final Map<UUID, JailedPlayer> jailedPlayers = new HashMap<>();
    private final Map<UUID, Location> wandPos1 = new HashMap<>();
    private final Map<UUID, Location> wandPos2 = new HashMap<>();

    public JailManager(BharatCore plugin) {
        this.plugin = plugin;
        loadJails();
        loadJailedPlayers();
        startJailTicker();
    }

    public void loadJails() {
        jails.clear();
        try (Connection con = plugin.getDatabaseManager().getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM bharat_jails");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String name = rs.getString("name");
                World world = Bukkit.getWorld(rs.getString("world"));
                if (world == null) continue;
                
                double minX = rs.getDouble("min_x");
                double minY = rs.getDouble("min_y");
                double minZ = rs.getDouble("min_z");
                double maxX = rs.getDouble("max_x");
                double maxY = rs.getDouble("max_y");
                double maxZ = rs.getDouble("max_z");
                
                Location spawn = new Location(world, rs.getDouble("spawn_x"), rs.getDouble("spawn_y"), rs.getDouble("spawn_z"), rs.getFloat("spawn_yaw"), rs.getFloat("spawn_pitch"));
                
                jails.put(name.toLowerCase(), new Jail(name, minX, minY, minZ, maxX, maxY, maxZ, spawn));
            }
            plugin.getLogger().info("Loaded " + jails.size() + " jails.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void loadJailedPlayers() {
        jailedPlayers.clear();
        try (Connection con = plugin.getDatabaseManager().getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM bharat_jail_data");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                UUID uuid = UUID.fromString(rs.getString("uuid"));
                String jailName = rs.getString("jail_name");
                long timeLeft = rs.getLong("time_left");
                long initialTime = rs.getLong("initial_time");
                int blocksLeft = rs.getInt("blocks_left");
                String reason = rs.getString("reason");
                String jailedBy = rs.getString("jailed_by");
                long jailedAt = rs.getLong("jailed_at");
                String inventoryBase64 = rs.getString("previous_inventory");
                
                jailedPlayers.put(uuid, new JailedPlayer(uuid, jailName, timeLeft, initialTime, blocksLeft, reason, jailedBy, jailedAt, inventoryBase64));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void setWandPos1(Player player, Location loc) {
        wandPos1.put(player.getUniqueId(), loc);
        com.sryel.bharatcore.utils.CC.send(player, "<success>Pos 1 set to " + loc.getBlockX() + ", " + loc.getBlockY() + ", " + loc.getBlockZ());
    }

    public void setWandPos2(Player player, Location loc) {
        wandPos2.put(player.getUniqueId(), loc);
        com.sryel.bharatcore.utils.CC.send(player, "<success>Pos 2 set to " + loc.getBlockX() + ", " + loc.getBlockY() + ", " + loc.getBlockZ());
    }

    public void createJail(Player player, String name) {
        Location p1 = wandPos1.get(player.getUniqueId());
        Location p2 = wandPos2.get(player.getUniqueId());
        if (p1 == null || p2 == null || p1.getWorld() != p2.getWorld()) {
            com.sryel.bharatcore.utils.CC.send(player, "<error>You must set Pos 1 and Pos 2 in the same world using the Jail Wand!");
            return;
        }

        World world = p1.getWorld();
        double minX = Math.min(p1.getX(), p2.getX());
        double minY = Math.min(p1.getY(), p2.getY());
        double minZ = Math.min(p1.getZ(), p2.getZ());
        double maxX = Math.max(p1.getX(), p2.getX());
        double maxY = Math.max(p1.getY(), p2.getY());
        double maxZ = Math.max(p1.getZ(), p2.getZ());
        Location spawn = player.getLocation();

        Jail jail = new Jail(name, minX, minY, minZ, maxX, maxY, maxZ, spawn);
        jails.put(name.toLowerCase(), jail);

        plugin.getDatabaseManager().getExecutor().execute(() -> {
            try (Connection con = plugin.getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement(
                         "INSERT INTO bharat_jails (name, world, min_x, min_y, min_z, max_x, max_y, max_z, spawn_x, spawn_y, spawn_z, spawn_yaw, spawn_pitch) " +
                         "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) " +
                         "ON CONFLICT (name) DO UPDATE SET world=EXCLUDED.world, min_x=EXCLUDED.min_x, min_y=EXCLUDED.min_y, min_z=EXCLUDED.min_z, " +
                         "max_x=EXCLUDED.max_x, max_y=EXCLUDED.max_y, max_z=EXCLUDED.max_z, spawn_x=EXCLUDED.spawn_x, spawn_y=EXCLUDED.spawn_y, " +
                         "spawn_z=EXCLUDED.spawn_z, spawn_yaw=EXCLUDED.spawn_yaw, spawn_pitch=EXCLUDED.spawn_pitch")) {
                
                ps.setString(1, name);
                ps.setString(2, world.getName());
                ps.setDouble(3, minX);
                ps.setDouble(4, minY);
                ps.setDouble(5, minZ);
                ps.setDouble(6, maxX);
                ps.setDouble(7, maxY);
                ps.setDouble(8, maxZ);
                ps.setDouble(9, spawn.getX());
                ps.setDouble(10, spawn.getY());
                ps.setDouble(11, spawn.getZ());
                ps.setFloat(12, spawn.getYaw());
                ps.setFloat(13, spawn.getPitch());
                ps.executeUpdate();
                
                com.sryel.bharatcore.utils.CC.send(player, "<success>Successfully created/updated jail '" + name + "'. Spawn set to your location.");
            } catch (SQLException e) {
                e.printStackTrace();
                com.sryel.bharatcore.utils.CC.send(player, "<error>Database error saving jail.");
            }
        });
    }

    public void setJailSpawn(String name, Location spawn) {
        Jail jail = jails.get(name.toLowerCase());
        if (jail != null) {
            jail.spawn = spawn;
            plugin.getDatabaseManager().getExecutor().execute(() -> {
                try (Connection con = plugin.getDatabaseManager().getConnection();
                     PreparedStatement ps = con.prepareStatement(
                             "UPDATE bharat_jails SET world=?, spawn_x=?, spawn_y=?, spawn_z=?, spawn_yaw=?, spawn_pitch=? WHERE name=?")) {
                    ps.setString(1, spawn.getWorld().getName());
                    ps.setDouble(2, spawn.getX());
                    ps.setDouble(3, spawn.getY());
                    ps.setDouble(4, spawn.getZ());
                    ps.setFloat(5, spawn.getYaw());
                    ps.setFloat(6, spawn.getPitch());
                    ps.setString(7, jail.name);
                    ps.executeUpdate();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            });
        }
    }

    public Jail getJail(String name) {
        return jails.get(name.toLowerCase());
    }

    public boolean isJailed(UUID uuid) {
        return jailedPlayers.containsKey(uuid);
    }

    public JailedPlayer getJailedPlayer(UUID uuid) {
        return jailedPlayers.get(uuid);
    }
    
    public Collection<Jail> getJails() {
        return jails.values();
    }
    
    public Collection<JailedPlayer> getJailedPlayers() {
        return jailedPlayers.values();
    }

    public void jailPlayer(Player target, String jailName, long durationMillis, String reason, String jailedBy) {
        Jail jail = getJail(jailName);
        if (jail == null) return;

        UUID uuid = target.getUniqueId();
        
        // Save and clear inventory
        String inventoryBase64 = toBase64(target.getInventory());
        target.getInventory().clear();
        
        // Give Prison uniform and pickaxe
        target.getInventory().setHelmet(new ItemStack(Material.LEATHER_HELMET));
        target.getInventory().setChestplate(new ItemStack(Material.LEATHER_CHESTPLATE));
        target.getInventory().setLeggings(new ItemStack(Material.LEATHER_LEGGINGS));
        target.getInventory().setBoots(new ItemStack(Material.LEATHER_BOOTS));
        target.getInventory().addItem(new ItemStack(Material.WOODEN_PICKAXE));

        JailedPlayer jp = new JailedPlayer(uuid, jail.name, durationMillis, durationMillis, 0, reason, jailedBy, System.currentTimeMillis(), inventoryBase64);
        jailedPlayers.put(uuid, jp);
        
        saveJailedPlayer(jp);
        incrementJailCount(uuid);
        
        target.teleport(jail.spawn);
        target.sendTitle("<error>§lYOU HAVE BEEN JAILED", "<highlight>Mine stone to reduce your time!", 10, 100, 20);
        target.playSound(target.getLocation(), org.bukkit.Sound.ENTITY_LIGHTNING_BOLT_THUNDER, 1f, 1f);
    }

    public void unjailPlayer(UUID uuid) {
        JailedPlayer jp = jailedPlayers.remove(uuid);
        if (jp != null) {
            try (Connection con = plugin.getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement("DELETE FROM bharat_jail_data WHERE uuid = ?")) {
                ps.setString(1, uuid.toString());
                ps.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }

            Player p = Bukkit.getPlayer(uuid);
            if (p != null) {
                p.getInventory().clear();
                if (jp.previousInventoryBase64 != null && !jp.previousInventoryBase64.isEmpty()) {
                    restoreInventory(p, jp.previousInventoryBase64);
                }
                
                Location spawn = Bukkit.getWorlds().get(0).getSpawnLocation();
                p.teleport(spawn);
                com.sryel.bharatcore.utils.CC.send(p, "<success>You have served your time. Do not break the rules again.");
            }
        }
    }

    private void saveJailedPlayer(JailedPlayer jp) {
        plugin.getDatabaseManager().getExecutor().execute(() -> {
            try (Connection con = plugin.getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement(
                         "INSERT INTO bharat_jail_data (uuid, jail_name, time_left, initial_time, blocks_left, reason, jailed_by, jailed_at, previous_inventory) " +
                         "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?) " +
                         "ON CONFLICT (uuid) DO UPDATE SET jail_name=EXCLUDED.jail_name, time_left=EXCLUDED.time_left, initial_time=EXCLUDED.initial_time, " +
                         "blocks_left=EXCLUDED.blocks_left, reason=EXCLUDED.reason, jailed_by=EXCLUDED.jailed_by, jailed_at=EXCLUDED.jailed_at, previous_inventory=EXCLUDED.previous_inventory")) {
                
                ps.setString(1, jp.uuid.toString());
                ps.setString(2, jp.jailName);
                ps.setLong(3, jp.timeLeft);
                ps.setLong(4, jp.initialTime);
                ps.setInt(5, jp.blocksLeft);
                ps.setString(6, jp.reason);
                ps.setString(7, jp.jailedBy);
                ps.setLong(8, jp.jailedAt);
                ps.setString(9, jp.previousInventoryBase64);
                ps.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        });
    }

    private void incrementJailCount(UUID uuid) {
        long time = System.currentTimeMillis();
        com.sryel.bharatcore.model.PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
        if (profile != null) {
            profile.setJailCount(profile.getJailCount() + 1);
            profile.setLastJailedAt(time);
        }
        java.util.concurrent.CompletableFuture.runAsync(() -> {
            try (java.sql.Connection con = plugin.getDatabaseManager().getConnection();
                 java.sql.PreparedStatement ps = con.prepareStatement("UPDATE bharat_profiles SET jail_count = jail_count + 1, last_jailed_at = ? WHERE uuid = ?")) {
                ps.setLong(1, time);
                ps.setString(2, uuid.toString());
                ps.executeUpdate();
            } catch (java.sql.SQLException e) {
                e.printStackTrace();
            }
        }, plugin.getDatabaseManager().getExecutor());
    }

    public int getJailCount(UUID uuid) {
        com.sryel.bharatcore.model.PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
        if (profile != null) {
            return profile.getJailCount();
        }
        try (Connection con = plugin.getDatabaseManager().getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT jail_count FROM bharat_profiles WHERE uuid = ?");) {
            ps.setString(1, uuid.toString());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt("jail_count");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public long getLastJailedAt(UUID uuid) {
        com.sryel.bharatcore.model.PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
        if (profile != null) {
            return profile.getLastJailedAt();
        }
        try (Connection con = plugin.getDatabaseManager().getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT last_jailed_at FROM bharat_profiles WHERE uuid = ?");) {
            ps.setString(1, uuid.toString());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getLong("last_jailed_at");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    private void startJailTicker() {
        SchedulerUtil.runAsyncTimer(() -> {
            List<JailedPlayer> toSave = new ArrayList<>();
            List<UUID> toRelease = new ArrayList<>();
            
            for (Player p : Bukkit.getOnlinePlayers()) {
                JailedPlayer jp = jailedPlayers.get(p.getUniqueId());
                if (jp != null) {
                    jp.timeLeft -= 1000;
                    if (jp.timeLeft <= 0) {
                        toRelease.add(jp.uuid);
                    } else {
                        toSave.add(jp);
                        sendActionbar(p, jp);
                    }
                }
            }
            
            SchedulerUtil.runGlobalTask(() -> {
                for (UUID uuid : toRelease) {
                    unjailPlayer(uuid);
                }
            });

            // Batch save
            if (!toSave.isEmpty()) {
                try (Connection con = plugin.getDatabaseManager().getConnection();
                     PreparedStatement ps = con.prepareStatement("UPDATE bharat_jail_data SET time_left = ?, blocks_left = ? WHERE uuid = ?")) {
                    for (JailedPlayer jp : toSave) {
                        ps.setLong(1, jp.timeLeft);
                        ps.setInt(2, jp.blocksLeft);
                        ps.setString(3, jp.uuid.toString());
                        ps.addBatch();
                    }
                    ps.executeBatch();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            
        }, 20L, 20L);
    }

    private void sendActionbar(Player p, JailedPlayer jp) {
        long sec = jp.timeLeft / 1000;
        long m = sec / 60;
        long h = m / 60;
        long d = h / 24;
        String formatted = String.format("%02d:%02d:%02d", h % 24, m % 60, sec % 60);
        if (d > 0) formatted = d + "d " + formatted;
        
        com.sryel.bharatcore.utils.CC.sendActionBar(p, "<error><b>JAIL TIME REMAINING:</b> " + formatted + " <dark_gray>| <gray>Mine blocks to reduce!");
    }
    
    public void reduceTime(UUID uuid, long amountMillis) {
        JailedPlayer jp = jailedPlayers.get(uuid);
        if (jp != null) {
            jp.timeLeft -= amountMillis;
            if (jp.timeLeft <= 0) {
                unjailPlayer(uuid);
            }
        }
    }

    // --- Inventory Utils ---
    private String toBase64(PlayerInventory inventory) {
        try {
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            BukkitObjectOutputStream dataOutput = new BukkitObjectOutputStream(outputStream);
            dataOutput.writeInt(inventory.getSize());
            for (int i = 0; i < inventory.getSize(); i++) {
                dataOutput.writeObject(inventory.getItem(i));
            }
            dataOutput.close();
            return Base64Coder.encodeLines(outputStream.toByteArray());
        } catch (Exception e) {
            return "";
        }
    }

    private void restoreInventory(Player player, String data) {
        try {
            ByteArrayInputStream inputStream = new ByteArrayInputStream(Base64Coder.decodeLines(data));
            BukkitObjectInputStream dataInput = new BukkitObjectInputStream(inputStream);
            int size = dataInput.readInt();
            for (int i = 0; i < size; i++) {
                ItemStack item = (ItemStack) dataInput.readObject();
                if (item != null) player.getInventory().setItem(i, item);
            }
            dataInput.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // --- Models ---
    public static class Jail {
        public String name;
        public double minX, minY, minZ, maxX, maxY, maxZ;
        public Location spawn;

        public Jail(String name, double minX, double minY, double minZ, double maxX, double maxY, double maxZ, Location spawn) {
            this.name = name;
            this.minX = Math.min(minX, maxX);
            this.minY = Math.min(minY, maxY);
            this.minZ = Math.min(minZ, maxZ);
            this.maxX = Math.max(minX, maxX);
            this.maxY = Math.max(minY, maxY);
            this.maxZ = Math.max(minZ, maxZ);
            this.spawn = spawn;
        }

        public boolean contains(Location loc) {
            if (spawn.getWorld() != loc.getWorld()) return false;
            return loc.getX() >= minX && loc.getX() <= maxX &&
                   loc.getY() >= minY && loc.getY() <= maxY &&
                   loc.getZ() >= minZ && loc.getZ() <= maxZ;
        }
    }

    public static class JailedPlayer {
        public UUID uuid;
        public String jailName;
        public long timeLeft;
        public long initialTime;
        public int blocksLeft;
        public String reason;
        public String jailedBy;
        public long jailedAt;
        public String previousInventoryBase64;

        public JailedPlayer(UUID uuid, String jailName, long timeLeft, long initialTime, int blocksLeft, String reason, String jailedBy, long jailedAt, String previousInventoryBase64) {
            this.uuid = uuid;
            this.jailName = jailName;
            this.timeLeft = timeLeft;
            this.initialTime = initialTime;
            this.blocksLeft = blocksLeft;
            this.reason = reason;
            this.jailedBy = jailedBy;
            this.jailedAt = jailedAt;
            this.previousInventoryBase64 = previousInventoryBase64;
        }
    }
}
