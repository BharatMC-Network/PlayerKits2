package net.bharatmc.pvp.ui;

import dev.triumphteam.gui.builder.item.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import net.bharatmc.pvp.utils.ItemUtils;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.Material;
import org.bukkit.entity.Player;

public class ModeSelectorGui {

    private static final LegacyComponentSerializer LEGACY = LegacyComponentSerializer.legacySection();

    public static void open(Player player) {
        Gui gui = Gui.gui()
                .title(LEGACY.deserialize("§8§lBHARATPVP §r§8» §7Select Mode"))
                .rows(6)
                .disableAllInteractions()
                .create();

        gui.getFiller().fill(net.bharatmc.pvp.utils.GuiUtils.GRAY_GLASS);
        net.bharatmc.pvp.utils.GuiUtils.fillBorders(gui);


        // Unranked
        gui.setItem(11, ItemBuilder.from(ItemUtils.create(Material.IRON_SWORD,
                "§a§lUNRANKED",
                "§7Casual duels with no rating.",
                " ",
                "§eClick to pick a kit!"
        )).asGuiItem(event -> {
            KitSelectorGui.open(player, false);
        }));


        // Ranked
        gui.setItem(13, ItemBuilder.from(ItemUtils.create(Material.DIAMOND_SWORD,
                "§6§lRANKED",
                "§7Competitive duels that affect your ELO.",
                " ",
                "§eClick to pick a kit!"
        )).asGuiItem(event -> {
            KitSelectorGui.open(player, true);
        }));


        // FFA
        gui.setItem(15, ItemBuilder.from(ItemUtils.create(Material.TNT,
                "§c§lFREE-FOR-ALL (FFA)",
                "§7Jump into the pit and start fighting.",
                "§7Instantly respawn and gear up.",
                " ",
                "§eClick to join!"
        )).asGuiItem(event -> {
            player.sendMessage("§eSending you to the FFA pits...");
            // Logic to send to FFA server
        }));


        gui.open(player);
    }
}
