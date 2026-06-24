package dev.strafbefehl.BharatHub.inventory.inventories;

import dev.strafbefehl.BharatHub.DeluxeHubPlugin;
import dev.strafbefehl.BharatHub.inventory.AbstractInventory;
import dev.strafbefehl.BharatHub.inventory.InventoryBuilder;
import dev.strafbefehl.BharatHub.inventory.InventoryItem;
import dev.strafbefehl.BharatHub.utility.ItemStackBuilder;
import dev.strafbefehl.BharatHub.utility.TextUtil;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.inventory.Inventory;

public class CustomGUI extends AbstractInventory {

	private InventoryBuilder inventory;
	private final FileConfiguration config;

	public CustomGUI(DeluxeHubPlugin plugin, FileConfiguration config) {
		super(plugin);
		this.config = config;
	}

	@Override
	public void onEnable() {

		InventoryBuilder inventoryBuilder = new InventoryBuilder(config.getInt("slots"), TextUtil.color(config.getString("title")));

		if (config.contains("refresh") && config.getBoolean("refresh.enabled")) {
			setInventoryRefresh(config.getLong("refresh.rate"));
		}

		for (String entry : config.getConfigurationSection("items").getKeys(false)) {

			try {
				ItemStackBuilder builder = ItemStackBuilder.getItemStack(config.getConfigurationSection("items." + entry));

				InventoryItem inventoryItem;
				if (!config.contains("items." + entry + ".actions")) {
					inventoryItem = new InventoryItem(builder.build());
				} else {
					inventoryItem = new InventoryItem(builder.build()).addClickAction(p -> getPlugin().getActionManager().executeActions(p, config.getStringList("items." + entry + ".actions")));
				}

				if (config.contains("items." + entry + ".slots")) {
					for (String slot : config.getStringList("items." + entry + ".slots")) {
						inventoryBuilder.setItem(Integer.parseInt(slot), inventoryItem);
					}
				} else if (config.contains("items." + entry + ".slot")) {
					int slot = config.getInt("items." + entry + ".slot");
					if (slot == -1) {
						for (int i = 0; i < inventoryBuilder.getSize(); i++) {
							if (inventoryBuilder.getIcon(i) == null) {
								inventoryBuilder.setItem(i, inventoryItem);
							}
						}
					} else inventoryBuilder.setItem(slot, inventoryItem);
				}

			} catch (Exception e) {
				e.printStackTrace();
				getPlugin().getLogger().warning("There was an error loading GUI item ID '" + entry + "', skipping..");
			}
		}

		inventory = inventoryBuilder;

	}

	@Override
	protected Inventory getInventory() {
		return inventory.getInventory();
	}
}

