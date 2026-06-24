package com.sryel.bmcorders.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class OrderTabCompleter implements TabCompleter {

    private static final List<String> USER_SUBS = Arrays.asList("mine", "new", "help");
    private static final List<String> ADMIN_SUBS = Arrays.asList("mine", "new", "help", "reload");

    @Override
    public List<String> onTabComplete(CommandSender sender, Command cmd, String label, String[] args) {
        if (args.length == 1) {
            String prefix = args[0].toLowerCase();
            List<String> pool = sender.hasPermission("order.admin") ? ADMIN_SUBS : USER_SUBS;
            return pool.stream().filter(s -> s.startsWith(prefix)).collect(Collectors.toList());
        }
        return List.of();
    }
}
