package net.bharatmc.pvp.commands;

import net.bharatmc.pvp.BharatPVP;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;

import org.bukkit.entity.Player;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;

public class HelpCommand {

    private final BharatPVP plugin;

    public HelpCommand(BharatPVP plugin) {
        this.plugin = plugin;
    }

    @Command({"help", "pvphelp"})
    @Description("Show all available commands")
    public void showHelp(Player player) {

        player.sendMessage(Component.text("----------------------------------", NamedTextColor.GRAY));
        player.sendMessage(Component.text("        BHARAT PVP HELP", NamedTextColor.AQUA, TextDecoration.BOLD));
        player.sendMessage(Component.text(" ", NamedTextColor.WHITE));

        // Player Commands
        sendHelpLine(player, "/duel queue <mode>", "Join a matchmaking queue");
        sendHelpLine(player, "/duel leave", "Leave your current queue");
        sendHelpLine(player, "/duel stats", "View your Elo and Wins");
        sendHelpLine(player, "/duel top", "View global leaderboards");
        sendHelpLine(player, "/party create", "Create a new party");
        sendHelpLine(player, "/settings", "Toggle scoreboard or sounds");
        sendHelpLine(player, "/cosmetics", "Open your cosmetics menu");
        sendHelpLine(player, "/rematch", "Send a rematch request");

        // Admin Commands (Only shown if staff)
        if (player.hasPermission("bharatpvp.admin")) {
            player.sendMessage(Component.text(" ", NamedTextColor.WHITE));
            player.sendMessage(Component.text(" ADMIN COMMANDS", NamedTextColor.RED, TextDecoration.BOLD));
            sendHelpLine(player, "/arena setsmooth", "Smooth the arena generation");
            sendHelpLine(player, "/arena tp <map>", "Teleport to an arena world");
            sendHelpLine(player, "/lobbyitem add <slot> <cmd> [name] [lore]", "Add item with HEX/Lore");
            sendHelpLine(player, "/lobbyitem setlore <slot> <line> <text>", "Edit specific lore line");
            sendHelpLine(player, "/lobbyitem remove <slot>", "Remove item from hotbar");


            sendHelpLine(player, "/bharatpvp build", "Toggle building in lobby");
            sendHelpLine(player, "/bharatpvp addkit <id>", "Create a new global kit");

        }

        player.sendMessage(Component.text(" ", NamedTextColor.WHITE));
        player.sendMessage(Component.text("----------------------------------", NamedTextColor.GRAY));
    }

    private void sendHelpLine(Player player, String cmd, String desc) {
        player.sendMessage(Component.text("» ", NamedTextColor.DARK_GRAY)
                .append(Component.text(cmd, NamedTextColor.YELLOW))
                .append(Component.text(" - ", NamedTextColor.GRAY))
                .append(Component.text(desc, NamedTextColor.WHITE)));
    }
}
