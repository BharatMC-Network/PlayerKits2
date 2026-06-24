package net.bharatmc.pvp.ui;

import dev.triumphteam.gui.builder.item.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.ranking.PlayerProfile;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.entity.Player;

public class TrimEditorGui {

    public static void openArmorSelector(Player player) {
        Gui gui = Gui.gui()
                .title(Component.text("§8Select Armor Piece to Trim"))
                .rows(3)
                .create();

        gui.getFiller().fill(ItemBuilder.from(Material.BLACK_STAINED_GLASS_PANE).name(Component.empty()).asGuiItem());

        gui.setItem(11, ItemBuilder.from(Material.DIAMOND_HELMET).name(Component.text("§b§lHelmet")).asGuiItem(e -> openPatternSelector(player, "HELMET")));
        gui.setItem(12, ItemBuilder.from(Material.DIAMOND_CHESTPLATE).name(Component.text("§b§lChestplate")).asGuiItem(e -> openPatternSelector(player, "CHESTPLATE")));
        gui.setItem(14, ItemBuilder.from(Material.DIAMOND_LEGGINGS).name(Component.text("§b§lLeggings")).asGuiItem(e -> openPatternSelector(player, "LEGGINGS")));
        gui.setItem(15, ItemBuilder.from(Material.DIAMOND_BOOTS).name(Component.text("§b§lBoots")).asGuiItem(e -> openPatternSelector(player, "BOOTS")));

        gui.open(player);
    }

    private static void openPatternSelector(Player player, String armorPiece) {
        Gui gui = Gui.gui()
                .title(Component.text("§8Select a Pattern"))
                .rows(5)
                .create();

        gui.getFiller().fillBorder(ItemBuilder.from(Material.BLACK_STAINED_GLASS_PANE).name(Component.empty()).asGuiItem());

        String[] patterns = {"sentry", "dune", "coast", "wild", "ward", "eye", "vex", "tide", "snout", "rib", "spire", "wayfinder", "shaper", "silence", "raiser", "host"};
        
        for (String pat : patterns) {
            String perm = "bharatpvp.trim.pattern." + pat;
            boolean hasPerm = player.hasPermission(perm);
            
            Material mat = hasPerm ? Material.NETHERITE_UPGRADE_SMITHING_TEMPLATE : Material.BARRIER;
            String color = hasPerm ? "§a" : "§c";
            
            gui.addItem(ItemBuilder.from(mat)
                    .name(Component.text(color + "§l" + pat.toUpperCase()))
                    .lore(Component.text(hasPerm ? "§7Click to select this pattern." : "§cYou don't own this pattern."))
                    .asGuiItem(e -> {
                        if (hasPerm) {
                            openMaterialSelector(player, armorPiece, pat);
                        } else {
                            player.sendMessage("§cYou don't have permission to use the " + pat + " trim pattern!");
                            player.closeInventory();
                        }
                    }));
        }
        gui.open(player);
    }

    private static void openMaterialSelector(Player player, String armorPiece, String pattern) {
        Gui gui = Gui.gui()
                .title(Component.text("§8Select Ingot / Color"))
                .rows(3)
                .create();

        gui.getFiller().fillBorder(ItemBuilder.from(Material.BLACK_STAINED_GLASS_PANE).name(Component.empty()).asGuiItem());

        Material[] materials = {Material.AMETHYST_SHARD, Material.COPPER_INGOT, Material.DIAMOND, Material.GOLD_INGOT, Material.EMERALD, Material.IRON_INGOT, Material.LAPIS_LAZULI, Material.NETHERITE_INGOT, Material.REDSTONE, Material.QUARTZ};
        String[] matNames = {"amethyst", "copper", "diamond", "gold", "emerald", "iron", "lapis", "netherite", "redstone", "quartz"};

        for (int i = 0; i < materials.length; i++) {
            String matName = matNames[i];
            String perm = "bharatpvp.trim.material." + matName;
            boolean hasPerm = player.hasPermission(perm);

            Material mat = hasPerm ? materials[i] : Material.BARRIER;
            String color = hasPerm ? "§a" : "§c";

            gui.addItem(ItemBuilder.from(mat)
                    .name(Component.text(color + "§l" + matName.toUpperCase()))
                    .lore(Component.text(hasPerm ? "§7Click to apply!" : "§cYou don't own this material."))
                    .asGuiItem(e -> {
                        if (hasPerm) {
                            PlayerProfile profile = BharatPVP.getInstance().getRankingManager().getProfile(player.getUniqueId());
                            profile.setArmorTrim(armorPiece, pattern + ":" + matName);
                            player.sendMessage("§aSuccessfully applied " + pattern.toUpperCase() + " (" + matName.toUpperCase() + ") to your " + armorPiece + "!");
                            player.closeInventory();
                        } else {
                            player.sendMessage("§cYou don't have permission to use the " + matName + " material!");
                            player.closeInventory();
                        }
                    }));
        }
        gui.open(player);
    }
}
