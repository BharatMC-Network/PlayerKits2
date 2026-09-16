package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.gui.TagsMenu;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.bukkit.annotation.CommandPermission;

public class TagsCommand {

    private final BharatCore plugin;

    public TagsCommand(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Command({"tags", "tag", "titles", "title"})
    @Description("Open the tags selection menu")
    public void tags(Player player) {
        if (!plugin.isModuleEnabled("tags")) {
            CC.send(player, "<error>The tags module is disabled.");
            return;
        }
        new TagsMenu(player, 1).open();
    }

    @Command({"tags set", "tag set", "titles set", "title set"})
    @CommandPermission("bharatcore.admin")
    @Description("Forcefully set a player's active tag")
    public void setTag(CommandSender sender, Player target, String tagId) {
        if (!plugin.isModuleEnabled("tags")) {
            CC.send(sender, "<error>The tags module is disabled.");
            return;
        }
        plugin.getTagsManager().equip(target.getUniqueId(), tagId);
        com.sryel.bharatcore.listeners.JoinLeaveListener.updateTabName(target);
        CC.send(sender, "<success>Successfully set tag <white>" + tagId + "</white> for " + target.getName() + ".");
        CC.send(target, "<success>Your active tag was set to <white>" + tagId + "</white> by an administrator.");
    }

    @Command({"tags reset", "tag reset", "titles reset", "title reset", "tags clear", "tag clear"})
    @CommandPermission("bharatcore.admin")
    @Description("Forcefully remove a player's active tag")
    public void resetTag(CommandSender sender, Player target) {
        if (!plugin.isModuleEnabled("tags")) {
            CC.send(sender, "<error>The tags module is disabled.");
            return;
        }
        plugin.getTagsManager().unequip(target.getUniqueId());
        com.sryel.bharatcore.listeners.JoinLeaveListener.updateTabName(target);
        CC.send(sender, "<success>Successfully removed the active tag for " + target.getName() + ".");
        CC.send(target, "<error>Your active tag was removed by an administrator.");
    }
}
