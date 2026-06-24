package net.bharatmc.pvp.commands;

import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;

public class SettingsCommand {

    @Command("settings")
    @Description("Open your settings menu")
    public void settings(Player player) {
        net.bharatmc.pvp.ui.SettingsGui.open(player);
    }
}
