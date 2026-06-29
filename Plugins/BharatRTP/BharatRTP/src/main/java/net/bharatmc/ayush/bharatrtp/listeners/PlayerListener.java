package net.bharatmc.ayush.bharatrtp.listeners;

import net.bharatmc.ayush.bharatrtp.BharatRTP;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class PlayerListener implements Listener {
    private final BharatRTP plugin;

    public PlayerListener(BharatRTP plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        plugin.getMatchmakingManager().leaveQueue(event.getPlayer());
        if (plugin.getMovementTracker() != null) {
            plugin.getMovementTracker().unregisterSearch(event.getPlayer());
        }
    }

    @EventHandler
    public void onPlayerMove(PlayerMoveEvent event) {
        boolean cancelOnMove = plugin.getConfigManager().getConfig().getBoolean("cancel-on-move", true);
        if (!cancelOnMove) return;

        Player player = event.getPlayer();
        if (plugin.getMovementTracker() != null && plugin.getMovementTracker().isSearching(player)) {
            Location from = event.getFrom();
            Location to = event.getTo();
            
            if (to != null && (from.getBlockX() != to.getBlockX() || 
                              from.getBlockY() != to.getBlockY() || 
                              from.getBlockZ() != to.getBlockZ())) {
                plugin.getMovementTracker().cancelSearch(player);
                plugin.getMessageUtil().sendMessage(player, "teleport-cancelled-move");
            }
        }
    }
}
