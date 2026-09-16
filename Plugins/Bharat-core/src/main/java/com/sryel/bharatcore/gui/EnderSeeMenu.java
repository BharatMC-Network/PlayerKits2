package com.sryel.bharatcore.gui;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.model.PlayerProfile;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.ItemSerializer;
import com.sryel.bharatcore.utils.SchedulerUtil;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;

import java.util.UUID;

public class EnderSeeMenu implements BaseMenu {

    private final Player staff;
    private final UUID targetUuid;
    private final String targetName;
    private final Inventory inventory;
    private final boolean canEdit;
    private final boolean isTargetOnline;

    public EnderSeeMenu(Player staff, UUID targetUuid, String targetName) {
        this.staff = staff;
        this.targetUuid = targetUuid;
        this.targetName = targetName;
        this.canEdit = staff.hasPermission("bharatcore.endersee.edit");
        
        Player targetPlayer = Bukkit.getPlayer(targetUuid);
        this.isTargetOnline = targetPlayer != null;

        String status = isTargetOnline ? "<success>●" : "<error>○";
        String title = "<dark_gray>Ender: <secondary>" + targetName + " " + status;
        this.inventory = Bukkit.createInventory(this, 27, CC.parseMixed(title));
        
        load();
    }

    private void load() {
        if (isTargetOnline) {
            Player target = Bukkit.getPlayer(targetUuid);
            if (target != null) {
                for (int i = 0; i < 27; i++) {
                    inventory.setItem(i, target.getEnderChest().getItem(i));
                }
            }
        } else {
            PlayerProfile profile = BharatCore.getInstance().getProfileManager().getProfile(targetUuid);
            if (profile != null) {
                ItemSerializer.base64ToInventory(profile.getEnderchestData(), inventory);
            }
        }
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }

    @Override
    public void onClick(InventoryClickEvent event) {
        if (!canEdit) {
            event.setCancelled(true);
            return;
        }

        SchedulerUtil.runSync(this::sync);
    }

    private void sync() {
        if (isTargetOnline) {
            Player target = Bukkit.getPlayer(targetUuid);
            if (target != null) {
                for (int i = 0; i < 27; i++) {
                    target.getEnderChest().setItem(i, inventory.getItem(i));
                }
            }
        } else {
            PlayerProfile profile = BharatCore.getInstance().getProfileManager().getProfile(targetUuid);
            if (profile != null) {
                profile.setEnderchestData(ItemSerializer.inventoryToBase64(inventory));
            }
        }
    }

    public void handleClose(InventoryCloseEvent event) {
        if (!isTargetOnline) {
            PlayerProfile profile = BharatCore.getInstance().getProfileManager().getProfile(targetUuid);
            if (profile != null) {
                BharatCore.getInstance().getProfileManager().saveProfile(profile);
            }
        }
    }

    public void open() {
        staff.openInventory(inventory);
    }
}
