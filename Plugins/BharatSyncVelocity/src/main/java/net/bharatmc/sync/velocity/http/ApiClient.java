package net.bharatmc.sync.velocity.http;

import net.bharatmc.sync.velocity.config.ConfigManager;
import net.bharatmc.sync.velocity.jobs.CommandJob;
import net.bharatmc.sync.velocity.error.ErrorHandler;
import net.bharatmc.sync.velocity.security.SecurityManager;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import org.slf4j.Logger;

/**
 * API Client for Velocity Plugin
 * Handles HTTP requests to fetch and update command jobs
 */
public class ApiClient {

    private final ConfigManager configManager;
    private final HttpClient httpClient;
    private final Gson gson;
    private final ConnectionPoolManager connectionPool;
    private final SecurityManager securityManager;
    private final Logger logger;

    // Backoff strategy variables
    private static long lastErrorTime = 0;
    private static int consecutiveErrors = 0;
    private static final long INITIAL_BACKOFF_MS = 5000; // 5 seconds
    private static final long MAX_BACKOFF_MS = 60000; // 1 minute

    public ApiClient(ConfigManager configManager, Logger logger) {
        this.configManager = configManager;
        this.logger = logger;

        // Use connection pool manager
        this.connectionPool = ConnectionPoolManager
                .getInstance(configManager.isDebugMode() ? logger::info : msg -> {
                });
        this.httpClient = connectionPool.getHttpClient();

        // Initialize security manager
        this.securityManager = SecurityManager.getInstance(configManager.isDebugMode() ? logger::info : msg -> {
        });

        this.gson = new Gson();
    }

    /**
     * Update configuration
     */
    public void updateConfig(ConfigManager newConfigManager) {
        // Configuration is already updated in the manager
        // This method is here for future use if needed
    }

    /**
     * Fetch pending command jobs for this server
     */
    public CompletableFuture<List<CommandJob>> fetchPendingCommands() {
        return fetchPendingCommands(null, null);
    }

    /**
     * Fetch pending command jobs for this server with online players and UUIDs
     */
    public CompletableFuture<List<CommandJob>> fetchPendingCommands(String onlinePlayers, String playerUuids) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                // Check backoff
                long currentTime = System.currentTimeMillis();
                long backoffTime = Math.min(INITIAL_BACKOFF_MS * (1L << Math.min(consecutiveErrors, 6)),
                        MAX_BACKOFF_MS);

                // Only suppress if we have consecutive errors
                if (consecutiveErrors > 0 && (currentTime - lastErrorTime) < backoffTime) {
                    return new ArrayList<>();
                }

                String baseUrl = configManager.getApiUrl();
                // Remove trailing slash if present
                if (baseUrl.endsWith("/")) {
                    baseUrl = baseUrl.substring(0, baseUrl.length() - 1);
                }
                // Use the correct endpoint: /pending-commands (not /command-execution/pending)
                String url = baseUrl + "/pending-commands?server=" + configManager.getServerName();

                // Add online players parameter if provided
                if (onlinePlayers != null && !onlinePlayers.isEmpty()) {
                    url += "&onlinePlayers=" + URLEncoder.encode(onlinePlayers, "UTF-8");
                }

                // Add player UUIDs parameter if provided
                if (playerUuids != null && !playerUuids.isEmpty()) {
                    url += "&playerUuids=" + URLEncoder.encode(playerUuids, "UTF-8");
                }

                // Validate API key before making request
                if (!securityManager.validateApiKey(configManager.getApiKey(), configManager.getApiKey())) {
                    ErrorHandler.getInstance(logger::error).handleSecurityError("Invalid API key detected",
                            new SecurityException("API key validation failed"));
                    return new ArrayList<>();
                }

                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(url))
                        .header("x-api-key", configManager.getApiKey())
                        .header("Content-Type", "application/json")
                        .header("User-Agent", "BharatMCStore-Velocity/1.0")
                        .GET()
                        .timeout(Duration.ofSeconds(15))
                        .build();

                HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

                if (response.statusCode() == 200) {
                    // Reset backoff on success
                    if (consecutiveErrors > 0) {
                        logger.info("✅ Backend connection restored!");
                        consecutiveErrors = 0;
                    }
                    return parseCommandJobs(response.body());
                } else {
                    // Handle errors with backoff
                    consecutiveErrors++;
                    lastErrorTime = System.currentTimeMillis();

                    // Only log strictly if debug mode OR if it's not a common 502/503 during restarts
                    boolean isGatewayError = response.statusCode() == 502 || response.statusCode() == 503
                            || response.statusCode() == 504;

                    if (configManager.isDebugMode() || (!isGatewayError && consecutiveErrors <= 1)
                            || (consecutiveErrors % 10 == 0)) {
                        logger.error("⚠️ Failed to fetch pending commands. Status: " + response.statusCode());
                        if (configManager.isDebugMode()) {
                            logger.error("Response: " + response.body());
                        }
                    }
                    return new ArrayList<>();
                }

            } catch (IOException | InterruptedException e) {
                consecutiveErrors++;
                lastErrorTime = System.currentTimeMillis();

                if (configManager.isDebugMode() || consecutiveErrors <= 1 || consecutiveErrors % 10 == 0) {
                    ErrorHandler.getInstance(configManager.isDebugMode() ? System.err::println : msg -> {
                    }).handleNetworkError("fetchPendingCommands", e);
                }
                return new ArrayList<>();
            }
        });
    }

    /**
     * Update command job status (Async)
     * @return a future that completes with true if update succeeded
     */
    public CompletableFuture<Boolean> updateCommandStatus(String commandId, String status, String errorMessage) {
        try {
            String baseUrl = configManager.getApiUrl();
            if (baseUrl.endsWith("/")) {
                baseUrl = baseUrl.substring(0, baseUrl.length() - 1);
            }
            
            // Use the correct endpoint for the new CommandJobController
            String url = baseUrl + "/commands/" + commandId;

            // Map "Completed" to backend's preferred case if needed, 
            // but "Completed" and "Failed" are the standard.
            JsonObject requestBody = new JsonObject();
            requestBody.addProperty("status", status);

            if (status.equals("Completed")) {
                requestBody.addProperty("executed_at", java.time.Instant.now().toString());
            }

            if (errorMessage != null && !errorMessage.isEmpty()) {
                requestBody.addProperty("error_message", errorMessage);
            }

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("x-api-key", configManager.getApiKey())
                    .header("Content-Type", "application/json")
                    .header("User-Agent", "BharatMCStore-Velocity/1.0")
                    .method("PATCH", HttpRequest.BodyPublishers.ofString(gson.toJson(requestBody)))
                    .timeout(Duration.ofSeconds(10))
                    .build();

            return httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(response -> {
                    if (response.statusCode() == 200 || response.statusCode() == 204) {
                        if (configManager.isDebugMode()) {
                            logger.info("✅ Successfully updated command " + commandId + " status to " + status);
                        }
                        return true;
                    } else {
                        logger.error("⚠️ Failed to update command " + commandId + " status. Status: " + response.statusCode());
                        logger.error("Response: " + response.body());
                        return false;
                    }
                })
                .exceptionally(throwable -> {
                    logger.error("❌ Error updating command status: " + throwable.getMessage());
                    return false;
                });

        } catch (Exception e) {
            logger.error("❌ Fatal error in updateCommandStatus: " + e.getMessage());
            return CompletableFuture.completedFuture(false);
        }
    }


    /**
     * Parse command jobs from JSON response
     */
    private List<CommandJob> parseCommandJobs(String jsonResponse) {
        List<CommandJob> jobs = new ArrayList<>();

        try {
            JsonArray jsonArray = gson.fromJson(jsonResponse, JsonArray.class);

            for (JsonElement element : jsonArray) {
                JsonObject jobJson = element.getAsJsonObject();

                String packageName = jobJson.has("package_name") && !jobJson.get("package_name").isJsonNull()
                        ? jobJson.get("package_name").getAsString()
                        : null;

                String metadata = jobJson.has("metadata") && !jobJson.get("metadata").isJsonNull()
                        ? (jobJson.get("metadata").isJsonObject() ? jobJson.get("metadata").toString()
                                : jobJson.get("metadata").getAsString())
                        : null;

                CommandJob job = new CommandJob(
                        jobJson.get("id").getAsString(),
                        jobJson.has("minecraft_username") ? jobJson.get("minecraft_username").getAsString() : (jobJson.has("player") ? jobJson.get("player").getAsString() : "unknown"),
                        jobJson.get("server").getAsString(),
                        jobJson.has("command") ? jobJson.get("command").getAsString() : (jobJson.has("execute_command") ? jobJson.get("execute_command").getAsString() : ""),
                        jobJson.get("status").getAsString(),
                        packageName,
                        metadata);

                jobs.add(job);
            }

            if (configManager.isDebugMode()) {
                logger.info("📋 Parsed " + jobs.size() + " command jobs");
            }

        } catch (Exception e) {
            logger.error("❌ Error parsing command jobs: " + e.getMessage());
            if (configManager.isDebugMode()) {
                logger.error("Stacktrace: ", e);
            }
        }

        return jobs;
    }

    /**
     * Fetch broadcast announcements for this server
     */
    // Broadcast announcements method removed - now using command queue system

    // parseBroadcastAnnouncements method removed - no longer needed

    /**
     * Test API connection
     */
    public CompletableFuture<Boolean> testConnection() {
        return CompletableFuture.supplyAsync(() -> {
            try {
                String baseUrl = configManager.getApiUrl();
                // Remove trailing slash if present
                if (baseUrl.endsWith("/")) {
                    baseUrl = baseUrl.substring(0, baseUrl.length() - 1);
                }
                String url = baseUrl + "/health";

                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(url))
                        .header("x-api-key", configManager.getApiKey())
                        .GET()
                        .timeout(Duration.ofSeconds(5))
                        .build();

                HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

                return response.statusCode() == 200;

            } catch (Exception e) {
                logger.error("❌ API connection test failed: " + e.getMessage());
                return false;
            }
        });
    }

    /**
     * Send GET request
     */
    public String get(String endpoint) {
        try {
            String baseUrl = configManager.getApiUrl();
            // Remove trailing slash if present
            if (baseUrl.endsWith("/")) {
                baseUrl = baseUrl.substring(0, baseUrl.length() - 1);
            }
            String url = baseUrl + endpoint;
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("x-api-key", configManager.getApiKey())
                    .GET()
                    .timeout(Duration.ofSeconds(10))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() >= 200 && response.statusCode() < 300) {
                return response.body();
            } else {
                return null;
            }
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Send POST request
     */
    public String post(String endpoint, String body) {
        try {
            String baseUrl = configManager.getApiUrl();
            // Remove trailing slash if present
            if (baseUrl.endsWith("/")) {
                baseUrl = baseUrl.substring(0, baseUrl.length() - 1);
            }
            String url = baseUrl + endpoint;
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("x-api-key", configManager.getApiKey())
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(body))
                    .timeout(Duration.ofSeconds(10))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() >= 200 && response.statusCode() < 300) {
                return response.body();
            } else {
                return null;
            }
        } catch (Exception e) {
            return null;
        }
    }

}
