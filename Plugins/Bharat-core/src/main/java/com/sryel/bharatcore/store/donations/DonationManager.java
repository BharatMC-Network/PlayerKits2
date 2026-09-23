package com.sryel.bharatcore.store.donations;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Handles incoming store donation announcements across the network.
 */
public class DonationManager {

    private final BharatCore plugin;

    public DonationManager(BharatCore plugin) {
        this.plugin = plugin;
    }

    public void processDonation(String playerName, String packageName, String amount, String currency) {
        if (playerName == null || playerName.trim().isEmpty()) return;

        Map<String, String> placeholders = new HashMap<>();
        placeholders.put("%donor_name%", playerName);
        placeholders.put("%player%", playerName);
        placeholders.put("%package%", packageName != null ? packageName : "Unknown Package");
        placeholders.put("%amount%", amount != null ? amount : "0");
        placeholders.put("%currency%", currency != null ? currency : "INR");

        List<String> announcement = plugin.getStoreMessageManager().getStringList("broadcast.donor_announcement");
        if (announcement.isEmpty()) {
            announcement = List.of(
                    "<gold><bold>🎉 NEW DONATION!</bold></gold>",
                    "<gray><yellow>" + playerName + "</yellow> just purchased <aqua>" + packageName + "</aqua>!</gray>",
                    "<gray>Thank you for supporting BharatMC!</gray>"
            );
        }

        for (String line : announcement) {
            String formatted = line;
            for (Map.Entry<String, String> entry : placeholders.entrySet()) {
                formatted = formatted.replace(entry.getKey(), entry.getValue());
            }
            CC.broadcast(formatted);
        }

        // Sound effect
        for (Player p : Bukkit.getOnlinePlayers()) {
            p.playSound(p.getLocation(), org.bukkit.Sound.UI_TOAST_CHALLENGE_COMPLETE, 1f, 1f);
        }
    }

    public void processDonationFromJson(String json) {
        try {
            JsonObject obj = JsonParser.parseString(json).getAsJsonObject();
            String player = obj.has("playerName") ? obj.get("playerName").getAsString() : (obj.has("player") ? obj.get("player").getAsString() : "Player");
            String pkg = obj.has("packageName") ? obj.get("packageName").getAsString() : (obj.has("package") ? obj.get("package").getAsString() : "Package");
            String amount = obj.has("amount") ? obj.get("amount").getAsString() : "0";
            String currency = obj.has("currency") ? obj.get("currency").getAsString() : "INR";

            processDonation(player, pkg, amount, currency);
        } catch (Exception e) {
            plugin.getLogger().warning("Failed parsing donation webhook JSON: " + e.getMessage());
        }
    }
}
