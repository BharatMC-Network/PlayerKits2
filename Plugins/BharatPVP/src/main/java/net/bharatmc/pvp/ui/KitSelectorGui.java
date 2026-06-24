package net.bharatmc.pvp.ui;

import dev.triumphteam.gui.builder.item.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.utils.ItemUtils;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.Material;
import org.bukkit.entity.Player;

public class KitSelectorGui {

    private static final LegacyComponentSerializer LEGACY = LegacyComponentSerializer.legacySection();

    public static void open(Player player, boolean ranked) {
        String title = ranked ? "§6§lRanked Queue" : "§a§lUnranked Queue";
        Gui gui = Gui.gui()
                .title(LEGACY.deserialize(title))
                .rows(6)
                .disableAllInteractions()
                .create();

        gui.getFiller().fillBorder(net.bharatmc.pvp.utils.GuiUtils.GRAY_GLASS);

        BharatPVP plugin = BharatPVP.getInstance();
        for (String kitId : plugin.getKitManager().getKits()) {
            net.bharatmc.pvp.database.DatabaseManager.ServerKitData dbKit = plugin.getKitManager().getKitData(kitId);
            if (dbKit == null) continue;
            
            if (ranked && !dbKit.rankedEnabled()) continue;

            String displayName = dbKit.displayName() != null ? dbKit.displayName() : kitId;
            Material mat = Material.matchMaterial(dbKit.icon());
            if (mat == null) mat = Material.DIAMOND_SWORD;
            
            int elo = 1000;
            net.bharatmc.pvp.ranking.PlayerProfile profile = plugin.getRankingManager().getProfile(player.getUniqueId());
            if (profile != null) {
                elo = profile.getElo(kitId);
            }

            dev.triumphteam.gui.guis.GuiItem guiItem = ItemBuilder.from(ItemUtils.create(mat,
                    "§e§l" + displayName,
                    ranked ? "§7Current Rating: §f" + elo : "§7Casual duel training.",
                    " ",
                    ranked ? "§eClick to join the ranked queue!" : "§eClick to join the unranked queue!"
            )).asGuiItem(event -> {
                player.performCommand((ranked ? "ranked " : "unranked ") + kitId);
                player.closeInventory();
            });

            if (dbKit.guiSlot() >= 0 && dbKit.guiSlot() < 54) {
                gui.setItem(dbKit.guiSlot(), guiItem);
            }
        }
        gui.open(player);
    }
}
