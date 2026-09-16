package com.sryel.bharatcore.coinshop;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.gui.BaseMenu;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.ItemBuilder;
import com.sryel.bharatcore.utils.SchedulerUtil;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;

import java.io.File;
import java.io.IOException;

public class CoinShopEditorItemMenu implements BaseMenu {

    private final Player player;
    private final String categoryId;
    private final String itemId;
    private Inventory inventory;

    private static final int SLOT_LORE = 11;
    private static final int SLOT_PRICE = 13;
    private static final int SLOT_DELETE = 15;
    private static final int SLOT_RETURN = 22;

    public CoinShopEditorItemMenu(Player player, String categoryId, String itemId) {
        this.player = player;
        this.categoryId = categoryId;
        this.itemId = itemId;
    }

    public void open() {
        this.inventory = Bukkit.createInventory(this, 27, CC.parseMixed("<dark_red><bold>EDIT: <dark_gray>" + itemId));

        inventory.setItem(SLOT_LORE, new ItemBuilder(Material.WRITABLE_BOOK)
            .name("<warning><bold>Edit Lore")
            .lore("<gray>Click to enter lore editor mode in chat.")
            .build());

        inventory.setItem(SLOT_PRICE, new ItemBuilder(Material.GOLD_INGOT)
            .name("<primary><bold>Edit Price")
            .lore("<gray>Click to change the price in chat.")
            .build());

        inventory.setItem(SLOT_DELETE, new ItemBuilder(Material.BARRIER)
            .name("<error><bold>Delete Item")
            .lore("<gray>Click to permanently delete this item.")
            .build());

        inventory.setItem(SLOT_RETURN, new ItemBuilder(Material.ARROW)
            .name("<gray>Return")
            .build());

        player.openInventory(inventory);
    }

    @Override
    public Inventory getInventory() { return inventory; }

    @Override
    public void onClick(InventoryClickEvent event) {
        event.setCancelled(true);
        int slot = event.getSlot();

        if (slot == SLOT_RETURN) {
            SchedulerUtil.runSync(() -> new CoinShopEditorCategoryMenu(player, categoryId, 1).open());
            return;
        }
        
        if (slot == SLOT_LORE) {
            player.closeInventory();
            ChatPromptManager.startLoreEdit(player, categoryId, itemId);
            return;
        }

        if (slot == SLOT_PRICE) {
            player.closeInventory();
            ChatPromptManager.startPriceEdit(player, categoryId, itemId);
            return;
        }

        if (slot == SLOT_DELETE) {
            YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().coinShopMenuConfig;
            cfg.set("categories." + categoryId + ".items." + itemId, null);
            try {
                cfg.save(new File(BharatCore.getInstance().getDataFolder(), "coinshop/coinshop.yml"));
            } catch (IOException e) {
                e.printStackTrace();
            }
            BharatCore.getInstance().getConfigManager().reload();
            CC.send(player, "<success>✔ <white>Item deleted.");
            SchedulerUtil.runSync(() -> new CoinShopEditorCategoryMenu(player, categoryId, 1).open());
        }
    }
}
