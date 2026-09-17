package net.bharatmc.sync.util;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class PlayerUtil {

    /**
     * Find player with Bedrock name variations (dot prefix, case insensitive)
     * This ensures Geyser/Floodgate players are correctly matched even if their 
     * prefix is missing from the queried name.
     */
    public static Player getPlayerWithVariations(String playerName) {
        if (playerName == null || playerName.trim().isEmpty()) {
            return null;
        }

        String clean = playerName.trim();

        // 1. First try exact match (fastest)
        Player player = Bukkit.getPlayerExact(clean);
        if (player != null) {
            return player;
        }

        // 2. Direct exact match with alternative dot prefix
        String altName = clean.startsWith(".") ? clean.substring(1) : "." + clean;
        player = Bukkit.getPlayerExact(altName);
        if (player != null) {
            return player;
        }
        
        // 3. Bukkit getPlayer (prefix/case-insensitive match)
        player = Bukkit.getPlayer(clean);
        if (player != null) {
            return player;
        }

        player = Bukkit.getPlayer(altName);
        if (player != null) {
            return player;
        }

        // 4. Try case-insensitive and Bedrock variations across all online players
        String bareName = clean.startsWith(".") ? clean.substring(1) : clean;
        for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            String name = onlinePlayer.getName();
            String onlineBare = name.startsWith(".") ? name.substring(1) : name;
            if (name.equalsIgnoreCase(clean) || name.equalsIgnoreCase(altName) || onlineBare.equalsIgnoreCase(bareName)) {
                return onlinePlayer;
            }
        }

        return null;
    }

    /**
     * Compare two player names for equality, seamlessly matching Bedrock dot-prefixed variations
     * (e.g. ".windybat2403" matches "windybat2403" case-insensitively).
     */
    public static boolean isPlayerMatching(String name1, String name2) {
        if (name1 == null || name2 == null) {
            return false;
        }
        String clean1 = name1.trim();
        String clean2 = name2.trim();
        if (clean1.equalsIgnoreCase(clean2)) {
            return true;
        }

        String bare1 = clean1.startsWith(".") ? clean1.substring(1) : clean1;
        String bare2 = clean2.startsWith(".") ? clean2.substring(1) : clean2;
        return bare1.equalsIgnoreCase(bare2);
    }

    /**
     * Strips the Bedrock dot prefix if present, returning the bare username.
     */
    public static String getBareName(String playerName) {
        if (playerName == null) return "";
        String trimmed = playerName.trim();
        return trimmed.startsWith(".") ? trimmed.substring(1) : trimmed;
    }
}
