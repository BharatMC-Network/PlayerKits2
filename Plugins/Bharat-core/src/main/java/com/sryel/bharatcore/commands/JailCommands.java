package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.manager.JailManager;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import revxrsal.commands.annotation.*;
import revxrsal.commands.bukkit.annotation.CommandPermission;

public class JailCommands {

    private final BharatCore plugin;

    public JailCommands(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Command("jail")
    @CommandPermission("bharatcore.admin.jail")
    @Description("Jail a player")
    public void jailCommand(CommandSender sender, @Suggest("@players") String targetName, @Optional String timeStr, @Optional String reasonStr) {
        Player target = Bukkit.getPlayer(targetName);
        if (target == null) {
            CC.send(sender, "<error>Player not found or offline.");
            return;
        }

        if (plugin.getJailManager().getJails().isEmpty()) {
            CC.send(sender, "<error>No jails have been created yet.");
            return;
        }
        
        String jailName = plugin.getJailManager().getJails().iterator().next().name; // Default to first jail

        long timeMillis;
        String reason;

        if (timeStr != null && timeStr.matches("\\d+[dhms]")) {
            timeMillis = com.sryel.bharatcore.utils.TimeUtil.parseTime(timeStr);
            reason = reasonStr != null ? reasonStr : "Rule Violations";
        } else {
            // Auto calculate time based on jail count
            int count = plugin.getJailManager().getJailCount(target.getUniqueId());
            timeMillis = (30L * 60L * 1000L) * (1L << count); // 30m * 2^count
            
            if (timeStr != null) {
                reason = timeStr + (reasonStr != null ? " " + reasonStr : "");
            } else {
                reason = "Rule Violations";
            }
        }
        
        if (reason.length() > 250) reason = reason.substring(0, 250); // DB limit

        plugin.getJailManager().jailPlayer(target, jailName, timeMillis, reason, sender.getName());
        CC.send(sender, "<success>Jailed " + target.getName() + " for " + (timeMillis/60000) + " minutes.");
        plugin.getAuditManager().log(sender, "JAIL", "Jailed " + target.getName() + " for " + (timeMillis/60000) + "m. Reason: " + reason);
    }

    @Command("unjail")
    @CommandPermission("bharatcore.admin.unjail")
    @Description("Unjail a player")
    public void unjailCommand(CommandSender sender, @Suggest("@players") String targetName) {
        Player target = Bukkit.getPlayer(targetName);
        if (target == null) {
            CC.send(sender, "<error>Player not found.");
            return;
        }

        if (!plugin.getJailManager().isJailed(target.getUniqueId())) {
            CC.send(sender, "<error>Player is not in jail.");
            return;
        }

        plugin.getJailManager().unjailPlayer(target.getUniqueId());
        CC.send(sender, "<success>Unjailed " + target.getName() + ".");
        plugin.getAuditManager().log(sender, "UNJAIL", "Unjailed " + target.getName());
    }

    @Command("jailwand")
    @CommandPermission("bharatcore.admin.jail")
    @Description("Get the jail wand to select boundaries")
    public void jailWand(Player player) {
        ItemStack wand = new com.sryel.bharatcore.utils.ItemBuilder(Material.WOODEN_AXE)
                .name("<secondary><b>Jail Wand")
                .lore("<gray>Left-click to set Pos 1", "<gray>Right-click to set Pos 2")
                .build();
        player.getInventory().addItem(wand);
        CC.send(player, "<success>Given jail wand.");
    }

    @Command("createjail")
    @CommandPermission("bharatcore.admin.jail")
    @Description("Create a jail from your wand selection")
    public void createJail(Player player, String name) {
        plugin.getJailManager().createJail(player, name);
    }
    
    @Command("setjailspawn")
    @CommandPermission("bharatcore.admin.jail")
    @Description("Update a jail's spawn to your location")
    public void setJailSpawn(Player player, String name) {
        JailManager.Jail jail = plugin.getJailManager().getJail(name);
        if (jail == null) {
            CC.send(player, "<error>Jail '" + name + "' not found.");
            return;
        }
        plugin.getJailManager().setJailSpawn(name, player.getLocation());
        CC.send(player, "<success>Spawn for jail '" + name + "' set to your location.");
    }

    @Command("jailmenu")
    @CommandPermission("bharatcore.admin.jail")
    @Description("Open the Jail Menu")
    public void jailMenu(Player player) {
        new com.sryel.bharatcore.gui.JailMenu(plugin, player).open();
    }
}
