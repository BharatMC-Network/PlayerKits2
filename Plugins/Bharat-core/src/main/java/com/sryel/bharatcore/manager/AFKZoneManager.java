package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.SchedulerUtil;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;

public class AFKZoneManager {

    private final BharatCore plugin;
    private final Map<UUID, Location[]> selections = new ConcurrentHashMap<>(); // [pos1, pos2]
    private final Map<String, AFKRegion> regions = new ConcurrentHashMap<>();

    private final Map<UUID, Location> lastPositions = new ConcurrentHashMap<>();

    private final Map<UUID, Integer> countdowns = new ConcurrentHashMap<>();
    private final Map<UUID, String> lastRegionNames = new ConcurrentHashMap<>();
    private final Map<UUID, Double> sessionEarnings = new ConcurrentHashMap<>();

    public AFKZoneManager(BharatCore plugin) {
        this.plugin = plugin;
        load();
        
        // Main AFK Task (Runs every 1 second)
        plugin.activeTasks.add(SchedulerUtil.runGlobalTimer(() -> {
            if (!BharatCore.getInstance().isModuleEnabled("shards")) return;
            
            final int defaultInterval = (int) BharatCore.getInstance().getConfig().getLong("afk-zone-settings.reward-interval", 60);
            final boolean requireMovement = BharatCore.getInstance().getConfig().getBoolean("afk-zone-settings.require-movement", true);
            final String enterMsg = BharatCore.getInstance().getConfig().getString("afk-zone-settings.enter-message", "<#7AFB00>Entering AFK Zone");
            final String leaveMsg = BharatCore.getInstance().getConfig().getString("afk-zone-settings.leave-message", "<#FF4B4B>Leaving AFK Zone");
            final String progressMsg = BharatCore.getInstance().getConfig().getString("afk-zone-settings.actionbar-progress", "<#A303F9>Earned: <white>+{shards} Shards");
            final String titleMsg = BharatCore.getInstance().getConfig().getString("afk-zone-settings.title-timer", "");
            final String subtitleMsg = BharatCore.getInstance().getConfig().getString("afk-zone-settings.subtitle-timer", "<gray>Reward in: <white>{timer}");

            for (Player p : Bukkit.getOnlinePlayers()) {
                Location playerLoc = p.getLocation();
                AFKRegion currentRegion = null;
                
                // Slightly optimized: check last region first
                String lastRegionName = lastRegionNames.get(p.getUniqueId());
                if (lastRegionName != null) {
                    AFKRegion last = regions.get(lastRegionName);
                    if (last != null && last.contains(playerLoc)) {
                        currentRegion = last;
                    }
                }

                if (currentRegion == null) {
                    for (AFKRegion region : regions.values()) {
                        if (region.contains(playerLoc)) {
                            currentRegion = region;
                            break;
                        }
                    }
                }

                String currentRegionName = currentRegion != null ? currentRegion.name : null;

                // Detect Enter/Leave
                if (currentRegionName != null && lastRegionName == null) {
                    CC.sendActionBar(p, enterMsg);
                    countdowns.put(p.getUniqueId(), defaultInterval);
                    sessionEarnings.put(p.getUniqueId(), 0.0);
                } else if (currentRegionName == null && lastRegionName != null) {
                    CC.sendActionBar(p, leaveMsg);
                    sessionEarnings.remove(p.getUniqueId());
                    countdowns.remove(p.getUniqueId());
                    lastPositions.remove(p.getUniqueId());
                }

                lastRegionNames.put(p.getUniqueId(), currentRegionName != null ? currentRegionName : "");

                if (currentRegion != null) {
                    // Movement check
                    if (requireMovement) {
                        Location lastLoc = lastPositions.get(p.getUniqueId());
                        
                        if (lastLoc != null && lastLoc.getWorld().equals(playerLoc.getWorld()) && lastLoc.distanceSquared(playerLoc) < 0.0001) {
                            String moveWarning = BharatCore.getInstance().getConfig().getString("afk-zone-settings.move-warning-message", "<red>⚠ Please move to continue earning rewards!");
                            CC.sendActionBar(p, moveWarning);
                            // Don't update lastPositions here, keep the old one until they move
                            continue;
                        }
                        lastPositions.put(p.getUniqueId(), playerLoc.clone());
                    }

                    int timeLeft = countdowns.getOrDefault(p.getUniqueId(), defaultInterval) - 1;
                    
                    if (timeLeft <= 0) {
                        double reward = currentRegion.getRewardAmount();
                        if (reward > 0) {
                            BharatCore.getInstance().getShardsManager().addShards(p.getUniqueId(), reward);
                            sessionEarnings.put(p.getUniqueId(), sessionEarnings.getOrDefault(p.getUniqueId(), 0.0) + reward);
                        }
                        
                        // Execute Commands
                        if (!currentRegion.commands.isEmpty()) {
                            for (String cmd : currentRegion.commands) {
                                com.sryel.bharatcore.utils.CommandUtil.dispatchConsole("AFK Zone Reward (" + p.getName() + ")", cmd.replace("{player}", p.getName()));
                            }
                        }

                        p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1f, 1f);
                        timeLeft = defaultInterval;
                    }
                    
                    countdowns.put(p.getUniqueId(), timeLeft);

                    // --- Improved Feedback ---
                    String timeStr = String.format("%02d:%02d", timeLeft / 60, timeLeft % 60);
                    double earned = sessionEarnings.getOrDefault(p.getUniqueId(), 0.0);
                    String earnedStr = BharatCore.getInstance().getShardsManager().format(earned);

                    String finalTitle = titleMsg.replace("{timer}", timeStr).replace("{shards}", earnedStr);
                    String finalSubtitle = subtitleMsg.replace("{timer}", timeStr).replace("{shards}", earnedStr);
                    String finalActionBar = progressMsg.replace("{shards}", earnedStr).replace("{timer}", timeStr);

                    p.sendActionBar(CC.parseMixed(finalActionBar));
                    
                    // Send Title/Subtitle using Adventure API (0 fade for smooth updates)
                    if (!finalTitle.isEmpty() || !finalSubtitle.isEmpty()) {
                        net.kyori.adventure.title.Title.Times times = net.kyori.adventure.title.Title.Times.times(
                            net.kyori.adventure.util.Ticks.duration(0), 
                            net.kyori.adventure.util.Ticks.duration(40), // 2 seconds stay 
                            net.kyori.adventure.util.Ticks.duration(0)
                        );
                        net.kyori.adventure.title.Title title = net.kyori.adventure.title.Title.title(
                            CC.parseMixed(finalTitle),
                            CC.parseMixed(finalSubtitle),
                            times
                        );
                        p.showTitle(title);
                    }
                } else {
                    lastRegionNames.remove(p.getUniqueId());
                }
            }
        }, 20L, 20L));
    }

    public double getSessionEarnings(UUID uuid) {
        return sessionEarnings.getOrDefault(uuid, 0.0);
    }

    public void handleQuit(UUID uuid) {
        countdowns.remove(uuid);
        lastRegionNames.remove(uuid);
        lastPositions.remove(uuid);
        sessionEarnings.remove(uuid);
        selections.remove(uuid);
    }

    public void load() {
        plugin.getDatabaseManager().getExecutor().execute(() -> {
            try (Connection con = plugin.getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement("SELECT * FROM bharat_afk_zones")) {
                try (ResultSet rs = ps.executeQuery()) {
                    regions.clear();
                    while (rs.next()) {
                        AFKRegion region = new AFKRegion(
                            rs.getString("name"),
                            rs.getString("world"),
                            rs.getInt("minX"), rs.getInt("minY"), rs.getInt("minZ"),
                            rs.getInt("maxX"), rs.getInt("maxY"), rs.getInt("maxZ"),
                            rs.getDouble("reward"),
                            rs.getString("commands")
                        );
                        regions.put(region.name, region);
                    }
                }
            } catch (SQLException e) {
                plugin.getLogger().severe("Error loading AFK zones from DB: " + e.getMessage());
            }
        });
    }

    public void setSelection(Player p, int pos, Location loc) {
        Location[] sel = selections.computeIfAbsent(p.getUniqueId(), k -> new Location[2]);
        sel[pos - 1] = loc;
        CC.send(p, "<#7AFB00>Position " + pos + " set to " + loc.getBlockX() + ", " + loc.getBlockY() + ", " + loc.getBlockZ());
    }

    public Location[] getSelection(Player p) {
        return selections.get(p.getUniqueId());
    }

    public void createRegion(String name, Location l1, Location l2, double reward, String commands) {
        AFKRegion region = new AFKRegion(name, l1, l2, reward, commands);
        regions.put(name, region);
        
        plugin.getDatabaseManager().getExecutor().execute(() -> {
            String sql = "INSERT INTO bharat_afk_zones (name, world, minX, minY, minZ, maxX, maxY, maxZ, reward, commands) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?) " +
                         "ON CONFLICT(name) DO UPDATE SET world = EXCLUDED.world, minX = EXCLUDED.minX, minY = EXCLUDED.minY, minZ = EXCLUDED.minZ, " +
                         "maxX = EXCLUDED.maxX, maxY = EXCLUDED.maxY, maxZ = EXCLUDED.maxZ, reward = EXCLUDED.reward, commands = EXCLUDED.commands";
            
            // For H2/MySQL compatibility
            String type = plugin.getConfig().getString("storage.type", "H2").toUpperCase();
            if (type.equals("MYSQL")) {
                sql = "INSERT INTO bharat_afk_zones (name, world, minX, minY, minZ, maxX, maxY, maxZ, reward, commands) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?) " +
                      "ON DUPLICATE KEY UPDATE world = VALUES(world), minX = VALUES(minX), minY = VALUES(minY), minZ = VALUES(minZ), " +
                      "maxX = VALUES(maxX), maxY = VALUES(maxY), maxZ = VALUES(maxZ), reward = VALUES(reward), commands = VALUES(commands)";
            } else if (type.equals("H2")) {
                sql = "MERGE INTO bharat_afk_zones (name, world, minX, minY, minZ, maxX, maxY, maxZ, reward, commands) KEY(name) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            }

            try (Connection con = plugin.getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, name);
                ps.setString(2, region.world);
                ps.setInt(3, region.minX);
                ps.setInt(4, region.minY);
                ps.setInt(5, region.minZ);
                ps.setInt(6, region.maxX);
                ps.setInt(7, region.maxY);
                ps.setInt(8, region.maxZ);
                ps.setDouble(9, reward);
                ps.setString(10, commands);
                ps.executeUpdate();
            } catch (SQLException e) {
                plugin.getLogger().severe("Error saving AFK zone to DB: " + e.getMessage());
            }
        });
    }

    public void handleLogout(UUID uuid) {
        selections.remove(uuid);
        lastPositions.remove(uuid);
        sessionEarnings.remove(uuid);
    }

    public static class AFKRegion {
        public String name, world;
        public int minX, minY, minZ, maxX, maxY, maxZ;
        public double rewardAmount;
        public List<String> commands = new ArrayList<>();

        public AFKRegion(String name, Location l1, Location l2, double reward, String commandsStr) {
            this.name = name;
            this.world = l1.getWorld().getName();
            this.minX = Math.min(l1.getBlockX(), l2.getBlockX());
            this.minY = Math.min(l1.getBlockY(), l2.getBlockY());
            this.minZ = Math.min(l1.getBlockZ(), l2.getBlockZ());
            this.maxX = Math.max(l1.getBlockX(), l2.getBlockX());
            this.maxY = Math.max(l1.getBlockY(), l2.getBlockY());
            this.maxZ = Math.max(l1.getBlockZ(), l2.getBlockZ());
            this.rewardAmount = reward;
            if (commandsStr != null && !commandsStr.isEmpty()) {
                this.commands.addAll(java.util.Arrays.asList(commandsStr.split(";")));
            }
        }

        public AFKRegion(String name, String world, int minX, int minY, int minZ, int maxX, int maxY, int maxZ, double reward, String commandsStr) {
            this.name = name;
            this.world = world;
            this.minX = minX; this.minY = minY; this.minZ = minZ;
            this.maxX = maxX; this.maxY = maxY; this.maxZ = maxZ;
            this.rewardAmount = reward;
            if (commandsStr != null && !commandsStr.isEmpty()) {
                this.commands.addAll(java.util.Arrays.asList(commandsStr.split(";")));
            }
        }

        public boolean contains(Location loc) {
            if (!loc.getWorld().getName().equalsIgnoreCase(world)) return false;
            return loc.getX() >= minX && loc.getX() <= maxX + 1 &&
                   loc.getY() >= minY && loc.getY() <= maxY + 1 &&
                   loc.getZ() >= minZ && loc.getZ() <= maxZ + 1;
        }

        public double getRewardAmount() { return rewardAmount; }
    }
    
    public List<Player> getPlayersInZones() {
        List<Player> inZone = new ArrayList<>();
        for (Map.Entry<UUID, String> entry : lastRegionNames.entrySet()) {
            if (entry.getValue() != null && !entry.getValue().isEmpty()) {
                Player p = Bukkit.getPlayer(entry.getKey());
                if (p != null) inZone.add(p);
            }
        }
        return inZone;
    }

    public Map<String, AFKRegion> getRegions() {
        return regions;
    }

    public ItemStack getWand() {
        return new com.sryel.bharatcore.utils.ItemBuilder(Material.GOLDEN_AXE)
            .name("<#7AFB00><bold>AFK Zone Wand")
            .lore("<gray>Left-Click: Set Pos 1", "<gray>Right-Click: Set Pos 2")
            .build();
    }
}
