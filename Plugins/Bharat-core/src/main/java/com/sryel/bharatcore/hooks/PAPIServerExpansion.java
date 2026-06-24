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

        // %server_online% — visible player count (vanished excluded)
        if (identifier.equalsIgnoreCase("online")) {
            long visible = Bukkit.getOnlinePlayers().stream()
                    .filter(p -> !plugin.getStaffManager().isVanished(p.getUniqueId()))
                    .count();
            return String.valueOf(visible);
        }

        // %server_max_players%
        if (identifier.equalsIgnoreCase("max_players")) {
            return String.valueOf(Bukkit.getMaxPlayers());
        }

        // %server_online_total% — real total including vanished (for admin panels etc.)
        if (identifier.equalsIgnoreCase("online_total")) {
            return String.valueOf(Bukkit.getOnlinePlayers().size());
        }

        // Return null → PAPI will fall back to any other registered "server" expansion
        // for identifiers we don't handle (tps, ram, motd, etc.)
        return null;
    }
}
