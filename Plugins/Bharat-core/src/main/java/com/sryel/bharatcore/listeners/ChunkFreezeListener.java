package com.sryel.bharatcore.listeners;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.SchedulerUtil;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Prevents players from falling into the void due to randomly unloaded chunks.
 *
 * When a player's destination chunk is not loaded, they are teleported back
 * to their last recorded safe location instead of falling through.
 *
 * Safe locations are updated every time the player moves in a valid, loaded chunk.
 */
public class ChunkFreezeListener implements Listener {

    private final BharatCore plugin;

    /** Last known safe location per player UUID */
    private final Map<UUID, Location> safeLocations = new ConcurrentHashMap<>();

    /** Cooldown to avoid spamming the rescue teleport */
    private final Map<UUID, Long> rescueCooldown = new ConcurrentHashMap<>();

    private static final long RESCUE_COOLDOWN_MS = 2000; // 2 seconds between rescues

    public ChunkFreezeListener(BharatCore plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onMove(PlayerMoveEvent event) {
        // Only check when the player moves to a new block (perf optimization)
        Location from = event.getFrom();
        Location to   = event.getTo();
        if (to == null) return;
        if (from.getBlockX() == to.getBlockX()
                && from.getBlockY() == to.getBlockY()
                && from.getBlockZ() == to.getBlockZ()) return;

        Player player = event.getPlayer();
        UUID   uuid   = player.getUniqueId();

        int chunkX = to.getBlockX() >> 4;
        int chunkZ = to.getBlockZ() >> 4;

        // If the destination chunk is not loaded, snap the player back
        if (!to.getWorld().isChunkLoaded(chunkX, chunkZ)) {
            // ALWAYS cancel current movement — set the to-location back to from
            // This prevents the player from entering the unloaded chunk and triggering cascade loads
            event.setTo(from.clone());

            long now = System.currentTimeMillis();
            Long lastRescue = rescueCooldown.get(uuid);
            if (lastRescue != null && now - lastRescue < RESCUE_COOLDOWN_MS) return;

            rescueCooldown.put(uuid, now);

            Location safe = safeLocations.get(uuid);
            if (safe == null) {
                // Fallback: use world spawn or configured spawn
                safe = plugin.getConfigManager().getSpawnLocation();
                if (safe == null) safe = player.getWorld().getSpawnLocation();
            }

            final Location destination = safe.clone();

            // Teleport on the next tick to avoid event-cancellation race
            SchedulerUtil.runGlobalDelayed(() -> {
                if (player.isOnline()) {
                    player.teleport(destination);
                    CC.send(player, "<warning><bold>⚠</bold> <gray>Chunk not loaded — you were safely returned to your last position.");
                }
            }, 1L);

            return;
        }

        // Chunk is loaded: update the safe location cache
        // Only record if the player's Y is above the void (> 0) and chunk is actually safe
        if (to.getY() > 0) {
            safeLocations.put(uuid, to.clone());
        }
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        UUID uuid = event.getPlayer().getUniqueId();
        safeLocations.remove(uuid);
        rescueCooldown.remove(uuid);
    }
}
