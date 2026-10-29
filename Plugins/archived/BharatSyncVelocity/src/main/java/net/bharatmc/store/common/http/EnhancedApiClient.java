package net.bharatmc.store.common.http;

import net.bharatmc.store.common.status.PluginStatus;
import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.function.Consumer;

/**
 * Enhanced API Client for secure communication with backend
 * Handles status reporting and other secure operations
 */
public class EnhancedApiClient {

    private final String baseUrl;
    private final String apiKey;
    private final String secret;
    private final HttpClient httpClient;
    private final Gson gson;
    private final Consumer<String> logger;

    public EnhancedApiClient(String baseUrl, String apiKey, String secret, Consumer<String> logger) {
        // Remove trailing slash if present (no /api/ prefix needed)
        if (baseUrl.endsWith("/")) {
            this.baseUrl = baseUrl.substring(0, baseUrl.length() - 1);
        } else {
            this.baseUrl = baseUrl;
        }

        // Log the constructed base URL
        logger.accept("🌐 API URL: " + this.baseUrl);
        this.apiKey = apiKey;
        this.secret = secret;
        this.logger = logger;
        this.gson = new Gson();

        // Use connection pool manager
        this.httpClient = net.bharatmc.sync.velocity.http.ConnectionPoolManager.getInstance(logger).getHttpClient();
    }

    /**
     * Send status report to backend
     */
    public void sendStatusReport(PluginStatus status) {
        try {
            String url = baseUrl + "/status/plugin";

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Content-Type", "application/json")
                    .header("x-api-key", apiKey)
                    .header("x-secret", secret)
                    .header("User-Agent", "BharatMCStore-Plugin/1.0")
                    .POST(HttpRequest.BodyPublishers.ofString(gson.toJson(status)))
                    .timeout(Duration.ofSeconds(15))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200 && response.statusCode() != 201) {
                logger.accept("⚠️ Status report failed: " + response.statusCode());
            }

        } catch (IOException | InterruptedException e) {
            logger.accept("❌ Failed to send status report: " + e.getMessage());
        }
    }

    /**
     * Send heartbeat to backend
     */
    public void sendHeartbeat(String serverName, String pluginType) {
        try {
            String url = baseUrl + "/status/heartbeat";

            String requestBody = gson.toJson(new HeartbeatRequest(serverName, pluginType, System.currentTimeMillis()));

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Content-Type", "application/json")
                    .header("x-api-key", apiKey)
                    .header("x-secret", secret)
                    .header("User-Agent", "BharatMCStore-Plugin/1.0")
                    .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                    .timeout(Duration.ofSeconds(10))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200 && response.statusCode() != 201) {
                logger.accept("⚠️ Heartbeat failed: " + response.statusCode());
            }

        } catch (IOException | InterruptedException e) {
            logger.accept("❌ Failed to send heartbeat: " + e.getMessage());
        }
    }

    /**
     * Test connection to backend
     */
    public boolean testConnection() {
        try {
            String url = baseUrl + "/health";

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("x-api-key", apiKey)
                    .GET()
                    .timeout(Duration.ofSeconds(5))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            return response.statusCode() == 200;

        } catch (Exception e) {
            logger.accept("❌ Connection test failed: " + e.getMessage());
            return false;
        }
    }

    /**
     * Heartbeat request model
     */
    private static class HeartbeatRequest {
        private final String serverName;
        private final String pluginType;
        private final long timestamp;

        public HeartbeatRequest(String serverName, String pluginType, long timestamp) {
            this.serverName = serverName;
            this.pluginType = pluginType;
            this.timestamp = timestamp;
        }
    }
}
