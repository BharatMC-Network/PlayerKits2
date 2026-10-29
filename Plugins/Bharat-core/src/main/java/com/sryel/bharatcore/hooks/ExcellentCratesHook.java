package com.sryel.bharatcore.hooks;

import com.sryel.bharatcore.BharatCore;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import java.lang.reflect.Method;
import java.util.logging.Logger;

/**
 * Hook for ExcellentCrates using reflection.
 * Provides safe delivery of crates and keys even for offline players and avoids inventory spills.
 */
public class ExcellentCratesHook {

    private final BharatCore plugin;
    private final Logger logger;

    private boolean enabled = false;
    private Object pluginInstance = null;
    private Object crateManager = null;
    private Object keyManager = null;
    private Object userManager = null;

    private Method getCrateByIdMethod = null;
    private Method getKeyByIdMethod = null;
    private Method giveCrateItemMethod = null;
    private Method giveKeyMethodPlayer = null;

    public ExcellentCratesHook(BharatCore plugin) {
        this.plugin = plugin;
        this.logger = plugin.getLogger();
        initialize();
    }

    private void initialize() {
        Plugin ec = Bukkit.getPluginManager().getPlugin("ExcellentCrates");
        if (ec == null || !ec.isEnabled()) return;

        this.pluginInstance = ec;

        try {
            Class<?> mainClass = ec.getClass();

            // Get Managers
            this.crateManager = mainClass.getMethod("getCrateManager").invoke(pluginInstance);
            this.keyManager = mainClass.getMethod("getKeyManager").invoke(pluginInstance);
            this.userManager = mainClass.getMethod("getUserManager").invoke(pluginInstance);

            Class<?> crateManagerClass = crateManager.getClass();
            Class<?> keyManagerClass = keyManager.getClass();

            // Methods for Crate/Key retrieval
            this.getCrateByIdMethod = crateManagerClass.getMethod("getCrateById", String.class);
            this.getKeyByIdMethod = keyManagerClass.getMethod("getKeyById", String.class);

            // Methods for giving rewards
            this.giveCrateItemMethod = crateManagerClass.getMethod("giveCrateItem", Player.class,
                    Class.forName("su.nightexpress.excellentcrates.crate.impl.Crate"), int.class);

            this.giveKeyMethodPlayer = keyManagerClass.getMethod("giveKey", Player.class,
                    Class.forName("su.nightexpress.excellentcrates.key.CrateKey"), int.class);

            this.enabled = true;
            logger.info("✅ ExcellentCrates Hook initialized successfully in BharatCore");
        } catch (Exception e) {
            logger.warning("⚠️ Failed to initialize ExcellentCrates hook: " + e.getMessage());
        }
    }

    public boolean isEnabled() {
        return enabled;
    }

    public static final int SUCCESS = 1;
    public static final int FAIL = 0;
    public static final int INVENTORY_FULL = -1;

    public boolean isKey(String id) {
        if (!enabled || id == null || keyManager == null || getKeyByIdMethod == null) return false;
        try {
            return getKeyByIdMethod.invoke(keyManager, id) != null;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isCrate(String id) {
        if (!enabled || id == null || crateManager == null || getCrateByIdMethod == null) return false;
        try {
            return getCrateByIdMethod.invoke(crateManager, id) != null;
        } catch (Exception e) {
            return false;
        }
    }

    public int giveCrate(Player player, String crateId, int amount) {
        if (!enabled || player == null) return FAIL;

        if (player.getInventory().firstEmpty() == -1) {
            return INVENTORY_FULL;
        }

        try {
            Object crate = getCrateByIdMethod.invoke(crateManager, crateId);
            if (crate == null) {
                logger.warning("❌ ExcellentCrates: Crate '" + crateId + "' not found!");
                return FAIL;
            }

            giveCrateItemMethod.invoke(crateManager, player, crate, amount);
            return SUCCESS;
        } catch (Exception e) {
            logger.severe("❌ ExcellentCrates Hook Error (giveCrate): " + e.getMessage());
            return FAIL;
        }
    }

    public int giveKey(Player player, String keyId, int amount) {
        if (!enabled || player == null) return FAIL;

        try {
            Object key = getKeyByIdMethod.invoke(keyManager, keyId);
            if (key == null) {
                logger.warning("❌ ExcellentCrates: Key '" + keyId + "' not found!");
                return FAIL;
            }

            giveKeyMethodPlayer.invoke(keyManager, player, key, amount);
            return SUCCESS;
        } catch (Exception e) {
            logger.severe("❌ ExcellentCrates Hook Error (giveKey): " + e.getMessage());
            return FAIL;
        }
    }
}
