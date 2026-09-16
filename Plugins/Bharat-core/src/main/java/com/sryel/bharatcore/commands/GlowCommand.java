package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.gui.GlowMenu;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.annotation.Optional;
import revxrsal.commands.annotation.Subcommand;
import revxrsal.commands.bukkit.annotation.CommandPermission;

public class GlowCommand {

    private final BharatCore plugin;

    public GlowCommand(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Command("glow")
    @CommandPermission("bharatcore.glow")
    @Description("Open the glow color selector or set a color")
    // @Autocomplete("off|disable|toggle|red|blue|green|yellow|white|gold|purple|aqua|gray")
    public void glow(Player player, @Optional String color) {
        if (!plugin.isModuleEnabled("glow")) {
            CC.send(player, "<error>The glow module is disabled.");
            return;
        }

        if (color == null) {
            new GlowMenu(player).open();
            return;
        }

        if (color.equalsIgnoreCase("off") || color.equalsIgnoreCase("disable") || color.equalsIgnoreCase("toggle")) {
            if (plugin.getGlowManager().isGlowing(player.getUniqueId())) {
                plugin.getGlowManager().disableGlow(player);
                CC.send(player, "<dark_gray>» <gray>Your glow has been <error>disabled<gray>.");
            } else {
                plugin.getGlowManager().enableGlow(player, "white");
                CC.send(player, "<dark_gray>» <gray>Your glow has been <success>enabled <gray>(White)!");
            }
            return;
        }

        if (!player.hasPermission("bharatcore.glow.color." + color.toLowerCase()) && !player.hasPermission("bharatcore.glow.color.*")) {
            CC.send(player, "<error>You do not have permission for that color!");
            return;
        }

        plugin.getGlowManager().enableGlow(player, color);
        CC.send(player, "<dark_gray>» <gray>Your glow color has been set to <white>" + color.toLowerCase() + "<gray>.");
    }

    @Command("glow set")
    @CommandPermission("bharatcore.admin")
    @Description("Forcefully set a player's glow color")
    public void setGlow(CommandSender sender, Player target, String colorId) {
        if (!plugin.isModuleEnabled("glow")) {
            CC.send(sender, "<error>The glow module is disabled.");
            return;
        }
        plugin.getGlowManager().enableGlow(target, colorId);
        CC.send(sender, "<success>Successfully set glow <white>" + colorId + "</white> for " + target.getName() + ".");
        CC.send(target, "<success>Your glow was set to <white>" + colorId + "</white> by an administrator.");
    }

    @Command({"glow reset", "glow clear", "glow off"})
    @CommandPermission("bharatcore.admin")
    @Description("Forcefully remove a player's glow")
    public void resetGlow(CommandSender sender, Player target) {
        if (!plugin.isModuleEnabled("glow")) {
            CC.send(sender, "<error>The glow module is disabled.");
            return;
        }
        plugin.getGlowManager().disableGlow(target);
        CC.send(sender, "<success>Successfully disabled glow for " + target.getName() + ".");
        CC.send(target, "<error>Your glow was disabled by an administrator.");
    }
}
