package net.bharatmc.pvp.ranking;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.database.DatabaseManager;
import org.bukkit.entity.Player;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

public class RankingManager {

    private final DatabaseManager databaseManager;
    private final Cache<UUID, PlayerProfile> profileCache;

    public RankingManager(DatabaseManager databaseManager) {
        this.databaseManager = databaseManager;
        
        // Highly optimized cache, entries are removed if the player is offline
        this.profileCache = Caffeine.newBuilder()
                .expireAfterAccess(30, TimeUnit.MINUTES)
                .maximumSize(5000)
                .build();
    }

    public void loadProfile(UUID uuid) {
        if (profileCache.getIfPresent(uuid) != null) return;
        
        BharatPVP.getInstance().getServer().getAsyncScheduler().runNow(BharatPVP.getInstance(), task -> {
            PlayerProfile profile = new PlayerProfile(uuid);

            // 1. Load Global Profile
            String query = "SELECT playstyle, settings, custom_kits, armor_trims, cosmetics, unranked_matches FROM player_profiles WHERE uuid = ?";
            try (Connection conn = databaseManager.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
                ps.setString(1, uuid.toString());
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        profile.setPlaystyle(rs.getString("playstyle"));
                        profile.setUnrankedMatches(rs.getInt("unranked_matches"));
                        
                        // Load JSON fields
                        com.google.gson.Gson gson = new com.google.gson.Gson();
                        String settingsJson = rs.getString("settings");
                        if (settingsJson != null) {
                            java.util.Map<String, Boolean> settings = gson.fromJson(settingsJson, new com.google.gson.reflect.TypeToken<java.util.Map<String, Boolean>>(){}.getType());
                            profile.getSettingsMap().putAll(settings);
                        }
                        
                        String kitsJson = rs.getString("custom_kits");
                        if (kitsJson != null) {
                            java.util.Map<String, String> kits = gson.fromJson(kitsJson, new com.google.gson.reflect.TypeToken<java.util.Map<String, String>>(){}.getType());
                            profile.getCustomLayoutsMap().putAll(kits);
                        }

                        String trimsJson = rs.getString("armor_trims");
                        if (trimsJson != null) {
                            java.util.Map<String, String> trims = gson.fromJson(trimsJson, new com.google.gson.reflect.TypeToken<java.util.Map<String, String>>(){}.getType());
                            profile.getArmorTrimsMap().putAll(trims);
                        }

                        String cosmeticsJson = rs.getString("cosmetics");
                        if (cosmeticsJson != null) {
                            java.util.Map<String, String> cosmetics = gson.fromJson(cosmeticsJson, new com.google.gson.reflect.TypeToken<java.util.Map<String, String>>(){}.getType());
                            profile.getCosmeticsMap().putAll(cosmetics);
                        }
                    }
                }
            } catch (SQLException e) { e.printStackTrace(); }

            // 2. Load Stats
            String statsQuery = "SELECT mode, elo, tier, matches, wins, kills, deaths FROM player_mode_stats WHERE uuid = ?";
            try (Connection conn = databaseManager.getConnection(); PreparedStatement ps = conn.prepareStatement(statsQuery)) {
                ps.setString(1, uuid.toString());
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        PlayerProfile.ModeStats ms = profile.getStats(rs.getString("mode"));
                        ms.elo = rs.getInt("elo");
                        ms.tier = rs.getInt("tier");
                        ms.matches = rs.getInt("matches");
                        ms.wins = rs.getInt("wins");
                        ms.kills = rs.getInt("kills");
                        ms.deaths = rs.getInt("deaths");
                    }
                }
            } catch (SQLException e) { e.printStackTrace(); }

            profileCache.put(uuid, profile);
        });
    }

    public void checkPlacement(Player player) {
        checkPlacement(player, 0);
    }

    private void checkPlacement(Player player, int retry) {
        if (!player.isOnline()) return;

        PlayerProfile profile = getProfile(player.getUniqueId());
        
        // If profile is still null, the database query hasn't finished.
        // We retry up to 5 times (approx 1 second) to allow data to arrive.
        if (profile == null) {
            if (retry < 5) {
                BharatPVP.getInstance().getServer().getGlobalRegionScheduler().runDelayed(BharatPVP.getInstance(), task -> {
                    checkPlacement(player, retry + 1);
                }, 4); // 200ms delay
            } else {
                // If it's still null after 1 sec, something is wrong or the player is new.
                // We create a fresh profile to let them proceed.
                PlayerProfile empty = new PlayerProfile(player.getUniqueId());
                profileCache.put(player.getUniqueId(), empty);
                checkPlacement(player, 0);
            }
            return;
        }

        // Playstyle logic removed. Placements are now handled per-mode on queue.
    }

    public void saveProfile(UUID uuid) {
        PlayerProfile profile = profileCache.getIfPresent(uuid);
        if (profile == null) return;

        BharatPVP.getInstance().getServer().getAsyncScheduler().runNow(BharatPVP.getInstance(), task -> {
            saveProfileSync(profile);
            profileCache.invalidate(uuid);
        });
    }

    private void saveProfileSync(PlayerProfile profile) {
        // 1. Save Global Profile
        String upsertProfile = "INSERT INTO player_profiles (uuid, playstyle, settings, custom_kits, armor_trims, cosmetics, username, unranked_matches) VALUES (?, ?, ?::jsonb, ?::jsonb, ?::jsonb, ?::jsonb, ?, ?) " +
                "ON CONFLICT (uuid) DO UPDATE SET playstyle = EXCLUDED.playstyle, settings = EXCLUDED.settings, " +
                "custom_kits = EXCLUDED.custom_kits, armor_trims = EXCLUDED.armor_trims, cosmetics = EXCLUDED.cosmetics, username = EXCLUDED.username, unranked_matches = EXCLUDED.unranked_matches;";

        // 2. Save Stats (Batched)
        String upsertStats = "INSERT INTO player_mode_stats (uuid, mode, elo, tier, matches, wins, kills, deaths) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?) " +
                "ON CONFLICT (uuid, mode) DO UPDATE SET " +
                "elo = EXCLUDED.elo, tier = EXCLUDED.tier, matches = EXCLUDED.matches, wins = EXCLUDED.wins, kills = EXCLUDED.kills, deaths = EXCLUDED.deaths;";

        try (Connection conn = databaseManager.getConnection()) {
            try (PreparedStatement ps = conn.prepareStatement(upsertProfile)) {
                com.google.gson.Gson gson = new com.google.gson.Gson();
                ps.setString(1, profile.getUuid().toString());
                ps.setString(2, profile.getPlaystyle());
                ps.setString(3, gson.toJson(profile.getSettingsMap()));
                ps.setString(4, gson.toJson(profile.getCustomLayoutsMap()));
                ps.setString(5, gson.toJson(profile.getArmorTrimsMap()));
                ps.setString(6, gson.toJson(profile.getCosmeticsMap()));
                
                String username = "Unknown";
                org.bukkit.OfflinePlayer op = org.bukkit.Bukkit.getOfflinePlayer(profile.getUuid());
                if (op != null && op.getName() != null) username = op.getName();
                ps.setString(7, username);
                ps.setInt(8, profile.getUnrankedMatches());
                
                ps.executeUpdate();
            }

            try (PreparedStatement ps = conn.prepareStatement(upsertStats)) {
                for (java.util.Map.Entry<String, PlayerProfile.ModeStats> entry : profile.getModeStatsMap().entrySet()) {
                    ps.setString(1, profile.getUuid().toString());
                    ps.setString(2, entry.getKey());
                    ps.setInt(3, entry.getValue().elo);
                    ps.setInt(4, entry.getValue().tier);
                    ps.setInt(5, entry.getValue().matches);
                    ps.setInt(6, entry.getValue().wins);
                    ps.setInt(7, entry.getValue().kills);
                    ps.setInt(8, entry.getValue().deaths);
                    ps.addBatch();
                }
                ps.executeBatch();
            }
            
            // Sync with other servers
            BharatPVP.getInstance().getRedisManager().publishProfileSync(profile.getUuid());
        } catch (SQLException e) { e.printStackTrace(); }
    }

    private java.util.List<PlayerProfile> cachedLeaders = null;
    private long lastLeaderUpdate = 0;

    /**
     * Fetches top players asynchronously to prevent main-thread blocking.
     */
    public java.util.concurrent.CompletableFuture<java.util.List<net.bharatmc.pvp.ui.LeaderboardManager.LeaderboardEntry>> getTopPlayersAsync(int limit) {
        java.util.concurrent.CompletableFuture<java.util.List<net.bharatmc.pvp.ui.LeaderboardManager.LeaderboardEntry>> future = new java.util.concurrent.CompletableFuture<>();
        BharatPVP.getInstance().getServer().getAsyncScheduler().runNow(BharatPVP.getInstance(), task -> {
            try {
                future.complete(BharatPVP.getInstance().getDatabaseManager().getTopPlayers(limit));
            } catch (Exception e) {
                future.completeExceptionally(e);
            }
        });
        return future;
    }

    /**
     * @deprecated Use getTopPlayersAsync to avoid blocking the main thread.
     */
    @Deprecated
    public java.util.List<PlayerProfile> getTopPlayers(int limit) {
        if (cachedLeaders != null && System.currentTimeMillis() - lastLeaderUpdate < 300000) { // 5 min cache
            return cachedLeaders;
        }

        java.util.List<PlayerProfile> leaders = new java.util.ArrayList<>();
        String sql = "SELECT p.uuid, p.playstyle, s.elo, s.tier " +
                     "FROM player_profiles p " +
                     "JOIN player_mode_stats s ON p.uuid = s.uuid " +
                     "WHERE s.mode = 'global' " +
                     "ORDER BY s.elo DESC LIMIT ?";

        try (Connection conn = databaseManager.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, limit);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    PlayerProfile profile = new PlayerProfile(UUID.fromString(rs.getString("uuid")));
                    profile.setPlaystyle(rs.getString("playstyle"));
                    
                    PlayerProfile.ModeStats stats = new PlayerProfile.ModeStats();
                    stats.elo = rs.getInt("elo");
                    stats.tier = rs.getInt("tier");
                    profile.setStats("global", stats);
                    
                    leaders.add(profile);
                }
            }
            this.cachedLeaders = leaders;
            this.lastLeaderUpdate = System.currentTimeMillis();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return leaders;
    }

    public PlayerProfile getProfile(UUID uuid) {
        return profileCache.getIfPresent(uuid);
    }

    /** Remove a profile from the cache so it reloads fresh on next access. */
    public void evictProfile(UUID uuid) {
        profileCache.invalidate(uuid);
    }

    public void playSound(Player player, org.bukkit.Sound sound, float pitch) {
        PlayerProfile profile = getProfile(player.getUniqueId());
        if (profile != null && profile.getSetting("SOUNDS")) {
            player.playSound(player.getLocation(), sound, 1.0f, pitch);
        }
    }
}

