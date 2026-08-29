package net.bharatmc.sync.http;

import net.bharatmc.sync.config.ConfigManager;
import net.bharatmc.sync.exceptions.ApiException;
import net.bharatmc.sync.exceptions.InsufficientBalanceException;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.logging.Logger;

/**
 * BMC Coin API Client
 * Handles HTTP requests for BMC coin operations
 */
public class BMCCoinApiClient {
    
    private final ConfigManager configManager;
    private final HttpClient httpClient;
    private final Gson gson;
    private final Logger logger;
    
    public BMCCoinApiClient(ConfigManager configManager, HttpClient httpClient, Logger logger) {
        this.configManager = configManager;
        this.logger = logger;
        this.httpClient = httpClient;
        
        this.gson = new Gson();
    }
    
    /**
     * Helper to robustly encode player name in an endpoint that may contain query params.
     */
    private String robustlyEncodeEndpoint(String endpoint) {
        if (!endpoint.contains("/players/") && !endpoint.contains("/balance/")) {
            return endpoint;
        }

        try {
            // Find start of query params
            int queryIdx = endpoint.indexOf("?");
            String path = (queryIdx != -1) ? endpoint.substring(0, queryIdx) : endpoint;
            String query = (queryIdx != -1) ? endpoint.substring(queryIdx) : "";

            String[] parts = path.split("/");
            if (parts.length > 0) {
                String lastPart = parts[parts.length - 1];
                // Check if this is likely a player name (not an ID or other endpoint)
                if (!lastPart.isEmpty() && !lastPart.equals("register") && !lastPart.equals("status") 
                    && !lastPart.equals("top") && !lastPart.equals("stats") && !lastPart.equals("prefix") && !lastPart.equals("rank")) {
                    
                    // URL encode the player name
                    String encodedName = URLEncoder.encode(lastPart, StandardCharsets.UTF_8);
                    parts[parts.length - 1] = encodedName;
                    
                    // Rebuild path
                    StringBuilder newPath = new StringBuilder();
                    for (String part : parts) {
                        if (!part.isEmpty()) {
                            newPath.append("/").append(part);
                        }
                    }
                    if (path.endsWith("/")) newPath.append("/");
                    return newPath.toString() + query;
                }
            }
        } catch (Exception e) {
            // Fallback to original if anything fails
        }
        return endpoint;
    }

    /**
     * Make GET request to BMC coin API
     */
    public String get(String endpoint) throws IOException, InterruptedException, ApiException {
        net.bharatmc.sync.BharatSync plugin = net.bharatmc.sync.BharatSync.getInstance();
        if (plugin != null && plugin.isRateLimited()) {
            if (configManager.isDebugMode()) {
                logger.info("⏳ GET " + endpoint + " skipped — rate limit cooldown active.");
            }
            throw new ApiException(429, "Rate limit cooldown active.");
        }

        // Ensure endpoint starts with / and base URL doesn't end with /
        String baseUrl = configManager.getApiUrl();
        if (baseUrl.endsWith("/")) {
            baseUrl = baseUrl.substring(0, baseUrl.length() - 1);
        }
        if (!endpoint.startsWith("/")) {
            endpoint = "/" + endpoint;
        }
        
        // Robustly encode player names
        endpoint = robustlyEncodeEndpoint(endpoint);
        
        String url = baseUrl + endpoint;
        String apiKey = configManager.getApiKey();
        
        // Check if this is a player status request for a Bedrock player
        boolean isPlayerStatus = endpoint.contains("/players/status/");
        boolean isBedrockPlayer = false;
        
        if (isPlayerStatus) {
            String[] parts = endpoint.split("/");
            if (parts.length > 0) {
                String playerName = parts[parts.length - 1];
                if (playerName.contains("?")) playerName = playerName.substring(0, playerName.indexOf("?"));
                isBedrockPlayer = playerName.startsWith(".");
            }
        }
        
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("x-api-key", apiKey)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .GET()
                .timeout(Duration.ofSeconds(15))
                .build();
        
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        
        if (response.statusCode() == 200) {
            return response.body();
        } else {
            handleErrorResponse(response.statusCode(), response.body(), "GET", endpoint);
            return null;
        }
    }
    
    /**
     * Make GET request to BMC coin API asynchronously
     */
    public CompletableFuture<String> getAsync(String endpoint) {
        net.bharatmc.sync.BharatSync plugin = net.bharatmc.sync.BharatSync.getInstance();
        if (plugin != null && plugin.isRateLimited()) {
            if (configManager.isDebugMode()) {
                logger.info("⏳ GET (Async) " + endpoint + " skipped — rate limit cooldown active.");
            }
            return CompletableFuture.completedFuture(null);
        }

        String baseUrl = configManager.getApiUrl();
        if (baseUrl.endsWith("/")) {
            baseUrl = baseUrl.substring(0, baseUrl.length() - 1);
        }
        
        final String finalEndpoint = endpoint.startsWith("/") ? endpoint : "/" + endpoint;
        String finalProcessedEndpoint = robustlyEncodeEndpoint(finalEndpoint);
        
        String url = baseUrl + finalProcessedEndpoint;
        String apiKey = configManager.getApiKey();
        
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("x-api-key", apiKey)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .GET()
                .timeout(Duration.ofSeconds(15))
                .build();
        
        return httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(response -> {
                    if (response.statusCode() == 200) {
                        return response.body();
                    } else {
                        try {
                            handleErrorResponse(response.statusCode(), response.body(), "GET", finalEndpoint);
                        } catch (ApiException e) {
                            throw new RuntimeException(e);
                        }
                        return null;
                    }
                });
    }
    
    /**
     * Make POST request to BMC coin API
     */
    public String post(String endpoint, String requestBody) throws IOException, InterruptedException, ApiException {
        net.bharatmc.sync.BharatSync plugin = net.bharatmc.sync.BharatSync.getInstance();
        if (plugin != null && plugin.isRateLimited()) {
            if (configManager.isDebugMode()) {
                logger.info("⏳ POST " + endpoint + " skipped — rate limit cooldown active.");
            }
            throw new ApiException(429, "Rate limit cooldown active.");
        }

        String baseUrl = configManager.getApiUrl();
        if (baseUrl.endsWith("/")) {
            baseUrl = baseUrl.substring(0, baseUrl.length() - 1);
        }
        if (!endpoint.startsWith("/")) {
            endpoint = "/" + endpoint;
        }
        
        endpoint = robustlyEncodeEndpoint(endpoint);
        
        String url = baseUrl + endpoint;
        String apiKey = configManager.getApiKey();
        
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("x-api-key", apiKey)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                .timeout(Duration.ofSeconds(15))
                .build();
        
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        
        if (response.statusCode() == 200 || response.statusCode() == 201) {
            return response.body();
        } else {
            handleErrorResponse(response.statusCode(), response.body(), "POST", endpoint);
            return null;
        }
    }
    
    /**
     * Make POST request to BMC coin API asynchronously
     */
    public CompletableFuture<String> postAsync(String endpoint, String requestBody) {
        net.bharatmc.sync.BharatSync plugin = net.bharatmc.sync.BharatSync.getInstance();
        if (plugin != null && plugin.isRateLimited()) {
            if (configManager.isDebugMode()) {
                logger.info("⏳ POST (Async) " + endpoint + " skipped — rate limit cooldown active.");
            }
            return CompletableFuture.completedFuture(null);
        }

        String baseUrl = configManager.getApiUrl();
        if (baseUrl.endsWith("/")) {
            baseUrl = baseUrl.substring(0, baseUrl.length() - 1);
        }
        
        final String finalEndpoint = endpoint.startsWith("/") ? endpoint : "/" + endpoint;
        String finalProcessedEndpoint = robustlyEncodeEndpoint(finalEndpoint);
        
        String url = baseUrl + finalProcessedEndpoint;
        String apiKey = configManager.getApiKey();
        
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("x-api-key", apiKey)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                .timeout(Duration.ofSeconds(15))
                .build();
        
        return httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(response -> {
                    if (response.statusCode() == 200 || response.statusCode() == 201) {
                        return response.body();
                    } else {
                        try {
                            handleErrorResponse(response.statusCode(), response.body(), "POST", finalEndpoint);
                        } catch (ApiException e) {
                            throw new RuntimeException(e);
                        }
                        return null;
                    }
                });
    }
    
    /**
     * Test API connection
     */
    public boolean testConnection() {
        try {
            String response = get("/health");
            return response != null && response.contains("running");
        } catch (Exception e) {
            logger.warning("API connection test failed: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Handle error responses from the API
     */
    private void handleErrorResponse(int statusCode, String responseBody, String method, String endpoint) throws ApiException {
        try {
            if (statusCode == 429) {
                net.bharatmc.sync.BharatSync pluginInstance = net.bharatmc.sync.BharatSync.getInstance();
                if (pluginInstance != null) {
                    pluginInstance.flagRateLimit();
                }
            }
            JsonObject json = new JsonParser().parse(responseBody).getAsJsonObject();
            String message = json.has("message") ? json.get("message").getAsString() : "Unknown error";
            JsonObject errorData = json.has("data") ? json.getAsJsonObject("data") : null;
            
            if (statusCode == 400 && message.toLowerCase().contains("insufficient balance")) {
                if (errorData != null && errorData.has("currentBalance") && errorData.has("requestedAmount")) {
                    double currentBalance = errorData.get("currentBalance").getAsDouble();
                    double requestedAmount = errorData.get("requestedAmount").getAsDouble();
                    String playerName = errorData.has("playerName") ? errorData.get("playerName").getAsString() : "Unknown";
                    throw new InsufficientBalanceException(playerName, currentBalance, requestedAmount);
                }
            }
            
            throw new ApiException(statusCode, message, errorData);
            
        } catch (ApiException e) {
            throw e;
        } catch (Exception e) {
            throw new ApiException(statusCode, "HTTP " + statusCode + ": " + responseBody);
        }
    }
}
