package com.sryel.bharatcore.vote;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Isolated Voting Module for BharatCore.
 * Encapsulates /vote, join vote reminders, vote party tracking, and admin vote testing.
 */
public class VoteModule implements Listener, CommandExecutor, TabCompleter {

    private final BharatCore plugin;
    private org.bukkit.configuration.file.FileConfiguration voteConfig;
    private java.io.File voteFile;

    private boolean enabled;
    private boolean commandsEnabled;
    private boolean remindersEnabled;
    private boolean partyEnabled;

    public VoteModule(BharatCore plugin) {
        this.plugin = plugin;
        reload();
    }

    public void reload() {
        this.voteFile = new java.io.File(plugin.getDataFolder(), "vote.yml");
        if (!voteFile.exists()) {
            plugin.saveResource("vote.yml", false);
        }
        this.voteConfig = org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(voteFile);

        this.enabled = voteConfig.getBoolean("vote.enabled", plugin.getConfig().getBoolean("modules.vote.enabled", true));
        this.commandsEnabled = voteConfig.getBoolean("vote.submodules.commands", plugin.getConfig().getBoolean("modules.vote.submodules.commands", true));
        this.remindersEnabled = voteConfig.getBoolean("vote.submodules.reminders", plugin.getConfig().getBoolean("modules.vote.submodules.reminders", true));
        this.partyEnabled = voteConfig.getBoolean("vote.submodules.party", plugin.getConfig().getBoolean("modules.vote.submodules.party", true));
    }

    public void enable() {
        if (!enabled) return;

        // Register listener for join reminders if enabled
        if (remindersEnabled) {
            plugin.getServer().getPluginManager().registerEvents(this, plugin);
        }

        // Register vote command
        if (commandsEnabled) {
            plugin.registerCommand("vote", this, this);
        }

        plugin.getLogger().info("[VoteModule] Successfully loaded (Commands=" + commandsEnabled + ", Reminders=" + remindersEnabled + ", Party=" + partyEnabled + ")");
    }

    public void disable() {
        HandlerList.unregisterAll(this);
    }

    public boolean isEnabled() {
        return enabled;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!commandsEnabled) {
            CC.send(sender, "<error>The voting module is currently disabled on this server.");
            return true;
        }

        // Admin subcommands: /vote test-reminder [player]
        if (args.length > 0 && args[0].equalsIgnoreCase("test-reminder")) {
            if (!sender.hasPermission("bharatcore.admin.vote")) {
                CC.send(sender, "<error>You don't have permission to execute this command!");
                return true;
            }
            Player target = (args.length > 1) ? plugin.getServer().getPlayer(args[1]) : (sender instanceof Player ? (Player) sender : null);
            if (target == null) {
                CC.send(sender, "<error>Target player not found or offline.");
                return true;
            }

            CC.send(sender, "<neutral>Triggering simulated vote reminder for <highlight>" + target.getName() + "<neutral>...");
            JsonObject fakeData = new JsonObject();
            fakeData.addProperty("total_sites", 5);
            fakeData.addProperty("voted_today", 2);
            fakeData.addProperty("sites_left", 3);
            fakeData.addProperty("bonus_claimed", false);
            sendReminderMessage(target, fakeData);
            return true;
        }

        // Player /vote command
        List<String> links = null;
        if (voteConfig != null) {
            links = voteConfig.getStringList("vote.links");
        }
        if (links == null || links.isEmpty()) {
            if (plugin.getStoreMessageManager() != null) {
                links = plugin.getStoreMessageManager().getStringList("vote.link");
            }
        }
        if (links == null || links.isEmpty()) {
            links = plugin.getConfig().getStringList("modules.vote.links");
        }

        if (links.isEmpty()) {
            CC.send(sender, "");
            CC.send(sender, "<#00d2ff><bold>BHARATMC VOTING</bold>");
            CC.send(sender, "<white>Vote daily for free ranks, keys, and BMC coins!");
            CC.send(sender, "<#00e1ff>https://bharatmc.net/vote");
            CC.send(sender, "");
            return true;
        }

        for (String line : links) {
            CC.send(sender, line);
        }
        return true;
    }

    @EventHandler(priority = EventPriority.NORMAL)
    public void onPlayerJoin(PlayerJoinEvent event) {
        if (!enabled || !remindersEnabled) return;

        Player player = event.getPlayer();
        String playerName = player.getName();
        long delaySeconds = voteConfig != null ? voteConfig.getLong("vote.reminders.delay-seconds", 15L) : plugin.getConfig().getLong("modules.vote.reminders.delay-seconds", 15L);

        // Schedule async query via Redis or internal HTTP
        com.sryel.bharatcore.utils.SchedulerUtil.runAsync(() -> {
            try {
                Thread.sleep(Math.max(1, delaySeconds) * 1000L);
            } catch (InterruptedException ignored) {}
            if (!player.isOnline()) return;

            // Query vote status via Redis (compatible with existing backend)
            if (plugin.getRedisManager() != null) {
                JsonObject query = new JsonObject();
                query.addProperty("action", "VOTE_STATUS_QUERY");
                query.addProperty("player", playerName);
                query.addProperty("server", plugin.getConfig().getString("server-name", "unknown"));
                plugin.getRedisManager().publishRaw("bharatmc:vote:query", query.toString());
            }
        });
    }

    public void handleVoteStatusResponse(String playerName, JsonObject data) {
        Player player = plugin.getServer().getPlayer(playerName);
        if (player == null || !player.isOnline()) return;
        sendReminderMessage(player, data);
    }

    private void sendReminderMessage(Player player, JsonObject data) {
        int totalSites = data.has("total_sites") ? data.get("total_sites").getAsInt() : 5;
        int votedToday = data.has("voted_today") ? data.get("voted_today").getAsInt() : 0;
        int sitesLeft = data.has("sites_left") ? data.get("sites_left").getAsInt() : Math.max(0, totalSites - votedToday);
        boolean bonusClaimed = data.has("bonus_claimed") && data.get("bonus_claimed").getAsBoolean();

        if (sitesLeft <= 0) return; // Already voted on all sites today!

        List<String> messages = null;
        if (voteConfig != null) {
            messages = voteConfig.getStringList("vote.reminders.message");
        }
        if (messages == null || messages.isEmpty()) {
            messages = plugin.getConfig().getStringList("modules.vote.reminders.message");
        }
        if (messages == null || messages.isEmpty()) {
            CC.send(player, "");
            CC.send(player, "<#00d2ff><bold>VOTE REMINDER</bold>");
            CC.send(player, "<white>You have voted <#00d2ff>" + votedToday + "/" + totalSites + "<white> times today!");
            CC.send(player, "<white>Sites left: <#00d2ff>" + sitesLeft);
            CC.send(player, "<white>Type <#00d2ff>/vote <white>to vote and get rewards!");
            CC.send(player, "");
            return;
        }

        for (String line : messages) {
            String parsedLine = line
                    .replace("{total_sites}", String.valueOf(totalSites))
                    .replace("{voted_today}", String.valueOf(votedToday))
                    .replace("{sites_left}", String.valueOf(sitesLeft))
                    .replace("{bonus_claimed}", String.valueOf(bonusClaimed));
            CC.send(player, parsedLine);
        }
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (sender.hasPermission("bharatcore.admin.vote") && args.length == 1) {
            List<String> sub = new ArrayList<>();
            if ("test-reminder".startsWith(args[0].toLowerCase())) sub.add("test-reminder");
            return sub;
        }
        return Collections.emptyList();
    }
}
