package net.bharatmc.pvp.ui;

import fr.mrmicky.fastboard.FastBoard;
import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.ranking.PlayerProfile;
import org.bukkit.ChatColor;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class ScoreboardManager implements Listener {

    private final BharatPVP plugin;
    private final Map<UUID, FastBoard> boards = new HashMap<>();
    private FileConfiguration config;
    private int updateCounter = 0;


    public ScoreboardManager(BharatPVP plugin) {
        this.plugin = plugin;
        loadConfig();

        plugin.getServer().getPluginManager().registerEvents(this, plugin);
        startUpdater();
    }

    private void updateAllTablists() {
        net.kyori.adventure.text.minimessage.MiniMessage mm = net.kyori.adventure.text.minimessage.MiniMessage.miniMessage();
        
        // Header: Vibrant Gradient
        net.kyori.adventure.text.Component header = mm.deserialize("<br><gradient:#55E0FF:#329FFF><bold>BHARATMC NETWORK</bold></gradient><br><gray>Practice League <dark_gray>• <white>1.21.x<br>");
        
        for (Player player : plugin.getServer().getOnlinePlayers()) {
            // Footer: Real-time Stats
            net.kyori.adventure.text.Component footer = mm.deserialize("<br><gray>Online: <white>" + plugin.getServer().getOnlinePlayers().size() + " <dark_gray>| <gray>Ping: <green>" + player.getPing() + "ms<br><yellow>store.bharatmc.net<br>");
            
            player.sendPlayerListHeaderAndFooter(header, footer);
            
            // Format Tab Name with LuckPerms Rank
            String prefix = plugin.getLuckPermsHook().getPrefix(player);
            net.kyori.adventure.text.Component tabName = parseLegacy(prefix + player.getName());
            player.playerListName(tabName);
            
            // Handle Sorting (Teams)
            updateTabSorting(player);
        }
    }

    private void updateTabSorting(Player player) {
        org.bukkit.scoreboard.Scoreboard sb = plugin.getServer().getScoreboardManager().getMainScoreboard();
        
        // Use weight-based sorting (e.g., 001_Owner, 010_Admin, 099_Player)
        String prefix = plugin.getLuckPermsHook().getPrefix(player);
        int weight = 999;
        if (prefix.contains("Owner")) weight = 100;
        else if (prefix.contains("Admin")) weight = 200;
        else if (prefix.contains("Mod")) weight = 300;
        else if (prefix.contains("MVP")) weight = 500;
        else if (prefix.contains("VIP")) weight = 600;
        
        String teamName = String.format("%03d", weight) + player.getUniqueId().toString().substring(0, 8);
        org.bukkit.scoreboard.Team team = sb.getTeam(teamName);
        if (team == null) team = sb.registerNewTeam(teamName);
        
        if (!team.hasEntry(player.getName())) {
            // Remove from other teams first
            for (org.bukkit.scoreboard.Team other : sb.getTeams()) {
                if (other.hasEntry(player.getName())) other.removeEntry(player.getName());
            }
            team.addEntry(player.getName());
        }
        
        // Sync Team Color for Glowing
        team.color(net.kyori.adventure.text.format.NamedTextColor.GRAY);
    }

    private net.kyori.adventure.text.Component parseLegacy(String text) {
        return net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.legacyAmpersand().deserialize(text.replace("§", "&"));
    }


    private void loadConfig() {
        File file = new File(plugin.getDataFolder(), "scoreboard.yml");
        if (!file.exists()) {
            plugin.saveResource("scoreboard.yml", false);
        }
        config = YamlConfiguration.loadConfiguration(file);
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent e) {
        Player player = e.getPlayer();
        FastBoard board = new FastBoard(player);
        boards.put(player.getUniqueId(), board);
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent e) {
        Player player = e.getPlayer();
        FastBoard board = boards.remove(player.getUniqueId());
        if (board != null) {
            board.delete();
        }
    }

    private void startUpdater() {
        plugin.getServer().getScheduler().runTaskTimer(plugin, () -> {
            updateCounter++;
            
            for (Player player : plugin.getServer().getOnlinePlayers()) {
                PlayerProfile profile = plugin.getRankingManager().getProfile(player.getUniqueId());
                boolean wanted = profile == null || profile.getSetting("SCOREBOARD");

                FastBoard board = boards.get(player.getUniqueId());

                if (wanted) {
                    if (board == null) {
                        board = new FastBoard(player);
                        boards.put(player.getUniqueId(), board);
                    }
                    updateBoard(board);
                } else {
                    if (board != null) {
                        board.delete();
                        boards.remove(player.getUniqueId());
                    }
                }
            }

            // Optimization: Update Tablist sorting only every 5 seconds (100 ticks)
            if (updateCounter >= 5) {
                updateAllTablists();
                updateCounter = 0;
            }
        }, 0L, 20L); // 1s update frequency for boards
    }


    private void updateBoard(FastBoard board) {
        Player player = board.getPlayer();
        String type = plugin.getServerType();

        if ("LOBBY".equalsIgnoreCase(type)) {
            if (plugin.getQueueManager() != null && plugin.getQueueManager().isQueuing(player)) {
                renderBoard(board, player, "boards.lobby-queued");
            } else {
                renderBoard(board, player, "boards.lobby-idle");
            }
        } else if ("ARENA".equalsIgnoreCase(type)) {
            // Check if in FFA mode (dedicated FFA or Arena-as-FFA)
            if (player.getWorld().getName().startsWith("ffa_")) {
                renderBoard(board, player, "boards.arena-ffa");
            } else {
                renderBoard(board, player, "boards.arena-duels");
            }
        } else if ("FFA".equalsIgnoreCase(type)) {
            renderBoard(board, player, "boards.arena-ffa");
        }
    }

    private void renderBoard(FastBoard board, Player player, String path) {
        String title = config.getString(path + ".title", "&b&lBHARATPVP");
        List<String> rawLines = config.getStringList(path + ".lines");
        List<String> parsedLines = new ArrayList<>();

        PlayerProfile profile = plugin.getRankingManager().getProfile(player.getUniqueId());

        for (String line : rawLines) {
            // 1. Global / Lobby Replacements
            if (profile != null) {
                String tierDesc = profile.getTierName().replace("§", "&");
                line = line.replace("<tier>", tierDesc)
                        .replace("<elo>", String.valueOf(profile.getElo()))
                        .replace("<kills>", String.valueOf(profile.getKills()))
                        .replace("<deaths>", String.valueOf(profile.getDeaths()));
            }

            // 2. Queue Logic
            if (plugin.getQueueManager() != null && plugin.getQueueManager().isQueuing(player)) {
                net.bharatmc.pvp.matchmaking.QueueManager.QueueEntry entry = plugin.getQueueManager().getEntry(player);
                if (entry != null) {
                    long elapsed = (System.currentTimeMillis() - entry.startTime()) / 1000;
                    line = line.replace("<mode>", entry.mode())
                            .replace("<time>", elapsed + "s")
                            .replace("<tolerance>", "±" + entry.maxEloDiff());
                }
            }

            // 3. Duel / Arena Logic
            if (plugin.getCombatManager() != null) {
                net.bharatmc.pvp.arena.CombatManager.DuelMatch match = plugin.getCombatManager().getMatch(player);
                if (match != null) {
                    Player opponent = org.bukkit.Bukkit
                            .getPlayer(match.p1.equals(player.getUniqueId()) ? match.p2 : match.p1);
                    double health = opponent != null ? opponent.getHealth() : 0;
                    String hpColor = health > 14 ? "&a" : (health > 7 ? "&e" : "&c");

                    line = line.replace("<opponent>", opponent != null ? opponent.getName() : "None")
                            .replace("<hp>", String.format("%.1f", health))
                            .replace("<hp_color>", hpColor)
                            .replace("<ping>", String.valueOf(opponent != null ? opponent.getPing() : 0))
                            .replace("<mode>", match.getMode())
                            .replace("<arena_name>", match.getArenaName());

                    long duelTime = (System.currentTimeMillis() - match.getStartTime()) / 1000;
                    line = line.replace("<time>", (duelTime / 60) + ":" + String.format("%02d", duelTime % 60));
                }
            }

            // 4. FFA Logic
            if ("FFA".equalsIgnoreCase(plugin.getServerType()) || player.getWorld().getName().startsWith("ffa_")) {
                line = line.replace("<alive>", String.valueOf(player.getWorld().getPlayers().size()))
                        .replace("<streak>", String.valueOf(
                                plugin.getFfaManager() != null ? plugin.getFfaManager().getStreak(player) : 0));
            }

            // 5. Final PAPI check
            if (org.bukkit.Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
                line = me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(player, line);
            }

            parsedLines.add(ChatColor.translateAlternateColorCodes('&', line));
        }

        board.updateTitle(ChatColor.translateAlternateColorCodes('&', title));
        board.updateLines(parsedLines);
    }
}
