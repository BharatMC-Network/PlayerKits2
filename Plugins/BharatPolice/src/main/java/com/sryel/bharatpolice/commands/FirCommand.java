package com.sryel.bharatpolice.commands;

import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatpolice.BharatPolice;
import com.sryel.bharatpolice.manager.FirManager;
import org.bukkit.entity.Player;
import com.sryel.bharatcore.lib.lamp.annotation.Command;
import com.sryel.bharatcore.lib.lamp.annotation.Subcommand;
import com.sryel.bharatcore.lib.lamp.bukkit.annotation.CommandPermission;

@Command("fir")
public class FirCommand {

    private final BharatPolice plugin;
    private final FirManager firManager;

    public FirCommand(BharatPolice plugin, FirManager firManager) {
        this.plugin = plugin;
        this.firManager = firManager;
    }

    @Command("setpolicestation")
    @CommandPermission("bharatpolice.admin")
    public void setStation(Player player) {
        firManager.setStationLocation(player.getLocation());
        CC.send(player, "&aPolice Station location has been set to your current position.");
    }

    @Command("fir")
    public void registerFir(Player player, String suspectName, String reason) {
        if (player.hasPermission("bharatpolice.cop")) {
            CC.send(player, "&cPolice officers cannot file FIRs. They enforce them!");
            return;
        }

        if (firManager.getStationLocation() == null) {
            CC.send(player, "&cThe Police Station has not been set up yet. Contact an admin.");
            return;
        }

        if (!firManager.isAtStation(player.getLocation())) {
            CC.send(player, "&cYou must physically go to the Police Station to file an FIR!");
            return;
        }

        if (suspectName.equalsIgnoreCase(player.getName())) {
            CC.send(player, "&cYou cannot file an FIR against yourself!");
            return;
        }

        firManager.fileFir(player.getUniqueId(), suspectName, reason);
        CC.send(player, "&aYour FIR against &e" + suspectName + " &ahas been successfully registered.");
        CC.send(player, "&7A judge will review it and issue a warrant if necessary.");
        
        // Notify cops
        org.bukkit.Bukkit.getOnlinePlayers().stream()
                .filter(p -> p.hasPermission("bharatpolice.cop") || p.hasPermission("bharatpolice.judge"))
                .forEach(p -> CC.send(p, "&b[Police] &e" + player.getName() + " &7has filed an FIR against &c" + suspectName + "&7. Reason: &f" + reason));
    }
}
