package net.bharatmc.pvp.commands;

import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.ranking.PlayerProfile;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Subcommand;
import revxrsal.commands.annotation.Named;
import revxrsal.commands.bukkit.annotation.CommandPermission;

import org.bukkit.entity.Player;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;

@Command("duel")
public class DuelCommand {

    private final BharatPVP plugin;

    public DuelCommand(BharatPVP plugin) {
        this.plugin = plugin;
    }

    @Command("duel")
    @Subcommand("help")
    public void help(Player player) {
        player.sendMessage(" §8§l» §6§lDuel & Matchmaking");
        player.sendMessage(" §e/duel <player> §7- Challenge a player");
        player.sendMessage(" §e/duel queue §7- Join matchmaking");
        player.sendMessage(" §e/duel leave §7- Quit current queue");
        player.sendMessage(" §e/duel stats §7- View your Elo/Wins");
        player.sendMessage(" §e/duel accept/reject §7- Respond to invite");
    }

    @Subcommand("queue")
    @CommandPermission("bharatpvp.command.duel")
    public void queueMatch(Player player, @Named("mode") String mode, @Named("ranked") boolean ranked) {

        if (!"LOBBY".equalsIgnoreCase(plugin.getServerType())) {
            player.sendMessage(Component.text("You can only queue from a Lobby server!", NamedTextColor.RED));
            return;
        }

        PlayerProfile profile = plugin.getRankingManager().getProfile(player.getUniqueId());
        
        if (profile == null) {
            player.sendMessage(Component.text("Error finding your stat profile. Please relog.", NamedTextColor.RED));
            return;
        }

        if (ranked && profile.getUnrankedMatches() < 10) {
            int needed = 10 - profile.getUnrankedMatches();
            player.sendMessage(Component.text("LOCKED! ", NamedTextColor.RED, net.kyori.adventure.text.format.TextDecoration.BOLD)
                    .append(Component.text("You must play " + needed + " more Unranked matches before unlocking Ranked!", NamedTextColor.GRAY)));
            plugin.getRankingManager().playSound(player, org.bukkit.Sound.ENTITY_VILLAGER_NO, 1.0f);
            return;
        }

        if (ranked && profile.getPlacementMatchesPlayed() == 0 && !player.hasMetadata("SEEN_RANKED_TUTORIAL")) {
            net.bharatmc.pvp.ui.TutorialGui.open(player);
            return;
        }
        
        plugin.getQueueManager().addPlayerToQueue(
                player,
                mode,
                ranked,
                profile.getElo(),
                profile.getTier()
        );
    }

    @Command("duel")
    public void challengePlayer(Player player, String targetName) {
        if (player.getName().equalsIgnoreCase(targetName)) {
            player.sendMessage(Component.text("You cannot duel yourself!", NamedTextColor.RED));
            return;
        }

        Player target = org.bukkit.Bukkit.getPlayer(targetName);
        if (target != null) {
            net.bharatmc.pvp.ui.DuelKitSelectorGui.open(player, target);
        } else {
            // Check Redis
            plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
                String server = plugin.getRedisManager().getPlayerServer(targetName);
                if (server == null) {
                    player.sendMessage(Component.text("Player " + targetName + " is not online.", NamedTextColor.RED));
                    return;
                }
                
                // For cross-server duels, we'll open the selector locally then send a remote request
                plugin.getServer().getGlobalRegionScheduler().run(plugin, t -> {
                     net.bharatmc.pvp.ui.DuelKitSelectorGui.open(player, null, targetName);
                });
            });
        }
    }


    @Subcommand("accept")
    public void acceptDuel(Player player, String targetName) {
        plugin.getDuelRequestManager().acceptRequest(player, targetName);
    }

    @Subcommand("reject")
    public void rejectDuel(Player player, String targetName) {
        plugin.getDuelRequestManager().rejectRequest(player, targetName);
    }


    @Subcommand("leave")
    public void leaveQueue(Player player) {
        plugin.getQueueManager().removePlayerFromQueue(player);
        player.sendMessage(Component.text("You have left the queue.", NamedTextColor.YELLOW));
    }

    @Subcommand("top")
    public void openLeaderboard(Player player) {
        net.bharatmc.pvp.ui.LeaderboardGui.open(player);
    }

    @Subcommand("stats")
    public void showStats(Player player) {
        PlayerProfile profile = plugin.getRankingManager().getProfile(player.getUniqueId());
        if (profile == null) return;
        
        player.sendMessage(Component.text("--- Your Stats ---", NamedTextColor.GOLD));
        player.sendMessage(Component.text(" Elo: ", NamedTextColor.GRAY).append(Component.text(profile.getElo(), NamedTextColor.AQUA)));
        player.sendMessage(Component.text(" Tier: ", NamedTextColor.GRAY).append(Component.text(profile.getTierName(), NamedTextColor.WHITE)));
        player.sendMessage(Component.text(" Playstyle: ", NamedTextColor.GRAY).append(Component.text(profile.getPlaystyle(), NamedTextColor.LIGHT_PURPLE)));
        player.sendMessage(Component.text(" Placements: ", NamedTextColor.GRAY).append(Component.text(profile.getPlacementMatchesPlayed() + "/5", NamedTextColor.YELLOW)));
    }
}
