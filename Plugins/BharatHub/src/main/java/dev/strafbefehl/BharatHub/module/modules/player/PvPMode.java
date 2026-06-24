package dev.strafbefehl.BharatHub.module.modules.player;

import dev.strafbefehl.BharatHub.DeluxeHubPlugin;
import dev.strafbefehl.BharatHub.config.ConfigType;
import dev.strafbefehl.BharatHub.config.Messages;
import dev.strafbefehl.BharatHub.module.Module;
import dev.strafbefehl.BharatHub.module.ModuleType;
import dev.strafbefehl.BharatHub.module.modules.hotbar.HotbarItem;
import dev.strafbefehl.BharatHub.module.modules.hotbar.HotbarManager;
import dev.strafbefehl.BharatHub.module.modules.hotbar.PlayerHider;
import dev.strafbefehl.BharatHub.scheduler.TickManager;
import dev.strafbefehl.BharatHub.utility.ItemStackBuilder;
import dev.strafbefehl.BharatHub.utility.NamespacedKeys;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.ComponentBuilder;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.*;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

import java.util.*;

/**
 * High-performance PvPMode module.
 * - Uses central TickManager for all countdowns (O(1) overhead)
 * - HashSet for O(1) status lookups
 * - Optimized item metadata handling
 */
public class PvPMode extends Module implements TickManager.TickListener {
	private short _slot;
	private short _time_to_enable;
	private short _time_to_disable;
	private final EnumMap<PvPSwitcherState, ItemStack> _switcher = new EnumMap<>(PvPSwitcherState.class);
	private final EnumMap<PvPItemType, List<ItemStack>> _items = new EnumMap<>(PvPItemType.class);
	private final Set<UUID> _playersInPvP = new HashSet<>();
	private final Map<UUID, Integer> _countdownPlayers = new HashMap<>(); // UUID -> Ticks Left
	private final Map<UUID, Boolean> _countdownDirection = new HashMap<>(); // UUID -> True: Enable, False: Disable
	private final Map<UUID, ItemStack[]> _savedInventories = new HashMap<>();
	private final Map<UUID, ItemStack[]> _savedArmor = new HashMap<>();

	public enum PvPSwitcherState {
		PVP_ON, PVP_OFF
	}

	public enum PvPItemType {
		SWORD(0), HELMET(-1), CHESTPLATE(-1), LEGGINGS(-1), BOOTS(-1), OTHER(-1);

		private final int _slot;

		PvPItemType(int slot) {
			_slot = slot;
		}

		public int getSlot() {
			return _slot;
		}
	}

	public PvPMode(DeluxeHubPlugin plugin) {
		super(plugin, ModuleType.PVP_MODE);
	}

	@Override
	public void onEnable() {
		ConfigurationSection config = getPlugin().getConfigManager().getFile(ConfigType.SETTINGS).getConfig()
				.getConfigurationSection("pvp_mode");
		if (config == null)
			return;

		_slot = (short) config.getInt("slot");
		_time_to_enable = (short) config.getInt("time_to_enable", 1);
		_time_to_disable = (short) config.getInt("time_to_disable", 5);

		ConfigurationSection switcherSection = config.getConfigurationSection("switcher");
		if (switcherSection != null) {
			for (PvPSwitcherState state : PvPSwitcherState.values()) {
				ConfigurationSection section = switcherSection.getConfigurationSection(state.name().toLowerCase());
				if (section == null)
					continue;
				_switcher.put(state,
						ItemStackBuilder.getItemStack(switcherSection).addPartialData(section)
								.addNamespacedKey(NamespacedKeys.Keys.PVP_MODE_SWITCHER.get(),
										PersistentDataType.BOOLEAN, true)
								.addNamespacedKey(NamespacedKeys.Keys.PVP_MODE_SWITCHER_STATE.get(),
										PersistentDataType.BOOLEAN, state != PvPSwitcherState.PVP_OFF)
								.build());
			}
		}

		ConfigurationSection itemsSection = config.getConfigurationSection("items");
		if (itemsSection != null) {
			for (PvPItemType type : PvPItemType.values()) {
				ConfigurationSection section = itemsSection.getConfigurationSection(type.name().toLowerCase());
				if (section == null) {
					if (type == PvPItemType.OTHER) {
						List<LinkedHashMap<String, ?>> list = (List<LinkedHashMap<String, ?>>) itemsSection.getList("other");
						if (list != null) {
							_items.put(type, new ArrayList<>());
							for (LinkedHashMap<String, ?> map : list) {
								ItemStack item = ItemStackBuilder.getItemStack(map)
										.addNamespacedKey(NamespacedKeys.Keys.PVP_MODE_ITEM.get(), PersistentDataType.BOOLEAN, true).build();
								_items.get(type).add(item);
							}
						}
					}
					continue;
				}
				List<ItemStack> itemList = new ArrayList<>();
				itemList.add(ItemStackBuilder.getItemStack(section)
						.addNamespacedKey(NamespacedKeys.Keys.PVP_MODE_ITEM.get(), PersistentDataType.BOOLEAN, true).build());
				_items.put(type, itemList);
			}
		}

		// Register with TickManager for high-performance countdowns
		getPlugin().getTickManager().registerListener(this);
	}

	@Override
	public void onTick(int currentTick) {
		// Run every 20 ticks (1 second) for countdown updates
		if (!getPlugin().getTickManager().shouldRun("pvp_countdown", 20))
			return;

		if (_countdownPlayers.isEmpty())
			return;

		Iterator<Map.Entry<UUID, Integer>> iterator = _countdownPlayers.entrySet().iterator();
		while (iterator.hasNext()) {
			Map.Entry<UUID, Integer> entry = iterator.next();
			UUID uuid = entry.getKey();
			int timeLeft = entry.getValue() - 1;
			Player player = getPlugin().getServer().getPlayer(uuid);

			if (player == null || !player.isOnline()) {
				iterator.remove();
				_countdownDirection.remove(uuid);
				continue;
			}

			boolean enabling = _countdownDirection.get(uuid);

			if (timeLeft > 0) {
				entry.setValue(timeLeft);
				String msg = enabling ? Messages.PVP_MODE_SWITCH_ON_TIME.toString()
						: Messages.PVP_MODE_SWITCH_OFF_TIME.toString();
				
				String formattedMsg = msg.replaceAll("&", "§").replace("%time%", String.valueOf(timeLeft));
				player.sendTitle(" ", formattedMsg, 0, 21, 0);
			} else {
				// Countdown finished
				iterator.remove();
				_countdownDirection.remove(uuid);
				if (enabling) {
					enablePvP(player);
				} else {
					disablePvP(player);
				}
				player.sendTitle(" ", " ", 0, 5, 0); // Clear subtitle
			}
		}
	}

	private void enablePvP(Player player) {
		UUID uuid = player.getUniqueId();
		_playersInPvP.add(uuid);
		PlayerInventory inv = player.getInventory();
		
		// Save inventory before clearing
		_savedInventories.put(uuid, inv.getContents());
		_savedArmor.put(uuid, inv.getArmorContents());
		
		// Clean up EVERYTHING to ensure a fresh combat state and remove third-party items like GadgetsMenu
		inv.clear();
		inv.setArmorContents(null);

		for (PvPItemType itemType : PvPItemType.values()) {
			List<ItemStack> is = _items.get(itemType);
			if (is == null || is.isEmpty())
				continue;
			switch (itemType) {
				case SWORD:
					short slot = (short) itemType.getSlot();
					while (inv.getItem(slot) != null) {
						slot = (short) ((slot + 1) % 9);
					}
					inv.setItem(slot, is.get(0));
					inv.setHeldItemSlot(slot);
					continue;
				case HELMET:
					inv.setHelmet(is.get(0));
					break;
				case CHESTPLATE:
					inv.setChestplate(is.get(0));
					break;
				case LEGGINGS:
					inv.setLeggings(is.get(0));
					break;
				case BOOTS:
					inv.setBoots(is.get(0));
					break;
				default:
					for (ItemStack item : is)
						for (int i = 0; i < 9; i++) {
							if (inv.getItem(i) == null) {
								inv.setItem(i, item);
								break;
							}
						}
			}
		}
		inv.setItem(8, _switcher.get(PvPSwitcherState.PVP_ON));
		player.setAllowFlight(false);
		player.setFlying(false);
		player.spigot().sendMessage(ChatMessageType.ACTION_BAR,
				new ComponentBuilder().appendLegacy(Messages.PVP_MODE_LETS_FIGHT.toString().replaceAll("&", "§"))
						.create());
	}

	private void disablePvP(Player player) {
		UUID uuid = player.getUniqueId();
		_playersInPvP.remove(uuid);
		
		PlayerInventory inv = player.getInventory();
		inv.clear();
		inv.setArmorContents(null);

		// Restore saved inventory
		ItemStack[] savedInv = _savedInventories.remove(uuid);
		ItemStack[] savedArmor = _savedArmor.remove(uuid);

		if (savedInv != null) {
			inv.setContents(savedInv);
		}
		if (savedArmor != null) {
			inv.setArmorContents(savedArmor);
		}

		// Only give Hub items if we didn't just restore a full inventory
		if (savedInv == null) {
			HotbarManager hotbarManager = (HotbarManager) getPlugin().getModuleManager().getModule(ModuleType.HOTBAR_ITEMS);
			PlayerHider playerHider = (PlayerHider) getPlugin().getModuleManager().getModule(ModuleType.PLAYER_HIDER);

			// Restore Hub Items
			if (hotbarManager != null) {
				hotbarManager.giveItems(player);
				hotbarManager.changeToJoinSlot(player);
			}
			
			if (playerHider != null) {
				playerHider.giveItem(player);
			}

			// Restore Switcher in its specific slot
			player.getInventory().setItem(_slot, _switcher.get(PvPSwitcherState.PVP_OFF));
		} else {
			// If we DID restore, we should still ensure the switcher is updated to the OFF state if it exists
			for (int i = 0; i < inv.getSize(); i++) {
				ItemStack item = inv.getItem(i);
				if (item != null && item.hasItemMeta() && item.getItemMeta().getPersistentDataContainer()
						.has(dev.strafbefehl.BharatHub.utility.NamespacedKeys.Keys.PVP_MODE_SWITCHER_STATE.get(), org.bukkit.persistence.PersistentDataType.BOOLEAN)) {
					inv.setItem(i, _switcher.get(PvPSwitcherState.PVP_OFF));
					break;
				}
			}
		}
		
		player.sendTitle(" ", " ", 0, 5, 0); // Clear subtitle
	}

	private void removePvPItems(Player player) {
		PlayerInventory inv = player.getInventory();
		
		// Clear armor
		inv.setHelmet(null);
		inv.setChestplate(null);
		inv.setLeggings(null);
		inv.setBoots(null);
		
		// Remove items with PVP_MODE_ITEM or PVP_MODE_SWITCHER tag
		for (int i = 0; i < inv.getSize(); i++) {
			ItemStack item = inv.getItem(i);
			if (item == null || !item.hasItemMeta()) continue;
			
			PersistentDataContainer container = item.getItemMeta().getPersistentDataContainer();
			if (container.has(NamespacedKeys.Keys.PVP_MODE_ITEM.get(), PersistentDataType.BOOLEAN)
					|| container.has(NamespacedKeys.Keys.PVP_MODE_SWITCHER.get(), PersistentDataType.BOOLEAN)) {
				inv.clear(i);
			}
		}
	}

	@EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
	public void onJoin(PlayerJoinEvent ev) {
		Player player = ev.getPlayer();
		PlayerInventory inv = player.getInventory();
		inv.setHelmet(null);
		inv.setChestplate(null);
		inv.setLeggings(null);
		inv.setBoots(null);
		// Optimized removal of pvp items
		for (int i = 0; i < inv.getSize(); i++) {
			ItemStack item = inv.getItem(i);
			if (item != null && item.hasItemMeta() && item.getItemMeta().getPersistentDataContainer()
					.has(NamespacedKeys.Keys.PVP_MODE_ITEM.get(), PersistentDataType.BOOLEAN)) {
				inv.clear(i);
			}
		}
		giveSwitcher(player);
	}

	@EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
	public void onChangeItem(PlayerItemHeldEvent ev) {
		Player player = ev.getPlayer();
		UUID uuid = player.getUniqueId();

		// Cancel existing countdown if player switches items
		if (_countdownPlayers.containsKey(uuid)) {
			_countdownPlayers.remove(uuid);
			_countdownDirection.remove(uuid);
			player.spigot().sendMessage(ChatMessageType.ACTION_BAR, new ComponentBuilder().append(" ").create());
		}

		PlayerInventory inv = player.getInventory();
		ItemStack item = inv.getItem(ev.getNewSlot());
		if (item == null || !item.hasItemMeta())
			return;

		PersistentDataContainer container = item.getItemMeta().getPersistentDataContainer();
		Boolean isSwitcher = container.get(NamespacedKeys.Keys.PVP_MODE_SWITCHER.get(), PersistentDataType.BOOLEAN);
		if (isSwitcher == null || !isSwitcher)
			return;

		Boolean isStateOn = container.get(NamespacedKeys.Keys.PVP_MODE_SWITCHER_STATE.get(), PersistentDataType.BOOLEAN);
		if (isStateOn == null)
			return;

		// Start new countdown via TickManager
		boolean enabling = !isStateOn;
		_countdownPlayers.put(uuid, enabling ? (int) _time_to_enable : (int) _time_to_disable);
		_countdownDirection.put(uuid, enabling); // If current state is OFF (false), we want to ENABLE (true)
	}

	@EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
	public void onItemMove(InventoryClickEvent ev) {
		ItemStack movedItem = ev.getCurrentItem();
		if (movedItem == null || !movedItem.hasItemMeta())
			return;
		PersistentDataContainer container = movedItem.getItemMeta().getPersistentDataContainer();
		if (container.has(NamespacedKeys.Keys.PVP_MODE_ITEM.get(), PersistentDataType.BOOLEAN)
				|| container.has(NamespacedKeys.Keys.PVP_MODE_SWITCHER.get(), PersistentDataType.BOOLEAN)) {
			ev.setCancelled(true);
		}
	}


	@EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
	public void onPlayerDeath(PlayerDeathEvent event) {
		UUID uuid = event.getEntity().getUniqueId();
		if (_playersInPvP.contains(uuid)) {
			event.getEntity().getInventory().clear();
			removePlayer(uuid);
		}
	}

	@EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
	public void onRespawn(PlayerRespawnEvent event) {
		giveSwitcher(event.getPlayer());
	}

	@EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
	public void onWorldChange(PlayerChangedWorldEvent event) {
		removePlayer(event.getPlayer().getUniqueId());
	}

	@EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
	public void onLeave(PlayerQuitEvent ev) {
		removePlayer(ev.getPlayer().getUniqueId());
	}

	public final boolean isPlayerInPvPMode(UUID uuid) {
		return _playersInPvP.contains(uuid);
	}

	private void removePlayer(UUID uuid) {
		_playersInPvP.remove(uuid);
		_countdownPlayers.remove(uuid);
		_countdownDirection.remove(uuid);
		_savedInventories.remove(uuid);
		_savedArmor.remove(uuid);
	}

	public void giveSwitcher(Player player) {
		Inventory inv = player.getInventory();
		int slot = -1;
		for (int i = 0; i < 9; i++) {
			int checkSlot = (_slot + i) % 9;
			ItemStack item = inv.getItem(checkSlot);
			if (item == null || (item.hasItemMeta() && item.getItemMeta().getPersistentDataContainer()
					.has(NamespacedKeys.Keys.PVP_MODE_SWITCHER_STATE.get(), PersistentDataType.BOOLEAN))) {
				slot = checkSlot;
				break;
			}
		}
		if (slot == -1) {
			Messages.PVP_MODE_NO_EMPTY_SLOT_FOUND.send(player);
			return;
		}
		inv.setItem(slot, _switcher.get(PvPSwitcherState.PVP_OFF));
	}

	@Override
	public void onDisable() {
		getPlugin().getTickManager().unregisterListener(this);
	}
}
