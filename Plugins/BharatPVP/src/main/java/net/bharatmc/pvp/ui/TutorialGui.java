package net.bharatmc.pvp.ui;

import dev.triumphteam.gui.builder.item.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.utils.ItemUtils;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.metadata.FixedMetadataValue;

public class TutorialGui {

    private static final LegacyComponentSerializer LEGACY = LegacyComponentSerializer.legacySection();

    public static void open(Player player) {
        Gui gui = Gui.gui()
                .title(LEGACY.deserialize("§b§lRanked Journey"))
                .rows(5)
                .disableAllInteractions()
                .create();

        gui.getFiller().fill(net.bharatmc.pvp.utils.GuiUtils.GRAY_GLASS);

        // Information Item
        dev.triumphteam.gui.guis.GuiItem infoItem = ItemBuilder.from(ItemUtils.create(Material.ENCHANTED_BOOK,
                "§d§lBOOST MATCHES",
                "§7Congratulations on unlocking the §bRanked Queue§7!",
                " ",
                "§e§lImportant:",
                "§7Your first §e10 Ranked matches §7are §dBoost Matches§7.",
                "§7During these matches:",
                "§a✔ Wins §7grant §aMASSIVE §7ELO (+50 to +100)!",
                "§c✖ Losses §7subtract §cALMOST NOTHING §7(Max -5 ELO)!",
                " ",
                "§7Use these matches to place as high as possible!"
        )).asGuiItem();

        // Start Button
        dev.triumphteam.gui.guis.GuiItem startBtn = ItemBuilder.from(ItemUtils.create(Material.EMERALD_BLOCK,
                "§a§lStart Ranked Journey",
                "§7Click to open the Ranked Kit Selector!"
        )).asGuiItem(event -> {
            player.setMetadata("SEEN_RANKED_TUTORIAL", new FixedMetadataValue(BharatPVP.getInstance(), true));
            KitSelectorGui.open(player, true);
        });

        gui.setItem(22, infoItem);
        gui.setItem(31, startBtn);

        gui.open(player);
    }
}
