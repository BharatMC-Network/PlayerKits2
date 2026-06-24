package dev.strafbefehl.BharatHub;

import cl.bgmp.minecraft.util.commands.exceptions.*;
import co.aikar.commands.PaperCommandManager;
import dev.strafbefehl.BharatHub.action.ActionManager;
import dev.strafbefehl.BharatHub.module.modules.world.BuildMode;
import dev.strafbefehl.BharatHub.command.CommandManager;
import dev.strafbefehl.BharatHub.config.ConfigManager;
import dev.strafbefehl.BharatHub.config.ConfigType;
import dev.strafbefehl.BharatHub.config.Messages;
import dev.strafbefehl.BharatHub.config.Version;
import dev.strafbefehl.BharatHub.cooldown.CooldownManager;
import dev.strafbefehl.BharatHub.hook.HooksManager;
import dev.strafbefehl.BharatHub.inventory.InventoryManager;
import dev.strafbefehl.BharatHub.module.ModuleManager;
import dev.strafbefehl.BharatHub.module.modules.hotbar.HotbarManager;
import dev.strafbefehl.BharatHub.module.modules.player.PvPMode;
import dev.strafbefehl.BharatHub.scheduler.TickManager;
import dev.strafbefehl.BharatHub.utility.NamespacedKeys;
import dev.strafbefehl.BharatHub.utility.PlaceholderUtil;
import dev.strafbefehl.BharatHub.utility.TextUtil;
import dev.strafbefehl.BharatHub.utility.UpdateChecker;
import org.bstats.bukkit.MetricsLite;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.block.Block;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

import java.util.*;
import java.util.logging.Level;

/**
 * Optimized DeluxeHub plugin main class.
 * - Uses central TickManager for all periodic tasks
 * - Reduced scheduler overhead
 * - Better memory management with caching systems
 */
public class DeluxeHubPlugin extends JavaPlugin {
	private static DeluxeHubPlugin instance;

	private static final int BSTATS_ID = 23061;

	private TickManager tickManager;
	private ConfigManager configManager;
	private ActionManager actionManager;
	private HooksManager hooksManager;
	private CommandManager commandManager;
	private PaperCommandManager paperCommandManager;
	private CooldownManager cooldownManager;
	private ModuleManager moduleManager;
	private InventoryManager inventoryManager;
	private Version currentVersion;

	private void printBharatHubBanner() {
		getLogger().log(Level.INFO, "");
		getLogger().log(Level.INFO, "  ██████╗ ██╗  ██╗ █████╗ ██████╗  █████╗ ████████╗    ██╗  ██╗██╗   ██╗██████╗ ");
		getLogger().log(Level.INFO, "  ██╔══██╗██║  ██║██╔══██╗██╔══██╗██╔══██╗╚══██╔══╝    ██║  ██║██║   ██║██╔══██╗");
		getLogger().log(Level.INFO, "  ██████╔╝███████║███████║██████╔╝███████║   ██║       ███████║██║   ██║██████╔╝");
		getLogger().log(Level.INFO, "  ██╔══██╗██╔══██║██╔══██║██╔══██╗██╔══██║   ██║       ██╔══██║██║   ██║██╔══██╗");
		getLogger().log(Level.INFO, "  ██████╔╝██║  ██║██║  ██║██║  ██║██║  ██║   ██║       ██║  ██║╚██████╔╝██████╔╝");
		getLogger().log(Level.INFO, "  ╚═════╝ ╚═╝  ╚═╝╚═╝  ╚═╝╚═╝  ╚═╝╚═╝  ╚═╝   ╚═╝       ╚═╝  ╚═╝ ╚═════╝ ╚═════╝ ");
		getLogger().log(Level.INFO, "");
		getLogger().log(Level.INFO, "  Version " + getDescription().getVersion());
		getLogger().log(Level.INFO, "  An all-in-one hub management system");
		getLogger().log(Level.INFO, "");
	}

	public void onEnable() {
		instance = this;

		paperCommandManager = new PaperCommandManager(this);
		paperCommandManager.enableUnstableAPI("help");

		long start = System.currentTimeMillis();
		printBharatHubBanner();
		getLogger().log(Level.INFO, "Modified, and maintained by BharatMC, 2025");

		// Check server version
		if (Bukkit.getVersion().contains("1.13") || Bukkit.getVersion().contains("1.14") ||
				Bukkit.getVersion().contains("1.15") || Bukkit.getVersion().contains("1.16") ||
				Bukkit.getVersion().contains("1.17") || Bukkit.getVersion().contains("1.18") ||
				Bukkit.getVersion().contains("1.19") || Bukkit.getVersion().contains("1.20")) {
			getLogger().severe("============= UNSUPPORTED SERVER VERSION =============");
			getLogger().severe("BharatHub requires at least Spigot 1.21 to run.");
			getLogger().severe("Please update your server to a newer version.");
			getLogger().severe("The plugin will now disable.");
			getLogger().severe("============= UNSUPPORTED SERVER VERSION =============");
			getPluginLoader().disablePlugin(this);
			return;
		}

		// Check if using Spigot
		try {
			Class.forName("org.spigotmc.SpigotConfig");
		} catch (ClassNotFoundException ex) {
			getLogger().severe("============= SPIGOT NOT DETECTED =============");
			getLogger().severe("BharatHub requires Spigot to run, you can download");
			getLogger().severe("Spigot here: https://www.spigotmc.org/wiki/spigot-installation/.");
			getLogger().severe("The plugin will now disable.");
			getLogger().severe("============= SPIGOT NOT DETECTED =============");
			getPluginLoader().disablePlugin(this);
			return;
		}

		// Initialize central TickManager FIRST (other modules depend on it)
		tickManager = new TickManager(this);
		tickManager.start();

		// Enable bStats metrics
		new MetricsLite(this, BSTATS_ID);

		NamespacedKeys.registerKeys();

		// Check plugin hooks
		hooksManager = new HooksManager(this);

		// Load config files
		configManager = new ConfigManager();
		configManager.loadFiles(this);

		// If there were any configuration errors we should not continue
		if (!getServer().getPluginManager().isPluginEnabled(this))
			return;

		// Action system
		actionManager = new ActionManager(this);

		// Cooldown manager
		cooldownManager = new CooldownManager();

		// Inventory (GUI) manager
		inventoryManager = new InventoryManager();
		if (!hooksManager.isHookEnabled("HEAD_DATABASE"))
			inventoryManager.onEnable(this);

		// Command manager (Initialize early to prevent NPEs)
		commandManager = new CommandManager(this);

		// Core plugin modules
		moduleManager = new ModuleManager();
		moduleManager.loadModules(this);

		// Register commands now that modules are ready
		commandManager.reload();

		// BuildMode manager (no longer needs to initialize scheduler)
		// BuildMode is now managed by ModuleManager

		// Load update checker (if enabled)
		if (getConfigManager().getFile(ConfigType.SETTINGS).getConfig().getBoolean("check-updates"))
			new UpdateChecker(this).checkForUpdate();

		// Register BungeeCord channels
		getServer().getMessenger().registerOutgoingPluginChannel(this, "BungeeCord");

		currentVersion = Version.parse(getDescription().getVersion());

		if (IsCompatible()) {
			getLogger().severe("============= NOT RECOMMENDED SERVER VERSION =============");
			getLogger().severe("BharatHub requires at least Spigot 1.21.3 to run without issues.");
			getLogger().severe("Please consider to update your server to a newer version.");
			getLogger().severe("PvP Mode and some sounds are missing or disabled");
			getLogger().severe("============= NOT RECOMMENDED SERVER VERSION =============");
		}

		getLogger().log(Level.INFO, "");
		getLogger().log(Level.INFO, "Successfully loaded in " + (System.currentTimeMillis() - start) + "ms");
	}

	public void onDisable() {
		// Stop the central tick manager first
		if (tickManager != null) {
			tickManager.stop();
		}

		// Clean up all modules
		if (moduleManager != null) {
			moduleManager.unloadModules();
		}

		// Clean up inventory manager
		if (inventoryManager != null) {
			inventoryManager.onDisable();
		}

		// Clear placeholder cache
		PlaceholderUtil.clearCache();

		// Cancel any remaining tasks
		Bukkit.getScheduler().cancelTasks(this);
	}

	public void reload() {
		// Stop and restart tick manager
		if (tickManager != null) {
			tickManager.stop();
		}
		
		Bukkit.getScheduler().cancelTasks(this);
		HandlerList.unregisterAll(this);

		configManager.reloadFiles();
		
		if (tickManager != null) {
			tickManager.start();
		}

		inventoryManager.onDisable();
		inventoryManager.onEnable(this);

		moduleManager.loadModules(this);

		getCommandManager().reload();
	}

	@Override
	public boolean onCommand(@NotNull CommandSender sender, org.bukkit.command.Command cmd,
			@NotNull String commandLabel, String[] args) {
		try {
			getCommandManager().execute(cmd.getName(), args, sender);
		} catch (CommandPermissionsException e) {
			Messages.NO_PERMISSION.send(sender);
		} catch (MissingNestedCommandException e) {
			sender.sendMessage(ChatColor.RED + e.getUsage());
		} catch (CommandUsageException e) {
			sender.sendMessage(ChatColor.RED + "Usage: " + e.getUsage());
		} catch (WrappedCommandException e) {
			if (e.getCause() instanceof NumberFormatException) {
				sender.sendMessage(ChatColor.RED + "Number expected, string received instead.");
			} else {
				sender.sendMessage(ChatColor.RED + "An internal error has occurred. See console.");
				e.printStackTrace();
			}
		} catch (CommandException e) {
			String msg = e.getMessage();
			sender.sendMessage(ChatColor.RED + (msg != null ? msg : "Unknown command error occurred."));
		}
		return true;
	}

	@Override
	public List<String> onTabComplete(@NotNull CommandSender sender, org.bukkit.command.Command cmd,
			@NotNull String alias, String[] args) {
		return getCommandManager().getSuggestions(cmd.getName(), args, sender);
	}

	public static boolean IsCompatible() {
		String version = Bukkit.getBukkitVersion().split("-")[0];
		return version.equals("1.21") || version.equals("1.21.1") || version.equals("1.21.2");
	}


	public TickManager getTickManager() {
		return tickManager;
	}

	public HooksManager getHookManager() {
		return hooksManager;
	}

	public ModuleManager getModuleManager() {
		return moduleManager;
	}

	public CommandManager getCommandManager() {
		return commandManager;
	}

	public PaperCommandManager getPaperCommandManager() {
		return paperCommandManager;
	}

	public CooldownManager getCooldownManager() {
		return cooldownManager;
	}

	public InventoryManager getInventoryManager() {
		return inventoryManager;
	}

	public ConfigManager getConfigManager() {
		return configManager;
	}

	public Version getCurrentVersion() {
		return currentVersion;
	}

	public ActionManager getActionManager() {
		return actionManager;
	}
}
