package net.bharatmc.pvp.commands;

import net.bharatmc.pvp.BharatPVP;
import revxrsal.commands.annotation.Command;
import org.bukkit.entity.Player;

public class TiersCommand {

    private final BharatPVP plugin;

    public TiersCommand(BharatPVP plugin) {
        this.plugin = plugin;
    }

    @Command("tiers")
    public void tiers(Player player) {
        if (!"LOBBY".equalsIgnoreCase(plugin.getServerType())) {
            player.sendMessage("§cYou can only view the Tiers Dashboard from a Lobby!");
            return;
        }

        net.bharatmc.pvp.ui.TiersDashboardGui.open(player);
    }
}
