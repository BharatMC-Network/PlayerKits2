package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.model.PlayerProfile;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.annotation.Subcommand;
import revxrsal.commands.bukkit.annotation.CommandPermission;

@Command({"godadmin", "godtime"})
@CommandPermission("bharatcore.admin.god")
@Description("Admin commands for managing God Mode time")
public class GodAdminCommand {

    private final BharatCore plugin;

    public GodAdminCommand(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Subcommand("add")
    @Description("Add God Mode time to a player")
    public void addTime(CommandSender sender, Player target, long seconds) {
        PlayerProfile profile = plugin.getProfileManager().getProfile(target.getUniqueId());
        if (profile == null) {
            CC.send(sender, "<error>Player profile not loaded.");
            return;
        }

        if (profile.getGodTimeSeconds() == -1) profile.setGodTimeSeconds(0);
        profile.setGodTimeSeconds(profile.getGodTimeSeconds() + seconds);
        CC.send(sender, "<success>Added <white>" + seconds + "s <success>of God Mode to <white>" + target.getName() + "<success>. Total: <white>" + plugin.getGodManager().formatTime(profile.getGodTimeSeconds()));
        CC.send(target, "<success>You received <white>" + plugin.getGodManager().formatTime(seconds) + " <success>of God Mode time!");
    }

    @Subcommand("remove")
    @Description("Remove God Mode time from a player")
    public void removeTime(CommandSender sender, Player target, long seconds) {
        PlayerProfile profile = plugin.getProfileManager().getProfile(target.getUniqueId());
        if (profile == null) {
            CC.send(sender, "<error>Player profile not loaded.");
            return;
        }

        long newTime = Math.max(0, profile.getGodTimeSeconds() - seconds);
        profile.setGodTimeSeconds(newTime);
        CC.send(sender, "<success>Removed <white>" + seconds + "s <success>of God Mode from <white>" + target.getName() + "<success>. Total: <white>" + plugin.getGodManager().formatTime(newTime));
    }

    @Subcommand("set")
    @Description("Set God Mode time for a player")
    public void setTime(CommandSender sender, Player target, long seconds) {
        PlayerProfile profile = plugin.getProfileManager().getProfile(target.getUniqueId());
        if (profile == null) {
            CC.send(sender, "<error>Player profile not loaded.");
            return;
        }

        profile.setGodTimeSeconds(seconds);
        String timeStr = seconds == -1 ? "Unlimited" : plugin.getGodManager().formatTime(seconds);
        CC.send(sender, "<success>Set God Mode time for <white>" + target.getName() + " <success>to <white>" + timeStr);
        CC.send(target, "<success>Your God Mode time has been set to <white>" + timeStr);
    }

    @Subcommand("check")
    @Description("Check God Mode time of a player")
    public void checkTime(CommandSender sender, Player target) {
        PlayerProfile profile = plugin.getProfileManager().getProfile(target.getUniqueId());
        if (profile == null) {
            CC.send(sender, "<error>Player profile not loaded.");
            return;
        }

        CC.send(sender, "<warning>" + target.getName() + "'s God Mode Time: <white>" + plugin.getGodManager().formatTime(profile.getGodTimeSeconds()));
    }
}
