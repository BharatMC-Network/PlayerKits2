package dev.strafbefehl.BharatHub.action.actions;

import dev.strafbefehl.BharatHub.DeluxeHubPlugin;
import dev.strafbefehl.BharatHub.action.Action;
import dev.strafbefehl.BharatHub.utility.TextUtil;
import dev.strafbefehl.BharatHub.utility.reflection.ActionBar;
import org.bukkit.entity.Player;

public class ActionbarAction implements Action {

	@Override
	public String getIdentifier() {
		return "ACTIONBAR";
	}

	@Override
	public void execute(DeluxeHubPlugin plugin, Player player, String data) {
		ActionBar.sendActionBar(player, TextUtil.color(data));
	}
}

