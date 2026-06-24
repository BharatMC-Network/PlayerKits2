package net.bharatmc.pvp.ui;

import dev.triumphteam.gui.builder.item.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.utils.GuiUtils;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import net.bharatmc.pvp.utils.ItemUtils;

public class DuelKitSelectorGui {

    private static final LegacyComponentSerializer LEGACY = LegacyComponentSerializer.legacySection();

    public static void open(Player player, Player target) {
        open(player, target, target.getName());
    }

    public static void open(Player player, Object targetObj, String targetName) {
        Gui gui = Gui.gui()
                .title(LEGACY.deserialize("§8Duel: " + targetName))

                .rows(6)
                .disableAllInteractions()
                .create();

        GuiUtils.fillBorders(gui);
        gui.getFiller().fill(GuiUtils.GRAY_GLASS);

        BharatPVP plugin = BharatPVP.getInstance();
        for (String kitId : plugin.getKitManager().getKits()) {
            net.bharatmc.pvp.database.DatabaseManager.ServerKitData dbKit = plugin.getDatabaseManager().loadServerKit(kitId);
            String displayName = (dbKit != null) ? dbKit.name() : kitId;
            
            Material mat = Material.matchMaterial(plugin.getConfig().getString("icons." + kitId, "DIAMOND_SWORD"));
                
            gui.addItem(ItemBuilder.from(ItemUtils.create(mat != null ? mat : Material.DIAMOND_SWORD,
                    "§e§l" + displayName,
                    "§7Casual challenge.",
                    " ",
                    "§eClick to send duel request!"
            )).asGuiItem(event -> {
                player.closeInventory();
                DuelRoundSelectorGui.open(player, targetObj, targetName, kitId);
            }));

        }

        gui.open(player);
    }
}
