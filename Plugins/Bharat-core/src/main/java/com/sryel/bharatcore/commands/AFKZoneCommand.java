package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.*;
import revxrsal.commands.bukkit.annotation.CommandPermission;

@Command("afkzone")
public class AFKZoneCommand {

    private final BharatCore plugin;

    public AFKZoneCommand(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Subcommand("wand")
    @CommandPermission("bharatcore.admin")
    @Description("Get the AFK Zone selection wand")
    public void wand(Player p) {
        p.getInventory().addItem(plugin.getAfkZoneManager().getWand());
        CC.send(p, "<#7AFB00>Received AFK Zone selection wand.");
    }

    @Subcommand("create")
    @CommandPermission("bharatcore.admin")
    @Description("Create a new AFK zone from your selection")
    public void create(Player p, String name, double reward) {
        Location[] sel = plugin.getAfkZoneManager().getSelection(p);
        if (sel == null || sel[0] == null || sel[1] == null) {
            CC.send(p, "<error>Please select two points first using the wand!");
            return;
        }

        plugin.getAfkZoneManager().createRegion(name, sel[0], sel[1], reward, "");

        CC.send(p, "<#7AFB00>Created AFK Zone <white>" + name + " <#7AFB00>with reward <white>" + reward + " Shards/min<#7AFB00>.");
    }

    @Subcommand("reload")
    @CommandPermission("bharatcore.admin")
    @Description("Reload the AFK zone configuration")
    public void reload(CommandSender p) {
        plugin.getAfkZoneManager().load();
        CC.send(p, "<#7AFB00>AFK Zone configuration reloaded.");
    }

    @Subcommand("list")
    @Description("List all players in the AFK zone")
    public void list(CommandSender p) {
        java.util.List<Player> inZone = plugin.getAfkZoneManager().getPlayersInZones();
        if (inZone.isEmpty()) {
            CC.send(p, "<error>There are currently no players in the AFK zone.");
            return;
        }

        CC.send(p, "<#7AFB00>Players in AFK Zone (<white>" + inZone.size() + "<#7AFB00>):");
        StringBuilder sb = new StringBuilder("<gray>");
        for (int i = 0; i < inZone.size(); i++) {
            sb.append(inZone.get(i).getName());
            if (i < inZone.size() - 1) sb.append(", ");
        }
        CC.send(p, sb.toString());
    }
}
