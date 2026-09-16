package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.gui.SettingsMenu;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.annotation.Optional;
import revxrsal.commands.bukkit.annotation.CommandPermission;

public class CoreCommands {

    private final BharatCore plugin;

    public CoreCommands(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Command({"settings", "options", "preferences"})
    @Description("Open the settings menu")
    public void settings(Player p) {
        new SettingsMenu(p).open();
    }

    @Command("debugperms")
    @Description("Check if you have a specific permission")
    public void debugPerms(Player p, String node) {
        boolean has = p.hasPermission(node);
        CC.send(p, "<gray>Permission <warning>" + node + "<gray>: " + (has ? "<success>YES" : "<error>NO"));
    }

    @Command("sync")
    @Description("Manually synchronize the command tree for all players")
    @CommandPermission("bharatcore.admin")
    public void syncCommands(CommandSender sender) {
        plugin.getAuditManager().log(sender, "SYNC", "Manual command tree synchronization triggered");
        for (Player p : Bukkit.getOnlinePlayers()) {
            com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(p, () -> com.sryel.bharatcore.utils.SchedulerUtil.syncCommands(p));
        }
        CC.send(sender, "<success>Command tree synchronization task has been dispatched for all players!");
    }
}
