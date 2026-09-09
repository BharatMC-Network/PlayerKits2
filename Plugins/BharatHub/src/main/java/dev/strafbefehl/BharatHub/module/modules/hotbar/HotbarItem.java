package dev.strafbefehl.BharatHub.module.modules.hotbar;

import dev.strafbefehl.BharatHub.DeluxeHubPlugin;
import dev.strafbefehl.BharatHub.module.modules.world.BuildMode;
import dev.strafbefehl.BharatHub.module.ModuleType;
import dev.strafbefehl.BharatHub.utility.NamespacedKeys;
import dev.strafbefehl.BharatHub.utility.ItemStackBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.*;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.Objects;

public abstract class HotbarItem implements Listener {

	private final HotbarManager hotbarManager;
	private final ItemStack item;
	private final String key;
	private final int slot;
	private ConfigurationSection configurationSection;
	private String permission = null;
	private boolean allowMovement;

	public HotbarItem(HotbarManager hotbarManager, ItemStack item, int slot, String key) {
		this.hotbarManager = hotbarManager;
		this.key = key;
		this.slot = slot;

		ItemMeta meta = item.getItemMeta();
		if (meta != null) {
			meta.getPersistentDataContainer().set(NamespacedKeys.HOTBAR_ITEM, PersistentDataType.STRING, key);
			item.setItemMeta(meta);
		}
		this.item = item;
	}

	public DeluxeHubPlugin getPlugin() {
		return hotbarManager.getPlugin();
	}

	public HotbarManager getHotbarManager() {
		return hotbarManager;
	}

	public ItemStack getItem() {
		return item;
	}

	protected abstract void onInteract(Player player);

	public String getKey() {
		return key;
	}

	public int getSlot() {
		return slot;
	}

	public void setAllowMovement(boolean disableMovement) {
		this.allowMovement = disableMovement;
	}

	public String getPermission() {
		return permission;
	}

	public void setPermission(String permission) {
		this.permission = permission;
	}

	public ConfigurationSection getConfigurationSection() {
		return configurationSection;
	}

	public void setConfigurationSection(ConfigurationSection configurationSection) {
		this.configurationSection = configurationSection;
	}

	public void giveItem(Player player) {
		if (permission != null && !player.hasPermission(permission)) return;

		ItemStack newItem = item.clone();
		if (getConfigurationSection() != null && getConfigurationSection().contains("username")) {
			newItem = new ItemStackBuilder(newItem).setSkullOwner(player.getName()).build();
		}

		player.getInventory().setItem(slot, newItem);
	}

	public void removeItem(Player player) {
		PlayerInventory inventory = player.getInventory();
		ItemStack item = inventory.getItem(slot);
		if (item == null) return;

		ItemMeta meta = item.getItemMeta();
		if (meta != null) {
			String hotbarItem = meta.getPersistentDataContainer().get(NamespacedKeys.HOTBAR_ITEM, PersistentDataType.STRING);
			if (hotbarItem != null && hotbarItem.equals(key)) {
				inventory.setItem(slot, null);
			}
		}
	}

	@EventHandler(priority = EventPriority.HIGHEST)
	public void onInventoryClick(InventoryClickEvent event) {
		// If allowMovement is FALSE, we DENY movement (lock items)
		if (allowMovement) return;
		if (event.getSlot() < 0) return;
		BuildMode buildMode = (BuildMode) getHotbarManager().getPlugin().getModuleManager().getModule(ModuleType.BUILD_MODE);
		if (buildMode != null && buildMode.isPresent(event.getWhoClicked().getUniqueId())) return;

		Player player = (Player) event.getWhoClicked();
		if (getHotbarManager().inDisabledWorld(player.getLocation())) return;

		// Block all interactions with hotbar items
		if (isHotbarItem(event.getCurrentItem()) || isHotbarItem(event.getCursor())) {
			event.setCancelled(true);
			return;
		}

		// Block "Number Key" swapping
		if (event.getClick().isKeyboardClick() && event.getHotbarButton() >= 0 && event.getHotbarButton() <= 8) {
			ItemStack hotbarItem = player.getInventory().getItem(event.getHotbarButton());
			if (isHotbarItem(hotbarItem)) {
				event.setCancelled(true);
			}
		}
	}

	@EventHandler(priority = EventPriority.HIGHEST)
	public void onPlayerDropItem(PlayerDropItemEvent event) {
		if (allowMovement) return;
		BuildMode buildMode = (BuildMode) getHotbarManager().getPlugin().getModuleManager().getModule(ModuleType.BUILD_MODE);
		if (buildMode != null && buildMode.isPresent(event.getPlayer().getUniqueId())) return;
		if (getHotbarManager().inDisabledWorld(event.getPlayer().getLocation())) return;

		if (isHotbarItem(event.getItemDrop().getItemStack())) {
			event.setCancelled(true);
		}
	}

	@EventHandler(priority = EventPriority.HIGHEST)
	public void onPlayerSwapHandItems(PlayerSwapHandItemsEvent event) {
		if (allowMovement) return;
		BuildMode buildMode = (BuildMode) getHotbarManager().getPlugin().getModuleManager().getModule(ModuleType.BUILD_MODE);
		if (buildMode != null && buildMode.isPresent(event.getPlayer().getUniqueId())) return;
		if (getHotbarManager().inDisabledWorld(event.getPlayer().getLocation())) return;

		if (isHotbarItem(event.getMainHandItem()) || isHotbarItem(event.getOffHandItem())) {
			event.setCancelled(true);
		}
	}

	private boolean isHotbarItem(ItemStack item) {
		if (item == null || item.getType() == Material.AIR || !item.hasItemMeta()) return false;
		return item.getItemMeta().getPersistentDataContainer().has(NamespacedKeys.HOTBAR_ITEM, PersistentDataType.STRING);
	}

	@EventHandler
	public void hotbarItemInteract(PlayerInteractEvent event) {
		if (event.getAction() != Action.RIGHT_CLICK_AIR && event.getAction() != Action.RIGHT_CLICK_BLOCK) return;
		if (event.getHand() != EquipmentSlot.HAND) return;

		Player player = event.getPlayer();
		ItemStack item = event.getItem();
		if (item == null || item.getType() == Material.AIR) return;

		ItemMeta meta = item.getItemMeta();
		if (meta != null) {
			String hotbarItem = meta.getPersistentDataContainer().get(NamespacedKeys.HOTBAR_ITEM, PersistentDataType.STRING);
			if (hotbarItem != null && hotbarItem.equals(key)) {
				if (getHotbarManager().inDisabledWorld(player.getLocation())) return;
				onInteract(player);
				event.setCancelled(true);
			}
		}
	}

	@EventHandler(priority = EventPriority.LOWEST)
	public void hotbarPlayerJoin(PlayerJoinEvent event) {
		Player player = event.getPlayer();
		Bukkit.getScheduler().runTaskLater(getPlugin(), () -> {
			if (player.isOnline() && !getHotbarManager().inDisabledWorld(player.getLocation())) {
				giveItem(player);
			}
		}, 1L);
	}

	@EventHandler
	public void hotbarPlayerQuit(PlayerQuitEvent event) {
		Player player = event.getPlayer();
		if (!getHotbarManager().inDisabledWorld(player.getLocation())) removeItem(player);
	}

	@EventHandler(priority = EventPriority.HIGHEST)
	public void hotbarWorldChange(PlayerChangedWorldEvent event) {
		Player player = event.getPlayer();
		Bukkit.getScheduler().scheduleSyncDelayedTask(getPlugin(), () -> {
			if (getHotbarManager().inDisabledWorld(player.getLocation())) {
				removeItem(player);
			} else {
				giveItem(player);
			}
		}, 5L);
	}

	@EventHandler
	public void hotbarPlayerRespawn(PlayerRespawnEvent event) {
		Player player = event.getPlayer();
		BuildMode buildMode = (BuildMode) getHotbarManager().getPlugin().getModuleManager().getModule(ModuleType.BUILD_MODE);
		if (buildMode != null && buildMode.isPresent(player.getUniqueId())) return;
		// Don't give hub items if player is still in a PvP session on respawn
		dev.strafbefehl.BharatHub.module.modules.player.PvPMode pvpMode =
				(dev.strafbefehl.BharatHub.module.modules.player.PvPMode) getHotbarManager().getPlugin().getModuleManager().getModule(ModuleType.PVP_MODE);
		if (pvpMode != null && pvpMode.isPlayerInPvPMode(player.getUniqueId())) return;
		if (!getHotbarManager().inDisabledWorld(player.getLocation())) giveItem(player);
		player.setAllowFlight(true);
	}

}

