package com.sryel.bharatcore.coinshop;

import java.util.List;

/** Immutable data for a coinshop category (tags, chatcolor, namecolor, glow, etc.). */
public record CoinShopCategory(
    String id,
    String title,       // inventory title (supports {page}, {max_page})
    String name,        // display name on the main menu button
    String material,    // main menu button material
    int defaultPrice,   // fallback price for items without explicit price
    List<String> lore   // main menu button lore
) {}
