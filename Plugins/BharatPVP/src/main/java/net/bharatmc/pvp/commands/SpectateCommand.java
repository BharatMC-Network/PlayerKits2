package net.bharatmc.pvp.commands;

import net.bharatmc.pvp.BharatPVP;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;

public class SpectateCommand {

    private final BharatPVP plugin;

    public SpectateCommand(BharatPVP plugin) {
        this.plugin = plugin;
    }

    @Command("spectate")
    @Description("Spectate a player currently in a duel")
    public void spectate(Player player, String targetName) {
        Player localTarget = Bukkit.getPlayer(targetName);
        if (localTarget != null) {
            if (localTarget.equals(player)) {
                player.sendMessage("§cYou cannot spectate yourself.");
                return;
            }
            plugin.getSpectateManager().startSpectating(player, localTarget);
            return;
        }

        // Cross-server check
        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            String targetServer = plugin.getRedisManager().getPlayerServer(targetName);
            if (targetServer == null) {
                player.sendMessage("§cPlayer §f" + targetName + " §cis not online.");
                return;
            }

            // Set a hint in Redis for the target server to handle our join as a spectator
            plugin.getRedisManager().syncConnection().async().setex("spectate_hint:" + player.getUniqueId(), 30, targetName);
            
            plugin.getServer().getGlobalRegionScheduler().run(plugin, t -> {
                plugin.getProxyManager().sendToServer(player, targetServer);
                player.sendMessage("§eSending you to §b" + targetServer + " §eto spectate §f" + targetName + "§e...");
            });
        });
    }


    @Command({"stopspectate", "unspectate", "leavespectate"})
    @Description("Stop spectating and return to lobby")
    public void stopSpectate(Player player) {
        plugin.getSpectateManager().stopSpectating(player);
    }
}
