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
        if (playerName == null || playerName.isEmpty()) {
            return null;
        }

        // First try exact match (fastest)
        Player player = Bukkit.getPlayerExact(playerName);
        if (player != null) {
            return player;
        }
        
        player = Bukkit.getPlayer(playerName);
        if (player != null) {
            return player;
        }

        // Try case-insensitive and Bedrock variations in one loop
        String bedrockName = playerName.startsWith(".") ? playerName.substring(1) : "." + playerName;
        for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            String name = onlinePlayer.getName();
            if (name.equalsIgnoreCase(playerName) || name.equalsIgnoreCase(bedrockName)) {
                return onlinePlayer;
            }
        }

        return null;
    }
}
