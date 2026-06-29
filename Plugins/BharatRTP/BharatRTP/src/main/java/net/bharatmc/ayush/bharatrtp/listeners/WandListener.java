package net.bharatmc.ayush.bharatrtp.listeners;

import net.bharatmc.ayush.bharatrtp.BharatRTP;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;

public class WandListener implements Listener {
    private final BharatRTP plugin;

    public WandListener(BharatRTP plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        if (event.getHand() != EquipmentSlot.HAND) return;
        if (event.getClickedBlock() == null) return;
        
        if (!plugin.getWandManager().isWand(event.getItem())) return;

        event.setCancelled(true);
        
        if (event.getAction() == Action.LEFT_CLICK_BLOCK) {
            plugin.getWandManager().setPos1(event.getPlayer(), event.getClickedBlock().getLocation());
        } else if (event.getAction() == Action.RIGHT_CLICK_BLOCK) {
            plugin.getWandManager().setPos2(event.getPlayer(), event.getClickedBlock().getLocation());
        }
    }
}
