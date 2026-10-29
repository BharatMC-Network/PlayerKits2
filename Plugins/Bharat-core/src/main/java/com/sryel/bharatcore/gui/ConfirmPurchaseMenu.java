package com.sryel.bharatcore.gui;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.List;

public class ConfirmPurchaseMenu implements BaseMenu {

    private final Inventory inventory;
    private final Player owner;
    private final String itemId;
    private final ItemStack displayItem;

    public ConfirmPurchaseMenu(Player owner, String itemId, ItemStack displayItem) {
        this.owner = owner;
        this.itemId = itemId;
        this.displayItem = displayItem.clone();
        
        this.inventory = Bukkit.createInventory(this, 27, CC.parseMixed("ᴄᴏɴꜰɪʀᴍ ᴘᴜʀᴄʜᴀѕᴇ"));
        populate();
    }

    private void populate() {
        // Filler
        ItemStack filler = new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE).name(" ").build();
        for (int i = 0; i < 27; i++) inventory.setItem(i, filler);

        // Cancel Button
        inventory.setItem(11, new ItemBuilder(Material.RED_STAINED_GLASS_PANE)
                .name("<#fd0100>ᴄᴀɴᴄᴇʟ")
                .lore("<highlight>Click to cancel")
                .build());

        // Confirm Button
        inventory.setItem(15, new ItemBuilder(Material.LIME_STAINED_GLASS_PANE)
                .name("<#01fc01>ᴄᴏɴꜰɪʀᴍ")
                .lore("<highlight>Click to buy")
                .build());

        // Display Item
        inventory.setItem(13, displayItem);
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }

    @Override
    public void onClick(InventoryClickEvent event) {
        event.setCancelled(true);
        int slot = event.getRawSlot();
        
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().shardShopMenuConfig;

        if (slot == 11) { // Cancel
            float vol = (float) cfg.getDouble("sounds.click-volume", 0.5);
            owner.playSound(owner.getLocation(), CC.getSound(cfg.getString("sounds.click", "UI_BUTTON_CLICK"), null), vol, 1f);
            new ShardShopMenu(owner).open();
            return;
        }

        if (slot == 15) { // Confirm
            ConfigurationSection itemCfg = cfg.getConfigurationSection("items." + itemId);
            if (itemCfg == null) return;

            double price = itemCfg.getDouble("price");
            if (BharatCore.getInstance().getShardsManager().hasShards(owner.getUniqueId(), price)) {
                // Deduct shards
                BharatCore.getInstance().getShardsManager().takeShards(owner.getUniqueId(), price);
                
                // Commands
                List<String> cmds = itemCfg.getStringList("commands");
                for (String cmd : cmds) {
                    com.sryel.bharatcore.utils.CommandUtil.dispatchConsole("Shard Shop Confirmation (" + owner.getName() + ")", cmd.replace("{player}", owner.getName()));
                }

                // Messages
                String label = itemCfg.getString("name");
                String rawMsg = cfg.getString("bought-text", "Bought {label}").replace("{label}", label).replace("{price}", String.valueOf(price));
                CC.send(owner, rawMsg);
                CC.sendActionBar(owner, rawMsg);
                
                // Sound
                float successVol = (float) cfg.getDouble("sounds.success-volume", 0.5);
                owner.playSound(owner.getLocation(), CC.getSound(cfg.getString("sounds.success", "ENTITY_EXPERIENCE_ORB_PICKUP"), null), successVol, 1f);
                
                // Return to shop
                new ShardShopMenu(owner).open();
            } else {
                CC.send(owner, cfg.getString("not-enough-shards", "<error>Not enough shards."));
                CC.sendActionBar(owner, cfg.getString("not-enough-shards", "<error>Not enough shards."));
                float failVol = (float) cfg.getDouble("sounds.failure-volume", 0.5);
                owner.playSound(owner.getLocation(), CC.getSound(cfg.getString("sounds.failure", "ENTITY_VILLAGER_NO"), null), failVol, 1f);
                new ShardShopMenu(owner).open();
            }
        }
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
        ConfigurationSection itemCfg = cfg.getConfigurationSection("items." + itemId);
        if (itemCfg == null) return;
        
        String itemName = CC.stripAll(itemCfg.getString("name", itemId));
        double price = itemCfg.getDouble("price");

        org.geysermc.cumulus.form.ModalForm.Builder form = org.geysermc.cumulus.form.ModalForm.builder()
            .title(CC.toBedrock("Confirm Purchase"))
            .content(CC.toBedrock("Are you sure you want to buy " + itemName + " for " + price + " Shards?"))
            .button1(CC.toBedrock("<success>CONFIRM"))
            .button2(CC.toBedrock("<error>CANCEL"));

        form.validResultHandler((f, response) -> {
            com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> {
                if (response.clickedFirst()) { // Confirm
                    if (BharatCore.getInstance().getShardsManager().hasShards(owner.getUniqueId(), price)) {
                        BharatCore.getInstance().getShardsManager().takeShards(owner.getUniqueId(), price);
                        
                        List<String> cmds = itemCfg.getStringList("commands");
                        for (String cmd : cmds) {
                            com.sryel.bharatcore.utils.CommandUtil.dispatchConsole("Shard Shop Confirmation (" + owner.getName() + ")", cmd.replace("{player}", owner.getName()));
                        }

                        String rawMsg = cfg.getString("bought-text", "Bought {label}").replace("{label}", itemCfg.getString("name")).replace("{price}", String.valueOf(price));
                        CC.send(owner, rawMsg);
                        CC.sendActionBar(owner, rawMsg);
                        
                        float successVol = (float) cfg.getDouble("sounds.success-volume", 0.5);
                        owner.playSound(owner.getLocation(), CC.getSound(cfg.getString("sounds.success", "ENTITY_EXPERIENCE_ORB_PICKUP"), null), successVol, 1f);
                        
                        new ShardShopMenu(owner).open();
                    } else {
                        CC.send(owner, cfg.getString("not-enough-shards", "<error>Not enough shards."));
                        CC.sendActionBar(owner, cfg.getString("not-enough-shards", "<error>Not enough shards."));
                        float failVol = (float) cfg.getDouble("sounds.failure-volume", 0.5);
                        owner.playSound(owner.getLocation(), CC.getSound(cfg.getString("sounds.failure", "ENTITY_VILLAGER_NO"), null), failVol, 1f);
                        new ShardShopMenu(owner).open();
                    }
                } else { // Cancel
                    float vol = (float) cfg.getDouble("sounds.click-volume", 0.5);
                    owner.playSound(owner.getLocation(), CC.getSound(cfg.getString("sounds.click", "UI_BUTTON_CLICK"), null), vol, 1f);
                    new ShardShopMenu(owner).open();
                }
            });
        });

        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(owner, form.build());
    }
}
