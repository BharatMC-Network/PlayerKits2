package dev.strafbefehl.BharatHub.action.actions;

import dev.strafbefehl.BharatHub.DeluxeHubPlugin;
import dev.strafbefehl.BharatHub.action.Action;
import org.bukkit.entity.Player;

public class CloseInventoryAction implements Action {

	@Override
	public String getIdentifier() {
		return "CLOSE";
	}

	@Override
	public void execute(DeluxeHubPlugin plugin, Player player, String data) {
		player.closeInventory();
	}
}

