package com.sryel.bmcorders.gui;

import com.sryel.bmcorders.BMCOrders;
import com.sryel.bmcorders.manager.OrderManager;
import com.sryel.bmcorders.utils.ColorUtil;
import com.sryel.bmcorders.utils.Order;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * 3-row confirm menu for delivering items to an order.
 * Shows the order summary and has Cancel / Confirm buttons.
 */
public class ConfirmDeliverMenu extends BaseMenu {

    private final Order order;
    private final Player player;

    public ConfirmDeliverMenu(BMCOrders plugin, Order order, Player player) {
        super(plugin);
        this.order = order;
        this.player = player;
        buildGui();
    }

    public void open(Player player) {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(player.getUniqueId())) {
            openBedrockForm(player);
            return;
        }
        player.openInventory(inventory);
    }

    private void openBedrockForm(Player player) {
        int canDeliver = Math.min(
                plugin.getOrderManager().countMatchingItems(player, order.getRequestedItem(),
                        plugin.getConfig().getBoolean("delivering-ignore-lore", true)),
                order.getRemainingAmount());

        double reward = Math.min(canDeliver, order.getRemainingAmount()) * order.getPricePerItem();

        org.geysermc.cumulus.form.ModalForm.Builder form = org.geysermc.cumulus.form.ModalForm.builder()
                .title("Confirm Delivery")
                .content("Are you sure you want to deliver items to this order?\n\n" +
                         "Item: " + OrderManager.formatItemName(order.getRequestedItem()) + "\n" +
                         "You can deliver: " + canDeliver + "x\n" +
                         "Reward: $" + String.format("%,.2f", reward))
                .button1("§aYes, Deliver")
                .button2("§cCancel");

        form.validResultHandler((f, response) -> {
            if (response.clickedFirst()) {
                Order fresh = plugin.getOrderManager().getOrder(order.getId());
                if (fresh == null) {
                    player.sendMessage(plugin.getLangManager().get("order-not-found"));
                    plugin.getGuiManager().openOrders(player);
                    return;
                }

                OrderManager.DeliveryResult result = plugin.getOrderManager().deliver(player, fresh);
                if (result.isError()) {
                    switch (result.errorCode) {
                        case "EXPIRED"           -> player.sendMessage(plugin.getLangManager().get("order-expired"));
                        case "ALREADY_FULFILLED" -> player.sendMessage(plugin.getLangManager().get("order-already-full"));
                        case "OWN_ORDER"         -> player.sendMessage(plugin.getLangManager().get("cannot-deliver-own"));
                        case "NO_ITEMS"          -> player.sendMessage(plugin.getLangManager().get("no-items")
                                .replace("{item}", OrderManager.formatItemName(order.getRequestedItem())));
                    }
                    plugin.getGuiManager().openOrders(player);
                    return;
                }

                player.sendMessage(ColorUtil.color(
                        plugin.getLangManager().get("prefix") +
                        plugin.getLangManager().getRaw("delivery-success")
                                .replace("{amount}", String.valueOf(result.amountDelivered))
                                .replace("{item}", OrderManager.formatItemName(order.getRequestedItem()))
                                .replace("{reward}", String.format("%,.2f", result.reward))));
            }
            plugin.getGuiManager().openOrders(player);
        });

        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(player, form.build());
    }

    private void buildGui() {
        inventory = Bukkit.createInventory(this, 27,
                ColorUtil.color("&#00fc88Orders &#8888aa» &#ffffffConfirm Delivery"));

        // Filler
        ItemStack glass = makeGlass();
        for (int i = 0; i < 27; i++) inventory.setItem(i, glass);

        // Slot 11: Cancel
        inventory.setItem(11, makeButton(Material.RED_STAINED_GLASS_PANE,
                "&#fc0404✗ Cancel",
                Collections.singletonList(ColorUtil.color("&fClick to go back"))));

        // Slot 13: Order summary
        ItemStack display = order.getRequestedItem().clone();
        display.setAmount(Math.min(order.getRemainingAmount(), 64));
        ItemMeta meta = display.getItemMeta();
        if (meta != null) {
            int canDeliver = Math.min(
                    plugin.getOrderManager().countMatchingItems(player, order.getRequestedItem(),
                            plugin.getConfig().getBoolean("delivering-ignore-lore", true)),
                    order.getRemainingAmount());

            meta.setDisplayName(ColorUtil.color("&#00fc88" + order.getOwnerName() + "'s Order"));
            meta.setLore(Arrays.asList(
                    ColorUtil.color("&#8888aa──────────────────────"),
                    ColorUtil.color("&#ffffffWanted: &#aaffff" + order.getRemainingAmount() + "x " + OrderManager.formatItemName(order.getRequestedItem())),
                    ColorUtil.color("&#ffffffPrice: &#00fc88$" + String.format("%,.2f", order.getPricePerItem()) + " &7per item"),
                    ColorUtil.color("&#8888aa──────────────────────"),
                    ColorUtil.color("&#ffffffYou will receive: &#00fc88$" + String.format("%,.2f",
                            Math.min(canDeliver, order.getRemainingAmount()) * order.getPricePerItem()))
            ));
            display.setItemMeta(meta);
        }
        inventory.setItem(13, display);

        // Slot 15: Confirm
        inventory.setItem(15, makeButton(Material.LIME_STAINED_GLASS_PANE,
                "&#04fc04✔ Confirm Delivery",
                Arrays.asList(
                        ColorUtil.color("&fYou'll sell items from your inventory"),
                        ColorUtil.color("&#ffff00Reward: $" + String.format("%,.2f",
                                order.getRemainingAmount() * order.getPricePerItem()))
                )));
    }

    @Override
    public void handleClick(InventoryClickEvent event) {
        event.setCancelled(true);
        Player player = (Player) event.getWhoClicked();
        int slot = event.getRawSlot();

        if (slot == 11) {
            // Cancel → back to orders
            plugin.getGuiManager().openOrders(player);
        } else if (slot == 15) {
            // Confirm delivery
            Order fresh = plugin.getOrderManager().getOrder(order.getId());
            if (fresh == null) {
                player.sendMessage(plugin.getLangManager().get("order-not-found"));
                plugin.getGuiManager().openOrders(player);
                return;
            }

            OrderManager.DeliveryResult result = plugin.getOrderManager().deliver(player, fresh);

            if (result.isError()) {
                switch (result.errorCode) {
                    case "EXPIRED"           -> player.sendMessage(plugin.getLangManager().get("order-expired"));
                    case "ALREADY_FULFILLED" -> player.sendMessage(plugin.getLangManager().get("order-already-full"));
                    case "OWN_ORDER"         -> player.sendMessage(plugin.getLangManager().get("cannot-deliver-own"));
                    case "NO_ITEMS"          -> player.sendMessage(plugin.getLangManager().get("no-items")
                            .replace("{item}", OrderManager.formatItemName(order.getRequestedItem())));
                }
                plugin.getGuiManager().openOrders(player);
                return;
            }

            player.sendMessage(ColorUtil.color(
                    plugin.getLangManager().get("prefix") +
                    plugin.getLangManager().getRaw("delivery-success")
                            .replace("{amount}", String.valueOf(result.amountDelivered))
                            .replace("{item}", OrderManager.formatItemName(order.getRequestedItem()))
                            .replace("{reward}", String.format("%,.2f", result.reward))));

            plugin.getGuiManager().openOrders(player);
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
