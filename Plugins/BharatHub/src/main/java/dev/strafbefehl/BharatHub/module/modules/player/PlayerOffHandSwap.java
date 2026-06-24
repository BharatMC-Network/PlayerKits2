package dev.strafbefehl.BharatHub.module.modules.player;

import dev.strafbefehl.BharatHub.DeluxeHubPlugin;
import dev.strafbefehl.BharatHub.module.modules.world.BuildMode;
import dev.strafbefehl.BharatHub.module.Module;
import dev.strafbefehl.BharatHub.module.ModuleType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;

public class PlayerOffHandSwap extends Module {

	public PlayerOffHandSwap(DeluxeHubPlugin plugin) {
		super(plugin, ModuleType.PLAYER_OFFHAND_LISTENER);
	}

	@Override
	public void onEnable() {
	}

	@Override
	public void onDisable() {
	}

	@EventHandler
	public void onPlayerSwapItem(PlayerSwapHandItemsEvent event) {
		BuildMode buildMode = (BuildMode) getPlugin().getModuleManager().getModule(ModuleType.BUILD_MODE);
		if (buildMode != null && buildMode.isPresent(event.getPlayer().getUniqueId())) return;
		event.setCancelled(true);
	}

	@EventHandler
	public void onInventoryClick(InventoryClickEvent event) {
		BuildMode buildMode = (BuildMode) getPlugin().getModuleManager().getModule(ModuleType.BUILD_MODE);
		if (buildMode != null && buildMode.isPresent(event.getWhoClicked().getUniqueId())) return;
		if (event.getRawSlot() != event.getSlot() && event.getCursor() != null && event.getSlot() == 40) {
			event.setCancelled(true);
		}
	}
}

