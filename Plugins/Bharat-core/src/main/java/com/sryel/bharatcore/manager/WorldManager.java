package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.SchedulerUtil;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.WorldCreator;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages BharatCore-registered worlds.
 *
 * worlds.yml tracks every world BharatCore should auto-load on startup.
 * Only worlds explicitly registered (via create/import) appear here.
 * Unload keeps the world in yml (will reload on restart).
 * Remove deletes from yml (will NOT reload on restart).
 */
public class WorldManager {

    private final BharatCore plugin;
    private final File dataFile;
    private YamlConfiguration data;
    private final Object saveLock = new Object();

    public WorldManager(BharatCore plugin) {
        this.plugin = plugin;
        this.dataFile = new File(plugin.getDataFolder(), "data/worlds.yml");
        load();
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Load / Save
    // ─────────────────────────────────────────────────────────────────────────

    public void load() {
        synchronized (saveLock) {
            if (!dataFile.exists()) {
                dataFile.getParentFile().mkdirs();
                try {
                    dataFile.createNewFile();
                } catch (IOException ignored) {}
            }
            data = YamlConfiguration.loadConfiguration(dataFile);

            if (data.getConfigurationSection("worlds") != null) {
                for (String worldName : data.getConfigurationSection("worlds").getKeys(false)) {
                    if (Bukkit.getWorld(worldName) == null) {
                        loadWorldFromConfig(worldName);
                    }
                }
            }
        }
    }

    private void loadWorldFromConfig(String worldName) {
        String path = "worlds." + worldName;
        String environmentStr = data.getString(path + ".environment", "NORMAL");
        String generator = data.getString(path + ".generator", null);

        World.Environment environment;
        try {
            environment = World.Environment.valueOf(environmentStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            environment = World.Environment.NORMAL;
        }

        WorldCreator creator = new WorldCreator(worldName);
        creator.environment(environment);
        if (generator != null && !generator.isEmpty()) {
            creator.generator(generator);
        }

        plugin.getLogger().info("[WorldManager] Loading world: " + worldName
                + " (Env: " + environment + (generator != null && !generator.isEmpty() ? ", Gen: " + generator : "") + ")");
        Bukkit.createWorld(creator);
    }

    private void save() {
        SchedulerUtil.runAsync(this::saveSync);
    }

    public void saveSync() {
        synchronized (saveLock) {
            try {
                data.save(dataFile);
            } catch (IOException e) {
                plugin.getLogger().severe("[WorldManager] Could not save worlds.yml: " + e.getMessage());
            }
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Create — brand new world (fresh generation)
    // ─────────────────────────────────────────────────────────────────────────

    public boolean createWorld(String name, World.Environment environment, String generator) {
        WorldCreator creator = new WorldCreator(name);
        if (environment != null) creator.environment(environment);
        if (generator != null && !generator.isEmpty()) creator.generator(generator);

        World world = Bukkit.createWorld(creator);
        if (world != null) {
            registerInYml(name, environment != null ? environment : World.Environment.NORMAL, generator);
            save();
            return true;
        }
        return false;
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Import — existing folder on disk, not yet managed by BharatCore
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Loads an already-existing world folder from the server directory and
     * registers it in worlds.yml so it auto-loads on future restarts.
     *
     * @return ImportResult describing outcome
     */
    public ImportResult importWorld(String name, World.Environment environment, String generator) {
        // Check if world folder exists on disk
        File serverRoot = Bukkit.getWorldContainer();
        File worldFolder = new File(serverRoot, name);
        if (!worldFolder.exists() || !worldFolder.isDirectory()) {
            return ImportResult.FOLDER_NOT_FOUND;
        }

        // Already loaded?
        if (Bukkit.getWorld(name) != null) {
            // Just register if not already managed
            if (!getManagedWorlds().contains(name)) {
                registerInYml(name, environment != null ? environment : World.Environment.NORMAL, generator);
                save();
                return ImportResult.ALREADY_LOADED_NOW_REGISTERED;
            }
            return ImportResult.ALREADY_MANAGED;
        }

        // Load it
        WorldCreator creator = new WorldCreator(name);
        if (environment != null) creator.environment(environment);
        if (generator != null && !generator.isEmpty()) creator.generator(generator);

        World world = Bukkit.createWorld(creator);
        if (world == null) {
            return ImportResult.LOAD_FAILED;
        }

        registerInYml(name, environment != null ? environment : World.Environment.NORMAL, generator);
        save();
        return ImportResult.SUCCESS;
    }

    public enum ImportResult {
        SUCCESS,
        FOLDER_NOT_FOUND,
        ALREADY_MANAGED,
        ALREADY_LOADED_NOW_REGISTERED,
        LOAD_FAILED
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Load — registered-but-unloaded world
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Loads a world that is registered in worlds.yml but currently unloaded.
     * Does NOT add it to worlds.yml (it must already be registered via import/create).
     */
    public LoadResult loadWorld(String name) {
        if (!getManagedWorlds().contains(name)) {
            return LoadResult.NOT_REGISTERED;
        }
        if (Bukkit.getWorld(name) != null) {
            return LoadResult.ALREADY_LOADED;
        }
        loadWorldFromConfig(name);
        return Bukkit.getWorld(name) != null ? LoadResult.SUCCESS : LoadResult.FAILED;
    }

    public enum LoadResult {
        SUCCESS,
        NOT_REGISTERED,
        ALREADY_LOADED,
        FAILED
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Unload — runtime only, stays in worlds.yml (auto-reloads on restart)
    // ─────────────────────────────────────────────────────────────────────────

    public UnloadResult unloadWorld(String name) {
        if (Bukkit.getWorlds().get(0).getName().equalsIgnoreCase(name)) {
            return UnloadResult.DEFAULT_WORLD;
        }
        World world = Bukkit.getWorld(name);
        if (world == null) {
            return UnloadResult.NOT_LOADED;
        }
        // Kick players to default world
        World defaultWorld = Bukkit.getWorlds().get(0);
        world.getPlayers().forEach(p -> p.teleport(defaultWorld.getSpawnLocation()));
        boolean success = Bukkit.unloadWorld(world, true);
        return success ? UnloadResult.SUCCESS : UnloadResult.FAILED;
        // NOTE: worlds.yml entry stays — world will auto-reload on next restart
    }

    public enum UnloadResult {
        SUCCESS,
        NOT_LOADED,
        DEFAULT_WORLD,
        FAILED
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Remove — unload + remove from worlds.yml (won't reload on restart)
    // ─────────────────────────────────────────────────────────────────────────

    public boolean removeWorld(String name) {
        // Unload if running (ignore result — might already be unloaded)
        World world = Bukkit.getWorld(name);
        if (world != null) {
            World defaultWorld = Bukkit.getWorlds().get(0);
            world.getPlayers().forEach(p -> p.teleport(defaultWorld.getSpawnLocation()));
            Bukkit.unloadWorld(world, true);
        }

        synchronized (saveLock) {
            if (data.contains("worlds." + name)) {
                data.set("worlds." + name, null);
                save();
                return true;
            }
        }
        return false;
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Delete (legacy alias — same as removeWorld, kept for backward compat)
    // ─────────────────────────────────────────────────────────────────────────

    public boolean deleteWorld(String name) {
        return removeWorld(name);
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Query helpers
    // ─────────────────────────────────────────────────────────────────────────

    /** Worlds registered in worlds.yml (managed by BharatCore). */
    public List<String> getManagedWorlds() {
        synchronized (saveLock) {
            if (data.getConfigurationSection("worlds") != null) {
                return new ArrayList<>(data.getConfigurationSection("worlds").getKeys(false));
            }
        }
        return new ArrayList<>();
    }

    /** All currently loaded worlds (Bukkit). */
    public List<String> getAllLoadedWorlds() {
        List<String> worlds = new ArrayList<>();
        for (World world : Bukkit.getWorlds()) {
            worlds.add(world.getName());
        }
        return worlds;
    }

    /**
     * Worlds that exist on disk but are NOT registered in worlds.yml.
     * Scans the server's world container directory for valid world folders
     * (presence of level.dat distinguishes real world folders).
     */
    public List<String> getImportableWorlds() {
        List<String> managed = getManagedWorlds();
        List<String> importable = new ArrayList<>();
        File serverRoot = Bukkit.getWorldContainer();
        File[] entries = serverRoot.listFiles();
        if (entries == null) return importable;
        for (File entry : entries) {
            if (!entry.isDirectory()) continue;
            // A valid world folder contains level.dat
            if (!new File(entry, "level.dat").exists()) continue;
            String folderName = entry.getName();
            if (!managed.contains(folderName)) {
                importable.add(folderName);
            }
        }
        return importable;
    }

    /** Worlds in worlds.yml that are currently unloaded (can be /world load'd). */
    public List<String> getUnloadedManagedWorlds() {
        List<String> result = new ArrayList<>();
        for (String name : getManagedWorlds()) {
            if (Bukkit.getWorld(name) == null) {
                result.add(name);
            }
        }
        return result;
    }

    public boolean isLoaded(String name) {
        return Bukkit.getWorld(name) != null;
    }

    public boolean isManaged(String name) {
        return getManagedWorlds().contains(name);
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Internal
    // ─────────────────────────────────────────────────────────────────────────

    private void registerInYml(String name, World.Environment environment, String generator) {
        synchronized (saveLock) {
            String path = "worlds." + name;
            data.set(path + ".environment", environment.name());
            if (generator != null && !generator.isEmpty()) {
                data.set(path + ".generator", generator);
            }
        }
    }
}
