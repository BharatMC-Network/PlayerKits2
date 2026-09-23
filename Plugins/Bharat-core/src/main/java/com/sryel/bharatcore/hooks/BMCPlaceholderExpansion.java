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

    public BMCPlaceholderExpansion(BharatCore plugin, String identifier) {
        this.plugin = plugin;
        this.identifier = identifier;
        this.balanceCache = Caffeine.newBuilder()
                .expireAfterWrite(5, TimeUnit.SECONDS)
                .maximumSize(1000)
                .build();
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

        String p = params.toLowerCase();

        // 1. Coins & Balance
        if (p.equals("coins") || p.equals("balance") || p.equals("amount")) {
            Double bal = balanceCache.getIfPresent(name);
            if (bal == null && plugin.getStoreModule() != null) {
                // Async fetch to warm cache
                plugin.getStoreModule().getCoinApiClient().getPlayerBalance(name).thenAccept(json -> {
                    if (json != null && json.has("coins")) {
                        balanceCache.put(name, json.get("coins").getAsDouble());
                    }
                });
                return "0";
            }
            return bal != null ? String.valueOf((int) Math.round(bal)) : "0";
        }

        if (p.equals("coins_formatted") || p.equals("balance_formatted")) {
            Double bal = balanceCache.getIfPresent(name);
            return bal != null ? String.format("%,d", (int) Math.round(bal)) : "0";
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
