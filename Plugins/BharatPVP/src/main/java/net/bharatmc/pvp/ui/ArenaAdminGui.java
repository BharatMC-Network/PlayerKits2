package net.bharatmc.pvp.ui;

import dev.triumphteam.gui.builder.item.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.database.ArenaMeta;
import net.bharatmc.pvp.utils.ItemUtils;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.Material;
import org.bukkit.entity.Player;

import java.util.List;

public class ArenaAdminGui {

    private static final LegacyComponentSerializer LEGACY = LegacyComponentSerializer.legacySection();

    public static void open(Player player) {
        Gui gui = Gui.gui()
                .title(LEGACY.deserialize("§8Arena Management Suite"))
                .rows(6)
                .disableAllInteractions()
                .create();

        // Fetch all arenas from DB
        List<ArenaMeta> arenas = BharatPVP.getInstance().getDatabaseManager().loadAllArenas();

        for (ArenaMeta arena : arenas) {
            Material mat = Material.matchMaterial(arena.getIconMaterial());
            if (mat == null) mat = Material.GRASS_BLOCK;

            gui.addItem(ItemBuilder.from(ItemUtils.create(mat,
                    "§e§l" + arena.getDisplayName(),
                    "§7ID: §f" + arena.getName(),
                    "§7Author: §b" + arena.getAuthor(),
                    "§7Type: §d" + arena.getArenaType(),
                    " ",
                    "§7Modes: §f" + String.join(", ", arena.getModes()),
                    " ",
                    "§eClick to edit settings!"
            )).asGuiItem(event -> {
                openArenaEditor(player, arena.getName());
            }));
        }

        gui.open(player);
    }

    public static void openArenaEditor(Player player, String arenaName) {
        Gui gui = Gui.gui()
                .title(LEGACY.deserialize("§8Editing: §0" + arenaName))
                .rows(6)
                .disableAllInteractions()
                .create();

        // Fetch meta
        ArenaMeta meta = BharatPVP.getInstance().getDatabaseManager().loadArena(arenaName);
        if (meta == null) {
            player.sendMessage("§cArena data not found!");
            return;
        }

        // --- Layout Items ---
        gui.setItem(11, ItemBuilder.from(ItemUtils.create(Material.RED_STAINED_GLASS_PANE,
                "§c§lSet Corner 1",
                "§7Sets the first boundary point to", "§7your current location."
        )).asGuiItem(event -> player.performCommand("arena corner1 " + arenaName)));

        gui.setItem(13, ItemBuilder.from(ItemUtils.create(Material.BLUE_STAINED_GLASS_PANE,
                "§b§lSet Corner 2",
                "§7Sets the second boundary point to", "§7your current location."
        )).asGuiItem(event -> player.performCommand("arena corner2 " + arenaName)));

        gui.setItem(20, ItemBuilder.from(ItemUtils.create(Material.LADDER,
                "§a§lSet Spawn 1", "§7Sets the primary spawn point."
        )).asGuiItem(event -> player.performCommand("arena spawn1 " + arenaName)));

        gui.setItem(22, ItemBuilder.from(ItemUtils.create(Material.VINE,
                "§a§lSet Spawn 2", "§7Sets the secondary spawn point."
        )).asGuiItem(event -> player.performCommand("arena spawn2 " + arenaName)));

        gui.setItem(31, ItemBuilder.from(ItemUtils.create(Material.ANVIL,
                "§e§lChange Type", "§7Current: §f" + meta.getArenaType(), "", "§7Click to cycle: §6NORMAL§7, §6SUMO§7, §6BOX"
        )).asGuiItem(event -> player.performCommand("arena type " + arenaName + " NORMAL")));

        gui.setItem(40, ItemBuilder.from(ItemUtils.create(Material.WRITABLE_BOOK,
                "§d§lTeleport to Arena", "§7Instantly jump to the arena world."
        )).asGuiItem(event -> player.performCommand("arena tp " + arenaName)));

        gui.setItem(49, ItemBuilder.from(ItemUtils.create(Material.EMERALD_BLOCK,
                "§a§lClose Management", "§7Return to the main list."
        )).asGuiItem(event -> open(player)));

        gui.open(player);
    }
}
