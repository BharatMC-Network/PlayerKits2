package com.sryel.bmcorders.listeners;

import com.sryel.bmcorders.BMCOrders;
import com.sryel.bmcorders.gui.BaseMenu;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;

import java.util.Map;

public class MenuListener implements Listener {

    private final BMCOrders plugin;

    public MenuListener(BMCOrders plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        InventoryHolder holder = event.getInventory().getHolder();
        if (!(holder instanceof BaseMenu menu)) return;

        // Always cancel — no item movement allowed
        event.setCancelled(true);

        // Ultimate Safety: If player is holding something on cursor, return it to inventory or drop it
        if (event.getCursor() != null && !event.getCursor().getType().isAir()) {
            ItemStack cursor = event.getCursor().clone();
            event.getView().setCursor(null);
            // Try to put it back in inventory, if full, drop it
            Map<Integer, ItemStack> leftover = event.getWhoClicked().getInventory().addItem(cursor);
            if (!leftover.isEmpty()) {
                for (ItemStack item : leftover.values()) {
                    event.getWhoClicked().getWorld().dropItemNaturally(event.getWhoClicked().getLocation(), item);
                }
            }
        }

        menu.handleClick(event);
    }

    @EventHandler
    public void onInventoryDrag(InventoryDragEvent event) {
        InventoryHolder holder = event.getInventory().getHolder();
        if (holder instanceof BaseMenu) {
            event.setCancelled(true);
        }
    }
}
