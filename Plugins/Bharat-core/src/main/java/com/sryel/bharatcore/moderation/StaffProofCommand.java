package com.sryel.bharatcore.moderation;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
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

    private final BharatCore plugin;
    private final HttpClient httpClient;

    private static final List<String> VALID_TYPES = Arrays.asList("ban", "mute", "warn", "kick");

    public StaffProofCommand(BharatCore plugin) {
        this.plugin = plugin;
        this.httpClient = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_1_1)
                .followRedirects(HttpClient.Redirect.NORMAL)
                .connectTimeout(Duration.ofSeconds(10))
                .build();
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("bharatmc.staff.proof") && !sender.hasPermission("bharatcore.staff")) {
            CC.send(sender, "<error>You do not have permission to execute this command.");
            return true;
        }

        if (args.length < 3) {
            CC.send(sender, "<error>Usage: <highlight>/" + label + " <type: ban/mute/warn/kick> <id> <url> [notes]");
            CC.send(sender, "<gray>Example: <highlight>/" + label + " ban 42 https://imgur.com/xyz123 Hacking / Killaura");
            return true;
        }

        String rawType = args[0].toLowerCase();
        if (!VALID_TYPES.contains(rawType)) {
            CC.send(sender, "<error>Invalid punishment type! Allowed types: <highlight>ban, mute, warn, kick");
            return true;
        }

        String idStr = args[1];
        int punishmentId;
        try {
            punishmentId = Integer.parseInt(idStr);
            if (punishmentId <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            CC.send(sender, "<error>Invalid punishment ID! Must be a positive integer.");
            return true;
        }

        String proofUrl = args[2];
        if (!proofUrl.startsWith("http://") && !proofUrl.startsWith("https://")) {
            CC.send(sender, "<error>Proof URL must start with <highlight>http:// <error>or <highlight>https://");
            return true;
        }

        StringBuilder notesBuilder = new StringBuilder();
        for (int i = 3; i < args.length; i++) {
            if (notesBuilder.length() > 0) notesBuilder.append(" ");
            notesBuilder.append(args[i]);
        }
        String notes = notesBuilder.toString();

        String staffUuid = (sender instanceof Player) ? ((Player) sender).getUniqueId().toString() : "CONSOLE";
        String staffName = sender.getName();

        CC.send(sender, "<neutral>Submitting proof for <highlight>" + rawType.toUpperCase() + " #" + punishmentId + "<neutral>...");

        JsonObject payload = new JsonObject();
        payload.addProperty("punishment_type", rawType);
        payload.addProperty("punishment_id", punishmentId);
        payload.addProperty("proof_url", proofUrl);
        payload.addProperty("staff_uuid", staffUuid);
        payload.addProperty("staff_name", staffName);
        payload.addProperty("notes", notes);

        String backendUrl = plugin.getConfig().getString("modules.store.api.url", "http://127.0.0.1:3000");
        String apiKey = plugin.getConfig().getString("modules.store.api.key", "BHARATMC_SECRET_KEY");

        if (backendUrl.endsWith("/")) {
            backendUrl = backendUrl.substring(0, backendUrl.length() - 1);
        }
        String endpoint = backendUrl + "/api/punishments/proof";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(endpoint))
                .header("Content-Type", "application/json")
                .header("x-api-key", apiKey)
                .POST(HttpRequest.BodyPublishers.ofString(payload.toString()))
                .timeout(Duration.ofSeconds(10))
                .build();

        httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenAccept(response -> {
                    int statusCode = response.statusCode();
                    String body = response.body();

                    if (statusCode == 200 || statusCode == 201) {
                        CC.send(sender, "<success>Proof successfully attached to <highlight>" + rawType.toUpperCase() + " #" + punishmentId + "<success>!");
                        CC.send(sender, "<gray>URL: <highlight>" + proofUrl);
                    } else {
                        String errMsg = "Server returned code " + statusCode;
                        try {
                            JsonObject json = JsonParser.parseString(body).getAsJsonObject();
                            if (json.has("error")) {
                                errMsg = json.get("error").getAsString();
                            } else if (json.has("message")) {
                                errMsg = json.get("message").getAsString();
                            }
                        } catch (Exception ignored) {}
                        CC.send(sender, "<error>Failed to attach proof: <highlight>" + errMsg);
                    }
                })
                .exceptionally(ex -> {
                    CC.send(sender, "<error>Could not contact Server Pulse API: <highlight>" + ex.getMessage());
                    return null;
                });

        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (!sender.hasPermission("bharatmc.staff.proof") && !sender.hasPermission("bharatcore.staff")) {
            return Collections.emptyList();
        }

        if (args.length == 1) {
            List<String> completions = new ArrayList<>();
            String prefix = args[0].toLowerCase();
            for (String type : VALID_TYPES) {
                if (type.startsWith(prefix)) completions.add(type);
            }
            return completions;
        }

        if (args.length == 2) {
            return Collections.singletonList("<punishment_id>");
        }

        if (args.length == 3) {
            return Collections.singletonList("https://");
        }

        if (args.length == 4) {
            return Collections.singletonList("[notes]");
        }

        return Collections.emptyList();
    }
}
