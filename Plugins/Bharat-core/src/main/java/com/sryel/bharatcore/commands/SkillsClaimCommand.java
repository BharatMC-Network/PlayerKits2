package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.gui.SkillsClaimMenu;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.bukkit.annotation.CommandPermission;

@Command({"skills", "skill"})
public class SkillsClaimCommand {

    private final BharatCore plugin;

    public SkillsClaimCommand(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Command({"skills claim", "skill claim"})
    @CommandPermission("bharatcore.skills.claim")
    public void claim(Player player) {
        player.openInventory(new SkillsClaimMenu(plugin, player).getInventory());
    }
}
