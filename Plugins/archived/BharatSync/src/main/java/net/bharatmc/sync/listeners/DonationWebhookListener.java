package net.bharatmc.sync.listeners;

import net.bharatmc.sync.BharatSync;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.server.ServerCommandEvent;

/**
 * Donation Webhook Listener
 * Listens for donation webhook commands from the console and triggers donation events
 */
public class DonationWebhookListener implements Listener {
    
    private final BharatSync plugin;
    
    public DonationWebhookListener(BharatSync plugin) {
        this.plugin = plugin;
    }
    
    /**
     * Listen for donation webhook commands from the console
     * Format: bmc:donation {"playerName":"Player","packageName":"Package","amount":"10.00","currency":"USD"}
     */
    @EventHandler
    public void onServerCommand(ServerCommandEvent event) {
        String command = event.getCommand();
        
        // Check if this is a donation webhook command
        if (command.startsWith("bmc:donation ")) {
            // Cancel the command to prevent it from being processed by other handlers
            event.setCancelled(true);
            
            // Extract the JSON payload
            String jsonPayload = command.substring("bmc:donation ".length()).trim();
            
            // Process the donation asynchronously
            Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
                processDonationWebhook(jsonPayload);
            });
        }
    }
    
    /**
     * Process donation webhook payload
     */
    private void processDonationWebhook(String jsonPayload) {
        try {
            // Use the centralized DonationManager to process the donation
            Bukkit.getScheduler().runTask(plugin, () -> {
                plugin.getDonationManager().processDonationFromJson(jsonPayload);
            });
        } catch (Exception e) {
            plugin.getLogger().severe("❌ Error processing donation webhook: " + e.getMessage());
            if (plugin.getConfigManager().isDebugMode()) {
                e.printStackTrace();
            }
        }
    }
}
