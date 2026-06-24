package com.sryel.bharatcore.gui;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;

public class ConfirmMenu implements BaseMenu {

    private final Inventory inventory;
    private final Player owner;
    private final String homeToConfirm;

    public ConfirmMenu(Player owner, String homeToConfirm) {
        this.owner = owner;
        this.homeToConfirm = homeToConfirm;
        this.inventory = Bukkit.createInventory(this, 27, CC.parseMM("<dark_gray>DELETE HOME " + homeToConfirm));
        
        inventory.setItem(11, new ItemBuilder(Material.RED_STAINED_GLASS_PANE).name("<red>CANCEL").build());
        inventory.setItem(15, new ItemBuilder(Material.LIME_STAINED_GLASS_PANE).name("<green>CONFIRM").build());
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
            com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> {
                owner.openInventory(new HomesMenu(owner, 1).getInventory());
            });
        } else if (slot == 15) {
            owner.closeInventory();
            BharatCore.getInstance().getHomesManager().deleteHome(owner.getUniqueId(), homeToConfirm);
            com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> {
                owner.openInventory(new HomesMenu(owner, 1).getInventory());
            });
        }
    }
}
