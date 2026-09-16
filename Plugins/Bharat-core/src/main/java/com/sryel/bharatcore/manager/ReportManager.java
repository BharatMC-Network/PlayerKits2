package com.sryel.bharatcore.manager;

import com.google.gson.JsonObject;
import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.SchedulerUtil;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ReportManager {

    private final BharatCore plugin;
    private final Map<UUID, Long> reportCooldowns = new java.util.concurrent.ConcurrentHashMap<>();
    private final Map<UUID, Long> helpOpCooldowns = new java.util.concurrent.ConcurrentHashMap<>();
    private final java.util.List<ReportData> reportHistory = java.util.Collections.synchronizedList(new java.util.ArrayList<>());

    public ReportManager(BharatCore plugin) {
        this.plugin = plugin;
    }

    public void handleReport(Player reporter, String targetName, String reason) {
        if (!plugin.isModuleEnabled("reports")) {
            CC.send(reporter, "<error>Reports are currently disabled.");
            return;
        }

        long cooldown = plugin.getConfig().getLong("report-settings.cooldown", 300) * 1000L;
        if (reportCooldowns.containsKey(reporter.getUniqueId())) {
            long remaining = reportCooldowns.get(reporter.getUniqueId()) + cooldown - System.currentTimeMillis();
            if (remaining > 0) {
                CC.send(reporter, plugin.getConfig().getString("report-settings.cooldown-message", "<error>Please wait before reporting again!"));
                return;
            }
        }

        // Add to history
        reportHistory.add(new ReportData(reporter.getName(), targetName, reason, System.currentTimeMillis()));
        if (reportHistory.size() > 100) reportHistory.remove(0);

        // Notify Staff
        String staffNotify = plugin.getConfig().getString("report-settings.staff-notification", "<#FF0000>REPORT <neutral>• <warning>{player} <neutral>reported <error>{target} <neutral>for <gray>{reason}")
                .replace("{player}", reporter.getName())
                .replace("{target}", targetName)
                .replace("{reason}", reason);
        
        net.kyori.adventure.text.Component notifyComp = CC.parseMixed(staffNotify);
        for (Player p : Bukkit.getOnlinePlayers()) {
            if (p.hasPermission("bharatcore.reports.view")) {
                p.sendMessage(notifyComp);
                p.playSound(p.getLocation(), org.bukkit.Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1f, 1f);
            }
        }

        String webhookUrl = plugin.getConfig().getString("report-settings.webhook-url", "");
        if (webhookUrl != null && !webhookUrl.isEmpty() && !webhookUrl.equals("YOUR_WEBHOOK_URL")) {
            // Get target player if online
            Player target = Bukkit.getPlayer(targetName);
            String targetRealName = target != null ? target.getName() : targetName;
            String serverName = plugin.getConfig().getString("server-name", "BharatMC");

            sendToDiscord(webhookUrl, "🚨 New Player Report", reporter.getName(), targetRealName, target, reason, serverName, 0xFF0000);
        }

        reportCooldowns.put(reporter.getUniqueId(), System.currentTimeMillis());
        String successMsg = plugin.getConfig().getString("report-settings.success", "<success>Your report for <white>{player} <success>has been sent to our staff. Thank you!")
                .replace("{player}", targetName);
        CC.send(reporter, successMsg);
    }

    public void handleHelpOp(Player player, String message) {
        if (!plugin.isModuleEnabled("helpop")) {
            CC.send(player, "<error>HelpOp is currently disabled.");
            return;
        }

        long cooldown = plugin.getConfig().getLong("helpop-settings.cooldown", 60) * 1000L;
        if (helpOpCooldowns.containsKey(player.getUniqueId())) {
            long remaining = helpOpCooldowns.get(player.getUniqueId()) + cooldown - System.currentTimeMillis();
            if (remaining > 0) {
                CC.send(player, plugin.getConfig().getString("helpop-settings.cooldown-message", "<error>Please wait before using HelpOp again!"));
                return;
            }
        }

        // Notify Staff
        String staffFormat = plugin.getConfig().getString("helpop-settings.staff-format", "<secondary>HELPOP <neutral>• <warning>{player} <gray>» <white>{message}")
                .replace("{player}", player.getName())
                .replace("{message}", message);
        
        net.kyori.adventure.text.Component notifyComp = CC.parseMixed(staffFormat);
        for (Player p : Bukkit.getOnlinePlayers()) {
            if (p.hasPermission("bharatcore.helpop.view")) {
                p.sendMessage(notifyComp);
                p.playSound(p.getLocation(), org.bukkit.Sound.ENTITY_PLAYER_LEVELUP, 0.5f, 2f);
            }
        }

        String webhookUrl = plugin.getConfig().getString("helpop-settings.webhook-url", "");
        if (webhookUrl != null && !webhookUrl.isEmpty()) {
            String serverName = plugin.getConfig().getString("server-name", "BharatMC");
            sendToDiscord(webhookUrl, "❓ New HelpOp Request", player.getName(), null, null, message, serverName, 0x22deff);
        }

        helpOpCooldowns.put(player.getUniqueId(), System.currentTimeMillis());
        CC.send(player, plugin.getConfig().getString("helpop-settings.success", "<success>Your message has been sent to all online staff!"));
    }

    public java.util.List<ReportData> getReportHistory() {
        return new java.util.ArrayList<>(reportHistory);
    }

    public void clearHistory() {
        reportHistory.clear();
    }

    private void sendToDiscord(String webhookUrl, String title, String reporterName, String targetName, Player target, String reason, String serverName, int color) {
        try {
            JsonObject json = new JsonObject();
            json.addProperty("username", serverName + " Alerts");
            json.addProperty("avatar_url", "https://mc-heads.net/avatar/" + reporterName);

            JsonObject embed = new JsonObject();
            embed.addProperty("title", title);
            embed.addProperty("color", color);
            embed.addProperty("timestamp", Instant.now().toString());

            StringBuilder desc = new StringBuilder();
            desc.append("**User:** ").append(reporterName).append("\n");
            if (targetName != null) {
                desc.append("**Reported Player:** ").append(targetName).append("\n");
                if (target != null) {
                    desc.append("**Location:** ").append(target.getWorld().getName())
                            .append(" (").append(target.getLocation().getBlockX()).append(", ")
                            .append(target.getLocation().getBlockY()).append(", ")
                            .append(target.getLocation().getBlockZ()).append(")\n");
                }
            }
            desc.append("**Server:** ").append(serverName).append("\n");
            desc.append("**Message/Reason:** ").append(reason);

            embed.addProperty("description", desc.toString());

            JsonObject footer = new JsonObject();
            footer.addProperty("text", "BharatMC Core | Alert System");
            embed.add("footer", footer);

            com.google.gson.JsonArray embeds = new com.google.gson.JsonArray();
            embeds.add(embed);

            JsonObject body = new JsonObject();
            body.add("embeds", embeds);

            java.net.http.HttpRequest request = java.net.http.HttpRequest.newBuilder()
                    .uri(java.net.URI.create(webhookUrl))
                    .header("Content-Type", "application/json")
                    .header("User-Agent", "BharatCore-Reporter")
                    .POST(java.net.http.HttpRequest.BodyPublishers.ofString(body.toString()))
                    .timeout(java.time.Duration.ofSeconds(10))
                    .build();

            plugin.getHttpClient().sendAsync(request, java.net.http.HttpResponse.BodyHandlers.ofString())
                    .thenAccept(response -> {
                        if (response.statusCode() < 200 || response.statusCode() >= 300) {
                            plugin.getLogger().warning("Discord webhook failed with status: " + response.statusCode());
                        }
                    })
                    .exceptionally(e -> {
                        plugin.getLogger().warning("Failed to send report to Discord: " + e.getMessage());
                        return null;
                    });
        } catch (Exception e) {
            plugin.getLogger().warning("Error building Discord request: " + e.getMessage());
        }
    }

    public static class ReportData {
        private final String reporter;
        private final String target;
        private final String reason;
        private final long timestamp;

        public ReportData(String reporter, String target, String reason, long timestamp) {
            this.reporter = reporter;
            this.target = target;
            this.reason = reason;
            this.timestamp = timestamp;
        }

        public String getReporter() { return reporter; }
        public String getTarget() { return target; }
        public String getReason() { return reason; }
        public long getTimestamp() { return timestamp; }
    }
    public void handleQuit(UUID uuid) {
        reportCooldowns.remove(uuid);
        helpOpCooldowns.remove(uuid);
    }
}
