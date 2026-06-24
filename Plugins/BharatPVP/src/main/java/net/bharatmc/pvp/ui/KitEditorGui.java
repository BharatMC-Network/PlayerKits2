package net.bharatmc.pvp.ui;

import dev.triumphteam.gui.builder.item.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.bharatmc.pvp.BharatPVP;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.io.BukkitObjectOutputStream;

import java.io.ByteArrayOutputStream;
import java.util.Base64;

public class KitEditorGui {

    private static final LegacyComponentSerializer LEGACY = LegacyComponentSerializer.legacySection();

    public static void open(Player player) {
        Gui gui = Gui.gui()
                .title(LEGACY.deserialize("§8Select Kit to Edit"))
                .rows(6)
                .create();

        gui.getFiller().fill(net.bharatmc.pvp.utils.GuiUtils.GRAY_GLASS);

        // Load all available kits from Database to show in menu
        BharatPVP plugin = BharatPVP.getInstance();
        for (String kitId : plugin.getKitManager().getKits()) {
            net.bharatmc.pvp.database.DatabaseManager.ServerKitData dbKit = plugin.getDatabaseManager().loadServerKit(kitId);
            String displayName = (dbKit != null) ? dbKit.name() : kitId;
            
            Material mat = Material.matchMaterial(plugin.getConfig().getString("icons." + kitId, "DIAMOND_SWORD"));
            if (mat == null) mat = Material.DIAMOND_SWORD;

            gui.addItem(ItemBuilder.from(net.bharatmc.pvp.utils.ItemUtils.create(mat,
                    "§e§l" + displayName,
                    "§7Click to enter the physical",
                    "§7editor for this kit."
            )).asGuiItem(event -> {
                event.setCancelled(true);
                plugin.getKitEditorManager().enterEditor(player, kitId);
                player.closeInventory();
            }));
        }

        gui.open(player);
    }

    /**
     * Serializes the custom arranged layout into a Base64 String to save securely to PostgreSQL.
     */
    private static void saveCustomLayout(Player player, Gui gui, String mode) {
        try {
            // Extract the 36 items the player arranged
            ItemStack[] customLayout = new ItemStack[36];
            // Loop through Gui inventory slots 18-53 (pseudo) and map to customLayout
            
            ByteArrayOutputStream io = new ByteArrayOutputStream();
            BukkitObjectOutputStream os = new BukkitObjectOutputStream(io);
            
            os.writeInt(customLayout.length);
            for (ItemStack item : customLayout) {
                os.writeObject(item);
            }
            os.flush();
            
            String encodedKit = Base64.getEncoder().encodeToString(io.toByteArray());
            
            // Save string to PlayerProfile
            BharatPVP.getInstance().getRankingManager().getProfile(player.getUniqueId())
                     .saveCustomLayout(mode, encodedKit);
                     
            player.sendMessage("§aSuccessfully saved your custom " + mode + " layout!");
            player.closeInventory();
            
        } catch (Exception e) {
            player.sendMessage("§cAn error occurred while saving your layout.");
            e.printStackTrace();
        }
    }
}
