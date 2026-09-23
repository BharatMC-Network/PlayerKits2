package com.sryel.bmcorders.gui;

import com.sryel.bmcorders.BMCOrders;
import com.sryel.bmcorders.utils.ColorUtil;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/**
 * "Create New Order" GUI.
 * Player selects item (from hand or material list), sets amount & price via chat.
 * Holds creation state until confirmed.
 */
public class NewOrderMenu extends BaseMenu {

    private ItemStack selectedItem = null;
    private int amount = 0;
    private double pricePerItem = 0;

    // Which field is awaiting chat input: null / "amount" / "price"
    private String awaitingInput = null;

    public NewOrderMenu(BMCOrders plugin) {
        super(plugin);
    }

    public String getAwaitingInput() { return awaitingInput; }
    public void clearAwaitingInput()  { awaitingInput = null; }

    public void setAmount(int amount)            { this.amount = amount; }
    public void setPricePerItem(double price)    { this.pricePerItem = price; }
    public void setSelectedItem(ItemStack item)  { this.selectedItem = item; }

    public void open(Player player) {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(player.getUniqueId())) {
            openBedrockForm(player);
            return;
        }
        rebuild(player);
        player.openInventory(inventory);
    }

    private void openBedrockForm(Player player) {
        ItemStack hand = player.getInventory().getItemInMainHand();
        if (hand == null || hand.getType().isAir()) {
            player.sendMessage(ColorUtil.color(plugin.getLangManager().get("prefix") +
                    "&cYou must hold an item in your hand first to create an order!"));
            return;
        }

        if (com.sryel.bmcorders.manager.OrderManager.hasContainerContents(hand)) {
            player.sendMessage(ColorUtil.color(plugin.getLangManager().get("prefix") +
                    plugin.getLangManager().get("cannot-order-filled-container")));
            return;
        }

        selectedItem = hand.clone();
        selectedItem.setAmount(1);

        org.geysermc.cumulus.form.CustomForm.Builder form = org.geysermc.cumulus.form.CustomForm.builder()
                .title("Create New Order")
                .label("Item: §a" + hand.getType().name() + "\n§eEnter the amount and price below.")
                .input("Amount", "e.g. 64", "")
                .input("Price per item (BMC)", "e.g. 10.5", "");

        form.validResultHandler((f, response) -> {
            String amtStr = response.asInput(1);
            String prcStr = response.asInput(2);

            try {
                int amt = Integer.parseInt(amtStr);
                double prc = Double.parseDouble(prcStr);

                if (amt <= 0 || prc <= 0) {
                    player.sendMessage(ColorUtil.color("&cAmount and Price must be greater than 0."));
                    return;
                }

                boolean success = plugin.getOrderManager().createOrder(player, selectedItem, amt, prc);
                if (success) {
                    plugin.getGuiManager().removeNewOrderMenu(player.getUniqueId());
                    plugin.getGuiManager().openOrders(player);
                }
            } catch (NumberFormatException e) {
                player.sendMessage(ColorUtil.color("&cInvalid number format entered."));
            }
        });

        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(player, form.build());
    }

    public void rebuild(Player player) {
        inventory = Bukkit.createInventory(this, 27,
                ColorUtil.color("&#00fc88Orders &#8888aa» &#ffffffNew Order"));

        ItemStack glass = makeGlass();
        for (int i = 0; i < 27; i++) inventory.setItem(i, glass);

        // Slot 10: Cancel
        inventory.setItem(10, makeButton(Material.RED_STAINED_GLASS_PANE, "&#fc0404✗ Cancel",
                Collections.singletonList(ColorUtil.color("&fClick to go back"))));

        // Slot 12: Selected Item
        ItemStack itemDisplay;
        if (selectedItem != null) {
            itemDisplay = selectedItem.clone();
            itemDisplay.setAmount(1);
            ItemMeta m = itemDisplay.getItemMeta();
            m.setDisplayName(ColorUtil.color("&#00fc88Item"));
            m.setLore(Arrays.asList(
                    ColorUtil.color("&7" + selectedItem.getType().name()),
                    ColorUtil.color("&fClick to change")));
            itemDisplay.setItemMeta(m);
        } else {
            itemDisplay = makeButton(Material.STONE, "&#00fc88Item",
                    Arrays.asList(ColorUtil.color("&7None selected"),
                                  ColorUtil.color("&fClick to pick from hand or list")));
        }
        inventory.setItem(12, itemDisplay);

        // Slot 13: Amount
        inventory.setItem(13, makeButton(Material.CHEST, "&#00fc88Amount",
                Arrays.asList(
                        ColorUtil.color(amount > 0 ? "&f" + String.format("%,d", amount) : "&7Not set"),
                        ColorUtil.color("&fClick to type amount"))));

        // Slot 14: Price per item
        inventory.setItem(14, makeButton(Material.EMERALD, "&#00fc88Price / Item",
                Arrays.asList(
                        ColorUtil.color(pricePerItem > 0 ? "&#00fc88$" + String.format("%,.2f", pricePerItem) : "&7Not set"),
                        ColorUtil.color("&fClick to type price"))));

        // Slot 16: Confirm (only enabled if all fields set)
        boolean ready = selectedItem != null && amount > 0 && pricePerItem > 0;
        if (ready) {
            double total = amount * pricePerItem;
            inventory.setItem(16, makeButton(Material.LIME_STAINED_GLASS_PANE,
                    "&#04fc04✔ Confirm Order",
                    Arrays.asList(
                            ColorUtil.color("&fTotal cost: &#00fc88$" + String.format("%,.2f", total)),
                            ColorUtil.color("&7Money will be held in escrow"))));
        } else {
            inventory.setItem(16, makeButton(Material.GRAY_STAINED_GLASS_PANE,
                    "&#888888✔ Confirm Order",
                    Arrays.asList(ColorUtil.color("&7Fill in all fields first"))));
        }
    }

    @Override
    public void handleClick(InventoryClickEvent event) {
        event.setCancelled(true);
        Player player = (Player) event.getWhoClicked();
        int slot = event.getRawSlot();

        switch (slot) {
            case 10 -> plugin.getGuiManager().openOrders(player);
            case 12 -> {
                // Pick from hand
                ItemStack hand = player.getInventory().getItemInMainHand();
                if (hand != null && !hand.getType().isAir()) {
                    if (com.sryel.bmcorders.manager.OrderManager.hasContainerContents(hand)) {
                        player.sendMessage(ColorUtil.color(plugin.getLangManager().get("prefix") +
                                plugin.getLangManager().get("cannot-order-filled-container")));
                        return;
                    }
                    selectedItem = hand.clone();
                    selectedItem.setAmount(1);
                    player.sendMessage(ColorUtil.color(plugin.getLangManager().get("prefix") +
                            "&fItem set to &a" + hand.getType().name()));
                } else {
                    player.sendMessage(ColorUtil.color(plugin.getLangManager().get("prefix") +
                            "&7Hold an item in hand to select it."));
                }
                rebuild(player);
                player.openInventory(inventory);
            }
            case 13 -> {
                awaitingInput = "amount";
                player.closeInventory();
                player.sendMessage(ColorUtil.color(plugin.getLangManager().get("prefix") +
                        plugin.getLangManager().getRaw("chat-prompt-amount")));
            }
            case 14 -> {
                awaitingInput = "price";
                player.closeInventory();
                player.sendMessage(ColorUtil.color(plugin.getLangManager().get("prefix") +
                        plugin.getLangManager().getRaw("chat-prompt-price")));
            }
            case 16 -> {
                // Confirm
                if (selectedItem == null || amount <= 0 || pricePerItem <= 0) return;

                boolean success = plugin.getOrderManager().createOrder(player, selectedItem, amount, pricePerItem);
                if (success) {
                    plugin.getGuiManager().removeNewOrderMenu(player.getUniqueId());
                    plugin.getGuiManager().openOrders(player);
                }
            }
        }
    }

    private ItemStack makeButton(Material mat, String name, List<String> lore) {
        ItemStack item = new ItemStack(mat);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(ColorUtil.color(name));
        if (lore != null) meta.setLore(lore);
        item.setItemMeta(meta);
        return item;
    }

    private ItemStack makeGlass() {
        ItemStack g = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);
        ItemMeta m = g.getItemMeta(); m.setDisplayName(" "); g.setItemMeta(m);
        return g;
    }
}
