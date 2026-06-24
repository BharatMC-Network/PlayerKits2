package dev.strafbefehl.BharatHub.module.modules.world;

import dev.strafbefehl.BharatHub.DeluxeHubPlugin;
import dev.strafbefehl.BharatHub.config.ConfigType;
import dev.strafbefehl.BharatHub.cooldown.CooldownType;
import dev.strafbefehl.BharatHub.module.Module;
import dev.strafbefehl.BharatHub.module.ModuleType;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerMoveEvent;

import java.util.List;

public class Launchpad extends Module {

	private double launch;
	private double launchY;
	private List<String> actions;
	private Material topBlock;
	private Material bottomBlock;

	public Launchpad(DeluxeHubPlugin plugin) {
		super(plugin, ModuleType.LAUNCHPAD);
	}

	@Override
	public void onEnable() {
		FileConfiguration config = getConfig(ConfigType.SETTINGS);
		launch = config.getDouble("launchpad.launch_power", 1.3);
		launchY = config.getDouble("launchpad.launch_power_y", 1.2);
		actions = config.getStringList("launchpad.actions");

		try {
			topBlock = Material.valueOf(config.getString("launchpad.top_block").toUpperCase());
		} catch (IllegalArgumentException e) {
			// Fallback to a default material if invalid
			topBlock = Material.STONE_PRESSURE_PLATE;
			getPlugin().getLogger().warning("Invalid top block material in config. Defaulting to STONE_PRESSURE_PLATE");
		}

		try {
			bottomBlock = Material.valueOf(config.getString("launchpad.bottom_block").toUpperCase());
		} catch (IllegalArgumentException e) {
			// Fallback to a default material if invalid
			bottomBlock = Material.REDSTONE_BLOCK;
			getPlugin().getLogger().warning("Invalid bottom block material in config. Defaulting to REDSTONE_BLOCK");
		}

		if (launch > 4.0) launch = 4.0;
		if (launchY > 4.0) launchY = 4.0;
	}

	@Override
	public void onDisable() {
	}

	@EventHandler
	public void onPlayerMove(PlayerMoveEvent event) {
		// Only check if player moved to a different block
		if (event.getFrom().getBlockX() == event.getTo().getBlockX() &&
				event.getFrom().getBlockY() == event.getTo().getBlockY() &&
				event.getFrom().getBlockZ() == event.getTo().getBlockZ()) {
			return;
		}

		Player player = event.getPlayer();
		Block top = event.getTo().getBlock();
		if (inDisabledWorld(top.getWorld()))
			return;

		// Check for launchpad block
		Block bottom = top.getRelative(org.bukkit.block.BlockFace.DOWN);

		if (top.getType() == topBlock && bottom.getType() == bottomBlock) {
			// Check for cooldown
			if (tryCooldown(player.getUniqueId(), CooldownType.LAUNCHPAD, 1000)) {
				// Use the player's current view direction for launch
				player.setVelocity(player.getEyeLocation().getDirection().multiply(launch).setY(launchY));
				executeActions(player, actions);
			}
		}
	}

}

