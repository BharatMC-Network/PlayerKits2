package com.sryel.bmcorders.manager;

import com.sryel.bmcorders.BMCOrders;
import com.sryel.bmcorders.gui.*;
import com.sryel.bmcorders.utils.Order;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class GUIManager {

    private final BMCOrders plugin;
    // Per-player NewOrderMenu sessions (holds state between chat inputs)
    private final Map<UUID, NewOrderMenu> newOrderSessions = new HashMap<>();

    public GUIManager(BMCOrders plugin) {
        this.plugin = plugin;
    }

    public void openOrders(Player player) {
        OrdersMenu menu = new OrdersMenu(plugin);
        menu.open(player);
    }

    public void openMyOrders(Player player) {
        MyOrdersMenu menu = new MyOrdersMenu(plugin);
        menu.open(player);
    }

    public void openNewOrder(Player player) {
        // Reuse existing session if player was mid-creation
        NewOrderMenu menu = newOrderSessions.computeIfAbsent(
                player.getUniqueId(), id -> new NewOrderMenu(plugin));
        menu.open(player);
    }

    public void openConfirmDeliver(Player player, Order order) {
        ConfirmDeliverMenu menu = new ConfirmDeliverMenu(plugin, order, player);
        menu.open(player);
    }

    public void openConfirmCancel(Player player, Order order) {
        ConfirmCancelMenu menu = new ConfirmCancelMenu(plugin, order);
        menu.open(player);
    }

    public NewOrderMenu getNewOrderSession(UUID playerUuid) {
        return newOrderSessions.get(playerUuid);
    }

    public void removeNewOrderMenu(UUID playerUuid) {
        newOrderSessions.remove(playerUuid);
    }
}
