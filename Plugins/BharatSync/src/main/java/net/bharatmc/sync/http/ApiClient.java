package net.bharatmc.sync.http;

import net.bharatmc.sync.config.ConfigManager;
import net.bharatmc.sync.jobs.CommandJob;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.logging.Logger;

/**
 * API Client for communicating with the backend
 * Handles HTTP requests to fetch and update command jobs
 */
public class ApiClient {
    
    private final ConfigManager configManager;
    private final HttpClient httpClient;
    private final Gson gson;
    private final Logger logger;
    private final String baseUrl;
    


    public ApiClient(ConfigManager configManager, HttpClient httpClient, Logger logger) {
        this.configManager = configManager;
        this.logger = logger;
        this.httpClient = httpClient;
        
        this.gson = new Gson();
        
        // Ensure base URL doesn't end with slash
        String configUrl = configManager.getApiUrl();
        if (configUrl.endsWith("/")) {
            configUrl = configUrl.substring(0, configUrl.length() - 1);
        }
        
        this.baseUrl = configUrl;
    }
    
    /**
     * Update configuration
     */
    public void updateConfig(ConfigManager newConfigManager) {
        // Configuration is already updated in the manager
        // This method is here for future use if needed
    }
    
    /**
     * Ingest manual vote payload
     */
    public CompletableFuture<Boolean> ingestManualVote(String username, String serviceName) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                String url = baseUrl + "/vote-rewards/plugin/ingest";
                JsonObject requestBody = new JsonObject();
                requestBody.addProperty("username", username);
                requestBody.addProperty("minecraft_username", username);
                requestBody.addProperty("serviceName", serviceName);
                requestBody.addProperty("timestamp", System.currentTimeMillis());
                requestBody.addProperty("address", "127.0.0.1");

                String requestBodyString = gson.toJson(requestBody);

                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(url))
                        .timeout(Duration.ofSeconds(10))
                        .header("Content-Type", "application/json")
                        .header("x-plugin-secret", configManager.getApiKey())
                        .POST(HttpRequest.BodyPublishers.ofString(requestBodyString))
                        .build();

                HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

                if (response.statusCode() >= 200 && response.statusCode() < 300) {
                    return true;
                } else {
                    logger.warning("Failed to ingest manual vote. Status: " + response.statusCode() + " Response: " + response.body());
                    return false;
                }
            } catch (Exception e) {
                logger.severe("Exception ingesting manual vote: " + e.getMessage());
                return false;
            }
        });
    }
    
    /**
     * Fetch pending command jobs for this server
     */
    public CompletableFuture<List<CommandJob>> fetchPendingCommands(String serverName) {
        return fetchPendingCommands(serverName, null, null);
    }

    /**
     * Fetch pending command jobs for this server (with explicit online player snapshot)
     * The player snapshot MUST be built on the main thread before calling this.
     */
    public CompletableFuture<List<CommandJob>> fetchPendingCommands(String serverName,
            java.util.List<String> onlinePlayerNames, java.util.List<String> onlinePlayerUuids) {
        CompletableFuture<List<CommandJob>> future = CompletableFuture.supplyAsync(() -> {
            try {
                // Check plugin-level rate limit before hitting the API
                net.bharatmc.sync.BharatSync plugin = net.bharatmc.sync.BharatSync.getInstance();
                if (plugin != null && plugin.isRateLimited()) {
                    if (configManager.isDebugMode()) {
                        logger.info("⏳ fetchPendingCommands skipped — rate limit cooldown active.");
                    }
                    return new ArrayList<>();
                }

                String url = baseUrl + "/pending-commands";
                String apiKey = configManager.getApiKey();
                
                JsonObject requestBody = new JsonObject();
                requestBody.addProperty("server", serverName);

                if (onlinePlayerNames != null && !onlinePlayerNames.isEmpty()) {
                    com.google.gson.JsonArray namesArray = new com.google.gson.JsonArray();
                    for (String name : onlinePlayerNames) namesArray.add(name);
                    requestBody.add("onlinePlayers", namesArray);
                }

                if (onlinePlayerUuids != null && !onlinePlayerUuids.isEmpty()) {
                    com.google.gson.JsonArray uuidsArray = new com.google.gson.JsonArray();
                    for (String uuid : onlinePlayerUuids) uuidsArray.add(uuid);
                    requestBody.add("playerUuids", uuidsArray);
                }
                
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(url))
                        .header("x-api-key", apiKey)
                        .header("Content-Type", "application/json")
                        .POST(HttpRequest.BodyPublishers.ofString(gson.toJson(requestBody)))
                        .timeout(Duration.ofSeconds(15))
                        .build();
                
                HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
                
                if (response.statusCode() == 200) {
                    return parseCommandJobs(response.body());
                } else if (response.statusCode() == 429) {
                    logger.warning("⚠️ Rate limited (429) while fetching commands. API will suppress requests for 60 seconds.");
                    net.bharatmc.sync.BharatSync pluginInstance = net.bharatmc.sync.BharatSync.getInstance();
                    if (pluginInstance != null) {
                        pluginInstance.flagRateLimit();
                    }
                    return new ArrayList<>();
                } else {
                    logger.warning("⚠️ Failed to fetch pending commands. Status: " + response.statusCode());
                    logger.warning("Response: " + response.body());
                    return new ArrayList<>();
                }
                
            } catch (IOException | InterruptedException e) {
                String msg = e.getMessage() != null ? e.getMessage() : e.getClass().getSimpleName();
                logger.severe("❌ Error fetching pending commands: " + msg);
                if (configManager.isDebugMode()) {
                    logger.severe("Stacktrace: " + e.toString());
                }
                return new ArrayList<>();
            }
        });
        
        // Add timeout to the CompletableFuture
        return future.orTimeout(20, java.util.concurrent.TimeUnit.SECONDS)
            .exceptionally(throwable -> {
                Throwable cause = throwable.getCause() != null ? throwable.getCause() : throwable;
                String msg = cause.getMessage() != null ? cause.getMessage() : cause.getClass().getSimpleName();
                logger.warning("⚠️ Timeout or error fetching pending commands: " + msg);
                return new ArrayList<>();
            });
    }

    /**
     * Fetch pending command jobs synchronously.
     * Use this inside an existing async task to avoid spawning extra threads.
     */
    public List<CommandJob> fetchPendingCommandsSync(String serverName) {
        return fetchPendingCommandsSync(serverName, null, null);
    }

    /**
     * Fetch pending command jobs synchronously (with explicit online player snapshot).
     * The player snapshot MUST be built on the main thread before calling this.
     */
    public List<CommandJob> fetchPendingCommandsSync(String serverName,
            java.util.List<String> onlinePlayerNames, java.util.List<String> onlinePlayerUuids) {
        try {
            // Check plugin-level rate limit before hitting the API
            net.bharatmc.sync.BharatSync plugin = net.bharatmc.sync.BharatSync.getInstance();
            if (plugin != null && plugin.isRateLimited()) {
                if (configManager.isDebugMode()) {
                    logger.info("⏳ fetchPendingCommandsSync skipped — rate limit cooldown active.");
                }
                return new ArrayList<>();
            }

            String url = baseUrl + "/pending-commands";
            String apiKey = configManager.getApiKey();

            JsonObject requestBody = new JsonObject();
            requestBody.addProperty("server", serverName);

            if (onlinePlayerNames != null && !onlinePlayerNames.isEmpty()) {
                com.google.gson.JsonArray namesArray = new com.google.gson.JsonArray();
                for (String name : onlinePlayerNames) namesArray.add(name);
                requestBody.add("onlinePlayers", namesArray);
            }

            if (onlinePlayerUuids != null && !onlinePlayerUuids.isEmpty()) {
                com.google.gson.JsonArray uuidsArray = new com.google.gson.JsonArray();
                for (String uuid : onlinePlayerUuids) uuidsArray.add(uuid);
                requestBody.add("playerUuids", uuidsArray);
            }

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("x-api-key", apiKey)
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(gson.toJson(requestBody)))
                    .timeout(Duration.ofSeconds(15))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                return parseCommandJobs(response.body());
            }

            if (response.statusCode() == 429) {
                logger.warning("⚠️ Failed to fetch pending commands. Status: 429 (Rate Limited)");
                net.bharatmc.sync.BharatSync pluginInstance = net.bharatmc.sync.BharatSync.getInstance();
                if (pluginInstance != null) {
                    pluginInstance.flagRateLimit();
                }
                return new ArrayList<>();
            }

            logger.warning("⚠️ Failed to fetch pending commands. Status: " + response.statusCode());
            logger.warning("Response: " + response.body());
            return new ArrayList<>();
        } catch (IOException | InterruptedException e) {
            String msg = e.getMessage() != null ? e.getMessage() : e.getClass().getSimpleName();
            logger.severe("❌ Error fetching pending commands: " + msg);
            if (configManager.isDebugMode()) {
                logger.severe("Stacktrace: " + e.toString());
            }
            return new ArrayList<>();
        }
    }
    
    /**
     * Update command job status (Async)
     * Uses PATCH /commands/:id - the correct plugin-accessible route.
     * @return a future that completes with true if update succeeded
     */
    public CompletableFuture<Boolean> updateCommandStatus(String commandId, String status, String errorMessage) {
        try {
            // Use the correct PATCH /commands/:id endpoint (registered in commandJobRoutes.ts)
            String url = baseUrl + "/commands/" + commandId;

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
                        logger.severe("❌ FAILED to update command " + commandId + " status to " + status);
                        logger.severe("❌ HTTP Status: " + response.statusCode());
                        logger.severe("❌ Response Body: " + response.body());
                        logger.severe("❌ Request URL: " + url);
                        return false;
                    }
                })
                .exceptionally(throwable -> {
                    logger.severe("❌ Error updating command status: " + throwable.getMessage());
                    if (configManager.isDebugMode()) {
                        logger.severe("Stacktrace: " + throwable.toString());
                    }
                    return false;
                });
        } catch (Exception e) {
            logger.severe("❌ Fatal error in updateCommandStatus: " + e.getMessage());
            if (configManager.isDebugMode()) {
                logger.severe("Stacktrace: " + e.toString());
            }
            return CompletableFuture.completedFuture(false);
        }
    }
    
    /**
     * Parse command jobs from JSON response
     */
    private List<CommandJob> parseCommandJobs(String jsonResponse) {
        List<CommandJob> jobs = new ArrayList<>();
        
        if (jsonResponse == null || jsonResponse.trim().isEmpty()) {
            logger.warning("⚠️ Empty or null JSON response received");
            return jobs;
        }
        
        try {
            JsonArray jsonArray = gson.fromJson(jsonResponse, JsonArray.class);
            
            if (jsonArray == null) {
                logger.warning("⚠️ Failed to parse JSON array from response");
                return jobs;
            }
            
            for (JsonElement element : jsonArray) {
                if (element == null || !element.isJsonObject()) {
                    logger.warning("⚠️ Skipping invalid JSON element");
                    continue;
                }
                
                JsonObject jobJson = element.getAsJsonObject();
                // Extract field values safely, handling JsonNull
                String id = (!jobJson.has("id") || jobJson.get("id").isJsonNull()) ? null : jobJson.get("id").getAsString();
                String server = (!jobJson.has("server") || jobJson.get("server").isJsonNull()) ? null : jobJson.get("server").getAsString();
                String status = (!jobJson.has("status") || jobJson.get("status").isJsonNull()) ? null : jobJson.get("status").getAsString();
                
                String username = null;
                if (jobJson.has("minecraft_username") && !jobJson.get("minecraft_username").isJsonNull()) {
                    username = jobJson.get("minecraft_username").getAsString();
                } else if (jobJson.has("player") && !jobJson.get("player").isJsonNull()) {
                    username = jobJson.get("player").getAsString();
                }

                String command = null;
                if (jobJson.has("execute_command") && !jobJson.get("execute_command").isJsonNull()) {
                    command = jobJson.get("execute_command").getAsString();
                } else if (jobJson.has("command") && !jobJson.get("command").isJsonNull()) {
                    command = jobJson.get("command").getAsString();
                }

                String source = (!jobJson.has("source") || jobJson.get("source").isJsonNull()) ? null : jobJson.get("source").getAsString();

                // Validation
                boolean isGlobalCommand = source != null && (source.equals("system_reminder") || source.equals("announcement") || source.equals("voteparty"));
                if (id == null || server == null || command == null || status == null || (username == null && !isGlobalCommand)) {
                    logger.warning("⚠️ Skipping job with missing required fields: ID=" + id + ", Username=" + username + ", Server=" + server + ", Source=" + source);
                    continue;
                }

                String metadata = null;
                if (jobJson.has("metadata") && !jobJson.get("metadata").isJsonNull()) {
                    JsonElement metaEl = jobJson.get("metadata");
                    if (metaEl.isJsonPrimitive()) {
                        try { metadata = metaEl.getAsString(); } catch (Exception ignored) { metadata = gson.toJson(metaEl); }
                    } else {
                        metadata = gson.toJson(metaEl);
                    }
                }
                
                String packageName = null;
                if (jobJson.has("package_name") && !jobJson.get("package_name").isJsonNull()) {
                    packageName = jobJson.get("package_name").getAsString();
                } else if (jobJson.has("packageName") && !jobJson.get("packageName").isJsonNull()) {
                    packageName = jobJson.get("packageName").getAsString();
                }
                
                String amount = null;
                if (jobJson.has("amount") && !jobJson.get("amount").isJsonNull()) {
                    if (jobJson.get("amount").isJsonPrimitive()) {
                        amount = jobJson.get("amount").getAsString();
                    } else if (jobJson.get("amount").isJsonObject() && jobJson.get("amount").getAsJsonObject().has("value")) {
                        amount = jobJson.get("amount").getAsJsonObject().get("value").getAsString();
                    }
                }
                
                String orderId = null;
                if (jobJson.has("order_id") && !jobJson.get("order_id").isJsonNull()) {
                    orderId = jobJson.get("order_id").getAsString();
                }
                
                CommandJob job = new CommandJob(
                        id,
                        username,
                        server,
                        command,
                        status,
                        packageName,
                        metadata != null ? metadata : (amount != null ? "amount:" + amount : null),
                        orderId
                );
                
                if (source != null) {
                    job.setSource(source);
                }
                
                jobs.add(job);
            }
            
            if (configManager.isDebugMode()) {
                logger.info("📋 Parsed " + jobs.size() + " command jobs");
            }
            
        } catch (Exception e) {
            logger.severe("❌ Error parsing command jobs: " + e.getMessage());
            if (configManager.isDebugMode()) {
                logger.severe("Stacktrace: " + e.toString());
            }
        }
        
        return jobs;
    }
    
    /**
     * Test API connection
     */
    public boolean testConnection() {
        try {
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
            logger.severe("❌ API connection test failed: " + e.getMessage());
            return false;
        }
    }
    /**
     * Fetch vote count for a specific player
     */
        /**
     * Fetch player daily vote status
     */
    public CompletableFuture<JsonObject> fetchPlayerDailyStatus(String username) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                String url = baseUrl + "/vote-rewards/plugin/player/" + username + "/daily-status";
                String apiKey = configManager.getApiKey();
                
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(url))
                        .header("x-api-key", apiKey)
                        .header("Content-Type", "application/json")
                        .GET()
                        .timeout(Duration.ofSeconds(10))
                        .build();
                
                HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
                
                if (response.statusCode() == 200) {
                    JsonObject jsonObject = gson.fromJson(response.body(), JsonObject.class);
                    if (jsonObject.has("success") && jsonObject.get("success").getAsBoolean()) {
                        return jsonObject.getAsJsonObject("data");
                    }
                }
            } catch (Exception e) {
                logger.warning("s,? Error fetching player daily status: " + e.getMessage());
            }
            return null;
        });
    }

    public CompletableFuture<Integer> fetchPlayerVotes(String username) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                String url = baseUrl + "/vote-rewards/player/" + username + "/votes";
                String apiKey = configManager.getApiKey();
                
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(url))
                        .header("x-api-key", apiKey)
                        .header("Content-Type", "application/json")
                        .GET()
                        .timeout(Duration.ofSeconds(10))
                        .build();
                
                HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
                
                if (response.statusCode() == 200) {
                    JsonObject jsonObject = gson.fromJson(response.body(), JsonObject.class);
                    if (jsonObject.has("success") && jsonObject.get("success").getAsBoolean()) {
                        JsonObject data = jsonObject.getAsJsonObject("data");
                        return data.get("votes").getAsInt();
                    }
                }
                return 0;
            } catch (IOException | InterruptedException e) {
                logger.warning("⚠️ Error fetching player votes: " + e.getMessage());
                return 0;
            }
        }).orTimeout(12, java.util.concurrent.TimeUnit.SECONDS)
          .exceptionally(throwable -> {
              logger.warning("⚠️ Timeout or error fetching player votes: " + throwable.getMessage());
              return 0;
          });
    }
}


