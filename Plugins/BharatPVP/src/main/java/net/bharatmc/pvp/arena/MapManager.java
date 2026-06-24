package net.bharatmc.pvp.arena;

import com.grinderwolf.swm.api.SlimePlugin;
import com.grinderwolf.swm.api.loaders.SlimeLoader;
import com.grinderwolf.swm.api.world.SlimeWorld;
import com.grinderwolf.swm.api.world.properties.SlimeProperties;
import com.grinderwolf.swm.api.world.properties.SlimePropertyMap;
import net.bharatmc.pvp.BharatPVP;
import org.bukkit.Bukkit;
import org.bukkit.World;

public class MapManager {

    private final BharatPVP plugin;
    private SlimePlugin slimePlugin;
    private SlimeLoader fileLoader;
    private final java.util.Map<String, ArenaTemplate> templateRegistry = new java.util.HashMap<>();

    public static class ArenaTemplate {
        public String name;
        public java.util.List<String> allowedModes = new java.util.ArrayList<>();
        
        // Match Metrics
        public org.bukkit.Location spawn1;
        public org.bukkit.Location spawn2;
        public org.bukkit.Location corner1;
        public org.bukkit.Location corner2;
        public org.bukkit.Location center;
        public String arenaType = "NORMAL";
        public double safezoneRadius = 0;
        public double safezoneHeight = 0;
        public double safezoneDepth = 0;
        
        public java.util.Map<Integer, CameraPath> cinematicPaths = new java.util.HashMap<>();

        public static class CameraPath {
            public org.bukkit.Location start;
            public org.bukkit.Location end;
        }

        public ArenaTemplate(String name) {
            this.name = name;
        }

        public boolean isInSafeZone(org.bukkit.Location loc) {
            if (center == null || safezoneRadius <= 0) return false;
            if (!loc.getWorld().getName().equals(center.getWorld().getName())) return false;

            double dx = Math.abs(loc.getX() - center.getX());
            double dz = Math.abs(loc.getZ() - center.getZ());
            double dy = loc.getY() - center.getY();

            // Radius check (Cylindrical or Box? User said radius, height and depth)
            // We'll use a box logic: radius matches X and Z, height is upwards, depth is downwards
            if (dx <= safezoneRadius && dz <= safezoneRadius) {
                if (dy >= -safezoneDepth && dy <= safezoneHeight) {
                    return true;
                }
            }
            return false;
        }
    }

    public MapManager(BharatPVP plugin) {
        this.plugin = plugin;
        cleanupOrphanedMaps();
        setupSlimeWorld();
        loadTemplatesFromDatabase();
    }

    private void cleanupOrphanedMaps() {
        if (!"ARENA".equalsIgnoreCase(plugin.getServerType())) return;
        
        java.io.File serverRootDir = Bukkit.getWorldContainer();
        java.io.File[] files = serverRootDir.listFiles();
        if (files == null) return;

        for (java.io.File file : files) {
            if (file.isDirectory() && file.getName().startsWith("match-")) {
                plugin.getLogger().info("Deleting orphaned arena world: " + file.getName());
                deleteDirectory(file);
            }
        }
    }

    private void deleteDirectory(java.io.File file) {
        java.io.File[] contents = file.listFiles();
        if (contents != null) {
            for (java.io.File f : contents) {
                deleteDirectory(f);
            }
        }
        file.delete();
    }

    public void loadTemplatesFromDatabase() {
        plugin.getDatabaseManager().loadAllArenas().forEach(meta -> {
            ArenaTemplate template = new ArenaTemplate(meta.getName());
            template.allowedModes = meta.getModes();
            template.spawn1 = meta.getSpawn1();
            template.spawn2 = meta.getSpawn2();
            template.corner1 = meta.getCorner1();
            template.corner2 = meta.getCorner2();
            template.center = meta.getCenter();
            template.arenaType = meta.getArenaType();
            template.safezoneRadius = meta.getSafezoneRadius();
            template.safezoneHeight = meta.getSafezoneHeight();
            template.safezoneDepth = meta.getSafezoneDepth();

            // Load cinematic paths
            String rawPaths = meta.getCinematicPaths();
            if (rawPaths != null && !rawPaths.equals("{}")) {
                try {
                    com.google.gson.JsonObject json = com.google.gson.JsonParser.parseString(rawPaths).getAsJsonObject();
                    for (String shotIndex : json.keySet()) {
                        int shotIdx = Integer.parseInt(shotIndex);
                        com.google.gson.JsonObject obj = json.getAsJsonObject(shotIndex);
                        ArenaTemplate.CameraPath cp = new ArenaTemplate.CameraPath();
                        if (obj.has("start")) cp.start = deserializeCinematicLoc(obj.get("start").getAsString());
                        if (obj.has("end")) cp.end = deserializeCinematicLoc(obj.get("end").getAsString());
                        template.cinematicPaths.put(shotIdx, cp);
                    }
                } catch (Exception e) {
                    plugin.getLogger().warning("Failed to parse cinematic paths for arena: " + meta.getName());
                }
            }

            templateRegistry.put(template.name.toLowerCase(), template);
        });
        plugin.getLogger().info("Loaded " + templateRegistry.size() + " Arena Templates from PostgreSQL!");
    }

    private org.bukkit.Location deserializeCinematicLoc(String s) {
        if (s == null || s.isEmpty()) return null;
        String[] parts = s.split(",");
        return new org.bukkit.Location(null, // World is set dynamically during match
            Double.parseDouble(parts[0]), Double.parseDouble(parts[1]), Double.parseDouble(parts[2]), 
            Float.parseFloat(parts[3]), Float.parseFloat(parts[4]));
    }

    public String getRandomArena(String forMode) {
        java.util.List<String> valid = new java.util.ArrayList<>();
        for (ArenaTemplate template : templateRegistry.values()) {
            if (template.arenaType.equals("FFA")) continue; // Skip FFA arenas for Duels
            
            if (template.allowedModes.contains(forMode.toLowerCase())) {
                valid.add(template.name);
            }
        }
        
        if (valid.isEmpty()) return "default_arena"; // Universal fallback
        return valid.get(new java.util.Random().nextInt(valid.size()));
    }

    private void setupSlimeWorld() {
        if ("ARENA".equalsIgnoreCase(plugin.getServerType())) {
            this.slimePlugin = (SlimePlugin) Bukkit.getPluginManager().getPlugin("SlimeWorldManager");
            if (this.slimePlugin != null) {
                // We use the SQL LOADER for Zero-Sync Scaling
                // This means maps are stored in the DB, not in folders!
                this.fileLoader = slimePlugin.getLoader("postgres"); // BharatMC uses PostgreSQL
                plugin.getLogger().info("Successfully hooked into Cloud Slime Storage!");
            } else {
                plugin.getLogger().warning("SlimeWorldManager not found! Cloud maps disabled.");
            }
        }
    }

    public ArenaTemplate getTemplate(String name) {
        return templateRegistry.get(name.toLowerCase());
    }

    public java.util.Map<String, ArenaTemplate> getTemplates() {
        return templateRegistry;
    }

    public boolean isWorldLoaded(String name) {
        return Bukkit.getWorld(name) != null;
    }

    public void loadWorld(String name) {
        if (slimePlugin == null) return;
        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            try {
                SlimePropertyMap props = new SlimePropertyMap();
                SlimeWorld world = slimePlugin.loadWorld(fileLoader, name, true, props);
                plugin.getServer().getRegionScheduler().run(plugin, Bukkit.getWorlds().get(0).getSpawnLocation(), t -> {
                    slimePlugin.generateWorld(world);
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    private final java.util.Map<String, SlimeWorld> cachedSlimeWorlds = new java.util.concurrent.ConcurrentHashMap<>();

    /**
     * Async load and generate of the entire world from a void template.
     */
    public void generateArena(String internalName, String templateMapName, ArenaManager.WorldCallback callback) {
        if (slimePlugin == null) {
            callback.onWorldReady(Bukkit.getWorld("world")); // Fallback
            return;
        }

        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            try {
                SlimeWorld template = cachedSlimeWorlds.get(templateMapName);
                if (template == null) {
                    // Properties (no animals, no rain, daytime)
                    SlimePropertyMap props = new SlimePropertyMap();
                    props.setString(SlimeProperties.DIFFICULTY, "normal");
                    props.setBoolean(SlimeProperties.ALLOW_ANIMALS, false);
                    props.setBoolean(SlimeProperties.ALLOW_MONSTERS, false);
                    
                    // Load the map template from Memory/Disk
                    template = slimePlugin.loadWorld(fileLoader, templateMapName, true, props);
                    cachedSlimeWorlds.put(templateMapName, template);
                    plugin.getLogger().info("Cached arena template in RAM: " + templateMapName);
                }
                
                // Clone it physically with the Match ID
                SlimeWorld cloned = template.clone(internalName);

                // Ask the Main Thread to generate it (SWM requires main thread for block ticking initialization)
                plugin.getServer().getRegionScheduler().run(plugin, Bukkit.getServer().getWorlds().get(0).getSpawnLocation(), t -> {
                    slimePlugin.generateWorld(cloned);
                    
                    World finalWorld = Bukkit.getWorld(internalName);
                    callback.onWorldReady(finalWorld);
                });

            } catch (Exception e) {
                plugin.getLogger().severe("Failed to generate Arena map: " + e.getMessage());
            }
        });
    }

    public void unloadArena(String worldName) {
        World world = Bukkit.getWorld(worldName);
        if (world != null) {
            Bukkit.unloadWorld(world, false);
            java.io.File worldFolder = new java.io.File(Bukkit.getWorldContainer(), worldName);
            if (worldFolder.exists()) {
                deleteDirectory(worldFolder);
            }
            plugin.getLogger().info("Arena world '" + worldName + "' has been cleared from memory and disk.");
        }
    }

    public void saveCorner(String arenaName, int num, org.bukkit.Location loc) {
        ArenaTemplate template = getTemplate(arenaName);
        if (template != null) {
            if (num == 1) template.corner1 = loc;
            else template.corner2 = loc;
        }
        plugin.getDatabaseManager().updateArenaCorner(arenaName, num, serializeLoc(loc));
    }

    public void saveSpawn(String arenaName, int num, org.bukkit.Location loc) {
        ArenaTemplate template = getTemplate(arenaName);
        if (template != null) {
            if (num == 1) template.spawn1 = loc;
            else template.spawn2 = loc;
        }
        plugin.getDatabaseManager().updateArenaSpawn(arenaName, num, serializeLoc(loc));
    }

    private String serializeLoc(org.bukkit.Location loc) {
        if (loc == null) return null;
        return loc.getX() + ":" + loc.getY() + ":" + loc.getZ() + ":" + loc.getYaw() + ":" + loc.getPitch();
    }
}
