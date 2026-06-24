package net.bharatmc.pvp.integration;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.ranking.PlayerProfile;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;

public class PlaceholderHook extends PlaceholderExpansion {

    private final BharatPVP plugin;

    public PlaceholderHook(BharatPVP plugin) {
        this.plugin = plugin;
    }

    @Override
    public @NotNull String getIdentifier() {
        return "bharatpvp";
    }

    @Override
    public @NotNull String getAuthor() {
        return "BharatMC";
    }

    @Override
    public @NotNull String getVersion() {
        return plugin.getDescription().getVersion();
    }

    @Override
    public boolean persist() {
        return true;
    }

    @Override
    public String onRequest(OfflinePlayer player, @NotNull String params) {
        if (player == null) return "";

        PlayerProfile profile = plugin.getRankingManager().getProfile(player.getUniqueId());
        if (profile == null) return "0";

        return switch (params.toLowerCase()) {
            case "elo", "rating" -> String.valueOf(profile.getElo());
            case "tier" -> String.valueOf(profile.getTier());
            case "tier_name", "rank" -> profile.getTierName();
            case "kills" -> String.valueOf(profile.getKills());
            case "deaths" -> String.valueOf(profile.getDeaths());
            case "matches" -> String.valueOf(profile.getStats("global").matches);
            case "wins" -> String.valueOf(profile.getStats("global").wins);
            case "losses" -> String.valueOf(profile.getStats("global").matches - profile.getStats("global").wins);
            case "status" -> (player.getPlayer() != null && plugin.getCombatTagManager().isTagged(player.getPlayer())) ? "&cIn Combat" : "&aSafe";
            case "streak" -> String.valueOf(plugin.getFfaManager() != null ? plugin.getFfaManager().getStreak(player.getPlayer()) : 0);
            default -> null;
        };
    }
}
