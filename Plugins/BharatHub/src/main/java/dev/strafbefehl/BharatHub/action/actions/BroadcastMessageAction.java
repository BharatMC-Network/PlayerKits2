package dev.strafbefehl.BharatHub.action.actions;

import dev.strafbefehl.BharatHub.DeluxeHubPlugin;
import dev.strafbefehl.BharatHub.action.Action;
import dev.strafbefehl.BharatHub.utility.TextUtil;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class BroadcastMessageAction implements Action {

	@Override
	public String getIdentifier() {
		return "BROADCAST";
	}

	@Override
	public void execute(DeluxeHubPlugin plugin, Player player, String data) {
		if (data.contains("<center>") && data.contains("</center>")) data = TextUtil.getCenteredMessage(data);

		for (Player p : Bukkit.getOnlinePlayers()) {
			p.sendMessage(TextUtil.color(data));
		}
	}
}

