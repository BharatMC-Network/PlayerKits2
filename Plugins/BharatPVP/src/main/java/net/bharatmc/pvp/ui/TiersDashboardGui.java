package net.bharatmc.pvp.ui;

import dev.triumphteam.gui.builder.item.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.ranking.PlayerProfile;
import net.bharatmc.pvp.utils.ItemUtils;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.Material;
import org.bukkit.entity.Player;

public class TiersDashboardGui {

    private static final LegacyComponentSerializer LEGACY = LegacyComponentSerializer.legacySection();

    public static void open(Player player) {
        Gui gui = Gui.gui()
                .title(LEGACY.deserialize("§8§lTiers Dashboard"))
                .rows(6)
                .disableAllInteractions()
                .create();

        gui.getFiller().fillBorder(net.bharatmc.pvp.utils.GuiUtils.GRAY_GLASS);

        BharatPVP plugin = BharatPVP.getInstance();
        PlayerProfile profile = plugin.getRankingManager().getProfile(player.getUniqueId());

        if (profile == null) {
            player.sendMessage("§cProfile not loaded. Please relog.");
            return;
        }

        // Global Profile Item
        dev.triumphteam.gui.guis.GuiItem globalItem = ItemBuilder.from(ItemUtils.create(Material.NETHER_STAR,
                "§6§lGlobal Profile",
                "§7Overall ELO: §b" + profile.getGlobalElo(),
                "§7Overall Tier: " + profile.getTierName("global"),
                " ",
                "§7Global Wins: §a" + profile.getGlobalWins(),
                "§7Global Losses: §c" + profile.getGlobalLosses(),
                " ",
                "§7Ranked Placements: §e" + profile.getPlacementMatchesPlayed() + " Matches",
                "§7Unranked Played: §e" + profile.getUnrankedMatches() + " Matches"
        )).asGuiItem();
        
        gui.setItem(4, globalItem);

        // Ranked Kits
        int slot = 19;
        for (String kitId : plugin.getKitManager().getKits()) {
            net.bharatmc.pvp.database.DatabaseManager.ServerKitData dbKit = plugin.getKitManager().getKitData(kitId);
            if (dbKit == null || !dbKit.rankedEnabled()) continue;

            String displayName = dbKit.displayName() != null ? dbKit.displayName() : kitId;
            Material mat = Material.matchMaterial(dbKit.icon());
            if (mat == null) mat = Material.DIAMOND_SWORD;

            int elo = profile.getStats(kitId).elo;
            String tierName = profile.getTierName(kitId);
            int wins = profile.getStats(kitId).wins;
            int matches = profile.getStats(kitId).matches;
            int losses = matches - wins;

            dev.triumphteam.gui.guis.GuiItem kitItem = ItemBuilder.from(ItemUtils.create(mat,
                    "§e§l" + displayName + " Tier",
                    "§7ELO: §b" + elo,
                    "§7Tier: " + tierName,
                    " ",
                    "§7Matches Played: §f" + matches,
                    "§7Wins: §a" + wins,
                    "§7Losses: §c" + losses
            )).asGuiItem();

            gui.setItem(slot, kitItem);
            
            slot++;
            if (slot == 26 || slot == 35 || slot == 44) slot += 2; // skip borders
        }

        gui.open(player);
    }
}
