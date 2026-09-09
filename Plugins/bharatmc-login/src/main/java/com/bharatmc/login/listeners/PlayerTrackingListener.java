package com.bharatmc.login.listeners;

import com.bharatmc.login.BharatLogin;
import com.bharatmc.login.util.AuthUtils;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.connection.DisconnectEvent;
import com.velocitypowered.api.event.player.ServerConnectedEvent;
import com.velocitypowered.api.proxy.Player;
import com.google.gson.JsonObject;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.ZonedDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.CompletableFuture;

public class PlayerTrackingListener {

    private final BharatLogin plugin;
    private final String backendApiUrl;
    private static final DateTimeFormatter ISO_FORMATTER = DateTimeFormatter.ISO_OFFSET_DATE_TIME;

    public PlayerTrackingListener(BharatLogin plugin) {
        this.plugin = plugin;

        // Fetch URL from config or use default
        String url = "https://api.bharatmc.net/api/status/player";
        try {
            java.util.Map<String, Object> apiConfig = (java.util.Map<String, Object>) plugin.getConfig().get("api");
            if (apiConfig != null && apiConfig.containsKey("url")) {
                url = (String) apiConfig.get("url") + "/api/status/player";
            }
        } catch (Exception ignored) {}
        this.backendApiUrl = url;
    }

    @Subscribe
    public void onServerConnected(ServerConnectedEvent event) {
        Player player = event.getPlayer();
        String serverName = event.getServer().getServerInfo().getName();

        // Determine player type accurately from Velocity's view
        boolean isBedrock = AuthUtils.isBedrockPlayer(plugin.getServer(), player);
        boolean isPremium = player.isOnlineMode();
        String playerType = isBedrock ? "Bedrock" : (isPremium ? "Java" : "Cracked");

        sendPlayerUpdate(player, serverName, "login", playerType);
    }

    @Subscribe
    public void onDisconnect(DisconnectEvent event) {
        Player player = event.getPlayer();
        // Determine player type at disconnect time too
        boolean isBedrock = AuthUtils.isBedrockPlayer(plugin.getServer(), player);
        boolean isPremium = player.isOnlineMode();
        String playerType = isBedrock ? "Bedrock" : (isPremium ? "Java" : "Cracked");

        sendPlayerUpdate(player, "unknown", "logout", playerType);
    }

    private void sendPlayerUpdate(Player player, String server, String action, String playerType) {
        final String username = player.getUsername();
        final String uuid = player.getUniqueId().toString();

        CompletableFuture.runAsync(() -> {
            try {
                // Read timezone from config (analytics.timezone), default Asia/Kolkata
                ZoneId zone;
                try {
                    java.util.Map<String, Object> analyticsCfg = (java.util.Map<String, Object>) plugin.getConfig().get("analytics");
                    String tzId = analyticsCfg != null
                        ? (String) analyticsCfg.getOrDefault("timezone", "Asia/Kolkata")
                        : "Asia/Kolkata";
                    zone = ZoneId.of(tzId);
                } catch (Exception e) {
                    zone = ZoneId.of("Asia/Kolkata"); // safe fallback
                }

                // Generate timestamp using configured timezone
                String istTime = ZonedDateTime.now(zone).format(ISO_FORMATTER);

                // Unique session ID: sha1(uuid + istTime) so each login gets its own session
                String sessionId = generateSessionId(uuid, istTime);

                // Debug log — proves to you exactly what is being sent and when
                plugin.debug("[SessionDebug] {} | player={} | server={} | time={} | uuid={} | type={} | session={}",
                    action.toUpperCase(),
                    username,
                    server,
                    istTime,
                    uuid,
                    playerType,
                    sessionId
                );

                URL url = new URL(backendApiUrl);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setRequestProperty("Content-Type", "application/json");
                conn.setConnectTimeout(5000);
                conn.setReadTimeout(5000);

                String apiKey = "KbTC1cfjm6OvSRtRGTzqPVQtttNLroRm4TaDPOpO"; // default
                try {
                    java.util.Map<String, Object> apiConfig = (java.util.Map<String, Object>) plugin.getConfig().get("api");
                    if (apiConfig != null && apiConfig.containsKey("key")) {
                        apiKey = (String) apiConfig.get("key");
                    }
                } catch (Exception ignored) {}

                conn.setRequestProperty("x-api-key", apiKey);
                conn.setDoOutput(true);

                JsonObject json = new JsonObject();
                json.addProperty("minecraft_username", username);
                json.addProperty("server", server);
                json.addProperty("uuid", uuid);
                json.addProperty("action", action);
                json.addProperty("player_type", playerType);
                json.addProperty("event_time_ist", istTime);   // Exact IST timestamp
                json.addProperty("session_id", sessionId);     // Unique session identifier

                String payload = json.toString();
                try (OutputStream os = conn.getOutputStream()) {
                    byte[] input = payload.getBytes(StandardCharsets.UTF_8);
                    os.write(input, 0, input.length);
                }

                int responseCode = conn.getResponseCode();
                if (responseCode >= 400) {
                    plugin.debug("[SessionDebug] Backend returned HTTP {} for {} action on player {}",
                        responseCode, action, username);
                } else {
                    plugin.debug("[SessionDebug] Backend acknowledged {} for {} (HTTP {})",
                        action, username, responseCode);
                }

            } catch (Exception e) {
                plugin.debug("[SessionDebug] ERROR sending {} for {}: {}", action, username, e.getMessage());
            }
        });
    }

    /**
     * Generates a unique session ID from UUID + IST login timestamp.
     * Format: first 16 chars of sha1(uuid:istTime)
     */
    private String generateSessionId(String uuid, String istTime) {
        try {
            String raw = uuid + ":" + istTime;
            MessageDigest digest = MessageDigest.getInstance("SHA-1");
            byte[] hash = digest.digest(raw.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : hash) sb.append(String.format("%02x", b));
            return sb.substring(0, 16); // 16-char hex prefix — short, unique
        } catch (Exception e) {
            return uuid.replace("-", "").substring(0, 16);
        }
    }
}
