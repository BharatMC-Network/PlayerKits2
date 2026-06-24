package net.bharatmc.bmctools.tracking;

import net.bharatmc.bmctools.BMCToolsPlugin;
import net.bharatmc.bmctools.items.CustomItemService;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import io.papermc.paper.threadedregions.scheduler.ScheduledTask;

public final class ExpirationTracker {
    private final BMCToolsPlugin plugin;
    private final CustomItemService itemService;
    private ScheduledTask playerTask;
    private ScheduledTask groundTask;

    public ExpirationTracker(BMCToolsPlugin plugin, CustomItemService itemService) {
        this.plugin = plugin;
        this.itemService = itemService;
    }

    public void start() {
        stop();
        long playerInterval = Math.max(10L, plugin.getConfig().getLong("Settings.Player_Scan_Interval_Ticks", 20L));
        long groundInterval = Math.max(20L, plugin.getConfig().getLong("Settings.Ground_Item_Scan_Interval_Ticks", 100L));

        // Folia safety: the global scheduler only dispatches work. Player inventories are touched
        // from each player's entity scheduler, and dropped items are touched from each item entity's
        // scheduler. No BukkitScheduler/BukkitRunnable is used anywhere in this tracker.
        playerTask = Bukkit.getGlobalRegionScheduler().runAtFixedRate(plugin, task -> {
            for (Player player : Bukkit.getOnlinePlayers()) {
                player.getScheduler().run(plugin, ignored -> scanPlayer(player), null);
            }
        }, playerInterval, playerInterval);

        groundTask = Bukkit.getGlobalRegionScheduler().runAtFixedRate(plugin, task -> scanDroppedItems(), groundInterval, groundInterval);
    }

    public void stop() {
        if (playerTask != null) {
            playerTask.cancel();
            playerTask = null;
        }
        if (groundTask != null) {
            groundTask.cancel();
            groundTask = null;
        }
    }

    public boolean validateStack(Player viewer, Inventory inventory, int slot) {
        if (inventory == null || slot < 0 || slot >= inventory.getSize()) {
            return false;
        }
        ItemStack stack = inventory.getItem(slot);
        if (!itemService.isCustomTool(stack)) {
            return false;
        }
        if (itemService.isExpired(stack)) {
            inventory.setItem(slot, null);
            if (viewer != null) {
                itemService.expireEffects(viewer);
            }
            return true;
        }
        itemService.refreshLore(stack);
        inventory.setItem(slot, stack);
        return false;
    }

    public boolean validateCursor(Player viewer, ItemStack stack) {
        if (!itemService.isCustomTool(stack)) {
            return false;
        }
        if (itemService.isExpired(stack)) {
            if (viewer != null) {
                itemService.expireEffects(viewer);
            }
            return true;
        }
        itemService.refreshLore(stack);
        return false;
    }

    public void scanInventory(Player viewer, Inventory inventory) {
        if (inventory == null) {
            return;
        }
        for (int slot = 0; slot < inventory.getSize(); slot++) {
            validateStack(viewer, inventory, slot);
        }
    }

    public void scanPlayer(Player player) {
        scanInventory(player, player.getInventory());
        scanInventory(player, player.getEnderChest());
        Inventory top = player.getOpenInventory() == null ? null : player.getOpenInventory().getTopInventory();
        if (top != null) {
            scanInventory(player, top);
        }

        ItemStack offhand = player.getInventory().getItemInOffHand();
        if (itemService.isExpired(offhand)) {
            player.getInventory().setItemInOffHand(null);
            itemService.expireEffects(player);
        } else {
            itemService.refreshLore(offhand);
        }
    }

    public void scanDroppedItem(Item item) {
        if (item == null || item.isDead()) {
            return;
        }
        ItemStack stack = item.getItemStack();
        if (!itemService.isCustomTool(stack)) {
            return;
        }
        if (itemService.isExpired(stack)) {
            item.remove();
            return;
        }
        itemService.refreshLore(stack);
        item.setItemStack(stack);
    }

    private void scanDroppedItems() {
        for (World world : Bukkit.getWorlds()) {
            for (Entity entity : world.getEntitiesByClass(Item.class)) {
                Item item = (Item) entity;
                item.getScheduler().run(plugin, ignored -> scanDroppedItem(item), null);
            }
        }
    }
}
