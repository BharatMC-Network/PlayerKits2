package com.sryel.bharatcore.store.wallet;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sryel.bharatcore.BharatCore;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;

/**
 * High-performance Async HTTP Client for BMC Coin operations & Webstore balance checking.
 */
public class BMCCoinApiClient {

    private final BharatCore plugin;
    private final HttpClient httpClient;

    public BMCCoinApiClient(BharatCore plugin, HttpClient httpClient) {
        this.plugin = plugin;
        this.httpClient = httpClient;
    }

    private String getBaseUrl() {
        String baseUrl = plugin.getConfig().getString("modules.store.api.url", "http://127.0.0.1:3000");
        if (baseUrl.endsWith("/")) {
            return baseUrl.substring(0, baseUrl.length() - 1);
        }
        return baseUrl;
    }

    private String getApiKey() {
        return plugin.getConfig().getString("modules.store.api.key", "BHARATMC_SECRET_KEY");
    }

    public CompletableFuture<JsonObject> getPlayerBalance(String playerName) {
        String encoded = URLEncoder.encode(playerName, StandardCharsets.UTF_8);
        String endpoint = getBaseUrl() + "/api/coins/balance/" + encoded;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(endpoint))
                .header("x-api-key", getApiKey())
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .GET()
                .timeout(Duration.ofSeconds(10))
                .build();

        return httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(res -> {
                    if (res.statusCode() == 200) {
                        return JsonParser.parseString(res.body()).getAsJsonObject();
                    }
                    return null;
                });
    }

    public CompletableFuture<JsonObject> transferCoins(String senderName, String targetName, double amount) {
        String endpoint = getBaseUrl() + "/api/coins/transfer";

        JsonObject payload = new JsonObject();
        payload.addProperty("sender", senderName);
        payload.addProperty("recipient", targetName);
        payload.addProperty("amount", amount);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(endpoint))
                .header("x-api-key", getApiKey())
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(payload.toString()))
                .timeout(Duration.ofSeconds(10))
                .build();

        return httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(res -> {
                    try {
                        return JsonParser.parseString(res.body()).getAsJsonObject();
                    } catch (Exception e) {
                        return null;
                    }
                });
    }

    public CompletableFuture<JsonObject> modifyCoins(String action, String targetName, double amount, String reason) {
        // action = give, take, set
        String endpoint = getBaseUrl() + "/api/coins/" + action;

        JsonObject payload = new JsonObject();
        payload.addProperty("player", targetName);
        payload.addProperty("amount", amount);
        payload.addProperty("reason", reason);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(endpoint))
                .header("x-api-key", getApiKey())
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(payload.toString()))
                .timeout(Duration.ofSeconds(10))
                .build();

        return httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(res -> {
                    try {
                        return JsonParser.parseString(res.body()).getAsJsonObject();
                    } catch (Exception e) {
                        return null;
                    }
                });
    }
}
