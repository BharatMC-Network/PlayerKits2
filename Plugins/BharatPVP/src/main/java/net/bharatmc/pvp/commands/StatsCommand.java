package net.bharatmc.pvp.commands;

import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.ranking.PlayerProfile;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Default;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.bukkit.annotation.CommandPermission;

public class StatsCommand {

    private final BharatPVP plugin;

    public StatsCommand(BharatPVP plugin) {
        this.plugin = plugin;
    }

    @Command({"stats", "statistics"})
    @Description("View your own or others pvp statistics")
    @CommandPermission("bharatpvp.stats")
    public void showStats(Player player, @Default("me") String target) {

        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            Player targetPlayer = target.equalsIgnoreCase("me") ? player : org.bukkit.Bukkit.getPlayer(target);
            java.util.UUID uuid = targetPlayer != null ? targetPlayer.getUniqueId() : null;
            
            // If offline, we might want to fetch from DB, but for now let's use the profile if loaded
            PlayerProfile profile = plugin.getRankingManager().getProfile(uuid != null ? uuid : player.getUniqueId());
            
            if (profile == null) {
                player.sendMessage("§cPlayer not found or stats not loaded.");
                return;
            }

            player.sendMessage("§8§m----------------------------------------");
            player.sendMessage("§b§lStatistics: §f" + profile.getUuid()); 
            player.sendMessage("");
            
            profile.getModeStatsMap().forEach((mode, stats) -> {
                player.sendMessage(" §e§l" + mode.toUpperCase());
                player.sendMessage("  §7Elo: §f" + stats.elo);
                player.sendMessage("  §7Matches: §f" + stats.matches + " §8(§a" + stats.wins + "W §7/ §c" + (stats.matches - stats.wins) + "L§8)");
                double winRate = stats.matches == 0 ? 0 : (stats.wins * 100.0 / stats.matches);
                player.sendMessage("  §7Win Rate: §f" + String.format("%.1f", winRate) + "%");
                player.sendMessage("");
            });
            player.sendMessage("§8§m----------------------------------------");
        });
    }
}
