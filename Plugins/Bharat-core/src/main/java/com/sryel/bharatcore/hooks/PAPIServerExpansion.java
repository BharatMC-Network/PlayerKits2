package com.sryel.bharatcore.hooks;

import com.sryel.bharatcore.BharatCore;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;

/**
 * Registers under the "server" identifier — same as PAPI's built-in Server Expansion.
 *
 * Because PlaceholderAPI uses the LAST registered expansion for a given identifier,
 * this expansion overrides %server_online% and %server_max_players% to properly
 * exclude vanished staff from the count.
 *
 * All other %server_*% placeholders fall through to null so PAPI's own Server
 * Expansion (if installed) handles them as a fallback.
 *
 * LOCAL PLACEHOLDERS (single-server only, use for per-server displays):
 *   %server_online%          → players on this backend server (vanished excluded)
 *   %server_max_players%     → this server's max-players from server.properties
 *   %server_online_total%    → players on this backend server (vanished included)
 */
public class PAPIServerExpansion extends PlaceholderExpansion {

    private final BharatCore plugin;

    public PAPIServerExpansion(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Override public boolean canRegister() { return true; }
    // persist() = true keeps this registered across /papi reload
    @Override public boolean persist() { return true; }
    @Override public @NotNull String getAuthor() { return "brdshado"; }
    @Override public @NotNull String getIdentifier() { return "server"; }
    @Override public @NotNull String getVersion() { return plugin.getPluginMeta().getVersion(); }

    @Override
    public String onRequest(OfflinePlayer player, @NotNull String identifier) {

        // ─────────────────────────────────────────────────────────────────
        // LOCAL PLACEHOLDERS — sourced from this backend server only
        // ─────────────────────────────────────────────────────────────────

        // %server_online% — visible player count on this backend (vanished excluded)
        if (identifier.equalsIgnoreCase("online")) {
            long visible = Bukkit.getOnlinePlayers().stream()
                    .filter(p -> !plugin.getStaffManager().isVanished(p.getUniqueId()))
                    .count();
            return String.valueOf(visible);
        }

        // %server_max_players% — this backend server's max-players from server.properties
        if (identifier.equalsIgnoreCase("max_players")) {
            return String.valueOf(Bukkit.getMaxPlayers());
        }

        // %server_online_total% — real total on this backend including vanished (for admin panels)
        if (identifier.equalsIgnoreCase("online_total")) {
            return String.valueOf(Bukkit.getOnlinePlayers().size());
        }

        // ─────────────────────────────────────────────────────────────────
        // NETWORK PLACEHOLDERS — authoritative Velocity network state
        // ─────────────────────────────────────────────────────────────────

        // %server_network_online% — authoritative Velocity network player count
        if (identifier.equalsIgnoreCase("network_online")) {
            return getNetworkOnline();
        }

        // %server_network_max% — authoritative Velocity show-max-players
        if (identifier.equalsIgnoreCase("network_max")) {
            return getNetworkMax();
        }

        // Return null → PAPI will fall back to any other registered "server" expansion
        // for identifiers we don't handle (tps, ram, motd, etc.)
        return null;
    }

    // Display-only in-memory caches (1000ms TTL) to prevent PAPI spam from stressing Redis connection pool
    private volatile String cachedNetworkOnline = null;
    private volatile long lastNetworkOnlineFetch = 0L;

    private volatile String cachedNetworkMax = null;
    private volatile long lastNetworkMaxFetch = 0L;

    private String getNetworkOnline() {
        long now = System.currentTimeMillis();
        if (cachedNetworkOnline != null && (now - lastNetworkOnlineFetch) < 1000L) {
            return cachedNetworkOnline;
        }

        if (plugin.getRedisManager() == null || !plugin.getRedisManager().isEnabled()) {
            return cachedNetworkOnline != null ? cachedNetworkOnline : "-";
        }

        try {
            String val = plugin.getRedisManager().get("bharatmc:network:online");
            if (val != null && !val.trim().isEmpty()) {
                cachedNetworkOnline = val.trim();
                lastNetworkOnlineFetch = now;
                return cachedNetworkOnline;
            }
        } catch (Throwable ignored) {}

        // Fallback behavior: retain last known network value for a very short period, or return "-"
        // NEVER return Bukkit.getOnlinePlayers() to avoid turning network count into local backend count.
        if (cachedNetworkOnline != null && (now - lastNetworkOnlineFetch) < 15000L) {
            return cachedNetworkOnline;
        }
        return "-";
    }

    private String getNetworkMax() {
        long now = System.currentTimeMillis();
        if (cachedNetworkMax != null && (now - lastNetworkMaxFetch) < 5000L) {
            return cachedNetworkMax;
        }

        if (plugin.getRedisManager() == null || !plugin.getRedisManager().isEnabled()) {
            return cachedNetworkMax != null ? cachedNetworkMax : "-";
        }

        try {
            String val = plugin.getRedisManager().get("bharatmc:network:max");
            if (val != null && !val.trim().isEmpty()) {
                cachedNetworkMax = val.trim();
                lastNetworkMaxFetch = now;
                return cachedNetworkMax;
            }
        } catch (Throwable ignored) {}

        // Fallback behavior: retain last known value, or "-"
        if (cachedNetworkMax != null && (now - lastNetworkMaxFetch) < 30000L) {
            return cachedNetworkMax;
        }
        return "-";
    }
}

