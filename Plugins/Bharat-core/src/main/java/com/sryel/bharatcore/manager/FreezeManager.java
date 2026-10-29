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
            // First safely ground the player so Anticheat doesn't flag or kick them for hovering in mid-air
            teleportToSafeGround(player);

            frozenPlayers.add(player.getUniqueId());
            com.sryel.bharatcore.manager.SoundManager.play(player, "moderation.player-frozen");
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

    /**
     * Safely locates the nearest solid ground block beneath the player or around them,
     * resetting their velocity and fall distance to prevent anticheat flight/hover kicks.
     */
    private void teleportToSafeGround(Player player) {
        org.bukkit.Location loc = player.getLocation();
        org.bukkit.World world = player.getWorld();

        // If the player is already standing firmly on a solid block, just nullify velocity
        org.bukkit.block.Block currentGround = loc.clone().subtract(0, 0.1, 0).getBlock();
        if (currentGround.getType().isSolid()) {
            player.setVelocity(new org.bukkit.util.Vector(0, 0, 0));
            player.setFallDistance(0f);
            return;
        }

        // Search downwards for the nearest solid, non-lethal block
        int startY = loc.getBlockY();
        int minY = Math.max(world.getMinHeight(), startY - 64);
        org.bukkit.Location safeTarget = null;

        for (int y = startY; y >= minY; y--) {
            org.bukkit.block.Block block = world.getBlockAt(loc.getBlockX(), y, loc.getBlockZ());
            org.bukkit.block.Block above1 = world.getBlockAt(loc.getBlockX(), y + 1, loc.getBlockZ());
            org.bukkit.block.Block above2 = world.getBlockAt(loc.getBlockX(), y + 2, loc.getBlockZ());

            if (block.getType().isSolid() && !block.isLiquid() 
                    && block.getType() != org.bukkit.Material.LAVA 
                    && block.getType() != org.bukkit.Material.FIRE
                    && block.getType() != org.bukkit.Material.CACTUS
                    && !above1.getType().isSolid() && !above2.getType().isSolid()) {
                safeTarget = new org.bukkit.Location(world, loc.getX(), y + 1, loc.getZ(), loc.getYaw(), loc.getPitch());
                break;
            }
        }

        // If no safe block was found straight down (e.g., void or high over air), fallback to world spawn or top solid block
        if (safeTarget == null) {
            org.bukkit.block.Block highest = world.getHighestBlockAt(loc);
            if (highest.getType().isSolid()) {
                safeTarget = highest.getLocation().add(0.5, 1, 0.5);
                safeTarget.setYaw(loc.getYaw());
                safeTarget.setPitch(loc.getPitch());
            } else if (plugin.getConfigManager() != null && plugin.getConfigManager().spawnLocation != null) {
                safeTarget = plugin.getConfigManager().spawnLocation.clone();
            } else {
                safeTarget = world.getSpawnLocation();
            }
        }

        player.teleport(safeTarget);
        player.setVelocity(new org.bukkit.util.Vector(0, 0, 0));
        player.setFallDistance(0f);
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
