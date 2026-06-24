package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.bukkit.annotation.CommandPermission;

public class TeleportCommands {

    private final BharatCore plugin;

    public TeleportCommands(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Command("back")
    @CommandPermission("bharatcore.perks.back")
    @Description("Teleport to your previous location (death or teleport)")
    public void back(Player sender) {
        Location lastLoc = plugin.getTeleportManager().getLastLocation(sender.getUniqueId());
        if (lastLoc == null || lastLoc.getWorld() == null) {
            CC.send(sender, "<red><bold>✗</bold> <gray>You have no previous location to return to.");
            return;
        }

        int warmup = plugin.getConfig().getInt("teleport-settings.back-warmup", 3);
        CC.send(sender, "<green><bold>✔</bold> <gray>Returning to your previous location...");
        plugin.getTeleportManager().teleportWithWarmup(sender, lastLoc, warmup);
    }
}
