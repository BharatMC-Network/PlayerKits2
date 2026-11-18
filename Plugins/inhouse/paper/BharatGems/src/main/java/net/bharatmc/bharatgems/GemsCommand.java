package net.bharatmc.bharatgems;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import java.util.Collections;
import java.util.List;

/**
 * Command handler for /gems preview catalog menu.
 */
public class GemsCommand implements CommandExecutor, TabCompleter {

    private final BharatGems plugin;

    public GemsCommand(BharatGems plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(plugin.getGemManager().getMessage("only-players"));
            return true;
        }

        if (!player.hasPermission("bharatgems.use")) {
            player.sendMessage(plugin.getGemManager().getMessage("no-permission"));
            return true;
        }

        plugin.getPreviewGUI().open(player);
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        return Collections.emptyList();
    }
}
