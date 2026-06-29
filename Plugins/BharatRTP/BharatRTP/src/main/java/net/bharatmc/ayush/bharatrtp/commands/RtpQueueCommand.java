package net.bharatmc.ayush.bharatrtp.commands;

import net.bharatmc.ayush.bharatrtp.BharatRTP;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class RtpQueueCommand implements CommandExecutor {
    private final BharatRTP plugin;

    public RtpQueueCommand(BharatRTP plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Only players can use this command.");
            return true;
        }

        if (!player.hasPermission("bharatrtp.use")) {
            plugin.getMessageUtil().sendMessage(player, "no-permission");
            return true;
        }

        plugin.getGuiManager().openQueueGui(player);
        return true;
    }
}
