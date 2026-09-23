package com.sryel.bharatcore.manager;

import com.destroystokyo.paper.profile.PlayerProfile;
import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.model.PlayerResolution;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.SchedulerUtil;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Manages player nicknames with:
 * - Persistent storage in metadata("nickname") via PlayerProfile
 * - In-memory activeNicks (UUID -> nick) for fast online lookups
 * - In-memory nickToUuid (lowercase nick -> UUID) for O(1) collision checks
 * - Async resolvePlayer() supporting UUID, online real name, online nick,
 *   persisted nick (SQL), and offline real username
 */
public class NickManager {

    private final BharatCore plugin;

    /** UUID of nicked player -> current active nickname (online session only). */
    private final Map<UUID, String> activeNicks = new ConcurrentHashMap<>();

    /**
     * Lowercase nickname -> UUID of the player who holds it.
     * Populated on setNick / restored on applyNickOnJoin.
     * Cleared on unnick / logout.
     * Used as a fast cache; SQL is the authoritative persistent source.
     */
    private final Map<String, UUID> nickToUuid = new ConcurrentHashMap<>();

    private final Map<UUID, PlayerProfile> originalProfiles = new ConcurrentHashMap<>();
    private final List<String> randomNames = Arrays.asList(
            "SilentKnight", "ShadowWalker", "SwiftArcher", "IronGuard", "FrostBite",
            "StormCaster", "NightHawk", "FlameForge", "MysticSeeker", "CursedBlade",
            "LunarReaper", "VoidStrider", "SolarFlare", "EarthQuake", "SkyRider",
            "DarkAura", "LightBringer", "GhostRunner", "SoulEater", "VenomFang",
            "TitanSlayer", "DragonBorn", "WolfSpirit", "EagleEye", "BearPaw",
            "WildCat", "FireFox", "IceWolf", "StoneGolem", "MetalMan",
            "GreenLeaf", "OceanWave", "ThunderBolt", "WindRunner", "SandStorm",
            "StarGazer", "MirrorEdge", "EchoVibe", "NeonGlow", "CyberPunk"
    );
    private final Map<String, PlayerProfile> completedProfileCache = new ConcurrentHashMap<>();

    public NickManager(BharatCore plugin) {
        this.plugin = plugin;
    }

    // -------------------------------------------------------------------------
    // Query helpers
    // -------------------------------------------------------------------------

    public boolean isNicked(UUID uuid) {
        return activeNicks.containsKey(uuid);
    }

    /** Returns the active in-session nickname, or null. */
    public String getNick(UUID uuid) {
        return activeNicks.get(uuid);
    }

    // -------------------------------------------------------------------------
    // Lifecycle
    // -------------------------------------------------------------------------

    /**
     * Called on join (after a short delay to allow the profile to load).
     * Restores the persisted nickname from metadata if present; otherwise
     * generates a new random one if the player is still flagged isNickedManually.
     */
    public void applyNickOnJoin(Player player) {
        // Cache original profile BEFORE applying any nick
        originalProfiles.put(player.getUniqueId(), player.getPlayerProfile());

        com.sryel.bharatcore.model.PlayerProfile bProfile =
                plugin.getProfileManager().getProfile(player.getUniqueId());
        if (bProfile == null || !bProfile.isNickedManually()) return;

        String persistedNick = bProfile.getNickname(); // reads metadata("nickname")
        if (persistedNick != null && !persistedNick.isBlank()) {
            setNick(player, persistedNick, false);
        } else {
            // Fallback: generate a new random nick (old behaviour)
            nick(player, false);
        }
    }

    public void nick(Player player, boolean notify) {
        String randomNick = randomNames.get(ThreadLocalRandom.current().nextInt(randomNames.size()))
                + ThreadLocalRandom.current().nextInt(10, 99);
        setNick(player, randomNick, notify);
    }

    public void unnick(Player player) {
        if (!isNicked(player.getUniqueId())) return;

        // 1. Clear persistent metadata so the nick is not restored on next join
        com.sryel.bharatcore.model.PlayerProfile bProfile =
                plugin.getProfileManager().getProfile(player.getUniqueId());
        if (bProfile != null) {
            bProfile.setNickedManually(false);
            bProfile.setMetadata("nickname", null); // remove from metadata map
        }

        // 2. Remove from nickToUuid index (look up old nick before removing from activeNicks)
        String oldNick = activeNicks.get(player.getUniqueId());
        if (oldNick != null) nickToUuid.remove(oldNick.toLowerCase());

        // 3. Clear Rank Strip Team
        org.bukkit.scoreboard.Scoreboard board = Bukkit.getScoreboardManager().getMainScoreboard();
        String teamName = "!!nick_" + player.getName().toLowerCase();
        org.bukkit.scoreboard.Team nickTeam = board.getTeam(teamName);
        if (nickTeam != null) {
            nickTeam.unregister(); // Delete ghost team so real rank can return
        }

        // 4. Stop any active glow under the nick name
        if (plugin.getGlowManager() != null) {
            plugin.getGlowManager().stopGlow(player);
        }

        // 5. Remove from active nicks
        activeNicks.remove(player.getUniqueId());

        // 6. Reset metadata
        player.customName(null);
        player.setCustomNameVisible(false);
        player.displayName(null);
        player.playerListName(null); // Let TAB regain control

        // 7. Restore original profile
        PlayerProfile original = originalProfiles.get(player.getUniqueId());
        if (original == null) {
            // Fallback: use real name from database
            String realName = (bProfile != null) ? bProfile.getName() : player.getName();
            original = Bukkit.createProfile(player.getUniqueId(), realName);
        }
        player.setPlayerProfile(original);

        // 8. Tell TAB plugin to restore their real group
        com.sryel.bharatcore.hooks.TabHook.clearTemporaryGroup(player.getUniqueId());

        CC.send(player, "<dark_gray>» <gray>Your nick has been <error>removed<gray>.");
        refreshPlayer(player);
    }

    /**
     * Applies a nickname to the player and persists it.
     * Does NOT call the collision check — callers (NickCommand) must do so first.
     */
    public void setNick(Player player, String nickName, boolean notify) {
        com.sryel.bharatcore.model.PlayerProfile bProfile =
                plugin.getProfileManager().getProfile(player.getUniqueId());
        if (bProfile != null) {
            bProfile.setNickedManually(true);
            // Persist nickname so it survives restarts and server switches
            bProfile.setMetadata("nickname", nickName);
        }

        // Remove any previous nick from the index before overwriting
        String prevNick = activeNicks.get(player.getUniqueId());
        if (prevNick != null) nickToUuid.remove(prevNick.toLowerCase());

        activeNicks.put(player.getUniqueId(), nickName);
        nickToUuid.put(nickName.toLowerCase(), player.getUniqueId());

        CompletableFuture.runAsync(() -> {
            PlayerProfile current = Bukkit.createProfile(player.getUniqueId(), nickName);

            PlayerProfile cachedProfile = completedProfileCache.get(nickName.toLowerCase());
            if (cachedProfile != null) {
                current.setProperties(cachedProfile.getProperties());
            } else {
                boolean isRandom = false;
                for (String name : randomNames) {
                    if (nickName.startsWith(name)) {
                        isRandom = true;
                        break;
                    }
                }

                if (isRandom) {
                    PlayerProfile orig = originalProfiles.get(player.getUniqueId());
                    if (orig != null) current.setProperties(orig.getProperties());
                } else {
                    try {
                        PlayerProfile lookupProfile = Bukkit.createProfile(nickName);
                        lookupProfile.complete();
                        if (!lookupProfile.getProperties().isEmpty()) {
                            completedProfileCache.put(nickName.toLowerCase(), lookupProfile);
                            current.setProperties(lookupProfile.getProperties());
                        } else {
                            PlayerProfile orig = originalProfiles.get(player.getUniqueId());
                            if (orig != null) current.setProperties(orig.getProperties());
                        }
                    } catch (Exception e) {
                        plugin.getLogger().warning("Failed to complete custom profile for nick: "
                                + nickName + " (" + e.getMessage() + "). Falling back to original skin.");
                        PlayerProfile orig = originalProfiles.get(player.getUniqueId());
                        if (orig != null) current.setProperties(orig.getProperties());
                    }
                }
            }

            SchedulerUtil.runEntityTask(player, () -> {
                player.setPlayerProfile(current);

                // Set names for local / chat display
                player.setDisplayName(nickName); // Legacy support
                player.customName(CC.parseMixed(nickName));
                player.setCustomNameVisible(true);

                // NOTE: We do NOT call player.playerListName() here.
                // The TAB plugin controls the tablist via its own placeholder system.
                // Configure TAB to use %rel_bharatcore_display_name% for per-viewer rendering.

                // --- RANK STRIPPING ---
                // Move the player to a "Ghost Team" with NO prefix/suffix.
                org.bukkit.scoreboard.Scoreboard board = Bukkit.getScoreboardManager().getMainScoreboard();
                String teamName = "!!nick_" + player.getName().toLowerCase();
                org.bukkit.scoreboard.Team nickTeam = board.getTeam(teamName);
                if (nickTeam == null) nickTeam = board.registerNewTeam(teamName);
                nickTeam.setPrefix("");
                nickTeam.setSuffix("");
                nickTeam.setColor(org.bukkit.ChatColor.GRAY);
                nickTeam.addEntry(nickName);
                nickTeam.addEntry(player.getName());

                if (notify) {
                    CC.send(player, "<dark_gray>» <gray>You are now nicked as <success>" + nickName + "<gray>.");
                }

                // --- TAB PLUGIN INTEGRATION ---
                com.sryel.bharatcore.hooks.TabHook.setTemporaryGroup(player.getUniqueId(), "default");

                // Fully refresh to update nametags for others
                refreshPlayer(player);
            });
        });
    }

    public void handleLogout(Player player) {
        UUID uuid = player.getUniqueId();

        // Remove from nickToUuid index on logout
        String nick = activeNicks.get(uuid);
        if (nick != null) nickToUuid.remove(nick.toLowerCase());

        activeNicks.remove(uuid);
        originalProfiles.remove(uuid);

        // Unregister the ghost scoreboard team to prevent memory leak
        org.bukkit.scoreboard.Scoreboard board = Bukkit.getScoreboardManager().getMainScoreboard();
        String teamName = "!!nick_" + player.getName().toLowerCase();
        org.bukkit.scoreboard.Team nickTeam = board.getTeam(teamName);
        if (nickTeam != null) nickTeam.unregister();
    }

    // -------------------------------------------------------------------------
    // Collision check
    // -------------------------------------------------------------------------

    /**
     * Returns true if the given nickname is already taken by another player.
     * Checks (1) online real names, (2) the nickToUuid index, and (3) SQL persisted nicknames.
     *
     * @param nick        The plain-text nickname to test (case-insensitive).
     * @param excludeUuid The UUID to exclude from the collision check (i.e., the player renicking).
     */
    public CompletableFuture<Boolean> isNickColliding(String nick, UUID excludeUuid) {
        // 1. Check online real names (synchronous-safe from async)
        for (Player online : Bukkit.getOnlinePlayers()) {
            if (online.getUniqueId().equals(excludeUuid)) continue;
            if (online.getName().equalsIgnoreCase(nick)) return CompletableFuture.completedFuture(true);
        }

        // 2. Check in-memory nick index (online nicked players)
        UUID holder = nickToUuid.get(nick.toLowerCase());
        if (holder != null && !holder.equals(excludeUuid)) return CompletableFuture.completedFuture(true);

        // 3. SQL: check persisted nickname in metadata column
        return CompletableFuture.supplyAsync(() -> {
            // Build safe LIKE pattern — escape SQL wildcards in the nick
            String safeLike = "%nickname:" + escapeSqlLike(nick) + ";%";
            String sql = "SELECT uuid FROM bharat_stats WHERE metadata LIKE ? LIMIT 1";
            try (Connection con = plugin.getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, safeLike);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        String foundUuid = rs.getString("uuid");
                        // Exclude self
                        if (excludeUuid != null && excludeUuid.toString().equals(foundUuid)) return false;
                        return true;
                    }
                }
            } catch (Exception e) {
                plugin.getLogger().warning("[NickManager] Collision SQL check failed: " + e.getMessage());
            }
            return false;
        }, plugin.getDatabaseManager().getExecutor());
    }

    // -------------------------------------------------------------------------
    // Central resolver
    // -------------------------------------------------------------------------

    /**
     * Resolves an input string to a {@link PlayerResolution} using the following priority:
     * <ol>
     *   <li>UUID string</li>
     *   <li>Exact online real username (case-insensitive)</li>
     *   <li>Exact online nickname</li>
     *   <li>Persisted nickname in SQL metadata</li>
     *   <li>Exact offline real username in SQL</li>
     *   <li>NOT_FOUND</li>
     * </ol>
     */
    public CompletableFuture<PlayerResolution> resolvePlayer(String input) {
        if (input == null || input.isBlank()) {
            return CompletableFuture.completedFuture(PlayerResolution.notFound());
        }

        // 1. UUID parse
        try {
            UUID parsedUuid = UUID.fromString(input);
            Player online = Bukkit.getPlayer(parsedUuid);
            if (online != null) {
                String nick = activeNicks.get(parsedUuid);
                return CompletableFuture.completedFuture(
                        PlayerResolution.online(parsedUuid, online.getName(), nick, online,
                                Bukkit.getOfflinePlayer(parsedUuid)));
            }
            // Offline UUID — confirm it exists in DB
            return resolveByUuidFromDb(parsedUuid);
        } catch (IllegalArgumentException ignored) { /* not a UUID */ }

        // 2. Exact online real username
        Player byReal = Bukkit.getPlayerExact(input);
        if (byReal != null) {
            String nick = activeNicks.get(byReal.getUniqueId());
            return CompletableFuture.completedFuture(
                    PlayerResolution.online(byReal.getUniqueId(), byReal.getName(), nick, byReal,
                            Bukkit.getOfflinePlayer(byReal.getUniqueId())));
        }

        // 3. Exact online nickname (via nickToUuid index)
        UUID nickedUuid = nickToUuid.get(input.toLowerCase());
        if (nickedUuid != null) {
            Player nickedPlayer = Bukkit.getPlayer(nickedUuid);
            if (nickedPlayer != null) {
                return CompletableFuture.completedFuture(
                        PlayerResolution.online(nickedUuid, nickedPlayer.getName(),
                                activeNicks.get(nickedUuid), nickedPlayer,
                                Bukkit.getOfflinePlayer(nickedUuid)));
            }
            // Player had a nick entry but is now offline — fall through to SQL
        }

        // 4 + 5: SQL lookups (async)
        return CompletableFuture.supplyAsync(() -> {
            // 4. Persisted nickname
            String safeLike = "%nickname:" + escapeSqlLike(input) + ";%";
            try (Connection con = plugin.getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement(
                         "SELECT uuid, player_name FROM bharat_stats WHERE metadata LIKE ? LIMIT 1")) {
                ps.setString(1, safeLike);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        UUID uuid = UUID.fromString(rs.getString("uuid"));
                        String realName = rs.getString("player_name");
                        Player online = Bukkit.getPlayer(uuid);
                        if (online != null) {
                            return PlayerResolution.online(uuid, realName, input, online,
                                    Bukkit.getOfflinePlayer(uuid));
                        }
                        return PlayerResolution.offline(uuid, realName, input,
                                Bukkit.getOfflinePlayer(uuid));
                    }
                }
            } catch (Exception e) {
                plugin.getLogger().warning("[NickManager] Nick SQL lookup failed: " + e.getMessage());
            }

            // 5. Exact offline real username
            try (Connection con = plugin.getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement(
                         "SELECT uuid, player_name FROM bharat_stats WHERE LOWER(player_name) = LOWER(?) LIMIT 1")) {
                ps.setString(1, input);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        UUID uuid = UUID.fromString(rs.getString("uuid"));
                        String realName = rs.getString("player_name");
                        Player online = Bukkit.getPlayer(uuid);
                        String persistedNick = null;
                        // Check if they have a persisted nick even while offline
                        com.sryel.bharatcore.model.PlayerProfile cachedProfile =
                                plugin.getProfileManager().getProfile(uuid);
                        if (cachedProfile != null) persistedNick = cachedProfile.getNickname();
                        if (online != null) {
                            return PlayerResolution.online(uuid, realName, persistedNick, online,
                                    Bukkit.getOfflinePlayer(uuid));
                        }
                        return PlayerResolution.offline(uuid, realName, persistedNick,
                                Bukkit.getOfflinePlayer(uuid));
                    }
                }
            } catch (Exception e) {
                plugin.getLogger().warning("[NickManager] Real-name SQL lookup failed: " + e.getMessage());
            }

            return PlayerResolution.notFound();
        }, plugin.getDatabaseManager().getExecutor());
    }

    // -------------------------------------------------------------------------
    // Internal helpers
    // -------------------------------------------------------------------------

    private CompletableFuture<PlayerResolution> resolveByUuidFromDb(UUID uuid) {
        return CompletableFuture.supplyAsync(() -> {
            try (Connection con = plugin.getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement(
                         "SELECT player_name, metadata FROM bharat_stats WHERE uuid = ?")) {
                ps.setString(1, uuid.toString());
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        String realName = rs.getString("player_name");
                        String metaStr = rs.getString("metadata");
                        String persistedNick = extractNickFromMeta(metaStr);
                        return PlayerResolution.offline(uuid, realName, persistedNick,
                                Bukkit.getOfflinePlayer(uuid));
                    }
                }
            } catch (Exception e) {
                plugin.getLogger().warning("[NickManager] UUID SQL lookup failed: " + e.getMessage());
            }
            return PlayerResolution.notFound();
        }, plugin.getDatabaseManager().getExecutor());
    }

    /**
     * Minimal parser to extract the nickname value from a raw metadata string
     * (used only for offline UUID resolution, where no in-memory profile exists).
     */
    private String extractNickFromMeta(String metaStr) {
        if (metaStr == null || metaStr.isEmpty()) return null;
        for (String part : metaStr.split("(?<!\\\\);")) {
            String[] kv = part.split("(?<!\\\\):", 2);
            if (kv.length == 2) {
                String key = kv[0].replace("\\:", ":").replace("\\;", ";");
                if ("nickname".equals(key)) {
                    return kv[1].replace("\\:", ":").replace("\\;", ";");
                }
            }
        }
        return null;
    }

    /** Escapes SQL LIKE wildcards ('%' and '_') in a literal string. */
    private String escapeSqlLike(String s) {
        return s.replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_");
    }

    private void refreshPlayer(Player player) {
        // First, hide from everyone
        for (Player other : Bukkit.getOnlinePlayers()) {
            if (other.equals(player)) continue;
            other.hidePlayer(plugin, player);
        }

        // Wait a tiny bit then show to everyone to ensure metadata update
        SchedulerUtil.runEntityDelayed(player, () -> {
            if (!player.isOnline()) return;
            for (Player other : Bukkit.getOnlinePlayers()) {
                if (other.equals(player)) continue;
                other.showPlayer(plugin, player);
            }
            // NOTE: Do not re-assert playerListName here — TAB controls it.

            // Sync GLOW (nametags/teams) with the new name/id
            if (plugin.getGlowManager() != null && plugin.getGlowManager().isGlowing(player.getUniqueId())) {
                plugin.getGlowManager().restoreGlow(player);
            }
        }, 2L);
    }
}
