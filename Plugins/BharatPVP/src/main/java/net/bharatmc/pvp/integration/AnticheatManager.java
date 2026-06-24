package net.bharatmc.pvp.integration;

import net.bharatmc.pvp.BharatPVP;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class AnticheatManager implements Listener {

    private final BharatPVP plugin;

    public AnticheatManager(BharatPVP plugin) {
        this.plugin = plugin;
    }

    /**
     * Hook for external anticheats to report flags.
     */
    public void reportFlag(Player player, String check, int level) {
        // Broadcast to staff across the network via Redis?
        String message = "§8[§c§lAC§8] §f" + player.getName() + " §7failed §e" + check + " §7(VL: §c" + level + "§7)";
        
        // Log to DB
        plugin.getDatabaseManager().saveAnticheatLog(player.getUniqueId(), check, level);

        // Alert online staff
        for (Player staff : Bukkit.getOnlinePlayers()) {
            if (staff.hasPermission("bharatpvp.staff.alerts")) {
                staff.sendMessage(message);
            }
        }
    }
}
