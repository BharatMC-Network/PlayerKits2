package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.SchedulerUtil;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;
import me.neznamy.tab.api.TabAPI;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.api.nametag.NameTagManager;


import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * MIRROR TEAM GLOW SYSTEM
 * Creates a unique, high-priority team for each glowing player.
 * Clones the player's original rank prefix/suffix to ensure they keep their look
 * while allowing us to control the glow color.
 */
public class GlowManager {

    private final BharatCore plugin;
    private final Scoreboard scoreboard;
    private final Map<String, NamedTextColor> colorValues = new HashMap<>();

    public GlowManager(BharatCore plugin) {
        this.plugin = plugin;
        this.scoreboard = Bukkit.getScoreboardManager().getMainScoreboard();
        
        setupColorValues();

        // Active Sync Task: Tracked for safe cleanup
        plugin.activeTasks.add(SchedulerUtil.runGlobalTimer(() -> {
            if (!plugin.isModuleEnabled("glow")) return;
            for (Player player : Bukkit.getOnlinePlayers()) {
                String color = getGlowColor(player.getUniqueId());
                if (color != null && player.isGlowing()) {
                    updateMirrorTeam(player, color);
                    if ("rainbow".equals(color)) {
                        updateTabGlow(player, color);
                    }
                } else if (color == null && player.isGlowing()) {
                    // Safety check: disable glow if not in map but still glowing
                    player.setGlowing(false);
                    removeMirrorTeam(player);
                }
            }
        }, 40, 40)); // Increased sync to 2 seconds for better performance
    }

    private void setupColorValues() {
        colorValues.put("black", NamedTextColor.BLACK);
        colorValues.put("dark_blue", NamedTextColor.DARK_BLUE);
        colorValues.put("dark_green", NamedTextColor.DARK_GREEN);
        colorValues.put("dark_aqua", NamedTextColor.DARK_AQUA);
        colorValues.put("dark_red", NamedTextColor.DARK_RED);
        colorValues.put("dark_purple", NamedTextColor.DARK_PURPLE);
        colorValues.put("gold", NamedTextColor.GOLD);
        colorValues.put("gray", NamedTextColor.GRAY);
        colorValues.put("dark_gray", NamedTextColor.DARK_GRAY);
        colorValues.put("blue", NamedTextColor.BLUE);
        colorValues.put("green", NamedTextColor.GREEN);
        colorValues.put("aqua", NamedTextColor.AQUA);
        colorValues.put("red", NamedTextColor.RED);
        colorValues.put("light_purple", NamedTextColor.LIGHT_PURPLE);
        colorValues.put("yellow", NamedTextColor.YELLOW);
        colorValues.put("white", NamedTextColor.WHITE);
    }

    public void enableGlow(Player player, String color) {
        com.sryel.bharatcore.model.PlayerProfile profile = plugin.getProfileManager().getProfile(player.getUniqueId());
        if (profile != null) {
            profile.setGlowColor(color.toLowerCase());
        }
        player.setGlowing(true);
        updateMirrorTeam(player, color.toLowerCase());
        updateTabGlow(player, color.toLowerCase());
    }

    public void disableGlow(Player player) {
        com.sryel.bharatcore.model.PlayerProfile profile = plugin.getProfileManager().getProfile(player.getUniqueId());
        if (profile != null) {
            profile.setGlowColor(null);
        }
        player.setGlowing(false);
        removeMirrorTeam(player);
        updateTabGlow(player, null);
    }

    /**
     * Creates or updates a "Mirror Team" for the player.
     */
    private void updateMirrorTeam(Player player, String colorName) {
        // Use a more unique but short team name to avoid collisions
        // ! prefix for highest priority, then first 10 chars of UUID string (no dashes)
        String uuidStub = player.getUniqueId().toString().replace("-", "").substring(0, 10);
        String teamName = "g_" + uuidStub;

        Team glowTeam = scoreboard.getTeam(teamName);
        if (glowTeam == null) {
            glowTeam = scoreboard.registerNewTeam(teamName);
        }

        // 1. Set the Glow Color
        NamedTextColor ntc;
        ChatColor legacy;
        if ("rainbow".equals(colorName)) {
            List<NamedTextColor> rainbowColors = Arrays.asList(
                NamedTextColor.RED, NamedTextColor.GOLD, NamedTextColor.YELLOW, 
                NamedTextColor.GREEN, NamedTextColor.AQUA, NamedTextColor.BLUE, 
                NamedTextColor.LIGHT_PURPLE
            );
            List<ChatColor> legacyRainbow = Arrays.asList(
                ChatColor.RED, ChatColor.GOLD, ChatColor.YELLOW, 
                ChatColor.GREEN, ChatColor.AQUA, ChatColor.BLUE, 
                ChatColor.LIGHT_PURPLE
            );
            int idx = (int) ((System.currentTimeMillis() / 2000) % rainbowColors.size());
            ntc = rainbowColors.get(idx);
            legacy = legacyRainbow.get(idx);
        } else {
            ntc = colorValues.getOrDefault(colorName, NamedTextColor.WHITE);
            ChatColor tempLegacy;
            try {
                tempLegacy = ChatColor.valueOf(colorName.toUpperCase());
            } catch (Exception ignored) {
                tempLegacy = ChatColor.WHITE;
            }
            legacy = tempLegacy;
        }

        try {
            glowTeam.color(ntc);
            glowTeam.setColor(legacy);
        } catch (Exception ignored) {}

        // 2. Handle Prefix/Suffix
        // If TAB is present, we handle prefixes there. If not, we clone from their current team.
        if (Bukkit.getPluginManager().getPlugin("TAB") == null) {
            String entry = player.getName();
            Team originalTeam = scoreboard.getEntryTeam(entry);
            
            if (originalTeam != null && !originalTeam.getName().equals(teamName)) {
                glowTeam.prefix(originalTeam.prefix());
                glowTeam.suffix(originalTeam.suffix());
            }
        }

        // 3. Ensure player is in our glow team
        if (!glowTeam.hasEntry(player.getName())) {
            glowTeam.addEntry(player.getName());
        }
        
        glowTeam.setOption(Team.Option.NAME_TAG_VISIBILITY, Team.OptionStatus.ALWAYS);
        glowTeam.setOption(Team.Option.COLLISION_RULE, Team.OptionStatus.NEVER);
    }

    private void removeMirrorTeam(Player player) {
        String uuidStub = player.getUniqueId().toString().replace("-", "").substring(0, 10);
        String teamName = "g_" + uuidStub;
        
        Team glowTeam = scoreboard.getTeam(teamName);
        if (glowTeam != null) {
            glowTeam.unregister();
        }
    }

    public void handleJoin(Player player) {
        String color = getGlowColor(player.getUniqueId());
        if (color != null) {
            enableGlow(player, color);
        }
    }

    public void handleQuit(UUID uuid) {
        Player player = Bukkit.getPlayer(uuid);
        if (player != null) removeMirrorTeam(player);
    }

    public void applyGlow(Player player, String color) { enableGlow(player, color); }
    public void stopGlow(Player player) { disableGlow(player); }
    public boolean isWorldEnabled(String worldName) {
        java.util.List<String> enabledWorlds = plugin.getConfig().getStringList("glow-settings.enabled-worlds");
        return enabledWorlds.contains("*") || enabledWorlds.contains(worldName);
    }

    public boolean isGlowing(UUID uuid) { return getGlowColor(uuid) != null; }
    public String getGlowColor(UUID uuid) { 
        com.sryel.bharatcore.model.PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
        return profile != null ? profile.getGlowColor() : null;
    }
    public void restoreGlow(Player player) {
        String color = getGlowColor(player.getUniqueId());
        if (color != null) enableGlow(player, color);
    }

    private void updateTabGlow(Player player, String colorName) {
        if (Bukkit.getPluginManager().getPlugin("TAB") == null) return;
        
        try {
            TabAPI tabAPI = TabAPI.getInstance();
            TabPlayer tabPlayer = tabAPI.getPlayer(player.getUniqueId());
            if (tabPlayer == null) return;

            NameTagManager ntm = tabAPI.getNameTagManager();
            if (ntm == null) return;

            if (colorName == null) {
                ntm.setPrefix(tabPlayer, null); // Reset to original
                return;
            }

            ChatColor color;
            if ("rainbow".equals(colorName)) {
                List<ChatColor> legacyRainbow = Arrays.asList(
                    ChatColor.RED, ChatColor.GOLD, ChatColor.YELLOW, 
                    ChatColor.GREEN, ChatColor.AQUA, ChatColor.BLUE, 
                    ChatColor.LIGHT_PURPLE
                );
                int idx = (int) ((System.currentTimeMillis() / 2000) % legacyRainbow.size());
                color = legacyRainbow.get(idx);
            } else {
                try {
                    color = ChatColor.valueOf(colorName.toUpperCase());
                } catch (Exception e) {
                    color = ChatColor.WHITE;
                }
            }
            String originalPrefix = ntm.getOriginalPrefix(tabPlayer);
            if (originalPrefix == null) originalPrefix = "";
            
            ntm.setPrefix(tabPlayer, originalPrefix + color.toString());
        } catch (Exception ignored) {}
    }
}
