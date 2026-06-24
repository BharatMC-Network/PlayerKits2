package net.bharatmc.pvp.commands;

import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.annotation.Optional;
import revxrsal.commands.bukkit.annotation.CommandPermission;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;

public class MiscCommand {

    @Command("ping")
    @Description("Check your or another player's latency")
    public void ping(Player sender, @Optional Player target) {
        Player p = (target == null) ? sender : target;
        int ping = p.getPing();
        sender.sendMessage("§e" + p.getName() + "'s §7ping: §a" + ping + "ms");
    }

    @Command("fly")
    @CommandPermission("bharatpvp.admin")
    @Description("Toggle flight mode")
    public void fly(Player player) {
        boolean flight = !player.getAllowFlight();
        player.setAllowFlight(flight);
        player.setFlying(flight);
        player.sendMessage("§aFlight mode: " + (flight ? "§2Enabled" : "§cDisabled"));
    }
    
    @Command("spawn")
    @Description("Return to the lobby spawn")
    public void spawn(Player player) {
        player.performCommand("lobby");
    }

    @Command("trim")
    @Description("Open the armor trim editor")
    public void trim(Player player) {
        net.bharatmc.pvp.ui.TrimEditorGui.openArmorSelector(player);
    }
}
