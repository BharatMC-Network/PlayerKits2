package net.bharatmc.sync.commands;

import net.bharatmc.sync.BharatSync;
import net.bharatmc.sync.util.MessageManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Map;
import java.util.HashMap;

/**
 * Vote Command Handler - Quick access to voting page
 * Handles /vote command for players
 */
public class VoteCommand implements CommandExecutor {
    
    private final BharatSync plugin;
    
    public VoteCommand(BharatSync plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            // Use MessageManager for proper message formatting
            plugin.getMessageManager().sendMessage(sender, "bmc.player_only");
            return true;
        }
        
        Player player = (Player) sender;
        
        // Send vote page link directly from messages.yml
        plugin.getMessageManager().sendMessageList(player, "bmc.vote.link", null);
        
        return true;
    }
}
