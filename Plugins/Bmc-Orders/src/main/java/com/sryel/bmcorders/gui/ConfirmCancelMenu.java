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

/** 3-row confirmation to cancel an order and receive escrow refund. */
public class ConfirmCancelMenu extends BaseMenu {

    private final Order order;

    public ConfirmCancelMenu(BMCOrders plugin, Order order) {
        super(plugin);
        this.order = order;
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
        double refund = order.getRemainingAmount() * order.getPricePerItem();
        org.geysermc.cumulus.form.ModalForm.Builder form = org.geysermc.cumulus.form.ModalForm.builder()
                .title("Cancel Order")
                .content("Are you sure you want to cancel this order?\n\n" +
                         "Item: " + OrderManager.formatItemName(order.getRequestedItem()) + "\n" +
                         "Remaining: " + order.getRemainingAmount() + "\n" +
                         "Refund: $" + String.format("%,.2f", refund))
                .button1("§aYes, Cancel")
                .button2("§cNo, Keep Order");

        form.validResultHandler((f, response) -> {
            if (response.clickedFirst()) {
                Order fresh = plugin.getOrderManager().getOrder(order.getId());
                if (fresh == null) {
                    player.sendMessage(plugin.getLangManager().get("order-not-found"));
                    plugin.getGuiManager().openMyOrders(player);
                    return;
                }
                plugin.getOrderManager().cancelOrder(player, fresh);
            }
            plugin.getGuiManager().openMyOrders(player);
        });

        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(player, form.build());
    }

    private void buildGui() {
        inventory = Bukkit.createInventory(this, 27,
                ColorUtil.color("&#00fc88Orders &#8888aa» &#ffffffCancel Order"));

        ItemStack glass = makeGlass();
        for (int i = 0; i < 27; i++) inventory.setItem(i, glass);

        // Slot 11: Keep order
        inventory.setItem(11, makeButton(Material.RED_STAINED_GLASS_PANE,
                "&#fc0404✗ Keep Order",
                Collections.singletonList(ColorUtil.color("&fClick to go back"))));

        // Slot 13: Order summary
        ItemStack display = order.getRequestedItem().clone();
        display.setAmount(1);
        ItemMeta meta = display.getItemMeta();
        if (meta != null) {
            double refund = order.getRemainingAmount() * order.getPricePerItem();
            meta.setDisplayName(ColorUtil.color("&#ff8888Cancel Order"));
            meta.setLore(Arrays.asList(
                    ColorUtil.color("&#8888aa──────────────────────"),
                    ColorUtil.color("&#ffffffItem: &#aaffff" + OrderManager.formatItemName(order.getRequestedItem())),
                    ColorUtil.color("&#ffffffRemaining: &#ffff00" + order.getRemainingAmount() + " / " + order.getRequestedAmount()),
                    ColorUtil.color("&#8888aa──────────────────────"),
                    ColorUtil.color("&#ffffffRefund: &#00fc88$" + String.format("%,.2f", refund))
            ));
            display.setItemMeta(meta);
        }
        inventory.setItem(13, display);

        // Slot 15: Confirm cancel
        inventory.setItem(15, makeButton(Material.LIME_STAINED_GLASS_PANE,
                "&#04fc04✔ Confirm Cancel",
                Arrays.asList(
                        ColorUtil.color("&fCancel and get your escrow back"),
                        ColorUtil.color("&#00fc88Refund: $" + String.format("%,.2f",
                                order.getRemainingAmount() * order.getPricePerItem()))
                )));
    }

    @Override
    public void handleClick(InventoryClickEvent event) {
        event.setCancelled(true);
        Player player = (Player) event.getWhoClicked();
        int slot = event.getRawSlot();

        if (slot == 11) {
            plugin.getGuiManager().openMyOrders(player);
        } else if (slot == 15) {
            Order fresh = plugin.getOrderManager().getOrder(order.getId());
            if (fresh == null) {
                player.sendMessage(plugin.getLangManager().get("order-not-found"));
                plugin.getGuiManager().openMyOrders(player);
                return;
            }
            plugin.getOrderManager().cancelOrder(player, fresh);
            plugin.getGuiManager().openMyOrders(player);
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
