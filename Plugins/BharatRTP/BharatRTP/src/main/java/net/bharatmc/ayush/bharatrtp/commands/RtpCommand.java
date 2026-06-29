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
import java.util.stream.Collectors;

public class RtpCommand implements CommandExecutor, TabCompleter {
    private final BharatRTP plugin;

    public RtpCommand(BharatRTP plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (args.length > 0 && args[0].equalsIgnoreCase("admin")) {
            if (!sender.hasPermission("bharatrtp.admin")) {
                if (sender instanceof Player p) plugin.getMessageUtil().sendMessage(p, "no-permission");
                else sender.sendMessage("No permission.");
                return true;
            }

            if (args.length > 1 && args[1].equalsIgnoreCase("reload")) {
                plugin.getConfigManager().loadConfigs();
                plugin.getZoneManager().loadZones();
                plugin.getMessageUtil().loadPrefix();
                
                if (sender instanceof Player p) plugin.getMessageUtil().sendMessage(p, "reloaded");
                else sender.sendMessage("BharatRTP Configs reloaded!");
                return true;
            }

            if (args.length > 1 && args[1].equalsIgnoreCase("testmessages")) {
                if (!(sender instanceof Player p)) {
                    sender.sendMessage("This test suite can only be run by a player.");
                    return true;
                }
                p.sendMessage(net.bharatmc.ayush.bharatrtp.utils.ColorUtil.color("&#FF7B00&lBHARAT &#7F8C8D▸ &#FFFFFF&lMESSAGE TEST SUITE"));
                p.sendMessage(" ");
                plugin.getMessageUtil().sendMessage(p, "no-permission");
                plugin.getMessageUtil().sendMessage(p, "no-permission-zone");
                plugin.getMessageUtil().sendMessage(p, "reloaded");
                
                java.util.Map<String, String> qp = new java.util.HashMap<>();
                qp.put("queue_position", "3");
                plugin.getMessageUtil().sendMessage(p, "queue-joined", qp);
                
                plugin.getMessageUtil().sendMessage(p, "queue-already");
                
                java.util.Map<String, String> zp = new java.util.HashMap<>();
                zp.put("zone", "overworld");
                plugin.getMessageUtil().sendMessage(p, "teleporting", zp);
                plugin.getMessageUtil().sendMessage(p, "teleported", zp);
                plugin.getMessageUtil().sendMessage(p, "teleport-failed", zp);
                
                java.util.Map<String, String> cp = new java.util.HashMap<>();
                cp.put("cooldown", "15");
                plugin.getMessageUtil().sendMessage(p, "cooldown", cp);
                
                plugin.getMessageUtil().sendMessage(p, "invalid-zone");
                plugin.getMessageUtil().sendMessage(p, "player-only");
                plugin.getMessageUtil().sendMessage(p, "teleport-cancelled-move");
                return true;
            }

            if (args.length > 1 && args[1].equalsIgnoreCase("testtitle")) {
                if (!(sender instanceof Player p)) {
                    sender.sendMessage("This preview command can only be run by a player.");
                    return true;
                }
                if (args.length < 3) {
                    p.sendMessage(net.bharatmc.ayush.bharatrtp.utils.ColorUtil.color("&6&lBHARAT &b&lRTP &8▸ &#D9383A✕ &#7F8C8DUsage: /rtp admin testtitle <click|success|zone_drop|match_found>"));
                    return true;
                }
                String select = args[2].toLowerCase();
                if (select.equals("click")) {
                    plugin.getMessageUtil().sendTitle(p, "rtp-click-title", "%zone%", "Survival");
                } else if (select.equals("success")) {
                    plugin.getMessageUtil().sendTitle(p, "rtp-success-title", "%zone%", "Survival");
                } else if (select.equals("zone_drop")) {
                    plugin.getMessageUtil().sendTitle(p, "rtpzone-title", "%seconds%", "10");
                } else if (select.equals("match_found")) {
                    plugin.getMessageUtil().sendTitle(p, "rtp-match-found-title");
                } else {
                    p.sendMessage(net.bharatmc.ayush.bharatrtp.utils.ColorUtil.color("&6&lBHARAT &b&lRTP &8▸ &#D9383A✕ &#7F8C8DInvalid title key. Choose: click, success, zone_drop, match_found"));
                }
                return true;
            }

            if (args.length > 2 && args[1].equalsIgnoreCase("rtp")) {
                if (args.length < 4 || (!args[2].equalsIgnoreCase("enable") && !args[2].equalsIgnoreCase("disable"))) {
                    sender.sendMessage(net.bharatmc.ayush.bharatrtp.utils.ColorUtil.color("&cUsage: /rtp admin rtp <enable|disable> <zone>"));
                    return true;
                }
                boolean enable = args[2].equalsIgnoreCase("enable");
                String targetZone = args[3].toLowerCase();
                if (plugin.getZoneManager().getZone(targetZone) == null) {
                    sender.sendMessage(net.bharatmc.ayush.bharatrtp.utils.ColorUtil.color("&cThe zone &e" + targetZone + " &cdoes not exist."));
                    return true;
                }
                plugin.getZoneManager().setRtpEnabled(targetZone, enable);
                String status = enable ? "&a&lENABLED" : "&c&lDISABLED";
                sender.sendMessage(net.bharatmc.ayush.bharatrtp.utils.ColorUtil.color(status + " &fRTP access for the &e" + targetZone + " &frealm."));
                return true;
            }

            if (args.length > 2 && args[1].equalsIgnoreCase("queue")) {
                if (args.length < 4 || (!args[2].equalsIgnoreCase("enable") && !args[2].equalsIgnoreCase("disable"))) {
                    sender.sendMessage(net.bharatmc.ayush.bharatrtp.utils.ColorUtil.color("&cUsage: /rtp admin queue <enable|disable> <zone>"));
                    return true;
                }
                boolean enable = args[2].equalsIgnoreCase("enable");
                String targetZone = args[3].toLowerCase();
                if (plugin.getZoneManager().getZone(targetZone) == null) {
                    sender.sendMessage(net.bharatmc.ayush.bharatrtp.utils.ColorUtil.color("&cThe zone &e" + targetZone + " &cdoes not exist."));
                    return true;
                }
                plugin.getZoneManager().setQueueEnabled(targetZone, enable);
                String status = enable ? "&a&lENABLED" : "&c&lDISABLED";
                sender.sendMessage(net.bharatmc.ayush.bharatrtp.utils.ColorUtil.color(status + " &fQueue access for the &e" + targetZone + " &frealm."));
                return true;
            }
            if (args.length > 2 && args[1].equalsIgnoreCase("delay")) {
                boolean enabled = Boolean.parseBoolean(args[2]);
                plugin.getConfigManager().getConfig().set("delay.enabled", enabled);
                plugin.getConfigManager().saveConfig();
                sender.sendMessage(net.bharatmc.ayush.bharatrtp.utils.ColorUtil.color("&aRTP Delay has been set to: &e" + enabled));
                return true;
            }

            sender.sendMessage(net.bharatmc.ayush.bharatrtp.utils.ColorUtil.color("&#FF7B00&lBHARAT &b&lRTP &#7F8C8D▸ &fAdmin Commands"));
            sender.sendMessage(net.bharatmc.ayush.bharatrtp.utils.ColorUtil.color(" &8▪ &b/rtp admin reload &8- &7Reload config & zones"));
            sender.sendMessage(net.bharatmc.ayush.bharatrtp.utils.ColorUtil.color(" &8▪ &b/rtp admin rtp <enable|disable> <zone> &8- &7Toggle instant RTP"));
            sender.sendMessage(net.bharatmc.ayush.bharatrtp.utils.ColorUtil.color(" &8▪ &b/rtp admin queue <enable|disable> <zone> &8- &7Toggle matchmaking Queue"));
            sender.sendMessage(net.bharatmc.ayush.bharatrtp.utils.ColorUtil.color(" &8▪ &b/rtp admin delay <true|false> &8- &7Toggle RTP delay"));
            sender.sendMessage(net.bharatmc.ayush.bharatrtp.utils.ColorUtil.color(" &8▪ &b/rtp admin testmessages &8- &7Preview all config messages"));
            sender.sendMessage(net.bharatmc.ayush.bharatrtp.utils.ColorUtil.color(" &8▪ &b/rtp admin testtitle <click|success|zone_drop|match_found> &8- &7Preview titles"));
            return true;
        }

        if (!(sender instanceof Player player)) {
            sender.sendMessage("Only players can use this command.");
            return true;
        }

        if (!player.hasPermission("bharatrtp.use")) {
            plugin.getMessageUtil().sendMessage(player, "no-permission");
            return true;
        }

        if (args.length == 0) {
            plugin.getGuiManager().open(player);
            return true;
        }

        // Direct teleport
        String zoneId = args[0];
        Zone zone = plugin.getZoneManager().getZone(zoneId);

        if (zone == null) {
            plugin.getMessageUtil().sendMessage(player, "invalid-zone");
            return true;
        }


        
        if (!zone.rtpEnabled() && !player.hasPermission("bharatrtp.bypass." + zone.id())) {
            plugin.getMessageUtil().sendMessage(player, "zone-disabled");
            return true;
        }

        if (plugin.getCooldownManager().isOnCooldown(player)) {
            long remaining = plugin.getCooldownManager().getRemainingCooldown(player);
            java.util.Map<String, String> placeholders = new java.util.HashMap<>();
            placeholders.put("cooldown", String.valueOf(remaining));
            plugin.getMessageUtil().sendMessage(player, "cooldown", placeholders);
            return true;
        }

        java.util.Map<String, String> placeholders = new java.util.HashMap<>();
        placeholders.put("zone", zone.id());
        plugin.getMessageUtil().sendMessage(player, "teleporting", placeholders);
        plugin.getMessageUtil().sendTitle(player, "rtp-click-title", "%zone%", zone.id());

        org.bukkit.World world = org.bukkit.Bukkit.getWorld(zone.targetWorld());
        
        if (world == null) {
            player.sendMessage("§cThe target world for this zone is not loaded!");
            return true;
        }

        // 1. Check custom radius range
        int[] radiusRange = plugin.getTeleportManager().getRadiusRange(player, zone);
        boolean isCustomRadius = (radiusRange[0] != zone.minRadius() || radiusRange[1] != zone.maxRadius());

        // Try pre-cached location first if they use the default zone radius
        if (!isCustomRadius) {
            org.bukkit.Location cachedLoc = plugin.getCacheManager().getCachedLocation(zone);
            if (cachedLoc != null) {
                plugin.getTeleportManager().processTeleport(player, cachedLoc, zone);
                return true;
            }
        }

        if (plugin.getConfigManager().getConfig().getBoolean("cancel-on-move", true)) {
            plugin.getMovementTracker().registerSearch(player);
        }

        int maxAttempts = plugin.getConfigManager().getConfig().getInt("queue.max-attempts", 50);

        net.bharatmc.ayush.bharatrtp.utils.LocationUtil.findSafeLocation(plugin, world, zone, radiusRange[0], radiusRange[1], maxAttempts).thenAccept(loc -> {
            boolean cancelled = false;
            if (plugin.getConfigManager().getConfig().getBoolean("cancel-on-move", true)) {
                cancelled = plugin.getMovementTracker().isCancelled(player);
                plugin.getMovementTracker().unregisterSearch(player);
            }
            
            if (cancelled) return;

            if (loc != null && player.isOnline()) {
                plugin.getTeleportManager().processTeleport(player, loc, zone);
            } else if (player.isOnline()) {
                java.util.Map<String, String> failPlaceholders = new java.util.HashMap<>();
                failPlaceholders.put("zone", zone.id());
                plugin.getMessageUtil().sendMessage(player, "teleport-failed", failPlaceholders);
            }
        });
        return true;
    }

    @Override
    public List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String alias, @NotNull String[] args) {
        List<String> completions = new ArrayList<>();
        
        if (args.length == 1) {
            if (sender.hasPermission("bharatrtp.admin")) {
                completions.add("admin");
            }
            for (Zone zone : plugin.getZoneManager().getZones().values()) {
                if (zone.rtpEnabled() || sender.hasPermission("bharatrtp.bypass." + zone.id())) {
                    completions.add(zone.id());
                }
            }
            return completions.stream()
                .filter(s -> s.toLowerCase().startsWith(args[0].toLowerCase()))
                .collect(Collectors.toList());
        } else if (args.length == 2 && args[0].equalsIgnoreCase("admin") && sender.hasPermission("bharatrtp.admin")) {
            String sub = args[1].toLowerCase();
            if ("reload".startsWith(sub)) completions.add("reload");
            if ("testmessages".startsWith(sub)) completions.add("testmessages");
            if ("testtitle".startsWith(sub)) completions.add("testtitle");
            if ("rtp".startsWith(sub)) completions.add("rtp");
            if ("queue".startsWith(sub)) completions.add("queue");
            if ("delay".startsWith(sub)) completions.add("delay");
            return completions;
        } else if (args.length == 3 && args[0].equalsIgnoreCase("admin") && args[1].equalsIgnoreCase("delay") && sender.hasPermission("bharatrtp.admin")) {
            completions.add("true");
            completions.add("false");
            return completions;
        } else if (args.length == 3 && args[0].equalsIgnoreCase("admin") && (args[1].equalsIgnoreCase("rtp") || args[1].equalsIgnoreCase("queue")) && sender.hasPermission("bharatrtp.admin")) {
            completions.add("enable");
            completions.add("disable");
            return completions;
        } else if (args.length == 4 && args[0].equalsIgnoreCase("admin") && (args[1].equalsIgnoreCase("rtp") || args[1].equalsIgnoreCase("queue")) && sender.hasPermission("bharatrtp.admin")) {
            for (String zoneId : plugin.getZoneManager().getZones().keySet()) {
                if (zoneId.startsWith(args[3].toLowerCase())) {
                    completions.add(zoneId);
                }
            }
            return completions;
        } else if (args.length == 3 && args[0].equalsIgnoreCase("admin") && args[1].equalsIgnoreCase("testtitle") && sender.hasPermission("bharatrtp.admin")) {
            String sub = args[2].toLowerCase();
            if ("click".startsWith(sub)) completions.add("click");
            if ("success".startsWith(sub)) completions.add("success");
            if ("zone_drop".startsWith(sub)) completions.add("zone_drop");
            if ("match_found".startsWith(sub)) completions.add("match_found");
            return completions;
        }
        
        return completions;
    }
}
