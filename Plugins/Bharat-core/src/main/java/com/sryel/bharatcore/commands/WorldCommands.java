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
        CC.send(sender, "&8&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        CC.send(sender, "  &4&lBharatMC &8» &fWorld Manager");
        CC.send(sender, "");
        CC.send(sender, "  &c/world list &8- &7All worlds (loaded / managed / importable)");
        CC.send(sender, "  &c/world import &e<name> &8[env] [gen] &8- &7Import existing world folder");
        CC.send(sender, "  &c/world create &e<name> &8[env] [gen] &8- &7Generate a brand-new world");
        CC.send(sender, "  &c/world load &e<name> &8- &7Load a registered-but-unloaded world");
        CC.send(sender, "  &c/world unload &e<name> &8- &7Unload (stays registered, reloads on restart)");
        CC.send(sender, "  &c/world remove &e<name> &8- &7Unload + remove from registry (no restart reload)");
        CC.send(sender, "  &c/world tp &e<name> &8- &7Teleport to world spawn");
        CC.send(sender, "  &c/world info &e<name> &8- &7World details");
        CC.send(sender, "&8&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    }

    // ─── List ─────────────────────────────────────────────────────────────────

    @Command({"world list", "worlds list"})
    @CommandPermission("bharatcore.world.admin")
    public void listWorlds(CommandSender sender) {
        CC.send(sender, "&8&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        CC.send(sender, "  &4&lWorld List");
        CC.send(sender, "");

        // Loaded worlds
        CC.send(sender, "  &fLoaded Worlds:");
        for (World world : Bukkit.getWorlds()) {
            boolean managed = worldManager.isManaged(world.getName());
            String tag = managed ? "&a[managed]" : "&7[unmanaged]";
            long players = world.getPlayers().stream()
                    .filter(p -> !plugin.getStaffManager().isVanished(p.getUniqueId()))
                    .count();
            CC.send(sender, "    &8• &f" + world.getName()
                    + " &8(&7" + world.getEnvironment().name() + "&8) "
                    + tag + " &8| &7" + players + " player(s)");
        }

        // Registered but currently unloaded
        java.util.List<String> unloaded = worldManager.getUnloadedManagedWorlds();
        if (!unloaded.isEmpty()) {
            CC.send(sender, "");
            CC.send(sender, "  &eRegistered but Unloaded:");
            for (String name : unloaded) {
                CC.send(sender, "    &8• &7" + name + " &c[offline]");
            }
        }

        // Importable — on disk, not registered
        java.util.List<String> importable = worldManager.getImportableWorlds();
        if (!importable.isEmpty()) {
            CC.send(sender, "");
            CC.send(sender, "  &6Importable (on disk, not managed):");
            for (String name : importable) {
                CC.send(sender, "    &8• &6" + name + " &8- &7/world import " + name);
            }
        }

        CC.send(sender, "&8&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    }

    // ─── Import ───────────────────────────────────────────────────────────────

    @Command({"world import", "worlds import"})
    @CommandPermission("bharatcore.world.admin")
    @Description("Import an existing world folder from disk into BharatCore")
    public void importWorld(CommandSender sender, String name,
                            @Optional World.Environment environment,
                            @Optional String generator) {
        CC.send(sender, "&eImporting world &f" + name + "&e...");

        WorldManager.ImportResult result = worldManager.importWorld(name, environment, generator);
        switch (result) {
            case SUCCESS ->
                CC.send(sender, "&aWorld &f" + name + " &aimported and loaded! It will auto-load on restart.");
            case ALREADY_LOADED_NOW_REGISTERED ->
                CC.send(sender, "&aWorld &f" + name + " &awas already loaded — now registered in worlds.yml.");
            case ALREADY_MANAGED ->
                CC.send(sender, "&eWorld &f" + name + " &eis already managed by BharatCore.");
            case FOLDER_NOT_FOUND ->
                CC.send(sender, "&cNo world folder named &f'" + name + "' &cfound on the server.");
            case LOAD_FAILED ->
                CC.send(sender, "&cWorld folder found but Bukkit failed to load it. Check console for errors.");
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
            CC.send(sender, "&cWorld &f" + name + " &calready exists. Use &f/world import&c if it's on disk.");
            return;
        }
        CC.send(sender, "&eGenerating world &f" + name + "&e... This may freeze the server briefly.");
        boolean success = worldManager.createWorld(name, environment, generator);
        if (success) {
            CC.send(sender, "&aWorld &f" + name + " &acreated and registered!");
        } else {
            CC.send(sender, "&cFailed to create world &f" + name + "&c. Check console for errors.");
        }
    }

    // ─── Load ─────────────────────────────────────────────────────────────────

    @Command({"world load", "worlds load"})
    @CommandPermission("bharatcore.world.admin")
    @Description("Load a registered-but-currently-unloaded world")
    public void loadWorld(CommandSender sender, @Suggest("@worlds") String name) {
        CC.send(sender, "&eLoading world &f" + name + "&e...");
        WorldManager.LoadResult result = worldManager.loadWorld(name);
        switch (result) {
            case SUCCESS ->
                CC.send(sender, "&aWorld &f" + name + " &ais now loaded!");
            case ALREADY_LOADED ->
                CC.send(sender, "&eWorld &f" + name + " &eis already loaded.");
            case NOT_REGISTERED ->
                CC.send(sender, "&cWorld &f'" + name + "' &cis not registered. Use &f/world import &cto add it first.");
            case FAILED ->
                CC.send(sender, "&cFailed to load world &f" + name + "&c. Check console for errors.");
        }
    }

    // ─── Unload ───────────────────────────────────────────────────────────────

    @Command({"world unload", "worlds unload"})
    @CommandPermission("bharatcore.world.admin")
    @Description("Unload a world at runtime — stays registered, reloads on next restart")
    public void unloadWorld(CommandSender sender, @Suggest("@worlds") String name) {
        if (Bukkit.getWorlds().get(0).getName().equalsIgnoreCase(name)) {
            CC.send(sender, "&cCannot unload the default server world!");
            return;
        }
        WorldManager.UnloadResult result = worldManager.unloadWorld(name);
        switch (result) {
            case SUCCESS ->
                CC.send(sender, "&aWorld &f" + name + " &aunloaded. &7It will reload automatically on next restart.");
            case NOT_LOADED ->
                CC.send(sender, "&eWorld &f" + name + " &eis not currently loaded.");
            case DEFAULT_WORLD ->
                CC.send(sender, "&cCannot unload the default server world!");
            case FAILED ->
                CC.send(sender, "&cFailed to unload &f" + name + "&c. Players may still be inside.");
        }
    }

    // ─── Remove ───────────────────────────────────────────────────────────────

    @Command({"world remove", "worlds remove"})
    @CommandPermission("bharatcore.world.admin")
    @Description("Unload world and remove from registry — will NOT reload on restart")
    public void removeWorld(CommandSender sender, @Suggest("@worlds") String name) {
        if (Bukkit.getWorlds().get(0).getName().equalsIgnoreCase(name)) {
            CC.send(sender, "&cCannot remove the default server world!");
            return;
        }
        boolean success = worldManager.removeWorld(name);
        if (success) {
            CC.send(sender, "&aWorld &f" + name + " &aremoved from registry and unloaded.");
            CC.send(sender, "&7&oNote: World files are still on disk. Delete the folder manually if needed.");
        } else {
            CC.send(sender, "&cWorld &f'" + name + "' &cis not managed by BharatCore.");
        }
    }

    // ─── TP ───────────────────────────────────────────────────────────────────

    @Command({"world tp", "worlds tp"})
    @CommandPermission("bharatcore.world.admin")
    public void teleportToWorld(Player player, @Suggest("@worlds") String worldName) {
        World world = Bukkit.getWorld(worldName);
        if (world == null) {
            CC.send(player, "&cWorld &f'" + worldName + "' &cis not loaded!");
            return;
        }
        player.teleport(world.getSpawnLocation());
        CC.send(player, "&aTeleported to &f" + world.getName() + "&a.");
    }

    // ─── Info ─────────────────────────────────────────────────────────────────

    @Command({"world info", "worlds info"})
    @CommandPermission("bharatcore.world.admin")
    public void worldInfo(CommandSender sender, @Suggest("@worlds") String worldName) {
        World world = Bukkit.getWorld(worldName);
        boolean managed = worldManager.isManaged(worldName);

        CC.send(sender, "&8&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        CC.send(sender, "  &4&lWorld Info &8» &f" + worldName);
        CC.send(sender, "");

        if (world == null) {
            CC.send(sender, "  &cStatus: &fUnloaded");
            CC.send(sender, "  &cRegistered: &f" + (managed ? "&aYes" : "&cNo"));
        } else {
            CC.send(sender, "  &7Status: &aLoaded");
            CC.send(sender, "  &7Registered: &f" + (managed ? "&aYes (worlds.yml)" : "&eNo (unmanaged)"));
            CC.send(sender, "  &7Environment: &f" + world.getEnvironment().name());
            CC.send(sender, "  &7Seed: &f" + world.getSeed());
            CC.send(sender, "  &7Time: &f" + world.getTime());
            CC.send(sender, "  &7Players: &f" + world.getPlayers().stream()
                    .filter(p -> !plugin.getStaffManager().isVanished(p.getUniqueId()))
                    .count());
            CC.send(sender, "  &7Difficulty: &f" + world.getDifficulty().name());
            CC.send(sender, "  &7PvP: &f" + world.getPVP());
            CC.send(sender, "  &7Spawn: &f"
                    + (int) world.getSpawnLocation().getX() + ", "
                    + (int) world.getSpawnLocation().getY() + ", "
                    + (int) world.getSpawnLocation().getZ());
        }
        CC.send(sender, "&8&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    }

    // ─── Delete (legacy alias) ────────────────────────────────────────────────

    @Command({"world delete", "worlds delete"})
    @CommandPermission("bharatcore.world.admin")
    @Description("Alias for /world remove")
    public void deleteWorld(CommandSender sender, @Suggest("@worlds") String name) {
        removeWorld(sender, name);
    }
}
