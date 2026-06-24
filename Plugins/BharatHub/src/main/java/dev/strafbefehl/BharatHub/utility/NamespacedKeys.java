package dev.strafbefehl.BharatHub.utility;

import dev.strafbefehl.BharatHub.DeluxeHubPlugin;
import org.bukkit.NamespacedKey;
import org.bukkit.plugin.java.JavaPlugin;

public class NamespacedKeys {
	public static NamespacedKey HOLOGRAM_TAG;
	public static NamespacedKey PLAYER_FLYING;
	public static NamespacedKey BHARATHUB_ITEM;
	public static NamespacedKey HOTBAR_ITEM;

	public enum Keys {
		PLAYER_HEAD("dhub.cgui.playerhead"),
		PVP_MODE_ITEM("dhub.pvpmode.item"),
		PVP_MODE_SWITCHER("dhub.pvpmode.switcher"),
		PVP_MODE_SWITCHER_STATE("dhub.pvpmode.switcher.state"),
		TELEPORTATION_BOW_ITEM("dhub.teleportationbow"),
		PLAYER_HIDER("dhub.playerhider"),
		PLAYER_HIDER_STATE("dhub.playerhider.state"),
		PLAYER_FLYING("dhub.player.flying"),
		BHARATHUB_ITEM("dhub.item.protected"),
		HOTBAR_ITEM("dhub.item.hotbar");

		private final String key;

		Keys(String key) {
			this.key = key;
		}

		public String getKey() {
			return key;
		}

		public NamespacedKey get() {
			return NamespacedKey.fromString(key);
		}
	}

	public static void registerKeys() {
		DeluxeHubPlugin plugin = JavaPlugin.getPlugin(DeluxeHubPlugin.class);
		HOLOGRAM_TAG = new NamespacedKey(plugin, "hologram_tag");
		PLAYER_FLYING = new NamespacedKey(plugin, "player_flying");
		BHARATHUB_ITEM = new NamespacedKey(plugin, "bharathub_item");
		HOTBAR_ITEM = new NamespacedKey(plugin, "hotbar_item");

		for (Keys keys : Keys.values()) {
			new NamespacedKey(plugin, keys.getKey());
		}
	}
}



