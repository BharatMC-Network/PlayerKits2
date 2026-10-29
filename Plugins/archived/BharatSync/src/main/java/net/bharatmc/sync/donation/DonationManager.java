package net.bharatmc.sync.donation;

import net.bharatmc.sync.BharatSync;
import net.bharatmc.sync.placeholders.ComprehensivePlaceholderExpansion;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.util.HashMap;
import java.util.Map;

/**
 * Centralized Donation Manager
 * Handles all donation-related functionality in one place
 */
public class DonationManager {

    private final BharatSync plugin;

    public DonationManager(BharatSync plugin) {
        this.plugin = plugin;
    }

    /**
     * Process a donation from any source (webhook, plugin message, etc.)
     * This is the central method for handling all donations
     */
    public void processDonation(String playerName, String packageName, String amount, String currency) {
        processDonation(playerName, packageName, amount, currency, null);
    }

    /**
     * Process a donation and optionally associate it with a server key.
     */
    public void processDonation(String playerName, String packageName, String amount, String currency, String server) {
        try {
            // Validate required fields
            if (playerName == null || playerName.trim().isEmpty()) {
                plugin.getLogger().warning("⚠️ Cannot process donation: player name is null or empty");
                return;
            }

            // Normalize values
            packageName = (packageName != null && !packageName.isEmpty()) ? packageName : "Unknown Package";
            amount = (amount != null && !amount.isEmpty()) ? amount : "0.00";
            currency = (currency != null && !currency.isEmpty()) ? currency : "USD";

            String serverKey = (server != null && !server.trim().isEmpty()) ? server.trim()
                    : plugin.getConfigManager().getServerName();

            plugin.getLogger().info("🎁 Processing donation for " + playerName + ": " + packageName + " (" + amount
                    + " " + currency + ")");

            // Log donation for debugging
            plugin.getDebugLogger().donorAnnouncement(playerName, packageName, amount, currency);

            // Update placeholder expansion with latest donor information
            ComprehensivePlaceholderExpansion donorExpansion = plugin.getComprehensivePlaceholderExpansion();
            if (donorExpansion != null) {
                try {
                    donorExpansion.updateLatestDonor(playerName, packageName, amount, currency, serverKey);
                } catch (Exception e) {
                    plugin.getLogger().warning("⚠️ Error updating donor placeholder: " + e.getMessage());
                }
            }

            // Create placeholders map for events
            Map<String, String> placeholders = new HashMap<>();
            placeholders.put("donor_name", playerName);
            placeholders.put("package_name", packageName);
            placeholders.put("amount", amount);
            placeholders.put("currency", currency);
            placeholders.put("server", serverKey);

            // Broadcast
            String broadcastMessage = plugin.getConfig().getString("messages.broadcast");
            if (broadcastMessage == null || broadcastMessage.isEmpty()) {
                broadcastMessage = "<green>Thank you <yellow>{player} <green>for donating <gold>{amount} <green>for <aqua>{package}<green>!";
            }

            String finalMessage = broadcastMessage.replace("{player}", playerName)
                    .replace("{package}", packageName)
                    .replace("{amount}", amount)
                    .replace("{currency}", currency)
                    .replace("{server}", serverKey);

            plugin.getMessageSender().broadcastMessage(finalMessage);

        } catch (Exception e) {
            plugin.getLogger().severe("❌ Error processing donation: " + e.getMessage());
            if (plugin.getConfigManager().isDebugMode()) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Process donation from JSON payload
     */
    public void processDonationFromJson(String jsonPayload) {
        try {
            // Parse the JSON payload
            JsonObject data = new JsonParser().parse(jsonPayload).getAsJsonObject();

            // Extract donation data
            String playerName = data.has("playerName") && !data.get("playerName").isJsonNull()
                    ? data.get("playerName").getAsString()
                    : null;
            String packageName = data.has("packageName") && !data.get("packageName").isJsonNull()
                    ? data.get("packageName").getAsString()
                    : "Unknown Package";
            String amount = data.has("amount") && !data.get("amount").isJsonNull()
                    ? data.get("amount").getAsString()
                    : "0.00";
            String currency = data.has("currency") && !data.get("currency").isJsonNull()
                    ? data.get("currency").getAsString()
                    : "USD";

            String server = data.has("server") && !data.get("server").isJsonNull()
                    ? data.get("server").getAsString()
                    : (data.has("serverName") && !data.get("serverName").isJsonNull()
                            ? data.get("serverName").getAsString()
                            : null);

            // Process the donation
            processDonation(playerName, packageName, amount, currency, server);

        } catch (Exception e) {
            plugin.getLogger().severe("❌ Error processing donation JSON: " + e.getMessage());
            if (plugin.getConfigManager().isDebugMode()) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Process donation from JsonObject
     */
    public void processDonationFromJsonObject(JsonObject data) {
        try {
            // Extract donation data
            String playerName = data.has("playerName") && !data.get("playerName").isJsonNull()
                    ? data.get("playerName").getAsString()
                    : null;
            String packageName = data.has("packageName") && !data.get("packageName").isJsonNull()
                    ? data.get("packageName").getAsString()
                    : "Unknown Package";
            String amount = data.has("amount") && !data.get("amount").isJsonNull()
                    ? data.get("amount").getAsString()
                    : "0.00";
            String currency = data.has("currency") && !data.get("currency").isJsonNull()
                    ? data.get("currency").getAsString()
                    : "USD";

            String server = data.has("server") && !data.get("server").isJsonNull()
                    ? data.get("server").getAsString()
                    : (data.has("serverName") && !data.get("serverName").isJsonNull()
                            ? data.get("serverName").getAsString()
                            : null);

            // Process the donation
            processDonation(playerName, packageName, amount, currency, server);

        } catch (Exception e) {
            plugin.getLogger().severe("❌ Error processing donation JSON object: " + e.getMessage());
            if (plugin.getConfigManager().isDebugMode()) {
                e.printStackTrace();
            }
        }
    }
}
