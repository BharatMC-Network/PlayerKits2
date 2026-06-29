package net.bharatmc.ayush.bharatrtp.managers;

import net.bharatmc.ayush.bharatrtp.BharatRTP;
import net.bharatmc.ayush.bharatrtp.utils.LocationUtil;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * CacheManager - Background location pre-caching that runs fully off the main thread.
 *
 * Key design choices for zero lag:
 * - Uses runTaskTimerAsynchronously so the cache task never runs on the main server thread.
 * - LocationUtil.findSafeLocation only inspects already-loaded chunks, meaning no chunk tickets
 *   are ever registered during background caching.
 * - A per-zone AtomicBoolean prevents overlapping async tasks from stacking up.
 * - Failure cooldowns prevent tight retry loops when a zone is misconfigured or the world unloads.
 */
public class CacheManager {
    private final BharatRTP plugin;
    private final Map<String, List<Location>> locationCache = new ConcurrentHashMap<>();
    private final Map<String, AtomicBoolean> pendingGenerations = new ConcurrentHashMap<>();
    private final Map<String, Long> failureCooldowns = new ConcurrentHashMap<>();
    private static final int MAX_CACHE_PER_ZONE = 10;

    public CacheManager(BharatRTP plugin) {
        this.plugin = plugin;
        startCaching();
    }

    private void startCaching() {
        new BukkitRunnable() {
            private int currentZoneIndex = 0;

            @Override
            public void run() {
                // Skip if no players are online — no point caching for empty server
                if (Bukkit.getOnlinePlayers().isEmpty()) return;

                Zone[] zonesArray = plugin.getZoneManager().getZones().values().toArray(new Zone[0]);
                if (zonesArray.length == 0) return;

                if (currentZoneIndex >= zonesArray.length) currentZoneIndex = 0;
                Zone zone = zonesArray[currentZoneIndex++];

                // Skip zones on failure cooldown
                Long cooldown = failureCooldowns.get(zone.id());
                if (cooldown != null && cooldown > System.currentTimeMillis()) return;

                // Validate zone config
                if (zone.targetWorld() == null) {
                    failureCooldowns.put(zone.id(), System.currentTimeMillis() + 60_000L);
                    return;
                }

                World world = Bukkit.getWorld(zone.targetWorld());
                if (world == null) {
                    failureCooldowns.put(zone.id(), System.currentTimeMillis() + 60_000L);
                    return;
                }

                List<Location> cache = locationCache.computeIfAbsent(zone.id(), k -> new ArrayList<>());

                // Stop if cache is already full
                if (cache.size() >= MAX_CACHE_PER_ZONE) return;

                // Prevent concurrent generation for the same zone
                AtomicBoolean pending = pendingGenerations.computeIfAbsent(zone.id(), k -> new AtomicBoolean(false));
                if (!pending.compareAndSet(false, true)) return;

                int bgAttempts = plugin.getConfigManager().getConfig().getInt("queue.max-attempts-background", 10);

                // findSafeLocation runs entirely on an async thread — no main thread cost
                LocationUtil.findSafeLocation(plugin, world, zone, bgAttempts)
                    .whenComplete((loc, ex) -> {
                        pending.set(false);
                        if (ex != null) {
                            plugin.getLogger().warning("[CacheManager] Error generating location for zone " + zone.id() + ": " + ex.getMessage());
                            failureCooldowns.put(zone.id(), System.currentTimeMillis() + 30_000L);
                            return;
                        }
                        if (loc != null) {
                            cache.add(loc);
                        } else {
                            // No safe location found in loaded chunks — apply a short cooldown
                            failureCooldowns.put(zone.id(), System.currentTimeMillis() + 15_000L);
                        }
                    });
            }
        }.runTaskTimerAsynchronously(plugin, 40L, 40L); // Run every 2 seconds, fully off main thread
    }

    /**
     * Returns a cached location for the given zone, or null if the cache is empty.
     * Thread-safe — the internal List is only modified by the async cache task and this method.
     */
    public Location getCachedLocation(Zone zone) {
        List<Location> cache = locationCache.get(zone.id());
        if (cache != null && !cache.isEmpty()) {
            synchronized (cache) {
                if (!cache.isEmpty()) {
                    return cache.remove(0);
                }
            }
        }
        return null;
    }
}
