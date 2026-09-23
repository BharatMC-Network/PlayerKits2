package com.sryel.bharatcore.store.kits;

import com.sryel.bharatcore.BharatCore;
import org.bukkit.entity.Player;

/**
 * Handles kit delivery checks to protect against inventory overflows.
 */
public class KitIntegrationManager {

    private final BharatCore plugin;
    private final PlayerKits2Hook playerKitsHook;
    public static final String INVENTORY_FULL_MSG = "inventory_full";

    public KitIntegrationManager(BharatCore plugin) {
        this.plugin = plugin;
        this.playerKitsHook = new PlayerKits2Hook(plugin);
    }

    public PlayerKits2Hook getPlayerKitsHook() {
        return playerKitsHook;
    }

    public KitResult giveKit(Player player, String kitName) {
        if (isInventoryFull(player)) {
            return KitResult.fail(INVENTORY_FULL_MSG);
        }

        if (playerKitsHook.isEnabled()) {
            boolean success = playerKitsHook.giveKit(player, kitName);
            if (success) {
                return KitResult.success("Kit '" + kitName + "' delivered via PlayerKits2 API.");
            }
        }

        return KitResult.fallback();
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
