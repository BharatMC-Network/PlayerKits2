package com.sryel.bmcorders.listeners;

import com.sryel.bmcorders.BMCOrders;
import com.sryel.bmcorders.gui.NewOrderMenu;
import com.sryel.bmcorders.utils.ColorUtil;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

public class ChatInputListener implements Listener {

    private final BMCOrders plugin;

    public ChatInputListener(BMCOrders plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onChat(AsyncPlayerChatEvent event) {
        Player player = event.getPlayer();
        NewOrderMenu session = plugin.getGuiManager().getNewOrderSession(player.getUniqueId());
        if (session == null || session.getAwaitingInput() == null) return;

        event.setCancelled(true); // Don't show in chat
        String input = event.getMessage().trim();
        String field = session.getAwaitingInput();
        session.clearAwaitingInput();

        if (input.equalsIgnoreCase("cancel")) {
            player.sendMessage(ColorUtil.color(plugin.getLangManager().get("prefix") +
                    plugin.getLangManager().getRaw("chat-cancelled")));
            // Reopen on main thread
            org.bukkit.Bukkit.getScheduler().runTask(plugin,
                    () -> session.open(player));
            return;
        }

        // Parse number (support K/M/B abbreviations)
        double value;
        try {
            value = parseNumber(input);
        } catch (NumberFormatException e) {
            player.sendMessage(ColorUtil.color(plugin.getLangManager().get("prefix") +
                    plugin.getLangManager().getRaw("invalid-number")
                            .replace("{input}", input)));
            org.bukkit.Bukkit.getScheduler().runTask(plugin, () -> session.open(player));
            return;
        }

        if (field.equals("amount")) {
            if (value < 1) {
                player.sendMessage(plugin.getLangManager().get("amount-too-low").replace("{min}", "1"));
                org.bukkit.Bukkit.getScheduler().runTask(plugin, () -> session.open(player));
                return;
            }
            session.setAmount((int) value);
            player.sendMessage(ColorUtil.color(plugin.getLangManager().get("prefix") +
                    "&fAmount set to &a" + String.format("%,d", (int) value)));
        } else if (field.equals("price")) {
            if (value <= 0) {
                player.sendMessage(plugin.getLangManager().get("price-too-low").replace("{min}", "0.01"));
                org.bukkit.Bukkit.getScheduler().runTask(plugin, () -> session.open(player));
                return;
            }
            session.setPricePerItem(value);
            player.sendMessage(ColorUtil.color(plugin.getLangManager().get("prefix") +
                    "&fPrice set to &#00fc88$" + String.format("%,.2f", value)));
        }

        org.bukkit.Bukkit.getScheduler().runTask(plugin, () -> {
            session.rebuild(player);
            session.open(player);
        });
    }

    private double parseNumber(String input) {
        input = input.toUpperCase().trim();
        double multiplier = 1;
        if (input.endsWith("K")) { multiplier = 1_000; input = input.substring(0, input.length()-1); }
        else if (input.endsWith("M")) { multiplier = 1_000_000; input = input.substring(0, input.length()-1); }
        else if (input.endsWith("B")) { multiplier = 1_000_000_000; input = input.substring(0, input.length()-1); }
        else if (input.endsWith("T")) { multiplier = 1_000_000_000_000L; input = input.substring(0, input.length()-1); }
        return Double.parseDouble(input) * multiplier;
    }
}
