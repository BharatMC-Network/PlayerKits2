package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.model.SavedLocation;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.annotation.Subcommand;

import java.util.LinkedList;

public class TeleportCommands {

    private final BharatCore plugin;

    public TeleportCommands(BharatCore plugin) {
        this.plugin = plugin;
    }

    private int getMaxBacks(Player player) {
        if (player.hasPermission("bharatcore.perks.back.*") || player.hasPermission("bharatcore.staff.back")) {
            return 15; // Absolute maximum
        }
        
        int max = 0;
        for (int i = 1; i <= 15; i++) {
            if (player.hasPermission("bharatcore.perks.back." + i)) {
                max = i;
            }
        }
        
        // Fallback to legacy permissions
        if (max == 0) {
            if (player.hasPermission("bharatcore.perks.back.advanced")) return 5;
            if (player.hasPermission("bharatcore.perks.back")) return 1;
        }
        
        return max;
    }

    @Command("back list")
    @Description("View your recent teleport history")
    public void backList(Player sender) {
        int max = getMaxBacks(sender);
        if (max <= 0) {
            CC.send(sender, "<error><bold>?</bold> <gray>You do not have permission to use this perk.");
            return;
        }

        LinkedList<SavedLocation> history = plugin.getTeleportManager().getHistory(sender.getUniqueId());
        if (history == null || history.isEmpty()) {
            CC.send(sender, "<error><bold>o-</bold> <gray>You have no saved locations in your history.");
            return;
        }

        CC.send(sender, "<gray><strikethrough>      </strikethrough> <gradient:#7AFB00:#DFFF00><bold>Your Location History</bold></gradient> <gray><strikethrough>      </strikethrough>");
        
        int count = 0;
        long now = System.currentTimeMillis();
        for (SavedLocation loc : history) {
            count++;
            if (count > max) break;
            
            long diff = (now - loc.getTimestamp()) / 1000;
            String timeStr;
            if (diff < 60) timeStr = diff + "s ago";
            else if (diff < 3600) timeStr = (diff / 60) + "m ago";
            else timeStr = (diff / 3600) + "h ago";

            String envName = loc.getLocation().getWorld().getEnvironment().name().toLowerCase();
            envName = envName.substring(0, 1).toUpperCase() + envName.substring(1);
            if (envName.equals("Normal")) envName = "Overworld";

            // e.g. [1] 10s ago | Overworld (Death)
            String msg = "<dark_gray>[</dark_gray><success>" + count + "</green><dark_gray>]</dark_gray> " +
                         "<gray>" + timeStr + "</gray> <dark_gray>|</dark_gray> " +
                         "<warning>" + envName + "</yellow> " +
                         "<gray>(" + loc.getContext() + ")</gray> " +
                         "<click:run_command:'/back " + count + "'><hover:show_text:'<success>Click to teleport back!'><dark_gray>[</dark_gray><success><bold>TP</bold></green><dark_gray>]</dark_gray></hover></click>";
            CC.send(sender, msg);
        }
    }

    @Command("back")
    @Description("Teleport to your previous location (death or teleport)")
    public void back(Player sender, @revxrsal.commands.annotation.Default("1") Integer index) {
        int max = getMaxBacks(sender);
        if (max <= 0) {
            CC.send(sender, "<error><bold>?</bold> <gray>You do not have permission to use this perk.");
            return;
        }

        if (index < 1 || index > max) {
            CC.send(sender, "<error><bold>o-</bold> <gray>You can only go back to your last 1-" + max + " locations!");
            return;
        }

        SavedLocation savedLoc = plugin.getTeleportManager().getLastLocation(sender.getUniqueId(), index);
        Location lastLoc = savedLoc != null ? savedLoc.getLocation() : null;
        
        if (lastLoc == null || lastLoc.getWorld() == null) {
            CC.send(sender, "<error><bold>o-</bold> <gray>No location found at history index " + index + ".");
            return;
        }

        int warmup = plugin.getConfig().getInt("teleport-settings.back-warmup", 3);
        CC.send(sender, "<success><bold>?</bold> <gray>Returning to your previous location (" + index + ")...");
        plugin.getTeleportManager().teleportWithWarmup(sender, lastLoc, warmup);
    }
}
