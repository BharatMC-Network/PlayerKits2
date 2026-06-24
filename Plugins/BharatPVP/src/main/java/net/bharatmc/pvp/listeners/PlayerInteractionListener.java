package net.bharatmc.pvp.listeners;

import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.ui.DuelKitSelectorGui;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.inventory.EquipmentSlot;

public class PlayerInteractionListener implements Listener {

    private final BharatPVP plugin;

    public PlayerInteractionListener(BharatPVP plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onRightClickPlayer(PlayerInteractAtEntityEvent e) {
        if (!(e.getRightClicked() instanceof Player target)) return;
        if (e.getHand() != EquipmentSlot.HAND) return;

        Player player = e.getPlayer();
        
        // Only allow in Lobby/Hub
        if (!"LOBBY".equalsIgnoreCase(plugin.getServerType())) return;

        // Check if player is holding a special item? If not, just open GUI
        // We can add a permission check here if needed
        if (player.getInventory().getItemInMainHand().getType() == org.bukkit.Material.AIR) {
             DuelKitSelectorGui.open(player, target);
        }
    }
}
