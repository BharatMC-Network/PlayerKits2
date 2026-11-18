package net.bharatmc.bharatgems;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;

/**
 * Constructs and opens the polished /gems preview catalog GUI.
 * Uses a custom InventoryHolder (GemGuiHolder) for foolproof exploit prevention.
 */
public class GemPreviewGUI {

    private final BharatGems plugin;

    public GemPreviewGUI(BharatGems plugin) {
        this.plugin = plugin;
    }

    /**
     * Marker InventoryHolder class used to identify BharatGems preview menus.
     */
    public static class GemGuiHolder implements InventoryHolder {
        private Inventory inventory;

        @Override
        public Inventory getInventory() {
            return inventory;
        }

        public void setInventory(Inventory inventory) {
            this.inventory = inventory;
        }
    }

    /**
     * Opens the preview GUI for the specified player.
     *
     * @param player player to show GUI to
     */
    public void open(Player player) {
        if (player == null || !player.isOnline()) {
            return;
        }

        GemManager gm = plugin.getGemManager();
        int size = gm.getGuiSize();
        String rawTitle = gm.getGuiTitle();

        GemGuiHolder holder = new GemGuiHolder();
        Inventory inv = Bukkit.createInventory(holder, size, ColorUtil.toComponent(rawTitle));
        holder.setInventory(inv);

        // Fill background slots if enabled
        if (gm.isGuiFillEmptySlots()) {
            ItemStack filler = createFillerItem(gm.getGuiFillerMaterial(), gm.getGuiFillerName());
            for (int i = 0; i < size; i++) {
                inv.setItem(i, filler);
            }
        }

        // Place exactly the four gems
        for (GemType type : GemType.values()) {
            GemManager.GemConfig config = gm.getGemConfig(type);
            int slot = config != null ? config.getGuiSlot() : type.getDefaultGuiSlot();
            if (slot >= 0 && slot < size) {
                ItemStack gemItem = plugin.getGemItemFactory().createGem(type, 1);
                inv.setItem(slot, gemItem);
            }
        }

        // Optional Info Book
        if (gm.isInfoBookEnabled() && gm.getInfoBookSlot() >= 0 && gm.getInfoBookSlot() < size) {
            ItemStack book = createCustomGuiItem(
                    gm.getInfoBookMaterial(),
                    gm.getInfoBookName(),
                    gm.getInfoBookLore()
            );
            inv.setItem(gm.getInfoBookSlot(), book);
        }

        // Optional Close Button
        if (gm.isCloseButtonEnabled() && gm.getCloseButtonSlot() >= 0 && gm.getCloseButtonSlot() < size) {
            ItemStack close = createCustomGuiItem(
                    gm.getCloseButtonMaterial(),
                    gm.getCloseButtonName(),
                    gm.getCloseButtonLore()
            );
            inv.setItem(gm.getCloseButtonSlot(), close);
        }

        player.openInventory(inv);
    }

    private ItemStack createFillerItem(Material material, String name) {
        ItemStack item = new ItemStack(material != null ? material : Material.GRAY_STAINED_GLASS_PANE);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.displayName(ColorUtil.toComponent(name != null ? name : " "));
            item.setItemMeta(meta);
        }
        return item;
    }

    private ItemStack createCustomGuiItem(Material material, String displayName, List<String> lore) {
        ItemStack item = new ItemStack(material != null ? material : Material.PAPER);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            if (displayName != null) {
                meta.displayName(ColorUtil.toComponent(displayName));
            }
            if (lore != null && !lore.isEmpty()) {
                meta.lore(ColorUtil.toComponentList(lore));
            }
            item.setItemMeta(meta);
        }
        return item;
    }
}
