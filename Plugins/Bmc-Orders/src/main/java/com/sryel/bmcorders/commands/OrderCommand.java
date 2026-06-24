package com.sryel.bmcorders.commands;

import com.sryel.bmcorders.BMCOrders;
import com.sryel.bmcorders.utils.ColorUtil;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class OrderCommand implements CommandExecutor {

    private final BMCOrders plugin;

    public OrderCommand(BMCOrders plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(plugin.getLangManager().get("only-players"));
            return true;
        }

        if (!player.hasPermission("order.use")) {
            player.sendMessage(plugin.getLangManager().get("no-permission"));
            return true;
        }

        if (args.length == 0) {
            plugin.getGuiManager().openOrders(player);
            return true;
        }

        switch (args[0].toLowerCase()) {
            case "mine", "myorders", "my" -> plugin.getGuiManager().openMyOrders(player);
            case "new", "create"          -> plugin.getGuiManager().openNewOrder(player);
            case "reload" -> {
                if (!player.hasPermission("order.admin")) {
                    player.sendMessage(plugin.getLangManager().get("no-permission")); return true;
                }
                plugin.getConfigManager().reload();
                player.sendMessage(plugin.getLangManager().get("plugin-reloaded"));
            }
            case "help" -> {
                player.sendMessage(ColorUtil.color(
                        "&#00fc88&lORDERS HELP\n" +
                        "&#00fc88 » &f/order &8- Open orders menu\n" +
                        "&#00fc88 » &f/order mine &8- View your orders\n" +
                        "&#00fc88 » &f/order new &8- Create a new order\n" +
                        "&#00fc88 » &f/order help &8- Show this menu"));
            }
            default -> {
                player.sendMessage(ColorUtil.color(
                        "&#00fc88&lORDERS HELP\n" +
                        "&#00fc88 » &f/order &8- Open orders menu\n" +
                        "&#00fc88 » &f/order mine &8- View your orders\n" +
                        "&#00fc88 » &f/order new &8- Create a new order\n" +
                        "&#00fc88 » &f/order help &8- Show this menu"));
            }
        }
        return true;
    }
}
