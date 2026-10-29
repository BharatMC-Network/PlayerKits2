package net.bharatmc.sync.listeners;

import net.bharatmc.sync.BharatSync;
import net.bharatmc.sync.jobs.CommandJobManager;
import net.bharatmc.sync.http.BMCCoinApiClient;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.model.user.User;

/**
 * Player Join Listener
 * Checks for pending commands when a player joins and reminds about verification
 */
public class PlayerJoinListener implements Listener {
    
    private final CommandJobManager jobManager;
    private final BharatSync plugin;
    private final BMCCoinApiClient apiClient;
    
    public PlayerJoinListener(CommandJobManager jobManager, BharatSync plugin) {
        this.jobManager = jobManager;
        this.plugin = plugin;
        this.apiClient = new BMCCoinApiClient(plugin.getConfigManager(), plugin.getHttpClient(), plugin.getLogger());
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerJoin(PlayerJoinEvent event) {
        String playerName = event.getPlayer().getName();
        
        // Evict placeholder cache on join to force a fresh fetch
        try {
            if (plugin.getComprehensivePlaceholderExpansion() != null) {
                plugin.getComprehensivePlaceholderExpansion().clearCacheForPlayer(playerName);
            }
        } catch (Exception ignored) { }
        
        // 2. Process any pending commands (Nitro Bridge)
        jobManager.onPlayerJoin(playerName);
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerQuit(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        String playerName = player.getName();

        // Clean up cooldown maps
        apiCallCooldowns.remove(playerName);

        // Evict placeholder cache
        try {
            if (plugin.getComprehensivePlaceholderExpansion() != null) {
                plugin.getComprehensivePlaceholderExpansion().clearCacheForPlayer(playerName);
            }
        } catch (Exception ignored) { }
    }
    
    // Rate limiting for API calls (per player)
    private final java.util.Map<String, Long> apiCallCooldowns = new java.util.concurrent.ConcurrentHashMap<>();
    private static final long API_CALL_COOLDOWN_MS = 5000; // 5 seconds
    
    /**
     * Check if API call is allowed for this player (rate limiting)
     */
    private boolean isApiCallAllowed(String playerName) {
        Long lastApiCall = apiCallCooldowns.get(playerName);
        long now = System.currentTimeMillis();
        
        if (lastApiCall == null || (now - lastApiCall) >= API_CALL_COOLDOWN_MS) {
            apiCallCooldowns.put(playerName, now);
            return true;
        }
        return false;
    }
    

}
