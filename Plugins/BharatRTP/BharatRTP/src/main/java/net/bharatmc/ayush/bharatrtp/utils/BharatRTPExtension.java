package net.bharatmc.ayush.bharatrtp.utils;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import net.bharatmc.ayush.bharatrtp.BharatRTP;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class BharatRTPExtension extends PlaceholderExpansion {
    private final BharatRTP plugin;

    public BharatRTPExtension(BharatRTP plugin) {
        this.plugin = plugin;
    }

    @Override
    @NotNull
    public String getIdentifier() {
        return "bharatrtp";
    }

    @Override
    @NotNull
    public String getAuthor() {
        return "AYUSH";
    }

    @Override
    @NotNull
    public String getVersion() {
        return plugin.getDescription().getVersion();
    }

    @Override
    public boolean persist() {
        return true; // Keeps the expansion registered on reloads
    }

    @Override
    public boolean canRegister() {
        return true;
    }

    @Override
    @Nullable
    public String onPlaceholderRequest(Player player, @NotNull String params) {
        // Global placeholders that do NOT require a player context
        if (params.toLowerCase().startsWith("zone_time_")) {
            String zoneId = params.substring("zone_time_".length()).toLowerCase();
            return String.valueOf(plugin.getZonePortalManager().getSecondsLeft(zoneId));
        }

        if (params.toLowerCase().startsWith("zone_players_")) {
            String zoneId = params.substring("zone_players_".length()).toLowerCase();
            return String.valueOf(plugin.getZonePortalManager().getPlayerCountInZone(zoneId));
        }

        // Player-specific placeholders
        if (player == null) {
            return "";
        }

        // %bharatrtp_cooldown%
        if (params.equalsIgnoreCase("cooldown")) {
            if (plugin.getCooldownManager().isOnCooldown(player)) {
                return String.valueOf(plugin.getCooldownManager().getRemainingCooldown(player));
            }
            return "0";
        }

        // %bharatrtp_queue_position% (global check first)
        if (params.equalsIgnoreCase("queue_position")) {
            int pos = plugin.getMatchmakingManager().getQueuePosition(player);
            return pos == -1 ? "0" : String.valueOf(pos);
        }

        // %bharatrtp_queue_position_<zone>% (zone-specific check)
        if (params.toLowerCase().startsWith("queue_position_")) {
            String zoneId = params.substring("queue_position_".length()).toLowerCase();
            int pos = plugin.getMatchmakingManager().getQueuePositionInZone(player, zoneId);
            return pos == -1 ? "0" : String.valueOf(pos);
        }

        // %bharatrtp_in_queue% (global check first)
        if (params.equalsIgnoreCase("in_queue")) {
            return plugin.getMatchmakingManager().isInQueue(player) ? "yes" : "no";
        }

        // %bharatrtp_in_queue_<zone>% (zone-specific check)
        if (params.toLowerCase().startsWith("in_queue_")) {
            String zoneId = params.substring("in_queue_".length()).toLowerCase();
            return plugin.getMatchmakingManager().isInQueueOfZone(player, zoneId) ? "yes" : "no";
        }

        return null; // Placeholder not found
    }
}
