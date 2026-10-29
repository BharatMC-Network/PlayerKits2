package com.sryel.bharatcore.bounty.gui;

import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

public class BountyMenuHolder implements InventoryHolder {
    private final MenuType type;
    private final int page;
    private Inventory inventory;

    public BountyMenuHolder(MenuType type, int page) {
        this.type = type;
        this.page = page;
    }

    public MenuType type() {
        return type;
    }

    public int page() {
        return page;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }
}
