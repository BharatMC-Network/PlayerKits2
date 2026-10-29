package net.bharatmc.sync.listeners;

import net.bharatmc.sync.BharatSync;
import net.bharatmc.sync.util.MiniMessageUtil;
import com.google.gson.JsonObject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class VoteReminderManager implements Listener {
    private final BharatSync plugin;

    public VoteReminderManager(BharatSync plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        if (!plugin.getConfig().getBoolean("vote-reminder.enabled", false)) {
            if (plugin.getConfigManager().isDebugMode()) {
                plugin.getLogger().info("Vote reminder is disabled in config.");
            }
            return;
        }

        Player player = event.getPlayer();
        String playerName = player.getName();
        int delaySeconds = plugin.getConfig().getInt("vote-reminder.delay-seconds", 15);

        // Fetch data async from backend API
        if (plugin.getConfigManager().isDebugMode()) {
            plugin.getLogger().info("Fetching daily vote status for: " + playerName);
        }
        
        // Use Redis instead of HTTP API for speed and reliability
        plugin.getRedisSyncManager().requestVoteStatus(playerName);
    }

    public void triggerReminder(Player player, com.google.gson.JsonObject data) {
        if (!player.isOnline()) return;
        
        long delaySeconds = plugin.getConfig().getLong("vote-reminder.delay-seconds", 15L);
        
        // Wait the delay synchronously to safely use Bukkit API
        plugin.getFoliaLib().getImpl().runLater(() -> {
            if (!player.isOnline()) return;

            int totalSites = data.has("total_sites") ? data.get("total_sites").getAsInt() : 0;
            int votedToday = data.has("voted_today") ? data.get("voted_today").getAsInt() : 0;
            int sitesLeft = data.has("sites_left") ? data.get("sites_left").getAsInt() : 0;
            boolean bonusClaimed = data.has("bonus_claimed") && data.get("bonus_claimed").getAsBoolean();

            List<String> messages = plugin.getConfig().getStringList("vote-reminder.message");
            for (String line : messages) {
                String parsedLine = line
                    .replace("{total_sites}", String.valueOf(totalSites))
                    .replace("{voted_today}", String.valueOf(votedToday))
                    .replace("{sites_left}", String.valueOf(sitesLeft))
                    .replace("{bonus_claimed}", bonusClaimed ? "Yes" : "No");
                
                MiniMessageUtil.sendMessage(player, parsedLine);
            }
            player.playSound(player.getLocation(), org.bukkit.Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1f, 1f);
        }, delaySeconds, java.util.concurrent.TimeUnit.SECONDS);
    }
}

