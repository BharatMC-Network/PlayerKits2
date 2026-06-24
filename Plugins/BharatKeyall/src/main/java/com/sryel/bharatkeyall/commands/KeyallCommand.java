package com.sryel.bharatkeyall.commands;

import com.sryel.bharatkeyall.BharatKeyall;
import com.sryel.bharatkeyall.manager.KeyallManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class KeyallCommand implements CommandExecutor {

    private final BharatKeyall plugin;

    public KeyallCommand(BharatKeyall plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("bharatkeyall.admin")) {
            sender.sendMessage(plugin.getKeyallManager().format(plugin.getConfig().getString("messages.no-permission"), null));
            return true;
        }

        if (args.length == 0) {
            sender.sendMessage(plugin.getKeyallManager().format("&cUsage: /keyall <reload|manual|run|broadcast|title>", null));
            return true;
        }

        if (args[0].equalsIgnoreCase("reload")) {
            plugin.getKeyallManager().loadConfig();
            sender.sendMessage(plugin.getKeyallManager().format(plugin.getConfig().getString("messages.prefix") + plugin.getConfig().getString("messages.reloaded"), null));
            return true;
        }

        if (args[0].equalsIgnoreCase("manual")) {
            
            if (args.length < 2) {
                sender.sendMessage(plugin.getKeyallManager().format("&cUsage: /keyall manual <tier (e.g. 50)>", null));
                return true;
            }
            
            try {
                int target = Integer.parseInt(args[1]);
                KeyallManager.MilestoneTier tier = plugin.getKeyallManager().getTierByTarget(target);
                
                if (tier != null) {
                    plugin.getKeyallManager().triggerKeyall(tier, true);
                    sender.sendMessage(plugin.getKeyallManager().format(plugin.getConfig().getString("messages.prefix") + plugin.getConfig().getString("messages.manual-keyall"), null));
                } else {
                    sender.sendMessage(plugin.getKeyallManager().format("&cThat tier doesn't exist in config.yml.", null));
                }
            } catch (NumberFormatException e) {
                sender.sendMessage(plugin.getKeyallManager().format("&cTier must be a number.", null));
            }
            
            return true;
        }

        if (args[0].equalsIgnoreCase("broadcast")) {
            if (args.length < 2) {
                sender.sendMessage(plugin.getKeyallManager().format("&cUsage: /keyall broadcast <message>", null));
                return true;
            }
            StringBuilder msg = new StringBuilder();
            for (int i = 1; i < args.length; i++) {
                msg.append(args[i]).append(" ");
            }
            String prefix = plugin.getConfig().getString("messages.prefix", "");
            org.bukkit.Bukkit.broadcastMessage(plugin.getKeyallManager().format(prefix + msg.toString().trim(), null));
            return true;
        }

        if (args[0].equalsIgnoreCase("title")) {
            if (args.length < 2) {
                sender.sendMessage(plugin.getKeyallManager().format("&cUsage: /keyall title <title>|<subtitle>", null));
                return true;
            }
            StringBuilder msg = new StringBuilder();
            for (int i = 1; i < args.length; i++) {
                msg.append(args[i]).append(" ");
            }
            String fullStr = msg.toString().trim();
            String t = fullStr;
            String s = "";
            if (fullStr.contains("|")) {
                String[] split = fullStr.split("\\|", 2);
                t = split[0];
                s = split[1];
            }
            
            for (org.bukkit.entity.Player p : org.bukkit.Bukkit.getOnlinePlayers()) {
                p.sendTitle(plugin.getKeyallManager().format(t, p), plugin.getKeyallManager().format(s, p), 10, 70, 20);
            }
            sender.sendMessage(plugin.getKeyallManager().format("&aTitle sent to all players.", null));
            return true;
        }

        if (args[0].equalsIgnoreCase("run")) {
            if (args.length < 2) {
                sender.sendMessage(plugin.getKeyallManager().format("&cUsage: /keyall run <[CONSOLE]|[PLAYER]> <command>", null));
                return true;
            }

            StringBuilder cmdBuilder = new StringBuilder();
            for (int i = 1; i < args.length; i++) {
                cmdBuilder.append(args[i]).append(" ");
            }
            String fullCmd = cmdBuilder.toString().trim();

            if (fullCmd.toUpperCase().startsWith("[CONSOLE]")) {
                String cmdToRun = fullCmd.substring(9).trim();
                org.bukkit.Bukkit.dispatchCommand(org.bukkit.Bukkit.getConsoleSender(), cmdToRun);
                sender.sendMessage(plugin.getKeyallManager().format("&aExecuted console command: &f" + cmdToRun, null));
            } else {
                String cmdToRun = fullCmd;
                if (fullCmd.toUpperCase().startsWith("[PLAYER]")) {
                    cmdToRun = fullCmd.substring(8).trim();
                }

                int count = 0;
                for (org.bukkit.entity.Player p : org.bukkit.Bukkit.getOnlinePlayers()) {
                    org.bukkit.Bukkit.dispatchCommand(org.bukkit.Bukkit.getConsoleSender(), cmdToRun.replace("{player}", p.getName()));
                    count++;
                }
                sender.sendMessage(plugin.getKeyallManager().format("&aExecuted player command for &f" + count + " &aplayers: &f" + cmdToRun, null));
            }
            return true;
        }

        return true;
    }
}
