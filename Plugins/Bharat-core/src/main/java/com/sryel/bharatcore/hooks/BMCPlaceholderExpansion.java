package com.sryel.bharatcore.hooks;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.sryel.bharatcore.BharatCore;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.TimeUnit;

/**
 * Provides %bmc_<param>% and %bharatsync_<param>% placeholders for backwards compatibility
 * with all menus, scoreboards, and chat layouts.
 */
public class BMCPlaceholderExpansion extends PlaceholderExpansion {

    private final BharatCore plugin;
    private final String identifier;
    private final Cache<String, Double> balanceCache;
    private final java.util.Set<String> pendingFetches;

    public BMCPlaceholderExpansion(BharatCore plugin, String identifier) {
        this.plugin = plugin;
        this.identifier = identifier;
        this.balanceCache = Caffeine.newBuilder()
                .expireAfterWrite(5, TimeUnit.SECONDS)
                .maximumSize(1000)
                .build();
        this.pendingFetches = java.util.concurrent.ConcurrentHashMap.newKeySet();
    }

    private void warmCache(String name) {
        if (!pendingFetches.add(name)) {
            // Request is already in-flight, avoid duplicate HTTP calls
            return;
        }

        if (plugin.getStoreModule() == null || plugin.getStoreModule().getCoinApiClient() == null) {
            pendingFetches.remove(name);
            return;
        }

        plugin.getStoreModule().getCoinApiClient().getPlayerBalance(name)
            .thenAccept(json -> {
                if (json != null) {
                    double val = 0.0;
                    if (json.has("coins")) {
                        val = json.get("coins").getAsDouble();
                    } else if (json.has("balance")) {
                        val = json.get("balance").getAsDouble();
                    } else if (json.has("data") && json.get("data").isJsonObject()) {
                        com.google.gson.JsonObject data = json.getAsJsonObject("data");
                        if (data.has("balance")) {
                            val = data.get("balance").getAsDouble();
                        } else if (data.has("coins")) {
                            val = data.get("coins").getAsDouble();
                        }
                    }
                    balanceCache.put(name, val);
                }
            })
            .whenComplete((res, ex) -> pendingFetches.remove(name));
    }

    @Override
    public @NotNull String getIdentifier() {
        return identifier;
    }

    @Override
    public @NotNull String getAuthor() {
        return "BharatMC";
    }

    @Override
    public @NotNull String getVersion() {
        return plugin.getPluginMeta().getVersion();
    }

    @Override
    public boolean persist() {
        return true;
    }

    @Override
    public String onRequest(OfflinePlayer player, @NotNull String params) {
        if (player == null) return "";
        String name = player.getName();
        if (name == null) return "";

        String p = params.toLowerCase().trim();

        // 1. Coins & Balance (%bmc_coins%, %bmc_balance%, %bmc_amount%, %coins_balance%, %coins%)
        if (p.isEmpty() || p.equals("coins") || p.equals("balance") || p.equals("amount")) {
            Double bal = balanceCache.getIfPresent(name);
            if (bal == null) {
                warmCache(name);
                return "0";
            }
            return String.valueOf((int) Math.round(bal));
        }

        if (p.equals("coins_formatted") || p.equals("balance_formatted")) {
            Double bal = balanceCache.getIfPresent(name);
            if (bal == null) {
                warmCache(name);
                return "0";
            }
            return String.format("%,d", (int) Math.round(bal));
        }

        // 2. Server details
        if (p.equals("server") || p.equals("server_name") || p.equals("current_server")) {
            return plugin.getConfig().getString("server-name", "survival");
        }

        if (p.equals("store_url")) {
            return plugin.getConfig().getString("modules.store.url", "https://store.bharatmc.net");
        }

        // 3. Status
        if (p.equals("status") || p.equals("status_text")) {
            return "Online";
        }
        if (p.equals("status_color")) {
            return "&a";
        }

        return null;
    }
}
