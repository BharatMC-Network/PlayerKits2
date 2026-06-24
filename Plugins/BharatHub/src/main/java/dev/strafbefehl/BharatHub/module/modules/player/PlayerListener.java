package dev.strafbefehl.BharatHub.module.modules.player;

import dev.strafbefehl.BharatHub.DeluxeHubPlugin;
import dev.strafbefehl.BharatHub.command.commands.FlyCommand;
import dev.strafbefehl.BharatHub.config.ConfigType;
import dev.strafbefehl.BharatHub.module.Module;
import dev.strafbefehl.BharatHub.module.ModuleType;
import dev.strafbefehl.BharatHub.utility.NamespacedKeys;
import dev.strafbefehl.BharatHub.utility.TextUtil;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.Sound;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.FireworkEffect;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.meta.FireworkMeta;

import java.util.ArrayList;
import java.util.List;

public class PlayerListener extends Module {


	private boolean spawnHeal;
	private boolean extinguish;
	private boolean clearInventory;

	private boolean fireworkEnabled;
	private boolean fireworkFirstJoin;
	private boolean fireworkFlicker;
	private boolean fireworkTrail;
	private int fireworkPower;
	private String fireworkType;
	private List<Color> fireworkColors;

	private boolean burstEnabled;

	public PlayerListener(DeluxeHubPlugin plugin) {
		super(plugin, ModuleType.PLAYER_LISTENER);
	}

	@Override
	public void onEnable() {

		// Load config stuff
		FileConfiguration config = getConfig(ConfigType.SETTINGS);

		spawnHeal = config.getBoolean("join_settings.heal", false);
		extinguish = config.getBoolean("join_settings.extinguish", false);
		clearInventory = config.getBoolean("join_settings.clear_inventory", false);
		burstEnabled = config.getBoolean("join_settings.burst.enabled", true);

		fireworkEnabled = config.getBoolean("join_settings.firework.enabled", true);
		if (fireworkEnabled) {
			fireworkFirstJoin = config.getBoolean("join_settings.firework.first_join_only", true);
			fireworkType = config.getString("join_settings.firework.type", "BALL_LARGE");
			fireworkPower = config.getInt("join_settings.firework.power", 1);
			fireworkFlicker = config.getBoolean("join_settings.firework.flicker", true);
			fireworkTrail = config.getBoolean("join_settings.firework.trail", true);

			fireworkColors = new ArrayList<>();
			config.getStringList("join_settings.firework.colors").forEach(c -> {
				Color color = TextUtil.getColor(c);
				if (color != null) fireworkColors.add(color);
			});
		}
	}

	@Override
	public void onDisable() {

	}

	@EventHandler(priority = EventPriority.LOWEST)
	public void onPlayerJoin(PlayerJoinEvent event) {
		Player player = event.getPlayer();
		if (inDisabledWorld(player.getLocation())) return;


		// Heal the player
		if (spawnHeal) {
			player.setFoodLevel(20);
			player.setHealth(player.getAttribute(org.bukkit.attribute.Attribute.MAX_HEALTH).getValue());
		}

		// Extinguish
		if (extinguish) player.setFireTicks(0);

		// Clear the player inventory
		if (clearInventory) player.getInventory().clear();

		// Join Burst (Native)
		if (burstEnabled) {
			player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 100, 1));
			player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1.0f, 1.0f);
		}

		// Restore flight if they were flying and have permission
		if (player.hasPermission("deluxehub.command.fly")) {
			byte flying = player.getPersistentDataContainer().getOrDefault(NamespacedKeys.PLAYER_FLYING, PersistentDataType.BYTE, (byte) 0);
			if (flying == 1) {
				player.setAllowFlight(true);
				player.setFlying(true);
				FlyCommand.allowPlayerFly.put(player.getUniqueId(), true);
			}
		} else {
			// Security: Remove flight if they lost permission
			player.setAllowFlight(false);
			player.setFlying(false);
			FlyCommand.allowPlayerFly.put(player.getUniqueId(), false);
		}

		Bukkit.getScheduler().scheduleSyncDelayedTask(getPlugin(), () -> {

			// Firework
			if (fireworkEnabled) {
				if (fireworkFirstJoin) {
					if (!player.hasPlayedBefore()) spawnFirework(player);
				} else {
					spawnFirework(player);
				}
			}
		}, 3L);
	}

	@EventHandler(priority = EventPriority.HIGH)
	public void onPlayerQuit(PlayerQuitEvent event) {

		Player player = event.getPlayer();
		if (inDisabledWorld(player.getLocation())) return;

		player.getActivePotionEffects().forEach(effect -> player.removePotionEffect(effect.getType()));
		FlyCommand.handleQuit(player.getUniqueId());

	}

	@EventHandler
	public void onWorldChange(PlayerChangedWorldEvent event) {
		Player player = event.getPlayer();
		if (inDisabledWorld(player.getLocation()))
			player.getActivePotionEffects().forEach(effect -> player.removePotionEffect(effect.getType()));
	}

	@EventHandler(priority = EventPriority.HIGHEST)
	public void onPlayerDeath(org.bukkit.event.entity.PlayerDeathEvent event) {
		if (getConfig(ConfigType.SETTINGS).getBoolean("world_settings.disable_death_message", true)) {
			event.setDeathMessage(null);
		}
	}

	public void spawnFirework(Player player) {
		Firework f = player.getWorld().spawn(player.getLocation(), Firework.class);
		FireworkMeta fm = f.getFireworkMeta();
		fm.addEffect(FireworkEffect.builder()
				.flicker(fireworkFlicker)
				.trail(fireworkTrail)
				.with(FireworkEffect.Type.valueOf(fireworkType))
				.withColor(fireworkColors).build());
		fm.setPower(fireworkPower);
		f.setFireworkMeta(fm);

		//Bukkit.getScheduler().scheduleSyncDelayedTask(getPlugin(), () -> f.remove(), 100L);
	}
}
