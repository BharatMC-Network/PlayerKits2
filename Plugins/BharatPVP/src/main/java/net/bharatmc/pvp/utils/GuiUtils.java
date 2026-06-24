package net.bharatmc.pvp.utils;

import dev.triumphteam.gui.builder.item.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class GuiUtils {

    private static final LegacyComponentSerializer LEGACY = LegacyComponentSerializer.legacySection();

    private static ItemStack createGlass(Material material) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(" "); // Use space instead of Component.empty()
            item.setItemMeta(meta);
        }
        return item;
    }

    public static final GuiItem BLACK_GLASS = ItemBuilder.from(createGlass(Material.BLACK_STAINED_GLASS_PANE))
            .asGuiItem();

    public static final GuiItem GRAY_GLASS = ItemBuilder.from(createGlass(Material.GRAY_STAINED_GLASS_PANE))
            .asGuiItem();

    public static void fillBorders(Gui gui) {
        int rows = gui.getRows();
        for (int i = 0; i < 9; i++) {
            gui.setItem(i, BLACK_GLASS);
            gui.setItem((rows - 1) * 9 + i, BLACK_GLASS);
        }
        for (int i = 1; i < rows - 1; i++) {
            gui.setItem(i * 9, BLACK_GLASS);
            gui.setItem(i * 9 + 8, BLACK_GLASS);
        }
    }

    public static void fillEmpty(Gui gui) {
        gui.getFiller().fill(GRAY_GLASS);
    }
}
