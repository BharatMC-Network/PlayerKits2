package net.bharatmc.pvp.listeners;

import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.arena.MapManager;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.weather.WeatherChangeEvent;
import net.bharatmc.pvp.database.DatabaseManager.ServerKitData;
import net.bharatmc.pvp.arena.CombatManager.DuelMatch;

public class ProtectionListener implements Listener {

    private final BharatPVP plugin;

    public ProtectionListener(BharatPVP plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onBreak(BlockBreakEvent e) {
        if (e.getPlayer().hasMetadata("build_mode")) return; // Admin freedom

        String type = plugin.getServerType();
        if (!"ARENA".equalsIgnoreCase(type) && !"LOBBY".equalsIgnoreCase(type)) return;

        if ("ARENA".equalsIgnoreCase(type)) {
            DuelMatch match = plugin.getCombatManager().getMatch(e.getPlayer());
            if (match != null) {
                ServerKitData kit = plugin.getKitManager().getKitData(match.getMode());
                if (kit != null) {
                    if (kit.arenaDestructionEnabled()) {
                        Material mat = e.getBlock().getType();
                        if (mat == Material.BEDROCK || mat == Material.BARRIER || 
                            mat == Material.COMMAND_BLOCK || mat == Material.STRUCTURE_BLOCK || 
                            mat == Material.END_PORTAL_FRAME || mat == Material.END_PORTAL || mat == Material.NETHER_PORTAL) {
                            e.setCancelled(true);
                            return;
                        }
                        return; // Allowed to break anything else
                    }
                    if (kit.buildEnabled()) {
                        if (match.placedBlocks.contains(e.getBlock().getLocation())) {
                            match.placedBlocks.remove(e.getBlock().getLocation());
                            return; // Allowed to break placed blocks
                        }
                    }
                }
            }
        }

        // Global protection
        e.setCancelled(true);
    }

    @EventHandler
    public void onPlace(BlockPlaceEvent e) {
        if (e.getPlayer().hasMetadata("build_mode")) return; // Admin freedom

        String type = plugin.getServerType();
        if (!"ARENA".equalsIgnoreCase(type) && !"LOBBY".equalsIgnoreCase(type)) return;

        if ("ARENA".equalsIgnoreCase(type)) {
            DuelMatch match = plugin.getCombatManager().getMatch(e.getPlayer());
            if (match != null) {
                ServerKitData kit = plugin.getKitManager().getKitData(match.getMode());
                if (kit != null && kit.buildEnabled()) {
                    match.placedBlocks.add(e.getBlock().getLocation());
                    return; // Allowed to place
                }
            }
        }

        e.setCancelled(true);
    }

    @EventHandler
    public void onExplode(EntityExplodeEvent e) {
        if ("ARENA".equalsIgnoreCase(plugin.getServerType())) {
            org.bukkit.World world = e.getLocation().getWorld();
            if (world != null) {
                // Find any active match in this world
                DuelMatch activeMatch = null;
                for (DuelMatch match : plugin.getCombatManager().getActiveMatches()) {
                    if (match.worldName.equals(world.getName())) {
                        activeMatch = match;
                        break;
                    }
                }
                
                if (activeMatch != null) {
                    final DuelMatch finalMatch = activeMatch;
                    ServerKitData kit = plugin.getKitManager().getKitData(finalMatch.getMode());
                    if (kit != null) {
                        if (kit.arenaDestructionEnabled()) {
                            // Filter out unbreakable blocks, allow everything else to blow up
                            e.blockList().removeIf(block -> {
                                Material mat = block.getType();
                                return mat == Material.BEDROCK || mat == Material.BARRIER ||
                                       mat == Material.COMMAND_BLOCK || mat == Material.STRUCTURE_BLOCK ||
                                       mat == Material.END_PORTAL_FRAME || mat == Material.END_PORTAL || mat == Material.NETHER_PORTAL;
                            });
                            return;
                        }
                        if (kit.buildEnabled()) {
                            // Only remove blocks that were NOT placed by players
                            e.blockList().removeIf(block -> !finalMatch.placedBlocks.contains(block.getLocation()));
                            return;
                        }
                    }
                }
            }
            e.blockList().clear();
        }
    }

    @EventHandler
    public void onWeather(WeatherChangeEvent e) {
        if (e.toWeatherState()) {
            e.setCancelled(true);
        }
    }

    @EventHandler
    public void onMobSpawn(org.bukkit.event.entity.CreatureSpawnEvent e) {
        // Block all natural mob spawns to completely disable server-side mob AI and tracking
        org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason reason = e.getSpawnReason();
        if (reason == org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason.NATURAL ||
            reason == org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason.CHUNK_GEN ||
            reason == org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason.SPAWNER ||
            reason == org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason.JOCKEY) {
            e.setCancelled(true);
        }
    }
}
