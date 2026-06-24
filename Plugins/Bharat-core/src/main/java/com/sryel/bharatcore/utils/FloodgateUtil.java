package com.sryel.bharatcore.utils;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.geysermc.cumulus.form.Form;
import org.geysermc.floodgate.api.FloodgateApi;

import java.util.UUID;

public class FloodgateUtil {

    private static boolean floodgateAvailable = false;

    public static void init() {
        floodgateAvailable = Bukkit.getPluginManager().getPlugin("floodgate") != null;
        if (floodgateAvailable) {
            Bukkit.getLogger().info("[BharatCore] Floodgate detected! Bedrock UI is enabled.");
        }
    }

    /**
     * Checks if the player is a Bedrock player (connected via Geyser/Floodgate).
     *
     * @param uuid The UUID of the player to check
     * @return true if the player is a Bedrock player, false otherwise
     */
    public static boolean isBedrockPlayer(UUID uuid) {
        if (!floodgateAvailable) return false;
        return FloodgateApi.getInstance().isFloodgatePlayer(uuid);
    }

    /**
     * Sends a Cumulus form to a Bedrock player.
     *
     * @param player The player to send the form to
     * @param form   The Cumulus form object
     */
    public static void sendForm(Player player, Form form) {
        if (!isBedrockPlayer(player.getUniqueId())) return;
        FloodgateApi.getInstance().sendForm(player.getUniqueId(), form);
    }
}
