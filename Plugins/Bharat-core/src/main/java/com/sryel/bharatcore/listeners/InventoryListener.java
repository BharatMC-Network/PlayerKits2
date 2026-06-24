package com.sryel.bharatcore.listeners;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.gui.InvSeeMenu;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityPickupItemEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.Map;

public class InventoryListener implements Listener {

    private final BharatCore plugin;

    public InventoryListener(BharatCore plugin) {
        this.plugin = plugin;
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  Virtual Station — Item Return on Close
    //
    //  When a player closes a virtual crafting station (anvil, grindstone, etc.)
    //  with items still in the INPUT slots, Bukkit does NOT return them — they
    //  vanish because there is no backing block.
    //
    //  This handler returns every non-null item from the input slots back to
    //  the player. If their inventory is full the items are dropped at their feet.
    //
    //  Slot layout per type:
    //    ANVIL       → input: 0,1  | output: 2
    //    GRINDSTONE  → input: 0,1  | output: 2
    //    STONECUTTER → input: 0    | output: 1
    //    CARTOGRAPHY → input: 0,1  | output: 2
    //    LOOM        → input: 0,1,2| output: 3
    //    SMITHING    → input: 0,1,2| output: 3
    //    ENCHANTING  → input: 0,1  | no real output slot
    // ──────────────────────────────────────────────────────────────────────────
    @EventHandler(priority = EventPriority.MONITOR)
    public void onInventoryClose(InventoryCloseEvent event) {
        if (!(event.getPlayer() instanceof Player p)) return;

        Inventory inv = event.getInventory();
        InventoryType type = inv.getType();

        // Only handle virtual inventories to avoid interfering with physical blocks
        // We mark virtual inventories with their specific inventory reference in PerkCommands
        if (!p.hasMetadata("bharatcore_virtual_inv")) {
            return;
        }
        Object storedInv = p.getMetadata("bharatcore_virtual_inv").get(0).value();
        p.removeMetadata("bharatcore_virtual_inv", plugin);

        if (inv != storedInv) {
            return;
        }

        int[] inputSlots = switch (type) {
            case ANVIL       -> new int[]{0, 1};
            case GRINDSTONE  -> new int[]{0, 1};
            case STONECUTTER -> new int[]{0};
            case CARTOGRAPHY -> new int[]{0, 1};
            case LOOM        -> new int[]{0, 1, 2};
            case SMITHING    -> new int[]{0, 1, 2};
            case ENCHANTING  -> new int[]{0, 1};
            case WORKBENCH   -> new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9};
            default -> null;
        };

        if (inputSlots == null) return;

        for (int slot : inputSlots) {
            ItemStack item = inv.getItem(slot);
            if (item == null || item.getType().isAir()) continue;

            // Return to player inventory; drop at feet if full
            Map<Integer, ItemStack> leftover = p.getInventory().addItem(item.clone());
            if (!leftover.isEmpty()) {
                leftover.values().forEach(drop ->
                    p.getWorld().dropItemNaturally(p.getLocation(), drop)
                );
            }

            inv.setItem(slot, null); // Clear the slot so item isn't duped
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPickup(EntityPickupItemEvent event) {
        if (event.getEntity() instanceof Player player) {
            if (InvSeeMenu.isBeingViewed(player.getUniqueId())) {
                InvSeeMenu.updateFor(player.getUniqueId());
            }
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onDrop(PlayerDropItemEvent event) {
        if (InvSeeMenu.isBeingViewed(event.getPlayer().getUniqueId())) {
            InvSeeMenu.updateFor(event.getPlayer().getUniqueId());
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onClick(InventoryClickEvent event) {
        if (event.getWhoClicked() instanceof Player player) {
            if (InvSeeMenu.isBeingViewed(player.getUniqueId())) {
                InvSeeMenu.updateFor(player.getUniqueId());
            }
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onDrag(InventoryDragEvent event) {
        if (event.getWhoClicked() instanceof Player player) {
            if (InvSeeMenu.isBeingViewed(player.getUniqueId())) {
                InvSeeMenu.updateFor(player.getUniqueId());
            }
        }
    }
}

