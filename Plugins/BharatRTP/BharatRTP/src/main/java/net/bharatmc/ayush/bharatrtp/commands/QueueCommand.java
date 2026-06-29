package net.bharatmc.ayush.bharatrtp.commands;

import net.bharatmc.ayush.bharatrtp.BharatRTP;
import net.bharatmc.ayush.bharatrtp.managers.Zone;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class QueueCommand implements CommandExecutor, TabCompleter {
    private final BharatRTP plugin;

    public QueueCommand(BharatRTP plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Only players can use this command.");
            return true;
        }

        if (args.length == 0) {
            plugin.getGuiManager().openQueueGui(player);
            return true;
        }

        if (args[0].equalsIgnoreCase("join")) {
            if (args.length < 2) {
                player.sendMessage("§cUsage: /rtpqueue join <zone>");
                return true;
            }
            
            String zoneId = args[1];
            Zone zone = plugin.getZoneManager().getZone(zoneId);

            if (zone == null) {
                plugin.getMessageUtil().sendMessage(player, "invalid-zone");
                return true;
            }

            if (Math.abs(zone.maxX() - zone.minX()) <= 100 && Math.abs(zone.maxZ() - zone.minZ()) <= 100) {
                player.sendMessage("§cYou cannot join the matchmaking queue for physical drop zones!");
                return true;
            }

            if (!zone.queueEnabled() && !player.hasPermission("bharatrtp.bypass." + zone.id())) {
                plugin.getMessageUtil().sendMessage(player, "zone-disabled");
                return true;
            }

            plugin.getMatchmakingManager().joinQueue(player, zone);
            return true;
        }

        if (args[0].equalsIgnoreCase("leave")) {
            plugin.getMatchmakingManager().leaveQueue(player);
            player.sendMessage("§aYou have left the RTP queue.");
            return true;
        }

        return true;
    }

    @Override
    public List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String alias, @NotNull String[] args) {
        List<String> completions = new ArrayList<>();
        if (args.length == 1) {
            completions.add("join");
            completions.add("leave");
        } else if (args.length == 2 && args[0].equalsIgnoreCase("join")) {
            for (Zone zone : plugin.getZoneManager().getZones().values()) {
                if (zone.queueEnabled() || sender.hasPermission("bharatrtp.bypass." + zone.id())) {
                    if (Math.abs(zone.maxX() - zone.minX()) <= 100 && Math.abs(zone.maxZ() - zone.minZ()) <= 100) {
                        continue;
                    }
                    completions.add(zone.id());
                }
            }
        }
        return completions;
    }
}
