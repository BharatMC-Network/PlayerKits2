package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.manager.FlyManager;
import com.sryel.bharatcore.model.PlayerProfile;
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
        if (!(sender instanceof Player) && target == null) {
            CC.send(sender, "<error>Console usage: /fly <player>");
            return;
        }

        Player p = (target == null) ? (Player) sender : target;
        if (sender instanceof Player sp) {
            // Command access check
            if (!sp.hasPermission("bharatcore.fly")) {
                CC.send(sender, "<error>You don't have permission for flight!");
                return;
            }
            // Toggling someone else requires .others
            if (target != null && !sp.hasPermission("bharatcore.fly.others")) {
                CC.send(sender, "<error>No permission to toggle fly for others.");
                return;
            }
            // Self-fly: must have a fly access perm (use, own, wilderness, time.unlimited, or staff.fly)
            if (target == null
                    && !sp.hasPermission("bharatcore.fly.use")
                    && !sp.hasPermission("bharatcore.fly.own")
                    && !sp.hasPermission("bharatcore.fly.wilderness")
                    && !sp.hasPermission("bharatcore.fly.time.unlimited")
                    && !sp.hasPermission("bharatcore.staff.fly")
                    && !sp.hasPermission("bharatcore.admin")) {
                CC.send(sender, "<error>You don't have permission to fly!");
                return;
            }
        }

        plugin.getFlyManager().toggleFly(p);

        plugin.getAuditManager().log(sender, "FLY", (p.getAllowFlight() ? "Enabled" : "Disabled") + " for " + p.getName());

        if (target != null) {
            String status = p.getAllowFlight() ? "<success>Enabled" : "<error>Disabled";
            CC.send(sender, "<secondary>STAFF <color:#666666>• <gray>Flight " + status + " <gray>for <secondary>" + p.getName());
        }
    }

    @Command("fly addtime")
    @Description("Add flight time to a player's bank")
    public void addTime(CommandSender sender, @Suggest("@players") Player target, int seconds) {
        if (!sender.hasPermission("bharatcore.fly.admin")) {
            CC.send(sender, "<error>You don't have permission to do this!");
            return;
        }

        PlayerProfile profile = plugin.getProfileManager().getProfile(target.getUniqueId());
        if (profile != null) {
            profile.addFlyTimeBank(seconds);
            CC.send(sender, "<success>Added <white>" + FlyManager.formatTime(seconds) + " <success>of flight bank time to <white>" + target.getName() + "<success>.");
            CC.send(target, "<success>You received <white>" + FlyManager.formatTime(seconds) + " <success>of flight time added to your bank!");
            // Re-check fly in case they were grounded due to empty time
            plugin.getFlyManager().checkFly(target);
        }
    }

    @Command("fly settime")
    @Description("Set a player's flight bank to an exact amount")
    public void setTime(CommandSender sender, @Suggest("@players") Player target, int seconds) {
        if (!sender.hasPermission("bharatcore.fly.admin")) {
            CC.send(sender, "<error>You don't have permission to do this!");
            return;
        }

        PlayerProfile profile = plugin.getProfileManager().getProfile(target.getUniqueId());
        if (profile != null) {
            profile.setFlyTimeBank(seconds);
            String timeStr = FlyManager.formatTime(seconds);
            CC.send(sender, "<success>Set <white>" + target.getName() + "<success>'s flight bank to <white>" + timeStr + "<success>.");
            CC.send(target, "<success>Your flight bank has been set to <white>" + timeStr + "<success>.");
            plugin.getFlyManager().checkFly(target);
        }
    }

    @Command("fly info")
    @Description("Show your (or another player's) flight time breakdown")
    public void info(CommandSender sender, @Optional @Suggest("@players") Player target) {
        Player viewer = (sender instanceof Player sp) ? sp : null;

        // Target selection
        Player inspecting;
        if (target != null) {
            if (!sender.hasPermission("bharatcore.fly.admin")) {
                CC.send(sender, "<error>You don't have permission to inspect other players.");
                return;
            }
            inspecting = target;
        } else {
            if (viewer == null) {
                CC.send(sender, "<error>Console usage: /fly info <player>");
                return;
            }
            inspecting = viewer;
        }

        PlayerProfile profile = plugin.getProfileManager().getProfile(inspecting.getUniqueId());
        if (profile == null) {
            CC.send(sender, "<error>Profile not loaded for " + inspecting.getName() + ".");
            return;
        }

        long daily = plugin.getFlyManager().getPermissionDailyLimit(inspecting);
        long elapsed = profile.getFlyTimeElapsed();
        long bank = profile.getFlyTimeBank();
        long dailyRemaining = daily == FlyManager.UNLIMITED ? FlyManager.UNLIMITED : Math.max(0L, daily - elapsed);
        long total = daily == FlyManager.UNLIMITED ? FlyManager.UNLIMITED : dailyRemaining + bank;

        CC.send(sender, "<dark_gray>✦ <#FFD300><bold>Flight Info</bold> <dark_gray>— <white>" + inspecting.getName());
        CC.send(sender, "  <gray>Daily Limit  <white>» <secondary>" + (daily == FlyManager.UNLIMITED ? "Unlimited" : FlyManager.formatTime(daily)));
        CC.send(sender, "  <gray>Used Today   <white>» <warning>" + FlyManager.formatTime(elapsed));
        CC.send(sender, "  <gray>Daily Left   <white>» <#7AFB00>" + (dailyRemaining == FlyManager.UNLIMITED ? "Unlimited" : FlyManager.formatTime(dailyRemaining)));
        CC.send(sender, "  <gray>Bank         <white>» <primary>" + FlyManager.formatTime(bank));
        CC.send(sender, "  <gray>Total Left   <white>» <success>" + (total == FlyManager.UNLIMITED ? "Unlimited" : FlyManager.formatTime(total)));
        CC.send(sender, "  <gray>Resets at    <white>» <gray>4:00 AM IST daily");
    }

    @Command("fly resetdaily")
    @Description("Manually trigger the 4am daily flight reset for all players")
    public void resetDaily(CommandSender sender) {
        if (!sender.hasPermission("bharatcore.fly.admin")) {
            CC.send(sender, "<error>You don't have permission to do this!");
            return;
        }
        CC.send(sender, "<warning>Triggering daily flight reset...");
        plugin.getDatabaseManager().getExecutor().execute(() -> {
            plugin.getFlyManager().performDailyReset();
            CC.send(sender, "<success>Daily flight reset complete. All elapsed counters cleared.");
        });
        plugin.getAuditManager().log(sender, "FLY_RESET", "Manual daily reset triggered");
    }
}
