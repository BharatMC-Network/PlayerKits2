package net.bharatmc.pvp.commands;

import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.ui.KitSelectorGui;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Named;
import org.bukkit.entity.Player;

public class UnrankedCommand {

    private final BharatPVP plugin;

    public UnrankedCommand(BharatPVP plugin) {
        this.plugin = plugin;
    }

    @Command("unranked")
    public void unranked(Player player, @revxrsal.commands.annotation.Optional @revxrsal.commands.annotation.Named("kit") String kit) {
        if (!"LOBBY".equalsIgnoreCase(plugin.getServerType())) {
            player.sendMessage("§cYou can only queue from a Lobby!");
            return;
        }

        if (player.hasMetadata("EDITING_KIT")) {
            player.sendMessage("§cYou cannot join the queue while editing a kit!");
            return;
        }

        if (plugin.getQueueManager().isQueuing(player)) {
            player.sendMessage("§cYou are already in a queue!");
            return;
        }
        
        if (kit == null || kit.isEmpty()) {
            KitSelectorGui.open(player, false);
        } else {
            // Fetch Elo/Tier
            int elo = 1000;
            int tier = 0;
            net.bharatmc.pvp.ranking.PlayerProfile profile = plugin.getRankingManager().getProfile(player.getUniqueId());
            if (profile != null) {
                elo = profile.getStats(kit).elo;
                tier = profile.getStats(kit).tier;
            }
            
            plugin.getQueueManager().addPlayerToQueue(player, kit, false, elo, tier);
        }
    }
}
