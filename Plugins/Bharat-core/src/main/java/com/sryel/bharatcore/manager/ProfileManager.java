package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.model.PlayerProfile;
import com.sryel.bharatcore.utils.SchedulerUtil;
import org.bukkit.Bukkit;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Map;
import java.util.UUID;
import java.util.List;
import java.util.ArrayList;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;

public class ProfileManager {

    private final BharatCore plugin;
    private final Map<UUID, PlayerProfile> profileMap;

    public ProfileManager(BharatCore plugin) {
        this.plugin = plugin;
        this.profileMap = new ConcurrentHashMap<>();
        
        // Auto-Save Task — Folia-safe, every 5 minutes (6000 ticks)
        SchedulerUtil.runGlobalTimer(this::saveAll, 6000L, 6000L);
        
        // Playtime Tracker — Increments every 60s
        SchedulerUtil.runGlobalTimer(() -> {
            Bukkit.getOnlinePlayers().forEach(p -> {
                if (plugin.getAfkManager().isAFK(p.getUniqueId())) return;
                
                PlayerProfile profile = getProfile(p.getUniqueId());
                if (profile != null) profile.addPlaytime(60);
            });
        }, 1200L, 1200L);
    }

    public CompletableFuture<PlayerProfile> loadProfile(UUID uuid, String name) {
        return CompletableFuture.supplyAsync(() -> {
            // Apply a slight delay to allow Bungee/Velocity quit saves from the previous server to commit to the database
            int delay = plugin.getConfig().getInt("storage.join-load-delay-ms", 300);
            if (delay > 0) {
                try {
                    Thread.sleep(delay);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }

            try (Connection con = plugin.getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement("SELECT kills, deaths, spear_kills, playtime_seconds, mentions_enabled, tpa_enabled, public_chat_visible, dms_enabled, death_messages_enabled, payments_enabled, night_vision_enabled, social_spy_enabled, glow_color, equipped_tag, equipped_name_color, equipped_chat_color, unlocked_chat_colors, claimed_playtime_levels, last_claimed_date, balance, shards, is_nicked, inventory_data, enderchest_data, metadata, web_role, god_time_seconds, fly_time_limit, fly_time_elapsed, fly_time_bank, auto_vanish_enabled FROM bharat_stats WHERE uuid = ?")) {
                
                ps.setString(1, uuid.toString());
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        int jailCount = 0;
                        long lastJailedAt = 0L;
                        try (PreparedStatement profilePs = con.prepareStatement("SELECT jail_count, last_jailed_at FROM bharat_profiles WHERE uuid = ?")) {
                            profilePs.setString(1, uuid.toString());
                            try (ResultSet profileRs = profilePs.executeQuery()) {
                                if (profileRs.next()) {
                                    jailCount = profileRs.getInt("jail_count");
                                    lastJailedAt = profileRs.getLong("last_jailed_at");
                                }
                            }
                        }

                        PlayerProfile profile = new PlayerProfile(uuid, name, 
                            rs.getInt("kills"), 
                            rs.getInt("deaths"), 
                            rs.getInt("spear_kills"),
                            rs.getLong("playtime_seconds"),
                            rs.getBoolean("mentions_enabled"),
                            rs.getBoolean("tpa_enabled"),
                            rs.getBoolean("public_chat_visible"),
                            rs.getBoolean("dms_enabled"),
                            rs.getBoolean("death_messages_enabled"),
                            rs.getBoolean("payments_enabled"),
                            rs.getBoolean("night_vision_enabled"),
                            rs.getBoolean("social_spy_enabled"),
                            rs.getString("glow_color"),
                            rs.getString("equipped_tag"),
                            rs.getString("equipped_name_color"),
                            rs.getString("equipped_chat_color"),
                            rs.getString("last_claimed_date"),
                            parseUnlocked(rs.getString("unlocked_chat_colors")),
                            parseClaimedPlaytimeLevels(rs.getString("claimed_playtime_levels")),
                             rs.getDouble("balance"),
                             rs.getDouble("shards"),
                             rs.getString("web_role"),
                             rs.getLong("god_time_seconds"),
                             // Migration: if fly_time_bank is 0 but old fly_time_limit had a value, migrate it
                             migratedBank(rs.getLong("fly_time_bank"), rs.getLong("fly_time_limit")),
                             rs.getLong("fly_time_elapsed"),
                             jailCount, lastJailedAt);
                        profile.setNickedManually(rs.getBoolean("is_nicked"));
                        profile.setInventoryData(rs.getString("inventory_data"));
                        profile.setEnderchestData(rs.getString("enderchest_data"));
                        try {
                            profile.setAutoVanishEnabled(rs.getBoolean("auto_vanish_enabled"));
                        } catch (SQLException ignored) {}
                        
                        String metaStr = rs.getString("metadata");
                        if (metaStr != null && !metaStr.isEmpty()) {
                            for (String part : metaStr.split("(?<!\\\\);")) {
                                String[] kv = part.split("(?<!\\\\):", 2);
                                if (kv.length == 2) {
                                    String key = kv[0].replace("\\:", ":").replace("\\;", ";");
                                    String value = kv[1].replace("\\:", ":").replace("\\;", ";");
                                    profile.setMetadata(key, value);
                                }
                            }
                        }

                        profile.setDirty(false); // Loading from DB shouldn't mark it dirty
                        profileMap.put(uuid, profile);
                        return profile;
                    }
                }
                
                // Create new profile if not found
                double startingBalance = plugin.getConfig().getDouble("economy-settings.starting-balance", 0.0);
                double startingShards = plugin.getConfig().getDouble("shards-settings.starting-balance", 0.0);
                PlayerProfile newProfile = new PlayerProfile(uuid, name, 0, 0, 0, 0, true, true, true, true, true, true, false, false, null, null, null, null, null, null, null, startingBalance, startingShards, "user", 0L, 0L, 0L, 0, 0L);
                profileMap.put(uuid, newProfile);
                saveProfileSync(newProfile); // Save initial synchronously to prevent race
                return newProfile;
                
            } catch (SQLException e) {
                plugin.getLogger().severe("Error loading profile for " + name + ": " + e.getMessage());
                PlayerProfile failedProfile = new PlayerProfile(uuid, name, 0, 0, 0, 0, true, true, true, true, true, true, false, false, null, null, null, null, null, null, null, 0.0, 0.0, "user", 0L, 0L, 0L, 0, 0L);
                failedProfile.setFailedLoad(true);
                return failedProfile;
            }
        }, plugin.getDatabaseManager().getExecutor());
    }

    public void saveProfile(PlayerProfile profile) {
        if (!profile.isDirty()) return;
        CompletableFuture.runAsync(() -> saveProfileSync(profile), plugin.getDatabaseManager().getExecutor());
    }

    public void saveProfileSync(PlayerProfile profile) {
        if (!profile.isDirty()) return;
        
        String sql = getInsertSql();

        try (Connection con = plugin.getDatabaseManager().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, profile.getUuid().toString());
            ps.setString(2, profile.getName());
            ps.setInt(3, profile.getKills());
            ps.setInt(4, profile.getDeaths());
            ps.setInt(5, profile.getSpearKills());
            ps.setLong(6, profile.getPlaytimeSeconds());
            ps.setBoolean(7, profile.isMentionsEnabled());
            ps.setBoolean(8, profile.isTpaEnabled());
            ps.setBoolean(9, profile.isPublicChatVisible());
            ps.setBoolean(10, profile.isDmsEnabled());
            ps.setBoolean(11, profile.isDeathMessagesEnabled());
            ps.setBoolean(12, profile.isPaymentsEnabled());
            ps.setBoolean(13, profile.isNightVisionEnabled());
            ps.setBoolean(14, profile.isSocialSpyEnabled());
            ps.setString(15, profile.getGlowColor());
            ps.setString(16, profile.getEquippedTag());
            ps.setString(17, profile.getEquippedNameColor());
            ps.setString(18, profile.getEquippedChatColor());
            ps.setString(19, String.join(",", profile.getUnlockedChatColors()));
            ps.setString(20, profile.getClaimedPlaytimeLevels().stream().map(String::valueOf).collect(java.util.stream.Collectors.joining(",")));
            ps.setString(21, profile.getLastClaimedDate());
            ps.setDouble(22, profile.getBalance());
            ps.setDouble(23, profile.getShards());
            ps.setBoolean(24, profile.isNickedManually());
            ps.setString(25, profile.getInventoryData() != null ? profile.getInventoryData() : "");
            ps.setString(26, profile.getEnderchestData() != null ? profile.getEnderchestData() : "");
            
            StringBuilder sb = new StringBuilder();
            profile.getMetadataMap().forEach((k, v) -> {
                String escapedK = k.replace(":", "\\:").replace(";", "\\;");
                String escapedV = v.replace(":", "\\:").replace(";", "\\;");
                sb.append(escapedK).append(":").append(escapedV).append(";");
            });
            ps.setString(27, sb.toString());
            ps.setString(28, profile.getWebRole());
            ps.setLong(29, profile.getGodTimeSeconds());
            ps.setLong(30, profile.getFlyTimeBank());
            ps.setLong(31, profile.getFlyTimeElapsed());
            ps.setBoolean(32, profile.isAutoVanishEnabled());
            ps.executeUpdate();
            profile.setDirty(false);
        } catch (SQLException e) {
            plugin.getLogger().severe("Error saving profile for " + profile.getName() + ": " + e.getMessage());
        }
    }

    public void saveAll() {
        // Run everything in ONE async task to prevent connection pool exhaustion
        CompletableFuture.runAsync(() -> {
            profileMap.values().stream()
                .filter(PlayerProfile::isDirty)
                .forEach(this::saveProfileSync);
        }, plugin.getDatabaseManager().getExecutor());
    }

    private String getInsertSql() {
        String type = plugin.getConfig().getString("storage.type", "H2").toUpperCase();
        if (type.equals("POSTGRES")) {
            return "INSERT INTO bharat_stats (uuid, player_name, kills, deaths, spear_kills, playtime_seconds, mentions_enabled, tpa_enabled, public_chat_visible, dms_enabled, death_messages_enabled, payments_enabled, night_vision_enabled, social_spy_enabled, glow_color, equipped_tag, equipped_name_color, equipped_chat_color, unlocked_chat_colors, claimed_playtime_levels, last_claimed_date, balance, shards, is_nicked, inventory_data, enderchest_data, metadata, web_role, god_time_seconds, fly_time_bank, fly_time_elapsed, auto_vanish_enabled) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) " +
                  "ON CONFLICT(uuid) DO UPDATE SET player_name = excluded.player_name, kills = excluded.kills, deaths = excluded.deaths, spear_kills = excluded.spear_kills, playtime_seconds = excluded.playtime_seconds, mentions_enabled = excluded.mentions_enabled, tpa_enabled = excluded.tpa_enabled, public_chat_visible = excluded.public_chat_visible, dms_enabled = excluded.dms_enabled, death_messages_enabled = excluded.death_messages_enabled, payments_enabled = excluded.payments_enabled, night_vision_enabled = excluded.night_vision_enabled, social_spy_enabled = excluded.social_spy_enabled, glow_color = excluded.glow_color, equipped_tag = excluded.equipped_tag, equipped_name_color = excluded.equipped_name_color, equipped_chat_color = excluded.equipped_chat_color, unlocked_chat_colors = excluded.unlocked_chat_colors, claimed_playtime_levels = excluded.claimed_playtime_levels, last_claimed_date = excluded.last_claimed_date, balance = excluded.balance, shards = excluded.shards, is_nicked = excluded.is_nicked, inventory_data = excluded.inventory_data, enderchest_data = excluded.enderchest_data, metadata = excluded.metadata, web_role = excluded.web_role, god_time_seconds = excluded.god_time_seconds, fly_time_bank = excluded.fly_time_bank, fly_time_elapsed = excluded.fly_time_elapsed, auto_vanish_enabled = excluded.auto_vanish_enabled";
        } else if (type.equals("MYSQL")) {
            return "INSERT INTO bharat_stats (uuid, player_name, kills, deaths, spear_kills, playtime_seconds, mentions_enabled, tpa_enabled, public_chat_visible, dms_enabled, death_messages_enabled, payments_enabled, night_vision_enabled, social_spy_enabled, glow_color, equipped_tag, equipped_name_color, equipped_chat_color, unlocked_chat_colors, claimed_playtime_levels, last_claimed_date, balance, shards, is_nicked, inventory_data, enderchest_data, metadata, web_role, god_time_seconds, fly_time_bank, fly_time_elapsed, auto_vanish_enabled) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) " +
                  "ON DUPLICATE KEY UPDATE player_name = VALUES(player_name), kills = VALUES(kills), deaths = VALUES(deaths), spear_kills = VALUES(spear_kills), playtime_seconds = VALUES(playtime_seconds), mentions_enabled = VALUES(mentions_enabled), tpa_enabled = VALUES(tpa_enabled), public_chat_visible = VALUES(public_chat_visible), dms_enabled = VALUES(dms_enabled), death_messages_enabled = VALUES(death_messages_enabled), payments_enabled = VALUES(payments_enabled), night_vision_enabled = VALUES(night_vision_enabled), social_spy_enabled = VALUES(social_spy_enabled), glow_color = VALUES(glow_color), equipped_tag = VALUES(equipped_tag), equipped_name_color = VALUES(equipped_name_color), equipped_chat_color = VALUES(equipped_chat_color), unlocked_chat_colors = VALUES(unlocked_chat_colors), claimed_playtime_levels = VALUES(claimed_playtime_levels), last_claimed_date = VALUES(last_claimed_date), balance = VALUES(balance), shards = VALUES(shards), is_nicked = VALUES(is_nicked), inventory_data = VALUES(inventory_data), enderchest_data = VALUES(enderchest_data), metadata = VALUES(metadata), web_role = VALUES(web_role), god_time_seconds = VALUES(god_time_seconds), fly_time_bank = VALUES(fly_time_bank), fly_time_elapsed = VALUES(fly_time_elapsed), auto_vanish_enabled = VALUES(auto_vanish_enabled)";
        } else if (type.equals("SQLITE")) {
            return "REPLACE INTO bharat_stats (uuid, player_name, kills, deaths, spear_kills, playtime_seconds, mentions_enabled, tpa_enabled, public_chat_visible, dms_enabled, death_messages_enabled, payments_enabled, night_vision_enabled, social_spy_enabled, glow_color, equipped_tag, equipped_name_color, equipped_chat_color, unlocked_chat_colors, claimed_playtime_levels, last_claimed_date, balance, shards, is_nicked, inventory_data, enderchest_data, metadata, web_role, god_time_seconds, fly_time_bank, fly_time_elapsed, auto_vanish_enabled) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        } else {
            return "MERGE INTO bharat_stats (uuid, player_name, kills, deaths, spear_kills, playtime_seconds, mentions_enabled, tpa_enabled, public_chat_visible, dms_enabled, death_messages_enabled, payments_enabled, night_vision_enabled, social_spy_enabled, glow_color, equipped_tag, equipped_name_color, equipped_chat_color, unlocked_chat_colors, claimed_playtime_levels, last_claimed_date, balance, shards, is_nicked, inventory_data, enderchest_data, metadata, web_role, god_time_seconds, fly_time_bank, fly_time_elapsed, auto_vanish_enabled) KEY(uuid) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        }
    }

    public void saveAllSync() {
        java.util.List<PlayerProfile> dirtyProfiles = profileMap.values().stream()
            .filter(PlayerProfile::isDirty)
            .collect(java.util.stream.Collectors.toList());

        if (dirtyProfiles.isEmpty()) return;
        String sql = getInsertSql();
        
        try (Connection con = plugin.getDatabaseManager().getConnection()) {
            con.setAutoCommit(false);
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                for (PlayerProfile profile : dirtyProfiles) {
                    ps.setString(1, profile.getUuid().toString());
                    ps.setString(2, profile.getName());
                    ps.setInt(3, profile.getKills());
                    ps.setInt(4, profile.getDeaths());
                    ps.setInt(5, profile.getSpearKills());
                    ps.setLong(6, profile.getPlaytimeSeconds());
                    ps.setBoolean(7, profile.isMentionsEnabled());
                    ps.setBoolean(8, profile.isTpaEnabled());
                    ps.setBoolean(9, profile.isPublicChatVisible());
                    ps.setBoolean(10, profile.isDmsEnabled());
                    ps.setBoolean(11, profile.isDeathMessagesEnabled());
                    ps.setBoolean(12, profile.isPaymentsEnabled());
                    ps.setBoolean(13, profile.isNightVisionEnabled());
                    ps.setBoolean(14, profile.isSocialSpyEnabled());
                    ps.setString(15, profile.getGlowColor());
                    ps.setString(16, profile.getEquippedTag());
                    ps.setString(17, profile.getEquippedNameColor());
                    ps.setString(18, profile.getEquippedChatColor());
                    ps.setString(19, String.join(",", profile.getUnlockedChatColors()));
                    ps.setString(20, profile.getClaimedPlaytimeLevels().stream().map(String::valueOf).collect(java.util.stream.Collectors.joining(",")));
                    ps.setString(21, profile.getLastClaimedDate());
                    ps.setDouble(22, profile.getBalance());
                    ps.setDouble(23, profile.getShards());
                    ps.setBoolean(24, profile.isNickedManually());
                    ps.setString(25, profile.getInventoryData() != null ? profile.getInventoryData() : "");
                    ps.setString(26, profile.getEnderchestData() != null ? profile.getEnderchestData() : "");
                    
                    StringBuilder sb = new StringBuilder();
                    profile.getMetadataMap().forEach((k, v) -> {
                        String escapedK = k.replace(":", "\\:").replace(";", "\\;");
                        String escapedV = v.replace(":", "\\:").replace(";", "\\;");
                        sb.append(escapedK).append(":").append(escapedV).append(";");
                    });
                    ps.setString(27, sb.toString());
                    ps.setString(28, profile.getWebRole());
                    ps.setLong(29, profile.getGodTimeSeconds());
                    ps.setLong(30, profile.getFlyTimeBank());
                    ps.setLong(31, profile.getFlyTimeElapsed());
                    ps.setBoolean(32, profile.isAutoVanishEnabled());
                    ps.addBatch();
                }
                ps.executeBatch();
                con.commit();
                
                for (PlayerProfile profile : dirtyProfiles) {
                    profile.setDirty(false);
                }
            } catch (SQLException e) {
                con.rollback();
                plugin.getLogger().severe("Error in bulk saving profiles: " + e.getMessage());
            } finally {
                con.setAutoCommit(true);
            }
        } catch (SQLException e) {
            plugin.getLogger().severe("Error obtaining connection for bulk save: " + e.getMessage());
        }
    }

    public PlayerProfile getProfile(UUID uuid) {
        return profileMap.get(uuid);
    }

    public void unloadProfile(UUID uuid) {
        PlayerProfile profile = profileMap.get(uuid);
        if (profile != null) {
            profileMap.remove(uuid, profile);
            plugin.getDatabaseManager().getExecutor().execute(() -> {
                saveProfileSync(profile);
            });
        }
    }

    private List<String> parseUnlocked(String str) {
        if (str == null || str.isEmpty()) return new ArrayList<>();
        return new ArrayList<>(java.util.Arrays.asList(str.split(",")));
    }

    private List<Integer> parseClaimedPlaytimeLevels(String str) {
        if (str == null || str.isEmpty()) return new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        for (String s : str.split(",")) {
            try {
                list.add(Integer.parseInt(s.trim()));
            } catch (NumberFormatException ignored) {}
        }
        return list;
    }
    /**
     * One-time migration helper: if fly_time_bank is still 0 but the old fly_time_limit
     * column had a positive value, use that value as the bank. Safe to call repeatedly —
     * once the profile saves, fly_time_bank will be non-zero and migration won't re-apply.
     */
    private long migratedBank(long bank, long oldLimit) {
        if (bank == 0 && oldLimit > 0) return oldLimit;
        return bank;
    }
}

