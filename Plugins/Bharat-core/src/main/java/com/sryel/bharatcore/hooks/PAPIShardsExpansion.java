package com.sryel.bharatcore.hooks;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.model.PlayerProfile;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;

public class PAPIShardsExpansion extends PlaceholderExpansion {

    private final BharatCore plugin;

    public PAPIShardsExpansion(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Override
    public @NotNull String getIdentifier() {
        return "shards";
    }

    @Override
    public @NotNull String getAuthor() {
        return "brdshado";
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
    public String onRequest(OfflinePlayer player, @NotNull String identifier) {
        if (player == null) return "";
        PlayerProfile profile = plugin.getProfileManager().getProfile(player.getUniqueId());
        if (profile == null) return "0";

        if (identifier.equalsIgnoreCase("balance")) {
            return String.format("%.2f", profile.getShards());
        }
        
        if (identifier.equalsIgnoreCase("formatted")) {
            return plugin.getShardsManager().format(profile.getShards());
        }

        if (identifier.equalsIgnoreCase("session")) {
            return String.format("%.2f", plugin.getAfkZoneManager().getSessionEarnings(player.getUniqueId()));
        }

        if (identifier.equalsIgnoreCase("session_formatted")) {
            return plugin.getShardsManager().format(plugin.getAfkZoneManager().getSessionEarnings(player.getUniqueId()));
        }

        return null;
    }
}
