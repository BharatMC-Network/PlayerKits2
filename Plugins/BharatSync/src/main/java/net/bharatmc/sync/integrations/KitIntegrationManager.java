package net.bharatmc.sync.integrations;

import net.bharatmc.sync.BharatSync;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.logging.Logger;

/**
 * Handles deep integration with Kit plugins (primarily PlayerKits2)
 * Provides safer delivery and better error reporting than simple commands.
 */
public class KitIntegrationManager {

    private final BharatSync plugin;
    private final Logger logger;
    public static final String INVENTORY_FULL_MSG = "inventory_full";

    public KitIntegrationManager(BharatSync plugin) {
        this.plugin = plugin;
        this.logger = plugin.getLogger();
    }

    /**
     * Attempt to give a kit to a player with safety checks
     * 
     * @param player The player
     * @param kitName The kit name
     * @return Result object containing success state and message
     */
    public KitResult giveKit(Player player, String kitName) {
        // 1. Basic Safety: Inventory Check
        if (isInventoryFull(player)) {
            return KitResult.fail(INVENTORY_FULL_MSG);
        }

        // 2. Try Deep Integration via Hook
        if (plugin.getPlayerKitsHook().isEnabled()) {
            boolean success = plugin.getPlayerKitsHook().giveKit(player, kitName);
            if (success) {
                return KitResult.success("Kit '" + kitName + "' delivered via PlayerKits2 API.");
            } else {
                logger.warning("❌ PlayerKits2 reported failure giving kit " + kitName + " to " + player.getName());
            }
        }

        // 3. Fallback: Standard Command
        return KitResult.fallback();
    }

    /**
     * Get a list of all available kit names from PlayerKits2
     */
    public List<String> getAvailableKits() {
        return plugin.getPlayerKitsHook().getKitNames();
    }

    private boolean isInventoryFull(Player player) {
        return player.getInventory().firstEmpty() == -1;
    }

    public static class KitResult {
        private final boolean success;
        private final boolean useFallback;
        private final String message;

        private KitResult(boolean success, boolean useFallback, String message) {
            this.success = success;
            this.useFallback = useFallback;
            this.message = message;
        }

        public static KitResult success(String message) { return new KitResult(true, false, message); }
        public static KitResult fail(String message) { return new KitResult(false, false, message); }
        public static KitResult fallback() { return new KitResult(false, true, null); }

        public boolean isSuccess() { return success; }
        public boolean shouldFallback() { return useFallback; }
        public String getMessage() { return message; }
    }
}
