package net.bharatmc.sync.hooks;

import net.bharatmc.sync.BharatSync;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.logging.Logger;

/**
 * Robust hook for PlayerKits2 using reflection with version-safe checks.
 * Centralizes all reflection logic to prevent duplication and improve maintainability.
 */
public class PlayerKits2Hook {

    private final BharatSync plugin;
    private final Logger logger;
    
    private boolean enabled = false;
    private Object pluginInstance = null;
    private Method getKitsManagerMethod = null;
    private Method getKitItemManagerMethod = null;
    private Method giveKitMethod = null;
    private Method getKitByNameMethod = null;
    private Method getKitsMethod = null;
    private Constructor<?> instructionsConstructor = null;
    private Method createItemMethod = null;

    private String basePackage = "pk.ajneb97"; // Default package

    public PlayerKits2Hook(BharatSync plugin) {
        this.plugin = plugin;
        this.logger = plugin.getLogger();
        initialize();
    }

    private void initialize() {
        Plugin pk = Bukkit.getPluginManager().getPlugin("PlayerKits2");
        if (pk == null || !pk.isEnabled()) return;

        this.pluginInstance = pk;
        
        try {
            Class<?> mainClass = pk.getClass();
            this.basePackage = mainClass.getPackage().getName();
            
            this.getKitsManagerMethod = mainClass.getMethod("getKitsManager");
            Object kitsManager = getKitsManagerMethod.invoke(pluginInstance);
            Class<?> kitsManagerClass = kitsManager.getClass();

            // Setup giveKit
            Class<?> instructionsClass = Class.forName(basePackage + ".model.internal.GiveKitInstructions");
            this.instructionsConstructor = instructionsClass.getConstructor(boolean.class, boolean.class, boolean.class, boolean.class);
            this.giveKitMethod = kitsManagerClass.getMethod("giveKit", Player.class, String.class, instructionsClass);

            // Setup kit retrieval
            this.getKitByNameMethod = kitsManagerClass.getMethod("getKitByName", String.class);
            this.getKitsMethod = kitsManagerClass.getMethod("getKits");

            // Setup item creation
            this.getKitItemManagerMethod = mainClass.getMethod("getKitItemManager");
            Object kitItemManager = getKitItemManagerMethod.invoke(pluginInstance);
            this.createItemMethod = kitItemManager.getClass().getMethod("createItemFromKitItem", 
                    Class.forName(basePackage + ".model.item.KitItem"), Player.class, Class.forName(basePackage + ".model.Kit"));

            this.enabled = true;
            logger.info("✅ PlayerKits2 Hook initialized successfully (" + basePackage + ")");
        } catch (Exception e) {
            if (plugin.getConfigManager().isDebugMode()) {
                logger.warning("⚠️ Failed to initialize PlayerKits2 hook: " + e.getMessage());
            }
        }
    }

    public boolean isEnabled() {
        return enabled;
    }

    public List<String> getKitNames() {
        if (!enabled) return Collections.emptyList();
        
        try {
            Object kitsManager = getKitsManagerMethod.invoke(pluginInstance);
            List<?> kitsList = (List<?>) getKitsMethod.invoke(kitsManager);
            List<String> names = new ArrayList<>();
            
            for (Object kit : kitsList) {
                Method getName = kit.getClass().getMethod("getName");
                names.add((String) getName.invoke(kit));
            }
            return names;
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }

    public List<ItemStack> getKitItems(String kitName) {
        if (!enabled) return Collections.emptyList();
        
        try {
            Object kitsManager = getKitsManagerMethod.invoke(pluginInstance);
            Object kit = getKitByNameMethod.invoke(kitsManager, kitName);
            
            // If not found, try case-insensitive search
            if (kit == null) {
                List<?> kitsList = (List<?>) getKitsMethod.invoke(kitsManager);
                for (Object k : kitsList) {
                    Method getName = k.getClass().getMethod("getName");
                    String name = (String) getName.invoke(k);
                    if (name.equalsIgnoreCase(kitName)) {
                        kit = k;
                        break;
                    }
                }
            }

            if (kit == null) {
                logger.warning("⚠️ Kit not found: '" + kitName + "'. Available kits: " + getKitNames());
                return Collections.emptyList();
            }

            Method getItems = kit.getClass().getMethod("getItems");
            List<?> kitItems = (List<?>) getItems.invoke(kit);
            
            Object kitItemManager = getKitItemManagerMethod.invoke(pluginInstance);
            List<ItemStack> items = new ArrayList<>();
            
            for (Object kitItem : kitItems) {
                ItemStack is = null;
                
                // Try getOriginalItem() first — safe, no player needed
                try {
                    Method getOriginalItem = kitItem.getClass().getMethod("getOriginalItem");
                    Object originalItem = getOriginalItem.invoke(kitItem);
                    if (originalItem instanceof ItemStack) {
                        is = ((ItemStack) originalItem).clone();
                    }
                } catch (Exception ignored) {}
                
                // Fallback to createItemFromKitItem if no original item
                if (is == null) {
                    try {
                        is = (ItemStack) createItemMethod.invoke(kitItemManager, kitItem, null, kit);
                    } catch (Exception e) {
                        // Last resort: try with kit as null to avoid placeholder NPE
                        try {
                            is = (ItemStack) createItemMethod.invoke(kitItemManager, kitItem, null, null);
                        } catch (Exception ignored) {}
                    }
                }
                
                if (is != null) items.add(is);
            }

            if (items.isEmpty()) {
                logger.warning("⚠️ Kit '" + kitName + "' exists but yielded 0 items. KitItems count: " + kitItems.size());
            }

            return items;
        } catch (Exception e) {
            logger.severe("Exception in getKitItems for " + kitName + ": " + e.getMessage());
            e.printStackTrace();
            return Collections.emptyList();
        }
    }


    public boolean giveKit(Player player, String kitName) {
        if (!enabled) return false;
        
        try {
            Object kitsManager = getKitsManagerMethod.invoke(pluginInstance);
            Object instructions = instructionsConstructor.newInstance(true, true, true, true);
            Object result = giveKitMethod.invoke(kitsManager, player, kitName, instructions);
            
            if (result != null) {
                Method isError = result.getClass().getMethod("isError");
                return !(boolean) isError.invoke(result);
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }
}
