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
        sender.sendMessage(CC.translate("&8&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"));
        sender.sendMessage(CC.translate("  &4&lBharatMC &8» &fWorld Manager"));
        sender.sendMessage(CC.translate(""));
        sender.sendMessage(CC.translate("  &c/world list &8- &7All worlds (loaded / managed / importable)"));
        sender.sendMessage(CC.translate("  &c/world import &e<name> &8[env] [gen] &8- &7Import existing world folder"));
        sender.sendMessage(CC.translate("  &c/world create &e<name> &8[env] [gen] &8- &7Generate a brand-new world"));
        sender.sendMessage(CC.translate("  &c/world load &e<name> &8- &7Load a registered-but-unloaded world"));
        sender.sendMessage(CC.translate("  &c/world unload &e<name> &8- &7Unload (stays registered, reloads on restart)"));
        sender.sendMessage(CC.translate("  &c/world remove &e<name> &8- &7Unload + remove from registry (no restart reload)"));
        sender.sendMessage(CC.translate("  &c/world tp &e<name> &8- &7Teleport to world spawn"));
        sender.sendMessage(CC.translate("  &c/world info &e<name> &8- &7World details"));
        sender.sendMessage(CC.translate("&8&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"));
    }

    // ─── List ─────────────────────────────────────────────────────────────────

    @Command({"world list", "worlds list"})
    @CommandPermission("bharatcore.world.admin")
    public void listWorlds(CommandSender sender) {
        sender.sendMessage(CC.translate("&8&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"));
        sender.sendMessage(CC.translate("  &4&lWorld List"));
        sender.sendMessage(CC.translate(""));

        // Loaded worlds
        sender.sendMessage(CC.translate("  &fLoaded Worlds:"));
        for (World world : Bukkit.getWorlds()) {
            boolean managed = worldManager.isManaged(world.getName());
            String tag = managed ? "&a[managed]" : "&7[unmanaged]";
            long players = world.getPlayers().stream()
                    .filter(p -> !plugin.getStaffManager().isVanished(p.getUniqueId()))
                    .count();
            sender.sendMessage(CC.translate("    &8• &f" + world.getName()
                    + " &8(&7" + world.getEnvironment().name() + "&8) "
                    + tag + " &8| &7" + players + " player(s)"));
        }

        // Registered but currently unloaded
        java.util.List<String> unloaded = worldManager.getUnloadedManagedWorlds();
        if (!unloaded.isEmpty()) {
            sender.sendMessage(CC.translate(""));
            sender.sendMessage(CC.translate("  &eRegistered but Unloaded:"));
            for (String name : unloaded) {
                sender.sendMessage(CC.translate("    &8• &7" + name + " &c[offline]"));
            }
        }

        // Importable — on disk, not registered
        java.util.List<String> importable = worldManager.getImportableWorlds();
        if (!importable.isEmpty()) {
            sender.sendMessage(CC.translate(""));
            sender.sendMessage(CC.translate("  &6Importable (on disk, not managed):"));
            for (String name : importable) {
                sender.sendMessage(CC.translate("    &8• &6" + name + " &8- &7/world import " + name));
            }
        }

        sender.sendMessage(CC.translate("&8&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"));
    }

    // ─── Import ───────────────────────────────────────────────────────────────

    @Command({"world import", "worlds import"})
    @CommandPermission("bharatcore.world.admin")
    @Description("Import an existing world folder from disk into BharatCore")
    public void importWorld(CommandSender sender, String name,
                            @Optional World.Environment environment,
                            @Optional String generator) {
        sender.sendMessage(CC.translate("&eImporting world &f" + name + "&e..."));

        WorldManager.ImportResult result = worldManager.importWorld(name, environment, generator);
        switch (result) {
            case SUCCESS ->
                sender.sendMessage(CC.translate("&aWorld &f" + name + " &aimported and loaded! It will auto-load on restart."));
            case ALREADY_LOADED_NOW_REGISTERED ->
                sender.sendMessage(CC.translate("&aWorld &f" + name + " &awas already loaded — now registered in worlds.yml."));
            case ALREADY_MANAGED ->
                sender.sendMessage(CC.translate("&eWorld &f" + name + " &eis already managed by BharatCore."));
            case FOLDER_NOT_FOUND ->
                sender.sendMessage(CC.translate("&cNo world folder named &f'" + name + "' &cfound on the server."));
            case LOAD_FAILED ->
                sender.sendMessage(CC.translate("&cWorld folder found but Bukkit failed to load it. Check console for errors."));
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
            sender.sendMessage(CC.translate("&cWorld &f" + name + " &calready exists. Use &f/world import&c if it's on disk."));
            return;
        }
        sender.sendMessage(CC.translate("&eGenerating world &f" + name + "&e... This may freeze the server briefly."));
        boolean success = worldManager.createWorld(name, environment, generator);
        if (success) {
            sender.sendMessage(CC.translate("&aWorld &f" + name + " &acreated and registered!"));
        } else {
            sender.sendMessage(CC.translate("&cFailed to create world &f" + name + "&c. Check console for errors."));
        }
    }

    // ─── Load ─────────────────────────────────────────────────────────────────

    @Command({"world load", "worlds load"})
    @CommandPermission("bharatcore.world.admin")
    @Description("Load a registered-but-currently-unloaded world")
    public void loadWorld(CommandSender sender, @Suggest("@worlds") String name) {
        sender.sendMessage(CC.translate("&eLoading world &f" + name + "&e..."));
        WorldManager.LoadResult result = worldManager.loadWorld(name);
        switch (result) {
            case SUCCESS ->
                sender.sendMessage(CC.translate("&aWorld &f" + name + " &ais now loaded!"));
            case ALREADY_LOADED ->
                sender.sendMessage(CC.translate("&eWorld &f" + name + " &eis already loaded."));
            case NOT_REGISTERED ->
                sender.sendMessage(CC.translate("&cWorld &f'" + name + "' &cis not registered. Use &f/world import &cto add it first."));
            case FAILED ->
                sender.sendMessage(CC.translate("&cFailed to load world &f" + name + "&c. Check console for errors."));
        }
    }

    // ─── Unload ───────────────────────────────────────────────────────────────

    @Command({"world unload", "worlds unload"})
    @CommandPermission("bharatcore.world.admin")
    @Description("Unload a world at runtime — stays registered, reloads on next restart")
    public void unloadWorld(CommandSender sender, @Suggest("@worlds") String name) {
        if (Bukkit.getWorlds().get(0).getName().equalsIgnoreCase(name)) {
            sender.sendMessage(CC.translate("&cCannot unload the default server world!"));
            return;
        }
        WorldManager.UnloadResult result = worldManager.unloadWorld(name);
        switch (result) {
            case SUCCESS ->
                sender.sendMessage(CC.translate("&aWorld &f" + name + " &aunloaded. &7It will reload automatically on next restart."));
            case NOT_LOADED ->
                sender.sendMessage(CC.translate("&eWorld &f" + name + " &eis not currently loaded."));
            case DEFAULT_WORLD ->
                sender.sendMessage(CC.translate("&cCannot unload the default server world!"));
            case FAILED ->
                sender.sendMessage(CC.translate("&cFailed to unload &f" + name + "&c. Players may still be inside."));
        }
    }

    // ─── Remove ───────────────────────────────────────────────────────────────

    @Command({"world remove", "worlds remove"})
    @CommandPermission("bharatcore.world.admin")
    @Description("Unload world and remove from registry — will NOT reload on restart")
    public void removeWorld(CommandSender sender, @Suggest("@worlds") String name) {
        if (Bukkit.getWorlds().get(0).getName().equalsIgnoreCase(name)) {
            sender.sendMessage(CC.translate("&cCannot remove the default server world!"));
            return;
        }
        boolean success = worldManager.removeWorld(name);
        if (success) {
            sender.sendMessage(CC.translate("&aWorld &f" + name + " &aremoved from registry and unloaded."));
            sender.sendMessage(CC.translate("&7&oNote: World files are still on disk. Delete the folder manually if needed."));
        } else {
            sender.sendMessage(CC.translate("&cWorld &f'" + name + "' &cis not managed by BharatCore."));
        }
    }

    // ─── TP ───────────────────────────────────────────────────────────────────

    @Command({"world tp", "worlds tp"})
    @CommandPermission("bharatcore.world.admin")
    public void teleportToWorld(Player player, @Suggest("@worlds") String worldName) {
        World world = Bukkit.getWorld(worldName);
        if (world == null) {
            player.sendMessage(CC.translate("&cWorld &f'" + worldName + "' &cis not loaded!"));
            return;
        }
        player.teleport(world.getSpawnLocation());
        player.sendMessage(CC.translate("&aTeleported to &f" + world.getName() + "&a."));
    }

    // ─── Info ─────────────────────────────────────────────────────────────────

    @Command({"world info", "worlds info"})
    @CommandPermission("bharatcore.world.admin")
    public void worldInfo(CommandSender sender, @Suggest("@worlds") String worldName) {
        World world = Bukkit.getWorld(worldName);
        boolean managed = worldManager.isManaged(worldName);

        sender.sendMessage(CC.translate("&8&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"));
        sender.sendMessage(CC.translate("  &4&lWorld Info &8» &f" + worldName));
        sender.sendMessage(CC.translate(""));

        if (world == null) {
            sender.sendMessage(CC.translate("  &cStatus: &fUnloaded"));
            sender.sendMessage(CC.translate("  &cRegistered: &f" + (managed ? "&aYes" : "&cNo")));
        } else {
            sender.sendMessage(CC.translate("  &7Status: &aLoaded"));
            sender.sendMessage(CC.translate("  &7Registered: &f" + (managed ? "&aYes (worlds.yml)" : "&eNo (unmanaged)")));
            sender.sendMessage(CC.translate("  &7Environment: &f" + world.getEnvironment().name()));
            sender.sendMessage(CC.translate("  &7Seed: &f" + world.getSeed()));
            sender.sendMessage(CC.translate("  &7Time: &f" + world.getTime()));
            sender.sendMessage(CC.translate("  &7Players: &f" + world.getPlayers().stream()
                    .filter(p -> !plugin.getStaffManager().isVanished(p.getUniqueId()))
                    .count()));
            sender.sendMessage(CC.translate("  &7Difficulty: &f" + world.getDifficulty().name()));
            sender.sendMessage(CC.translate("  &7PvP: &f" + world.getPVP()));
            sender.sendMessage(CC.translate("  &7Spawn: &f"
                    + (int) world.getSpawnLocation().getX() + ", "
                    + (int) world.getSpawnLocation().getY() + ", "
                    + (int) world.getSpawnLocation().getZ()));
        }
        sender.sendMessage(CC.translate("&8&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"));
    }

    // ─── Delete (legacy alias) ────────────────────────────────────────────────

    @Command({"world delete", "worlds delete"})
    @CommandPermission("bharatcore.world.admin")
    @Description("Alias for /world remove")
    public void deleteWorld(CommandSender sender, @Suggest("@worlds") String name) {
        removeWorld(sender, name);
    }
}
