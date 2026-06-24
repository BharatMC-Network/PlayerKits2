package com.sryel.bmcorders.gui;

import com.sryel.bmcorders.BMCOrders;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

public abstract class BaseMenu implements InventoryHolder {

    protected final BMCOrders plugin;
    protected Inventory inventory;

    public BaseMenu(BMCOrders plugin) {
        this.plugin = plugin;
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }

    public abstract void handleClick(InventoryClickEvent event);
}
