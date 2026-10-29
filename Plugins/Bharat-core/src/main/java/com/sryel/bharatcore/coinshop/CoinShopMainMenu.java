package com.sryel.bharatcore.coinshop;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.gui.BaseMenu;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.ItemBuilder;
import com.sryel.bharatcore.utils.SchedulerUtil;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.NamespacedKey;
import org.bukkit.persistence.PersistentDataType;

import java.util.ArrayList;
import java.util.List;

/**
 * Main coinshop hub — shows one button per enabled category.
 * Config-driven via menus/coinshop.yml → main-menu.categories
 */
public class CoinShopMainMenu implements BaseMenu {

    private final Player player;
    private final YamlConfiguration cfg;
    private Inventory inventory;
    private final List<CoinShopCategory> categories;
    private final NamespacedKey KEY_CAT_ID;

    public CoinShopMainMenu(Player player) {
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
            if (!cfg.getBoolean("categories." + id + ".enabled", true)) continue;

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
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(player.getUniqueId())) {
            openBedrockForm();
            return;
        }

        int size = cfg.getInt("main-menu.size", 27);
        String titleRaw = cfg.getString("main-menu.title", "<dark_gray>✦ Coinshop");
        this.inventory = Bukkit.createInventory(this, size, CC.parseMixed(titleRaw));

        // Glass filler
        ItemStack glass = new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE).name(" ").build();
        for (int s : cfg.getIntegerList("main-menu.filler-slots")) {
            if (s >= 0 && s < size) inventory.setItem(s, glass);
        }

        // Coin balance display
        int balSlot = cfg.getInt("main-menu.balance-slot", -1);
        if (balSlot >= 0 && balSlot < size) {
            String balStr = "0";
            if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
                String parsed = PlaceholderAPI.setPlaceholders(player, "%bmc_coins%");
                if (!parsed.equals("%bmc_coins%")) {
                    balStr = parsed;
                }
            }
            inventory.setItem(balSlot, new ItemBuilder(Material.SUNFLOWER)
                .name("<#FFD300>BMC Coins Balance")
                .lore("<gray>Balance: <warning>" + balStr + " Coins",
                      "",
                      "<#FFD300><bold>WALLET TOP-UP INFO",
                      "<gray>Want more Coins? Purchase them on our website:",
                      "<warning>➜ store.bharatmc.net",
                      "",
                      "<gray>Choose the <white>Coins Topup <gray>section in store",
                      "<gray>to instantly add coins to your in-game wallet!",
                      "",
                      "<warning>Click this item to get the store link in chat!").build());
        }

        // Category buttons
        for (CoinShopCategory cat : categories) {
            int slot = cfg.getInt("categories." + cat.id() + ".slot", -1);
            if (slot < 0 || slot >= size) continue;

            Material mat = Material.matchMaterial(cat.material().toUpperCase());
            if (mat == null) mat = Material.CHEST;

            inventory.setItem(slot, new ItemBuilder(mat)
                .name(cat.name())
                .lore(cat.lore())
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
        int slot = event.getSlot();
        if (slot == cfg.getInt("main-menu.balance-slot", -1)) {
            player.closeInventory();
            CC.send(player, "");
            CC.send(player, "<#FFD300><bold>✦ BHARATMC COINS TOP-UP ✦");
            CC.send(player, "<gray>Visit our official store to buy BMC Coins instantly:");
            CC.send(player, "<warning><click:open_url:'https://store.bharatmc.net'><u>store.bharatmc.net</u></click>");
            CC.send(player, "");
            player.playSound(player.getLocation(), org.bukkit.Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1f, 1f);
            return;
        }

        ItemStack clicked = event.getCurrentItem();
        if (clicked == null || !clicked.hasItemMeta()) return;

        String catId = clicked.getItemMeta().getPersistentDataContainer()
            .get(KEY_CAT_ID, PersistentDataType.STRING);
        if (catId == null) return;

        CoinShopCategory cat = categories.stream()
            .filter(c -> c.id().equals(catId))
            .findFirst().orElse(null);
        if (cat == null) return;

        SchedulerUtil.runSync(() -> new CoinShopMenu(player, cat, 1).open());
    }

    private void openBedrockForm() {
        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title(CC.toBedrock("Coinshop"));

        String balStr = "0";
        if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
            String parsed = PlaceholderAPI.setPlaceholders(player, "%bmc_coins%");
            if (!parsed.equals("%bmc_coins%")) {
                balStr = parsed;
            }
        }
        
        form.content(CC.toBedrock("Balance: " + balStr + " Coins\n\nSelect a category to browse items:"));
        
        form.button(CC.toBedrock("<bold><primary>✦ TOP-UP COINS ✦"));

        for (CoinShopCategory cat : categories) {
            form.button(CC.toBedrock(cat.name()));
        }

        form.validResultHandler((f, response) -> {
            int index = response.clickedButtonId();
            if (index == 0) {
                // Top-up clicked
                SchedulerUtil.runEntityTask(player, () -> {
                    CC.send(player, "");
                    CC.send(player, "<#FFD300><bold>✦ BHARATMC COINS TOP-UP ✦");
                    CC.send(player, "<gray>Visit our official store to buy BMC Coins instantly:");
                    CC.send(player, "<warning><click:open_url:'https://store.bharatmc.net'><u>store.bharatmc.net</u></click>");
                    CC.send(player, "");
                    player.playSound(player.getLocation(), org.bukkit.Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1f, 1f);
                });
                return;
            }

            CoinShopCategory clickedCat = categories.get(index - 1);
            SchedulerUtil.runEntityTask(player, () -> new CoinShopMenu(player, clickedCat, 1).open());
        });

        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(player, form.build());
    }
}
