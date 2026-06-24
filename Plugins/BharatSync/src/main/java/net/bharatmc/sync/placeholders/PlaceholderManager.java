package net.bharatmc.sync.placeholders;

import net.bharatmc.sync.BharatSync;
import net.bharatmc.sync.exceptions.ApiException;
import net.bharatmc.sync.http.BMCCoinApiClient;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Centralized Placeholder Manager
 * Handles all placeholder replacements throughout the plugin
 */
public class PlaceholderManager {
    
    private final BharatSync plugin;
    private final BMCCoinApiClient apiClient;
    private final Map<String, CachedData> cache = new ConcurrentHashMap<>();
    private final long CACHE_DURATION = 30000;       // 30 seconds for successful data
    private final long ERROR_BACKOFF_DURATION = 30000; // 30 seconds backoff on failure
    private static final String ERROR_SENTINEL = "__ERROR__"; // Cached failure marker
    private final Map<String, String> contextPlaceholders = new ConcurrentHashMap<>();
    
    public PlaceholderManager(BharatSync plugin) {
        this.plugin = plugin;
        this.apiClient = new BMCCoinApiClient(plugin.getConfigManager(), plugin.getHttpClient(), plugin.getLogger());
    }
    
    /**
     * Replace all placeholders in a message
     */
    public String replacePlaceholders(String message, Player player) {
        if (message == null || player == null) {
            return message;
        }
        
        String result = message;
        
        // Basic player placeholders
        result = result.replace("%player%", player.getName());
        result = result.replace("%player_name%", player.getName());
        result = result.replace("%player_display%", player.getDisplayName());
        result = result.replace("%bmc_player%", player.getName());
        
        // Server placeholders
        result = result.replace("%server%", plugin.getConfigManager().getServerName());
        result = result.replace("%bmc_server%", plugin.getConfigManager().getServerName());
        result = result.replace("%bmc_api_url%", plugin.getConfigManager().getApiUrl());
        
        // Time placeholders
        SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        result = result.replace("%time%", timeFormat.format(new Date()));
        result = result.replace("%date%", dateFormat.format(new Date()));
        
        // Player count placeholders
        result = result.replace("%online%", String.valueOf(Bukkit.getOnlinePlayers().size()));
        result = result.replace("%max%", String.valueOf(Bukkit.getMaxPlayers()));
        result = result.replace("%bmc_player_count%", String.valueOf(Bukkit.getOnlinePlayers().size()));
        
        // Plugin version
        result = result.replace("%bmc_version%", plugin.getDescription().getVersion());
        
        // Random number
        result = result.replace("%random%", String.valueOf(new Random().nextInt(100) + 1));
        
        // BMC specific placeholders
        result = replaceBMCPlaceholders(result, player);
        
        return result;
    }
    
    /**
     * Replace BMC-specific placeholders
     */
    private String replaceBMCPlaceholders(String message, Player player) {
        String result = message;
        
        // BMC coins balance
        if (result.contains("%bmc_coins%") || result.contains("%bmc_balance%")) {
            String balance = getPlayerBalance(player.getName());
            result = result.replace("%bmc_coins%", balance);
            result = result.replace("%bmc_balance%", balance);
        }
        
        // BMC coins with alternative syntax
        if (result.contains("%bmc_coins_coins%") || result.contains("%bmc_coins_balance%") || result.contains("%bmc_coins_amount%")) {
            String balance = getPlayerBalance(player.getName());
            result = result.replace("%bmc_coins_coins%", balance);
            result = result.replace("%bmc_coins_balance%", balance);
            result = result.replace("%bmc_coins_amount%", balance);
        }
        
        // BMC packages (plural)
        if (result.contains("%bmc_packages%")) {
            String packages = getPlayerPackages(player.getName());
            result = result.replace("%bmc_packages%", packages);
        }
        
        // BMC package (singular) - placeholder for current package context
        if (result.contains("%bmc_package%")) {
            String packageName = contextPlaceholders.getOrDefault("bmc_package", "Unknown Package");
            result = result.replace("%bmc_package%", packageName);
        }
        
        // BMC error placeholder
        if (result.contains("%bmc_error%")) {
            String errorMessage = contextPlaceholders.getOrDefault("bmc_error", "Unknown Error");
            result = result.replace("%bmc_error%", errorMessage);
        }
        
        // BMC rank
        if (result.contains("%bmc_rank%")) {
            String rank = getPlayerRank(player.getName());
            result = result.replace("%bmc_rank%", rank);
        }
        
        // BMC total players
        if (result.contains("%bmc_total_players%")) {
            String totalPlayers = getTotalPlayersWithCoins();
            result = result.replace("%bmc_total_players%", totalPlayers);
        }
        
        // BMC server total
        if (result.contains("%bmc_server_total%")) {
            String serverTotal = getServerTotalCoins();
            result = result.replace("%bmc_server_total%", serverTotal);
        }
        
        return result;
    }
    
    /**
     * Get player balance with caching (Async Non-Blocking)
     */
    private String getPlayerBalance(String playerName) {
        if (plugin.isRateLimited()) {
            return "0";
        }

        String cacheKey = "balance_" + playerName.toLowerCase();
        CachedData cached = cache.get(cacheKey);

        if (cached != null) {
            long age = System.currentTimeMillis() - cached.timestamp;
            long maxAge = ERROR_SENTINEL.equals(cached.value) ? ERROR_BACKOFF_DURATION : CACHE_DURATION;
            if (age < maxAge) {
                return ERROR_SENTINEL.equals(cached.value) ? "0" : cached.value;
            }
        }

        // Return immediately to not block main thread, fetch asynchronously
        String pmDetectedType = (playerName.startsWith(".") || playerName.startsWith("*")) ? "Bedrock" : "Java";
        apiClient.getAsync("/coins/balance/" + playerName + "?playerType=" + pmDetectedType)
            .thenAccept(response -> {
                try {
                    if (response != null && response.contains("\"success\":true")) {
                        JsonObject json = new JsonParser().parse(response).getAsJsonObject();
                        if (json != null && json.has("data")) {
                            JsonObject data = json.getAsJsonObject("data");
                            if (data.has("balance")) {
                                double balance = data.get("balance").getAsDouble();
                                String balanceStr = String.valueOf((int) Math.round(balance));
                                cache.put(cacheKey, new CachedData(balanceStr, System.currentTimeMillis()));
                                return;
                            }
                        }
                    }
                    cache.put(cacheKey, new CachedData(ERROR_SENTINEL, System.currentTimeMillis()));
                } catch (Exception e) {
                    cache.put(cacheKey, new CachedData(ERROR_SENTINEL, System.currentTimeMillis()));
                }
            }).exceptionally(e -> {
                cache.put(cacheKey, new CachedData(ERROR_SENTINEL, System.currentTimeMillis()));
                return null;
            });

        return cached != null && !ERROR_SENTINEL.equals(cached.value) ? cached.value : "0";
    }
    
    /**
     * Get player packages (Async Non-Blocking)
     */
    private String getPlayerPackages(String playerName) {
        if (plugin.isRateLimited()) {
            return "None";
        }

        String cacheKey = "packages_" + playerName.toLowerCase();
        CachedData cached = getCachedData(cacheKey);
        
        if (cached != null) {
            return cached.value;
        }
        
        apiClient.getAsync("/orders/player/" + playerName + "?status=Completed")
            .thenAccept(response -> {
                try {
                    if (response != null && response.contains("\"success\":true")) {
                        JsonObject json = new JsonParser().parse(response).getAsJsonObject();
                        if (json != null && json.has("data") && json.get("data").isJsonArray() && json.get("data").getAsJsonArray().size() > 0) {
                            StringBuilder packages = new StringBuilder();
                            for (JsonElement item : json.get("data").getAsJsonArray()) {
                                if (item.isJsonObject() && item.getAsJsonObject().has("packageName")) {
                                    packages.append(item.getAsJsonObject().get("packageName").getAsString()).append(", ");
                                }
                            }
                            if (packages.length() > 0) {
                                packages.setLength(packages.length() - 2);
                                cache.put(cacheKey, new CachedData(packages.toString(), System.currentTimeMillis()));
                                return;
                            }
                        }
                    }
                    cache.put(cacheKey, new CachedData("None", System.currentTimeMillis()));
                } catch (Exception e) {
                    cache.put(cacheKey, new CachedData("None", System.currentTimeMillis()));
                }
            }).exceptionally(e -> {
                cache.put(cacheKey, new CachedData("None", System.currentTimeMillis()));
                return null;
            });
            
        return cached != null ? cached.value : "None";
    }
    
    /**
     * Get player rank (Async Non-Blocking)
     */
    private String getPlayerRank(String playerName) {
        String cacheKey = "rank_" + playerName.toLowerCase();
        CachedData cached = getCachedData(cacheKey);
        
        if (cached != null) {
            return cached.value;
        }
        
        apiClient.getAsync("/leaderboards/player/" + playerName + "/stats")
            .thenAccept(response -> {
                try {
                    if (response != null && response.contains("\"success\":true")) {
                        JsonObject json = new JsonParser().parse(response).getAsJsonObject();
                        if (json != null && json.has("data") && json.get("data").isJsonObject()) {
                            JsonObject data = json.getAsJsonObject("data");
                            int rank = data.has("coin_rank") ? data.get("coin_rank").getAsInt() : 
                                       (data.has("donor_rank") ? data.get("donor_rank").getAsInt() : 0);
                            cache.put(cacheKey, new CachedData(String.valueOf(rank), System.currentTimeMillis()));
                            return;
                        }
                    }
                    cache.put(cacheKey, new CachedData("0", System.currentTimeMillis()));
                } catch (Exception e) {
                    cache.put(cacheKey, new CachedData("0", System.currentTimeMillis()));
                }
            }).exceptionally(e -> {
                cache.put(cacheKey, new CachedData("0", System.currentTimeMillis()));
                return null;
            });
            
        return cached != null ? cached.value : "0";
    }
    
    /**
     * Get total players with coins (Async Non-Blocking)
     */
    private String getTotalPlayersWithCoins() {
        String cacheKey = "total_players_coins";
        CachedData cached = getCachedData(cacheKey);
        
        if (cached != null) {
            return cached.value;
        }
        
        apiClient.getAsync("/leaderboards/server/stats")
            .thenAccept(response -> {
                try {
                    if (response != null && response.contains("\"success\":true")) {
                        JsonObject json = new JsonParser().parse(response).getAsJsonObject();
                        if (json != null && json.has("data") && json.get("data").isJsonObject()) {
                            JsonObject data = json.getAsJsonObject("data");
                            if (data.has("registered_players")) {
                                cache.put(cacheKey, new CachedData(String.valueOf(data.get("registered_players").getAsInt()), System.currentTimeMillis()));
                                return;
                            }
                        }
                    }
                    cache.put(cacheKey, new CachedData("0", System.currentTimeMillis()));
                } catch (Exception e) {
                    cache.put(cacheKey, new CachedData("0", System.currentTimeMillis()));
                }
            }).exceptionally(e -> {
                cache.put(cacheKey, new CachedData("0", System.currentTimeMillis()));
                return null;
            });
            
        return cached != null ? cached.value : "0";
    }
    
    /**
     * Get server total coins (Async Non-Blocking)
     */
    private String getServerTotalCoins() {
        String cacheKey = "server_total_coins";
        CachedData cached = getCachedData(cacheKey);
        
        if (cached != null) {
            return cached.value;
        }
        
        apiClient.getAsync("/leaderboards/server/stats")
            .thenAccept(response -> {
                try {
                    if (response != null && response.contains("\"success\":true")) {
                        JsonObject json = new JsonParser().parse(response).getAsJsonObject();
                        if (json != null && json.has("data") && json.get("data").isJsonObject()) {
                            JsonObject data = json.getAsJsonObject("data");
                            if (data.has("total_coins")) {
                                cache.put(cacheKey, new CachedData(String.valueOf(data.get("total_coins").getAsLong()), System.currentTimeMillis()));
                                return;
                            }
                        }
                    }
                    cache.put(cacheKey, new CachedData("0", System.currentTimeMillis()));
                } catch (Exception e) {
                    cache.put(cacheKey, new CachedData("0", System.currentTimeMillis()));
                }
            }).exceptionally(e -> {
                cache.put(cacheKey, new CachedData("0", System.currentTimeMillis()));
                return null;
            });
            
        return cached != null ? cached.value : "0";
    }
    
    /**
     * Get cached data
     */
    private CachedData getCachedData(String key) {
        CachedData cached = cache.get(key);
        if (cached != null && (System.currentTimeMillis() - cached.timestamp) < CACHE_DURATION) {
            return cached;
        }
        return null;
    }
    
    /**
     * Clear cache
     */
    /**
     * Clear cache for a specific player (used after balance changes)
     */
    public void clearCacheForPlayer(String playerName) {
        if (playerName == null) return;
        String lowerName = playerName.toLowerCase();
        cache.entrySet().removeIf(entry -> entry.getKey().toLowerCase().contains(lowerName));
        // Log removed
    }
    
    public void clearCache() {
        cache.clear();
    }
    
    /**
     * Set a context placeholder value
     */
    public void setContextPlaceholder(String key, String value) {
        contextPlaceholders.put(key, value);
    }
    
    /**
     * Clear a context placeholder
     */
    public void clearContextPlaceholder(String key) {
        contextPlaceholders.remove(key);
    }
    
    /**
     * Clear all context placeholders
     */
    public void clearAllContextPlaceholders() {
        contextPlaceholders.clear();
    }
    
    /**
     * Cached data class
     */
    private static class CachedData {
        final String value;
        final long timestamp;
        
        CachedData(String value, long timestamp) {
            this.value = value;
            this.timestamp = timestamp;
        }
    }
}
