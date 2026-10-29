package net.bharatmc.sync.hooks;

import net.bharatmc.sync.BharatSync;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import java.lang.reflect.Method;
import java.util.logging.Logger;

/**
 * Hook for ExcellentCrates using reflection.
 * Provides safe delivery of crates and keys even for offline players.
 */
public class ExcellentCratesHook {

    private final BharatSync plugin;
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
    private Method giveKeyMethodUser = null;
    private Method getOrFetchUserMethod = null;

    public ExcellentCratesHook(BharatSync plugin) {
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
            Class<?> userManagerClass = userManager.getClass();
            
            // Methods for Crate/Key retrieval
            this.getCrateByIdMethod = crateManagerClass.getMethod("getCrateById", String.class);
            this.getKeyByIdMethod = keyManagerClass.getMethod("getKeyById", String.class);
            
            // Methods for giving rewards
            this.giveCrateItemMethod = crateManagerClass.getMethod("giveCrateItem", Player.class, 
                    Class.forName("su.nightexpress.excellentcrates.crate.impl.Crate"), int.class);
            
            this.giveKeyMethodPlayer = keyManagerClass.getMethod("giveKey", Player.class, 
                    Class.forName("su.nightexpress.excellentcrates.key.CrateKey"), int.class);
            
            this.getOrFetchUserMethod = userManagerClass.getMethod("getOrFetch", String.class);
            
            // Look for giveKey(CrateUser, CrateKey, int) for offline support
            try {
                this.giveKeyMethodUser = keyManagerClass.getMethod("giveKey", 
                        Class.forName("su.nightexpress.excellentcrates.user.CrateUser"),
                        Class.forName("su.nightexpress.excellentcrates.key.CrateKey"), int.class);
            } catch (NoSuchMethodException e) {
                logger.warning("⚠️ ExcellentCrates offline giveKey method not found, offline delivery might be limited.");
            }

            this.enabled = true;
            logger.info("✅ ExcellentCrates Hook initialized successfully");
        } catch (Exception e) {
            if (plugin.getConfigManager().isDebugMode()) {
                logger.warning("⚠️ Failed to initialize ExcellentCrates hook: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    public boolean isEnabled() {
        return enabled;
    }

    public static final int SUCCESS = 1;
    public static final int FAIL = 0;
    public static final int INVENTORY_FULL = -1;

    public int giveCrate(Player player, String crateId, int amount) {
        if (!enabled || player == null) return FAIL;
        
        // Check inventory space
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

    /**
     * Offline-safe key delivery
     */
    public int giveKeyOffline(String playerName, String keyId, int amount) {
        if (!enabled) return FAIL;
        
        // If player is online, use online method
        Player player = net.bharatmc.sync.util.PlayerUtil.getPlayerWithVariations(playerName);
        if (player != null) return giveKey(player, keyId, amount);
        
        // If offline and we have the user method
        if (giveKeyMethodUser != null && getOrFetchUserMethod != null) {
            try {
                Object key = getKeyByIdMethod.invoke(keyManager, keyId);
                if (key == null) return FAIL;
                
                Object user = getOrFetchUserMethod.invoke(userManager, playerName);
                if (user == null) return FAIL;
                
                giveKeyMethodUser.invoke(keyManager, user, key, amount);
                return SUCCESS;
            } catch (Exception e) {
                logger.severe("❌ ExcellentCrates Hook Error (giveKeyOffline): " + e.getMessage());
            }
        }
        
        return FAIL;
    }
}
