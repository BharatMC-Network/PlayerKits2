package dev.strafbefehl.BharatHub.inventory;

import dev.strafbefehl.BharatHub.module.modules.world.BuildMode;
import dev.strafbefehl.BharatHub.module.ModuleType;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class InventoryListener implements Listener {

	@EventHandler(priority = org.bukkit.event.EventPriority.HIGHEST)
	public void onInventoryClick(InventoryClickEvent event) {
		dev.strafbefehl.BharatHub.DeluxeHubPlugin plugin = org.bukkit.plugin.java.JavaPlugin.getPlugin(dev.strafbefehl.BharatHub.DeluxeHubPlugin.class);
		BuildMode buildMode = (BuildMode) plugin.getModuleManager().getModule(dev.strafbefehl.BharatHub.module.ModuleType.BUILD_MODE);
		if (buildMode != null && buildMode.isPresent(event.getWhoClicked().getUniqueId())) return;

		// Check if the clicked inventory OR the top inventory is one of ours
		boolean isCustom = (event.getView().getTopInventory().getHolder() instanceof InventoryBuilder) ||
						   (event.getClickedInventory() != null && event.getClickedInventory().getHolder() instanceof InventoryBuilder);

		if (isCustom) {
			event.setCancelled(true);

			if (event.getWhoClicked() instanceof Player) {

				Player player = (Player) event.getWhoClicked();
				ItemStack itemStack = event.getCurrentItem();

				if (itemStack == null || itemStack.getType() == Material.AIR) return;

				InventoryBuilder customHolder = (InventoryBuilder) event.getView().getTopInventory().getHolder();
				InventoryItem item = customHolder.getIcon(event.getRawSlot());

				if (item == null) return;

				for (final ClickAction clickAction : item.getClickActions()) {
					clickAction.execute(player);
				}
			}
		}
	}

	@EventHandler(priority = org.bukkit.event.EventPriority.HIGHEST)
	public void onInventoryDrag(org.bukkit.event.inventory.InventoryDragEvent event) {
		dev.strafbefehl.BharatHub.DeluxeHubPlugin plugin = org.bukkit.plugin.java.JavaPlugin.getPlugin(dev.strafbefehl.BharatHub.DeluxeHubPlugin.class);
		BuildMode buildMode = (BuildMode) plugin.getModuleManager().getModule(dev.strafbefehl.BharatHub.module.ModuleType.BUILD_MODE);
		if (buildMode != null && buildMode.isPresent(event.getWhoClicked().getUniqueId())) return;

		// Check if the GUI is one of ours
		if (event.getView().getTopInventory().getHolder() instanceof InventoryBuilder) {
			// Cancel if any of the dragged slots are within the top inventory (the GUI)
			for (int slot : event.getRawSlots()) {
				if (slot < event.getView().getTopInventory().getSize()) {
					event.setCancelled(true);
					return;
				}
			}
		}
	}
}

