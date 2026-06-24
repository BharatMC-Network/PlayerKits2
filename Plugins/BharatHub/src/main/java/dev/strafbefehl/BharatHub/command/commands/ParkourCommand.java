package dev.strafbefehl.BharatHub.command.commands;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.annotation.CommandAlias;
import co.aikar.commands.annotation.CommandPermission;
import co.aikar.commands.annotation.Default;
import co.aikar.commands.annotation.Description;
import co.aikar.commands.annotation.Subcommand;
import dev.strafbefehl.BharatHub.DeluxeHubPlugin;
import dev.strafbefehl.BharatHub.config.Messages;
import dev.strafbefehl.BharatHub.module.ModuleType;
import dev.strafbefehl.BharatHub.module.modules.world.Parkour;
import dev.strafbefehl.BharatHub.utility.TextUtil;
import org.bukkit.entity.Player;

@CommandAlias("parkour|pk")
@Description("Access the parkour system")
public class ParkourCommand extends BaseCommand {

	private final DeluxeHubPlugin plugin;

	public ParkourCommand(DeluxeHubPlugin plugin) {
		this.plugin = plugin;
	}

	@Default
	@CommandPermission("deluxehub.command.parkour")
	public void onDefault(Player player) {
		Parkour parkour = (Parkour) plugin.getModuleManager().getModule(ModuleType.PARKOUR);
		if (parkour == null) {
			player.sendMessage(TextUtil.color("&cParkour module is disabled!"));
			return;
		}

		parkour.teleportToStart(player);
	}

	@Subcommand("status")
	@CommandPermission("deluxehub.command.parkour.status")
	public void onStatus(Player player) {
		Parkour parkour = (Parkour) plugin.getModuleManager().getModule(ModuleType.PARKOUR);
		if (parkour == null) {
			player.sendMessage(TextUtil.color("&cParkour module is disabled!"));
			return;
		}

		Messages.PARKOUR_STATUS.send(player, "%status%", parkour.isInParkour(player) ? "&aActive" : "&cInactive");
	}
}
