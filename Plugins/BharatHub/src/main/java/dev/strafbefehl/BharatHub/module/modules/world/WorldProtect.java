package dev.strafbefehl.BharatHub.module.modules.world;

import dev.strafbefehl.BharatHub.DeluxeHubPlugin;
import dev.strafbefehl.BharatHub.Permissions;
import dev.strafbefehl.BharatHub.config.ConfigType;
import dev.strafbefehl.BharatHub.config.Messages;
import dev.strafbefehl.BharatHub.cooldown.CooldownType;
import dev.strafbefehl.BharatHub.module.Module;
import dev.strafbefehl.BharatHub.module.ModuleType;
import dev.strafbefehl.BharatHub.module.modules.player.PvPMode;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.block.Block;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.*;
import org.bukkit.entity.Arrow;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.entity.minecart.CommandMinecart;
import org.bukkit.entity.minecart.ExplosiveMinecart;
import org.bukkit.entity.minecart.HopperMinecart;
import org.bukkit.entity.minecart.StorageMinecart;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.block.*;
import org.bukkit.event.entity.*;
import org.bukkit.event.hanging.HangingBreakByEntityEvent;
import org.bukkit.event.player.*;
import org.bukkit.event.vehicle.VehicleDestroyEvent;
import org.bukkit.event.weather.WeatherChangeEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.Arrays;
import java.util.List;

public class WorldProtect extends Module {
    FileConfiguration config = getConfig(ConfigType.SETTINGS);
    private final java.util.Set<Material> interactables = new java.util.HashSet<>(Arrays.asList(
            Material.ANVIL,
            Material.ARMOR_STAND,
            Material.BARREL,
            Material.BEACON,
            Material.BREWING_STAND,
            Material.CAULDRON,
            Material.CARTOGRAPHY_TABLE,
            Material.CHISELED_BOOKSHELF,
            Material.COMMAND_BLOCK,
            Material.COMPARATOR,
            Material.COMPOSTER,
            Material.CRAFTING_TABLE,
            Material.CRAFTER,
            Material.DAYLIGHT_DETECTOR,
            Material.DECORATED_POT,
            Material.DISPENSER,
            Material.DROPPER,
            Material.ENCHANTING_TABLE,
            Material.FLETCHING_TABLE,
            Material.FLOWER_POT,
            Material.FURNACE,
            Material.GRINDSTONE,
            Material.HOPPER,
            Material.ITEM_FRAME,
            Material.JUKEBOX,
            Material.LEAD,
            Material.LEVER,
            Material.LOOM,
            Material.NOTE_BLOCK,
            Material.PAINTING,
            Material.REDSTONE_WIRE,
            Material.REPEATER,
            Material.RESPAWN_ANCHOR,
            Material.SMITHING_TABLE,
            Material.SMOKER,
            Material.SPAWNER,
            Material.STONECUTTER,
            Material.STRUCTURE_BLOCK,
            Material.TRIAL_SPAWNER,
            Material.BLAST_FURNACE,
            Material.CHIPPED_ANVIL,
            Material.DAMAGED_ANVIL));

    private boolean hungerLoss;
    private boolean fallDamage;
    private boolean weatherChange;
    private boolean deathMessage;
    private boolean fireSpread;
    private boolean leafDecay;
    private boolean mobSpawning;
    private boolean blockBurn;
    private boolean voidDeath;
    private boolean itemDrop;
    private boolean itemPickup;
    private boolean blockBreak;
    private boolean blockPlace;
    private boolean blockInteract;
    private boolean playerPvP;
    private boolean playerDrowning;
    private boolean fireDamage;

    public WorldProtect(DeluxeHubPlugin plugin) {
        super(plugin, ModuleType.WORLD_PROTECT);
    }

    @Override
    public void onEnable() {
        FileConfiguration config = getConfig(ConfigType.SETTINGS);
        hungerLoss = config.getBoolean("world_settings.disable_hunger_loss");
        fallDamage = config.getBoolean("world_settings.disable_fall_damage");
        playerPvP = config.getBoolean("world_settings.disable_player_pvp");
        voidDeath = config.getBoolean("world_settings.disable_void_death");
        weatherChange = config.getBoolean("world_settings.disable_weather_change");
        deathMessage = config.getBoolean("world_settings.disable_death_message");
        mobSpawning = config.getBoolean("world_settings.disable_mob_spawning");
        itemDrop = config.getBoolean("world_settings.disable_item_drop");
        itemPickup = config.getBoolean("world_settings.disable_item_pickup");
        blockBreak = config.getBoolean("world_settings.disable_block_break");
        blockPlace = config.getBoolean("world_settings.disable_block_place");
        blockInteract = config.getBoolean("world_settings.disable_block_interact");
        blockBurn = config.getBoolean("world_settings.disable_block_burn");
        fireSpread = config.getBoolean("world_settings.disable_block_fire_spread");
        leafDecay = config.getBoolean("world_settings.disable_block_leaf_decay");
        playerDrowning = config.getBoolean("world_settings.disable_drowning");
        fireDamage = config.getBoolean("world_settings.disable_fire_damage");
    }

    @Override
    public void onDisable() {
    }

    /**
     * Centralized check to see if a player can bypass protection.
     * 
     * @param player The player to check
     * @param type   The permission to check
     * @return true if the player can bypass
     */
    private boolean canBypass(Player player, Permissions type) {
        if (inDisabledWorld(player.getWorld()))
            return true;
            
        // If it's a block modification permission, ONLY allow if BuildMode is on
        BuildMode buildMode = (BuildMode) getPlugin().getModuleManager().getModule(ModuleType.BUILD_MODE);
        if (type == Permissions.EVENT_BLOCK_BREAK || type == Permissions.EVENT_BLOCK_PLACE || type == Permissions.EVENT_BLOCK_INTERACT) {
            return buildMode != null && buildMode.isPresent(player.getUniqueId());
        }
        
        return player.hasPermission(type.getPermission());
    }

    // Prevent sign editing
    @EventHandler(priority = EventPriority.HIGH)
    public void onSignChange(SignChangeEvent event) {
        Player player = event.getPlayer();
        if (canBypass(player, Permissions.EVENT_BLOCK_INTERACT))
            return;

        event.setCancelled(true);
    }

    @EventHandler
    public void onArmorStandInteract(PlayerArmorStandManipulateEvent event) {
        // Cancel if it's a hologram
        if (event.getRightClicked().getPersistentDataContainer().has(dev.strafbefehl.BharatHub.utility.NamespacedKeys.HOLOGRAM_TAG,
                org.bukkit.persistence.PersistentDataType.BYTE)) {
            event.setCancelled(true);
            return;
        }

        // Cancel if generic block interaction protection is on
        if (blockInteract && !canBypass(event.getPlayer(), Permissions.EVENT_BLOCK_INTERACT)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onBlockBreak(BlockBreakEvent event) {
        if (!blockBreak || event.isCancelled())
            return;

        Player player = event.getPlayer();
        if (canBypass(player, Permissions.EVENT_BLOCK_BREAK))
            return;

        event.setCancelled(true);
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onBlockPlace(BlockPlaceEvent event) {
        if (!blockPlace || event.isCancelled())
            return;

        Player player = event.getPlayer();
        if (canBypass(player, Permissions.EVENT_BLOCK_PLACE))
            return;

        ItemStack item = event.getItemInHand();
        if (item.getType() == Material.AIR)
            return;

        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            String hotbarItem = meta.getPersistentDataContainer().get(new NamespacedKey(getPlugin(), "hotbarItem"),
                    PersistentDataType.STRING);
            if (hotbarItem != null) {
                event.setCancelled(true);
                return;
            }
        }

        event.setCancelled(true);
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onBlockInteract(PlayerInteractEvent event) {
        if (!blockInteract)
            return;

        Player player = event.getPlayer();
        if (canBypass(player, Permissions.EVENT_BLOCK_INTERACT))
            return;

        Block block = event.getClickedBlock();
        if (block == null)
            return;

        if (event.getAction() == Action.RIGHT_CLICK_BLOCK) {
            Material type = block.getType();

            // Check generic interactables first
            if (interactables.contains(type) || type.name().contains("_DOOR") || type.name().contains("_TRAPDOOR")
                    || type.name().contains("_BUTTON")
                    || type.name().contains("_SIGN") || type.name().contains("_GATE") || type.name().contains("CHEST")
                    || type.name().contains("_FENCE_GATE") || type.name().contains("POTTED_")
                    || type.name().contains("_BED") || type.name().contains("_BOAT")
                    || type == Material.CHISELED_BOOKSHELF || type == Material.DECORATED_POT) {

                event.setCancelled(true);
            }
        } else if (event.getAction() == Action.PHYSICAL && block.getType() == Material.FARMLAND) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onBlockBurn(BlockBurnEvent event) {
        if (!blockBurn)
            return;
        if (inDisabledWorld(event.getBlock().getWorld()))
            return;
        event.setCancelled(true);
    }

    @EventHandler
    public void onFireSpread(BlockIgniteEvent event) {
        if (!fireSpread)
            return;
        if (inDisabledWorld(event.getBlock().getWorld()))
            return;
            
        // Block all natural/hostile ignitions if fire spread is disabled
        switch (event.getCause()) {
            case SPREAD:
            case LAVA:
            case LIGHTNING:
            case EXPLOSION:
            case FIREBALL:
                event.setCancelled(true);
                break;
            case FLINT_AND_STEEL:
                if (event.getPlayer() != null && !canBypass(event.getPlayer(), Permissions.EVENT_BLOCK_PLACE)) {
                    event.setCancelled(true);
                }
                break;
        }
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onFoodChange(FoodLevelChangeEvent event) {
        if (!hungerLoss)
            return;

        if (!(event.getEntity() instanceof Player))
            return;
        Player player = (Player) event.getEntity();

        if (inDisabledWorld(player.getLocation()))
            return;
        event.setCancelled(true);
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerDropEvent(PlayerDropItemEvent event) {
        if (!itemDrop)
            return;

        Player player = event.getPlayer();
        if (canBypass(player, Permissions.EVENT_ITEM_DROP))
            return;

        event.setCancelled(true);
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onItemSpawn(ItemSpawnEvent event) {
        if (!itemDrop || inDisabledWorld(event.getLocation()))
            return;
        
        // Remove the item instantly so it's never visible
        event.getEntity().remove();
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerPickupEvent(EntityPickupItemEvent event) {
        if (!itemPickup) // Fixed bug: was using itemDrop
            return;
        if (event.getEntity() instanceof Player) {
            Player player = (Player) event.getEntity();
            if (canBypass(player, Permissions.EVENT_ITEM_PICKUP))
                return;

            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onLeafDecay(LeavesDecayEvent event) {
        if (!leafDecay)
            return;
        if (inDisabledWorld(event.getBlock().getWorld()))
            return;
        event.setCancelled(true);
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onCreatureSpawn(CreatureSpawnEvent event) {
        if (!mobSpawning)
            return;
        if (inDisabledWorld(event.getEntity().getLocation()))
            return;
        if (event.getSpawnReason() == CreatureSpawnEvent.SpawnReason.CUSTOM)
            return;
        event.setCancelled(true);
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onWeatherChange(WeatherChangeEvent event) {
        if (!weatherChange || inDisabledWorld(event.getWorld()))
            return;
            
        // If we want to disable weather change, we ALWAYS force it to stay clear
        // Cancel the event if it's changing to RAIN/STORM
        if (event.toWeatherState()) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerDeath(PlayerDeathEvent event) {
        if (!deathMessage || inDisabledWorld(event.getEntity().getLocation()))
            return;
        BuildMode buildMode = (BuildMode) getPlugin().getModuleManager().getModule(ModuleType.BUILD_MODE);
        if (buildMode != null && buildMode.isPresent(event.getEntity().getUniqueId()))
            event.setKeepInventory(true);
        event.getDrops().clear();
        event.setKeepLevel(true);
        event.setDeathMessage(null);
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onProjectileHit(ProjectileHitEvent event) {
        if (!(event.getEntity() instanceof Arrow))
            return;
        Arrow arrow = (Arrow) event.getEntity();
        if (event.getHitEntity() instanceof Player)
            return;
        if (arrow.isDead())
            return;
        Bukkit.getScheduler().runTaskLater(getPlugin(), arrow::remove, 1L);
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onEntityDamage(EntityDamageEvent event) {
        if (!(event.getEntity() instanceof Player))
            return;
        Player player = (Player) event.getEntity();
        if (inDisabledWorld(player.getLocation()))
            return;
        BuildMode buildMode = (BuildMode) getPlugin().getModuleManager().getModule(ModuleType.BUILD_MODE);
        if (buildMode != null && buildMode.isPresent(player.getUniqueId()))
            return;

        // Void protection is handled first
        if (event.getCause() == EntityDamageEvent.DamageCause.VOID) {
            if (voidDeath) {
                player.setFallDistance(0.0F);
                player.setVelocity(new org.bukkit.util.Vector(0, 0, 0));
                Location location = ((LobbySpawn) getPlugin().getModuleManager().getModule(ModuleType.LOBBY))
                        .getLocation();
                if (location != null) {
                    player.teleport(location);
                    player.playSound(location, org.bukkit.Sound.ENTITY_BAT_TAKEOFF, 1.0f, 0.8f);
                    player.spigot().sendMessage(net.md_5.bungee.api.ChatMessageType.ACTION_BAR, 
                        new net.md_5.bungee.api.chat.ComponentBuilder("§b§lWhoosh! §fBack to spawn.").create());
                }
                event.setCancelled(true);
            }
            return;
        }

        // PvP Mode check
        PvPMode pvpMode = (PvPMode) getPlugin().getModuleManager().getModule(ModuleType.PVP_MODE);
        if (config.getBoolean("pvp_mode.enabled") && pvpMode != null && pvpMode.isPlayerInPvPMode(player.getUniqueId())) {
            // Allow damage only from specific sources for PvP players
            switch (event.getCause()) {
                case ENTITY_ATTACK:
                case ENTITY_SWEEP_ATTACK:
                case PROJECTILE:
                case FIRE:
                case FIRE_TICK:
                case ENTITY_EXPLOSION:
                case BLOCK_EXPLOSION:
                case SONIC_BOOM:
                case MAGIC: // Potions
                case WITHER: // Wither effects in pvp
                    return; // Allow damage to proceed
            }
        }

        // Cancel ALL other damage (Contact/Berries, Fall, Drowning, etc.)
        event.setCancelled(true);
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onEntityDamage(EntityDamageByEntityEvent event) {
        if (!(event.getEntity() instanceof Player))
            return;

        Player victim = (Player) event.getEntity();
        if (inDisabledWorld(victim.getLocation()))
            return;

        Player attacker = null;
        if (event.getDamager() instanceof Player) {
            attacker = (Player) event.getDamager();
        } else if (event.getDamager() instanceof Projectile) {
            Projectile projectile = (Projectile) event.getDamager();
            if (projectile.getShooter() instanceof Player) {
                attacker = (Player) projectile.getShooter();
            }
        }

        if (attacker != null) {
            // Check if PvP is enabled
            if (config.getBoolean("pvp_mode.enabled")) {
                PvPMode pvpMode = (PvPMode) getPlugin().getModuleManager().getModule(ModuleType.PVP_MODE);
                if (pvpMode != null) {
                    // Both MUST be in PvP mode
                    if (pvpMode.isPlayerInPvPMode(attacker.getUniqueId()) && pvpMode.isPlayerInPvPMode(victim.getUniqueId())) {
                        // DISABLE FLIGHT ON COMBAT
                        if (attacker.getAllowFlight()) {
                            attacker.setAllowFlight(false);
                            attacker.setFlying(false);
                        }
                        if (victim.getAllowFlight()) {
                            victim.setAllowFlight(false);
                            victim.setFlying(false);
                        }

                        // Prevent damage with the switcher item
                        ItemStack item = attacker.getInventory().getItemInMainHand();
                        if (item != null && item.hasItemMeta() && item.getItemMeta().getPersistentDataContainer()
                                .has(dev.strafbefehl.BharatHub.utility.NamespacedKeys.Keys.PVP_MODE_SWITCHER.get(), org.bukkit.persistence.PersistentDataType.BOOLEAN)) {
                            event.setCancelled(true);
                        }
                        return; // Allow PvP damage
                    }
                }
            }
            // If we reach here, either PvP is disabled or one player isn't in PvP mode
            event.setCancelled(true);
        } else if (!mobSpawning) {
            // Protect from other entities if mob spawning is disabled
            event.setCancelled(true);
        }
    }

    // Prevent destroying of item frame/paintings
    @EventHandler(priority = EventPriority.HIGH)
    public void onEntityDestroy(HangingBreakByEntityEvent event) {
        if (!blockBreak || inDisabledWorld(event.getEntity().getLocation()))
            return;
        Entity entity = event.getEntity();
        Entity player = event.getRemover();

        if (entity instanceof Painting || entity instanceof ItemFrame && player instanceof Player) {
            if (player != null) {
                if (player.hasPermission(Permissions.EVENT_BLOCK_BREAK.getPermission()))
                    return;
                
                BuildMode buildMode = (BuildMode) getPlugin().getModuleManager().getModule(ModuleType.BUILD_MODE);
                if (buildMode != null && buildMode.isPresent(player.getUniqueId()))
                    return;
                event.setCancelled(true);
            }
        }
    }

    // Prevent items being rotated in item frame
    @EventHandler(priority = EventPriority.HIGH)
    public void onEntityInteract(PlayerInteractEntityEvent event) {
        if (!blockInteract)
            return;
        Entity entity = event.getRightClicked();
        Player player = event.getPlayer();
        if (canBypass(player, Permissions.EVENT_BLOCK_INTERACT))
            return;

        if (entity instanceof ItemFrame) {
            event.setCancelled(true);
        }
    }

    // Prevent items being taken from item frames
    @EventHandler(priority = EventPriority.HIGH)
    public void onItemFrameDamage(EntityDamageByEntityEvent event) {
        if (!blockInteract)
            return;
        Entity entity = event.getEntity();
        Entity damager = event.getDamager();

        if (entity instanceof ItemFrame && damager instanceof Player) {
            Player player = (Player) damager;
            if (canBypass(player, Permissions.EVENT_BLOCK_INTERACT))
                return;

            event.setCancelled(true);
        }
    }

    // Prevent books being taken from lecterns
    @EventHandler(priority = EventPriority.HIGH)
    public void onEntityInteract(PlayerTakeLecternBookEvent event) {
        if (!blockInteract)
            return;
        Player player = event.getPlayer();
        if (canBypass(player, Permissions.EVENT_BLOCK_INTERACT))
            return;

        event.setCancelled(true);
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onBoatInteract(PlayerInteractEvent event) {
        if (!blockInteract)
            return;

        Player player = event.getPlayer();
        if (canBypass(player, Permissions.EVENT_BLOCK_INTERACT))
            return;

        // Check for all boat types
        if (event.getItem() != null &&
                (event.getItem().getType().name().contains("_BOAT"))) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onPlayerBoatInteraction(PlayerInteractEntityEvent event) {
        if (!blockInteract)
            return;

        Entity entity = event.getRightClicked();
        Player player = event.getPlayer();
        if (canBypass(player, Permissions.EVENT_BLOCK_INTERACT))
            return;

        if (entity instanceof Boat) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onVehicleBreak(VehicleDestroyEvent event) {
        if (!blockBreak)
            return;

        if (!(event.getAttacker() instanceof Player))
            return;
        Player player = (Player) event.getAttacker();
        if (canBypass(player, Permissions.EVENT_BLOCK_BREAK))
            return;

        if (event.getVehicle() instanceof Boat || event.getVehicle() instanceof Minecart) {
            event.setCancelled(true);
        }
    }

    // Redundant listener removed (functionality merged into onBlockInteract)

    @EventHandler
    public void onMinecartInteraction(PlayerInteractEntityEvent event) {
        if (!blockInteract)
            return;

        Entity entity = event.getRightClicked();
        Player player = event.getPlayer();
        if (canBypass(player, Permissions.EVENT_BLOCK_INTERACT))
            return;

        if (entity instanceof Minecart ||
                entity instanceof StorageMinecart ||
                entity instanceof HopperMinecart ||
                entity instanceof CommandMinecart ||
                entity instanceof ExplosiveMinecart) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onMinecartPlacement(PlayerInteractEvent event) {
        if (!blockInteract)
            return;

        Player player = event.getPlayer();
        if (canBypass(player, Permissions.EVENT_BLOCK_INTERACT))
            return;

        // Check for all minecart types
        if (event.getItem() != null &&
                (event.getItem().getType() == Material.MINECART ||
                        event.getItem().getType() == Material.CHEST_MINECART ||
                        event.getItem().getType() == Material.FURNACE_MINECART ||
                        event.getItem().getType() == Material.HOPPER_MINECART ||
                        event.getItem().getType() == Material.TNT_MINECART ||
                        event.getItem().getType() == Material.COMMAND_BLOCK_MINECART)) {
            event.setCancelled(true);
        }
    }
}
