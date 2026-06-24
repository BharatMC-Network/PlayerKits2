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
        
        String status = newState ? "&clocked" : "&aunlocked";
        CC.broadcast("&8[&4&l!&8] &7The chat has been " + status + " &7by &f" + actor.name() + "&7.");
    }

    @Command("clearchat")
    @Description("Clear the chat for yourself, everyone, or a specific player")
    @CommandPermission("bharatcore.clearchat")
    public void clearChat(BukkitCommandActor actor, @Optional String target) {
        if (target == null) {
            // Clear for self
            if (actor.isPlayer()) {
                clearPlayerChat(actor.asPlayer());
                CC.send(actor.asPlayer(), "&aYou have cleared your own chat.");
            } else {
                actor.reply("&cConsole cannot clear its own chat.");
            }
        } else if (target.equalsIgnoreCase("all")) {
            // Clear for everyone
            for (Player player : Bukkit.getOnlinePlayers()) {
                if (!player.hasPermission("bharatcore.clearchat.bypass")) {
                    clearPlayerChat(player);
                }
            }
            CC.broadcast("&8[&4&l!&8] &7The chat has been cleared by &f" + actor.name() + "&7.");
        } else {
            // Clear for specific player
            Player player = Bukkit.getPlayer(target);
            if (player == null) {
                CC.send(actor.sender(), "&cPlayer not found.");
                return;
            }
            clearPlayerChat(player);
            CC.send(actor.sender(), "&aYou have cleared the chat for &f" + player.getName() + "&a.");
            CC.send(player, "&aYour chat has been cleared by a staff member.");
        }
    }

    private void clearPlayerChat(Player player) {
        for (int i = 0; i < 100; i++) {
            player.sendMessage("");
        }
    }
}
