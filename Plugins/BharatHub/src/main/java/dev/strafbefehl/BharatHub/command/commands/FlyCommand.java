package dev.strafbefehl.BharatHub.command.commands;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.annotation.CommandAlias;
import co.aikar.commands.annotation.CommandCompletion;
import co.aikar.commands.annotation.CommandPermission;
import co.aikar.commands.annotation.Default;
import co.aikar.commands.annotation.Description;
import co.aikar.commands.annotation.Optional;
import dev.strafbefehl.BharatHub.DeluxeHubPlugin;
import dev.strafbefehl.BharatHub.config.Messages;
import dev.strafbefehl.BharatHub.module.ModuleType;
import dev.strafbefehl.BharatHub.module.modules.player.PvPMode;
import dev.strafbefehl.BharatHub.utility.NamespacedKeys;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataType;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@CommandAlias("fly")
@Description("Toggle flight mode")
public class FlyCommand extends BaseCommand {

	public static Map<UUID, Boolean> allowPlayerFly = new HashMap<>();
	private final DeluxeHubPlugin plugin;

	public FlyCommand(DeluxeHubPlugin plugin) {
		this.plugin = plugin;
	}

	public static void handleQuit(UUID uuid) {
		allowPlayerFly.remove(uuid);
	}

	@Default
	@CommandPermission("deluxehub.command.fly")
	@CommandCompletion("@players")
	public void onFly(CommandSender sender, @Optional String targetName) {
		if (targetName == null) {
			if (!(sender instanceof Player)) {
				sender.sendMessage("Console cannot toggle flight mode for itself!");
				return;
			}

			Player player = (Player) sender;
			togglePlayerFlight(player, player);
		} else {
			if (!sender.hasPermission("deluxehub.command.fly.others")) {
				Messages.NO_PERMISSION.send(sender);
				return;
			}

			Player target = Bukkit.getPlayer(targetName);
			if (target == null) {
				Messages.INVALID_PLAYER.send(sender, "%player%", targetName);
				return;
			}

			togglePlayerFlight(target, sender);
		}
	}

	private void togglePlayerFlight(Player target, CommandSender executor) {
		if (plugin.getModuleManager().isEnabled(ModuleType.PVP_MODE)) {
			PvPMode pvpMode = (PvPMode) plugin.getModuleManager().getModule(ModuleType.PVP_MODE);
			if (pvpMode.isPlayerInPvPMode(target.getUniqueId())) {
				if (target.equals(executor)) {
					Messages.IN_PVP_MODE.send(target);
				} else {
					executor.sendMessage("§cTarget player is in PvP mode!");
				}
				return;
			}
		}

		boolean newState = !target.getAllowFlight();
		target.setAllowFlight(newState);
		target.setFlying(newState);

		// Save state persistently
		target.getPersistentDataContainer().set(NamespacedKeys.PLAYER_FLYING, PersistentDataType.BYTE, (byte) (newState ? 1 : 0));
		allowPlayerFly.put(target.getUniqueId(), newState);

		if (newState) {
			Messages.FLIGHT_ENABLE.send(target);
			if (!target.equals(executor)) {
				Messages.FLIGHT_ENABLE_OTHER.send(executor, "%player%", target.getName());
			}
		} else {
			Messages.FLIGHT_DISABLE.send(target);
			if (!target.equals(executor)) {
				Messages.FLIGHT_DISABLE_OTHER.send(executor, "%player%", target.getName());
			}
		}
	}
}
