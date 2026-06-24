package net.bharatmc.pvp.commands;

import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;

public class CosmeticsCommand {

    @Command({"cosmetics", "cosmetic"})
    @Description("Open your cosmetics menu")
    public void cosmetics(Player player) {
        if (player.hasMetadata("EDITING_KIT")) {
            player.sendMessage("§cYou cannot open cosmetics while editing a kit!");
            return;
        }
        net.bharatmc.pvp.ui.CosmeticsGui.openMain(player);
    }

    @Command("killeffects")
    @Description("Direct access to kill effects")
    public void killEffects(Player player) {
        if (player.hasMetadata("EDITING_KIT")) {
            player.sendMessage("§cYou cannot open cosmetics while editing a kit!");
            return;
        }
        net.bharatmc.pvp.ui.CosmeticsGui.openKillEffects(player);
    }

    @Command("killmessages")
    @Description("Direct access to kill messages")
    public void killMessages(Player player) {
        if (player.hasMetadata("EDITING_KIT")) {
            player.sendMessage("§cYou cannot open cosmetics while editing a kit!");
            return;
        }
        net.bharatmc.pvp.ui.CosmeticsGui.openKillMessages(player);
    }
}
