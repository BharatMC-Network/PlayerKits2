package dev.strafbefehl.BharatHub.inventory;

import org.bukkit.Bukkit;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

import java.util.HashMap;
import java.util.Map;

public class InventoryBuilder implements InventoryHolder {

	private final Map<Integer, InventoryItem> icons;
	private int size;
	private final String title;
	private Inventory cachedInventory;

	public InventoryBuilder(int size, String title) {
		this.icons = new HashMap<>();
		this.size = size;
		this.title = title;
	}

	public int getSize() {
		return size;
	}

	public String getTitle() {
		return title;
	}

	public void setItem(int slot, InventoryItem item) {
		icons.put(slot, item);
		cachedInventory = null; // Invalidate cache on change
	}

	public InventoryItem getIcon(final int slot) {
		return icons.get(slot);
	}

	public Map<Integer, InventoryItem> getIcons() {
		return icons;
	}

	public Inventory getInventory() {
		if (cachedInventory != null) return cachedInventory;

		if (size > 54) size = 54;
		else if (size < 9) size = 9;

		cachedInventory = Bukkit.createInventory(this, size, title);
		for (Map.Entry<Integer, InventoryItem> entry : icons.entrySet()) {
			cachedInventory.setItem(entry.getKey(), entry.getValue().getItemStack());
		}
		return cachedInventory;
	}
}

