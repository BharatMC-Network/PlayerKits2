package com.sryel.bharatcore.gui;

import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.InventoryHolder;

public interface BaseMenu extends InventoryHolder {
    void onClick(InventoryClickEvent event);
}
