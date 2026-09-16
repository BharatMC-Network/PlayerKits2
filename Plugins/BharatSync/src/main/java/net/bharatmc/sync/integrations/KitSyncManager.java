package net.bharatmc.sync.integrations;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.bharatmc.sync.BharatSync;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

public class KitSyncManager {

    private final BharatSync plugin;
    private final Logger logger;
    private final File linksFile;
    private FileConfiguration linksConfig;
    private final KitScanner scanner;
    private final HttpClient httpClient;
    private final Map<Integer, String> productCache = new ConcurrentHashMap<>();

    public KitSyncManager(BharatSync plugin, HttpClient httpClient) {
        this.plugin = plugin;
        this.logger = plugin.getLogger();
        this.linksFile = new File(plugin.getDataFolder(), "kit_links.yml");
        this.scanner = new KitScanner();
        this.httpClient = httpClient;
        loadLinks();
        startAutoSyncTask();
        fetchProducts();
    }

    private void loadLinks() {
        if (!linksFile.exists()) {
            try {
                linksFile.createNewFile();
            } catch (IOException e) {
                logger.severe("Could not create kit_links.yml!");
            }
        }
        linksConfig = YamlConfiguration.loadConfiguration(linksFile);
    }

    public FileConfiguration getLinksConfig() {
        return linksConfig;
    }

    private void saveLinks() {
        plugin.getAsyncSaver().scheduleSave("kit_links", linksConfig, linksFile);
    }

    public void linkKit(int productId, String kitName) {
        if (!productCache.containsKey(productId)) {
            logger.warning("⚠️ Linking kit '" + kitName + "' to product ID '" + productId + "' which is not in cache.");
        }
        linksConfig.set("links." + kitName + ".id", productId);
        saveLinks();
    }

    public void unlinkKit(String kitName) {
        linksConfig.set("links." + kitName, null);
        saveLinks();
    }

    public java.util.Set<String> getLinkedKits() {
        org.bukkit.configuration.ConfigurationSection section = linksConfig.getConfigurationSection("links");
        return section != null ? section.getKeys(false) : new java.util.HashSet<>();
    }

    /**
     * Set a custom image override for a specific item index in a kit
     */
    public void setSlotOverride(String kitName, int index, String imageUrl) {
        linksConfig.set("links." + kitName + ".overrides." + index, imageUrl);
        saveLinks();
    }

    /**
     * Remove a custom image override
     */
    public void removeSlotOverride(String kitName, int index) {
        linksConfig.set("links." + kitName + ".overrides." + index, null);
        saveLinks();
    }

    /**
     * Gets all overrides for a kit
     */
    public Map<Integer, String> getOverrides(String kitName) {
        Map<Integer, String> overrides = new HashMap<>();
        org.bukkit.configuration.ConfigurationSection section = linksConfig.getConfigurationSection("links." + kitName + ".overrides");
        if (section != null) {
            for (String indexStr : section.getKeys(false)) {
                try {
                    int index = Integer.parseInt(indexStr);
                    overrides.put(index, section.getString(indexStr));
                } catch (NumberFormatException ignored) {}
            }
        }
        return overrides;
    }

    public void syncKit(String kitName, Player admin) {
        int productId = -1;
        if (linksConfig.isConfigurationSection("links." + kitName)) {
            productId = linksConfig.getInt("links." + kitName + ".id", -1);
        } else {
            productId = linksConfig.getInt("links." + kitName, -1);
        }

        if (productId == -1) {
            if (admin != null) admin.sendMessage("§cKit '" + kitName + "' is not linked to any product ID.");
            return;
        }

        // Use Hook to get items
        List<ItemStack> bukkitItems = plugin.getPlayerKitsHook().getKitItems(kitName);

        if (bukkitItems.isEmpty()) {
            if (admin != null) {
                if (!plugin.getPlayerKitsHook().isEnabled()) {
                    admin.sendMessage("§c❌ PlayerKits2 plugin is not detected or not enabled on this server!");
                } else {
                    admin.sendMessage("§cNo items found for kit '" + kitName + "' or kit doesn't exist.");
                    List<String> available = plugin.getPlayerKitsHook().getKitNames();
                    if (!available.isEmpty()) {
                        admin.sendMessage("§7Available kits: §f" + String.join(", ", available));
                    } else {
                        admin.sendMessage("§7No kits found in PlayerKits2. Create kits using §e/kit create <name>§7.");
                    }
                }
            }
            return;
        }

        try {
            JsonArray serialized = scanner.serializeItems(bukkitItems);
            
            // Apply custom image overrides
            org.bukkit.configuration.ConfigurationSection overridesSection = linksConfig.getConfigurationSection("links." + kitName + ".overrides");
            if (overridesSection != null) {
                for (String indexStr : overridesSection.getKeys(false)) {
                    try {
                        int index = Integer.parseInt(indexStr);
                        if (index >= 0 && index < serialized.size()) {
                            serialized.get(index).getAsJsonObject().addProperty("customImage", overridesSection.getString(indexStr));
                        }
                    } catch (NumberFormatException ignored) {}
                }
            }
            
            sendToBackend(productId, serialized, admin);
        } catch (Exception e) {
            logger.severe("Error extracting kit data: " + e.getMessage());
            if (admin != null) admin.sendMessage("§cError extracting kit data. Check console.");
        }
    }

    public void startAutoSyncTask() {
        Bukkit.getScheduler().runTaskTimerAsynchronously(plugin, () -> {
            if (linksConfig.getConfigurationSection("links") == null) return;
            logger.info("🔄 Starting background kit preview sync...");
            for (String kitName : linksConfig.getConfigurationSection("links").getKeys(false)) {
                syncKit(kitName, null);
            }
        }, 20 * 60L, 20 * 60 * 30L); // Start after 1 min, run every 30 mins
    }

    private void sendToBackend(int productId, JsonArray kitData, Player admin) {
        String apiUrl = plugin.getConfigManager().getApiUrl() + "/api/products/sync/" + productId + "/kit";
        String apiKey = plugin.getConfigManager().getApiKey();

        JsonObject payload = new JsonObject();
        payload.add("kit_data", kitData);
        payload.addProperty("show_kit_preview", true);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(apiUrl))
                .header("Content-Type", "application/json")
                .header("x-api-key", apiKey)
                .POST(HttpRequest.BodyPublishers.ofString(payload.toString()))
                .build();

        httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenAccept(response -> {
                    if (response.statusCode() == 200) {
                        logger.info("✅ Successfully synced kit preview for product ID: " + productId);
                        if (admin != null) admin.sendMessage("§a✅ Kit preview synced successfully for Product ID: " + productId + " (" + getProductName(productId) + ")");
                    } else {
                        logger.warning("❌ Failed to sync kit preview. Status: " + response.statusCode() + " | Body: " + response.body());
                        if (admin != null) admin.sendMessage("§c❌ Sync failed! Status: " + response.statusCode());
                    }
                })
                .exceptionally(e -> {
                    logger.severe("Error sending sync request: " + e.getMessage());
                    if (admin != null) admin.sendMessage("§c❌ Network error during sync.");
                    return null;
                });
    }

    public void fetchProducts() {
        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            String apiUrl = plugin.getConfigManager().getApiUrl();
            String apiKey = plugin.getConfigManager().getApiKey();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(apiUrl + "/api/products?limit=1000"))
                    .header("x-api-key", apiKey)
                    .GET()
                    .build();

            httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                    .thenAccept(response -> {
                        if (response.statusCode() == 200) {
                            try {
                                JsonObject root = new JsonParser().parse(response.body()).getAsJsonObject();
                                if (root.has("products") && root.get("products").isJsonArray()) {
                                    JsonArray products = root.getAsJsonArray("products");
                                    productCache.clear();
                                    for (JsonElement element : products) {
                                        JsonObject p = element.getAsJsonObject();
                                        productCache.put(p.get("id").getAsInt(), p.get("name").getAsString());
                                    }
                                    logger.info("✅ Cached " + productCache.size() + " products for kit linking.");
                                } else {
                                    logger.warning("❌ Failed to parse products: 'products' field missing or not an array.");
                                }
                            } catch (Exception e) {
                                logger.warning("❌ Failed to parse products: " + e.getMessage());
                            }
                        } else {
                            logger.warning("❌ Failed to fetch products: " + response.statusCode());
                        }
                    })
                    .exceptionally(e -> {
                        logger.severe("❌ Error fetching products: " + e.getMessage());
                        return null;
                    });
        });
    }

    public void refreshProducts() {
        productCache.clear();
        fetchProducts();
    }

    public List<String> getProductSuggestions(String input) {
        List<String> suggestions = new ArrayList<>();
        for (Map.Entry<Integer, String> entry : productCache.entrySet()) {
            String idStr = String.valueOf(entry.getKey());
            String name = entry.getValue();
            if (idStr.startsWith(input) || name.toLowerCase().contains(input.toLowerCase())) {
                suggestions.add(idStr);
            }
        }
        return suggestions;
    }

    public String getProductName(int id) {
        return productCache.getOrDefault(id, "Unknown Product");
    }
}
