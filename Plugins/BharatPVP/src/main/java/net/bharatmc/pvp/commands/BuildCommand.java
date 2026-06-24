package net.bharatmc.pvp.commands;

import net.bharatmc.pvp.BharatPVP;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;
import org.bukkit.entity.Player;
import org.bukkit.metadata.FixedMetadataValue;

public class BuildCommand {

    private final BharatPVP plugin;

    public BuildCommand(BharatPVP plugin) {
        this.plugin = plugin;
    }

    @Command("build")
    @Description("Toggle build mode for admins")
    public void toggleBuild(Player player) {
        if (!player.hasPermission("bharatpvp.admin")) {
            player.sendMessage("§cYou do not have permission to use this command.");
            return;
        }

        if (player.hasMetadata("build_mode")) {
            player.removeMetadata("build_mode", plugin);
            player.getInventory().clear();
            plugin.getLobbyHotbarManager().refreshHotbar(player);
            player.sendMessage("§cBuild mode DISABLED. Hotbar restored.");
        } else {
            player.setMetadata("build_mode", new FixedMetadataValue(plugin, true));
            player.getInventory().clear();
            player.sendMessage("§aBuild mode ENABLED. Inventory cleared.");
        }
    }
}
