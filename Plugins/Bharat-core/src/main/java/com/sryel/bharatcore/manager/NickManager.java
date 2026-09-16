package com.sryel.bharatcore.manager;

import com.destroystokyo.paper.profile.PlayerProfile;
import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.SchedulerUtil;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;

public class NickManager {

    private final BharatCore plugin;
    private final Map<UUID, String> activeNicks = new ConcurrentHashMap<>();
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

    public boolean isNicked(UUID uuid) {
        return activeNicks.containsKey(uuid);
    }

    public String getNick(UUID uuid) {
        return activeNicks.get(uuid);
    }

    public void applyNickOnJoin(Player player) {
        // Cache original profile BEFORE applying any nick
        originalProfiles.put(player.getUniqueId(), player.getPlayerProfile());

        com.sryel.bharatcore.model.PlayerProfile bProfile = plugin.getProfileManager().getProfile(player.getUniqueId());
        if (bProfile != null && bProfile.isNickedManually()) {
            nick(player, false);
        }
    }

    public void nick(Player player, boolean notify) {
        String randomNick = randomNames.get(ThreadLocalRandom.current().nextInt(randomNames.size())) + ThreadLocalRandom.current().nextInt(10, 99);
        setNick(player, randomNick, notify);
    }

    public void unnick(Player player) {
        if (!isNicked(player.getUniqueId())) return;

        com.sryel.bharatcore.model.PlayerProfile bProfile = plugin.getProfileManager().getProfile(player.getUniqueId());
        if (bProfile != null) bProfile.setNickedManually(false);

        // 1. Clear Rank Strip Team
        org.bukkit.scoreboard.Scoreboard board = Bukkit.getScoreboardManager().getMainScoreboard();
        String teamName = "!!nick_" + player.getName().toLowerCase();
        org.bukkit.scoreboard.Team nickTeam = board.getTeam(teamName);
        if (nickTeam != null) {
            nickTeam.unregister(); // Delete ghost team so real rank can return
        }

        // 2. Clear old nick from scoreboard teams BEFORE removing from activeNicks
        // This ensures GlowManager can still find the current nicked name to remove it from teams.
        if (plugin.getGlowManager() != null) {
            plugin.getGlowManager().stopGlow(player);
        }

        // 2. Remove from active nicks
        activeNicks.remove(player.getUniqueId());

        // 3. Reset metadata
        player.customName(null);
        player.setCustomNameVisible(false);
        player.displayName(null);
        player.playerListName(null);
        
        // 4. Restore original profile
        PlayerProfile original = originalProfiles.get(player.getUniqueId());
        if (original == null) {
            // Fallback: Use real name from database to avoid restoring the nicked name
            String realName = (bProfile != null) ? bProfile.getName() : player.getName();
            original = Bukkit.createProfile(player.getUniqueId(), realName);
            // In fallback case, we might need to complete it, but hopefully it's cached on join.
        }
        player.setPlayerProfile(original);
        
        // 5. Tell TAB plugin to restore their real group
        com.sryel.bharatcore.hooks.TabHook.clearTemporaryGroup(player.getUniqueId());

        CC.send(player, "<dark_gray>» <gray>Your nick has been <error>removed<gray>.");
        refreshPlayer(player);
    }

    public void setNick(Player player, String nickName, boolean notify) {
        com.sryel.bharatcore.model.PlayerProfile bProfile = plugin.getProfileManager().getProfile(player.getUniqueId());
        if (bProfile != null) bProfile.setNickedManually(true);

        activeNicks.put(player.getUniqueId(), nickName);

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
                    if (orig != null) {
                        current.setProperties(orig.getProperties());
                    }
                } else {
                    try {
                        PlayerProfile lookupProfile = Bukkit.createProfile(nickName);
                        lookupProfile.complete();
                        if (!lookupProfile.getProperties().isEmpty()) {
                            completedProfileCache.put(nickName.toLowerCase(), lookupProfile);
                            current.setProperties(lookupProfile.getProperties());
                        } else {
                            PlayerProfile orig = originalProfiles.get(player.getUniqueId());
                            if (orig != null) {
                                current.setProperties(orig.getProperties());
                            }
                        }
                    } catch (Exception e) {
                        plugin.getLogger().warning("Failed to complete custom profile for nick: " + nickName + " (" + e.getMessage() + "). Falling back to original skin.");
                        PlayerProfile orig = originalProfiles.get(player.getUniqueId());
                        if (orig != null) {
                            current.setProperties(orig.getProperties());
                        }
                    }
                }
            }

            SchedulerUtil.runEntityTask(player, () -> {
                player.setPlayerProfile(current);

                // Set names for local/chat
                player.setDisplayName(nickName); // Legacy support
                player.customName(CC.parseMixed(nickName));
                player.setCustomNameVisible(true);
                
                // TAB List
                player.playerListName(CC.parseMixed("<gray>" + nickName));

                // --- RANK STRIPPING ---
                // We move the player to a "Ghost Team" with NO prefix/suffix.
                // Since a player can only be in one team, this kicks them out of MVP+/Staff teams.
                org.bukkit.scoreboard.Scoreboard board = Bukkit.getScoreboardManager().getMainScoreboard();
                String teamName = "!!nick_" + player.getName().toLowerCase(); // Unique per player
                org.bukkit.scoreboard.Team nickTeam = board.getTeam(teamName);
                if (nickTeam == null) {
                    nickTeam = board.registerNewTeam(teamName);
                }
                nickTeam.setPrefix("");
                nickTeam.setSuffix("");
                nickTeam.setColor(org.bukkit.ChatColor.GRAY);
                nickTeam.addEntry(nickName);
                nickTeam.addEntry(player.getName());

                if (notify) {
                    CC.send(player, "<dark_gray>» <gray>You are now nicked as <success>" + nickName + "<gray>.");
                }

                // --- TAB PLUGIN INTEGRATION ---
                // Force TAB plugin to move them to the "default" group so they lose prefix/tags
                com.sryel.bharatcore.hooks.TabHook.setTemporaryGroup(player.getUniqueId(), "default");
                
                // Fully refreshed to update nametags for others
                refreshPlayer(player);
            });
        });
    }

    public void handleLogout(Player player) {
        UUID uuid = player.getUniqueId();
        activeNicks.remove(uuid);
        originalProfiles.remove(uuid);

        // Unregister the ghost scoreboard team to prevent team list memory leak / packet bloat
        org.bukkit.scoreboard.Scoreboard board = Bukkit.getScoreboardManager().getMainScoreboard();
        String teamName = "!!nick_" + player.getName().toLowerCase();
        org.bukkit.scoreboard.Team nickTeam = board.getTeam(teamName);
        if (nickTeam != null) {
            nickTeam.unregister();
        }
    }

    private void refreshPlayer(Player player) {
        // First, hide from everyone
        for (Player other : Bukkit.getOnlinePlayers()) {
            if (other.equals(player)) continue;
            other.hidePlayer(plugin, player);
        }

        // Wait a tiny bit then show to everyone to ensure metadata update
        com.sryel.bharatcore.utils.SchedulerUtil.runEntityDelayed(player, () -> {
            if (!player.isOnline()) return;
            for (Player other : Bukkit.getOnlinePlayers()) {
                if (other.equals(player)) continue;
                other.showPlayer(plugin, player);
            }
            // Re-assert Tab name after refresh just in case
            String nick = activeNicks.get(player.getUniqueId());
            if (nick != null) {
                player.playerListName(CC.parseMixed("<gray>" + nick));
            }

            // Sync GLOW (nametags/teams) with the new name/id
            if (plugin.getGlowManager() != null && plugin.getGlowManager().isGlowing(player.getUniqueId())) {
                plugin.getGlowManager().restoreGlow(player);
            }
        }, 2L);
    }
}
