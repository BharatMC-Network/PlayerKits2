package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import org.bukkit.entity.Player;

public class FreezeManager {

    private final BharatCore plugin;
    private final Set<UUID> frozenPlayers = new HashSet<>();
    private final Set<UUID> screenSharePlayers = new HashSet<>();
    private final Set<UUID> tempMenuBypass = new HashSet<>();

    public boolean isTempMenuBypass(UUID uuid) {
        return tempMenuBypass.contains(uuid);
    }

    public void grantTempMenuBypass(Player player, int seconds) {
        UUID uuid = player.getUniqueId();
        tempMenuBypass.add(uuid);
        com.sryel.bharatcore.utils.SchedulerUtil.runGlobalDelayed(() -> {
            tempMenuBypass.remove(uuid);
            if (isScreenShareFrozen(uuid) && player.isOnline() && !(player.getOpenInventory().getTopInventory().getHolder() instanceof com.sryel.bharatcore.gui.FreezeMenu)) {
                player.openInventory(new com.sryel.bharatcore.gui.FreezeMenu().getInventory());
            }
        }, seconds * 20L);
    }

    public FreezeManager(BharatCore plugin) {
        this.plugin = plugin;
    }

    public boolean isFrozen(UUID uuid) {
        return frozenPlayers.contains(uuid);
    }

    public boolean isScreenShareFrozen(UUID uuid) {
        return screenSharePlayers.contains(uuid);
    }

    public void setFrozen(Player player, boolean freeze, boolean isScreenShare) {
        if (freeze) {
            frozenPlayers.add(player.getUniqueId());
            if (isScreenShare) {
                screenSharePlayers.add(player.getUniqueId());
                player.openInventory(new com.sryel.bharatcore.gui.FreezeMenu().getInventory());
            } else {
                sendFreezeAlert(player);
            }
        } else {
            frozenPlayers.remove(player.getUniqueId());
            screenSharePlayers.remove(player.getUniqueId());
            player.sendMessage(CC.parseMixed("<success>You have been unfrozen!"));
            player.clearTitle();
            if (player.getOpenInventory().getTopInventory().getHolder() instanceof com.sryel.bharatcore.gui.FreezeMenu) {
                player.closeInventory();
            }
        }
    }

    public void toggleFreeze(Player player) {
        setFrozen(player, !isFrozen(player.getUniqueId()), false);
    }

    public void removePlayer(UUID uuid) {
        frozenPlayers.remove(uuid);
        screenSharePlayers.remove(uuid);
    }

    private void sendFreezeAlert(Player player) {
        player.sendMessage(CC.parseMixed("<error><bold>YOU HAVE BEEN FROZEN BY STAFF!"));
        player.sendMessage(CC.parseMixed("<gray>You have been punished for and join discord link to talk with staff"));
        player.sendMessage(CC.parseMixed("<warning>discord.gg/bharatmc"));
        
        player.showTitle(net.kyori.adventure.title.Title.title(
            CC.parseMixed("<error><bold>FROZEN"),
            CC.parseMixed("<white>Do not log out!"),
            net.kyori.adventure.title.Title.Times.times(
                java.time.Duration.ofMillis(500),
                java.time.Duration.ofMillis(300000), // Very long stay
                java.time.Duration.ofMillis(500)
            )
        ));
    }
}
