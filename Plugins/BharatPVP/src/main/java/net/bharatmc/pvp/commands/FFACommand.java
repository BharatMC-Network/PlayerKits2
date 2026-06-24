package net.bharatmc.pvp.commands;

import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.arena.MapManager;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.annotation.Subcommand;

@Command("ffa")
public class FFACommand {

    private final BharatPVP plugin;

    public FFACommand(BharatPVP plugin) {
        this.plugin = plugin;
    }

    @Command("ffa")
    public void defaultFfa(Player player) {
        joinFFA(player, null);
    }

    @Subcommand("join")
    @Description("Join an FFA arena")
    public void joinFFA(Player player, @revxrsal.commands.annotation.Optional String arenaName) {
        if (arenaName == null) {
            net.bharatmc.pvp.ui.FFASectorGui.open(player);
            return;
        }
        String name = arenaName.toLowerCase();
        MapManager.ArenaTemplate template = plugin.getMapManager().getTemplate(name);

        if (template == null || !"FFA".equalsIgnoreCase(template.arenaType)) {
            player.sendMessage("§cArena '" + name + "' is not a valid FFA arena!");
            return;
        }

        // --- CROSS-SERVER ROUTING ---
        String currentType = plugin.getServerType();
        if ("LOBBY".equalsIgnoreCase(currentType)) {
            String bestServer = plugin.getRedisManager().findBestFFAServer(name);
            if (bestServer == null) {
                player.sendMessage("§cNo active FFA servers found! Please contact an admin.");
                return;
            }

            // Tag the player's destination so the FFA server knows where to put them
            plugin.getRedisManager().syncConnection().sync().setex("player_ffa_target:" + player.getUniqueId(), 30, name);
            
            player.sendMessage("§eSending you to §6" + bestServer + " §efor §b" + name + " FFA§e...");
            plugin.getProxyManager().sendToServer(player, bestServer);
            return;
        }

        // --- LOCAL LOADING (If already on an FFA/ARENA server) ---
        if (!plugin.getMapManager().isWorldLoaded(name)) {
            player.sendMessage("§eLoading FFA arena '" + name + "'...");
            plugin.getMapManager().loadWorld(name);
        }

        plugin.getServer().getRegionScheduler().runDelayed(plugin, Bukkit.getWorlds().get(0).getSpawnLocation(), t -> {
            World world = Bukkit.getWorld(name);
            if (world != null) {
                player.teleport(template.center != null ? template.center : world.getSpawnLocation());
                player.sendMessage("§aYou joined §e" + name + " §aFFA!");
                
                String kitName = template.allowedModes.isEmpty() ? "NoDebuff" : template.allowedModes.get(0);
                plugin.getKitManager().applyKit(player, kitName);
            } else {
                player.sendMessage("§cFailed to load world!");
            }
        }, 20L);
    }
}
