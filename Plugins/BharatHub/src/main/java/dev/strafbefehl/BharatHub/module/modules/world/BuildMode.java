package dev.strafbefehl.BharatHub.module.modules.world;

import dev.strafbefehl.BharatHub.DeluxeHubPlugin;
import dev.strafbefehl.BharatHub.config.ConfigType;
import dev.strafbefehl.BharatHub.config.Messages;
import dev.strafbefehl.BharatHub.scheduler.TickManager;
import dev.strafbefehl.BharatHub.utility.TextUtil;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.ComponentBuilder;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.ItemStack;

import java.util.*;

import dev.strafbefehl.BharatHub.module.Module;
import dev.strafbefehl.BharatHub.module.ModuleType;

/**
 * Optimized BuildMode Module.
 * - Managed by ModuleManager for proper lifecycle handling
 * - Uses TickManager for all periodic checks (every 5 ticks = ~250ms)
 * - Efficient iteration with proper null checks
 */
public class BuildMode extends Module implements TickManager.TickListener {
	private final Set<UUID> _players = new HashSet<>();
	private final Map<UUID, ItemStack[]> _inventories = new HashMap<>();
	private List<String> _worlds;
	private boolean _actionbar_enabled = true;
	private boolean _invertedWorlds = false;

	public BuildMode(DeluxeHubPlugin plugin) {
		super(plugin, ModuleType.BUILD_MODE);
	}

	@Override
	public void onEnable() {
		getPlugin().getTickManager().registerListener(this);

		FileConfiguration config = getPlugin().getConfigManager().getFile(ConfigType.SETTINGS).getConfig();
		this._actionbar_enabled = config.getBoolean("build_mode.use_actionbar_message");
		this._invertedWorlds = config.getBoolean("disabled-worlds.invert");
		this._worlds = config.getStringList("disabled-worlds.worlds");
	}

	@Override
	public void onDisable() {
		getPlugin().getTickManager().unregisterListener(this);
		_players.clear();
		_inventories.clear();
	}

	/**
	 * Called by TickManager periodically.
	 */
	@Override
	public void onTick(int currentTick) {
		// Run every 5 ticks (equivalent to old runTaskTimer with 5L period)
		if (!getPlugin().getTickManager().shouldRun("buildmode_check", 5)) {
			return;
		}

		if (Bukkit.getOnlinePlayers().isEmpty())
			return;

		// Efficient iteration with proper handling
		Iterator<UUID> iterator = _players.iterator();
		while (iterator.hasNext()) {
			UUID uuid = iterator.next();
			Player player = Bukkit.getPlayer(uuid);

			if (player == null) {
				// Player is offline, remove them
				iterator.remove();
				_inventories.remove(uuid);
				continue;
			}

			// Check if player is in a permitted world
			if (!isInPermittedWorld(player.getWorld().getName())) {
				player.getInventory().clear();
				iterator.remove();
				_inventories.remove(uuid);
				continue;
			}

			// Ensure game mode is creative
			if (player.getGameMode() != GameMode.CREATIVE) {
				player.setGameMode(GameMode.CREATIVE);
			}

			// Send action bar message if enabled
			if (_actionbar_enabled) {
				player.spigot().sendMessage(ChatMessageType.ACTION_BAR,
						new ComponentBuilder()
								.appendLegacy(TextUtil.color(String.valueOf(Messages.BUILD_MODE_ENABLED_ACTIONBAR)))
								.create());
			}
		}
	}

	@EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
	public void PlayerQuit(PlayerQuitEvent event) {
		final UUID uuid = event.getPlayer().getUniqueId();
		if (isPresent(uuid))
			removePlayer(uuid);
	}

	public void addPlayer(Player player) {
		UUID uuid = player.getUniqueId();
		_players.add(uuid);
		_inventories.put(uuid, player.getInventory().getContents()); // Save inventory
		player.getInventory().clear();
		player.setGameMode(GameMode.CREATIVE);
		player.getInventory().setHeldItemSlot(0);
	}

	public void removePlayer(UUID uuid) {
		Player player = Bukkit.getPlayer(uuid);
		if (player == null) {
			// Player is offline, just clean up data
			_players.remove(uuid);
			_inventories.remove(uuid);
			return;
		}

		_players.remove(uuid);
		player.getInventory().clear();
		player.setGameMode(GameMode.SURVIVAL);

		if (_inventories.containsKey(uuid)) {
			player.getInventory().setContents(_inventories.get(uuid)); // Restore inventory
			_inventories.remove(uuid);
		}
	}

	public boolean isPresent(UUID uuid) {
		return _players.contains(uuid);
	}

	public boolean isInPermittedWorld(String world) {
		return _invertedWorlds == _worlds.contains(world);
	}

	/**
	 * Called when plugin disables to clean up.
	 */
	public void disable() {
		getPlugin().getTickManager().unregisterListener(this);
		_players.clear();
		_inventories.clear();
	}
}

