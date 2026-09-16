package com.sryel.bharatcore.manager;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.events.PacketContainer;
import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerGameModeChangeEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class SpectateManager implements Listener {

    private final BharatCore plugin;
    private final Map<UUID, SpectateData> spectatingPlayers = new HashMap<>();
    private final File dataFile;
    private final YamlConfiguration dataConfig;

    public SpectateManager(BharatCore plugin) {
        this.plugin = plugin;
        this.dataFile = new File(plugin.getDataFolder(), "data/spectators.yml");
        if (!dataFile.exists()) {
            dataFile.getParentFile().mkdirs();
            try { dataFile.createNewFile(); } catch (Exception ignored) {}
        }
        this.dataConfig = YamlConfiguration.loadConfiguration(dataFile);
        loadSavedSpectators();
        
        // Register itself as a listener
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    private void loadSavedSpectators() {
        if (dataConfig.getConfigurationSection("spectators") == null) return;
        
        for (String uuidStr : dataConfig.getConfigurationSection("spectators").getKeys(false)) {
            try {
                UUID uuid = UUID.fromString(uuidStr);
                Location loc = dataConfig.getLocation("spectators." + uuidStr + ".location");
                String gmStr = dataConfig.getString("spectators." + uuidStr + ".gamemode", "SURVIVAL");
                GameMode gm = GameMode.valueOf(gmStr);
                boolean allowFlight = dataConfig.getBoolean("spectators." + uuidStr + ".allowFlight");
                boolean flying = dataConfig.getBoolean("spectators." + uuidStr + ".flying");

                if (loc != null && loc.getWorld() != null) {
                    spectatingPlayers.put(uuid, new SpectateData(loc, gm, allowFlight, flying));
                }
            } catch (Exception ignored) {}
        }
    }

    private void saveToDisk() {
        dataConfig.set("spectators", null); 
        for (Map.Entry<UUID, SpectateData> entry : spectatingPlayers.entrySet()) {
            String path = "spectators." + entry.getKey().toString();
            dataConfig.set(path + ".location", entry.getValue().getOldLocation());
            dataConfig.set(path + ".gamemode", entry.getValue().getOldGameMode().name());
            dataConfig.set(path + ".allowFlight", entry.getValue().isAllowFlight());
            dataConfig.set(path + ".flying", entry.getValue().isFlying());
        }
        try { dataConfig.save(dataFile); } catch (Exception e) { plugin.getLogger().warning("Could not save spectators.yml!"); }
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        if (isSpectating(player.getUniqueId())) {
            // Re-apply spectator mode upon joining
            player.setGameMode(GameMode.SPECTATOR);
            CC.send(player, "<secondary>STAFF <color:#666666>• <gray>Resuming your spectate session. Use <white>/spectate <gray>to return.");
        }
    }

    @EventHandler
    public void onWorldChange(PlayerChangedWorldEvent event) {
        Player player = event.getPlayer();
        if (isSpectating(player.getUniqueId())) {
            // Force back to Spectator mode if world change reset it
            if (player.getGameMode() != GameMode.SPECTATOR) {
                player.setGameMode(GameMode.SPECTATOR);
            }
        }
    }

    @EventHandler
    public void onGameModeChange(PlayerGameModeChangeEvent event) {
        Player player = event.getPlayer();
        // If they are spectating, they MUST stay in SPECTATOR mode
        if (isSpectating(player.getUniqueId()) && event.getNewGameMode() != GameMode.SPECTATOR) {
            // Check if we are currently in the process of stopping spectate
            // (The stopSpectating method removes them from the map first, so this is safe)
            event.setCancelled(true);
            CC.send(player, "<error>You cannot change gamemode while spectating!");
        }
    }

    @EventHandler
    public void onTargetQuit(PlayerQuitEvent event) {
        Player target = event.getPlayer();
        // Return any staff who were spectating this quitting player
        for (Player staff : plugin.getServer().getOnlinePlayers()) {
            if (isSpectating(staff.getUniqueId())) {
                if (staff.getSpectatorTarget() != null && staff.getSpectatorTarget().equals(target)) {
                    stopSpectating(staff);
                    CC.send(staff, "<secondary>STAFF <color:#666666>• <gray>Your spectate target disconnected. Returning you...");
                }
            }
        }
    }

    public void toggleSpectate(Player player, Player target) {
        if (isSpectating(player.getUniqueId())) {
            if (target == null || (player.getSpectatorTarget() != null && player.getSpectatorTarget().equals(target))) {
                stopSpectating(player);
            } else {
                player.setSpectatorTarget(target);
                CC.send(player, "<secondary>STAFF <color:#666666>• <gray>Now spectating <secondary>" + target.getName());
            }
        } else {
            if (target == null) {
                CC.send(player, "<error>Please specify a player to spectate.");
                return;
            }
            if (target.equals(player)) {
                CC.send(player, "<error>You cannot spectate yourself.");
                return;
            }
            if (target.hasPermission("bharatcore.spectate.exempt") && !player.hasPermission("bharatcore.spectate.exempt.bypass")) {
                CC.send(player, "<error>You do not have permission to spectate this player.");
                return;
            }
            startSpectating(player, target);
        }
    }

    private void startSpectating(Player player, Player target) {
        SpectateData data = new SpectateData(
                player.getLocation(),
                player.getGameMode(),
                player.getAllowFlight(),
                player.isFlying()
        );
        spectatingPlayers.put(player.getUniqueId(), data);
        saveToDisk();

        player.setGameMode(GameMode.SPECTATOR);
        player.teleport(target.getLocation());
        
        com.sryel.bharatcore.utils.SchedulerUtil.runEntityDelayed(player, () -> {
            if (player.isOnline() && target.isOnline()) {
                player.setSpectatorTarget(target);
                
                // Hide F3 Coordinates using ProtocolLib
                try {
                    PacketContainer packet = ProtocolLibrary.getProtocolManager().createPacket(PacketType.Play.Server.ENTITY_STATUS);
                    packet.getIntegers().write(0, player.getEntityId());
                    packet.getBytes().write(0, (byte) 22); // 22 = Enable reduced debug info
                    ProtocolLibrary.getProtocolManager().sendServerPacket(player, packet);
                } catch (Exception e) {
                    plugin.getLogger().warning("Could not send reduced debug info packet to " + player.getName());
                }
            }
        }, 1L);

        CC.send(player, "<secondary>STAFF <color:#666666>  <gray>Started spectating <secondary>" + target.getName());
        CC.send(player, "<secondary>STAFF <color:#666666>• <gray>Use <white>/spectate <gray>again to return.");
    }

    public void stopSpectating(Player player) {
        SpectateData data = spectatingPlayers.remove(player.getUniqueId());
        saveToDisk();
        
        if (data == null) return;

        // Reset state
        if (player.getGameMode() == GameMode.SPECTATOR) {
            player.setSpectatorTarget(null);
            
            // Restore F3 Coordinates
            try {
                PacketContainer packet = ProtocolLibrary.getProtocolManager().createPacket(PacketType.Play.Server.ENTITY_STATUS);
                packet.getIntegers().write(0, player.getEntityId());
                packet.getBytes().write(0, (byte) 23); // 23 = Disable reduced debug info
                ProtocolLibrary.getProtocolManager().sendServerPacket(player, packet);
            } catch (Exception e) {
                plugin.getLogger().warning("Could not send normal debug info packet to " + player.getName());
            }
        }
        player.setGameMode(data.getOldGameMode());
        player.setAllowFlight(data.isAllowFlight());
        player.setFlying(data.isFlying());
        
        // Safety check for world existence
        Location returnLoc = data.getOldLocation();
        if (returnLoc != null && returnLoc.getWorld() != null) {
            player.teleport(returnLoc);
        } else {
            player.teleport(plugin.getServer().getWorlds().get(0).getSpawnLocation());
            CC.send(player, "<error>Warning: Your old world was unloaded. Teleporting to spawn.");
        }

        CC.send(player, "<secondary>STAFF <color:#666666>• <gray>Stopped spectating.");
    }

    public boolean isSpectating(UUID uuid) {
        return spectatingPlayers.containsKey(uuid);
    }

    public static class SpectateData {
        private final Location oldLocation;
        private final GameMode oldGameMode;
        private final boolean allowFlight;
        private final boolean flying;

        public SpectateData(Location oldLocation, GameMode oldGameMode, boolean allowFlight, boolean flying) {
            this.oldLocation = oldLocation;
            this.oldGameMode = oldGameMode;
            this.allowFlight = allowFlight;
            this.flying = flying;
        }

        public Location getOldLocation() { return oldLocation; }
        public GameMode getOldGameMode() { return oldGameMode; }
        public boolean isAllowFlight() { return allowFlight; }
        public boolean isFlying() { return flying; }
    }
}
