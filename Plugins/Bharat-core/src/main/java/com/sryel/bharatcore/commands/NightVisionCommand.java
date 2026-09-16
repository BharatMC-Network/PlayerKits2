package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.bukkit.annotation.CommandPermission;

public class NightVisionCommand {
    private final BharatCore plugin;

    public NightVisionCommand(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Command({"nv", "nightvision"})
    @Description("Toggle infinite night vision")
    @CommandPermission("bharatcore.nv")
    public void nightVision(Player player) {
        if (!plugin.isModuleEnabled("nightvision")) {
            CC.send(player, "<error>The night vision module is disabled.");
            return;
        }

        plugin.getNightVisionManager().toggleNightVision(player);
    }
}
