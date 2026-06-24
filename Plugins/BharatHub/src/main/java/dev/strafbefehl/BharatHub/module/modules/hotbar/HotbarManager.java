package dev.strafbefehl.BharatHub.module.modules.hotbar;

import dev.strafbefehl.BharatHub.DeluxeHubPlugin;
import dev.strafbefehl.BharatHub.module.modules.world.BuildMode;
import dev.strafbefehl.BharatHub.config.ConfigType;
import dev.strafbefehl.BharatHub.module.Module;
import dev.strafbefehl.BharatHub.module.ModuleType;
import dev.strafbefehl.BharatHub.module.modules.hotbar.items.CustomItem;
import dev.strafbefehl.BharatHub.module.modules.player.PvPMode;
import dev.strafbefehl.BharatHub.utility.ItemStackBuilder;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class HotbarManager extends Module {

	private List<HotbarItem> hotbarItems;
	private int _joinSlot;

	public HotbarManager(DeluxeHubPlugin plugin) {
		super(plugin, ModuleType.HOTBAR_ITEMS);
	}

	@EventHandler
	public void onPlayerJoin(PlayerJoinEvent event) {
		changeToJoinSlot(event.getPlayer());
	}

	@Override
	public void onEnable() {
		hotbarItems = new ArrayList<>();
		FileConfiguration config = getConfig(ConfigType.SETTINGS);
		_joinSlot = config.getInt("join_settings.join_hotbar_slot", 0);

		if (config.getBoolean("custom_join_items.enabled")) {

			for (String entry : Objects.requireNonNull(config.getConfigurationSection("custom_join_items.items")).getKeys(false)) {
				ItemStack item = ItemStackBuilder.getItemStack(config.getConfigurationSection("custom_join_items.items." + entry)).build();
				CustomItem customItem = new CustomItem(this, item, config.getInt("custom_join_items.items." + entry + ".slot"), entry);

				if (config.contains("custom_join_items.items." + entry + ".permission")) {
					customItem.setPermission(config.getString("custom_join_items.items." + entry + ".permission"));
				}

				customItem.setConfigurationSection(config.getConfigurationSection("custom_join_items.items." + entry));
				customItem.setAllowMovement(!config.getBoolean("custom_join_items.disable_inventory_movement", true));
				registerHotbarItem(customItem);
			}

		}


		giveItems();
	}

	@Override
	public void onDisable() {
		removeItems();
	}

	public List<HotbarItem> getHotbarItems() {
		return hotbarItems;
	}

	public void registerHotbarItem(HotbarItem hotbarItem) {
		getPlugin().getServer().getPluginManager().registerEvents(hotbarItem, getPlugin());
		hotbarItems.add(hotbarItem);
	}

	public void changeToJoinSlot(Player player) {
		Bukkit.getScheduler().runTaskLater(getPlugin(), () -> {
			if (player.isOnline()) player.getInventory().setHeldItemSlot(_joinSlot);
		}, 1L);
	}

	public void giveItems(Player player) {
		// Never give hub hotbar items to players who are in PvP mode
		PvPMode pvpMode = (PvPMode) getPlugin().getModuleManager().getModule(ModuleType.PVP_MODE);
		if (pvpMode != null && pvpMode.isPlayerInPvPMode(player.getUniqueId())) return;

		BuildMode buildMode = (BuildMode) getPlugin().getModuleManager().getModule(ModuleType.BUILD_MODE);
		hotbarItems.stream()
				.filter(p -> !inDisabledWorld(player.getLocation()) && (buildMode == null || !buildMode.isPresent(player.getUniqueId())))
				.forEach(hotbarItem -> hotbarItem.giveItem(player));
	}

	private void giveItems() {
		PvPMode pvpMode = (PvPMode) getPlugin().getModuleManager().getModule(ModuleType.PVP_MODE);
		BuildMode buildMode = (BuildMode) getPlugin().getModuleManager().getModule(ModuleType.BUILD_MODE);
		Bukkit.getOnlinePlayers().stream()
				.filter(player -> !inDisabledWorld(player.getLocation())
						&& (buildMode == null || !buildMode.isPresent(player.getUniqueId()))
						&& (pvpMode == null || !pvpMode.isPlayerInPvPMode(player.getUniqueId())))
				.forEach(player -> hotbarItems.forEach(hotbarItem -> hotbarItem.giveItem(player)));
	}

	private void removeItems() {
		Bukkit.getOnlinePlayers().stream()
				.filter(player -> !inDisabledWorld(player.getLocation()))
				.forEach(player -> hotbarItems.forEach(hotbarItem -> hotbarItem.removeItem(player)));
	}

}

