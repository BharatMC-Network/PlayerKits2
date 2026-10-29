package net.bharatmc.sync.commands;

import net.bharatmc.sync.BharatSync;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * /staffproof <type: ban/mute/warn/kick> <punishment_id> <url> [notes]
 * Allows staff members to attach video, screenshot, or audio evidence directly to punishments.
 * Dispatches an asynchronous HTTP POST request to the web backend API (/api/punishments/proof).
 */
public class StaffProofCommand implements CommandExecutor, TabCompleter {

    private final BharatSync plugin;
    private final HttpClient httpClient;

    private static final List<String> VALID_TYPES = Arrays.asList("ban", "mute", "warn", "kick");

    public StaffProofCommand(BharatSync plugin) {
        this.plugin = plugin;
        this.httpClient = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_1_1)
                .followRedirects(HttpClient.Redirect.NORMAL)
                .connectTimeout(Duration.ofSeconds(10))
                .build();
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("bharatmc.staff.proof")) {
            sender.sendMessage(ChatColor.RED + "You do not have permission to execute this command.");
            return true;
        }

        // Usage: /staffproof <type> <id> <url> [notes...]
        if (args.length < 3) {
            sender.sendMessage(ChatColor.RED + "Usage: " + ChatColor.YELLOW + "/" + label + " <type: ban/mute/warn/kick> <id> <url> [notes]");
            sender.sendMessage(ChatColor.GRAY + "Example: " + ChatColor.AQUA + "/" + label + " ban 42 https://imgur.com/xyz123 Hacking / Killaura");
            return true;
        }

        String rawType = args[0].toLowerCase();
        if (!VALID_TYPES.contains(rawType)) {
            sender.sendMessage(ChatColor.RED + "Invalid punishment type! Allowed types: " + ChatColor.YELLOW + "ban, mute, warn, kick");
            return true;
        }

        int punishmentId;
        try {
            // Strip '#' or 'B-' prefixes if accidentally pasted
            String idStr = args[1].replaceAll("[^0-9]", "");
            if (idStr.isEmpty()) {
                throw new NumberFormatException("No digits found in ID");
            }
            punishmentId = Integer.parseInt(idStr);
        } catch (NumberFormatException e) {
            sender.sendMessage(ChatColor.RED + "Invalid punishment ID: '" + args[1] + "'. Must be a numeric ID (e.g. 42).");
            return true;
        }

        String proofUrl = args[2].trim();
        if (!proofUrl.startsWith("http://") && !proofUrl.startsWith("https://")) {
            sender.sendMessage(ChatColor.RED + "The proof URL must begin with http:// or https://");
            return true;
        }

        String notes = null;
        if (args.length > 3) {
            StringBuilder sb = new StringBuilder();
            for (int i = 3; i < args.length; i++) {
                if (sb.length() > 0) sb.append(" ");
                sb.append(args[i]);
            }
            notes = sb.toString();
        }

        String submitter = sender.getName();

        sender.sendMessage(ChatColor.GRAY + "Attaching proof to " + ChatColor.GOLD + rawType.toUpperCase() + " #" + punishmentId + ChatColor.GRAY + "...");

        // Execute async HTTP POST
        final int finalId = punishmentId;
        final String finalType = rawType;
        final String finalNotes = notes;

        plugin.getThreadManager().runAsync(() -> {
            try {
                String baseUrl = plugin.getConfigManager().getApiUrl();
                if (baseUrl.endsWith("/")) {
                    baseUrl = baseUrl.substring(0, baseUrl.length() - 1);
                }

                // If baseUrl points to /api or root, append /punishments/proof
                String targetUrl = baseUrl + "/punishments/proof";

                JsonObject payload = new JsonObject();
                payload.addProperty("punishment_type", finalType);
                payload.addProperty("litebans_id", finalId);
                payload.addProperty("proof_url", proofUrl);
                payload.addProperty("submitted_by", submitter);
                if (finalNotes != null && !finalNotes.isEmpty()) {
                    payload.addProperty("notes", finalNotes);
                }
                payload.addProperty("is_public", true);

                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(targetUrl))
                        .timeout(Duration.ofSeconds(10))
                        .header("Content-Type", "application/json")
                        .header("x-api-key", plugin.getConfigManager().getApiKey())
                        .POST(HttpRequest.BodyPublishers.ofString(payload.toString()))
                        .build();

                HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

                if (response.statusCode() >= 200 && response.statusCode() < 300) {
                    sender.sendMessage(ChatColor.GREEN + "✔ Successfully attached proof to " + ChatColor.GOLD + finalType.toUpperCase() + " #" + finalId + ChatColor.GREEN + "!");
                    sender.sendMessage(ChatColor.GRAY + "View online at: " + ChatColor.AQUA + "https://bharatmc.net/pulse");
                } else {
                    String errorMsg = "HTTP " + response.statusCode();
                    try {
                        JsonObject resJson = JsonParser.parseString(response.body()).getAsJsonObject();
                        if (resJson.has("message")) {
                            errorMsg = resJson.get("message").getAsString();
                        }
                    } catch (Exception ignored) {}
                    sender.sendMessage(ChatColor.RED + "✖ Failed to submit proof: " + errorMsg);
                }
            } catch (Exception ex) {
                sender.sendMessage(ChatColor.RED + "✖ Error communicating with Server Pulse API: " + ex.getMessage());
                plugin.getLogger().warning("Error executing /staffproof: " + ex.getMessage());
            }
        });

        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (!sender.hasPermission("bharatmc.staff.proof")) {
            return Collections.emptyList();
        }

        if (args.length == 1) {
            List<String> matches = new ArrayList<>();
            for (String type : VALID_TYPES) {
                if (type.startsWith(args[0].toLowerCase())) {
                    matches.add(type);
                }
            }
            return matches;
        }

        if (args.length == 2) {
            return Collections.singletonList("<punishment_id>");
        }

        if (args.length == 3) {
            return Arrays.asList("https://imgur.com/...", "https://youtube.com/watch?v=...");
        }

        if (args.length == 4) {
            return Collections.singletonList("[notes...]");
        }

        return Collections.emptyList();
    }
}
