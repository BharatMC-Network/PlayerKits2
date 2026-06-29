package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.annotation.Optional;
import revxrsal.commands.annotation.Suggest;

public class FlyCommand {

    private final BharatCore plugin;

    public FlyCommand(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Command("fly")
    @Description("Toggle flight for yourself or others")
    public void fly(CommandSender sender, @Optional @Suggest("@players") Player target) {
        // Console must specify a target
        if (!(sender instanceof Player) && target == null) {
            CC.send(sender, "<red>Console usage: /fly <player>");
            return;
        }

        Player p = (target == null) ? (Player) sender : target;
        if (sender instanceof Player sp) {
            if (target == null && !sp.hasPermission("tempfly.use") && !sp.hasPermission("bharatcore.fly") && !sp.hasPermission("bharatcore.perks.fly")) {
                CC.send(sender, "<red>You don't have permission for flight!");
                return;
            }
            if (target != null && !sp.hasPermission("bharatcore.fly.others")) {
                CC.send(sender, "<red>No permission to toggle fly for others.");
                return;
            }
        }

        // Toggle via FlyManager instead of simple setAllowFlight
        plugin.getFlyManager().toggleFly(p);

        plugin.getAuditManager().log(sender, "FLY", (p.getAllowFlight() ? "Enabled" : "Disabled") + " for " + p.getName());

        if (target != null) {
            String status = p.getAllowFlight() ? "<green>Enabled" : "<red>Disabled";
            CC.send(sender, "<#22deff>STAFF <color:#666666>• <gray>Flight " + status + " <gray>for <#22deff>" + p.getName());
        }
    }

    @Command("fly addtime")
    @Description("Add flight time to a player")
    public void addTime(CommandSender sender, @Suggest("@players") Player target, int seconds) {
        if (!sender.hasPermission("bharatcore.admin")) {
            CC.send(sender, "<red>You don't have permission to do this!");
            return;
        }
        
        com.sryel.bharatcore.model.PlayerProfile profile = plugin.getProfileManager().getProfile(target.getUniqueId());
        if (profile != null) {
            if (profile.getFlyTimeLimit() == -1) profile.setFlyTimeLimit(0); // If unlimited, set to 0 before adding
            profile.addFlyTimeLimit(seconds);
            CC.send(sender, "<green>Added " + seconds + " seconds of flight time to " + target.getName() + ".");
            CC.send(target, "<green>You have received " + seconds + " seconds of flight time.");
        }
    }

    @Command("fly settime")
    @Description("Set flight time to a player")
    public void setTime(CommandSender sender, @Suggest("@players") Player target, int seconds) {
        if (!sender.hasPermission("bharatcore.admin")) {
            CC.send(sender, "<red>You don't have permission to do this!");
            return;
        }

        com.sryel.bharatcore.model.PlayerProfile profile = plugin.getProfileManager().getProfile(target.getUniqueId());
        if (profile != null) {
            profile.setFlyTimeLimit(seconds);
            String timeStr = seconds == -1 ? "Unlimited" : seconds + " seconds";
            CC.send(sender, "<green>Set flight time of " + target.getName() + " to " + timeStr + ".");
            CC.send(target, "<green>Your flight time has been set to " + timeStr + ".");
        }
    }
}
