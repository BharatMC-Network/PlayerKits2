package com.sryel.bmcorders.gui;

import com.sryel.bmcorders.BMCOrders;
import com.sryel.bmcorders.manager.OrderManager;
import com.sryel.bmcorders.utils.ColorUtil;
import com.sryel.bmcorders.utils.Order;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.*;
import java.util.stream.Collectors;

public class OrdersMenu extends BaseMenu {

    private static final int PAGE_SIZE = 45;
    private int page = 0;

    // Sort modes: 0=Most Paid, 1=Most Recent, 2=Highest Price/Item, 3=Most Remaining
    private int sortMode = 1;

    // Filter: null = all
    private String filterMaterial = null;

    private final Map<Integer, UUID> slotToOrderId = new HashMap<>();

    public OrdersMenu(BMCOrders plugin) {
        super(plugin);
        rebuild(null);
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
        List<Order> orders = getFiltered();
        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
                .title("Active Orders")
                .content("Select an order to view or fulfill it. Active orders: " + orders.size());

        form.button("Create New Order\nClick to create");
        form.button("My Orders\nClick to view");
        form.button("Refresh Orders\nClick to reload");

        for (Order order : orders) {
            String btnText = "Order: " + OrderManager.formatItemName(order.getRequestedItem()) + 
                             "\nRemaining: " + order.getRemainingAmount() + "x";
            form.button(btnText);
        }

        form.validResultHandler((f, response) -> {
            int buttonId = response.clickedButtonId();
            if (buttonId == 0) {
                plugin.getGuiManager().openNewOrder(player);
            } else if (buttonId == 1) {
                plugin.getGuiManager().openMyOrders(player);
            } else if (buttonId == 2) {
                openBedrockForm(player);
            } else {
                int orderIndex = buttonId - 3;
                if (orderIndex >= 0 && orderIndex < orders.size()) {
                    Order clickedOrder = orders.get(orderIndex);
                    if (clickedOrder.getOwnerUuid().equals(player.getUniqueId())) {
                        plugin.getGuiManager().openConfirmCancel(player, clickedOrder);
                    } else {
                        plugin.getGuiManager().openConfirmDeliver(player, clickedOrder);
                    }
                }
            }
        });

        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(player, form.build());
    }

    private void rebuild(Player player) {
        List<Order> orders = getFiltered();
        int totalPages = Math.max(1, (int) Math.ceil(orders.size() / (double) PAGE_SIZE));
        page = Math.max(0, Math.min(page, totalPages - 1));

        String title = ColorUtil.color("&#00fc88Orders &#8888aa| &#ffffff" + (page + 1) + " &#8888aa/ &#ffffff" + totalPages);
        inventory = Bukkit.createInventory(this, 54, title);
        slotToOrderId.clear();

        int start = page * PAGE_SIZE;
        int end = Math.min(start + PAGE_SIZE, orders.size());

        if (orders.isEmpty()) {
            inventory.setItem(22, makeButton(Material.BARRIER, "&#ff4444No Active Orders", 
                Collections.singletonList(ColorUtil.color("&7Try creating one or check back later!"))));
        } else {
            for (int i = start; i < end; i++) {
                Order order = orders.get(i);
                int slot = i - start;
                slotToOrderId.put(slot, order.getId());
                inventory.setItem(slot, buildOrderItem(order, player));
            }
        }

        addControlRow(player, orders.size(), totalPages);
    }

    private List<Order> getFiltered() {
        List<Order> all = plugin.getOrderManager().getActiveOrders();

        // Filter
        if (filterMaterial != null) {
            all = all.stream()
                    .filter(o -> o.getRequestedItem().getType().name().equals(filterMaterial))
                    .collect(Collectors.toList());
        }

        // Sort
        switch (sortMode) {
            case 0 -> all.sort(Comparator.comparingDouble(Order::getTotalPrice).reversed());
            case 2 -> all.sort(Comparator.comparingDouble(Order::getPricePerItem).reversed());
            case 3 -> all.sort(Comparator.comparingInt(Order::getRemainingAmount).reversed());
            default -> all.sort(Comparator.comparingLong(Order::getCreatedTime).reversed());
        }

        return all;
    }

    private ItemStack buildOrderItem(Order order, Player viewer) {
        ItemStack display = order.getRequestedItem().clone();
        display.setAmount(Math.min(order.getRemainingAmount(), 64));
        ItemMeta meta = display.getItemMeta();
        if (meta == null) return display;

        boolean isOwn = viewer != null && order.getOwnerUuid().equals(viewer.getUniqueId());

        List<String> lore = new ArrayList<>();
        if (isOwn) lore.add(ColorUtil.color("&#00ff88✦ YOUR ORDER"));
        lore.add(ColorUtil.color("&#8888aa──────────────────────"));
        lore.add(ColorUtil.color("&#ffffffWanted: &#aaffff" + order.getRemainingAmount() + "x " + OrderManager.formatItemName(order.getRequestedItem())));
        lore.add(ColorUtil.color("&#ffffffPrice: &#00fc88$" + String.format("%,.2f", order.getPricePerItem()) + " &7per item"));
        lore.add(ColorUtil.color("&#ffffffTotal Reward: &#ffff00$" + String.format("%,.2f", order.getRemainingAmount() * order.getPricePerItem())));
        lore.add(ColorUtil.color("&#ffffffBuyer: &#ffff00" + order.getOwnerName()));
        lore.add(ColorUtil.color("&#ffffffDelivered: &#aaaaff" + order.getDeliveredAmount() + " / " + order.getRequestedAmount()));
        lore.add(ColorUtil.color("&#ffffffExpires: &#ff8888" + formatExpiry(order.getExpiryTime() - System.currentTimeMillis())));
        lore.add(ColorUtil.color("&#8888aa──────────────────────"));

        if (isOwn) {
            lore.add(ColorUtil.color("&#ff8888» Click to cancel order"));
        } else {
            lore.add(ColorUtil.color("&#ffff00» Click to fulfill this order!"));
        }

        meta.setDisplayName(ColorUtil.color("&#00fc88" + order.getOwnerName() + "'s Order"));
        meta.setLore(lore);
        display.setItemMeta(meta);
        return display;
    }

    private void addControlRow(Player player, int totalItems, int totalPages) {
        // Slot 45: Prev
        if (page > 0) {
            inventory.setItem(45, makeButton(Material.ARROW,
                    "&#00fc88← Previous Page &#8888aa(" + page + "/" + totalPages + ")", null));
        } else {
            inventory.setItem(45, makeGlass());
        }

        // Slot 46: Sort
        List<String> sortLore = new ArrayList<>();
        String[] sortNames = {"Most Paid", "Most Recent", "Highest $/Item", "Most Remaining"};
        for (int i = 0; i < sortNames.length; i++) {
            sortLore.add(ColorUtil.color((i == sortMode ? "&#00fc88✔ " : "&7  ") + sortNames[i]));
        }
        inventory.setItem(46, makeButton(Material.CAULDRON, "&#00fc88⇅ Sort", sortLore));

        // Slot 47: Filter (placeholder — future material search)
        inventory.setItem(47, makeButton(Material.HOPPER, "&#00fc88⊟ Filter", Collections.singletonList(
                ColorUtil.color("&7Click to filter by material (soon)"))));

        // Slot 48: Search
        inventory.setItem(48, makeButton(Material.OAK_SIGN, "&#00fc88⌕ Search", Collections.singletonList(
                ColorUtil.color("&7Click to search by item name (soon)"))));

        // Slot 49: Refresh / info
        inventory.setItem(49, makeButton(Material.PAPER,
                "&#00fc88Orders",
                Arrays.asList(ColorUtil.color("&7Total active: &f" + totalItems),
                              ColorUtil.color("&7Click to refresh"))));

        // Slot 50: filler
        inventory.setItem(50, makeGlass());

        // Slot 51: My Orders
        inventory.setItem(51, makeButton(Material.CHEST,
                "&#00fc88My Orders",
                Collections.singletonList(ColorUtil.color("&7Click to view your orders"))));

        // Slot 52: New Order
        inventory.setItem(52, makeButton(Material.WRITABLE_BOOK,
                "&#00fc88+ New Order",
                Collections.singletonList(ColorUtil.color("&7Click to create a new order"))));

        // Slot 53: Next
        if (page < totalPages - 1) {
            inventory.setItem(53, makeButton(Material.ARROW,
                    "&#00fc88Next Page → &#8888aa(" + (page + 2) + "/" + totalPages + ")", null));
        } else {
            inventory.setItem(53, makeGlass());
        }
    }

    @Override
    public void handleClick(InventoryClickEvent event) {
        event.setCancelled(true);
        Player player = (Player) event.getWhoClicked();
        int slot = event.getRawSlot();

        if (slot < 0 || slot >= 54) return;

        // Navigation row
        if (slot == 45 && page > 0) { page--; rebuild(player); player.openInventory(inventory); return; }
        if (slot == 53) {
            List<Order> all = getFiltered();
            int totalPages = Math.max(1, (int) Math.ceil(all.size() / (double) PAGE_SIZE));
            if (page < totalPages - 1) { page++; rebuild(player); player.openInventory(inventory); return; }
        }
        if (slot == 46) { sortMode = (sortMode + 1) % 4; rebuild(player); player.openInventory(inventory); return; }
        if (slot == 49) { rebuild(player); player.openInventory(inventory); return; } // Refresh
        if (slot == 51) { plugin.getGuiManager().openMyOrders(player); return; }
        if (slot == 52) { plugin.getGuiManager().openNewOrder(player); return; }

        // Order item click
        UUID orderId = slotToOrderId.get(slot);
        if (orderId == null) return;

        Order order = plugin.getOrderManager().getOrder(orderId);
        if (order == null) {
            player.sendMessage(plugin.getLangManager().get("order-not-found"));
            rebuild(player); player.openInventory(inventory);
            return;
        }

        if (order.getOwnerUuid().equals(player.getUniqueId())) {
            // Own order → open cancel confirmation
            plugin.getGuiManager().openConfirmCancel(player, order);
        } else {
            // Other's order → open delivery confirmation
            plugin.getGuiManager().openConfirmDeliver(player, order);
        }
    }

    // -----------------------------------------------------------------------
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
        long seconds = msLeft / 1000;
        long hours   = seconds / 3600;
        long minutes = (seconds % 3600) / 60;
        if (hours > 24) return (hours / 24) + "d " + (hours % 24) + "h left";
        if (hours > 0)  return hours + "h " + minutes + "m left";
        return minutes + "m left";
    }
}
