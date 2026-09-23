package com.sryel.bmcorders.manager;

import com.sryel.bmcorders.BMCOrders;
import com.sryel.bmcorders.utils.ColorUtil;
import com.sryel.bmcorders.utils.Order;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.BlockStateMeta;
import org.bukkit.inventory.meta.BundleMeta;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.bukkit.block.ShulkerBox;
import org.bukkit.enchantments.Enchantment;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class OrderManager {

    private final BMCOrders plugin;
    // In-memory cache of all active/partially-fulfilled orders
    private final Map<UUID, Order> orders = new ConcurrentHashMap<>();

    public OrderManager(BMCOrders plugin) {
        this.plugin = plugin;
    }

    public void loadAll() {
        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            List<Order> loaded = plugin.getDatabase().loadAllActive();
            orders.clear();
            for (Order o : loaded) orders.put(o.getId(), o);
            plugin.getLogger().info("Loaded " + orders.size() + " active orders.");
        });
    }

    public Order getOrder(UUID id) {
        return orders.get(id);
    }

    public List<Order> getActiveOrders() {
        return orders.values().stream()
                .filter(o -> o.getStatus() == Order.Status.ACTIVE
                          || o.getStatus() == Order.Status.PARTIALLY_FULFILLED)
                .collect(Collectors.toList());
    }

    public List<Order> getOrdersByOwner(UUID ownerUuid) {
        return orders.values().stream()
                .filter(o -> o.getOwnerUuid().equals(ownerUuid))
                .collect(Collectors.toList());
    }

    public int getActiveOrderCount(Player player) {
        return (int) orders.values().stream()
                .filter(o -> o.getOwnerUuid().equals(player.getUniqueId()))
                .filter(o -> o.getStatus() == Order.Status.ACTIVE
                          || o.getStatus() == Order.Status.PARTIALLY_FULFILLED)
                .count();
    }

    /**
     * Returns the max orders allowed for this player.
     * Dynamically scans effective permissions for order.limit.<number>,
     * taking the highest value found (same approach as BMCAuction).
     */
    public int getMaxOrders(Player player) {
        if (player.hasPermission("order.admin")) return Integer.MAX_VALUE;
        int limit = plugin.getConfig().getInt("default-max-orders", 5);
        for (org.bukkit.permissions.PermissionAttachmentInfo perm : player.getEffectivePermissions()) {
            String node = perm.getPermission().toLowerCase();
            if (node.startsWith("order.limit.")) {
                try {
                    int val = Integer.parseInt(node.replace("order.limit.", ""));
                    if (val > limit) limit = val;
                } catch (NumberFormatException ignored) {}
            }
        }
        return limit;
    }

    public boolean createOrder(Player player, ItemStack item, int amount, double pricePerItem) {
        if (hasContainerContents(item)) {
            player.sendMessage(ColorUtil.color(plugin.getLangManager().get("prefix") +
                    plugin.getLangManager().get("cannot-order-filled-container")));
            return false;
        }

        double totalCost = amount * pricePerItem;

        // Check balance
        if (plugin.getEconomy().getBalance(player) < totalCost) {
            player.sendMessage(ColorUtil.color(plugin.getLangManager().get("no-money")
                    .replace("{needed}", String.format("%,.2f", totalCost))));
            return false;
        }

        // Check order limit
        int max = getMaxOrders(player);
        if (getActiveOrderCount(player) >= max) {
            player.sendMessage(ColorUtil.color(plugin.getLangManager().get("max-orders-reached")
                    .replace("{max}", String.valueOf(max))));
            return false;
        }

        // Deduct money (escrow)
        plugin.getEconomy().withdrawPlayer(player, totalCost);

        long now = System.currentTimeMillis();
        long expiry = now + plugin.getConfig().getLong("expire-time-seconds", 604800) * 1000L;

        Order order = new Order(
                UUID.randomUUID(),
                player.getUniqueId(),
                player.getName(),
                item.clone(),
                amount, 0, 0,
                pricePerItem,
                now, expiry,
                Order.Status.ACTIVE
        );

        orders.put(order.getId(), order);
        Bukkit.getScheduler().runTaskAsynchronously(plugin,
                () -> plugin.getDatabase().saveOrder(order));

        plugin.getOrderLogger().log("CREATE: Player " + player.getName() + " (" + player.getUniqueId() + ") created order " + order.getId() 
                + " for " + amount + "x " + formatItemName(item) + " @ $" + String.format("%,.2f", pricePerItem) 
                + " each (Total Cost: $" + String.format("%,.2f", totalCost) + ")");

        // Success message
        player.sendMessage(ColorUtil.color(
                plugin.getLangManager().get("prefix") +
                plugin.getLangManager().get("order-created")
                        .replace("{amount}", String.valueOf(amount))
                        .replace("{item}", formatItemName(item))
                        .replace("{price}", String.format("%,.2f", pricePerItem))
                        .replace("{total}", String.format("%,.2f", totalCost))));

        // Announce
        if (plugin.getConfig().getBoolean("announce-orders", true)) {
            String announcement = ColorUtil.color(
                    plugin.getConfig().getString("announce-message", "")
                            .replace("{owner}", player.getName())
                            .replace("{amount}", String.valueOf(amount))
                            .replace("{item}", formatItemName(item))
                            .replace("{price}", String.format("%,.2f", pricePerItem)));
            Bukkit.broadcastMessage(announcement);
        }

        return true;
    }    /**
     * Deliver items to an order.
     * Synchronized on the order object to prevent race conditions during multi-fulfillment.
     */
    public DeliveryResult deliver(Player deliverer, Order order) {
        synchronized (order) {
            if (order == null || order.isExpired() || order.getStatus() == Order.Status.CANCELLED) return DeliveryResult.EXPIRED;
            if (order.isFulfilled()) return DeliveryResult.ALREADY_FULFILLED;
            if (order.getOwnerUuid().equals(deliverer.getUniqueId())) return DeliveryResult.OWN_ORDER;

            ItemStack template = order.getRequestedItem();
            int needed = order.getRemainingAmount();

            // Count matching items (including cursor to prevent exploits)
            boolean ignoreLore = plugin.getConfig().getBoolean("delivering-ignore-lore", true);
            int available = countMatchingItems(deliverer, template, ignoreLore);

            if (available == 0) return DeliveryResult.NO_ITEMS;

            int toDeliver = Math.min(available, needed);
            double reward = toDeliver * order.getPricePerItem();

            // Perform removal and payment
            removeItems(deliverer, template, toDeliver, ignoreLore);
            plugin.getEconomy().depositPlayer(deliverer, reward);

            // Update order state
            order.setDeliveredAmount(order.getDeliveredAmount() + toDeliver);
            order.setStatus(order.isFulfilled() ? Order.Status.FULFILLED : Order.Status.PARTIALLY_FULFILLED);

            Bukkit.getScheduler().runTaskAsynchronously(plugin,
                    () -> plugin.getDatabase().updateOrder(order));

            plugin.getOrderLogger().log("DELIVER: Player " + deliverer.getName() + " (" + deliverer.getUniqueId() + ") delivered " + toDeliver 
                    + "x " + formatItemName(template) + " to order " + order.getId() + " owned by " + order.getOwnerName() 
                    + " (" + order.getOwnerUuid() + "). Paid: $" + String.format("%,.2f", reward));

            // Notify owner
            Player owner = Bukkit.getPlayer(order.getOwnerUuid());
            if (owner != null) {
                owner.sendMessage(ColorUtil.color(
                        plugin.getLangManager().get("prefix") +
                        plugin.getLangManager().getRaw("delivery-notification")
                                .replace("{player}", deliverer.getName())
                                .replace("{amount}", String.valueOf(toDeliver))
                                .replace("{item}", formatItemName(template))));
            }

            return new DeliveryResult(toDeliver, reward);
        }
    }

    /**
     * Cancel an order. Synchronized to prevent double-refunds.
     */
    public boolean cancelOrder(Player owner, Order order) {
        synchronized (order) {
            if (order.getStatus() == Order.Status.CANCELLED || order.getStatus() == Order.Status.FULFILLED) return false;
            
            if (!order.getOwnerUuid().equals(owner.getUniqueId())
                    && !owner.hasPermission("order.admin")) return false;

            double refund = order.getRemainingAmount() * order.getPricePerItem();
            plugin.getEconomy().depositPlayer(owner, refund);

            order.setStatus(Order.Status.CANCELLED);
            if (order.getClaimedAmount() == order.getDeliveredAmount()) {
                orders.remove(order.getId());
            }

            Bukkit.getScheduler().runTaskAsynchronously(plugin,
                    () -> plugin.getDatabase().updateOrder(order));

            plugin.getOrderLogger().log("CANCEL: Player " + owner.getName() + " (" + owner.getUniqueId() + ") cancelled order " + order.getId() 
                    + " owned by " + order.getOwnerName() + " (" + order.getOwnerUuid() + "). Refunded: $" + String.format("%,.2f", refund));

            owner.sendMessage(ColorUtil.color(
                    plugin.getLangManager().get("prefix") +
                    plugin.getLangManager().get("order-cancelled")
                            .replace("{refund}", String.format("%,.2f", refund))));
            return true;
        }
    }

    public void claimItems(Player player, Order order) {
        synchronized (order) {
            if (!order.getOwnerUuid().equals(player.getUniqueId())) return;

            int unclaimed = order.getDeliveredAmount() - order.getClaimedAmount();
            if (unclaimed <= 0) return;

            ItemStack template = order.getRequestedItem().clone();
            int maxStack = template.getMaxStackSize();
            int toGive = unclaimed;
            int given = 0;

            while (toGive > 0) {
                int count = Math.min(toGive, maxStack);
                ItemStack stack = template.clone();
                stack.setAmount(count);

                // Try to add to inventory
                Map<Integer, ItemStack> overflow = player.getInventory().addItem(stack);
                if (!overflow.isEmpty()) {
                    int notAdded = overflow.values().iterator().next().getAmount();
                    int added = count - notAdded;
                    given += added;
                    break; // Inventory full
                } else {
                    given += count;
                    toGive -= count;
                }
            }

            if (given > 0) {
                order.setClaimedAmount(order.getClaimedAmount() + given);

                // If completed/cancelled/expired and fully claimed, remove from cache
                boolean active = order.getStatus() == Order.Status.ACTIVE
                        || order.getStatus() == Order.Status.PARTIALLY_FULFILLED;
                if (!active && order.getClaimedAmount() == order.getDeliveredAmount()) {
                    orders.remove(order.getId());
                }

                // Update database
                Bukkit.getScheduler().runTaskAsynchronously(plugin,
                        () -> plugin.getDatabase().updateOrder(order));

                plugin.getOrderLogger().log("CLAIM: Player " + player.getName() + " (" + player.getUniqueId() + ") claimed " + given 
                        + "x " + formatItemName(template) + " from order " + order.getId() + " owned by " + order.getOwnerName() 
                        + " (" + order.getOwnerUuid() + ")");

                // Notify player
                player.sendMessage(plugin.getLangManager().get("items-collected")
                        .replace("{amount}", String.valueOf(given))
                        .replace("{item}", formatItemName(template)));
            }

            if (given < unclaimed) {
                player.sendMessage(plugin.getLangManager().get("inventory-full"));
            }
        }
    }

    /** Mark expired orders and auto-refund remaining escrow. */
    public void checkExpiry() {
        for (Order order : orders.values()) {
            synchronized (order) {
                if (order.isExpired() && order.getStatus() != Order.Status.EXPIRED) {
                    order.setStatus(Order.Status.EXPIRED);
                    
                    // Auto-refund escrow for expired orders
                    double refund = order.getRemainingAmount() * order.getPricePerItem();
                    OfflinePlayer owner = Bukkit.getOfflinePlayer(order.getOwnerUuid());
                    
                    // Always execute Vault modifications synchronously on the main thread
                    Bukkit.getScheduler().runTask(plugin, () -> plugin.getEconomy().depositPlayer(owner, refund));
                    
                    plugin.getDatabase().updateOrder(order);
                    if (order.getClaimedAmount() == order.getDeliveredAmount()) {
                        orders.remove(order.getId());
                    }

                    plugin.getOrderLogger().log("EXPIRE: Order " + order.getId() + " owned by " + order.getOwnerName() 
                            + " (" + order.getOwnerUuid() + ") expired. Auto-refunded Remaining Escrow: $" + String.format("%,.2f", refund));
                }
            }
        }
    }

    // -----------------------------------------------------------------------
    // Hardened Helpers (Checks Cursor)
    // -----------------------------------------------------------------------

    public int countMatchingItems(Player player, ItemStack template, boolean ignoreLore) {
        int count = 0;
        // Check main inventory
        for (ItemStack stack : player.getInventory().getStorageContents()) {
            if (stack == null || stack.getType().isAir()) continue;
            if (matches(stack, template, ignoreLore)) count += stack.getAmount();
        }
        // Check cursor
        ItemStack cursor = player.getItemOnCursor();
        if (cursor != null && !cursor.getType().isAir() && matches(cursor, template, ignoreLore)) {
            count += cursor.getAmount();
        }
        return count;
    }

    private void removeItems(Player player, ItemStack template, int amount, boolean ignoreLore) {
        int toRemove = amount;
        
        // 1. Remove from cursor first (primary exploit vector)
        ItemStack cursor = player.getItemOnCursor();
        if (cursor != null && !cursor.getType().isAir() && matches(cursor, template, ignoreLore)) {
            int remove = Math.min(toRemove, cursor.getAmount());
            cursor.setAmount(cursor.getAmount() - remove);
            if (cursor.getAmount() == 0) player.setItemOnCursor(null);
            toRemove -= remove;
        }

        // 2. Remove from main inventory
        ItemStack[] contents = player.getInventory().getStorageContents();
        for (int i = 0; i < contents.length && toRemove > 0; i++) {
            ItemStack stack = contents[i];
            if (stack == null || stack.getType().isAir()) continue;
            if (!matches(stack, template, ignoreLore)) continue;
            
            int remove = Math.min(toRemove, stack.getAmount());
            stack.setAmount(stack.getAmount() - remove);
            if (stack.getAmount() == 0) contents[i] = null;
            toRemove -= remove;
        }
        player.getInventory().setStorageContents(contents);
    }

    private boolean matches(ItemStack stack, ItemStack template, boolean ignoreLore) {
        if (stack.getType() != template.getType()) return false;

        // Container safety: ensure both or neither have contents
        boolean stackHasContents = hasContainerContents(stack);
        boolean templateHasContents = hasContainerContents(template);
        if (stackHasContents != templateHasContents) {
            return false;
        }

        // If it's a container with contents, require exact meta match
        if (stackHasContents && isContainer(stack)) {
            return Objects.equals(stack.getItemMeta(), template.getItemMeta());
        }

        // Enchantment safety: deliverer must match all enchantments (both regular and book stored enchants)
        Map<Enchantment, Integer> stackEnchants = getEnchantments(stack);
        Map<Enchantment, Integer> templateEnchants = getEnchantments(template);
        if (!stackEnchants.equals(templateEnchants)) {
            return false;
        }

        if (ignoreLore) return true;
        // Strict: also check display name and lore
        if (!Objects.equals(
                stack.hasItemMeta() ? stack.getItemMeta().getDisplayName() : "",
                template.hasItemMeta() ? template.getItemMeta().getDisplayName() : "")) return false;
        return true;
    }

    public static Map<Enchantment, Integer> getEnchantments(ItemStack item) {
        if (item == null || !item.hasItemMeta()) return Collections.emptyMap();
        Map<Enchantment, Integer> enchants = new HashMap<>(item.getEnchantments());
        if (item.getItemMeta() instanceof EnchantmentStorageMeta esm) {
            enchants.putAll(esm.getStoredEnchants());
        }
        return enchants;
    }

    public static boolean isContainer(ItemStack item) {
        if (item == null || item.getType().isAir()) return false;
        String name = item.getType().name();
        return name.contains("SHULKER_BOX") || name.equals("BUNDLE");
    }

    public static boolean hasContainerContents(ItemStack item) {
        if (item == null || item.getType().isAir()) return false;
        String name = item.getType().name();

        if (name.contains("SHULKER_BOX")) {
            if (item.hasItemMeta() && item.getItemMeta() instanceof BlockStateMeta bsm) {
                try {
                    if (bsm.getBlockState() instanceof ShulkerBox shulker) {
                        for (ItemStack content : shulker.getInventory().getContents()) {
                            if (content != null && !content.getType().isAir()) {
                                return true;
                            }
                        }
                    }
                } catch (Exception ignored) {}
            }
        } else if (name.equals("BUNDLE")) {
            if (item.hasItemMeta() && item.getItemMeta() instanceof BundleMeta bundleMeta) {
                for (ItemStack content : bundleMeta.getItems()) {
                    if (content != null && !content.getType().isAir()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static String formatItemName(ItemStack item) {
        if (item == null) return "Unknown";
        if (item.hasItemMeta() && item.getItemMeta().hasDisplayName()) {
            return item.getItemMeta().getDisplayName();
        }
        String name = item.getType().name().replace('_', ' ');
        StringBuilder sb = new StringBuilder();
        for (String word : name.split(" ")) {
            sb.append(Character.toUpperCase(word.charAt(0)))
              .append(word.substring(1).toLowerCase()).append(" ");
        }
        return sb.toString().trim();
    }

    // Delivery result wrapper
    public static class DeliveryResult {
        public static final DeliveryResult EXPIRED          = new DeliveryResult(-1, 0, "EXPIRED");
        public static final DeliveryResult ALREADY_FULFILLED = new DeliveryResult(-2, 0, "ALREADY_FULFILLED");
        public static final DeliveryResult OWN_ORDER        = new DeliveryResult(-3, 0, "OWN_ORDER");
        public static final DeliveryResult NO_ITEMS         = new DeliveryResult(-4, 0, "NO_ITEMS");

        public final int amountDelivered;
        public final double reward;
        public final String errorCode;

        public DeliveryResult(int amount, double reward) {
            this.amountDelivered = amount;
            this.reward = reward;
            this.errorCode = null;
        }

        private DeliveryResult(int code, double reward, String err) {
            this.amountDelivered = code;
            this.reward = reward;
            this.errorCode = err;
        }

        public boolean isSuccess() { return amountDelivered > 0; }
        public boolean isError()   { return errorCode != null; }
    }
}
