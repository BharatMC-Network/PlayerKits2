package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.gui.WarpsMenu;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.*;
import revxrsal.commands.annotation.Suggest;
import revxrsal.commands.bukkit.annotation.CommandPermission;

public class WarpCommands {

    private final BharatCore plugin;

    public WarpCommands(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Command("warp")
    @CommandPermission("bharatcore.warp.use")
    @Description("Teleport to a server warp")
    public void warp(Player sender, @Optional @Suggest("@warps") String name) {
        if (!plugin.isModuleEnabled("warps")) {
            CC.send(sender, "<error>The warps module is disabled.");
            return;
        }

        if (name == null) {
            new WarpsMenu(sender).open();
            return;
        }

        Location loc = plugin.getWarpsManager().getWarp(name);
        if (loc == null) {
            CC.send(sender, "<error>Warp '" + name + "' not found.");
            return;
        }

        plugin.getWarpsManager().teleportWithDelay(sender, loc);
    }

    @Command("setwarp")
    @CommandPermission("bharatcore.warp.set")
    @Description("Set a new server warp")
    public void setWarp(Player sender, @Suggest("@warps") String name) {
        if (!plugin.isModuleEnabled("warps")) {
            CC.send(sender, "<error>The warps module is disabled.");
            return;
        }
        plugin.getWarpsManager().setWarp(name, sender.getLocation());
        CC.send(sender, "<success>Warp <gradient:#0C7FEC:#0C7FEC>" + name + "</gradient> has been set!");
    }

    @Command("delwarp")
    @CommandPermission("bharatcore.warp.delete")
    @Description("Delete a server warp")
    public void delWarp(Player sender, @Suggest("@warps") String name) {
        if (!plugin.isModuleEnabled("warps")) {
            CC.send(sender, "<error>The warps module is disabled.");
            return;
        }
        if (plugin.getWarpsManager().getWarp(name) == null) {
            CC.send(sender, "<error>Warp '" + name + "' not found.");
            return;
        }
        plugin.getWarpsManager().deleteWarp(name);
        CC.send(sender, "<error>Warp <white>" + name + " <error>deleted.");
    }

    @Command("warps")
    @CommandPermission("bharatcore.warp.use")
    @Description("View all server warps")
    public void warps(Player sender) {
        if (!plugin.isModuleEnabled("warps")) {
            CC.send(sender, "<error>The warps module is disabled.");
            return;
        }
        new WarpsMenu(sender).open();
    }
}
