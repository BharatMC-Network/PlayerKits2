package net.bharatmc.bmctools.listeners;

import net.bharatmc.bmctools.BMCToolsPlugin;
import net.bharatmc.bmctools.items.CustomItemService;
import net.bharatmc.bmctools.tracking.ExpirationTracker;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.EntityPickupItemEvent;
import org.bukkit.event.entity.ItemSpawnEvent;
import org.bukkit.event.hanging.HangingPlaceEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.InventoryMoveItemEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.player.PlayerAnimationEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;

public final class ExpirationListener implements Listener {
    private final BMCToolsPlugin plugin;
    private final CustomItemService itemService;
    private final ExpirationTracker tracker;

    public ExpirationListener(BMCToolsPlugin plugin, CustomItemService itemService, ExpirationTracker tracker) {
        this.plugin = plugin;
        this.itemService = itemService;
        this.tracker = tracker;
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onJoin(PlayerJoinEvent event) {
        tracker.scanPlayer(event.getPlayer());
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onInventoryOpen(InventoryOpenEvent event) {
        if (event.getPlayer() instanceof Player) {
            tracker.scanInventory((Player) event.getPlayer(), event.getInventory());
            tracker.scanPlayer((Player) event.getPlayer());
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onInventoryClick(InventoryClickEvent event) {
        boolean removed = false;
        if (event.getWhoClicked() instanceof Player) {
            Player player = (Player) event.getWhoClicked();
            if (event.getClickedInventory() != null && event.getSlot() >= 0) {
                removed |= tracker.validateStack(player, event.getClickedInventory(), event.getSlot());
            }
            removed |= tracker.validateCursor(player, event.getCursor());
            tracker.scanInventory(player, event.getView().getTopInventory());
            tracker.scanInventory(player, event.getView().getBottomInventory());
        } else {
            removed |= itemService.isExpired(event.getCurrentItem());
            removed |= itemService.isExpired(event.getCursor());
        }

        if (itemService.isExpired(event.getCurrentItem())) {
            event.setCurrentItem(null);
            removed = true;
        }
        if (itemService.isExpired(event.getCursor())) {
            event.setCursor(null);
            removed = true;
        }
        if (removed) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onInventoryDrag(InventoryDragEvent event) {
        if (event.getWhoClicked() instanceof Player) {
            Player player = (Player) event.getWhoClicked();
            tracker.scanInventory(player, event.getView().getTopInventory());
            tracker.scanInventory(player, event.getView().getBottomInventory());
            if (tracker.validateCursor(player, event.getOldCursor()) || tracker.validateCursor(player, event.getCursor())) {
                event.setCancelled(true);
                event.setCursor(null);
            }
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onInventoryMove(InventoryMoveItemEvent event) {
        if (itemService.isExpired(event.getItem())) {
            event.setCancelled(true);
            event.getSource().removeItem(event.getItem());
            return;
        }
        itemService.refreshLore(event.getItem());
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onItemSpawn(ItemSpawnEvent event) {
        tracker.scanDroppedItem(event.getEntity());
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onDrop(PlayerDropItemEvent event) {
        Item dropped = event.getItemDrop();
        if (itemService.isExpired(dropped.getItemStack())) {
            event.setCancelled(true);
            dropped.remove();
            itemService.expireEffects(event.getPlayer());
            return;
        }
        tracker.scanDroppedItem(dropped);
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onPickup(EntityPickupItemEvent event) {
        if (itemService.isExpired(event.getItem().getItemStack())) {
            event.setCancelled(true);
            event.getItem().remove();
            if (event.getEntity() instanceof Player) {
                itemService.expireEffects((Player) event.getEntity());
            }
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onHangingPlace(HangingPlaceEvent event) {
        Player player = event.getPlayer();
        if (player == null) {
            return;
        }
        ItemStack hand = player.getInventory().getItemInMainHand();
        if (itemService.consumeIfExpired(player, hand)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onInteractEntity(PlayerInteractEntityEvent event) {
        if (event.getHand() != EquipmentSlot.HAND) {
            return;
        }
        Player player = event.getPlayer();
        ItemStack hand = player.getInventory().getItemInMainHand();
        if (itemService.consumeIfExpired(player, hand)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onHeld(PlayerItemHeldEvent event) {
        Player player = event.getPlayer();
        tracker.scanPlayer(player);
        ItemStack item = player.getInventory().getItem(event.getNewSlot());
        if (itemService.consumeIfExpired(player, item)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onAnimation(PlayerAnimationEvent event) {
        itemService.consumeIfExpired(event.getPlayer(), event.getPlayer().getInventory().getItemInMainHand());
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onInteract(PlayerInteractEvent event) {
        if (event.getHand() != null && event.getHand() != EquipmentSlot.HAND) {
            return;
        }
        Action action = event.getAction();
        if (action == Action.PHYSICAL) {
            return;
        }
        Player player = event.getPlayer();
        if (itemService.consumeIfExpired(player, event.getItem())) {
            event.setCancelled(true);
        }
    }
}
