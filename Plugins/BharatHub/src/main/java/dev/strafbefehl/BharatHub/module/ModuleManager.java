package dev.strafbefehl.BharatHub.module;

import dev.strafbefehl.BharatHub.DeluxeHubPlugin;
import dev.strafbefehl.BharatHub.command.CustomCommandHandler;
import dev.strafbefehl.BharatHub.config.ConfigType;
import dev.strafbefehl.BharatHub.module.modules.hotbar.HotbarManager;
import dev.strafbefehl.BharatHub.module.modules.hotbar.PlayerHider;
import dev.strafbefehl.BharatHub.module.modules.player.PlayerListener;
import dev.strafbefehl.BharatHub.module.modules.player.PvPMode;
import dev.strafbefehl.BharatHub.module.modules.world.Launchpad;
import dev.strafbefehl.BharatHub.module.modules.world.BuildMode;
import dev.strafbefehl.BharatHub.module.modules.world.LobbySpawn;
import dev.strafbefehl.BharatHub.module.modules.world.Parkour;
import dev.strafbefehl.BharatHub.module.modules.world.WorldProtect;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.event.HandlerList;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.stream.Collectors;

public class ModuleManager {

	private DeluxeHubPlugin plugin;
	private List<String> disabledWorlds;
	private final Map<ModuleType, Module> modules = new HashMap<>();

	public void loadModules(DeluxeHubPlugin plugin) {
		this.plugin = plugin;

		if (!modules.isEmpty()) unloadModules();

		FileConfiguration config = plugin.getConfigManager().getFile(ConfigType.SETTINGS).getConfig();
		disabledWorlds = config.getStringList("disabled-worlds.worlds");

		if (config.getBoolean("disabled-worlds.invert")) {
			disabledWorlds = Bukkit.getWorlds().stream().map(World::getName).collect(Collectors.toList());
			for (String world : config.getStringList("disabled-worlds.worlds")) disabledWorlds.remove(world);
		}

		if (!config.getBoolean("multiple_worlds")) {
			registerModule(new PvPMode(plugin), "pvp_mode.enabled");
		}

		registerModule(new Launchpad(plugin), "launchpad.enabled");
		registerModule(new Parkour(plugin), "parkour.enabled");

		registerModule(new CustomCommandHandler(plugin));
		registerModule(new PlayerHider(plugin), "player_hider.enabled");
		registerModule(new PlayerListener(plugin));
		registerModule(new HotbarManager(plugin));
		registerModule(new BuildMode(plugin), "build_mode.enabled");
		registerModule(new WorldProtect(plugin));
		registerModule(new LobbySpawn(plugin));

		// Requires 1.9+
//		if (XMaterial.supports(9)) {
//			registerModule(new PlayerOffHandSwap(plugin), "world_settings.disable_off_hand_swap");
//		}

		for (Module module : modules.values()) {
			try {
				module.setDisabledWorlds(disabledWorlds);
				module.onEnable();
			} catch (Exception e) {
				e.printStackTrace();
				plugin.getLogger().severe("============= DELUXEHUB MODULE LOAD ERROR =============");
				plugin.getLogger().severe("There was an error loading the " + module.getModuleType() + " module");
				plugin.getLogger().severe("The plugin will now disable..");
				plugin.getLogger().severe("============= DELUXEHUB MODULE LOAD ERROR =============");
				plugin.getServer().getPluginManager().disablePlugin(plugin);
				break;
			}
		}

		plugin.getLogger().info("Loaded " + modules.size() + " plugin modules.");
	}

	public void unloadModules() {
		for (Module module : modules.values()) {
			try {
				HandlerList.unregisterAll(module);
				module.onDisable();
			} catch (Exception e) {
				e.printStackTrace();
				plugin.getLogger().severe("There was an error unloading the " + module.getModuleType().toString() + " module.");
			}
		}
		modules.clear();
	}

	public Module getModule(ModuleType type) {
		return modules.get(type);
	}

	public void registerModule(Module module) {
		registerModule(module, null);
	}

	public void registerModule(Module module, String isEnabledPath) {
		DeluxeHubPlugin plugin = module.getPlugin();
		if (isEnabledPath != null && !plugin.getConfigManager().getFile(ConfigType.SETTINGS).getConfig().getBoolean(isEnabledPath, false))
			return;

		plugin.getServer().getPluginManager().registerEvents(module, plugin);
		modules.put(module.getModuleType(), module);
	}

	public boolean isEnabled(ModuleType type) {
		return modules.containsKey(type);
	}

	public List<String> getDisabledWorlds() {
		return disabledWorlds;
	}
}

