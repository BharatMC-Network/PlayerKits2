package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.manager.WorldManager;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.*;
import revxrsal.commands.bukkit.annotation.CommandPermission;

public class WorldCommands {

    private final BharatCore plugin;
    private final WorldManager worldManager;

    public WorldCommands(BharatCore plugin) {
        this.plugin = plugin;
        this.worldManager = plugin.getWorldManager();
    }

    // ─── Help ────────────────────────────────────────────────────────────────

    @Command({"world", "worlds"})
    @CommandPermission("bharatcore.world.admin")
    public void help(CommandSender sender) {
        CC.send(sender, "<neutral>&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        CC.send(sender, "  &4&lBharatMC <neutral>» <highlight>World Manager");
        CC.send(sender, "");
        CC.send(sender, "  <error>/world list <neutral>- <neutral>All worlds (loaded / managed / importable)");
        CC.send(sender, "  <error>/world import <warning><name> <neutral>[env] [gen] <neutral>- <neutral>Import existing world folder");
        CC.send(sender, "  <error>/world create <warning><name> <neutral>[env] [gen] <neutral>- <neutral>Generate a brand-new world");
        CC.send(sender, "  <error>/world load <warning><name> <neutral>- <neutral>Load a registered-but-unloaded world");
        CC.send(sender, "  <error>/world unload <warning><name> <neutral>- <neutral>Unload (stays registered, reloads on restart)");
        CC.send(sender, "  <error>/world remove <warning><name> <neutral>- <neutral>Unload + remove from registry (no restart reload)");
        CC.send(sender, "  <error>/world tp <warning><name> <neutral>- <neutral>Teleport to world spawn");
        CC.send(sender, "  <error>/world info <warning><name> <neutral>- <neutral>World details");
        CC.send(sender, "<neutral>&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    }

    // ─── List ─────────────────────────────────────────────────────────────────

    @Command({"world list", "worlds list"})
    @CommandPermission("bharatcore.world.admin")
    public void listWorlds(CommandSender sender) {
        CC.send(sender, "<neutral>&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        CC.send(sender, "  &4&lWorld List");
        CC.send(sender, "");

        // Loaded worlds
        CC.send(sender, "  <highlight>Loaded Worlds:");
        for (World world : Bukkit.getWorlds()) {
            boolean managed = worldManager.isManaged(world.getName());
            String tag = managed ? "<success>[managed]" : "<neutral>[unmanaged]";
            long players = world.getPlayers().stream()
                    .filter(p -> !plugin.getStaffManager().isVanished(p.getUniqueId()))
                    .count();
            CC.send(sender, "    <neutral>• <highlight>" + world.getName()
                    + " <neutral>(<neutral>" + world.getEnvironment().name() + "<neutral>) "
                    + tag + " <neutral>| <neutral>" + players + " player(s)");
        }

        // Registered but currently unloaded
        java.util.List<String> unloaded = worldManager.getUnloadedManagedWorlds();
        if (!unloaded.isEmpty()) {
            CC.send(sender, "");
            CC.send(sender, "  <warning>Registered but Unloaded:");
            for (String name : unloaded) {
                CC.send(sender, "    <neutral>• <neutral>" + name + " <error>[offline]");
            }
        }

        // Importable — on disk, not registered
        java.util.List<String> importable = worldManager.getImportableWorlds();
        if (!importable.isEmpty()) {
            CC.send(sender, "");
            CC.send(sender, "  <primary>Importable (on disk, not managed):");
            for (String name : importable) {
                CC.send(sender, "    <neutral>• <primary>" + name + " <neutral>- <neutral>/world import " + name);
            }
        }

        CC.send(sender, "<neutral>&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    }

    // ─── Import ───────────────────────────────────────────────────────────────

    @Command({"world import", "worlds import"})
    @CommandPermission("bharatcore.world.admin")
    @Description("Import an existing world folder from disk into BharatCore")
    public void importWorld(CommandSender sender, String name,
                            @Optional World.Environment environment,
                            @Optional String generator) {
        CC.send(sender, "<warning>Importing world <highlight>" + name + "<warning>...");

        WorldManager.ImportResult result = worldManager.importWorld(name, environment, generator);
        switch (result) {
            case SUCCESS ->
                CC.send(sender, "<success>World <highlight>" + name + " <success>imported and loaded! It will auto-load on restart.");
            case ALREADY_LOADED_NOW_REGISTERED ->
                CC.send(sender, "<success>World <highlight>" + name + " <success>was already loaded — now registered in worlds.yml.");
            case ALREADY_MANAGED ->
                CC.send(sender, "<warning>World <highlight>" + name + " <warning>is already managed by BharatCore.");
            case FOLDER_NOT_FOUND ->
                CC.send(sender, "<error>No world folder named <highlight>'" + name + "' <error>found on the server.");
            case LOAD_FAILED ->
                CC.send(sender, "<error>World folder found but Bukkit failed to load it. Check console for errors.");
        }
    }

    // ─── Create ───────────────────────────────────────────────────────────────

    @Command({"world create", "worlds create"})
    @CommandPermission("bharatcore.world.admin")
    @Description("Generate a brand-new world")
    public void createWorld(CommandSender sender, String name,
                            @Optional World.Environment environment,
                            @Optional String generator) {
        if (worldManager.isManaged(name) || worldManager.isLoaded(name)) {
            CC.send(sender, "<error>World <highlight>" + name + " <error>already exists. Use <highlight>/world import<error> if it's on disk.");
            return;
        }
        CC.send(sender, "<warning>Generating world <highlight>" + name + "<warning>... This may freeze the server briefly.");
        boolean success = worldManager.createWorld(name, environment, generator);
        if (success) {
            CC.send(sender, "<success>World <highlight>" + name + " <success>created and registered!");
        } else {
            CC.send(sender, "<error>Failed to create world <highlight>" + name + "<error>. Check console for errors.");
        }
    }

    // ─── Load ─────────────────────────────────────────────────────────────────

    @Command({"world load", "worlds load"})
    @CommandPermission("bharatcore.world.admin")
    @Description("Load a registered-but-currently-unloaded world")
    public void loadWorld(CommandSender sender, @Suggest("@worlds") String name) {
        CC.send(sender, "<warning>Loading world <highlight>" + name + "<warning>...");
        WorldManager.LoadResult result = worldManager.loadWorld(name);
        switch (result) {
            case SUCCESS ->
                CC.send(sender, "<success>World <highlight>" + name + " <success>is now loaded!");
            case ALREADY_LOADED ->
                CC.send(sender, "<warning>World <highlight>" + name + " <warning>is already loaded.");
            case NOT_REGISTERED ->
                CC.send(sender, "<error>World <highlight>'" + name + "' <error>is not registered. Use <highlight>/world import <error>to add it first.");
            case FAILED ->
                CC.send(sender, "<error>Failed to load world <highlight>" + name + "<error>. Check console for errors.");
        }
    }

    // ─── Unload ───────────────────────────────────────────────────────────────

    @Command({"world unload", "worlds unload"})
    @CommandPermission("bharatcore.world.admin")
    @Description("Unload a world at runtime — stays registered, reloads on next restart")
    public void unloadWorld(CommandSender sender, @Suggest("@worlds") String name) {
        if (Bukkit.getWorlds().get(0).getName().equalsIgnoreCase(name)) {
            CC.send(sender, "<error>Cannot unload the default server world!");
            return;
        }
        WorldManager.UnloadResult result = worldManager.unloadWorld(name);
        switch (result) {
            case SUCCESS ->
                CC.send(sender, "<success>World <highlight>" + name + " <success>unloaded. <neutral>It will reload automatically on next restart.");
            case NOT_LOADED ->
                CC.send(sender, "<warning>World <highlight>" + name + " <warning>is not currently loaded.");
            case DEFAULT_WORLD ->
                CC.send(sender, "<error>Cannot unload the default server world!");
            case FAILED ->
                CC.send(sender, "<error>Failed to unload <highlight>" + name + "<error>. Players may still be inside.");
        }
    }

    // ─── Remove ───────────────────────────────────────────────────────────────

    @Command({"world remove", "worlds remove"})
    @CommandPermission("bharatcore.world.admin")
    @Description("Unload world and remove from registry — will NOT reload on restart")
    public void removeWorld(CommandSender sender, @Suggest("@worlds") String name) {
        if (Bukkit.getWorlds().get(0).getName().equalsIgnoreCase(name)) {
            CC.send(sender, "<error>Cannot remove the default server world!");
            return;
        }
        boolean success = worldManager.removeWorld(name);
        if (success) {
            CC.send(sender, "<success>World <highlight>" + name + " <success>removed from registry and unloaded.");
            CC.send(sender, "<neutral>&oNote: World files are still on disk. Delete the folder manually if needed.");
        } else {
            CC.send(sender, "<error>World <highlight>'" + name + "' <error>is not managed by BharatCore.");
        }
    }

    // ─── TP ───────────────────────────────────────────────────────────────────

    @Command({"world tp", "worlds tp"})
    @CommandPermission("bharatcore.world.admin")
    public void teleportToWorld(Player player, @Suggest("@worlds") String worldName) {
        World world = Bukkit.getWorld(worldName);
        if (world == null) {
            CC.send(player, "<error>World <highlight>'" + worldName + "' <error>is not loaded!");
            return;
        }
        player.teleport(world.getSpawnLocation());
        CC.send(player, "<success>Teleported to <highlight>" + world.getName() + "<success>.");
    }

    // ─── Info ─────────────────────────────────────────────────────────────────

    @Command({"world info", "worlds info"})
    @CommandPermission("bharatcore.world.admin")
    public void worldInfo(CommandSender sender, @Suggest("@worlds") String worldName) {
        World world = Bukkit.getWorld(worldName);
        boolean managed = worldManager.isManaged(worldName);

        CC.send(sender, "<neutral>&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        CC.send(sender, "  &4&lWorld Info <neutral>» <highlight>" + worldName);
        CC.send(sender, "");

        if (world == null) {
            CC.send(sender, "  <error>Status: <highlight>Unloaded");
            CC.send(sender, "  <error>Registered: <highlight>" + (managed ? "<success>Yes" : "<error>No"));
        } else {
            CC.send(sender, "  <neutral>Status: <success>Loaded");
            CC.send(sender, "  <neutral>Registered: <highlight>" + (managed ? "<success>Yes (worlds.yml)" : "<warning>No (unmanaged)"));
            CC.send(sender, "  <neutral>Environment: <highlight>" + world.getEnvironment().name());
            CC.send(sender, "  <neutral>Seed: <highlight>" + world.getSeed());
            CC.send(sender, "  <neutral>Time: <highlight>" + world.getTime());
            CC.send(sender, "  <neutral>Players: <highlight>" + world.getPlayers().stream()
                    .filter(p -> !plugin.getStaffManager().isVanished(p.getUniqueId()))
                    .count());
            CC.send(sender, "  <neutral>Difficulty: <highlight>" + world.getDifficulty().name());
            CC.send(sender, "  <neutral>PvP: <highlight>" + world.getPVP());
            CC.send(sender, "  <neutral>Spawn: <highlight>"
                    + (int) world.getSpawnLocation().getX() + ", "
                    + (int) world.getSpawnLocation().getY() + ", "
                    + (int) world.getSpawnLocation().getZ());
        }
        CC.send(sender, "<neutral>&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    }

    // ─── Delete (legacy alias) ────────────────────────────────────────────────

    @Command({"world delete", "worlds delete"})
    @CommandPermission("bharatcore.world.admin")
    @Description("Alias for /world remove")
    public void deleteWorld(CommandSender sender, @Suggest("@worlds") String name) {
        removeWorld(sender, name);
    }
}
