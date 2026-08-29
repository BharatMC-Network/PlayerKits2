package com.sryel.bharatcore.bounty.listener;

import com.sryel.bharatcore.bounty.BmcBountyPlugin;
import com.sryel.bharatcore.bounty.util.Scheduler;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class PlayerListener implements Listener {
    private final BmcBountyPlugin plugin;

    public PlayerListener(BmcBountyPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        plugin.bountyService().bounty(player.getUniqueId()).thenAccept(optional -> Scheduler.runTaskForEntity(plugin, player, () -> {
            if (optional.isPresent() && plugin.configs().settings().wantedGlow()) {
                player.setGlowing(true);
            }
        }));
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        event.getPlayer().setGlowing(false);
    }
}
