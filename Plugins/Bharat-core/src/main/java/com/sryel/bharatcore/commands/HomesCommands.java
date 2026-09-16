package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.gui.HomesMenu;
import com.sryel.bharatcore.manager.HomesManager;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.*;
import revxrsal.commands.annotation.Suggest;

import java.util.Map;

public class HomesCommands {

    private final BharatCore plugin;

    public HomesCommands(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Command("homes")
    @Description("View all your homes")
    public void homes(Player sender, @Optional String targetName) {
        if (!plugin.isModuleEnabled("homes")) {
            CC.send(sender, "<error>The homes module is disabled.");
            return;
        }
        if (targetName != null && sender.hasPermission("bharatcore.staff")) {
            Player target = org.bukkit.Bukkit.getPlayer(targetName);
            if (target != null) {
                new HomesMenu(sender, target, 1).open();
                return;
            } else {
                CC.send(sender, "<error>Player not found or offline.");
                return;
            }
        }
        new HomesMenu(sender, sender, 1).open();
    }

    @Command("home")
    @Description("Teleport to one of your homes")
    public void home(Player sender, @Optional @Suggest("@homes") String name) {
        if (!plugin.isModuleEnabled("homes")) {
            CC.send(sender, "<error>The homes module is disabled.");
            return;
        }

        if (name == null) {
            homes(sender, null);
            return;
        }

        HomesManager manager = plugin.getHomesManager();
        Location loc = manager.getHome(sender.getUniqueId(), name.toLowerCase());
        if (loc == null) {
            if (sender.hasPermission("bharatcore.staff")) {
                Player target = org.bukkit.Bukkit.getPlayer(name);
                if (target != null) {
                    new HomesMenu(sender, target, 1).open();
                    return;
                }
            }
            CC.send(sender, "<error>Home '" + name + "' does not exist.");
            return;
        }

        manager.teleportWithDelay(sender, loc);
        sender.sendActionBar(CC.parseMixed("<success>Teleporting to home '<warning>" + name + "</yellow>'..."));
    }

    @Command("sethome")
    @Description("Set a new home at your location")
    public void setHome(Player sender, @Optional @Default("home") @Suggest("@homes") String name) {
        if (!plugin.isModuleEnabled("homes")) {
            CC.send(sender, "<error>The homes module is disabled.");
            return;
        }

        String restrictionMode = plugin.getConfig().getString("home-settings.world-restriction-mode", "none").toLowerCase();
        java.util.List<String> restrictedWorlds = plugin.getConfig().getStringList("home-settings.restricted-worlds");
        String currentWorld = sender.getWorld().getName();

        if (restrictionMode.equals("whitelist") && !restrictedWorlds.contains(currentWorld)) {
            CC.send(sender, "<error>You cannot set a home in this world.");
            return;
        } else if (restrictionMode.equals("blacklist") && restrictedWorlds.contains(currentWorld)) {
            CC.send(sender, "<error>You cannot set a home in this world.");
            return;
        }

        HomesManager manager = plugin.getHomesManager();
        int maxHomes = manager.getMaxHomes(sender);
        Map<String, Location> currentHomes = manager.getHomes(sender.getUniqueId());

        String homeName = name.toLowerCase();

        if (!currentHomes.containsKey(homeName) && currentHomes.size() >= maxHomes) {
            CC.send(sender, "<error>You have reached the maximum number of homes (" + maxHomes + ").");
            return;
        }

        manager.setHome(sender.getUniqueId(), homeName, sender.getLocation());
        CC.send(sender, "<success>Home '<warning>" + homeName + "</yellow>' has been set!");
    }

    @Command("delhome")
    @Description("Delete one of your homes")
    public void delHome(Player sender, @Suggest("@homes") String name) {
        if (!plugin.isModuleEnabled("homes")) {
            CC.send(sender, "<error>The homes module is disabled.");
            return;
        }

        HomesManager manager = plugin.getHomesManager();
        String homeName = name.toLowerCase();

        if (manager.getHome(sender.getUniqueId(), homeName) == null) {
            CC.send(sender, "<error>Home '" + homeName + "' does not exist.");
            return;
        }

        manager.deleteHome(sender.getUniqueId(), homeName);
        CC.send(sender, "<success>Home '<warning>" + homeName + "</yellow>' deleted.");
    }

    @Command("phome")
    @Description("View or teleport to public homes")
    public void phome(Player sender, @Optional @Suggest("@public_homes") String target) {
        if (!plugin.isModuleEnabled("homes")) {
            CC.send(sender, "<error>The homes module is disabled.");
            return;
        }

        if (target != null && target.contains(":")) {
            HomesManager.PublicHome ph = plugin.getHomesManager().publicHomes.get(target.toLowerCase());
            if (ph != null) {
                plugin.getTeleportManager().teleportWithWarmup(sender, ph.location, plugin.getConfig().getInt("teleport-settings.home-warmup", 5));
                sender.sendActionBar(CC.parseMixed("<success>Teleporting to public home '<warning>" + target + "</yellow>'..."));
                return;
            }
        }
        
        // Open GUI if no target or target not found
        // sender.openInventory(new PublicHomesMenu(sender).getInventory());
        CC.send(sender, "<warning>Public Homes functionality is active. Use /home <player>:<name> or browse via GUI (Coming soon).");
    }

    @Command("setpublic")
    @Description("Make one of your homes public")
    public void setPublic(Player sender, @Suggest("@homes") String name) {
        if (!plugin.isModuleEnabled("homes")) {
            CC.send(sender, "<error>The homes module is disabled.");
            return;
        }

        HomesManager manager = plugin.getHomesManager();
        if (manager.getHome(sender.getUniqueId(), name.toLowerCase()) == null) {
            CC.send(sender, "<error>Home '" + name + "' does not exist.");
            return;
        }

        manager.setHomePublic(sender.getUniqueId(), name, true);
        CC.send(sender, "<#7AFB00>✔ Home '<white>" + name + "</white>' is now <#7AFB00>PUBLIC<gray>.");
    }
}
