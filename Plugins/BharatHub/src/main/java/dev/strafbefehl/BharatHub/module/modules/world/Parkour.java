package dev.strafbefehl.BharatHub.module.modules.world;

import dev.strafbefehl.BharatHub.DeluxeHubPlugin;
import dev.strafbefehl.BharatHub.config.Messages;
import dev.strafbefehl.BharatHub.config.ConfigType;
import dev.strafbefehl.BharatHub.module.Module;
import dev.strafbefehl.BharatHub.module.ModuleType;
import dev.strafbefehl.BharatHub.scheduler.TickManager;
import dev.strafbefehl.BharatHub.utility.NamespacedKeys;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.ComponentBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Lightweight, high-performance Parkour module.
 * - Zero database overhead (uses PersistentDataContainer for session state)
 * - Uses central TickManager for Actionbar updates
 */
public class Parkour extends Module implements TickManager.TickListener {

    private Material startBlock;
    private Material endBlock;
    private Material checkpointBlock;
    private double failYLevel;
    private Location parkourSpawn;
    private final Map<UUID, Long> activeSessions = new HashMap<>(); // UUID -> StartTime Millis
    private final Map<UUID, Location> lastCheckpoint = new HashMap<>(); // UUID -> Last Checkpoint Location

    public Parkour(DeluxeHubPlugin plugin) {
        super(plugin, ModuleType.PARKOUR);
    }

    @Override
    public void onEnable() {
        FileConfiguration config = getConfig(ConfigType.SETTINGS);
        startBlock = Material.valueOf(config.getString("parkour.start_block", "GOLD_BLOCK").toUpperCase());
        endBlock = Material.valueOf(config.getString("parkour.end_block", "DIAMOND_BLOCK").toUpperCase());
        checkpointBlock = Material.valueOf(config.getString("parkour.checkpoint_block", "IRON_BLOCK").toUpperCase());
        failYLevel = config.getDouble("parkour.fail_y_level", 60.0);
        
        // Load spawn location from data.yml
        FileConfiguration data = getConfig(ConfigType.DATA);
        if (data.contains("parkour_spawn")) {
            parkourSpawn = (Location) data.get("parkour_spawn");
        }

        getPlugin().getTickManager().registerListener(this);
    }

    @Override
    public void onDisable() {
        getPlugin().getTickManager().unregisterListener(this);
        activeSessions.clear();
        lastCheckpoint.clear();
        
        // Save spawn location to data.yml
        if (parkourSpawn != null) {
            getConfig(ConfigType.DATA).set("parkour_spawn", parkourSpawn);
            getPlugin().getConfigManager().getFile(ConfigType.DATA).save();
        }
    }

    public void setParkourSpawn(Location location) {
        this.parkourSpawn = location;
        getConfig(ConfigType.DATA).set("parkour_spawn", location);
        getPlugin().getConfigManager().getFile(ConfigType.DATA).save();
    }

    public void teleportToLobby(Player player) {
        activeSessions.remove(player.getUniqueId());
        lastCheckpoint.remove(player.getUniqueId());
        
        LobbySpawn spawn = (LobbySpawn) getPlugin().getModuleManager().getModule(ModuleType.LOBBY);
        if (spawn != null && spawn.getLocation() != null) {
            player.teleport(spawn.getLocation());
            Messages.PARKOUR_LEFT.send(player);
            player.playSound(player.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 1f, 1.2f);
            player.spigot().sendMessage(ChatMessageType.ACTION_BAR, new ComponentBuilder().append(" ").create());
        } else {
            Messages.PARKOUR_LOBBY_SPAWN_NOT_SET.send(player);
        }
    }

    public void teleportToStart(Player player) {
        if (parkourSpawn == null) {
            Messages.PARKOUR_SPAWN_NOT_SET.send(player);
            return;
        }

        if (parkourSpawn.getWorld() == null) {
            player.sendMessage("§c§lParkour §8» §cError: The parkour world is not loaded!");
            getPlugin().getLogger().warning("Parkour spawn points to a null world! Check your data.yml.");
            return;
        }
        
        activeSessions.remove(player.getUniqueId());
        lastCheckpoint.remove(player.getUniqueId());
        player.teleport(parkourSpawn);
        Messages.PARKOUR_TELEPORTED.send(player);
        player.playSound(player.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 1f, 1f);
    }

    @Override
    public void onTick(int currentTick) {
        // Update Actionbar every 5 ticks for smooth timer
        if (!getPlugin().getTickManager().shouldRun("parkour_timer", 5))
            return;

        if (activeSessions.isEmpty())
            return;

        for (UUID uuid : activeSessions.keySet()) {
            Player player = Bukkit.getPlayer(uuid);
            if (player == null || !player.isOnline()) continue;

            long elapsed = System.currentTimeMillis() - activeSessions.get(uuid);
            double seconds = elapsed / 1000.0;

            player.spigot().sendMessage(ChatMessageType.ACTION_BAR, new ComponentBuilder()
                    .appendLegacy("§6§lParkour §8» §fTime: §e" + String.format("%.2f", seconds) + "s").create());
        }
    }

    @EventHandler
    public void onMove(PlayerMoveEvent event) {
        if (event.getFrom().getBlockX() == event.getTo().getBlockX() &&
            event.getFrom().getBlockY() == event.getTo().getBlockY() &&
            event.getFrom().getBlockZ() == event.getTo().getBlockZ()) return;

        Player player = event.getPlayer();
        Location to = event.getTo();
        if (inDisabledWorld(to.getWorld())) {
            if (activeSessions.containsKey(player.getUniqueId())) {
                activeSessions.remove(player.getUniqueId());
                lastCheckpoint.remove(player.getUniqueId());
                player.spigot().sendMessage(net.md_5.bungee.api.ChatMessageType.ACTION_BAR, new net.md_5.bungee.api.chat.ComponentBuilder().append(" ").create());
            }
            return;
        }

        // Check for session failure (Y-Level or Liquid)
        if (activeSessions.containsKey(player.getUniqueId())) {
            if (to.getY() < failYLevel || to.getBlock().getType() == Material.WATER || to.getBlock().getType() == Material.LAVA) {
                Location checkpoint = lastCheckpoint.get(player.getUniqueId());
                if (checkpoint != null) {
                    player.teleport(checkpoint);
                    player.sendMessage("§6§lParkour §8» §cFailed! Teleported to last checkpoint.");
                } else if (parkourSpawn != null) {
                    player.teleport(parkourSpawn);
                    player.sendMessage("§6§lParkour §8» §cFailed! Back to the start.");
                } else {
                    activeSessions.remove(player.getUniqueId());
                    player.sendMessage("§6§lParkour §8» §cFailed! Back to lobby.");
                    LobbySpawn spawn = (LobbySpawn) getPlugin().getModuleManager().getModule(ModuleType.LOBBY);
                    if (spawn != null && spawn.getLocation() != null) {
                        player.teleport(spawn.getLocation());
                    }
                }
                player.playSound(player.getLocation(), Sound.ENTITY_VILLAGER_NO, 1f, 1f);
                return;
            }
        }

        Material standingOn = to.clone().subtract(0, 0.1, 0).getBlock().getType();

        // Check for start
        if (standingOn == startBlock) {
            if (!activeSessions.containsKey(player.getUniqueId())) {
                activeSessions.put(player.getUniqueId(), System.currentTimeMillis());
                lastCheckpoint.put(player.getUniqueId(), to.clone());
                player.sendMessage("§6§lParkour §8» §aTimer started! Good luck.");
                player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_PLING, 1f, 2f);
            }
            return;
        }

        // Only process further if in a session
        if (!activeSessions.containsKey(player.getUniqueId())) return;

        // Check for checkpoint
        if (standingOn == checkpointBlock) {
            Location currentCheckpoint = lastCheckpoint.get(player.getUniqueId());
            // Only update if it's a different block to prevent spam
            if (currentCheckpoint == null || currentCheckpoint.getBlockX() != to.getBlockX() || currentCheckpoint.getBlockZ() != to.getBlockZ()) {
                lastCheckpoint.put(player.getUniqueId(), to.clone());
                player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_XYLOPHONE, 1f, 1.5f);
                player.spigot().sendMessage(ChatMessageType.ACTION_BAR, new ComponentBuilder()
                        .appendLegacy("§6§lParkour §8» §bCheckpoint reached!").create());
            }
        }

        // Check for end
        if (standingOn == endBlock) {
            long elapsed = System.currentTimeMillis() - activeSessions.remove(player.getUniqueId());
            lastCheckpoint.remove(player.getUniqueId());
            double seconds = elapsed / 1000.0;
            player.sendMessage("§6§lParkour §8» §b§lFinish! §fTime: §e" + String.format("%.2f", seconds) + "s");
            player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1f, 1f);
            player.spigot().sendMessage(ChatMessageType.ACTION_BAR, new ComponentBuilder().append(" ").create());
            return;
        }
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        activeSessions.remove(event.getPlayer().getUniqueId());
        lastCheckpoint.remove(event.getPlayer().getUniqueId());
    }
    public boolean isInParkour(Player player) {
        return activeSessions.containsKey(player.getUniqueId());
    }
}
