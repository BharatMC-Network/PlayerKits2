package dev.strafbefehl.BharatHub.inventory;

import dev.strafbefehl.BharatHub.DeluxeHubPlugin;
import dev.strafbefehl.BharatHub.scheduler.TickManager;
import dev.strafbefehl.BharatHub.utility.ItemStackBuilder;
import dev.strafbefehl.BharatHub.utility.NamespacedKeys;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

import java.util.*;

/**
 * Optimized AbstractInventory with efficient refresh handling.
 * - Uses HashSet instead of ArrayList for O(1) contains checks
 * - Use TickManager instead of separate async scheduler
 * - Batch refresh all inventories together to reduce scheduler overhead
 */
public abstract class AbstractInventory implements Listener, TickManager.TickListener {

	private final DeluxeHubPlugin plugin;
	private final Set<UUID> openInventories; // Changed to HashSet for O(1) contains
	private final TickManager tickManager;
	private long refreshRate = -1; // In ticks
	private boolean refreshEnabled = false;
	private String inventoryKey; // For unique task naming

	public AbstractInventory(DeluxeHubPlugin plugin) {
		this.plugin = plugin;
		this.openInventories = new HashSet<>();
		this.tickManager = plugin.getTickManager();
		this.inventoryKey = getClass().getSimpleName();
		plugin.getServer().getPluginManager().registerEvents(this, plugin);
	}

	/**
	 * Set the refresh rate for this inventory (in milliseconds).
	 * Will use TickManager for efficient periodic updates.
	 *
	 * @param value Milliseconds between refreshes (converted to ticks)
	 */
	public void setInventoryRefresh(long value) {
		if (value <= 0)
			return;
		this.refreshRate = value / 50; // Convert milliseconds to server ticks
		this.refreshEnabled = true;
		this.tickManager.registerListener(this);
	}

	/**
	 * Called by TickManager at regular intervals.
	 */
	@Override
	public void onTick(int currentTick) {
		if (!refreshEnabled || refreshRate < 1
				|| !tickManager.shouldRun("inventory_" + inventoryKey, (int) refreshRate)) {
			return;
		}

		// Refresh all open inventories
		Iterator<UUID> iterator = openInventories.iterator();
		while (iterator.hasNext()) {
			UUID uuid = iterator.next();
			Player player = Bukkit.getPlayer(uuid);

			if (player == null || !player.getOpenInventory().getTopInventory().getHolder().equals(getInventory())) {
				// Player offline or inventory closed
				iterator.remove();
			} else {
				// Refresh the inventory
				refreshInventory(player, player.getOpenInventory().getTopInventory());
			}
		}
	}

	public abstract void onEnable();

	protected abstract Inventory getInventory();

	protected DeluxeHubPlugin getPlugin() {
		return plugin;
	}

	/**
	 * Refresh inventory items with placeholder replacements and player heads.
	 * Optimized to avoid unnecessary object creation.
	 */
	public void refreshInventory(Player player, Inventory inventory) {
		Inventory sourceInventory = getInventory();
		if (sourceInventory == null)
			return;

		// Only iterate up to the smaller inventory size
		int maxSlots = Math.min(inventory.getSize(), sourceInventory.getSize());

		for (int i = 0; i < maxSlots; i++) {
			ItemStack sourceItem = sourceInventory.getItem(i);

			// Skip empty or air items
			if (sourceItem == null || sourceItem.getType() == Material.AIR || !sourceItem.hasItemMeta()) {
				continue;
			}

			ItemStack item = sourceItem.clone();
			ItemMeta itemMeta = item.getItemMeta();

			if (itemMeta == null)
				continue;

			// Handle player heads specially
			if (item.getType() == Material.PLAYER_HEAD) {
				PersistentDataContainer dataContainer = itemMeta.getPersistentDataContainer();
				if (dataContainer.get(NamespacedKeys.Keys.PLAYER_HEAD.get(), PersistentDataType.BOOLEAN) != null) {
					if (itemMeta instanceof SkullMeta) {
						((SkullMeta) itemMeta).setOwnerProfile(player.getPlayerProfile());
						item.setItemMeta(itemMeta);
					}
				}
			}

			// Apply placeholders to display name and lore
			if (itemMeta.hasDisplayName()) {
				String displayName = itemMeta.getDisplayName();
				displayName = dev.strafbefehl.BharatHub.utility.PlaceholderUtil.setPlaceholders(displayName,
						player);
				displayName = dev.strafbefehl.BharatHub.utility.TextUtil.color(displayName);
				itemMeta.setDisplayName(displayName);
			}

			if (itemMeta.hasLore()) {
				List<String> lore = itemMeta.getLore();
				if (lore != null) {
					List<String> newLore = new ArrayList<>(lore.size());
					for (String line : lore) {
						line = dev.strafbefehl.BharatHub.utility.PlaceholderUtil.setPlaceholders(line, player);
						line = dev.strafbefehl.BharatHub.utility.TextUtil.color(line);
						newLore.add(line);
					}
					itemMeta.setLore(newLore);
				}
			}

			item.setItemMeta(itemMeta);
			inventory.setItem(i, item);
		}
	}

	public void openInventory(Player player) {
		Inventory inv = getInventory();
		if (inv == null)
			return;

		String title = "Inventory";
		if (inv.getHolder() instanceof InventoryBuilder) {
			title = ((InventoryBuilder) inv.getHolder()).getTitle();
		}

		// Create a new inventory with the same contents instead of cloning
		Inventory invClone = Bukkit.createInventory(inv.getHolder(), inv.getSize(), title);
		for (int i = 0; i < inv.getSize(); i++) {
			ItemStack item = inv.getItem(i);
			if (item != null && item.getType() != Material.AIR) {
				invClone.setItem(i, item.clone());
			}
		}

		refreshInventory(player, invClone);
		player.openInventory(invClone);

		if (refreshEnabled) {
			openInventories.add(player.getUniqueId());
		}
	}

	public Set<UUID> getOpenInventories() {
		return new HashSet<>(openInventories); // Return a copy to prevent external modifications
	}

	@EventHandler
	public void onInventoryClose(InventoryCloseEvent event) {
		if (event.getView().getTopInventory().getHolder() instanceof InventoryBuilder && refreshEnabled) {
			openInventories.remove(event.getPlayer().getUniqueId());
		}
	}

	/**
	 * Call when this inventory is disabled to clean up.
	 */
	public void disable() {
		if (refreshEnabled) {
			tickManager.unregisterListener(this);
		}
		openInventories.clear();
	}

}

