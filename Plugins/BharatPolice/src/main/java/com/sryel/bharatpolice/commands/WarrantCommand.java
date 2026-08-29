package com.sryel.bharatpolice.commands;

import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatpolice.BharatPolice;
import com.sryel.bharatpolice.manager.WarrantManager;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import com.sryel.bharatcore.lib.lamp.annotation.Command;
import com.sryel.bharatcore.lib.lamp.annotation.Subcommand;
import com.sryel.bharatcore.lib.lamp.bukkit.annotation.CommandPermission;

@Command("warrant")
public class WarrantCommand {

    private final BharatPolice plugin;
    private final WarrantManager warrantManager;

    public WarrantCommand(BharatPolice plugin, WarrantManager warrantManager) {
        this.plugin = plugin;
        this.warrantManager = warrantManager;
    }

    @Subcommand("issue")
    @CommandPermission("bharatpolice.judge")
    public void issueWarrant(Player player, String suspectName, String reason) {
        warrantManager.issueWarrant(suspectName, player.getUniqueId(), reason);
        CC.send(player, "&aYou have issued a warrant for &c" + suspectName + "&a.");

        Player suspect = Bukkit.getPlayer(suspectName);
        if (suspect != null && suspect.hasPermission("bharatpolice.cop")) {
            // Stripping corrupt cop logic
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + suspectName + " permission unset bharatpolice.cop");
            if (plugin.getPoliceManager().isOnDuty(suspect)) {
                plugin.getPoliceManager().toggleDuty(suspect);
                suspect.getInventory().clear();
                plugin.getPoliceManager().restoreInventory(suspect);
            }
            CC.send(suspect, "&4&l[!] &cYour badge has been stripped due to an active warrant!");
            Bukkit.broadcast(CC.parse("&4&l[CORRUPTION] &cOfficer " + suspectName + " has gone rogue! A warrant is out for their arrest."));
        } else {
            Bukkit.broadcast(CC.parse("&4&l[WARRANT] &cA warrant has been issued for &e" + suspectName + "&c by Judge " + player.getName() + "."));
        }
    }

    @Subcommand("revoke")
    @CommandPermission("bharatpolice.judge")
    public void revokeWarrant(Player player, String suspectName) {
        warrantManager.revokeWarrant(suspectName);
        CC.send(player, "&aYou have revoked the warrant for &c" + suspectName + "&a.");
        Bukkit.broadcast(CC.parse("&b&l[POLICE] &aThe warrant for &e" + suspectName + " &ahas been lifted."));
    }
}
