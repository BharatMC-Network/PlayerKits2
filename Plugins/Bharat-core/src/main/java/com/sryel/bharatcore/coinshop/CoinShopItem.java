package com.sryel.bharatcore.coinshop;

import java.util.List;

/**
 * Immutable data for a single purchasable coinshop item.
 *
 * If {@code commands} is empty, the purchase flow auto-grants {@code permission}
 * via the LuckPerms Java API. If commands are present they are executed instead
 * (DeluxeMenus-style: [player], [console], [givepermission], [message]).
 */
public record CoinShopItem(
    String id,
    String name,
    String material,
    String permission,   // auto-grant target when no commands list
    int price,
    List<String> description,
    List<String> commands, // DeluxeMenus-style action list (may be empty)
    org.bukkit.inventory.ItemStack itemStack // Physical item to give (may be null)
) {}
