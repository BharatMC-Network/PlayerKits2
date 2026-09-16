package com.sryel.bharatcore.gui;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.model.PlayerProfile;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.ItemBuilder;
import com.sryel.bharatcore.utils.ItemSerializer;
import com.sryel.bharatcore.utils.SchedulerUtil;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class InvSeeMenu implements BaseMenu {

    private static final Map<UUID, InvSeeMenu> activeMenus = new HashMap<>();
    private static final Map<UUID, Integer> viewerCount = new HashMap<>(); // Target UUID -> Number of viewers

    private final Player staff;
    private final UUID targetUuid;
    private final String targetName;
    private final Inventory inventory;
    private final boolean canEdit;
    private final boolean isTargetOnline;

    // Slot mappings
    private static final int HELMET_SLOT = 0;
    private static final int CHESTPLATE_SLOT = 1;
    private static final int LEGGINGS_SLOT = 2;
    private static final int BOOTS_SLOT = 3;
    private static final int OFFHAND_SLOT = 4;

    public InvSeeMenu(Player staff, UUID targetUuid, String targetName) {
        this.staff = staff;
        this.targetUuid = targetUuid;
        this.targetName = targetName;
        this.canEdit = staff.hasPermission("bharatcore.invsee.edit");
        
        Player targetPlayer = Bukkit.getPlayer(targetUuid);
        this.isTargetOnline = targetPlayer != null;

        String status = isTargetOnline ? "<success>●" : "<error>○";
        String title = "<dark_gray>Inspect: <secondary>" + targetName + " " + status;
        this.inventory = Bukkit.createInventory(this, 54, CC.parseMixed(title));
        
        load();
        activeMenus.put(staff.getUniqueId(), this);
        viewerCount.put(targetUuid, viewerCount.getOrDefault(targetUuid, 0) + 1);
    }

    private void load() {
        if (isTargetOnline) {
            updateFromOnline();
        } else {
            updateFromOffline();
        }
    }

    private void updateFromOnline() {
        Player target = Bukkit.getPlayer(targetUuid);
        if (target == null) return;
        PlayerInventory targetInv = target.getInventory();
        
        applyToGui(targetInv.getHelmet(), targetInv.getChestplate(), targetInv.getLeggings(), targetInv.getBoots(), targetInv.getItemInOffHand(), targetInv);
        
        // Stats Item
        ItemStack info = new ItemBuilder(Material.PLAYER_HEAD)
                .name("<secondary><bold>PLAYER STATS <success>(ONLINE)")
                .lore(
                    "<neutral>Health: <error>" + (int) target.getHealth() + "/" + (int) target.getMaxHealth(),
                    "<neutral>Food: <primary>" + target.getFoodLevel() + "/20",
                    "<neutral>Level: <success>" + target.getLevel(),
                    "<neutral>Gamemode: <warning>" + target.getGameMode().name().toLowerCase()
                ).build();
        inventory.setItem(8, info);
    }

    private void updateFromOffline() {
        PlayerProfile profile = BharatCore.getInstance().getProfileManager().getProfile(targetUuid);
        if (profile == null) return;

        // Use a temporary inventory to deserialize
        Inventory tempInv = Bukkit.createInventory(null, 41); // 36 main + 5 extra (armor/offhand)
        ItemSerializer.base64ToInventory(profile.getInventoryData(), tempInv);

        // Armor (Stored at 36-39 in Serializer usually if we serialize the whole PlayerInventory)
        // Actually our Serializer uses inventory.getSize(). PlayerInventory is 41 slots.
        // Slots: 0-35 (main), 36-39 (armor), 40 (offhand)
        
        applyToGui(tempInv.getItem(39), tempInv.getItem(38), tempInv.getItem(37), tempInv.getItem(36), tempInv.getItem(40), tempInv);

        // Stats Item
        ItemStack info = new ItemBuilder(Material.PLAYER_HEAD)
                .name("<secondary><bold>PLAYER STATS <error>(OFFLINE)")
                .lore(
                    "<neutral>Status: <error>Offline",
                    "<neutral>Data: <neutral>Loaded from Database",
                    " ",
                    "<warning>Modifying this inventory will save",
                    "<warning>to the player's profile."
                ).build();
        inventory.setItem(8, info);
    }

    private void applyToGui(ItemStack helmet, ItemStack chest, ItemStack legs, ItemStack boots, ItemStack offhand, Inventory source) {
        // Armor
        // Armor
        inventory.setItem(HELMET_SLOT, helmet);
        inventory.setItem(CHESTPLATE_SLOT, chest);
        inventory.setItem(LEGGINGS_SLOT, legs);
        inventory.setItem(BOOTS_SLOT, boots);
        inventory.setItem(OFFHAND_SLOT, offhand);

        // Fillers
        ItemStack filler = getFiller();
        for (int i = 5; i < 8; i++) inventory.setItem(i, filler);
        for (int i = 45; i < 54; i++) inventory.setItem(i, filler);

        // Main Inventory (9-35)
        for (int i = 9; i < 36; i++) {
            inventory.setItem(i, source.getItem(i));
        }

        // Hotbar (36-44) -> Source (0-8)
        for (int i = 36; i < 45; i++) {
            inventory.setItem(i, source.getItem(i - 36));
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

        // Prevent moving fillers
        if (isFiller(event.getCurrentItem()) || isFiller(event.getCursor())) {
            event.setCancelled(true);
            return;
        }

        // Prevent shift-clicking fillers or into filler slots
        if (event.getAction() == InventoryAction.MOVE_TO_OTHER_INVENTORY) {
            if (event.getClickedInventory() != null && event.getClickedInventory().getHolder() instanceof InvSeeMenu) {
                // Clicking in the GUI, allow it (sync will handle the actual move)
            } else {
                // Clicking in staff inventory, we must be careful
                // Actually, just let sync handle it, but if it lands in a filler slot, it's bad.
                // However, Bukkit will usually try to put it in the first empty slot.
            }
        }

        if (event.getClickedInventory() != null && event.getClickedInventory().getHolder() instanceof InvSeeMenu) {
            int slot = event.getSlot();
            if ((slot > 4 && slot < 9) || slot >= 45) {
                event.setCancelled(true);
                return;
            }
        }

        SchedulerUtil.runSync(this::sync);
    }

    private boolean isFiller(ItemStack item) {
        if (item == null || item.getType() == Material.AIR) return false;
        if (!item.hasItemMeta()) return false;
        return item.getItemMeta().getPersistentDataContainer().has(new org.bukkit.NamespacedKey(BharatCore.getInstance(), "bc_filler"), org.bukkit.persistence.PersistentDataType.BYTE);
    }

    private ItemStack getFiller() {
        return new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE)
                .name(" ")
                .persistentData("bc_filler", org.bukkit.persistence.PersistentDataType.BYTE, (byte) 1)
                .build();
    }

    private void sync() {
        if (isTargetOnline) {
            Player target = Bukkit.getPlayer(targetUuid);
            if (target != null) {
                syncToInventory(target.getInventory());
            }
        } else {
            // Sync to profile
            PlayerProfile profile = BharatCore.getInstance().getProfileManager().getProfile(targetUuid);
            if (profile != null) {
                Inventory tempInv = Bukkit.createInventory(null, 41);
                syncToInventory(tempInv);
                profile.setInventoryData(ItemSerializer.inventoryToBase64(tempInv));
            }
        }
    }

    private void syncToInventory(Inventory inv) {
        if (inv instanceof PlayerInventory pi) {
            pi.setHelmet(inventory.getItem(HELMET_SLOT));
            pi.setChestplate(inventory.getItem(CHESTPLATE_SLOT));
            pi.setLeggings(inventory.getItem(LEGGINGS_SLOT));
            pi.setBoots(inventory.getItem(BOOTS_SLOT));
            pi.setItemInOffHand(inventory.getItem(OFFHAND_SLOT));
            
            for (int i = 9; i < 36; i++) pi.setItem(i, inventory.getItem(i));
            for (int i = 36; i < 45; i++) pi.setItem(i - 36, inventory.getItem(i));
        } else {
            // Virtual 41 slot inventory
            // 0-35 main, 36-39 armor, 40 offhand
            inv.setItem(39, inventory.getItem(HELMET_SLOT));
            inv.setItem(38, inventory.getItem(CHESTPLATE_SLOT));
            inv.setItem(37, inventory.getItem(LEGGINGS_SLOT));
            inv.setItem(36, inventory.getItem(BOOTS_SLOT));
            inv.setItem(40, inventory.getItem(OFFHAND_SLOT));

            for (int i = 9; i < 36; i++) inv.setItem(i, inventory.getItem(i));
            for (int i = 36; i < 45; i++) inv.setItem(i - 36, inventory.getItem(i));
        }
    }

    public void handleClose(InventoryCloseEvent event) {
        activeMenus.remove(staff.getUniqueId());
        
        int count = viewerCount.getOrDefault(targetUuid, 1) - 1;
        if (count <= 0) {
            viewerCount.remove(targetUuid);
            if (!isTargetOnline) {
                // Final save for offline edits when last staff closes
                PlayerProfile profile = BharatCore.getInstance().getProfileManager().getProfile(targetUuid);
                if (profile != null) {
                    BharatCore.getInstance().getProfileManager().saveProfile(profile);
                }
            }
        } else {
            viewerCount.put(targetUuid, count);
        }
    }

    public static void updateAll() {
        activeMenus.values().forEach(menu -> {
            if (menu.isTargetOnline) menu.load();
        });
    }

    public static void updateFor(UUID targetUuid) {
        activeMenus.values().stream()
                .filter(menu -> menu.targetUuid.equals(targetUuid))
                .forEach(InvSeeMenu::load);
    }

    public static boolean isBeingViewed(UUID targetUuid) {
        return viewerCount.containsKey(targetUuid);
    }
}
