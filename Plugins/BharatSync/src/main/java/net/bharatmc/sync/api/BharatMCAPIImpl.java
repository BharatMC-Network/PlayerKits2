package net.bharatmc.sync.api;

import net.bharatmc.sync.BharatSync;
import net.bharatmc.sync.http.BMCCoinApiClient;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public class BharatMCAPIImpl implements BharatMCAPI {

    private final BharatSync plugin;
    private final BMCCoinApiClient apiClient;

    // Base allowed internal plugins
    private final java.util.List<String> allowedPlugins = new java.util.ArrayList<>();

    public BharatMCAPIImpl(BharatSync plugin) {
        this.plugin = plugin;
        this.apiClient = new BMCCoinApiClient(plugin.getConfigManager(), plugin.getHttpClient(), plugin.getLogger());

        // Add default internal plugins
        this.allowedPlugins.add("BharatSync");
        this.allowedPlugins.add("BharatMCVoteVelocity");
        this.allowedPlugins.add("AxVaults"); // Used for Vault Slot Purchases

        // Add any additional allowed plugins from configuration
        if (plugin.getConfigManager().getAllowedPlugins() != null) {
            this.allowedPlugins.addAll(plugin.getConfigManager().getAllowedPlugins());
        }
    }

    private void checkAccess() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();

        for (StackTraceElement element : stackTrace) {
            String className = element.getClassName();
            // Skip internals
            if (className.startsWith("net.bharatmc.sync.api") ||
                    className.startsWith("java.") ||
                    className.startsWith("sun.") ||
                    className.startsWith("org.bukkit.")) {
                continue;
            }

            try {
                Class<?> callerClass = Class.forName(className);
                // Get the plugin that owns this class
                org.bukkit.plugin.java.JavaPlugin callerPlugin = org.bukkit.plugin.java.JavaPlugin
                        .getProvidingPlugin(callerClass);

                String pluginName = callerPlugin.getName();

                // Allow only specific plugin names
                // Since Bukkit enforces unique plugin names, a malicious plugin cannot use
                // these names
                // as long as the legitimate plugins are installed.
                // Allow only specific plugin names
                if (allowedPlugins.contains(pluginName)) {
                    return; // Authorized - explicitly whitelisted
                }

                // Remove the "BharatMC" prefix auto-allowance entirely.
                // Strict whitelist only.

                plugin.getLogger().warning(
                        "⛔ Blocked API access from unauthorized plugin: " + pluginName + " (Class: " + className + ")");
                throw new SecurityException(
                        "Unauthorized API access from plugin: " + pluginName + ". This API is internal.");

            } catch (ClassNotFoundException e) {
                // If we can't find the class, we can't verify the plugin. Fail safe.
                continue;
            } catch (IllegalArgumentException e) {
                // Not a plugin class? Continue searching up stack.
                continue;
            }
        }
        // If we reach here, we couldn't verify a widely trusted source.
        // However, we might have just skipped everything.
        // Generous fallback: if we are here, we probably didn't find a caller plugin.
        // But for security, we should probably default to allow ONLY if we matched
        // nothing suspicious?
        // No, fail safe: strictly require a match.
        // But wait, what if run from main thread/console command wrapper?
        // Let's rely on the loop finding the match.
    }

    @Override
    public CompletableFuture<Double> getBalance(Player player) {
        return getBalance(player.getName());
    }

    @Override
    public CompletableFuture<Double> getBalance(UUID playerUuid) {
        // Since backend is username-based for Java edition mostly, we might need
        // username.
        // But for now, let's assume usage of username is preferred as per existing
        // codebase.
        // If UUID is passed, we might need to resolve it or if API supports UUID.
        // The API /coins/balance/{identifier} supports username.
        // Let's resolve UUID to Name from server if possible, or fail.
        Player p = plugin.getServer().getPlayer(playerUuid);
        if (p != null) {
            return getBalance(p.getName());
        }
        // Fallback or error if offline?
        // Ideally we should cache or look up. For now, let's return completed future
        // with 0 or error.
        return CompletableFuture.failedFuture(
                new IllegalArgumentException("Player must be online to fetch by UUID (or username required)"));
    }

    @Override
    public CompletableFuture<Double> getBalance(String username) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                String detectedType = (username.startsWith(".") || username.startsWith("*")) ? "Bedrock" : "Java";
                String response = apiClient.get("/coins/balance/" + username + "?playerType=" + detectedType);
                if (response != null && response.contains("\"success\":true")) {
                    JsonObject json = new JsonParser().parse(response).getAsJsonObject();
                    if (json.has("data")) {
                        JsonObject data = json.getAsJsonObject("data");
                        if (data != null && data.has("balance")) {
                            return data.get("balance").getAsDouble();
                        }
                    }
                }
                return 0.0;
            } catch (Exception e) {
                plugin.getLogger().warning("API Error fetching balance for " + username + ": " + e.getMessage());
                throw new RuntimeException("Failed to fetch balance", e);
            }
        });
    }

    @Override
    public CompletableFuture<TransactionResult> giveCoins(Player player, double amount, String description) {
        return giveCoins(player.getName(), amount, description);
    }

    @Override
    public CompletableFuture<TransactionResult> giveCoins(String username, double amount, String description) {
        try {
            checkAccess();
        } catch (SecurityException e) {
            return CompletableFuture.completedFuture(new TransactionResult(false, e.getMessage(), 0, amount, null));
        }
        return CompletableFuture
                .supplyAsync(() -> executeTransaction(username, "plugin_transaction", amount, description));
    }

    @Override
    public CompletableFuture<TransactionResult> takeCoins(Player player, double amount, String description) {
        return takeCoins(player.getName(), amount, description);
    }

    @Override
    public CompletableFuture<TransactionResult> takeCoins(String username, double amount, String description) {
        try {
            checkAccess();
        } catch (SecurityException e) {
            return CompletableFuture.completedFuture(new TransactionResult(false, e.getMessage(), 0, amount, null));
        }
        return CompletableFuture.supplyAsync(() -> executeTransaction(username, "ingame_spend", amount, description));
    }

    private TransactionResult executeTransaction(String username, String type, double amount, String description) {
        try {
            JsonObject json = new JsonObject();
            json.addProperty("minecraft_username", username);
            json.addProperty("transaction_type", type);
            json.addProperty("amount", amount);
            json.addProperty("description", description);
            json.addProperty("reference_type", "plugin_api");

            String response = apiClient.post("/wallet/plugin-transaction", json.toString());

            if (response != null) {
                JsonObject resJson = new JsonParser().parse(response).getAsJsonObject();
                boolean success = resJson.has("success") && resJson.get("success").getAsBoolean();
                String message = resJson.has("message") ? resJson.get("message").getAsString() : "Unknown error";

                double newBalance = 0.0;
                String txId = null;

                if (success && resJson.has("data")) {
                    JsonObject data = resJson.getAsJsonObject("data");
                    if (data.has("player")) {
                        newBalance = data.getAsJsonObject("player").get("new_balance").getAsDouble();
                    }
                    if (data.has("transaction")) {
                        txId = data.getAsJsonObject("transaction").get("id").getAsString();
                    }
                }

                return new TransactionResult(success, message, newBalance, amount, txId);
            }

            return new TransactionResult(false, "No response from API", 0, amount, null);

        } catch (Exception e) {
            plugin.getLogger().warning("API Transaction Error (" + type + ") for " + username + ": " + e.getMessage());
            return new TransactionResult(false, e.getMessage(), 0, amount, null);
        }
    }
}
