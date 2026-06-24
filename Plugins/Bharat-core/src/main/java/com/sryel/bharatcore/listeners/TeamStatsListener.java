package com.sryel.bharatcore.listeners;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.model.Team;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDeathEvent;

import java.util.UUID;

public class TeamStatsListener implements Listener {

    private final BharatCore plugin;

    public TeamStatsListener(BharatCore plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onBlockBreak(BlockBreakEvent event) {
        Player player = event.getPlayer();
        Team team = plugin.getTeamManager().getTeam(player.getUniqueId());
        if (team != null) {
            Team.MemberStats stats = team.getMemberStats(player.getUniqueId());
            if (stats != null) {
                stats.blocksBroken++;
                team.setDirty(true);
            }
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onBlockPlace(BlockPlaceEvent event) {
        Player player = event.getPlayer();
        Team team = plugin.getTeamManager().getTeam(player.getUniqueId());
        if (team != null) {
            Team.MemberStats stats = team.getMemberStats(player.getUniqueId());
            if (stats != null) {
                stats.blocksPlaced++;
                team.setDirty(true);
            }
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onEntityDeath(EntityDeathEvent event) {
        if (event.getEntity().getKiller() != null) {
            Player player = event.getEntity().getKiller();
            Team team = plugin.getTeamManager().getTeam(player.getUniqueId());
            if (team != null) {
                Team.MemberStats stats = team.getMemberStats(player.getUniqueId());
                if (stats != null) {
                    stats.mobsKilled++;
                    team.setDirty(true);
                }
            }
        }
    }
}
