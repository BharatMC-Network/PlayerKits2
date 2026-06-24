package dev.strafbefehl.BharatHub.action.actions;

import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;
import dev.strafbefehl.BharatHub.DeluxeHubPlugin;
import dev.strafbefehl.BharatHub.action.Action;
import org.bukkit.entity.Player;

public class ProxyAction implements Action {

	@Override
	public String getIdentifier() {
		return "PROXY";
	}

	@Override
	public void execute(DeluxeHubPlugin plugin, Player player, String data) {
		ByteArrayDataOutput out = ByteStreams.newDataOutput();
		out.writeUTF("Connect");
		out.writeUTF(data);
		player.sendPluginMessage(plugin, "BungeeCord", out.toByteArray());
	}
}

