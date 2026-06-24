package net.bharatmc.pvp.commands;

import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.arena.MapManager;
import net.bharatmc.pvp.party.Party;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.annotation.Subcommand;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Command("party")
public class PartyCommand {

    private final BharatPVP plugin;
    // pending party vs party challenges: challengerLeader → (targetLeader, mode)
    private final ConcurrentHashMap<UUID, PendingChallenge> pendingChallenges = new ConcurrentHashMap<>();

    public PartyCommand(BharatPVP plugin) {
        this.plugin = plugin;
    }

    @Subcommand("create")
    @Description("Create a new party")
    public void create(Player player) {
        plugin.getPartyManager().createParty(player);
    }

    @Subcommand("invite")
    @Description("Invite a player to your party")
    public void invite(Player player, String targetName) {
        plugin.getPartyManager().sendInvite(player, targetName);
    }

    @Subcommand("join")
    @Description("Join a party by leader name")
    public void join(Player player, String leaderName) {
        plugin.getPartyManager().joinParty(player, leaderName);
    }

    @Subcommand("leave")
    @Description("Leave your current party")
    public void leave(Player player) {
        plugin.getPartyManager().leaveParty(player);
    }

    @Subcommand("disband")
    @Description("Disband your party (leader only)")
    public void disband(Player player) {
        String leaderStr = plugin.getPartyManager().getPartyLeader(player.getUniqueId());
        if (leaderStr == null || !leaderStr.equals(player.getUniqueId().toString())) {
            player.sendMessage("§cYou are not a party leader.");
            return;
        }
        plugin.getPartyManager().disbandParty(player.getUniqueId());
    }

    private final ConcurrentHashMap<UUID, Long> announceCooldowns = new ConcurrentHashMap<>();

    @Subcommand("announce")
    @Description("Broadcasts a party invite to the entire server. (VIP+)")
    public void announce(Player player) {
        if (!player.hasPermission("bharatpvp.party.announce")) {
            player.sendMessage("§cYou do not have permission to announce your party.");
            return;
        }
        
        String leaderStr = plugin.getPartyManager().getPartyLeader(player.getUniqueId());
        if (leaderStr == null || !leaderStr.equals(player.getUniqueId().toString())) {
            player.sendMessage("§cYou must be a party leader to announce the party.");
            return;
        }
        
        long lastAnnounce = announceCooldowns.getOrDefault(player.getUniqueId(), 0L);
        long cooldownLeft = (lastAnnounce + 180000) - System.currentTimeMillis(); // 3 minutes
        if (cooldownLeft > 0) {
            player.sendMessage("§cYou must wait " + (cooldownLeft / 1000) + " seconds before announcing again.");
            return;
        }
        
        announceCooldowns.put(player.getUniqueId(), System.currentTimeMillis());
        
        // Ensure the invite node is active for 60 seconds for anyone to click
        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            try {
                var conn = plugin.getRedisManager().pubSubConnection.sync();
                conn.setex("pvp:party_announce:" + player.getName().toLowerCase(), 60, leaderStr);
                
                // Broadcast to server
                net.kyori.adventure.text.Component msg = net.kyori.adventure.text.Component.text("§8[§bParty§8] §e" + player.getName() + " §7is hosting a party! ")
                    .append(net.kyori.adventure.text.Component.text("§a§l[CLICK TO JOIN]")
                        .clickEvent(net.kyori.adventure.text.event.ClickEvent.runCommand("/party join " + player.getName()))
                        .hoverEvent(net.kyori.adventure.text.event.HoverEvent.showText(net.kyori.adventure.text.Component.text("§7Click to join " + player.getName() + "'s party!"))));
                        
                for (Player p : org.bukkit.Bukkit.getOnlinePlayers()) {
                    p.sendMessage(msg);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    @Subcommand("duel")
    @Description("Challenge another party to a duel. Usage: /party duel <leaderName> [mode]")
    public void duel(Player player, String opponentLeaderName, @revxrsal.commands.annotation.Default("NoDebuff") String mode) {
        // Validate you're a party leader
        String yourLeaderStr = plugin.getPartyManager().getPartyLeader(player.getUniqueId());
        if (yourLeaderStr == null || !yourLeaderStr.equals(player.getUniqueId().toString())) {
            player.sendMessage("§cYou must be a party leader to challenge another party.");
            return;
        }

        Player opponentLeader = Bukkit.getPlayer(opponentLeaderName);
        if (opponentLeader == null) {
            player.sendMessage("§cThat player is not online.");
            return;
        }

        String theirLeaderStr = plugin.getPartyManager().getPartyLeader(opponentLeader.getUniqueId());
        if (theirLeaderStr == null || !theirLeaderStr.equals(opponentLeader.getUniqueId().toString())) {
            player.sendMessage("§c" + opponentLeaderName + " is not a party leader.");
            return;
        }

        // Check if challenge already accepted
        PendingChallenge existing = pendingChallenges.get(opponentLeader.getUniqueId());
        if (existing != null && existing.challengerLeader.equals(player.getUniqueId())) {
            player.sendMessage("§cYou already sent a challenge to that party.");
            return;
        }

        // Check if the OTHER party challenged US — if so, accept
        PendingChallenge incoming = pendingChallenges.get(player.getUniqueId());
        if (incoming != null && incoming.challengerLeader.equals(opponentLeader.getUniqueId())) {
            pendingChallenges.remove(player.getUniqueId());
            startPartyDuel(player, opponentLeader, incoming.mode);
            return;
        }

        // New challenge
        PendingChallenge challenge = new PendingChallenge(player.getUniqueId(), mode);
        pendingChallenges.put(opponentLeader.getUniqueId(), challenge);

        // Expire after 60s
        plugin.getServer().getAsyncScheduler().runDelayed(plugin, t ->
            pendingChallenges.remove(opponentLeader.getUniqueId(), challenge),
            60, java.util.concurrent.TimeUnit.SECONDS
        );

        player.sendMessage("§eParty duel challenge sent to §b" + opponentLeaderName + " §efrom §b/party duel " + player.getName() + "§e.");
        opponentLeader.sendMessage("");
        opponentLeader.sendMessage("§b§lPARTY DUEL! §f" + player.getName() + "§e's party challenges yours (" + mode + ").");
        opponentLeader.sendMessage("§7Type §a/party duel " + player.getName() + " §7to accept! §8(60s)");
    }

    private void startPartyDuel(Player acceptorLeader, Player challengerLeader, String mode) {
        Party acceptorParty = plugin.getPartyManager().getParty(acceptorLeader.getUniqueId());
        Party challengerParty = plugin.getPartyManager().getParty(challengerLeader.getUniqueId());

        if (acceptorParty == null || challengerParty == null) {
            acceptorLeader.sendMessage("§cOne of the parties is no longer valid.");
            return;
        }

        // For simplicity, start a 1v1 between the two leaders using the party duel arena
        // Full N-vs-N support would require a dedicated multi-player arena type
        String templateName = plugin.getMapManager().getRandomArena(mode);
        MapManager.ArenaTemplate template = plugin.getMapManager().getTemplate(templateName);

        if (template == null) {
            acceptorLeader.sendMessage("§cNo arenas available for mode: " + mode);
            return;
        }

        String matchWorld = "match-" + UUID.randomUUID().toString().substring(0, 8);
        plugin.getMapManager().generateArena(matchWorld, templateName, world -> {
            if (world == null) { acceptorLeader.sendMessage("§cFailed to generate arena."); return; }

            // Broadcast to both parties
            broadcastToParty(acceptorParty, "§aParty duel starting! §eMode: §b" + mode);
            broadcastToParty(challengerParty, "§aParty duel starting! §eMode: §b" + mode);

            // Start 1v1 between leaders (expand later for full party mode)
            plugin.getCombatManager().startMatch(acceptorLeader, challengerLeader, mode, world.getName(), templateName, false);
        });
    }

    private void broadcastToParty(Party party, String message) {
        for (UUID memberId : party.getMembers()) {
            Player member = Bukkit.getPlayer(memberId);
            if (member != null) member.sendMessage(message);
        }
    }

    private record PendingChallenge(UUID challengerLeader, String mode) {}
}
