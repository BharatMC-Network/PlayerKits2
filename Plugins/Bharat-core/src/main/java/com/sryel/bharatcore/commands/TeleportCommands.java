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
    public void back(Player sender, @revxrsal.commands.annotation.Optional Integer index) {
        int targetIndex = 1;
        if (index != null) {
            if (sender.hasPermission("bharatcore.perks.back.advanced")) {
                if (index < 1 || index > 5) {
                    CC.send(sender, "<red><bold>✗</bold> <gray>You can only go back to your last 1-5 locations!");
                    return;
                }
                targetIndex = index;
            } else {
                CC.send(sender, "<red><bold>✗</bold> <gray>You need the <yellow>Advanced Back</yellow> perk to access older history!");
                return;
            }
        }

        Location lastLoc = plugin.getTeleportManager().getLastLocation(sender.getUniqueId(), targetIndex);
        if (lastLoc == null || lastLoc.getWorld() == null) {
            CC.send(sender, "<red><bold>✗</bold> <gray>No location found at history index " + targetIndex + ".");
            return;
        }

        int warmup = plugin.getConfig().getInt("teleport-settings.back-warmup", 3);
        CC.send(sender, "<green><bold>✔</bold> <gray>Returning to your previous location (" + targetIndex + ")...");
        plugin.getTeleportManager().teleportWithWarmup(sender, lastLoc, warmup);
    }
}
