package com.sryel.bharatkeyall.hooks;

import com.sryel.bharatkeyall.BharatKeyall;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.OfflinePlayer;

public class PAPIExpansion extends PlaceholderExpansion {

    private final BharatKeyall plugin;

    public PAPIExpansion(BharatKeyall plugin) {
        this.plugin = plugin;
    }

    @Override
    public String getIdentifier() {
        return "bharatkeyall";
    }

    @Override
    public String getAuthor() {
        return "brdshado";
    }

    @Override
    public String getVersion() {
        return plugin.getDescription().getVersion();
    }

    @Override
    public boolean persist() {
        return true;
    }

    @Override
    public String onRequest(OfflinePlayer player, String params) {
        if (params.equalsIgnoreCase("next_target")) {
            int nextTarget = plugin.getKeyallManager().getNextAvailableTarget();
            return nextTarget == -1 ? "Max Reached" : String.valueOf(nextTarget);
        }

        if (params.equalsIgnoreCase("cooldown_active")) {
            return plugin.getKeyallManager().getHighestCooldownMillis() > 0 ? "Yes" : "No";
        }

        if (params.equalsIgnoreCase("cooldown")) {
            long millis = plugin.getKeyallManager().getHighestCooldownMillis();
            if (millis <= 0) {
                return plugin.getKeyallManager().format(plugin.getConfig().getString("messages.cooldown-none", "Ready!"), null);
            }

            long totalSecs = millis / 1000;
            long hours = totalSecs / 3600;
            long minutes = (totalSecs % 3600) / 60;
            long seconds = totalSecs % 60;

            String format = plugin.getConfig().getString("messages.cooldown-format", "%H%h %M%m %S%s");
            return format.replace("%H%", String.format("%02d", hours))
                         .replace("%M%", String.format("%02d", minutes))
                         .replace("%S%", String.format("%02d", seconds));
        }

        if (params.equalsIgnoreCase("status")) {
            if (plugin.getKeyallManager().getCurrentMode() == com.sryel.bharatkeyall.manager.KeyallManager.KeyallMode.TIMED) {
                long nextTime = plugin.getKeyallManager().getNextTimedKeyallTime();
                if (nextTime <= 0) return "Starting...";
                
                long remainingMillis = nextTime - System.currentTimeMillis();
                if (remainingMillis <= 0) return "Dropping Now!";
                
                long totalSecs = remainingMillis / 1000;
                long hours = totalSecs / 3600;
                long minutes = (totalSecs % 3600) / 60;
                long seconds = totalSecs % 60;

                String format = plugin.getConfig().getString("messages.cooldown-format", "%H%h %M%m %S%s");
                return format.replace("%H%", String.format("%02d", hours))
                             .replace("%M%", String.format("%02d", minutes))
                             .replace("%S%", String.format("%02d", seconds));
            }

            int online = org.bukkit.Bukkit.getOnlinePlayers().size();
            Integer chasingTarget = plugin.getKeyallManager().getChasingTarget();
            long highestCooldown = plugin.getKeyallManager().getHighestCooldownMillis();

            String targetStr = (chasingTarget != null) ? (online + "/" + chasingTarget) : "Max Reached";
            
            String cooldownStr = "";
            if (highestCooldown > 0) {
                long totalSecs = highestCooldown / 1000;
                long hours = totalSecs / 3600;
                long minutes = (totalSecs % 3600) / 60;
                long seconds = totalSecs % 60;

                String format = plugin.getConfig().getString("messages.cooldown-format", "%H%h %M%m %S%s");
                cooldownStr = format.replace("%H%", String.format("%02d", hours))
                             .replace("%M%", String.format("%02d", minutes))
                             .replace("%S%", String.format("%02d", seconds));
            }

            if (highestCooldown > 0 && chasingTarget != null) {
                // Alternate based on configured seconds
                long alternateSecs = plugin.getConfig().getLong("status-placeholder-alternate-seconds", 75);
                if (alternateSecs <= 0) alternateSecs = 1; // Prevent division by zero
                long currentSec = System.currentTimeMillis() / 1000;
                if ((currentSec / alternateSecs) % 2 == 0) {
                    return cooldownStr;
                } else {
                    return targetStr;
                }
            } else if (highestCooldown > 0) {
                return cooldownStr;
            } else if (chasingTarget != null) {
                return targetStr;
            } else {
                return "No Tiers";
            }
        }

        return null; // Placeholder is unknown by the Expansion
    }
}
