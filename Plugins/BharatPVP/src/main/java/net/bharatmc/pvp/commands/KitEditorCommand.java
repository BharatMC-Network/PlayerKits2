package net.bharatmc.pvp.commands;

import net.bharatmc.pvp.ui.KitEditorGui;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Optional;

public class KitEditorCommand {
    
    @Command("kiteditor")
    public void openEditor(Player player) {
        if (net.bharatmc.pvp.BharatPVP.getInstance().getQueueManager() != null && net.bharatmc.pvp.BharatPVP.getInstance().getQueueManager().isQueuing(player)) {
            player.sendMessage("§cYou cannot open the kit editor while in a queue!");
            return;
        }
        KitEditorGui.open(player);
    }
}
