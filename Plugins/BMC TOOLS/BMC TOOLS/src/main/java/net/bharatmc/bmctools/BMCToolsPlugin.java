package net.bharatmc.bmctools;

import net.bharatmc.bmctools.commands.BMCToolsCommand;
import net.bharatmc.bmctools.items.CustomItemService;
import net.bharatmc.bmctools.listeners.ExpirationListener;
import net.bharatmc.bmctools.listeners.PearlPedalHandler;
import net.bharatmc.bmctools.listeners.ToolAbilityListener;
import net.bharatmc.bmctools.tracking.ExpirationTracker;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class BMCToolsPlugin extends JavaPlugin {
    private CustomItemService itemService;
    private ExpirationTracker expirationTracker;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        itemService = new CustomItemService(this);
        expirationTracker = new ExpirationTracker(this, itemService);
        expirationTracker.start();

        PluginCommand command = getCommand("bmctools");
        if (command != null) {
            BMCToolsCommand executor = new BMCToolsCommand(this, itemService, expirationTracker);
            command.setExecutor(executor);
            command.setTabCompleter(executor);
        }

        getServer().getPluginManager().registerEvents(new ExpirationListener(this, itemService, expirationTracker), this);
        getServer().getPluginManager().registerEvents(new PearlPedalHandler(this, itemService), this);
        getServer().getPluginManager().registerEvents(new ToolAbilityListener(this, itemService), this);
        getLogger().info("BMCTools enabled for bharatmc.net support package.");
    }

    @Override
    public void onDisable() {
        if (expirationTracker != null) {
            expirationTracker.stop();
        }
    }

    public CustomItemService getItemService() {
        return itemService;
    }

    public ExpirationTracker getExpirationTracker() {
        return expirationTracker;
    }
}
