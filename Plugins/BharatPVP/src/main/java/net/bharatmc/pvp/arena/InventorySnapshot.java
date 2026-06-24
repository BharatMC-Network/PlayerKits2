package net.bharatmc.pvp.arena;

import org.bukkit.inventory.ItemStack;
import java.util.UUID;

public record InventorySnapshot(
    UUID owner,
    String ownerName,
    ItemStack[] contents,
    ItemStack[] armor,
    double health,
    int food,
    java.util.Collection<org.bukkit.potion.PotionEffect> effects
) {}
