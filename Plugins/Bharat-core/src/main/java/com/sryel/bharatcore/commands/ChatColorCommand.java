package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.gui.ChatColorMenu;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.*;
import revxrsal.commands.bukkit.annotation.CommandPermission;

public class ChatColorCommand {

    private final BharatCore plugin;

    public ChatColorCommand(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Command({"chatcolor", "cc"})
    @CommandPermission("bharatcore.chatcolor")
    @Description("Open the chat color menu")
    public void chatColor(Player sender, @Optional @Default("colors") String type) {
        if (!plugin.isModuleEnabled("chatcolor")) {
            CC.send(sender, "<red>The chatcolor module is disabled.");
            return;
        }

        if (type.equalsIgnoreCase("gradients")) {
            new ChatColorMenu(sender, "gradients").open();
        } else {
            new ChatColorMenu(sender, "colors").open();
        }
    }

    @Command({"chatcolor set", "cc set"})
    @CommandPermission("bharatcore.admin")
    @Description("Forcefully set a player's chat color")
    public void setChatColor(CommandSender sender, Player target, String colorId) {
        if (!plugin.isModuleEnabled("chatcolor")) {
            CC.send(sender, "<red>The chatcolor module is disabled.");
            return;
        }
        plugin.getChatColorManager().equip(target.getUniqueId(), colorId);
        CC.send(sender, "<green>Successfully set chat color <white>" + colorId + "</white> for " + target.getName() + ".");
        CC.send(target, "<green>Your chat color was set to <white>" + colorId + "</white> by an administrator.");
    }

    @Command({"chatcolor reset", "cc reset", "chatcolor clear", "cc clear"})
    @CommandPermission("bharatcore.admin")
    @Description("Forcefully remove a player's chat color")
    public void resetChatColor(CommandSender sender, Player target) {
        if (!plugin.isModuleEnabled("chatcolor")) {
            CC.send(sender, "<red>The chatcolor module is disabled.");
            return;
        }
        plugin.getChatColorManager().unequip(target.getUniqueId());
        CC.send(sender, "<green>Successfully removed the chat color for " + target.getName() + ".");
        CC.send(target, "<red>Your chat color was removed by an administrator.");
    }
}
