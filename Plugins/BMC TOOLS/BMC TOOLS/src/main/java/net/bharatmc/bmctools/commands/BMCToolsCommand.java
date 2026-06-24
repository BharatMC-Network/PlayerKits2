package net.bharatmc.bmctools.commands;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.bharatmc.bmctools.BMCToolsPlugin;
import net.bharatmc.bmctools.items.CustomItemService;
import net.bharatmc.bmctools.items.ToolType;
import net.bharatmc.bmctools.tracking.ExpirationTracker;
import net.bharatmc.bmctools.util.Chat;
import net.bharatmc.bmctools.util.TimeUtil;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public final class BMCToolsCommand implements CommandExecutor, TabCompleter {
    private final BMCToolsPlugin plugin;
    private final CustomItemService itemService;
    private final ExpirationTracker tracker;

    public BMCToolsCommand(BMCToolsPlugin plugin, CustomItemService itemService, ExpirationTracker tracker) {
        this.plugin = plugin;
        this.itemService = itemService;
        this.tracker = tracker;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("bmctools.admin")) {
            sender.sendMessage(itemService.message("No_Permission"));
            return true;
        }

        if (args.length == 1 && "reload".equalsIgnoreCase(args[0])) {
            plugin.reloadConfig();
            tracker.start();
            sender.sendMessage(itemService.message("Reloaded"));
            return true;
        }

        if (args.length < 3 || args.length > 4 || !"give".equalsIgnoreCase(args[0])) {
            sender.sendMessage(itemService.message("Invalid_Command"));
            return true;
        }

        Player target = Bukkit.getPlayerExact(args[1]);
        if (target == null) {
            sender.sendMessage(itemService.message("Player_Not_Found"));
            return true;
        }

        ToolType type = ToolType.fromArgument(args[2]);
        if (type == null) {
            sender.sendMessage(itemService.message("Invalid_Tool"));
            return true;
        }

        String durationText = args.length == 4 ? args[3] : "Permanent";
        long expiresAt = args.length == 4 ? TimeUtil.toExpirationTimestamp(args[3], System.currentTimeMillis()) : -1L;
        if (expiresAt == -2L) {
            sender.sendMessage(itemService.message("Invalid_Duration"));
            return true;
        }

        ItemStack item = itemService.createTool(type, expiresAt, durationText);
        if (target.getInventory().firstEmpty() == -1) {
            target.getWorld().dropItemNaturally(target.getLocation(), item);
            sender.sendMessage(itemService.message("Inventory_Full").replace("%player%", target.getName()));
        } else {
            target.getInventory().addItem(item);
        }

        String message = itemService.message("Given_Item")
                .replace("%player%", target.getName())
                .replace("%item%", args[2])
                .replace("%duration%", durationText);
        sender.sendMessage(message);
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (!sender.hasPermission("bmctools.admin")) {
            return Collections.emptyList();
        }
        if (args.length == 1) {
            return match(args[0], Arrays.asList("give", "reload"));
        }
        if (args.length == 2 && "give".equalsIgnoreCase(args[0])) {
            List<String> names = new ArrayList<String>();
            for (Player player : Bukkit.getOnlinePlayers()) {
                names.add(player.getName());
            }
            return match(args[1], names);
        }
        if (args.length == 3 && "give".equalsIgnoreCase(args[0])) {
            return match(args[2], Arrays.asList("pickaxe", "axe", "hoe", "pearl"));
        }
        if (args.length == 4 && "give".equalsIgnoreCase(args[0])) {
            return match(args[3], Arrays.asList("30m", "12h", "1d", "7d12h", "30d", "permanent"));
        }
        return Collections.emptyList();
    }

    private List<String> match(String token, List<String> values) {
        List<String> matches = new ArrayList<String>();
        String lower = token == null ? "" : token.toLowerCase();
        for (String value : values) {
            if (value.toLowerCase().startsWith(lower)) {
                matches.add(Chat.color(value));
            }
        }
        return matches;
    }
}
