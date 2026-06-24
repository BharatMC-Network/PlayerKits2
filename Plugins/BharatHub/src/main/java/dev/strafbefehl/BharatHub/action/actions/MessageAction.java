package dev.strafbefehl.BharatHub.action.actions;

import dev.strafbefehl.BharatHub.DeluxeHubPlugin;
import dev.strafbefehl.BharatHub.action.Action;
import dev.strafbefehl.BharatHub.utility.TextUtil;
import org.bukkit.entity.Player;

public class MessageAction implements Action {

	@Override
	public String getIdentifier() {
		return "MESSAGE";
	}

	@Override
	public void execute(DeluxeHubPlugin plugin, Player player, String data) {
		if (data.contains("<center>") && data.contains("</center>")) data = TextUtil.getCenteredMessage(data);
		player.sendMessage(TextUtil.color(data));
	}
}

