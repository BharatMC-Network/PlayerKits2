package net.bharatmc.pvp.commands;

import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.ranking.PlayerProfile;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Default;
import revxrsal.commands.annotation.Description;

import java.util.List;

public class HistoryCommand {

    private final BharatPVP plugin;

    public HistoryCommand(BharatPVP plugin) {
        this.plugin = plugin;
    }

    @Command({"history", "matchhistory"})
    @Description("View your last 10 match results")
    public void history(Player player, @Default("me") String targetName) {
        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            java.util.UUID targetUuid;
            String displayName;

            if (targetName.equalsIgnoreCase("me")) {
                targetUuid = player.getUniqueId();
                displayName = player.getName();
            } else {
                Player t = Bukkit.getPlayer(targetName);
                if (t != null) {
                    targetUuid = t.getUniqueId();
                    displayName = t.getName();
                } else {
                    // Try offline lookup from DB
                    targetUuid = plugin.getDatabaseManager().getUUIDByName(targetName);
                    displayName = targetName;
                    if (targetUuid == null) {
                        player.sendMessage("§cPlayer not found.");
                        return;
                    }
                }
            }

            List<net.bharatmc.pvp.database.DatabaseManager.MatchRecord> records =
                    plugin.getDatabaseManager().getMatchHistory(targetUuid, 10);

            plugin.getServer().getGlobalRegionScheduler().run(plugin, t -> {
                player.sendMessage(Component.text("─────────────────────────────────────────", NamedTextColor.DARK_GRAY));
                player.sendMessage(Component.text(" Match History — " + displayName, NamedTextColor.GOLD, TextDecoration.BOLD));
                player.sendMessage(Component.text("─────────────────────────────────────────", NamedTextColor.DARK_GRAY));

                if (records.isEmpty()) {
                    player.sendMessage(Component.text(" No matches found.", NamedTextColor.GRAY));
                } else {
                    for (net.bharatmc.pvp.database.DatabaseManager.MatchRecord r : records) {
                        boolean won = r.winnerId().equals(targetUuid);
                        NamedTextColor resultColor = won ? NamedTextColor.GREEN : NamedTextColor.RED;
                        String resultLabel = won ? "WIN " : "LOSS";

                        String opponentName = won ? r.loserName() : r.winnerName();
                        int eloChange = won ? r.eloChange() : -r.eloChange();
                        String eloStr = (eloChange >= 0 ? "§a+" : "§c") + eloChange;

                        String duration = formatDuration(r.durationSeconds());

                        Component line = Component.text(" [" + resultLabel + "] ", resultColor, TextDecoration.BOLD)
                                .append(Component.text(r.mode() + " vs ", NamedTextColor.WHITE))
                                .append(Component.text(opponentName, NamedTextColor.AQUA))
                                .append(Component.text("  " + eloStr + " §7(" + duration + ")", NamedTextColor.GRAY))
                                .hoverEvent(HoverEvent.showText(
                                        Component.text("Arena: " + r.arenaName() + "\nDate: " + r.timestamp(), NamedTextColor.GRAY)
                                ))
                                .clickEvent(ClickEvent.runCommand("/viewinv " + (won ? r.loserId() : r.winnerId())));

                        player.sendMessage(line);
                    }
                }
                player.sendMessage(Component.text("─────────────────────────────────────────", NamedTextColor.DARK_GRAY));
            });
        });
    }

    private String formatDuration(int seconds) {
        int m = seconds / 60;
        int s = seconds % 60;
        return m + "m " + s + "s";
    }
}
