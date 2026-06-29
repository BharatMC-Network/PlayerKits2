package net.bharatmc.ayush.bharatrtp.commands;

import net.bharatmc.ayush.bharatrtp.BharatRTP;
import net.bharatmc.ayush.bharatrtp.managers.Zone;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class ZoneCommand implements CommandExecutor, TabCompleter {
    private final BharatRTP plugin;

    public ZoneCommand(BharatRTP plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Only players can use this command.");
            return true;
        }

        if (!player.hasPermission("bharatrtp.admin")) {
            plugin.getMessageUtil().sendMessage(player, "no-permission");
            return true;
        }

        if (args.length == 0) {
            player.sendMessage("§8» §b§lRTP Zone Menu");
            player.sendMessage("§cUsage: /rtpzone wand");
            player.sendMessage("§cUsage: /rtpzone create <name> <target-world> <time>");
            player.sendMessage("§cUsage: /rtpzone list");
            player.sendMessage("§cUsage: /rtpzone delete <name>");
            player.sendMessage("§cUsage: /rtpzone trigger <zone> <add/remove/clear/list> [block]");
            return true;
        }

        if (args[0].equalsIgnoreCase("wand")) {
            player.getInventory().addItem(plugin.getWandManager().getWand());
            player.sendMessage("§aRTP Zone Wand given!");
            return true;
        }

        if (args[0].equalsIgnoreCase("list")) {
            player.sendMessage("§8» §b§lActive RTP Zones:");
            int count = 0;
            for (Zone zone : plugin.getZoneManager().getZones().values()) {
                if (zone.maxX() == -999999) continue; // Hide default command worlds
                player.sendMessage("§8- §e" + zone.id() + " §7(Target: " + zone.targetWorld() + ", Interval: " + zone.queueTime() + "s)");
                count++;
            }
            if (count == 0) {
                player.sendMessage("§7No active physical drop zones created yet.");
            }
            return true;
        }

        if (args[0].equalsIgnoreCase("delete")) {
            if (args.length < 2) {
                player.sendMessage("§cUsage: /rtpzone delete <name>");
                return true;
            }
            String name = args[1];
            Zone zone = plugin.getZoneManager().getZone(name);
            if (zone == null || zone.maxX() == -999999) {
                player.sendMessage("§cZone '§e" + name + "§c' does not exist!");
                return true;
            }
            plugin.getZoneManager().deleteZone(name);
            player.sendMessage("§aZone '§e" + name + "§a' has been deleted.");
            return true;
        }

        if (args[0].equalsIgnoreCase("trigger")) {
            if (args.length < 3) {
                player.sendMessage("§cUsage: /rtpzone trigger <zone> <add/remove/clear/list> [block]");
                return true;
            }

            String zoneId = args[1];
            Zone zone = plugin.getZoneManager().getZone(zoneId);
            if (zone == null || zone.maxX() == -999999) {
                player.sendMessage("§cZone '§e" + zoneId + "§c' does not exist!");
                return true;
            }

            String action = args[2];

            if (action.equalsIgnoreCase("list")) {
                player.sendMessage("§8» §b§lTrigger Blocks for " + zone.id() + ":");
                if (zone.triggerBlocks() == null || zone.triggerBlocks().isEmpty()) {
                    player.sendMessage("§7No specific trigger blocks configured. Any block triggers RTP.");
                } else {
                    for (String tb : zone.triggerBlocks()) {
                        player.sendMessage("§8- §e" + tb);
                    }
                }
                return true;
            }

            if (action.equalsIgnoreCase("clear")) {
                plugin.getZoneManager().clearTriggerBlocks(zone.id());
                player.sendMessage("§aCleared all trigger blocks for '§e" + zone.id() + "§a'. Now any block inside the zone will trigger RTP.");
                return true;
            }

            if (action.equalsIgnoreCase("add")) {
                String blockName;
                if (args.length >= 4) {
                    blockName = args[3].toUpperCase();
                } else {
                    // Try item in hand
                    org.bukkit.inventory.ItemStack hand = player.getInventory().getItemInMainHand();
                    if (hand != null && !hand.getType().isAir()) {
                        blockName = hand.getType().name();
                    } else {
                        // Try block player is looking at
                        org.bukkit.block.Block target = player.getTargetBlockExact(5);
                        if (target != null && !target.getType().isAir()) {
                            blockName = target.getType().name();
                        } else {
                            player.sendMessage("§cPlease hold a block, look at a block, or specify the block name!");
                            return true;
                        }
                    }
                }

                org.bukkit.Material mat = org.bukkit.Material.matchMaterial(blockName);
                if (mat == null || !mat.isBlock()) {
                    player.sendMessage("§c'§e" + blockName + "§c' is not a valid block material!");
                    return true;
                }

                plugin.getZoneManager().addTriggerBlock(zone.id(), mat.name());
                player.sendMessage("§aAdded §e" + mat.name() + "§a as a trigger block for zone '§e" + zone.id() + "§a'!");
                return true;
            }

            if (action.equalsIgnoreCase("remove")) {
                String blockName;
                if (args.length >= 4) {
                    blockName = args[3].toUpperCase();
                } else {
                    // Try item in hand
                    org.bukkit.inventory.ItemStack hand = player.getInventory().getItemInMainHand();
                    if (hand != null && !hand.getType().isAir()) {
                        blockName = hand.getType().name();
                    } else {
                        // Try block player is looking at
                        org.bukkit.block.Block target = player.getTargetBlockExact(5);
                        if (target != null && !target.getType().isAir()) {
                            blockName = target.getType().name();
                        } else {
                            player.sendMessage("§cPlease hold a block, look at a block, or specify the block name!");
                            return true;
                        }
                    }
                }

                plugin.getZoneManager().removeTriggerBlock(zone.id(), blockName);
                player.sendMessage("§aRemoved §e" + blockName + "§a from trigger blocks for zone '§e" + zone.id() + "§a'.");
                return true;
            }

            player.sendMessage("§cUnknown action! Usage: /rtpzone trigger <zone> <add/remove/clear/list> [block]");
            return true;
        }

        if (args[0].equalsIgnoreCase("create")) {
            if (args.length < 4) {
                player.sendMessage("§cUsage: /rtpzone create <name> <target-world> <time> [min_radius] [max_radius]");
                return true;
            }

            String name = args[1];
            String targetWorldName = args[2];
            int time;
            int minRadius = 100;
            int maxRadius = 1000;

            if (Bukkit.getWorld(targetWorldName) == null) {
                player.sendMessage("§cWorld '§e" + targetWorldName + "§c' does not exist! Please specify a valid world.");
                return true;
            }

            try {
                time = Integer.parseInt(args[3]);
            } catch (NumberFormatException e) {
                player.sendMessage("§cTime must be a number (seconds).");
                return true;
            }

            if (args.length >= 5) {
                try {
                    minRadius = Integer.parseInt(args[4]);
                } catch (NumberFormatException e) {
                    player.sendMessage("§cMin radius must be a number.");
                    return true;
                }
            }

            if (args.length >= 6) {
                try {
                    maxRadius = Integer.parseInt(args[5]);
                } catch (NumberFormatException e) {
                    player.sendMessage("§cMax radius must be a number.");
                    return true;
                }
            }

            Location p1 = plugin.getWandManager().getPos1(player);
            Location p2 = plugin.getWandManager().getPos2(player);

            if (p1 == null || p2 == null) {
                player.sendMessage("§cYou must select Pos1 and Pos2 using the wand first!");
                return true;
            }

            if (!p1.getWorld().getName().equals(p2.getWorld().getName())) {
                player.sendMessage("§cPos1 and Pos2 must be in the same world!");
                return true;
            }

            int minX = Math.min(p1.getBlockX(), p2.getBlockX());
            int maxX = Math.max(p1.getBlockX(), p2.getBlockX());
            int minZ = Math.min(p1.getBlockZ(), p2.getBlockZ());
            int maxZ = Math.max(p1.getBlockZ(), p2.getBlockZ());
            String world = p1.getWorld().getName();

            plugin.getZoneManager().createZone(name, world, targetWorldName, minX, maxX, minZ, maxZ, time, minRadius, maxRadius);
            player.sendMessage("§aZone '§e" + name + "§a' created successfully! Players will drop into §e" + targetWorldName + "§a every §e" + time + "s§a (Radius: " + minRadius + "-" + maxRadius + ").");
            return true;
        }

        return true;
    }

    @Override
    public List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String alias, @NotNull String[] args) {
        List<String> completions = new ArrayList<>();
        if (!sender.hasPermission("bharatrtp.admin")) return completions;

        if (args.length == 1) {
            completions.add("wand");
            completions.add("create");
            completions.add("list");
            completions.add("delete");
            completions.add("trigger");
        } else if (args.length == 2) {
            if (args[0].equalsIgnoreCase("delete") || args[0].equalsIgnoreCase("trigger")) {
                for (Zone z : plugin.getZoneManager().getZones().values()) {
                    if (z.maxX() != -999999) {
                        completions.add(z.id());
                    }
                }
            }
        } else if (args.length == 3) {
            if (args[0].equalsIgnoreCase("create")) {
                for (World w : Bukkit.getWorlds()) {
                    completions.add(w.getName());
                }
            } else if (args[0].equalsIgnoreCase("trigger")) {
                completions.add("add");
                completions.add("remove");
                completions.add("clear");
                completions.add("list");
            }
        } else if (args.length == 4) {
            if (args[0].equalsIgnoreCase("create")) {
                completions.add("15");
                completions.add("30");
                completions.add("60");
            } else if (args[0].equalsIgnoreCase("trigger")) {
                String sub = args[2].toLowerCase();
                if (sub.equals("add") || sub.equals("remove")) {
                    for (org.bukkit.Material m : org.bukkit.Material.values()) {
                        if (m.isBlock()) {
                            completions.add(m.name());
                        }
                    }
                }
            }
        }
        
        // Filter completions based on what the user has typed so far
        String currentArg = args[args.length - 1].toLowerCase();
        List<String> filtered = new ArrayList<>();
        for (String c : completions) {
            if (c.toLowerCase().startsWith(currentArg)) {
                filtered.add(c);
            }
        }
        return filtered;
    }
}
