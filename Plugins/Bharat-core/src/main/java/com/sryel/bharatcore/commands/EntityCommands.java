package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.entity.*;
import revxrsal.commands.annotation.*;
import revxrsal.commands.annotation.Suggest;
import revxrsal.commands.bukkit.annotation.CommandPermission;

import java.util.ArrayList;
import java.util.List;

public class EntityCommands {

    private final BharatCore plugin;

    public EntityCommands(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Command("killall")
    @CommandPermission("bharatcore.killall")
    @Description("Kill entities by type or category")
    public void killAll(Entity sender, @Suggest("all mobs hostile passive animals players items projectiles everything") String target, @Optional String scope) {
        double radius = -1;
        List<World> targetWorlds = new ArrayList<>();

        if (sender instanceof Player p) {
            targetWorlds.add(p.getWorld());
        } else {
            targetWorlds.addAll(Bukkit.getWorlds());
        }

        if (scope != null) {
            if (scope.equals("*") || scope.equalsIgnoreCase("all") || scope.equalsIgnoreCase("global")) {
                targetWorlds = Bukkit.getWorlds();
            } else {
                World w = Bukkit.getWorld(scope);
                if (w != null) {
                    targetWorlds.clear();
                    targetWorlds.add(w);
                } else {
                    try {
                        radius = Double.parseDouble(scope);
                    } catch (NumberFormatException e) {
                        CC.send(sender, "<error>Invalid radius or world name.");
                        return;
                    }
                }
            }
        }

        int count = 0;
        String targetLower = target.toLowerCase();

        for (World world : targetWorlds) {
            List<Entity> list;
            if (radius > 0 && sender instanceof Player p && world.equals(p.getWorld())) {
                list = p.getNearbyEntities(radius, radius, radius);
            } else {
                list = world.getEntities();
            }

            for (Entity entity : list) {
                if (entity.equals(sender)) continue;

                boolean shouldKill = false;
                switch (targetLower) {
                    case "all", "everything" -> {
                        if (!(entity instanceof Player)) shouldKill = true;
                    }
                    case "mobs" -> {
                        if (entity instanceof Mob) shouldKill = true;
                    }
                    case "hostile", "monsters" -> {
                        if (entity instanceof Monster || entity instanceof Ghast || entity instanceof Slime || entity instanceof Phantom) shouldKill = true;
                    }
                    case "passive", "animals" -> {
                        if (entity instanceof Animals || entity instanceof Ambient || entity instanceof WaterMob) shouldKill = true;
                    }
                    case "players" -> {
                        if (entity instanceof Player && !entity.hasPermission("bharatcore.killall.exempt")) shouldKill = true;
                    }
                    case "items", "drops" -> {
                        if (entity instanceof Item) shouldKill = true;
                    }
                    case "projectiles" -> {
                        if (entity instanceof Projectile) shouldKill = true;
                    }
                    default -> {
                        try {
                            EntityType type = EntityType.valueOf(target.toUpperCase());
                            if (entity.getType() == type) shouldKill = true;
                        } catch (IllegalArgumentException ignored) {}
                    }
                }

                if (shouldKill) {
                    entity.remove();
                    count++;
                }
            }
        }

        String worldScope = targetWorlds.size() > 1 ? "of <white>all worlds" : "of <white>" + targetWorlds.get(0).getName();
        CC.send(sender, "<secondary>CLEANER <color:#666666>• <gray>Removed <secondary>" + count + " <gray>entities matching <white>" + targetLower + " <gray>in " + worldScope + (radius > 0 ? " <gray>(Radius: <white>" + radius + "<gray>)" : ""));
    }
}
