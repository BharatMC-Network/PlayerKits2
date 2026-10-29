package com.sryel.bharatcore.gui;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.List;
import java.util.Map;
import com.sryel.bharatcore.manager.ShardShopManager;

public class ShardShopMenu implements BaseMenu {

    private final Inventory inventory;
    private final Player owner;
    private final NamespacedKey itemKey;

    public ShardShopMenu(Player owner) {
        this.owner = owner;
        this.itemKey = new NamespacedKey(BharatCore.getInstance(), "shop_item_id");

        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().shardShopMenuConfig;
        String title = cfg.getString("menu-title", "<#00a4fc>☀ Shards Shop");
        int rows = cfg.getInt("rows", 3) * 9;

        this.inventory = Bukkit.createInventory(this, rows, CC.toLegacy(CC.parseMixed(title)));
        populate();
    }

    private void populate() {
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().shardShopMenuConfig;

        // 1. Filler items
        if (cfg.contains("filler")) {
            ConfigurationSection fillerCfg = cfg.getConfigurationSection("filler");
            if (fillerCfg != null) {
                Material fillerMat = Material.matchMaterial(fillerCfg.getString("material", "BLACK_STAINED_GLASS_PANE"));
                if (fillerMat == null) fillerMat = Material.BLACK_STAINED_GLASS_PANE;
                String fillerName = fillerCfg.getString("name", " ");
                ItemStack fillerItem = new ItemBuilder(fillerMat).name(fillerName).build();
                List<Integer> slots = fillerCfg.getIntegerList("slots");
                for (int slot : slots) {
                    if (slot < inventory.getSize()) {
                        inventory.setItem(slot, fillerItem);
                    }
                }
            }
        }

        // 2. Shop Items from config
        ConfigurationSection itemsSection = cfg.getConfigurationSection("items");
        if (itemsSection != null) {
            for (String key : itemsSection.getKeys(false)) {
                ConfigurationSection itemCfg = itemsSection.getConfigurationSection(key);
                if (itemCfg == null) continue;

                int slot = itemCfg.getInt("slot");
                Material mat = Material.matchMaterial(itemCfg.getString("material", "SPAWNER"));
                if (mat == null) mat = Material.SPAWNER;
                String name = itemCfg.getString("name", key);
                List<String> lore = itemCfg.getStringList("lore");

                ItemStack itemStack = new ItemBuilder(mat)
                        .name(name)
                        .lore(lore.toArray(new String[0]))
                        .build();

                // Add the shop item id to persistent data container
                ItemMeta meta = itemStack.getItemMeta();
                if (meta != null) {
                    meta.getPersistentDataContainer().set(itemKey, PersistentDataType.STRING, key);
                    itemStack.setItemMeta(meta);
                }

                if (slot < inventory.getSize()) {
                    inventory.setItem(slot, itemStack);
                }
            }
        }

        // 3. Current Balance Item
        if (cfg.getBoolean("show-balance-item", true)) {
            double balance = BharatCore.getInstance().getShardsManager().getShards(owner.getUniqueId());
            String formattedBalance = BharatCore.getInstance().getShardsManager().format(balance);
            ConfigurationSection balanceCfg = cfg.getConfigurationSection("balance-item");
            Material balMat = Material.AMETHYST_SHARD;
            String balName = "<#F6D01B><bold>YOUR BALANCE";
            List<String> balLore = List.of("<gray>Current Shards: <#F6D01B>" + formattedBalance);
            if (balanceCfg != null) {
                balMat = Material.matchMaterial(balanceCfg.getString("material", "AMETHYST_SHARD"));
                if (balMat == null) balMat = Material.AMETHYST_SHARD;
                balName = balanceCfg.getString("name", balName);
                if (balanceCfg.contains("lore")) {
                    balLore = balanceCfg.getStringList("lore");
                }
            }
            ItemBuilder balBuilder = new ItemBuilder(balMat).name(balName);
            for (String loreLine : balLore) {
                balBuilder.lore(loreLine.replace("{balance}", formattedBalance));
            }
            inventory.setItem(inventory.getSize() - 5, balBuilder.build());
        }

        // 4. Close Button
        if (cfg.getBoolean("show-close-button", true)) {
            inventory.setItem(inventory.getSize() - 1, new ItemBuilder(Material.BARRIER)
                    .name("<#FF4B4B><bold>CLOSE MENU")
                    .build());
        }
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }

    @Override
    public void onClick(InventoryClickEvent event) {
        event.setCancelled(true);
        
        ItemStack clicked = event.getCurrentItem();
        if (clicked == null || clicked.getType() == Material.AIR) return;

        // Handle Close
        if (clicked.getType() == Material.BARRIER) {
            owner.closeInventory();
            return;
        }

        ItemMeta meta = clicked.getItemMeta();
        if (meta == null) return;

        String itemId = meta.getPersistentDataContainer().get(itemKey, PersistentDataType.STRING);
        if (itemId == null) return;

        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().shardShopMenuConfig;
        
        // Click Sound
        float volume = (float) cfg.getDouble("sounds.click-volume", 0.5);
        owner.playSound(owner.getLocation(), CC.getSound(cfg.getString("sounds.click", "UI_BUTTON_CLICK"), null), volume, 1f);

        // Open Confirmation GUI
        new ConfirmPurchaseMenu(owner, itemId, clicked).open();
    }

    public void open() {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(owner.getUniqueId())) {
            openBedrockForm();
            return;
        }
        owner.openInventory(inventory);
    }

    private void openBedrockForm() {
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().shardShopMenuConfig;
        
        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title(CC.toBedrock(cfg.getString("menu-title", "Shards Shop")));

        double balance = BharatCore.getInstance().getShardsManager().getShards(owner.getUniqueId());
        String formattedBalance = BharatCore.getInstance().getShardsManager().format(balance);
        form.content(CC.toBedrock("Your Balance: <warning>" + formattedBalance + " Shards</warning>\nSelect an item to purchase:"));

        java.util.List<Runnable> actions = new java.util.ArrayList<>();
        ConfigurationSection itemsSection = cfg.getConfigurationSection("items");

        if (itemsSection != null) {
            for (String key : itemsSection.getKeys(false)) {
                ConfigurationSection itemCfg = itemsSection.getConfigurationSection(key);
                if (itemCfg == null) continue;

                String name = CC.stripAll(itemCfg.getString("name", key));
                double price = itemCfg.getDouble("price");
                
                form.button(CC.toBedrock(name + "\n<neutral>" + price + " Shards"));
                
                actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> {
                    float volume = (float) cfg.getDouble("sounds.click-volume", 0.5);
                    owner.playSound(owner.getLocation(), CC.getSound(cfg.getString("sounds.click", "UI_BUTTON_CLICK"), null), volume, 1f);
                    
                    new ConfirmPurchaseMenu(owner, key, new ItemStack(Material.AIR)).open();
                }));
            }
        }

        form.validResultHandler((f, response) -> {
            int index = response.clickedButtonId();
            if (index >= 0 && index < actions.size()) {
                actions.get(index).run();
            }
        });

        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(owner, form.build());
    }
}
