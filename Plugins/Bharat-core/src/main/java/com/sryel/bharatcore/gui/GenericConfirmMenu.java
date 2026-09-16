package com.sryel.bharatcore.gui;

import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;

public class GenericConfirmMenu implements BaseMenu {

    private final Inventory inventory;
    private final Player owner;
    private final Runnable onConfirm;
    private final Runnable onCancel;

    public GenericConfirmMenu(Player owner, String title, Runnable onConfirm, Runnable onCancel) {
        this.owner = owner;
        this.onConfirm = onConfirm;
        this.onCancel = onCancel;
        this.inventory = Bukkit.createInventory(this, 27, CC.parseMM("<dark_gray>" + title));
        
        inventory.setItem(11, new ItemBuilder(Material.RED_STAINED_GLASS_PANE).name("<error>CANCEL").build());
        inventory.setItem(15, new ItemBuilder(Material.LIME_STAINED_GLASS_PANE).name("<success>CONFIRM").build());
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }

    @Override
    public void onClick(InventoryClickEvent event) {
        int slot = event.getSlot();
        if (slot == 11) {
            owner.closeInventory();
            if (onCancel != null) onCancel.run();
        } else if (slot == 15) {
            owner.closeInventory();
            if (onConfirm != null) onConfirm.run();
        }
    }
}
