package net.bharatmc.ayush.bharatrtp.managers;

import net.bharatmc.ayush.bharatrtp.BharatRTP;
import org.bukkit.Location;
import org.bukkit.configuration.ConfigurationSection;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ZoneManager {
    private final BharatRTP plugin;
    private final Map<String, Zone> zones = new HashMap<>();

    public ZoneManager(BharatRTP plugin) {
        this.plugin = plugin;
        loadZones();
    }

    public void loadZones() {
        plugin.getVisualManager().clearAll();
        zones.clear();
        ConfigurationSection section = plugin.getConfigManager().getZones().getConfigurationSection("zones");
        if (section != null) {
            for (String key : section.getKeys(false)) {
                String world = section.getString(key + ".world");
                String targetWorld = section.getString(key + ".target-world", world);
                boolean hasPhysical = section.contains(key + ".min-x") || section.contains(key + ".max-x");
                int minX = section.getInt(key + ".min-x", 999999);
                int maxX = section.getInt(key + ".max-x", -999999);
                int minZ = section.getInt(key + ".min-z", 999999);
                int maxZ = section.getInt(key + ".max-z", -999999);
                
                int minRadius = section.getInt(key + ".min-radius", 0);
                int maxRadius = section.getInt(key + ".max-radius", 5000);
                int centerX = section.getInt(key + ".center-x", 0);
                int centerZ = section.getInt(key + ".center-z", 0);
                
                int queueTime = section.getInt(key + ".queue-time", 20);
                
                Set<String> dangerousBlocks = new HashSet<>(section.getStringList(key + ".dangerous-blocks"));
                Set<String> avoidBiomes = new HashSet<>(section.getStringList(key + ".avoid-biomes"));
                List<String> blacklistAreas = section.getStringList(key + ".blacklist-areas");
                Set<String> triggerBlocks = new HashSet<>(section.getStringList(key + ".trigger-blocks"));

                boolean rtpEnabled = section.getBoolean(key + ".rtp-enabled", section.getBoolean(key + ".enabled", true));
                boolean queueEnabled = section.getBoolean(key + ".queue-enabled", section.getBoolean(key + ".enabled", true));
                
                if (hasPhysical && (Math.abs(maxX - minX) > 100 || Math.abs(maxZ - minZ) > 100)) {
                    plugin.getLogger().warning("Zone '" + key + "' physical portal is too large (max 100x100)! The physical portal/particles will be disabled, but the command queue will still work.");
                }
                
                Zone zone = new Zone(key.toLowerCase(), world, targetWorld, minX, maxX, minZ, maxZ, minRadius, maxRadius, centerX, centerZ, queueTime, dangerousBlocks, avoidBiomes, blacklistAreas, triggerBlocks, rtpEnabled, queueEnabled);
                
                if (section.contains(key + ".hologram")) {
                    double hX = section.getDouble(key + ".hologram.x");
                    double hY = section.getDouble(key + ".hologram.y");
                    double hZ = section.getDouble(key + ".hologram.z");
                    zone.setHologramLocation(new Location(org.bukkit.Bukkit.getWorld(world), hX, hY, hZ));
                }

                zones.put(key.toLowerCase(), zone);
                
                // Start visuals for this zone
                plugin.getVisualManager().spawnVisuals(zone);
            }
        }

        // Ensure default fallback zones are registered in-memory if not defined in zones.yml
        ensureDefaultZone("overworld", "world", 500, 5000, 20, 
            new HashSet<>(java.util.Arrays.asList("LAVA", "WATER", "MAGMA_BLOCK", "VOID_AIR", "AIR", "CAVE_AIR", "CACTUS", "CAMPFIRE", "FIRE")),
            new HashSet<>(java.util.Arrays.asList("OCEAN", "DEEP_OCEAN")),
            java.util.Arrays.asList("-2600:-2500:4500:4700"));

        ensureDefaultZone("nether", "world_nether", 100, 2000, 20, 
            new HashSet<>(java.util.Arrays.asList("LAVA", "FIRE", "MAGMA_BLOCK", "AIR", "CAVE_AIR", "VOID_AIR")),
            new HashSet<>(),
            new java.util.ArrayList<>());

        ensureDefaultZone("end", "world_the_end", 1000, 3000, 20, 
            new HashSet<>(java.util.Arrays.asList("LAVA", "WATER", "VOID_AIR", "AIR", "CAVE_AIR")),
            new HashSet<>(),
            new java.util.ArrayList<>());
    }

    private void ensureDefaultZone(String id, String defaultWorld, int minRadius, int maxRadius, int queueTime, Set<String> dangerousBlocks, Set<String> avoidBiomes, List<String> blacklistAreas) {
        if (!zones.containsKey(id)) {
            Zone fallback = new Zone(
                id, 
                defaultWorld, 
                defaultWorld, 
                999999,      // minX
                -999999,     // maxX
                999999,      // minZ
                -999999,     // maxZ
                minRadius, 
                maxRadius, 
                0,           // centerX
                0,           // centerZ
                queueTime, 
                dangerousBlocks, 
                avoidBiomes, 
                blacklistAreas,
                new HashSet<>(), // triggerBlocks
                true,        // rtpEnabled
                true         // queueEnabled
            );
            zones.put(id, fallback);
        }
    }

    public void createZone(String name, String world, String targetWorld, int minX, int maxX, int minZ, int maxZ, int queueTime, int minRadius, int maxRadius) {
        String path = "zones." + name.toLowerCase();
        plugin.getConfigManager().getZones().set(path + ".world", world);
        plugin.getConfigManager().getZones().set(path + ".target-world", targetWorld);
        plugin.getConfigManager().getZones().set(path + ".min-x", minX);
        plugin.getConfigManager().getZones().set(path + ".max-x", maxX);
        plugin.getConfigManager().getZones().set(path + ".min-z", minZ);
        plugin.getConfigManager().getZones().set(path + ".max-z", maxZ);
        plugin.getConfigManager().getZones().set(path + ".min-radius", minRadius);
        plugin.getConfigManager().getZones().set(path + ".max-radius", maxRadius);
        plugin.getConfigManager().getZones().set(path + ".center-x", 0);
        plugin.getConfigManager().getZones().set(path + ".center-z", 0);
        plugin.getConfigManager().getZones().set(path + ".queue-time", Math.max(5, queueTime));
        
        plugin.getConfigManager().getZones().set(path + ".dangerous-blocks", Arrays.asList("LAVA", "WATER", "MAGMA_BLOCK", "VOID_AIR", "AIR", "CAVE_AIR"));
        plugin.getConfigManager().getZones().set(path + ".avoid-biomes", Arrays.asList("OCEAN"));
        plugin.getConfigManager().getZones().set(path + ".trigger-blocks", Arrays.asList());

        try {
            plugin.getConfigManager().getZones().save(new File(plugin.getDataFolder(), "zones.yml"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        loadZones(); // Reload into memory
    }

    public void deleteZone(String name) {
        String path = "zones." + name.toLowerCase();
        plugin.getConfigManager().getZones().set(path, null);
        
        try {
            plugin.getConfigManager().getZones().save(new File(plugin.getDataFolder(), "zones.yml"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        loadZones(); // Reload into memory to clear visuals
    }

    public void setRtpEnabled(String name, boolean enabled) {
        String path = "zones." + name.toLowerCase();
        plugin.getConfigManager().getZones().set(path + ".rtp-enabled", enabled);
        try {
            plugin.getConfigManager().getZones().save(new File(plugin.getDataFolder(), "zones.yml"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        Zone zone = getZone(name);
        if (zone != null) zone.setRtpEnabled(enabled);
    }

    public void setQueueEnabled(String name, boolean enabled) {
        String path = "zones." + name.toLowerCase();
        plugin.getConfigManager().getZones().set(path + ".queue-enabled", enabled);
        try {
            plugin.getConfigManager().getZones().save(new File(plugin.getDataFolder(), "zones.yml"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        Zone zone = getZone(name);
        if (zone != null) zone.setQueueEnabled(enabled);
    }

    public void addTriggerBlock(String zoneId, String blockName) {
        String path = "zones." + zoneId.toLowerCase() + ".trigger-blocks";
        List<String> list = plugin.getConfigManager().getZones().getStringList(path);
        if (!list.contains(blockName)) {
            list.add(blockName);
            plugin.getConfigManager().getZones().set(path, list);
            try {
                plugin.getConfigManager().getZones().save(new File(plugin.getDataFolder(), "zones.yml"));
            } catch (IOException e) {
                e.printStackTrace();
            }
            loadZones(); // Reload zones into memory
        }
    }

    public void removeTriggerBlock(String zoneId, String blockName) {
        String path = "zones." + zoneId.toLowerCase() + ".trigger-blocks";
        List<String> list = plugin.getConfigManager().getZones().getStringList(path);
        if (list.remove(blockName)) {
            plugin.getConfigManager().getZones().set(path, list);
            try {
                plugin.getConfigManager().getZones().save(new File(plugin.getDataFolder(), "zones.yml"));
            } catch (IOException e) {
                e.printStackTrace();
            }
            loadZones(); // Reload zones into memory
        }
    }

    public void clearTriggerBlocks(String zoneId) {
        String path = "zones." + zoneId.toLowerCase() + ".trigger-blocks";
        plugin.getConfigManager().getZones().set(path, new java.util.ArrayList<>());
        try {
            plugin.getConfigManager().getZones().save(new File(plugin.getDataFolder(), "zones.yml"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        loadZones(); // Reload zones into memory
    }

    public Zone getZone(String id) {
        return zones.get(id.toLowerCase());
    }

    public Map<String, Zone> getZones() {
        return zones;
    }
}
