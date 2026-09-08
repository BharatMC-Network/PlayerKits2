package com.bharatmc.login.listeners;

import com.bharatmc.login.BharatLogin;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.connection.DisconnectEvent;
import com.velocitypowered.api.event.player.ServerConnectedEvent;
import com.velocitypowered.api.proxy.Player;
import com.google.gson.JsonObject;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.CompletableFuture;

public class PlayerTrackingListener {

    private final BharatLogin plugin;
    private final String backendApiUrl;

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
        
        sendPlayerUpdate(player.getUsername(), player.getUniqueId().toString(), serverName, "login");
    }

    @Subscribe
    public void onDisconnect(DisconnectEvent event) {
        Player player = event.getPlayer();
        sendPlayerUpdate(player.getUsername(), player.getUniqueId().toString(), "unknown", "logout");
    }

    private void sendPlayerUpdate(String username, String uuid, String server, String action) {
        CompletableFuture.runAsync(() -> {
            try {
                URL url = new URL(backendApiUrl);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setRequestProperty("Content-Type", "application/json");
                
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
                json.addProperty("player_type", "premium"); 

                String payload = json.toString();
                try (OutputStream os = conn.getOutputStream()) {
                    byte[] input = payload.getBytes(StandardCharsets.UTF_8);
                    os.write(input, 0, input.length);
                }

                int responseCode = conn.getResponseCode();
                if (responseCode >= 400) {
                    plugin.getLogger().warn("Failed to send player tracking update for " + username + ": HTTP " + responseCode);
                }
            } catch (Exception e) {
                plugin.getLogger().error("Error sending player tracking update for " + username, e);
            }
        });
    }
}
