package com.sryel.bharatcore.coinshop;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.SchedulerUtil;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.annotation.Optional;
import revxrsal.commands.annotation.Subcommand;
import revxrsal.commands.annotation.Suggest;
import revxrsal.commands.bukkit.annotation.CommandPermission;
import org.bukkit.Material;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * /coinshop — opens the BharatCore coinshop GUI.
 * Module gate: only registered when modules.coinshop: true in config.yml.
 */
@Command("coinshop")
@Description("Browse and purchase cosmetics with BMC Coins")
public class CoinShopCommand {

    private final BharatCore plugin;

    public CoinShopCommand(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Command("coinshop")
    @CommandPermission("bharatcore.coinshop")
    public void onCoinShop(Player player) {
        if (!plugin.isModuleEnabled("coinshop")) {
            CC.send(player, "<error>The Coinshop is not available on this server.");
            return;
        }
        SchedulerUtil.runSync(() -> new CoinShopMainMenu(player).open());
    }

    @Subcommand("edit")
    @CommandPermission("bharatcore.coinshop.admin")
    public void onEdit(Player player) {
        // Will hook into CoinShopEditorMainMenu once built
        SchedulerUtil.runSync(() -> new CoinShopEditorMainMenu(player).open());
    }

    @Subcommand("additem")
    @CommandPermission("bharatcore.coinshop.admin")
    public void onAddItem(Player player, int price, @Suggest("@coinshop_categories") @Optional String categoryId) {
        ItemStack item = player.getInventory().getItemInMainHand();
        if (item == null || item.getType() == Material.AIR) {
            CC.send(player, "<error>You must hold an item in your main hand.");
            return;
        }

        String targetCat = (categoryId != null && !categoryId.isEmpty()) ? categoryId : "items";
        String itemId = "item_" + UUID.randomUUID().toString().substring(0, 8);

        YamlConfiguration cfg = plugin.getConfigManager().coinShopMenuConfig;
        String path = "categories." + targetCat + ".items." + itemId;
        
        cfg.set(path + ".price", price);
        cfg.set(path + ".name", "<aqua>" + (item.hasItemMeta() && item.getItemMeta().hasDisplayName() ? CC.toLegacy(item.getItemMeta().displayName()) : item.getType().name()));
        cfg.set(path + ".material", item.getType().name());
        
        List<String> lore = new ArrayList<>();
        if (item.hasItemMeta() && item.getItemMeta().hasLore()) {
            lore = item.getItemMeta().getLore();
        }
        cfg.set(path + ".lore", lore);
        cfg.set(path + ".item-data-base64", com.sryel.bharatcore.utils.ItemSerializer.itemToBase64(item));
        cfg.set(path + ".commands", new ArrayList<String>());

        saveConfig(cfg);
        plugin.getConfigManager().reload(); // Ensures the config is re-read by menus
        CC.send(player, "<success>✔ <white>Item added to category <warning>" + targetCat + " <white>for <primary>" + price + " Coins.");
    }

    @Subcommand("category create")
    @CommandPermission("bharatcore.coinshop.admin")
    public void onCategoryCreate(Player player, String id, int slot) {
        YamlConfiguration cfg = plugin.getConfigManager().coinShopMenuConfig;
        String path = "categories." + id;
        if (cfg.contains(path)) {
            CC.send(player, "<error>Category " + id + " already exists.");
            return;
        }
        
        cfg.set(path + ".enabled", true);
        cfg.set(path + ".title", "<dark_gray>Coinshop | " + id);
        cfg.set(path + ".name", "<warning><bold>" + id.toUpperCase());
        cfg.set(path + ".material", "CHEST");
        cfg.set(path + ".slot", slot);
        cfg.set(path + ".default-price", 1000);
        cfg.set(path + ".lore", new ArrayList<String>());
        
        saveConfig(cfg);
        plugin.getConfigManager().reload();
        CC.send(player, "<success>✔ <white>Category <warning>" + id + " <white>created at slot <warning>" + slot + ".");
    }

    @Subcommand("category seticon")
    @CommandPermission("bharatcore.coinshop.admin")
    public void onCategorySetIcon(Player player, @Suggest("@coinshop_categories") String id) {
        ItemStack item = player.getInventory().getItemInMainHand();
        if (item == null || item.getType() == Material.AIR) {
            CC.send(player, "<error>You must hold an item in your main hand.");
            return;
        }

        YamlConfiguration cfg = plugin.getConfigManager().coinShopMenuConfig;
        String path = "categories." + id;
        if (!cfg.contains(path)) {
            CC.send(player, "<error>Category not found.");
            return;
        }

        cfg.set(path + ".material", item.getType().name());
        saveConfig(cfg);
        plugin.getConfigManager().reload();
        CC.send(player, "<success>✔ <white>Icon for <warning>" + id + " <white>set to <warning>" + item.getType().name() + ".");
    }

    @Subcommand("category setslot")
    @CommandPermission("bharatcore.coinshop.admin")
    public void onCategorySetSlot(Player player, @Suggest("@coinshop_categories") String id, int slot) {
        YamlConfiguration cfg = plugin.getConfigManager().coinShopMenuConfig;
        String path = "categories." + id;
        if (!cfg.contains(path)) {
            CC.send(player, "<error>Category not found.");
            return;
        }

        cfg.set(path + ".slot", slot);
        saveConfig(cfg);
        plugin.getConfigManager().reload();
        CC.send(player, "<success>✔ <white>Slot for <warning>" + id + " <white>set to <warning>" + slot + ".");
    }

    @Subcommand("item setprice")
    @CommandPermission("bharatcore.coinshop.admin")
    public void onItemSetPrice(Player player, @Suggest("@coinshop_categories") String categoryId, @Suggest("@coinshop_items") String itemId, int price) {
        YamlConfiguration cfg = plugin.getConfigManager().coinShopMenuConfig;
        String path = "categories." + categoryId + ".items." + itemId;
        if (!cfg.contains(path)) {
            CC.send(player, "<error>Item not found.");
            return;
        }

        cfg.set(path + ".price", price);
        saveConfig(cfg);
        plugin.getConfigManager().reload();
        CC.send(player, "<success>✔ <white>Price updated to <primary>" + price + " Coins.");
    }

    @Subcommand("item seticon")
    @CommandPermission("bharatcore.coinshop.admin")
    public void onItemSetIcon(Player player, @Suggest("@coinshop_categories") String categoryId, @Suggest("@coinshop_items") String itemId) {
        ItemStack item = player.getInventory().getItemInMainHand();
        if (item == null || item.getType() == Material.AIR) {
            CC.send(player, "<error>You must hold an item in your main hand.");
            return;
        }

        YamlConfiguration cfg = plugin.getConfigManager().coinShopMenuConfig;
        String path = "categories." + categoryId + ".items." + itemId;
        if (!cfg.contains(path)) {
            CC.send(player, "<error>Item not found.");
            return;
        }

        cfg.set(path + ".material", item.getType().name());
        cfg.set(path + ".item-data-base64", com.sryel.bharatcore.utils.ItemSerializer.itemToBase64(item));
        saveConfig(cfg);
        plugin.getConfigManager().reload();
        CC.send(player, "<success>✔ <white>Item icon updated.");
    }

    @Subcommand("item editlore")
    @CommandPermission("bharatcore.coinshop.admin")
    public void onItemEditLore(Player player, @Suggest("@coinshop_categories") String categoryId, @Suggest("@coinshop_items") String itemId) {
        YamlConfiguration cfg = plugin.getConfigManager().coinShopMenuConfig;
        String path = "categories." + categoryId + ".items." + itemId;
        if (!cfg.contains(path)) {
            CC.send(player, "<error>Item not found.");
            return;
        }

        ChatPromptManager.startLoreEdit(player, categoryId, itemId);
    }

    @Subcommand("category delete")
    @CommandPermission("bharatcore.coinshop.admin")
    public void onCategoryDelete(Player player, @Suggest("@coinshop_categories") String id) {
        YamlConfiguration cfg = plugin.getConfigManager().coinShopMenuConfig;
        String path = "categories." + id;
        if (!cfg.contains(path)) {
            CC.send(player, "<error>Category not found.");
            return;
        }
        cfg.set(path, null);
        saveConfig(cfg);
        plugin.getConfigManager().reload();
        CC.send(player, "<success>✔ <white>Category <warning>" + id + " <white>deleted.");
    }

    @Subcommand("category setname")
    @CommandPermission("bharatcore.coinshop.admin")
    public void onCategorySetName(Player player, @Suggest("@coinshop_categories") String id, String... nameParts) {
        YamlConfiguration cfg = plugin.getConfigManager().coinShopMenuConfig;
        String path = "categories." + id;
        if (!cfg.contains(path)) {
            CC.send(player, "<error>Category not found.");
            return;
        }
        String name = String.join(" ", nameParts);
        cfg.set(path + ".name", name);
        saveConfig(cfg);
        plugin.getConfigManager().reload();
        CC.send(player, "<success>✔ <white>Category name set to: <reset>" + name);
    }

    @Subcommand("category settitle")
    @CommandPermission("bharatcore.coinshop.admin")
    public void onCategorySetTitle(Player player, @Suggest("@coinshop_categories") String id, String... titleParts) {
        YamlConfiguration cfg = plugin.getConfigManager().coinShopMenuConfig;
        String path = "categories." + id;
        if (!cfg.contains(path)) {
            CC.send(player, "<error>Category not found.");
            return;
        }
        String title = String.join(" ", titleParts);
        cfg.set(path + ".title", title);
        saveConfig(cfg);
        plugin.getConfigManager().reload();
        CC.send(player, "<success>✔ <white>Category title set to: <reset>" + title);
    }

    @Subcommand("item delete")
    @CommandPermission("bharatcore.coinshop.admin")
    public void onItemDelete(Player player, @Suggest("@coinshop_categories") String categoryId, @Suggest("@coinshop_items") String itemId) {
        YamlConfiguration cfg = plugin.getConfigManager().coinShopMenuConfig;
        String path = "categories." + categoryId + ".items." + itemId;
        if (!cfg.contains(path)) {
            CC.send(player, "<error>Item not found.");
            return;
        }
        cfg.set(path, null);
        saveConfig(cfg);
        plugin.getConfigManager().reload();
        CC.send(player, "<success>✔ <white>Item <warning>" + itemId + " <white>deleted.");
    }

    @Subcommand("item setname")
    @CommandPermission("bharatcore.coinshop.admin")
    public void onItemSetName(Player player, @Suggest("@coinshop_categories") String categoryId, @Suggest("@coinshop_items") String itemId, String... nameParts) {
        YamlConfiguration cfg = plugin.getConfigManager().coinShopMenuConfig;
        String path = "categories." + categoryId + ".items." + itemId;
        if (!cfg.contains(path)) {
            CC.send(player, "<error>Item not found.");
            return;
        }
        String name = String.join(" ", nameParts);
        cfg.set(path + ".name", name);
        saveConfig(cfg);
        plugin.getConfigManager().reload();
        CC.send(player, "<success>✔ <white>Item name set to: <reset>" + name);
    }

    @Subcommand("item setpermission")
    @CommandPermission("bharatcore.coinshop.admin")
    public void onItemSetPermission(Player player, @Suggest("@coinshop_categories") String categoryId, @Suggest("@coinshop_items") String itemId, String permission) {
        YamlConfiguration cfg = plugin.getConfigManager().coinShopMenuConfig;
        String path = "categories." + categoryId + ".items." + itemId;
        if (!cfg.contains(path)) {
            CC.send(player, "<error>Item not found.");
            return;
        }
        cfg.set(path + ".permission", permission);
        saveConfig(cfg);
        plugin.getConfigManager().reload();
        CC.send(player, "<success>✔ <white>Item permission set to: <warning>" + permission);
    }

    @Subcommand("item addcmd")
    @CommandPermission("bharatcore.coinshop.admin")
    public void onItemAddCmd(Player player, @Suggest("@coinshop_categories") String categoryId, @Suggest("@coinshop_items") String itemId, String... cmdParts) {
        YamlConfiguration cfg = plugin.getConfigManager().coinShopMenuConfig;
        String path = "categories." + categoryId + ".items." + itemId;
        if (!cfg.contains(path)) {
            CC.send(player, "<error>Item not found.");
            return;
        }
        String cmd = String.join(" ", cmdParts);
        java.util.List<String> cmds = cfg.getStringList(path + ".commands");
        cmds.add(cmd);
        cfg.set(path + ".commands", cmds);
        saveConfig(cfg);
        plugin.getConfigManager().reload();
        CC.send(player, "<success>✔ <white>Added command: <gray>" + cmd);
    }

    @Subcommand("item clearcmds")
    @CommandPermission("bharatcore.coinshop.admin")
    public void onItemClearCmds(Player player, @Suggest("@coinshop_categories") String categoryId, @Suggest("@coinshop_items") String itemId) {
        YamlConfiguration cfg = plugin.getConfigManager().coinShopMenuConfig;
        String path = "categories." + categoryId + ".items." + itemId;
        if (!cfg.contains(path)) {
            CC.send(player, "<error>Item not found.");
            return;
        }
        cfg.set(path + ".commands", new ArrayList<String>());
        saveConfig(cfg);
        plugin.getConfigManager().reload();
        CC.send(player, "<success>✔ <white>Cleared all commands for item.");
    }

    @Subcommand("item listcmds")
    @CommandPermission("bharatcore.coinshop.admin")
    public void onItemListCmds(Player player, @Suggest("@coinshop_categories") String categoryId, @Suggest("@coinshop_items") String itemId) {
        YamlConfiguration cfg = plugin.getConfigManager().coinShopMenuConfig;
        String path = "categories." + categoryId + ".items." + itemId;
        if (!cfg.contains(path)) {
            CC.send(player, "<error>Item not found.");
            return;
        }
        java.util.List<String> cmds = cfg.getStringList(path + ".commands");
        CC.send(player, "<warning>Commands for " + itemId + ":");
        for (int i = 0; i < cmds.size(); i++) {
            CC.send(player, "<gray>" + (i + 1) + ". <white>" + cmds.get(i));
        }
    }

    private void saveConfig(YamlConfiguration cfg) {
        try {
            cfg.save(new File(plugin.getDataFolder(), "coinshop/coinshop.yml"));
        } catch (IOException e) {
            plugin.getLogger().severe("Failed to save coinshop.yml!");
            e.printStackTrace();
        }
    }
}
