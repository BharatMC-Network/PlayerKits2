package net.bharatmc.ayush.bharatrtp.commands;

import net.bharatmc.ayush.bharatrtp.BharatRTP;
import net.bharatmc.ayush.bharatrtp.managers.Zone;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class WildCommand implements CommandExecutor, TabCompleter {
    private final BharatRTP plugin;

    public WildCommand(BharatRTP plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Only players can use this command.");
            return true;
        }

        if (!player.hasPermission("bharatrtp.use")) {
            plugin.getMessageUtil().sendMessage(player, "no-permission");
            return true;
        }

        // Find zone based on player's current world
        String currentWorld = player.getWorld().getName();
        Zone zone = null;
        for (Zone z : plugin.getZoneManager().getZones().values()) {
            if (z.worldName().equalsIgnoreCase(currentWorld) || z.targetWorld().equalsIgnoreCase(currentWorld)) {
                zone = z;
                break;
            }
        }

        // Fallback to overworld if no matching zone found
        if (zone == null) {
            zone = plugin.getZoneManager().getZone("overworld");
        }

        if (zone == null) {
            plugin.getMessageUtil().sendMessage(player, "invalid-zone");
            return true;
        }

        if (!zone.rtpEnabled() && !player.hasPermission("bharatrtp.bypass." + zone.id())) {
            plugin.getMessageUtil().sendMessage(player, "zone-disabled");
            return true;
        }

        if (plugin.getCooldownManager().isOnCooldown(player)) {
            long remaining = plugin.getCooldownManager().getRemainingCooldown(player);
            java.util.Map<String, String> placeholders = new java.util.HashMap<>();
            placeholders.put("cooldown", String.valueOf(remaining));
            plugin.getMessageUtil().sendMessage(player, "cooldown", placeholders);
            return true;
        }

        java.util.Map<String, String> placeholders = new java.util.HashMap<>();
        placeholders.put("zone", zone.id());
        plugin.getMessageUtil().sendMessage(player, "teleporting", placeholders);

        org.bukkit.World world = org.bukkit.Bukkit.getWorld(zone.targetWorld());
        if (world == null) {
            player.sendMessage("§cThe target world for this zone is not loaded!");
            return true;
        }

        int maxAttempts = plugin.getConfigManager().getConfig().getInt("queue.max-attempts", 50);



        // 1. Try pre-cached location first for instant teleportation (0ms)
        org.bukkit.Location cachedLoc = plugin.getCacheManager().getCachedLocation(zone);
        if (cachedLoc != null) {
            plugin.getTeleportManager().processTeleport(player, cachedLoc, zone);
            return true;
        }

        if (plugin.getConfigManager().getConfig().getBoolean("cancel-on-move", true)) {
            plugin.getMovementTracker().registerSearch(player);
        }

        final Zone finalZone = zone;

        net.bharatmc.ayush.bharatrtp.utils.LocationUtil.findSafeLocation(plugin, world, finalZone, maxAttempts).thenAccept(loc -> {
            boolean cancelled = false;
            if (plugin.getConfigManager().getConfig().getBoolean("cancel-on-move", true)) {
                cancelled = plugin.getMovementTracker().isCancelled(player);
                plugin.getMovementTracker().unregisterSearch(player);
            }
            
            if (cancelled) return;

            if (loc != null && player.isOnline()) {
                plugin.getTeleportManager().processTeleport(player, loc, finalZone);
            } else if (player.isOnline()) {
                java.util.Map<String, String> failPlaceholders = new java.util.HashMap<>();
                failPlaceholders.put("zone", finalZone.id());
                plugin.getMessageUtil().sendMessage(player, "teleport-failed", failPlaceholders);
            }
        });

        return true;
    }

    @Override
    public List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String alias, @NotNull String[] args) {
        return new ArrayList<>();
    }
}
