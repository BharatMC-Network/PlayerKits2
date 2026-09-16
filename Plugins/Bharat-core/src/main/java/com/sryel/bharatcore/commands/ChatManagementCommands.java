package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.CommandPlaceholder;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.annotation.Optional;
import revxrsal.commands.bukkit.actor.BukkitCommandActor;
import revxrsal.commands.bukkit.annotation.CommandPermission;

public class ChatManagementCommands {

    private final BharatCore plugin;

    public ChatManagementCommands(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Command("lockchat")
    @Description("Lock or unlock the global chat")
    @CommandPermission("bharatcore.lockchat")
    public void lockChat(BukkitCommandActor actor) {
        boolean newState = !plugin.isChatLocked();
        plugin.setChatLocked(newState);
        
        String status = newState ? "<error>locked" : "<success>unlocked";
        CC.broadcast("<neutral>[&4&l!<neutral>] <neutral>The chat has been " + status + " <neutral>by <highlight>" + actor.name() + "<neutral>.");
    }

    @Command("clearchat")
    @Description("Clear the chat for yourself, everyone, or a specific player")
    @CommandPermission("bharatcore.clearchat")
    public void clearChat(BukkitCommandActor actor, @Optional String target) {
        if (target == null) {
            // Clear for self
            if (actor.isPlayer()) {
                clearPlayerChat(actor.asPlayer());
                CC.send(actor.asPlayer(), "<success>You have cleared your own chat.");
            } else {
                actor.reply("<error>Console cannot clear its own chat.");
            }
        } else if (target.equalsIgnoreCase("all")) {
            // Clear for everyone
            for (Player player : Bukkit.getOnlinePlayers()) {
                if (!player.hasPermission("bharatcore.clearchat.bypass")) {
                    clearPlayerChat(player);
                }
            }
            CC.broadcast("<neutral>[&4&l!<neutral>] <neutral>The chat has been cleared by <highlight>" + actor.name() + "<neutral>.");
        } else {
            // Clear for specific player
            Player player = Bukkit.getPlayer(target);
            if (player == null) {
                CC.send(actor.sender(), "<error>Player not found.");
                return;
            }
            clearPlayerChat(player);
            CC.send(actor.sender(), "<success>You have cleared the chat for <highlight>" + player.getName() + "<success>.");
            CC.send(player, "<success>Your chat has been cleared by a staff member.");
        }
    }

    private void clearPlayerChat(Player player) {
        for (int i = 0; i < 100; i++) {
            player.sendMessage("");
        }
    }
}
