package com.sryel.bharatcore.listeners;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.gui.BaseMenu;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

public class MenuListener implements Listener {

    @EventHandler
    public void onClick(InventoryClickEvent event) {
        if (event.getInventory().getHolder() instanceof BaseMenu menu) {
            // Most menus are static selection menus, so we cancel by default.
            // But for InvSee and EnderSee, we want the menu itself to handle cancellation.
            if (!(menu instanceof com.sryel.bharatcore.gui.InvSeeMenu || menu instanceof com.sryel.bharatcore.gui.EnderSeeMenu)) {
                event.setCancelled(true);
            }

            if (event.getClickedInventory() == null) return;
            menu.onClick(event);
        } else if (event.getInventory().getHolder() instanceof com.sryel.bharatcore.utils.TeamGUI.TeamMenuHolder) {
            event.setCancelled(true);
        } else if (event.getInventory().getHolder() instanceof com.sryel.bharatcore.gui.SkillsClaimMenu menu) {
            menu.handleClick(event);
        }
    }

    @EventHandler
    public void onDrag(org.bukkit.event.inventory.InventoryDragEvent event) {
        if (event.getInventory().getHolder() instanceof BaseMenu menu) {
            if (!(menu instanceof com.sryel.bharatcore.gui.InvSeeMenu || menu instanceof com.sryel.bharatcore.gui.EnderSeeMenu)) {
                event.setCancelled(true);
            } else if (menu instanceof com.sryel.bharatcore.gui.InvSeeMenu) {
                if (!event.getWhoClicked().hasPermission("bharatcore.invsee.edit")) event.setCancelled(true);
            } else if (menu instanceof com.sryel.bharatcore.gui.EnderSeeMenu) {
                if (!event.getWhoClicked().hasPermission("bharatcore.endersee.edit")) event.setCancelled(true);
            }
        } else if (event.getInventory().getHolder() instanceof com.sryel.bharatcore.utils.TeamGUI.TeamMenuHolder) {
            event.setCancelled(true);
        } else if (event.getInventory().getHolder() instanceof com.sryel.bharatcore.gui.SkillsClaimMenu) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onClose(org.bukkit.event.inventory.InventoryCloseEvent event) {
        if (event.getInventory().getHolder() instanceof com.sryel.bharatcore.gui.InvSeeMenu menu) {
            menu.handleClose(event);
        } else if (event.getInventory().getHolder() instanceof com.sryel.bharatcore.gui.FreezeMenu) {
            Player p = (Player) event.getPlayer();
            if (BharatCore.getInstance().getFreezeManager().isScreenShareFrozen(p.getUniqueId()) && !BharatCore.getInstance().getFreezeManager().isTempMenuBypass(p.getUniqueId())) {
                com.sryel.bharatcore.utils.SchedulerUtil.runSync(() -> {
                    if (p.isOnline()) {
                        // Prevent infinite loop by checking if they already have it open!
                        if (!(p.getOpenInventory().getTopInventory().getHolder() instanceof com.sryel.bharatcore.gui.FreezeMenu)) {
                            p.openInventory(new com.sryel.bharatcore.gui.FreezeMenu().getInventory());
                        }
                    }
                });
            }
        }
    }

    @EventHandler
    public void onPlayerInteract(org.bukkit.event.player.PlayerInteractEvent event) {
        if (!event.getAction().name().contains("RIGHT_CLICK")) return;
        
        Player player = event.getPlayer();
        org.bukkit.inventory.ItemStack item = event.getItem();
        if (item == null || item.getType() == org.bukkit.Material.AIR) return;
        
        if (item.hasItemMeta() && item.getItemMeta().getPersistentDataContainer() != null) {
            org.bukkit.NamespacedKey key = new org.bukkit.NamespacedKey(BharatCore.getInstance(), "chatcolor_id");
            org.bukkit.persistence.PersistentDataContainer pdc = item.getItemMeta().getPersistentDataContainer();
            
            if (pdc.has(key, org.bukkit.persistence.PersistentDataType.STRING)) {
                String colorId = pdc.get(key, org.bukkit.persistence.PersistentDataType.STRING);
                
                if (BharatCore.getInstance().getChatColorManager().hasUnlocked(player.getUniqueId(), colorId)) {
                    CC.send(player, "<red>You have already claimed this chatcolor.");
                } else {
                    BharatCore.getInstance().getChatColorManager().unlockColor(player.getUniqueId(), colorId);
                    item.setAmount(item.getAmount() - 1); // Consume the token
                    CC.send(player, "<white>You have successfully claimed your new chat color. <gray>(/chatcolor to use...)");
                }
                event.setCancelled(true);
            }
        }
    }
}
