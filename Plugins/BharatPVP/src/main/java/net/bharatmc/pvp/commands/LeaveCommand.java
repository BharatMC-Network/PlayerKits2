package net.bharatmc.pvp.commands;

import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.arena.CombatManager;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;

public class LeaveCommand {

    private final BharatPVP plugin;

    public LeaveCommand(BharatPVP plugin) {
        this.plugin = plugin;
    }

    @Command({"leavefight", "leavematch", "forfeit", "quitmatch", "leave"})
    @Description("Leave the current match or queue")
    public void leaveMatch(Player player) {
        // 1. Check if in Queue first
        if (plugin.getQueueManager().isQueuing(player)) {
            plugin.getQueueManager().removePlayerFromQueue(player);
            player.sendMessage("§cYou have left the matchmaking queue.");
            return;
        }

        // 2. Check if in Match
        CombatManager.DuelMatch match = plugin.getCombatManager().getMatch(player);
        if (match == null) {
            player.sendMessage("§cYou are not in a match.");
            return;
        }

        Player opponent = Bukkit.getPlayer(match.p1.equals(player.getUniqueId()) ? match.p2 : match.p1);
        if (opponent == null) {
            // If opponent is gone, just end it
            plugin.getCombatManager().endMatch(player, player); // This is weird but handles cleanup
            player.sendMessage("§eMatch ended as opponent was missing.");
            return;
        }

        player.sendMessage("§cYou have forfeited the match!");
        opponent.sendMessage("§aYour opponent has forfeited! You win.");
        
        // Count as death for 'player', win for 'opponent'
        plugin.getCombatManager().endMatch(opponent, player);
    }
}
