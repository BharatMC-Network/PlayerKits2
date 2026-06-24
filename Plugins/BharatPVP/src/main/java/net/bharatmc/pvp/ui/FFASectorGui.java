package net.bharatmc.pvp.ui;

import dev.triumphteam.gui.builder.item.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.arena.MapManager;
import net.bharatmc.pvp.utils.GuiUtils;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import net.bharatmc.pvp.utils.ItemUtils;

public class FFASectorGui {

    private static final LegacyComponentSerializer LEGACY = LegacyComponentSerializer.legacySection();

    public static void open(Player player) {
        Gui gui = Gui.gui()
                .title(LEGACY.deserialize("§8Select FFA Arena"))
                .rows(6)
                .disableAllInteractions()
                .create();

        GuiUtils.fillBorders(gui);
        gui.getFiller().fill(GuiUtils.GRAY_GLASS);

        BharatPVP plugin = BharatPVP.getInstance();
        for (MapManager.ArenaTemplate template : plugin.getMapManager().getTemplates().values()) {
            if (!"FFA".equalsIgnoreCase(template.arenaType)) continue;

            Material mat = Material.matchMaterial(plugin.getConfig().getString("kits." + (template.allowedModes.isEmpty() ? "nodebuff" : template.allowedModes.get(0).toLowerCase()) + ".icon", "IRON_SWORD"));
            if (mat == null) mat = Material.IRON_SWORD;

            gui.addItem(ItemBuilder.from(ItemUtils.create(mat,
                    "§a§l" + template.name.toUpperCase(),
                    "§7Mode: §f" + (template.allowedModes.isEmpty() ? "Default" : String.join(", ", template.allowedModes)),
                    " ",
                    "§eClick to join!"
            )).asGuiItem(event -> {
                player.performCommand("ffa join " + template.name);
                player.closeInventory();
            }));
        }

        gui.open(player);
    }
}
