package net.bharatmc.pvp.ui;

import dev.triumphteam.gui.builder.item.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.ranking.PlayerProfile;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;

import java.util.List;

public class LeaderboardGui {

    public static void open(Player player) {
        Gui gui = Gui.gui()
                .title(Component.text("§8Global Top 10 Leaderboard"))
                .rows(3)
                .create();

        gui.getFiller().fill(ItemBuilder.from(Material.BLACK_STAINED_GLASS_PANE).name(Component.empty()).asGuiItem());

        // Fetch top players async
        BharatPVP.getInstance().getServer().getAsyncScheduler().runNow(BharatPVP.getInstance(), task -> {
            List<PlayerProfile> leaders = BharatPVP.getInstance().getRankingManager().getTopPlayers(10);

            BharatPVP.getInstance().getServer().getGlobalRegionScheduler().run(BharatPVP.getInstance(), t -> {
                int[] slots = {10, 11, 12, 13, 14, 15, 16, 19, 20, 21};
                
                for (int i = 0; i < leaders.size() && i < slots.length; i++) {
                    PlayerProfile p = leaders.get(i);
                    String name = Bukkit.getOfflinePlayer(p.getUuid()).getName();
                    if (name == null) name = "Unknown";

                    gui.setItem(slots[i], ItemBuilder.from(Material.PLAYER_HEAD)
                            .name(Component.text("§e#" + (i + 1) + " §6§l" + name))
                            .lore(
                                    Component.text("§7Elo: §b" + p.getElo()),
                                    Component.text("§7Tier: §f" + p.getTierName()),
                                    Component.text("§7Playstyle: §d" + p.getPlaystyle())
                            ).asGuiItem());
                }
                gui.open(player);
            });
        });
    }
}
