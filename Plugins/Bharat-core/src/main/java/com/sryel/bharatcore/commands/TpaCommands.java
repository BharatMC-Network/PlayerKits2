package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.manager.TpaManager;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.SchedulerUtil;
import com.sryel.bharatcore.utils.BCTask;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.*;
import revxrsal.commands.annotation.Suggest;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class TpaCommands {

    private final BharatCore plugin;
    private final TpaManager tpaManager;

    public TpaCommands(BharatCore plugin, TpaManager tpaManager) {
        this.plugin = plugin;
        this.tpaManager = tpaManager;
    }

    @Command("tpa")
    @Description("Request to teleport to a player")
    public void tpa(Player sender, @Optional @Suggest("@players") String targetName) {
        if (!plugin.isModuleEnabled("tpa")) {
            CC.send(sender, "<error>The TPA module is disabled.");
            return;
        }
        if (targetName == null) {
            new com.sryel.bharatcore.gui.TpaMenu(sender, 1).open();
            return;
        }
        handleRequest(sender, targetName, TpaManager.Type.NORMAL);
    }

    @Command("tpahere")
    @Description("Request a player to teleport to you")
    public void tpaHere(Player sender, @Suggest("@players") String targetName) {
        if (!plugin.isModuleEnabled("tpa")) {
            CC.send(sender, "<error>The TPA module is disabled.");
            return;
        }
        handleRequest(sender, targetName, TpaManager.Type.HERE);
    }

    @Command("tpaccept")
    @Description("Accept a pending teleport request")
    public void tpAccept(Player p) {
        if (!plugin.isModuleEnabled("tpa")) {
            CC.send(p, "<error>The TPA module is disabled.");
            return;
        }
        handleResponse(p, true);
    }

    @Command("tpdeny")
    @Description("Deny a pending teleport request")
    public void tpDeny(Player p) {
        if (!plugin.isModuleEnabled("tpa")) {
            CC.send(p, "<error>The TPA module is disabled.");
            return;
        }
        handleResponse(p, false);
    }

    @Command("tpatoggle")
    @Description("Toggle your teleport requests")
    public void tpaToggle(Player p) {
        if (!plugin.isModuleEnabled("tpa")) {
            CC.send(p, "<error>The TPA module is disabled.");
            return;
        }
        boolean current = tpaManager.isToggledOff(p.getUniqueId());
        tpaManager.setToggle(p.getUniqueId(), !current);
        if (current) CC.send(p, "<success>You can now RECEIVE teleport requests.");
        else CC.send(p, "<error>You are no longer receiving teleport requests.");
    }

    @Command("tpaignore")
    @Description("Ignore teleport requests from a specific player")
    public void tpaIgnore(Player p, @Suggest("@players") Player target) {
        if (!plugin.isModuleEnabled("tpa")) {
            CC.send(p, "<error>The TPA module is disabled.");
            return;
        }
        if (target.equals(p)) {
            CC.send(p, "<error>You cannot ignore yourself.");
            return;
        }

        boolean isNowIgnored = tpaManager.toggleIgnore(p.getUniqueId(), target.getUniqueId());
        if (isNowIgnored) {
            CC.send(p, "<success>You are now ignoring TPA requests from <warning>" + target.getName() + "</yellow>.");
        } else {
            CC.send(p, "<success>You are no longer ignoring TPA requests from <warning>" + target.getName() + "</yellow>.");
        }
    }

    @Command("tpacancel")
    @Description("Cancel your outgoing teleport requests")
    public void tpaCancel(Player p) {
        tpaManager.removeOutgoingRequests(p.getUniqueId());
        CC.send(p, "<success>All your outgoing TPA requests have been cancelled.");
    }

    private void handleRequest(Player sender, String targetName, TpaManager.Type type) {
        if (targetName.equalsIgnoreCase(sender.getName())) {
            CC.send(sender, "<error>You cannot send a TPA request to yourself.");
            return;
        }

        Player target = Bukkit.getPlayerExact(targetName);
        if (target != null) {
            // Target is online locally
            if (tpaManager.isToggledOff(target.getUniqueId())) {
                CC.send(sender, "<error>This player has disabled teleport requests.");
                return;
            }
            if (tpaManager.isIgnored(target.getUniqueId(), sender.getUniqueId()) || plugin.getSocialManager().isIgnored(target.getUniqueId(), sender.getUniqueId())) {
                // Shadow-ban the request
                int expiry = plugin.getConfig().getInt("teleport-settings.tpa-expiry", 120);
                String typeStr = (type == TpaManager.Type.NORMAL) ? "TPA" : "TPAHere";
                CC.send(sender, "<success>" + typeStr + " request sent to <warning>" + target.getName() + " <gray>(Expires in " + expiry + "s)");
                return;
            }

            TpaManager.TpaRequest existing = tpaManager.getRequest(target);
            if (existing != null && existing.sender.equals(sender.getUniqueId()) && !existing.isExpired()) {
                CC.send(sender, "<error>You already have a pending teleport request to this player.");
                return;
            }

            if (tpaManager.isOnCooldown(sender.getUniqueId())) {
                CC.send(sender, "<error>Please wait a moment before sending another request.");
                return;
            }
            tpaManager.setCooldown(sender.getUniqueId());

            tpaManager.addRequest(sender, target, type);
            int expiry = plugin.getConfig().getInt("teleport-settings.tpa-expiry", 120);

            String typeStr = (type == TpaManager.Type.NORMAL) ? "TPA" : "TPAHere";
            CC.send(sender, "<success>" + typeStr + " request sent to <warning>" + target.getName() + " <gray>(Expires in " + expiry + "s)");
            
            org.bukkit.configuration.file.YamlConfiguration cfg = plugin.getConfigManager().tpaMenuConfig;
            String path = (type == TpaManager.Type.NORMAL) ? "request-message" : "request-here-message";
            java.util.List<String> lines = cfg.getStringList(path);
            
            for (String line : lines) {
                CC.send(target, line.replace("{player}", sender.getName()).replace("{expiry}", String.valueOf(expiry)));
            }
        } else {
            // Check Database for cross-server
            com.sryel.bharatcore.utils.SchedulerUtil.runAsync(() -> {
                java.util.UUID targetUuid = plugin.getDatabaseManager().getUUIDFromName(targetName);
                if (targetUuid == null) {
                    com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(sender, () -> {
                        CC.send(sender, "<error>Player not found.");
                    });
                    return;
                }

                com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(sender, () -> {
                    if (tpaManager.isOnCooldown(sender.getUniqueId())) {
                        CC.send(sender, "<error>Please wait a moment before sending another request.");
                        return;
                    }
                    tpaManager.setCooldown(sender.getUniqueId());

                    int expiry = plugin.getConfig().getInt("teleport-settings.tpa-expiry", 120);
                    String typeStr = (type == TpaManager.Type.NORMAL) ? "TPA" : "TPAHere";
                    CC.send(sender, "<success>" + typeStr + " request sent to <warning>" + targetName + " <gray>(Expires in " + expiry + "s)");
                    
                    // Publish to Redis
                    String serverName = plugin.getConfig().getString("server-name", "unknown");
                    plugin.getRedisManager().publishMessage("TPA_REQ", sender.getName() + ":" + sender.getUniqueId().toString() + ":" + targetUuid.toString() + ":" + type.name() + ":" + serverName);
                });
            });
        }
    }

    private void handleResponse(Player p, boolean accept) {
        TpaManager.TpaRequest req = tpaManager.getRequest(p);
        if (req == null || req.isExpired()) {
            CC.send(p, "<error>You have no pending or valid TPA requests.");
            return;
        }
        Player pSender = Bukkit.getPlayer(req.sender);
        
        if (!accept) {
            tpaManager.removeRequest(p);
            CC.send(p, "<error>You have declined the teleport request.");
            if (pSender != null) {
                CC.send(pSender, "<error>" + p.getName() + " has declined your teleport request.");
            } else {
                plugin.getRedisManager().publishMessage("CHAT_MSG", "System:" + req.sender.toString() + ":<error>" + p.getName() + " has declined your teleport request.");
            }
            return;
        }

        if (pSender != null) {
            int warmUp = plugin.getConfig().getInt("teleport-settings.tpa-warmup", 5);

            if (req.type == TpaManager.Type.NORMAL) {
                p.sendActionBar(CC.parseMixed("<success>✔ Accepted TPA from " + pSender.getName()));
                plugin.getTeleportManager().teleportWithWarmup(pSender, p, warmUp);
            } else {
                pSender.sendActionBar(CC.parseMixed("<success>✔ " + p.getName() + " accepted your TPAHere"));
                plugin.getTeleportManager().teleportWithWarmup(p, pSender, warmUp);
            }
        } else {
            // Sender is offline locally, cross-server teleport
            p.sendActionBar(CC.parseMixed("<success>✔ Accepted cross-server TPA"));
            String serverName = plugin.getConfig().getString("server-name", "unknown");

            if (req.type == TpaManager.Type.HERE) {
                if (req.senderServerName != null) {
                    plugin.getBungeeChannelListener().connectOther(p.getName(), req.senderServerName);
                } else {
                    CC.send(p, "<error>Error: Could not determine the sender's server.");
                }
            }
            
            // TPA_ACCEPT:target_uuid:sender_uuid:type:target_server_name
            plugin.getRedisManager().publishMessage("TPA_ACCEPT", p.getUniqueId().toString() + ":" + req.sender.toString() + ":" + req.type.name() + ":" + serverName);
        }
        
        tpaManager.removeRequest(p);
    }
}
