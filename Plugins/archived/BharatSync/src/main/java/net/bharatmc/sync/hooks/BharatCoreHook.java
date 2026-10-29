package net.bharatmc.sync.hooks;

import net.bharatmc.sync.BharatSync;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import java.lang.reflect.Method;

public class BharatCoreHook {
    private final BharatSync plugin;
    private final java.util.logging.Logger logger;
    private boolean enabled = false;

    private Object bharatCoreInstance;
    private Method giveItemMethod;

    public BharatCoreHook(BharatSync plugin) {
        this.plugin = plugin;
        this.logger = plugin.getLogger();
        setup();
    }

    public void setup() {
        Plugin corePlugin = Bukkit.getPluginManager().getPlugin("BharatCore");
        if (corePlugin != null && corePlugin.isEnabled()) {
            try {
                Class<?> coreClass = Class.forName("com.sryel.bharatcore.BharatCore");
                Method getInstanceMethod = coreClass.getMethod("getInstance");
                this.bharatCoreInstance = getInstanceMethod.invoke(null);
                
                this.giveItemMethod = coreClass.getMethod("giveItem", Player.class, ItemStack.class, String.class);
                
                this.enabled = true;
                logger.info("✅ Successfully hooked into BharatCore Item API.");
            } catch (Exception e) {
                logger.warning("⚠️ BharatCore found, but API methods failed to load (might be older version): " + e.getMessage());
                this.enabled = false;
            }
        } else {
            logger.info("ℹ️ BharatCore not found, native item delivery disabled.");
            this.enabled = false;
        }
    }

    public boolean isEnabled() {
        return enabled;
    }

    /**
     * Give an item directly using BharatCore's safe item delivery method.
     */
    public boolean giveItem(Player player, String materialName, int amount) {
        if (!enabled || giveItemMethod == null || bharatCoreInstance == null) return false;

        // Parse Material, optionally ignoring minecraft: prefix
        String cleanMat = materialName.replace("minecraft:", "").toUpperCase();
        Material mat = Material.matchMaterial(cleanMat);
        
        if (mat == null) {
            logger.warning("❌ Failed to resolve material '" + cleanMat + "' for BharatCore delivery.");
            return false;
        }

        ItemStack item = new ItemStack(mat, Math.max(1, amount));

        try {
            giveItemMethod.invoke(bharatCoreInstance, player, item, "Webstore Sync");
            return true;
        } catch (Exception e) {
            logger.severe("❌ Error invoking BharatCore giveItem: " + e.getMessage());
            return false;
        }
    }
}
