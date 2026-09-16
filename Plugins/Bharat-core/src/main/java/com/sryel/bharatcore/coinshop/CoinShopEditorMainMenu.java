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

public class CoinShopEditorMainMenu implements BaseMenu {

    private final Player player;
    private final YamlConfiguration cfg;
    private Inventory inventory;
    private final List<CoinShopCategory> categories;
    private final NamespacedKey KEY_CAT_ID;

    public CoinShopEditorMainMenu(Player player) {
        this.player = player;
        this.cfg = BharatCore.getInstance().getConfigManager().coinShopMenuConfig;
        this.KEY_CAT_ID = new NamespacedKey(BharatCore.getInstance(), "cs_cat_id");
        this.categories = loadCategories();
    }

    private List<CoinShopCategory> loadCategories() {
        List<CoinShopCategory> result = new ArrayList<>();
        ConfigurationSection catsSec = cfg.getConfigurationSection("categories");
        if (catsSec == null) return result;

        for (String id : catsSec.getKeys(false)) {
            String title   = cfg.getString("categories." + id + ".title", "<dark_gray>Coinshop | " + id);
            String name    = cfg.getString("categories." + id + ".name", id);
            String mat     = cfg.getString("categories." + id + ".material", "CHEST");
            int    defPrice = cfg.getInt("categories." + id + ".default-price", 600);
            List<String> lore = cfg.getStringList("categories." + id + ".lore");
            result.add(new CoinShopCategory(id, title, name, mat, defPrice, lore));
        }
        return result;
    }

    public void open() {
        int size = cfg.getInt("main-menu.size", 27);
        this.inventory = Bukkit.createInventory(this, size, CC.parseMixed("<dark_red><bold>EDITOR: <dark_gray>Coinshop"));

        for (CoinShopCategory cat : categories) {
            int slot = cfg.getInt("categories." + cat.id() + ".slot", -1);
            if (slot < 0 || slot >= size) continue;

            Material mat = Material.matchMaterial(cat.material().toUpperCase());
            if (mat == null) mat = Material.CHEST;

            inventory.setItem(slot, new ItemBuilder(mat)
                .name(cat.name())
                .lore("<gray>Category ID: <warning>" + cat.id(), "", "<warning>‣ Click to edit items")
                .persistentData("cs_cat_id", PersistentDataType.STRING, cat.id())
                .build());
        }
        player.openInventory(inventory);
    }

    @Override
    public Inventory getInventory() { return inventory; }

    @Override
    public void onClick(InventoryClickEvent event) {
        event.setCancelled(true);
        ItemStack clicked = event.getCurrentItem();
        if (clicked == null || !clicked.hasItemMeta()) return;

        String catId = clicked.getItemMeta().getPersistentDataContainer().get(KEY_CAT_ID, PersistentDataType.STRING);
        if (catId == null) return;

        SchedulerUtil.runSync(() -> new CoinShopEditorCategoryMenu(player, catId, 1).open());
    }
}
