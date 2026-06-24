package net.bharatmc.pvp.placeholder;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.ranking.PlayerProfile;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;

public class BharatPVPExpansion extends PlaceholderExpansion {

    private final BharatPVP plugin;
    private final java.util.Map<String, java.util.List<net.bharatmc.pvp.ui.LeaderboardManager.LeaderboardEntry>> leaderboardCache = new java.util.concurrent.ConcurrentHashMap<>();
    private long lastCacheUpdate = 0;

    public BharatPVPExpansion(BharatPVP plugin) {
        this.plugin = plugin;
    }

    @Override
    public @NotNull String getAuthor() {
        return "BharatMC";
    }

    @Override
    public @NotNull String getIdentifier() {
        return "bharatpvp";
    }

    @Override
    public @NotNull String getVersion() {
        return "1.0.0";
    }

    @Override
    public boolean persist() {
        return true;
    }

    @Override
    public String onRequest(OfflinePlayer player, @NotNull String params) {
        if (player == null) return "";

        PlayerProfile profile = plugin.getRankingManager().getProfile(player.getUniqueId());
        if (profile == null) return "Loading...";

        switch (params.toLowerCase()) {
            case "wins":
                return String.valueOf(profile.getGlobalWins());
            case "losses":
                return String.valueOf(profile.getGlobalLosses());
            case "elo":
                return String.valueOf(profile.getGlobalElo());
            case "kills":
                return String.valueOf(profile.getKills());
            case "deaths":
                return String.valueOf(profile.getDeaths());
            case "kdr":
                if (profile.getDeaths() == 0) return String.valueOf(profile.getKills());
                double kdr = (double) profile.getKills() / profile.getDeaths();
                return String.format("%.2f", kdr);
            case "queuing":
                return String.valueOf(plugin.getQueueManager() != null ? plugin.getQueueManager().getQueueCount() : 0);
            case "playstyle":
                return profile.getPlaystyle();
            case "tier":
                return profile.getTierName();
            case "server_id":
                return plugin.getServerId();
            case "server_type":
                return plugin.getServerType();
        }

        // Leaderboard Placeholders: %bharatpvp_top_<stat>_<type>_<rank>%
        // Example: %bharatpvp_top_kills_name_1%, %bharatpvp_top_elo_value_3%
        if (params.startsWith("top_")) {
            checkCache();
            String[] parts = params.split("_");
            if (parts.length < 5) return "";
            
            String stat = parts[1]; // kills, deaths, elo, wins
            String type = parts[2]; // name, value
            try {
                int rank = Integer.parseInt(parts[3]) - 1;
                java.util.List<net.bharatmc.pvp.ui.LeaderboardManager.LeaderboardEntry> list = leaderboardCache.get(stat.toLowerCase());
                
                if (list == null || rank < 0 || rank >= list.size()) return type.equals("name") ? "---" : "0";
                
                return type.equals("name") ? list.get(rank).name() : String.valueOf(list.get(rank).elo());
            } catch (NumberFormatException e) {
                return "";
            }
        }

        return null;
    }

    private void checkCache() {
        if (System.currentTimeMillis() - lastCacheUpdate < 300000) return; // 5 mins
        lastCacheUpdate = System.currentTimeMillis();

        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            leaderboardCache.put("kills", plugin.getDatabaseManager().getTopStats("kills", 10));
            leaderboardCache.put("deaths", plugin.getDatabaseManager().getTopStats("deaths", 10));
            leaderboardCache.put("elo", plugin.getDatabaseManager().getTopStats("elo", 10));
            leaderboardCache.put("wins", plugin.getDatabaseManager().getTopStats("wins", 10));
        });
    }
}
