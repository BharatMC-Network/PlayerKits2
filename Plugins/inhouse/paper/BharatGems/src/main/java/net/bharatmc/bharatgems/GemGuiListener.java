package net.bharatmc.bharatgems;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.inventory.InventoryView;

/**
 * Completely seals the /gems preview GUI against all item extraction and inventory manipulation exploits,
 * including shift-clicking, number-key hotbar swapping, off-hand swap keys, dragging, and double-click collection.
 */
public class GemGuiListener implements Listener {

    private final BharatGems plugin;

    public GemGuiListener(BharatGems plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = false)
    public void onInventoryClick(InventoryClickEvent event) {
        InventoryView view = event.getView();
        if (!(view.getTopInventory().getHolder() instanceof GemPreviewGUI.GemGuiHolder)) {
            return;
        }

        // Unconditionally cancel any click action inside or interacting with the Gem Preview GUI
        event.setCancelled(true);

        if (event.getWhoClicked() instanceof Player player) {
            // Check if clicking in the top inventory on the close button
            if (event.getClickedInventory() != null && event.getClickedInventory().getHolder() instanceof GemPreviewGUI.GemGuiHolder) {
                int clickedSlot = event.getSlot();
                GemManager gm = plugin.getGemManager();
                if (gm.isCloseButtonEnabled() && clickedSlot == gm.getCloseButtonSlot()) {
                    player.closeInventory();
                }
            }
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = false)
    public void onInventoryDrag(InventoryDragEvent event) {
        InventoryView view = event.getView();
        if (view.getTopInventory().getHolder() instanceof GemPreviewGUI.GemGuiHolder) {
            // Unconditionally cancel all drag actions while the preview GUI is open
            event.setCancelled(true);
        }
    }
}
