package dev.strafbefehl.BharatHub.utility;

import dev.strafbefehl.BharatHub.utility.cache.PlaceholderCache;
import me.clip.placeholderapi.PlaceholderAPI;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.cacheddata.CachedMetaData;
import net.luckperms.api.model.user.User;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;

/**
 * Optimized placeholder replacement utility with caching support.
 * PlaceholderAPI results are cached to avoid repeated expensive calculations.
 */
public class PlaceholderUtil {

	public static boolean PAPI;
	public static boolean LP;
	private static final PlaceholderCache CACHE = new PlaceholderCache(2000); // 2 second TTL

	public static String setPlaceholders(String text, Player player) {
		if (text == null || text.isEmpty())
			return text;
		if (player == null)
			return setPlaceholdersNoPlayer(text);

		String originalText = text; // Store original for cache key

		// Check cache first for expensive PAPI replacements
		if (PAPI) {
			String cached = CACHE.get(player.getUniqueId(), originalText);
			if (cached != null) {
				return cached;
			}
		}

		// Replace built-in placeholders (cheap operations)
		if (text.contains("%player%")) {
			text = text.replace("%player%", player.getName());
		}

		if (text.contains("%location%")) {
			Location location = player.getLocation();
			text = text.replace("%location%",
					location.getBlockX() + ", " + location.getBlockY() + ", " + location.getBlockZ());
		}

		// Replace online placeholders (cheap, shared for all players)
		if (text.contains("%online%")) {
			text = text.replace("%online%", String.valueOf(Bukkit.getServer().getOnlinePlayers().size()));
		}

		if (text.contains("%online_max%")) {
			text = text.replace("%online_max%", String.valueOf(Bukkit.getServer().getMaxPlayers()));
		}

		// LuckPerms-specific placeholders
		if (LP && (text.contains("%luckperms_") || text.contains("%lp_"))) {
			text = replaceLuckPermsPlaceholders(text, player);
		}

		// Expensive PAPI replacements (cached)
		if (PAPI) {
			text = PlaceholderAPI.setPlaceholders(player, text);
		}

		if (PAPI || LP) {
			CACHE.put(player.getUniqueId(), originalText, text);
		}

		return text;
	}

	/**
	 * Set placeholders without a specific player context.
	 * Returns a shared cached value for online/max_players.
	 */
	private static String setPlaceholdersNoPlayer(String text) {
		if (text.contains("%online%"))
			text = text.replace("%online%", String.valueOf(Bukkit.getServer().getOnlinePlayers().size()));

		if (text.contains("%online_max%"))
			text = text.replace("%online_max%", String.valueOf(Bukkit.getServer().getMaxPlayers()));

		return text;
	}

	private static String replaceLuckPermsPlaceholders(String text, Player player) {
		if (player == null || !LP) {
			return text;
		}

		try {
			LuckPerms luckPerms = LuckPermsProvider.get();
			if (luckPerms == null) {
				return text;
			}

			User user = luckPerms.getPlayerAdapter(Player.class).getUser(player);
			if (user == null) {
				return text;
			}

			CachedMetaData metaData = user.getCachedData().getMetaData(user.getQueryOptions());
			String prefix = metaData.getPrefix() == null ? "" : metaData.getPrefix();
			String suffix = metaData.getSuffix() == null ? "" : metaData.getSuffix();
			String primaryGroup = user.getPrimaryGroup() == null ? "" : user.getPrimaryGroup();

			if (text.contains("%luckperms_prefix%")) {
				text = text.replace("%luckperms_prefix%", prefix);
			}
			if (text.contains("%luckperms_suffix%")) {
				text = text.replace("%luckperms_suffix%", suffix);
			}
			if (text.contains("%luckperms_primary_group%")) {
				text = text.replace("%luckperms_primary_group%", primaryGroup);
			}
			if (text.contains("%luckperms_group%")) {
				text = text.replace("%luckperms_group%", primaryGroup);
			}
			if (text.contains("%lp_prefix%")) {
				text = text.replace("%lp_prefix%", prefix);
			}
			if (text.contains("%lp_suffix%")) {
				text = text.replace("%lp_suffix%", suffix);
			}
			if (text.contains("%lp_primary_group%")) {
				text = text.replace("%lp_primary_group%", primaryGroup);
			}
			if (text.contains("%lp_group%")) {
				text = text.replace("%lp_group%", primaryGroup);
			}
		} catch (Exception ignored) {
		}
		return text;
	}

	/**
	 * Clear cached placeholders for a player (call on player quit).
	 *
	 * @param uuid The player's UUID
	 */
	public static void clearPlayerCache(java.util.UUID uuid) {
		CACHE.clearPlayer(uuid);
	}

	/**
	 * Clear all cached placeholders.
	 */
	public static void clearCache() {
		CACHE.clear();
	}

	/**
	 * Run cache cleanup to remove expired entries.
	 */
	public static void cleanupCache() {
		CACHE.cleanup();
	}

}
