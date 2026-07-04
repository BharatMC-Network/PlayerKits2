package net.bharatmc.sync.placeholders;

import net.bharatmc.sync.BharatSync;
import net.bharatmc.sync.http.BMCCoinApiClient;
import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

/**
 * Comprehensive Placeholder Expansion
 * Handles ALL placeholders used throughout the plugin
 */
public class ComprehensivePlaceholderExpansion extends PlaceholderExpansion {

    private final BharatSync plugin;
    private final BMCCoinApiClient apiClient;
    private final Map<String, Boolean> currentlyRefreshing = new ConcurrentHashMap<>();
    private final Cache<String, CachedData> cache;
    private long getCacheDuration() {
        // Read balance-cache-time from coins.yml (in seconds), convert to ms
        int seconds = plugin.getConfigManager().getBalanceCacheTime();
        return Math.max(seconds, 1) * 1000L; // min 1 second
    }
    
    private volatile String latestDonorName = "Unknown";
    private volatile String latestDonorPackage = "Unknown";
    private volatile String latestDonorAmount = "0";
    private volatile String latestDonorCurrency = "USD";
    private volatile String latestDonorServer = "global";

    public ComprehensivePlaceholderExpansion(BharatSync plugin) {
        this.plugin = plugin;
        this.apiClient = new BMCCoinApiClient(plugin.getConfigManager(), plugin.getHttpClient(), plugin.getLogger());
        
        // Initialize Caffeine Cache with automatic expiration
        this.cache = Caffeine.newBuilder()
                .expireAfterWrite(24, TimeUnit.HOURS) // Memory leak protection / 24 hours TTL fallback
                .maximumSize(5000) // Prevent memory exhaustion
                .build();
    }

    @Override
    public String getIdentifier() {
        return "bmc";
    }

    @Override
    public String getAuthor() {
        return "BharatMC";
    }

    @Override
    public String getVersion() {
        return plugin.getDescription().getVersion();
    }

    @Override
    public boolean persist() {
        return true;
    }

    @Override
    public String onPlaceholderRequest(org.bukkit.entity.Player player, String params) {
        return onRequest((org.bukkit.OfflinePlayer) player, params);
    }

    @Override
    public String onRequest(org.bukkit.OfflinePlayer player, String params) {
        if (player == null) {
            return "";
        }

        String playerName = player.getName();

        // Basic player placeholders
        if (params.equals("player") || params.equals("player_name")) {
            return playerName;
        }

        if (params.equals("player_display")) {
            return player instanceof org.bukkit.entity.Player ? ((org.bukkit.entity.Player) player).getDisplayName() : player.getName();
        }

        // Server placeholders
        if (params.equals("server")) {
            return plugin.getConfigManager().getServerName();
        }

        if (params.equals("api_url")) {
            return plugin.getConfigManager().getApiUrl();
        }

        // Time placeholders
        if (params.equals("time")) {
            SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");
            return timeFormat.format(new Date());
        }

        if (params.equals("date")) {
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            return dateFormat.format(new Date());
        }

        // Player count placeholders
        if (params.equals("online")) {
            return String.valueOf(Bukkit.getOnlinePlayers().size());
        }

        if (params.equals("max")) {
            return String.valueOf(Bukkit.getMaxPlayers());
        }

        if (params.equals("player_count")) {
            return String.valueOf(Bukkit.getOnlinePlayers().size());
        }

        // Plugin version
        if (params.equals("version")) {
            return plugin.getDescription().getVersion();
        }

        // Random number
        if (params.equals("random")) {
            return String.valueOf(new Random().nextInt(100) + 1);
        }

        // BMC coins balance
        if (params.equals("coins") || params.equals("balance") || params.equals("amount")) {
            return getPlayerBalance(playerName, false);
        }

        if (params.equals("coins_formatted") || params.equals("balance_formatted")) {
            return getPlayerBalance(playerName, true);
        }

        // BMC player votes
        if (params.equals("vote") || params.equals("votes")) {
            return getPlayerVotes(playerName);
        }

        // BMC coins with alternative syntax
        if (params.startsWith("coins_")) {
            String subParam = params.substring(6);
            if (subParam.equals("coins") || subParam.equals("balance") || subParam.equals("amount")) {
                return getPlayerBalance(playerName, false);
            }
            if (subParam.equals("formatted")) {
                return getPlayerBalance(playerName, true);
            }
            if (subParam.startsWith("coins_") || subParam.startsWith("balance_") || subParam.startsWith("amount_")) {
                String targetPlayer = subParam.substring(subParam.indexOf("_") + 1);
                return getPlayerBalance(targetPlayer, false);
            }
        }

        // BMC packages
        if (params.equals("packages") || params.equals("store_packages")) {
            return getPlayerPackages(playerName);
        }

        // Store Compatibility
        if (params.startsWith("store_")) {
            String sub = params.substring(6);
            if (sub.equals("balance") || sub.equals("coins")) return getPlayerBalance(playerName, false);
            if (sub.equals("rank")) return getPlayerRank(playerName);
        }

        // BMC rank
        if (params.equals("rank")) {
            return getPlayerRank(playerName);
        }

        // BMC total players
        if (params.equals("total_players")) {
            return getTotalPlayersWithCoins();
        }

        // BMC server total
        if (params.equals("server_total")) {
            return getServerTotalCoins();
        }

        // BMC player votes support for other players
        if (params.startsWith("vote_") || params.startsWith("votes_")) {
            String targetPlayer = params.substring(params.indexOf("_") + 1);
            return getPlayerVotes(targetPlayer);
        }

        // BMC status
        if (params.equals("status")) {
            return "Online";
        }

        // Global votes
        if (params.equals("total_votes")) {
            return getGlobalVotes();
        }

        if (params.equals("status_color")) {
            return "&a";
        }

        if (params.equals("status_text")) {
            return "Online";
        }

        // BMC uptime
        if (params.equals("uptime")) {
            return getServerUptime();
        }

        // BMC API calls
        if (params.equals("api_calls")) {
            return "0"; // TODO: Implement API call tracking
        }

        // BMC errors
        if (params.equals("errors")) {
            return "0"; // TODO: Implement error tracking
        }

        // BMC estimated time
        if (params.equals("estimated_time")) {
            return "Unknown";
        }

        // BMC available servers
        if (params.equals("available_servers")) {
            return "lobby, survival, creative";
        }

        // BMC current server
        if (params.equals("current_server")) {
            return plugin.getConfigManager().getServerName();
        }

        // BMC target server
        if (params.equals("target_server")) {
            return "lobby";
        }

        // BMC pending packages
        if (params.equals("pending_packages")) {
            return getPlayerPackages(playerName);
        }

        // BMC package
        if (params.equals("package")) {
            return "None";
        }

        // BMC reason
        if (params.equals("reason")) {
            return "None";
        }

        // BMC command
        if (params.equals("command")) {
            return "None";
        }

        // BMC message
        if (params.equals("message")) {
            return "None";
        }

        // BMC code
        if (params.equals("code")) {
            return "None";
        }

        // BMC error
        if (params.equals("error")) {
            return "None";
        }

        // FIX #8: Removed duplicate 'amount' stub that was returning hardcoded "0"
        // %bmc_amount% is now handled in the coins/balance/amount branch above (line 112)

        // BMC sender
        if (params.equals("sender")) {
            return "Unknown";
        }

        // BMC from_player
        if (params.equals("from_player")) {
            return "Unknown";
        }

        // BMC quantity
        if (params.equals("quantity")) {
            return "1";
        }

        // BMC item
        if (params.equals("item")) {
            return "Unknown";
        }

        // BMC limit
        if (params.equals("limit")) {
            return "10";
        }

        // BMC currency
        if (params.equals("currency")) {
            return "USD";
        }

        // BMC milestone
        if (params.equals("milestone")) {
            return "Unknown";
        }

        // BMC event_name
        if (params.equals("event_name")) {
            return "Unknown";
        }

        // BMC donor_name
        if (params.equals("donor_name")) {
            return latestDonorName;
        }

        // BMC donor_latest_name
        if (params.equals("donor_latest_name")) {
            return latestDonorName;
        }

        // BMC donor_latest_package
        if (params.equals("donor_latest_package")) {
            return latestDonorPackage;
        }

        // BMC donor_latest_amount
        if (params.equals("donor_latest_amount")) {
            return latestDonorAmount;
        }

        // BMC donor_latest_currency
        if (params.equals("donor_latest_currency")) {
            return latestDonorCurrency;
        }

        // BMC package_name
        if (params.equals("package_name")) {
            return "Unknown";
        }

        // BMC server_name
        if (params.equals("server_name")) {
            return plugin.getConfigManager().getServerName();
        }

        // Vote Party Placeholders
        if (params.startsWith("voteparty_")) {
            boolean isEnabled = "true".equalsIgnoreCase(getVotePartyStatus("enabled"));
            if (!isEnabled) {
                if (params.equals("voteparty_bar")) return "&cDisabled";
                return "Disabled";
            }

            if (params.equals("voteparty_votes")) {
                return getVotePartyStatus("current_votes");
            }
            if (params.equals("voteparty_target")) {
                return getVotePartyStatus("votes_required");
            }
            if (params.equals("voteparty_needed")) {
                String current = getVotePartyStatus("current_votes");
                String target = getVotePartyStatus("votes_required");
                try {
                    return String.valueOf(Integer.parseInt(target) - Integer.parseInt(current));
                } catch (Exception e) {
                    return "0";
                }
            }
            if (params.equals("voteparty_bar")) {
                // Optional: Return a progress bar string
                return getVotePartyProgressBar();
            }
        }

        // Leaderboard/Top Holders
        if (params.startsWith("top_coins_") || params.startsWith("top_donors_") || params.startsWith("recent_") || params.startsWith("monthly_donors_") || params.startsWith("top_voters_")) {
            return getLeaderboardPlaceholder(params);
        }

        // Legacy compatibility for BharatSync expansions
        if (params.startsWith("leaderboard_")) {
            return getLeaderboardPlaceholder(params.substring(12));
        }

        return null;
    }

    public void updateLatestDonor(String name, String packageName, String amount, String currency, String server) {
        this.latestDonorName = name != null ? name : "Unknown";
        this.latestDonorPackage = packageName != null ? packageName : "Unknown";
        this.latestDonorAmount = amount != null ? amount : "0";
        this.latestDonorCurrency = currency != null ? currency : "USD";
        this.latestDonorServer = server != null ? server : "global";
    }

    /**
     * Get player balance with caching
     */
    private String getPlayerBalance(String playerName, boolean formatted) {
        String cacheKey = "balance_" + playerName.toLowerCase();
        CachedData cached = cache.getIfPresent(cacheKey);

        if (cached == null) {
            triggerBackgroundBalanceRefresh(playerName);
            return "0";
        }

        if ((System.currentTimeMillis() - cached.timestamp) >= getCacheDuration()) {
            triggerBackgroundBalanceRefresh(playerName);
        }

        if (formatted) {
            return formatCoins(cached.value);
        }
        return cached.value;
    }

    private String formatCoins(String amount) {
        try {
            double val = Double.parseDouble(amount);
            return String.format("%,d", (int) Math.round(val));
        } catch (Exception e) {
            return amount;
        }
    }

    /**
     * Get player votes with caching
     */
    private String getPlayerVotes(String playerName) {
        String cacheKey = "votes_" + playerName.toLowerCase();
        CachedData cached = cache.getIfPresent(cacheKey);

        if (cached == null) {
            triggerBackgroundVotesRefresh(playerName);
            return "0";
        }

        if ((System.currentTimeMillis() - cached.timestamp) >= getCacheDuration()) {
            triggerBackgroundVotesRefresh(playerName);
        }

        return cached.value;
    }

    private void triggerBackgroundVotesRefresh(String playerName) {
        String cacheKey = "votes_" + playerName.toLowerCase();
        if (currentlyRefreshing.putIfAbsent(cacheKey, true) != null) {
            return;
        }

        if (plugin.isRateLimited()) {
            CachedData previous = cache.getIfPresent(cacheKey);
            String val = (previous != null) ? previous.value : "0";
            cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
            currentlyRefreshing.remove(cacheKey);
            return;
        }

        apiClient.getAsync("/vote-rewards/player/" + playerName + "/votes")
                .thenAccept(response -> {
                    try {
                        if (response != null && response.contains("\"success\":true")) {
                            JsonObject json = new JsonParser().parse(response).getAsJsonObject();
                            JsonObject data = json.getAsJsonObject("data");
                            int votes = data.get("votes").getAsInt();
                            String votesStr = String.valueOf(votes);
                            cache.put(cacheKey, new CachedData(votesStr, System.currentTimeMillis()));
                        } else {
                            CachedData previous = cache.getIfPresent(cacheKey);
                            String val = (previous != null) ? previous.value : "0";
                            cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
                        }
                    } catch (Exception ignored) {
                        CachedData previous = cache.getIfPresent(cacheKey);
                        String val = (previous != null) ? previous.value : "0";
                        cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
                    } finally {
                        currentlyRefreshing.remove(cacheKey);
                    }
                })
                .exceptionally(e -> {
                    currentlyRefreshing.remove(cacheKey);
                    CachedData previous = cache.getIfPresent(cacheKey);
                    String val = (previous != null) ? previous.value : "0";
                    cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
                    return null;
                });
    }

    /**
     * Get global votes
     */
    private String getGlobalVotes() {
        String cacheKey = "global_votes";
        CachedData cached = cache.getIfPresent(cacheKey);

        if (cached == null) {
            triggerBackgroundGlobalVotesRefresh();
            return "0";
        }

        if ((System.currentTimeMillis() - cached.timestamp) >= getCacheDuration()) {
            triggerBackgroundGlobalVotesRefresh();
        }

        return cached.value;
    }

    private void triggerBackgroundGlobalVotesRefresh() {
        String cacheKey = "global_votes";
        if (currentlyRefreshing.putIfAbsent(cacheKey, true) != null) {
            return;
        }

        if (plugin.isRateLimited()) {
            CachedData previous = cache.getIfPresent(cacheKey);
            String val = (previous != null) ? previous.value : "0";
            cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
            currentlyRefreshing.remove(cacheKey);
            return;
        }

        apiClient.getAsync("/vote-rewards/stats")
                .thenAccept(response -> {
                    try {
                        if (response != null && response.contains("\"success\":true")) {
                            JsonObject json = new JsonParser().parse(response).getAsJsonObject();
                            JsonObject data = json.getAsJsonObject("data");
                            int totalVotes = data.get("totalVotes").getAsInt();
                            String votesStr = String.valueOf(totalVotes);
                            cache.put(cacheKey, new CachedData(votesStr, System.currentTimeMillis()));
                        } else {
                            CachedData previous = cache.getIfPresent(cacheKey);
                            String val = (previous != null) ? previous.value : "0";
                            cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
                        }
                    } catch (Exception ignored) {
                        CachedData previous = cache.getIfPresent(cacheKey);
                        String val = (previous != null) ? previous.value : "0";
                        cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
                    } finally {
                        currentlyRefreshing.remove(cacheKey);
                    }
                })
                .exceptionally(e -> {
                    currentlyRefreshing.remove(cacheKey);
                    CachedData previous = cache.getIfPresent(cacheKey);
                    String val = (previous != null) ? previous.value : "0";
                    cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
                    return null;
                });
    }

    private void triggerBackgroundBalanceRefresh(String playerName) {
        String cacheKey = "balance_" + playerName.toLowerCase();
        if (currentlyRefreshing.putIfAbsent(cacheKey, true) != null) {
            return;
        }

        if (plugin.isRateLimited()) {
            CachedData previous = cache.getIfPresent(cacheKey);
            String val = (previous != null) ? previous.value : "0";
            cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
            currentlyRefreshing.remove(cacheKey);
            return;
        }

        String placeholderDetectedType = (playerName.startsWith(".") || playerName.startsWith("*")) ? "Bedrock" : "Java";
        apiClient.getAsync("/coins/balance/" + playerName + "?playerType=" + placeholderDetectedType)
                .thenAccept(response -> {
                    try {
                        if (response != null && response.contains("\"success\":true")) {
                            JsonObject json = new JsonParser().parse(response).getAsJsonObject();
                            JsonObject data = json.getAsJsonObject("data");
                            double balance = data.get("balance").getAsDouble();
                            String balanceStr = String.valueOf((int) Math.round(balance));
                            cache.put(cacheKey, new CachedData(balanceStr, System.currentTimeMillis()));
                        } else {
                            CachedData previous = cache.getIfPresent(cacheKey);
                            String val = (previous != null) ? previous.value : "0";
                            cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
                        }
                    } catch (Exception ignored) {
                        CachedData previous = cache.getIfPresent(cacheKey);
                        String val = (previous != null) ? previous.value : "0";
                        cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
                    } finally {
                        currentlyRefreshing.remove(cacheKey);
                    }
                })
                .exceptionally(e -> {
                    currentlyRefreshing.remove(cacheKey);
                    CachedData previous = cache.getIfPresent(cacheKey);
                    String val = (previous != null) ? previous.value : "0";
                    cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
                    return null;
                });
    }

    /**
     * Get player packages
     */
    private String getPlayerPackages(String playerName) {
        String cacheKey = "packages_" + playerName.toLowerCase();
        CachedData cached = cache.getIfPresent(cacheKey);

        if (cached == null) {
            triggerBackgroundPackagesRefresh(playerName);
            return "None";
        }

        if ((System.currentTimeMillis() - cached.timestamp) >= getCacheDuration()) {
            triggerBackgroundPackagesRefresh(playerName);
        }

        return cached.value;
    }

    private void triggerBackgroundPackagesRefresh(String playerName) {
        String cacheKey = "packages_" + playerName.toLowerCase();
        if (currentlyRefreshing.putIfAbsent(cacheKey, true) != null) {
            return;
        }

        if (plugin.isRateLimited()) {
            CachedData previous = cache.getIfPresent(cacheKey);
            String val = (previous != null) ? previous.value : "None";
            cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
            currentlyRefreshing.remove(cacheKey);
            return;
        }

        apiClient.getAsync("/orders/player/" + playerName + "?status=Completed")
                .thenAccept(response -> {
                    try {
                        if (response != null && response.contains("\"success\":true")) {
                            JsonObject json = new JsonParser().parse(response).getAsJsonObject();
                            JsonObject data = json.getAsJsonObject("data");

                            if (data.has("orders")) {
                                String packages = data.get("orders").getAsString();
                                cache.put(cacheKey, new CachedData(packages, System.currentTimeMillis()));
                            } else {
                                CachedData previous = cache.getIfPresent(cacheKey);
                                String val = (previous != null) ? previous.value : "None";
                                cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
                            }
                        } else {
                            CachedData previous = cache.getIfPresent(cacheKey);
                            String val = (previous != null) ? previous.value : "None";
                            cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
                        }
                    } catch (Exception ignored) {
                        CachedData previous = cache.getIfPresent(cacheKey);
                        String val = (previous != null) ? previous.value : "None";
                        cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
                    } finally {
                        currentlyRefreshing.remove(cacheKey);
                    }
                })
                .exceptionally(e -> {
                    currentlyRefreshing.remove(cacheKey);
                    CachedData previous = cache.getIfPresent(cacheKey);
                    String val = (previous != null) ? previous.value : "None";
                    cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
                    return null;
                });
    }

    /**
     * Get player rank
     */
    private String getPlayerRank(String playerName) {
        // TODO: Implement ranking system
        return "N/A";
    }

    /**
     * Get total players with coins
     */
    private String getTotalPlayersWithCoins() {
        // TODO: Implement server statistics
        return "N/A";
    }

    /**
     * Get server total coins
     */
    private String getServerTotalCoins() {
        // TODO: Implement server statistics
        return "N/A";
    }

    /**
     * Get server uptime
     */
    private String getServerUptime() {
        long uptime = System.currentTimeMillis() - plugin.getStartTime();
        long seconds = uptime / 1000;
        long minutes = seconds / 60;
        long hours = minutes / 60;
        long days = hours / 24;

        if (days > 0) {
            return days + "d " + (hours % 24) + "h " + (minutes % 60) + "m";
        } else if (hours > 0) {
            return hours + "h " + (minutes % 60) + "m";
        } else {
            return minutes + "m " + (seconds % 60) + "s";
        }
    }

    /**
     * Get cached data
     */
    private CachedData getCachedData(String key) {
        CachedData cached = cache.getIfPresent(key);
        if (cached != null && (System.currentTimeMillis() - cached.timestamp) < getCacheDuration()) {
            return cached;
        }
        return null;
    }

    /**
     * Clear cache for a specific player
     */
    public void clearCacheForPlayer(String playerName) {
        if (playerName == null) return;
        String lowerName = playerName.toLowerCase();
        cache.asMap().keySet().removeIf(key -> key.toLowerCase().contains(lowerName));
    }

    /**
     * Clear cache
     */
    public void clearCache() {
        cache.invalidateAll();
    }

    /**
     * Invalidate Vote Party cache instantly
     */
    public void invalidateVotePartyCache() {
        cache.invalidate("voteparty_status");
        triggerBackgroundVotePartyRefresh();
    }

    /**
     * Inject live Vote Party data instantly from Redis without HTTP overhead
     */
    public void injectVotePartyData(int current, int target) {
        String cacheKey = "voteparty_status";
        com.google.gson.JsonObject data = new com.google.gson.JsonObject();
        data.addProperty("enabled", true);
        data.addProperty("current_votes", current);
        data.addProperty("votes_required", target);
        cache.put(cacheKey, new CachedData(data.toString(), System.currentTimeMillis()));
        currentlyRefreshing.remove(cacheKey);
    }

    /**
     * Cached data class
     */
    /**
     * Get Vote Party Status
     */
    private String getVotePartyStatus(String key) {
        String cacheKey = "voteparty_status";
        CachedData cached = cache.getIfPresent(cacheKey);
        
        if (cached == null) {
            triggerBackgroundVotePartyRefresh();
            return "0";
        }

        if ((System.currentTimeMillis() - cached.timestamp) >= getCacheDuration()) {
            triggerBackgroundVotePartyRefresh();
        }

        try {
            JsonObject data = new JsonParser().parse(cached.value).getAsJsonObject();
            return extractVotePartyField(data, key);
        } catch (Exception e) {
            return "0";
        }
    }

    private void triggerBackgroundVotePartyRefresh() {
        String cacheKey = "voteparty_status";
        if (currentlyRefreshing.putIfAbsent(cacheKey, true) != null) {
            return;
        }

        if (plugin.isRateLimited()) {
            CachedData previous = cache.getIfPresent(cacheKey);
            String val = (previous != null) ? previous.value : "{\"enabled\":false,\"current_votes\":0,\"votes_required\":100}";
            cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
            currentlyRefreshing.remove(cacheKey);
            return;
        }

        apiClient.getAsync("/voting/plugin/voteparty/status")
                .thenAccept(response -> {
                    try {
                        if (response != null && response.contains("\"success\":true")) {
                            JsonObject json = new JsonParser().parse(response).getAsJsonObject();
                            JsonObject data = json.getAsJsonObject("data");
                            cache.put(cacheKey, new CachedData(data.toString(), System.currentTimeMillis()));
                        } else {
                            CachedData previous = cache.getIfPresent(cacheKey);
                            String val = (previous != null) ? previous.value : "{\"enabled\":false,\"current_votes\":0,\"votes_required\":100}";
                            cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
                        }
                    } catch (Exception ignored) {
                        CachedData previous = cache.getIfPresent(cacheKey);
                        String val = (previous != null) ? previous.value : "{\"enabled\":false,\"current_votes\":0,\"votes_required\":100}";
                        cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
                    } finally {
                        currentlyRefreshing.remove(cacheKey);
                    }
                })
                .exceptionally(e -> {
                    currentlyRefreshing.remove(cacheKey);
                    CachedData previous = cache.getIfPresent(cacheKey);
                    String val = (previous != null) ? previous.value : "{\"enabled\":false,\"current_votes\":0,\"votes_required\":100}";
                    cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
                    return null;
                });
    }

    private String extractVotePartyField(JsonObject data, String key) {
        if (key.equals("current_votes")) {
            if (data.has("current")) return String.valueOf(data.get("current").getAsInt());
            if (data.has("current_votes")) return String.valueOf(data.get("current_votes").getAsInt());
        }
        if (key.equals("votes_required")) {
            if (data.has("goal")) return String.valueOf(data.get("goal").getAsInt());
            if (data.has("votes_required")) return String.valueOf(data.get("votes_required").getAsInt());
        }
        if (key.equals("enabled"))
            return String.valueOf(data.has("enabled") ? data.get("enabled").getAsBoolean() : true);
        return "0";
    }

    private String getVotePartyProgressBar() {
        try {
            int current = Integer.parseInt(getVotePartyStatus("current_votes"));
            int max = Integer.parseInt(getVotePartyStatus("votes_required"));
            if (max == 0)
                max = 100;

            float percent = (float) current / max;
            int bars = 10;
            int filled = (int) (percent * bars);

            StringBuilder sb = new StringBuilder("&a");
            for (int i = 0; i < filled; i++)
                sb.append("█");
            sb.append("&7");
            for (int i = 0; i < bars - filled; i++)
                sb.append("▒");

            return sb.toString();
        } catch (Exception e) {
            return "&7||||||||||";
        }
    }

    /**
     * Get leaderboard placeholder value
     */
    private String getLeaderboardPlaceholder(String params) {
        if (params.contains("coins")) return getTopCoinHolder(params);
        if (params.contains("monthly_donor")) return getMonthlyDonator(params);
        if (params.contains("donor")) return getTopDonator(params);
        if (params.contains("recent")) return getRecentDonor(params);
        if (params.contains("voter")) return getTopVoter(params);
        return "";
    }

    private String getTopVoter(String params) {
        String cacheKey = "leaderboard_voters";
        CachedData cached = cache.getIfPresent(cacheKey);

        if (cached == null) {
            triggerBackgroundLeaderboardVotersRefresh();
            return "Loading...";
        }

        if ((System.currentTimeMillis() - cached.timestamp) >= getCacheDuration()) {
            triggerBackgroundLeaderboardVotersRefresh();
        }

        try {
            com.google.gson.JsonArray rankings = new com.google.gson.JsonParser().parse(cached.value).getAsJsonArray();
            int rank = 1;
            String type = "name";
            
            String[] parts = params.split("_");
            for (int i = 0; i < parts.length; i++) {
                if (parts[i].matches("\\d+")) {
                    rank = Integer.parseInt(parts[i]);
                    if (i + 1 < parts.length) {
                        type = parts[i+1];
                    }
                    break;
                }
            }
            
            if (rank > 0 && rank <= rankings.size()) {
                com.google.gson.JsonObject entry = rankings.get(rank - 1).getAsJsonObject();
                if (type.equals("name") || type.equals("player")) {
                    return entry.has("minecraft_username") ? entry.get("minecraft_username").getAsString() : (entry.has("username") ? entry.get("username").getAsString() : "Unknown");
                } else if (type.equals("votes") || type.equals("value") || type.equals("count")) {
                    return entry.has("vote_count") ? entry.get("vote_count").getAsString() : (entry.has("votes") ? entry.get("votes").getAsString() : "0");
                }
            }
            return "N/A";
        } catch (Exception e) {
            return "Error";
        }
    }

    private void triggerBackgroundLeaderboardVotersRefresh() {
        String cacheKey = "leaderboard_voters";
        if (currentlyRefreshing.putIfAbsent(cacheKey, true) != null) {
            return;
        }

        CachedData previous = cache.getIfPresent(cacheKey);
        if (previous == null) {
            String val = "[]";
            cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
        }

        apiClient.getAsync("/voting/top?limit=10")
                .thenAccept(response -> {
                    try {
                        com.google.gson.JsonObject json = new com.google.gson.JsonParser().parse(response).getAsJsonObject();
                        if (json.has("success") && json.get("success").getAsBoolean() && json.has("data")) {
                            com.google.gson.JsonArray data = json.get("data").getAsJsonArray();
                            cache.put(cacheKey, new CachedData(data.toString(), System.currentTimeMillis()));
                            try {
                                syncNpcs("leaderboard_voters", data);
                            } catch (Exception ignored) {}
                        } else {
                            String val = (previous != null) ? previous.value : "[]";
                            cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
                        }
                    } catch (Exception e) {
                        String val = (previous != null) ? previous.value : "[]";
                        cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
                    }
                })
                .exceptionally(e -> {
                    String val = (previous != null) ? previous.value : "[]";
                    cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
                    return null;
                })
                .whenComplete((res, ex) -> {
                    currentlyRefreshing.remove(cacheKey);
                });
    }

    private String getTopCoinHolder(String params) {
        String cacheKey = "leaderboard_coins";
        CachedData cached = cache.getIfPresent(cacheKey);

        if (cached == null) {
            triggerBackgroundLeaderboardCoinsRefresh();
            return "Loading...";
        }

        if (cached.value.equals("[LOADING]")) {
            return "Loading...";
        }

        if ((System.currentTimeMillis() - cached.timestamp) >= getCacheDuration()) {
            triggerBackgroundLeaderboardCoinsRefresh();
        }

        try {
            com.google.gson.JsonArray rankings = new com.google.gson.JsonParser().parse(cached.value).getAsJsonArray();
            int rank = 1;
            String type = "name";
            
            String[] parts = params.split("_");
            for (int i = 0; i < parts.length; i++) {
                if (parts[i].matches("\\d+")) {
                    rank = Integer.parseInt(parts[i]);
                    if (i + 1 < parts.length) {
                        type = parts[i+1];
                    }
                    break;
                }
            }
            
            if (rank > 0 && rank <= rankings.size()) {
                com.google.gson.JsonObject entry = rankings.get(rank - 1).getAsJsonObject();
                if (type.equals("name") || type.equals("player")) {
                    return entry.get("playerName").getAsString();
                } else if (type.equals("balance") || type.equals("coins") || type.equals("value")) {
                    return entry.get("balance").getAsString();
                } else if (type.equals("formatted")) {
                    return formatCoins(entry.get("balance").getAsString());
                }
            }
            return "N/A";
        } catch (Exception e) {
            return "N/A";
        }
    }

    private void triggerBackgroundLeaderboardCoinsRefresh() {
        String cacheKey = "leaderboard_coins";
        if (currentlyRefreshing.putIfAbsent(cacheKey, true) != null) {
            return;
        }

        CachedData previous = cache.getIfPresent(cacheKey);
        if (previous == null) {
            cache.put(cacheKey, new CachedData("[LOADING]", System.currentTimeMillis()));
        }

        if (plugin.isRateLimited()) {
            String val = (previous != null && !previous.value.equals("[LOADING]")) ? previous.value : "[]";
            cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
            currentlyRefreshing.remove(cacheKey);
            return;
        }

        apiClient.getAsync("/coins/rankings")
                .thenAccept(response -> {
                    try {
                        if (response != null && response.contains("\"success\":true")) {
                            com.google.gson.JsonObject json = new com.google.gson.JsonParser().parse(response).getAsJsonObject();
                            com.google.gson.JsonArray rankings = json.getAsJsonObject("data").getAsJsonArray("rankings");
                            cache.put(cacheKey, new CachedData(rankings.toString(), System.currentTimeMillis()));
                            syncNpcs("leaderboard_coins", rankings);
                        } else {
                            String val = (previous != null && !previous.value.equals("[LOADING]")) ? previous.value : "[]";
                            cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
                        }
                    } catch (Exception ignored) {
                        String val = (previous != null && !previous.value.equals("[LOADING]")) ? previous.value : "[]";
                        cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
                    } finally {
                        currentlyRefreshing.remove(cacheKey);
                    }
                })
                .exceptionally(e -> {
                    String val = (previous != null && !previous.value.equals("[LOADING]")) ? previous.value : "[]";
                    cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
                    currentlyRefreshing.remove(cacheKey);
                    return null;
                });
    }

    private String getTopDonator(String params) {
        String cacheKey = "leaderboard_donators";
        CachedData cached = cache.getIfPresent(cacheKey);

        if (cached == null) {
            triggerBackgroundLeaderboardDonatorsRefresh();
            return "Loading...";
        }

        if (cached.value.equals("[LOADING]")) {
            return "Loading...";
        }

        if ((System.currentTimeMillis() - cached.timestamp) >= 900000L) { // 15 minutes cache
            triggerBackgroundLeaderboardDonatorsRefresh();
        }

        try {
            com.google.gson.JsonArray rankings = new com.google.gson.JsonParser().parse(cached.value).getAsJsonArray();
            int rank = 1;
            String type = "name";
            
            String[] parts = params.split("_");
            for (int i = 0; i < parts.length; i++) {
                if (parts[i].matches("\\d+")) {
                    rank = Integer.parseInt(parts[i]);
                    if (i + 1 < parts.length) {
                        type = parts[i+1];
                    }
                    break;
                }
            }
            
            if (rank > 0 && rank <= rankings.size()) {
                com.google.gson.JsonObject entry = rankings.get(rank - 1).getAsJsonObject();
                if (type.equals("name") || type.equals("player")) {
                    return entry.has("playerName") ? entry.get("playerName").getAsString() : "Unknown";
                } else if (type.equals("amount") || type.equals("value") || type.equals("total")) {
                    return entry.has("totalSpent") ? entry.get("totalSpent").getAsString() : "0";
                } else if (type.equals("formatted")) {
                    return "$" + (entry.has("totalSpent") ? entry.get("totalSpent").getAsString() : "0");
                }
            }
            return "N/A";
        } catch (Exception e) {
            return "N/A";
        }
    }

    private void triggerBackgroundLeaderboardDonatorsRefresh() {
        String cacheKey = "leaderboard_donators";
        if (currentlyRefreshing.putIfAbsent(cacheKey, true) != null) {
            return;
        }

        CachedData previous = cache.getIfPresent(cacheKey);
        if (previous == null) {
            cache.put(cacheKey, new CachedData("[LOADING]", System.currentTimeMillis()));
        }

        if (plugin.isRateLimited()) {
            String val = (previous != null && !previous.value.equals("[LOADING]")) ? previous.value : "[]";
            cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
            currentlyRefreshing.remove(cacheKey);
            return;
        }

        apiClient.getAsync("/orders/rankings")
                .thenAccept(response -> {
                    try {
                        if (response != null && response.contains("\"success\":true")) {
                            com.google.gson.JsonObject json = new com.google.gson.JsonParser().parse(response).getAsJsonObject();
                            com.google.gson.JsonArray rankings = json.has("data") ? 
                                (json.get("data").isJsonArray() ? json.getAsJsonArray("data") : 
                                (json.getAsJsonObject("data").has("rankings") ? json.getAsJsonObject("data").getAsJsonArray("rankings") : new com.google.gson.JsonArray())) 
                                : new com.google.gson.JsonArray();
                            cache.put(cacheKey, new CachedData(rankings.toString(), System.currentTimeMillis()));
                            syncNpcs("leaderboard_donators", rankings);
                        } else {
                            String val = (previous != null && !previous.value.equals("[LOADING]")) ? previous.value : "[]";
                            cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
                        }
                    } catch (Exception ignored) {
                        String val = (previous != null && !previous.value.equals("[LOADING]")) ? previous.value : "[]";
                        cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
                    } finally {
                        currentlyRefreshing.remove(cacheKey);
                    }
                })
                .exceptionally(e -> {
                    String val = (previous != null && !previous.value.equals("[LOADING]")) ? previous.value : "[]";
                    cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
                    currentlyRefreshing.remove(cacheKey);
                    return null;
                });
    }

    private String getMonthlyDonator(String params) {
        String cacheKey = "monthly_donators";
        CachedData cached = cache.getIfPresent(cacheKey);

        if (cached == null) {
            triggerBackgroundMonthlyDonatorsRefresh();
            return "Loading...";
        }

        if (cached.value.equals("[LOADING]")) {
            return "Loading...";
        }

        if ((System.currentTimeMillis() - cached.timestamp) >= 900000L) { // 15 minutes cache
            triggerBackgroundMonthlyDonatorsRefresh();
        }

        try {
            com.google.gson.JsonArray rankings = new com.google.gson.JsonParser().parse(cached.value).getAsJsonArray();
            int rank = 1;
            String type = "name";
            
            String[] parts = params.split("_");
            for (int i = 0; i < parts.length; i++) {
                if (parts[i].matches("\\d+")) {
                    rank = Integer.parseInt(parts[i]);
                    if (i + 1 < parts.length) {
                        type = parts[i+1];
                    }
                    break;
                }
            }
            
            if (rank > 0 && rank <= rankings.size()) {
                com.google.gson.JsonObject entry = rankings.get(rank - 1).getAsJsonObject();
                if (type.equals("name") || type.equals("player")) {
                    return entry.has("playerName") ? entry.get("playerName").getAsString() : "Unknown";
                } else if (type.equals("amount") || type.equals("value") || type.equals("total")) {
                    return entry.has("totalSpent") ? entry.get("totalSpent").getAsString() : "0";
                } else if (type.equals("formatted")) {
                    return "$" + (entry.has("totalSpent") ? entry.get("totalSpent").getAsString() : "0");
                }
            }
            return "N/A";
        } catch (Exception e) {
            return "N/A";
        }
    }

    private void triggerBackgroundMonthlyDonatorsRefresh() {
        String cacheKey = "monthly_donators";
        if (currentlyRefreshing.putIfAbsent(cacheKey, true) != null) {
            return;
        }

        CachedData previous = cache.getIfPresent(cacheKey);
        if (previous == null) {
            cache.put(cacheKey, new CachedData("[LOADING]", System.currentTimeMillis()));
        }

        if (plugin.isRateLimited()) {
            String val = (previous != null && !previous.value.equals("[LOADING]")) ? previous.value : "[]";
            cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
            currentlyRefreshing.remove(cacheKey);
            return;
        }

        apiClient.getAsync("/orders/rankings?days=30")
                .thenAccept(response -> {
                    try {
                        if (response != null && response.contains("\"success\":true")) {
                            com.google.gson.JsonObject json = new com.google.gson.JsonParser().parse(response).getAsJsonObject();
                            com.google.gson.JsonArray rankings = json.has("data") ? 
                                (json.get("data").isJsonArray() ? json.getAsJsonArray("data") : 
                                (json.getAsJsonObject("data").has("rankings") ? json.getAsJsonObject("data").getAsJsonArray("rankings") : new com.google.gson.JsonArray())) 
                                : new com.google.gson.JsonArray();
                            cache.put(cacheKey, new CachedData(rankings.toString(), System.currentTimeMillis()));
                            syncNpcs("monthly_donors", rankings);
                        } else {
                            String val = (previous != null && !previous.value.equals("[LOADING]")) ? previous.value : "[]";
                            cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
                        }
                    } catch (Exception ignored) {
                        String val = (previous != null && !previous.value.equals("[LOADING]")) ? previous.value : "[]";
                        cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
                    } finally {
                        currentlyRefreshing.remove(cacheKey);
                    }
                })
                .exceptionally(e -> {
                    String val = (previous != null && !previous.value.equals("[LOADING]")) ? previous.value : "[]";
                    cache.put(cacheKey, new CachedData(val, System.currentTimeMillis()));
                    currentlyRefreshing.remove(cacheKey);
                    return null;
                });
    }

    private String getRecentDonor(String params) {
        if (params.contains("name")) return latestDonorName;
        if (params.contains("package")) return latestDonorPackage;
        if (params.contains("amount")) return latestDonorAmount;
        if (params.contains("currency")) return latestDonorCurrency;
        return latestDonorName;
    }

    private void syncNpcs(String prefix, com.google.gson.JsonArray rankings) {
        if (!plugin.getConfig().getBoolean("npc-sync.enabled", false)) return;
        
        org.bukkit.configuration.ConfigurationSection section = plugin.getConfig().getConfigurationSection("npc-sync.leaderboards");
        if (section == null) return;
        
        plugin.getFoliaLib().getImpl().runNextTick((task) -> {
            for (String key : section.getKeys(false)) {
                if (key.startsWith(prefix + "_")) {
                    try {
                        int rank = Integer.parseInt(key.substring(prefix.length() + 1));
                        if (rank > 0 && rank <= rankings.size()) {
                            com.google.gson.JsonObject entry = rankings.get(rank - 1).getAsJsonObject();
                            String playerName = null;
                            if (entry.has("playerName")) {
                                playerName = entry.get("playerName").getAsString();
                            } else if (entry.has("minecraft_username")) {
                                playerName = entry.get("minecraft_username").getAsString();
                            } else if (entry.has("username")) {
                                playerName = entry.get("username").getAsString();
                            }
                            
                            if (playerName != null) {
                                String npcName = section.getString(key);
                                if (npcName != null && !playerName.isEmpty()) {
                                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "npc skin " + npcName + " " + playerName);
                                }
                            }
                        }
                    } catch (Exception ignored) {}
                }
            }
        });
    }

    static class CachedData {
        final String value;
        final long timestamp;

        CachedData(String value, long timestamp) {
            this.value = value;
            this.timestamp = timestamp;
        }
    }
}

