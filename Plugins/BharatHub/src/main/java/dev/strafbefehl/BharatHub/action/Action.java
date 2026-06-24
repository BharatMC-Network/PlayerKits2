package dev.strafbefehl.BharatHub.action;

import dev.strafbefehl.BharatHub.DeluxeHubPlugin;
import org.bukkit.entity.Player;

public interface Action {

	String getIdentifier();

	void execute(DeluxeHubPlugin plugin, Player player, String data);

}

