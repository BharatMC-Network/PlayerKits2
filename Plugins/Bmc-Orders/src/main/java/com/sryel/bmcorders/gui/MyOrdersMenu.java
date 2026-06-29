package com.sryel.bmcorders.gui;

import com.sryel.bmcorders.BMCOrders;
import com.sryel.bmcorders.utils.ColorUtil;
import com.sryel.bmcorders.utils.Order;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.*;

/**
 * "Your Orders" menu — shows all orders owned by the player, active or expired.
 */
public class MyOrdersMenu extends BaseMenu {

    private static final int PAGE_SIZE = 36;
    private int page = 0;
    private final Map<Integer, UUID> slotToOrderId = new HashMap<>();

    public MyOrdersMenu(BMCOrders plugin) {
        super(plugin);
    }

    public void open(Player player) {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(player.getUniqueId())) {
            openBedrockForm(player);
            return;
        }
        rebuild(player);
        player.openInventory(inventory);
    }

    private void openBedrockForm(Player player) {
        List<Order> orders = plugin.getOrderManager().getOrdersByOwner(player.getUniqueId());
        orders.sort(Comparator.comparing((Order o) ->
                o.getStatus() == Order.Status.ACTIVE || o.getStatus() == Order.Status.PARTIALLY_FULFILLED ? 0 : 1)
                .thenComparing(Comparator.comparingLong(Order::getCreatedTime).reversed()));

        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
                .title("My Orders")
                .content("Manage your orders here.");

        form.button("Create New Order");
        form.button("Back to All Orders");
        form.button("Refresh My Orders");

        for (Order order : orders) {
            int unclaimed = order.getDeliveredAmount() - order.getClaimedAmount();
            String btnText = com.sryel.bmcorders.manager.OrderManager.formatItemName(order.getRequestedItem()) +
                             "\nStatus: " + order.getStatus().name() + " | Unclaimed: " + unclaimed;
            form.button(btnText);
        }

        form.validResultHandler((f, response) -> {
            int buttonId = response.clickedButtonId();
            if (buttonId == 0) {
                plugin.getGuiManager().openNewOrder(player);
            } else if (buttonId == 1) {
                plugin.getGuiManager().openOrders(player);
            } else if (buttonId == 2) {
                openBedrockForm(player);
            } else {
                int orderIndex = buttonId - 3;
                if (orderIndex >= 0 && orderIndex < orders.size()) {
                    Order order = orders.get(orderIndex);
                    int unclaimed = order.getDeliveredAmount() - order.getClaimedAmount();
                    boolean active = order.getStatus() == Order.Status.ACTIVE
                            || order.getStatus() == Order.Status.PARTIALLY_FULFILLED;

                    if (unclaimed > 0) {
                        plugin.getOrderManager().claimItems(player, order);
                        openBedrockForm(player);
                    } else if (active) {
                        plugin.getGuiManager().openConfirmCancel(player, order);
                    }
                }
            }
        });

        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(player, form.build());
    }

    private void rebuild(Player player) {
        List<Order> orders = plugin.getOrderManager().getOrdersByOwner(player.getUniqueId());
        // Sort: active first, then by created time desc
        orders.sort(Comparator.comparing((Order o) ->
                o.getStatus() == Order.Status.ACTIVE || o.getStatus() == Order.Status.PARTIALLY_FULFILLED ? 0 : 1)
                .thenComparing(Comparator.comparingLong(Order::getCreatedTime).reversed()));

        int totalPages = Math.max(1, (int) Math.ceil(orders.size() / (double) PAGE_SIZE));
        page = Math.max(0, Math.min(page, totalPages - 1));

        String title = ColorUtil.color("&#00fc88My Orders &#8888aa| &#ffffff" + (page + 1) + " &#8888aa/ &#ffffff" + totalPages);
        inventory = Bukkit.createInventory(this, 54, title);
        slotToOrderId.clear();

        int start = page * PAGE_SIZE;
        int end = Math.min(start + PAGE_SIZE, orders.size());

        for (int i = start; i < end; i++) {
            Order order = orders.get(i);
            int slot = i - start;
            slotToOrderId.put(slot, order.getId());
            inventory.setItem(slot, buildOrderItem(order));
        }

        addBottomRow(totalPages);
    }

    private ItemStack buildOrderItem(Order order) {
        ItemStack display = order.getRequestedItem().clone();
        int unclaimed = order.getDeliveredAmount() - order.getClaimedAmount();
        int displayAmount = unclaimed > 0 ? unclaimed : order.getRemainingAmount();
        display.setAmount(Math.max(1, Math.min(displayAmount, 64)));
        ItemMeta meta = display.getItemMeta();
        if (meta == null) return display;

        boolean active = order.getStatus() == Order.Status.ACTIVE
                      || order.getStatus() == Order.Status.PARTIALLY_FULFILLED;
        String statusColor = switch (order.getStatus()) {
            case ACTIVE              -> "&#00ff88";
            case PARTIALLY_FULFILLED -> "&#ffff00";
            case FULFILLED           -> "&#888888";
            case EXPIRED             -> "&#ff4444";
            case CANCELLED           -> "&#ff8800";
        };

        List<String> lore = new ArrayList<>();
        lore.add(ColorUtil.color("&#8888aa──────────────────────"));
        lore.add(ColorUtil.color("&#ffffffStatus: " + statusColor + order.getStatus().name().replace('_', ' ')));
        lore.add(ColorUtil.color("&#ffffffItem: &#aaffff" + com.sryel.bmcorders.manager.OrderManager.formatItemName(order.getRequestedItem())));
        lore.add(ColorUtil.color("&#ffffffProgress: &#ffff00" + order.getDeliveredAmount() + " &#8888aa/ &#ffffff" + order.getRequestedAmount()));
        lore.add(ColorUtil.color("&#ffffffPrice/item: &#00fc88$" + String.format("%,.2f", order.getPricePerItem())));
        lore.add(ColorUtil.color("&#ffffffEscrow left: &#ff8888$" + String.format("%,.2f", order.getRemainingAmount() * order.getPricePerItem())));
        
        if (unclaimed > 0) {
            lore.add(ColorUtil.color("&#ffffffUnclaimed Items: &#00ff88" + unclaimed));
        }

        lore.add(ColorUtil.color("&#8888aa──────────────────────"));
        if (unclaimed > 0) {
            lore.add(ColorUtil.color("&#00ff88» Left-Click to claim items"));
        }
        if (active) {
            lore.add(ColorUtil.color("&#ffffffExpires: &#ff8888" + formatExpiry(order.getExpiryTime() - System.currentTimeMillis())));
            lore.add(ColorUtil.color("&#ff8888» Right-Click to cancel & get refund"));
        } else {
            lore.add(ColorUtil.color("&#888888Order is " + order.getStatus().name().toLowerCase()));
        }

        meta.setDisplayName(ColorUtil.color("&#00fc88" + com.sryel.bmcorders.manager.OrderManager.formatItemName(order.getRequestedItem()) + " Order"));
        meta.setLore(lore);
        display.setItemMeta(meta);
        return display;
    }

    private void addBottomRow(int totalPages) {
        // Row filler
        for (int i = 36; i < 54; i++) inventory.setItem(i, makeGlass());

        // Prev
        if (page > 0) inventory.setItem(45, makeButton(Material.ARROW,
                "&#00fc88← Previous", null));
        // Back to main
        inventory.setItem(49, makeButton(Material.BARRIER, "&#ff5555← Back to Orders", null));
        // New order
        inventory.setItem(52, makeButton(Material.WRITABLE_BOOK, "&#00fc88+ New Order",
                Collections.singletonList(ColorUtil.color("&7Click to create a new order"))));
        // Next
        if (page < totalPages - 1) inventory.setItem(53, makeButton(Material.ARROW,
                "&#00fc88Next →", null));
    }

    @Override
    public void handleClick(InventoryClickEvent event) {
        event.setCancelled(true);
        Player player = (Player) event.getWhoClicked();
        int slot = event.getRawSlot();
        if (slot < 0 || slot >= 54) return;

        List<Order> orders = plugin.getOrderManager().getOrdersByOwner(player.getUniqueId());
        int totalPages = Math.max(1, (int) Math.ceil(orders.size() / (double) PAGE_SIZE));

        if (slot == 45 && page > 0)           { page--; rebuild(player); player.openInventory(inventory); return; }
        if (slot == 53 && page < totalPages-1) { page++; rebuild(player); player.openInventory(inventory); return; }
        if (slot == 49)                        { plugin.getGuiManager().openOrders(player); return; }
        if (slot == 52)                        { plugin.getGuiManager().openNewOrder(player); return; }

        UUID orderId = slotToOrderId.get(slot);
        if (orderId == null) return;

        Order order = plugin.getOrderManager().getOrder(orderId);
        if (order == null) { rebuild(player); player.openInventory(inventory); return; }

        int unclaimed = order.getDeliveredAmount() - order.getClaimedAmount();
        boolean active = order.getStatus() == Order.Status.ACTIVE
                || order.getStatus() == Order.Status.PARTIALLY_FULFILLED;

        if (event.isLeftClick() && unclaimed > 0) {
            plugin.getOrderManager().claimItems(player, order);
            rebuild(player);
            player.openInventory(inventory);
        } else if (event.isRightClick() && active) {
            plugin.getGuiManager().openConfirmCancel(player, order);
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

    private static String formatExpiry(long msLeft) {
        if (msLeft <= 0) return "Expired";
        long s = msLeft / 1000, h = s / 3600, m = (s % 3600) / 60;
        if (h > 24) return (h / 24) + "d " + (h % 24) + "h left";
        if (h > 0)  return h + "h " + m + "m left";
        return m + "m left";
    }
}
