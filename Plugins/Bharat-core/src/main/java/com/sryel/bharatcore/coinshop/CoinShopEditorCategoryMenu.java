package com.sryel.bharatcore.coinshop;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.gui.BaseMenu;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.ItemBuilder;
import com.sryel.bharatcore.utils.SchedulerUtil;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;

import java.util.ArrayList;
import java.util.List;

public class CoinShopEditorCategoryMenu implements BaseMenu {

    private static final int[] CONTENT_SLOTS = {
        10, 11, 12, 13, 14, 15, 16,
        19, 20, 21, 22, 23, 24, 25,
        28, 29, 30, 31, 32, 33, 34,
        37, 38, 39, 40, 41, 42, 43
    };
    private static final int ITEMS_PER_PAGE = CONTENT_SLOTS.length;
    private static final int SLOT_PREV   = 47;
    private static final int SLOT_RETURN = 49;
    private static final int SLOT_NEXT   = 51;

    private final Player player;
    private final String categoryId;
    private int page;
    private final List<CoinShopItem> items;
    private Inventory inventory;
    private final NamespacedKey KEY_ITEM_ID;

    public CoinShopEditorCategoryMenu(Player player, String categoryId, int page) {
        this.player = player;
        this.categoryId = categoryId;
        this.page = page;
        this.KEY_ITEM_ID = new NamespacedKey(BharatCore.getInstance(), "cs_edit_item_id");
        this.items = loadItems();
    }

    private List<CoinShopItem> loadItems() {
        List<CoinShopItem> out = new ArrayList<>();
        YamlConfiguration shopCfg = BharatCore.getInstance().getConfigManager().coinShopMenuConfig;
        ConfigurationSection sec = shopCfg.getConfigurationSection("categories." + categoryId + ".items");
        if (sec == null) return out;

        for (String id : sec.getKeys(false)) {
            ConfigurationSection node = sec.getConfigurationSection(id);
            if (node == null) continue;

            String name  = node.getString("name", id);
            String mat   = node.getString("material", "CHEST");
            String perm  = node.getString("permission", "");
            int    price = node.getInt("price", 1000);
            List<String> desc = node.getStringList("lore");
            List<String> cmds = node.getStringList("commands");
            ItemStack itemStack = node.getItemStack("itemStack");

            out.add(new CoinShopItem(id, name, mat, perm, price, desc, cmds, itemStack));
        }
        return out;
    }

    public void open() {
        int totalPages = Math.max(1, (int) Math.ceil((double) items.size() / ITEMS_PER_PAGE));
        if (page < 1) page = 1;
        if (page > totalPages) page = totalPages;

        this.inventory = Bukkit.createInventory(this, 54, CC.parseMixed("<dark_red><bold>EDITOR: <dark_gray>" + categoryId));

        ItemStack glass = new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE).name(" ").build();
        for (int r = 0; r < 6; r++) {
            for (int c = 0; c < 9; c++) {
                int slot = r * 9 + c;
                if (r == 0 || r == 5 || c == 0 || c == 8) inventory.setItem(slot, glass);
            }
        }

        inventory.setItem(SLOT_RETURN, new ItemBuilder(Material.BARRIER)
            .name("<#FF2424><bold>RETURN").lore("<gray>Back to categories").build());

        if (page > 1)
            inventory.setItem(SLOT_PREV, new ItemBuilder(Material.ARROW).name("<warning>◀ Previous").build());
        if (page < totalPages)
            inventory.setItem(SLOT_NEXT, new ItemBuilder(Material.ARROW).name("<success>Next ▶").build());

        int start = (page - 1) * ITEMS_PER_PAGE;
        for (int i = 0; i < ITEMS_PER_PAGE; i++) {
            int idx = start + i;
            if (idx >= items.size()) break;

            CoinShopItem ci = items.get(idx);
            ItemBuilder builder;
            if (ci.itemStack() != null) {
                builder = new ItemBuilder(ci.itemStack());
                builder.name(ci.name());
            } else {
                Material mat = Material.matchMaterial(ci.material().toUpperCase());
                if (mat == null) mat = Material.CHEST;
                builder = new ItemBuilder(mat).name(ci.name());
            }

            builder.lore("<gray>Price: <primary>" + ci.price(), "", "<warning>‣ Click to edit");
            builder.persistentData("cs_edit_item_id", PersistentDataType.STRING, ci.id());
            inventory.setItem(CONTENT_SLOTS[i], builder.build());
        }

        player.openInventory(inventory);
    }

    @Override
    public Inventory getInventory() { return inventory; }

    @Override
    public void onClick(InventoryClickEvent event) {
        event.setCancelled(true);
        int slot = event.getSlot();

        if (slot == SLOT_RETURN) {
            SchedulerUtil.runSync(() -> new CoinShopEditorMainMenu(player).open());
            return;
        }
        if (slot == SLOT_PREV && page > 1) {
            SchedulerUtil.runSync(() -> new CoinShopEditorCategoryMenu(player, categoryId, page - 1).open());
            return;
        }
        if (slot == SLOT_NEXT) {
            SchedulerUtil.runSync(() -> new CoinShopEditorCategoryMenu(player, categoryId, page + 1).open());
            return;
        }

        ItemStack clicked = event.getCurrentItem();
        if (clicked == null || !clicked.hasItemMeta()) return;

        String itemId = clicked.getItemMeta().getPersistentDataContainer().get(KEY_ITEM_ID, PersistentDataType.STRING);
        if (itemId == null) return;

        SchedulerUtil.runSync(() -> new CoinShopEditorItemMenu(player, categoryId, itemId).open());
    }
}
