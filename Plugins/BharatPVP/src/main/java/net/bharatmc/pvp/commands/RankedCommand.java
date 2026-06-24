package net.bharatmc.pvp.commands;

import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.ui.KitSelectorGui;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Named;
import org.bukkit.entity.Player;

public class RankedCommand {

    private final BharatPVP plugin;

    public RankedCommand(BharatPVP plugin) {
        this.plugin = plugin;
    }

    @Command("ranked")
    public void ranked(Player player, @revxrsal.commands.annotation.Optional @revxrsal.commands.annotation.Named("kit") String kit) {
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
        
        net.bharatmc.pvp.ranking.PlayerProfile profile = plugin.getRankingManager().getProfile(player.getUniqueId());
        if (profile == null) {
            player.sendMessage("§cError finding your stat profile. Please relog.");
            return;
        }

        if (profile.getUnrankedMatches() < 10) {
            int needed = 10 - profile.getUnrankedMatches();
            player.sendMessage("§c§lLOCKED! §7You must play §e" + needed + " §7more Unranked matches before unlocking Ranked!");
            plugin.getRankingManager().playSound(player, org.bukkit.Sound.ENTITY_VILLAGER_NO, 1.0f);
            return;
        }

        // If they have never played a ranked match, show them the Tutorial GUI first
        if (profile.getPlacementMatchesPlayed() == 0 && !player.hasMetadata("SEEN_RANKED_TUTORIAL")) {
            net.bharatmc.pvp.ui.TutorialGui.open(player);
            return;
        }

        if (kit == null || kit.isEmpty()) {
            KitSelectorGui.open(player, true);
        } else {
            int elo = profile.getStats(kit).elo;
            int tier = profile.getStats(kit).tier;
            plugin.getQueueManager().addPlayerToQueue(player, kit, true, elo, tier);
        }
    }
}
