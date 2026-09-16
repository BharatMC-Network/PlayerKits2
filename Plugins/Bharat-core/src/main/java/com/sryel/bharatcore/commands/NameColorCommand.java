package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.gui.NameColorMenu;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.annotation.Subcommand;
import revxrsal.commands.bukkit.annotation.CommandPermission;

public class NameColorCommand {

    private final BharatCore plugin;

    public NameColorCommand(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Command({"namecolor", "namecolors", "nc", "gradients"})
    @Description("Open the name color selection menu")
    public void nameColor(Player player) {
        if (!plugin.isModuleEnabled("namecolor")) {
            CC.send(player, "<error>The namecolor module is disabled.");
            return;
        }
        new NameColorMenu(player, 1).open();
    }

    @Command({"namecolor set", "namecolors set", "nc set", "gradients set"})
    @CommandPermission("bharatcore.admin")
    @Description("Forcefully set a player's name color")
    public void setNameColor(CommandSender sender, Player target, String colorId) {
        if (!plugin.isModuleEnabled("namecolor")) {
            CC.send(sender, "<error>The namecolor module is disabled.");
            return;
        }
        plugin.getNameColorManager().equip(target.getUniqueId(), colorId);
        com.sryel.bharatcore.listeners.JoinLeaveListener.updateTabName(target);
        CC.send(sender, "<success>Successfully set name color <white>" + colorId + "</white> for " + target.getName() + ".");
        CC.send(target, "<success>Your name color was set to <white>" + colorId + "</white> by an administrator.");
    }

    @Command({"namecolor reset", "namecolor clear", "namecolors reset", "namecolors clear", "nc reset", "nc clear", "gradients reset", "gradients clear"})
    @CommandPermission("bharatcore.admin")
    @Description("Forcefully remove a player's name color")
    public void resetNameColor(CommandSender sender, Player target) {
        if (!plugin.isModuleEnabled("namecolor")) {
            CC.send(sender, "<error>The namecolor module is disabled.");
            return;
        }
        plugin.getNameColorManager().unequip(target.getUniqueId());
        com.sryel.bharatcore.listeners.JoinLeaveListener.updateTabName(target);
        CC.send(sender, "<success>Successfully removed the name color for " + target.getName() + ".");
        CC.send(target, "<error>Your name color was removed by an administrator.");
    }
}
