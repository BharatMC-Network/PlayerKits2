package net.bharatmc.sync.hooks;

import net.bharatmc.sync.BharatSync;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.Plugin;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.logging.Logger;

/**
 * Robust hook for PlayerKits2 using reflection with version-safe checks.
 * Supports lazy re-initialization, deep kit resolution, and fallback item recreation.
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

    public synchronized void initialize() {
        Plugin pk = Bukkit.getPluginManager().getPlugin("PlayerKits2");
        if (pk == null || !pk.isEnabled()) {
            this.enabled = false;
            this.pluginInstance = null;
            return;
        }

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
            this.enabled = false;
            logger.warning("⚠️ Failed to initialize PlayerKits2 hook: " + e.getMessage());
            if (plugin.getConfigManager().isDebugMode()) {
                e.printStackTrace();
            }
        }
    }

    public boolean isEnabled() {
        if (!enabled) {
            initialize();
        }
        return enabled;
    }

    public List<String> getKitNames() {
        if (!isEnabled()) {
            logger.warning("⚠️ PlayerKits2 is not enabled or not detected on this server.");
            return Collections.emptyList();
        }
        
        try {
            Object kitsManager = getKitsManagerMethod.invoke(pluginInstance);
            List<?> kitsList = (List<?>) getKitsMethod.invoke(kitsManager);
            if (kitsList == null) return Collections.emptyList();

            List<String> names = new ArrayList<>();
            for (Object kit : kitsList) {
                Method getName = kit.getClass().getMethod("getName");
                names.add((String) getName.invoke(kit));
            }
            return names;
        } catch (Exception e) {
            logger.warning("⚠️ Error fetching kit names from PlayerKits2: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    public List<ItemStack> getKitItems(String kitName) {
        if (!isEnabled()) {
            logger.warning("⚠️ PlayerKits2 is not enabled or not detected. Cannot fetch items for kit: " + kitName);
            return Collections.emptyList();
        }
        
        try {
            Object kitsManager = getKitsManagerMethod.invoke(pluginInstance);
            Object kit = getKitByNameMethod.invoke(kitsManager, kitName);
            
            // If not found, try case-insensitive and trimmed search
            if (kit == null) {
                List<?> kitsList = (List<?>) getKitsMethod.invoke(kitsManager);
                if (kitsList != null) {
                    for (Object k : kitsList) {
                        Method getName = k.getClass().getMethod("getName");
                        String name = (String) getName.invoke(k);
                        if (name.equalsIgnoreCase(kitName.trim())) {
                            kit = k;
                            break;
                        }
                    }
                }
            }

            if (kit == null) {
                logger.warning("⚠️ Kit not found: '" + kitName + "'. Available kits: " + getKitNames());
                return Collections.emptyList();
            }

            Method getItems = kit.getClass().getMethod("getItems");
            List<?> kitItems = (List<?>) getItems.invoke(kit);
            
            if (kitItems == null || kitItems.isEmpty()) {
                logger.warning("⚠️ Kit '" + kitName + "' has no items defined in PlayerKits2.");
                return Collections.emptyList();
            }

            Object kitItemManager = getKitItemManagerMethod.invoke(pluginInstance);
            List<ItemStack> items = new ArrayList<>();
            
            for (Object kitItem : kitItems) {
                ItemStack is = null;
                
                // 1. Try getOriginalItem() first — cleanest & most accurate
                try {
                    Method getOriginalItem = kitItem.getClass().getMethod("getOriginalItem");
                    Object originalItem = getOriginalItem.invoke(kitItem);
                    if (originalItem instanceof ItemStack) {
                        is = ((ItemStack) originalItem).clone();
                    }
                } catch (Exception ignored) {}
                
                // 2. Fallback to PlayerKits2 createItemFromKitItem(kitItem, null, kit)
                if (is == null && createItemMethod != null) {
                    try {
                        is = (ItemStack) createItemMethod.invoke(kitItemManager, kitItem, null, kit);
                    } catch (Exception e1) {
                        // Retry with kit as null to avoid any placeholder / config issues
                        try {
                            is = (ItemStack) createItemMethod.invoke(kitItemManager, kitItem, null, null);
                        } catch (Exception ignored) {}
                    }
                }

                // 3. Robust fallback: Reconstruct ItemStack directly from KitItem fields if createItemMethod fails
                if (is == null) {
                    is = reconstructFromKitItem(kitItem);
                }
                
                if (is != null) {
                    items.add(is);
                }
            }

            if (items.isEmpty()) {
                logger.warning("⚠️ Kit '" + kitName + "' exists with " + kitItems.size() + " items, but failed to parse into ItemStacks.");
            }

            return items;
        } catch (Exception e) {
            logger.severe("Exception in getKitItems for " + kitName + ": " + e.getMessage());
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    /**
     * Fallback reconstruction if PlayerKits2 item creation throws an exception with null player.
     */
    private ItemStack reconstructFromKitItem(Object kitItem) {
        try {
            Method getId = kitItem.getClass().getMethod("getId");
            String id = (String) getId.invoke(kitItem);
            if (id == null || id.isEmpty()) return null;

            String matName = id.toUpperCase();
            if (matName.contains(":")) {
                matName = matName.split(":")[0];
            }
            matName = matName.replace("MINECRAFT:", "");
            Material mat = Material.matchMaterial(matName);
            if (mat == null) return null;

            int amount = 1;
            try {
                Method getAmount = kitItem.getClass().getMethod("getAmount");
                Object amt = getAmount.invoke(kitItem);
                if (amt instanceof Integer) amount = Math.max(1, (Integer) amt);
            } catch (Exception ignored) {}

            ItemStack stack = new ItemStack(mat, amount);
            ItemMeta meta = stack.getItemMeta();
            if (meta != null) {
                try {
                    Method getName = kitItem.getClass().getMethod("getName");
                    String name = (String) getName.invoke(kitItem);
                    if (name != null && !name.isEmpty()) {
                        meta.setDisplayName(name.replace('&', '§'));
                    }
                } catch (Exception ignored) {}

                try {
                    Method getLore = kitItem.getClass().getMethod("getLore");
                    @SuppressWarnings("unchecked")
                    List<String> lore = (List<String>) getLore.invoke(kitItem);
                    if (lore != null && !lore.isEmpty()) {
                        List<String> coloredLore = new ArrayList<>();
                        for (String l : lore) {
                            coloredLore.add(l.replace('&', '§'));
                        }
                        meta.setLore(coloredLore);
                    }
                } catch (Exception ignored) {}

                stack.setItemMeta(meta);
            }
            return stack;
        } catch (Exception e) {
            return null;
        }
    }

    public boolean giveKit(Player player, String kitName) {
        if (!isEnabled()) return false;
        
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
            logger.severe("❌ Error giving kit '" + kitName + "' via PlayerKits2: " + e.getMessage());
            return false;
        }
    }
}
