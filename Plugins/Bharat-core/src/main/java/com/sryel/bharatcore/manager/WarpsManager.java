package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.SchedulerUtil;
import com.sryel.bharatcore.utils.BCTask;
import org.bukkit.Location;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.world.WorldLoadEvent;

public class WarpsManager implements Listener {

    private final BharatCore plugin;
    private final File dataFile;
    private YamlConfiguration data;
    private final Object saveLock = new Object();

    // Cache to prevent frequent disk reads
    private final Map<String, Location> warpsCache = new ConcurrentHashMap<>();
    private boolean initialLoad = true;

    public WarpsManager(BharatCore plugin) {
        this.plugin = plugin;
        this.dataFile = new File(plugin.getDataFolder(), "data/warps.yml");
        load();
        // Register as listener to catch late-loading worlds (e.g. Multiverse worlds)
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
        // Delayed reload: worlds may not be available at plugin enable time
        SchedulerUtil.runGlobalDelayed(() -> {
            this.initialLoad = false;
            this.load();
        }, 60L); // 3 seconds after enable
    }

    /**
     * Fired when a world is loaded (e.g. by Multiverse after BharatCore enables).
     * Re-runs load() so any warp pointing to this world gets hydrated into the cache.
     */
    @EventHandler
    public void onWorldLoad(WorldLoadEvent event) {
        // Only reload if there are un-cached warps in the data file for this world
        String loadedWorld = event.getWorld().getName();
        synchronized (saveLock) {
            if (data.getConfigurationSection("warps") == null) return;
            for (String warpName : data.getConfigurationSection("warps").getKeys(false)) {
                String warpWorld = data.getString("warps." + warpName + ".world");
                if (loadedWorld.equals(warpWorld) && !warpsCache.containsKey(warpName.toLowerCase())) {
                    // This world just came online and has at least one missing warp — reload all
                    SchedulerUtil.runAsync(this::load);
                    return;
                }
            }
        }
    }

    public void load() {
        synchronized (saveLock) {
            if (!dataFile.exists()) {
                dataFile.getParentFile().mkdirs();
                try {
                    dataFile.createNewFile();
                } catch (IOException ignored) {}
            }
            
            data = new YamlConfiguration();
            try {
                // Read lines manually to strip Bukkit's volatile location tag
                // This prevents the "unknown world" exception from crashing the entire config load.
                java.util.List<String> lines = java.nio.file.Files.readAllLines(dataFile.toPath());
                StringBuilder sb = new StringBuilder();
                for (String line : lines) {
                    if (line.contains("==: org.bukkit.Location")) {
                        line = line.replace("==: org.bukkit.Location", "is-location: true");
                    }
                    sb.append(line).append("\n");
                }
                data.loadFromString(sb.toString());
            } catch (Exception e) {
                plugin.getLogger().severe("Failed to read warps.yml: " + e.getMessage());
                return;
            }
            
            warpsCache.clear();
            if (data.getConfigurationSection("warps") != null) {
                for (String warpName : data.getConfigurationSection("warps").getKeys(false)) {
                    org.bukkit.configuration.ConfigurationSection section = data.getConfigurationSection("warps." + warpName);
                    if (section != null) {
                        String worldName = section.getString("world");
                        if (worldName != null) {
                            org.bukkit.World world = org.bukkit.Bukkit.getWorld(worldName);
                            if (world != null) {
                                double x = section.getDouble("x");
                                double y = section.getDouble("y");
                                double z = section.getDouble("z");
                                float yaw = (float) section.getDouble("yaw", 0.0);
                                float pitch = (float) section.getDouble("pitch", 0.0);
                                warpsCache.put(warpName.toLowerCase(), new Location(world, x, y, z, yaw, pitch));
                            } else {
                                if (!initialLoad) {
                                    plugin.getLogger().warning("[WarpsManager] Skipped loading warp '" + warpName + "' because world '" + worldName + "' is missing or not loaded.");
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void setWarp(String name, Location loc) {
        warpsCache.put(name.toLowerCase(), loc);
        synchronized (saveLock) {
            org.bukkit.configuration.ConfigurationSection section = data.createSection("warps." + name.toLowerCase());
            section.set("world", loc.getWorld().getName());
            section.set("x", loc.getX());
            section.set("y", loc.getY());
            section.set("z", loc.getZ());
            section.set("yaw", loc.getYaw());
            section.set("pitch", loc.getPitch());
        }
        save();
    }

    public void deleteWarp(String name) {
        if (warpsCache.remove(name.toLowerCase()) != null) {
            synchronized (saveLock) {
                data.set("warps." + name.toLowerCase(), null);
            }
            save();
        }
    }

    public Location getWarp(String name) {
        return warpsCache.get(name.toLowerCase());
    }

    public Set<String> getWarpNames() {
        return warpsCache.keySet();
    }

    public Map<String, Location> getAllWarps() {
        return warpsCache;
    }

    private void save() {
        SchedulerUtil.runAsync(this::saveSync);
    }

    public void saveSync() {
        synchronized (saveLock) {
            try {
                data.save(dataFile);
            } catch (IOException e) {
                plugin.getLogger().severe("Could not save warps.yml: " + e.getMessage());
            }
        }
    }

    public void teleportWithDelay(Player player, Location loc) {
        int delay = plugin.getConfig().getInt("teleport-settings.warp-warmup", 5);
        plugin.getTeleportManager().teleportWithWarmup(player, loc, delay);
    }
}
