package net.bharatmc.pvp.utils;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ItemUtils {

    private static final LegacyComponentSerializer SECTION = LegacyComponentSerializer.legacySection();
    private static final LegacyComponentSerializer AMPERSAND = LegacyComponentSerializer.legacyAmpersand();

    public static ItemStack create(Material material, String name, String... lore) {
        Component nameComp = AMPERSAND.deserialize(name.replace("§", "&"));
        List<Component> loreList = new ArrayList<>();
        for (String line : lore) {
            loreList.add(AMPERSAND.deserialize(line.replace("§", "&")));
        }
        return create(material, nameComp, loreList);
    }

    /**
     * Creates an ItemStack with name and lore using native Paper Component API.
     * This avoids the "adventure-platform-bukkit" serializer crash in older GUI libraries.
     */
    public static ItemStack create(Material material, Component name, Component... lore) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.displayName(name);
            if (lore.length > 0) {
                meta.lore(Arrays.asList(lore));
            }
            item.setItemMeta(meta);
        }
        return item;
    }

    public static ItemStack create(Material material, Component name, List<Component> lore) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.displayName(name);
            meta.lore(lore);
            item.setItemMeta(meta);
        }
        return item;
    }
}
