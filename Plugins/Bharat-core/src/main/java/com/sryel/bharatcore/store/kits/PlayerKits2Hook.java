package com.sryel.bharatcore.store.kits;

import com.sryel.bharatcore.BharatCore;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;
import java.util.logging.Logger;

/**
 * Robust hook for PlayerKits2 using reflection.
 * Used to deliver webstore kits safely and check if player's inventory is full.
 */
public class PlayerKits2Hook {

    private final BharatCore plugin;
    private final Logger logger;

    private boolean enabled = false;
    private Object pluginInstance = null;
    private Method getKitsManagerMethod = null;
    private Method giveKitMethod = null;
    private Method getKitsMethod = null;
    private Constructor<?> instructionsConstructor = null;

    private String basePackage = "pk.ajneb97";

    public PlayerKits2Hook(BharatCore plugin) {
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
            this.getKitsMethod = kitsManagerClass.getMethod("getKits");

            this.enabled = true;
            logger.info("✅ PlayerKits2 Hook initialized successfully in BharatCore (" + basePackage + ")");
        } catch (Exception e) {
            this.enabled = false;
            logger.warning("⚠️ Failed to initialize PlayerKits2 hook: " + e.getMessage());
        }
    }

    public boolean isEnabled() {
        if (!enabled) {
            initialize();
        }
        return enabled;
    }

    public boolean giveKit(Player player, String kitName) {
        if (!isEnabled()) {
            return false;
        }

        try {
            Object kitsManager = getKitsManagerMethod.invoke(pluginInstance);
            // GiveKitInstructions(boolean showMessage, boolean bought, boolean direct, boolean bypass)
            Object instructions = instructionsConstructor.newInstance(true, true, true, true);
            Object result = giveKitMethod.invoke(kitsManager, player, kitName, instructions);

            if (result instanceof Boolean) {
                return (Boolean) result;
            }
            return true;
        } catch (Exception e) {
            logger.warning("Error executing giveKit on PlayerKits2 for " + player.getName() + ": " + e.getMessage());
            return false;
        }
    }

    @SuppressWarnings("unchecked")
    public List<String> getKitNames() {
        if (!isEnabled()) {
            return Collections.emptyList();
        }
        try {
            Object kitsManager = getKitsManagerMethod.invoke(pluginInstance);
            List<?> kits = (List<?>) getKitsMethod.invoke(kitsManager);
            if (kits == null) return Collections.emptyList();

            java.util.List<String> names = new java.util.ArrayList<>();
            for (Object k : kits) {
                Method getName = k.getClass().getMethod("getName");
                names.add((String) getName.invoke(k));
            }
            return names;
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }
}
