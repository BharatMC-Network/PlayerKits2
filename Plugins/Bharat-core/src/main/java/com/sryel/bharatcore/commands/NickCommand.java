package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.bukkit.annotation.CommandPermission;

public class NickCommand {

    private final BharatCore plugin;

    public NickCommand(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Command({"nick", "nickname"})
    @Description("Nick yourself")
    @CommandPermission("bharatcore.nick")
    public void nick(Player sender, @revxrsal.commands.annotation.Optional String customName) {
        if (!plugin.isModuleEnabled("staff")) {
            CC.send(sender, "<error>The nick feature is part of the staff module which is disabled.");
            return;
        }

        if (customName == null) {
            com.sryel.bharatcore.utils.DialogManager.showTextInput(sender, "SET NICKNAME", "Enter new nick (Leave empty for random):", "", (input) -> {
                if (input.isEmpty()) {
                    plugin.getNickManager().nick(sender, true);
                } else {
                    sender.performCommand("nick " + input);
                }
            }, null);
            return;
        }

        if (!customName.isEmpty()) {
            // Strip ALL colors/hex/formatting to keep it plain text
            String plainName = CC.stripAll(customName);
            
            if (plainName.isEmpty()) {
                CC.send(sender, "<error>Your nickname cannot be empty after stripping colors!");
                return;
            }

            // Set custom nickname
            plugin.getNickManager().setNick(sender, plainName, true);
        } else {
            // Give them a NEW random nick
            plugin.getNickManager().nick(sender, true);
        }
    }

    @Command("unnick")
    @Description("Remove your current nickname")
    @CommandPermission("bharatcore.nick")
    public void unnick(Player sender) {
        if (plugin.getNickManager().isNicked(sender.getUniqueId())) {
            plugin.getNickManager().unnick(sender);
        } else {
            CC.send(sender, "<error>You are not currently nicked.");
        }
    }
}
