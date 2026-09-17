package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.SchedulerUtil;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

import java.util.UUID;

/**
 * Integration manager for the Lands claim plugin.
 *
 * <p>Safely handles the "lands" module. If the module is disabled in config.yml
 * (modules.lands: false) or the Lands plugin is absent from the server, all checks
 * fail-safe to standard vanilla/wilderness behavior without ClassNotFoundExceptions.
 */
public class LandsIntegrationManager {

    private static final LandsIntegrationManager INSTANCE = new LandsIntegrationManager();

    private boolean moduleEnabled = false;
    private boolean landsPluginPresent = false;
    private LandsIntegrationHandler handler = null;

    private LandsIntegrationManager() {}

    public static LandsIntegrationManager getInstance() {
        return INSTANCE;
    }

    /**
     * Initializes the Lands integration during plugin onLoad.
     * Custom role flags must be registered during onLoad with Lands.
     */
    public void initOnLoad(Plugin plugin) {
        try {
            Class.forName("me.angeschossen.lands.api.LandsIntegration");
            ensureHandler(plugin);
            if (handler != null) {
                handler.initOnLoad();
            }
        } catch (ClassNotFoundException | NoClassDefFoundError ignored) {
            // Lands plugin is not in server classpath
        } catch (Throwable t) {
            plugin.getLogger().warning("[LandsManager] Error during onLoad: " + t.getMessage());
        }
    }

    /**
     * Initializes the Lands integration during plugin onEnable.
     */
    public void initOnEnable(BharatCore plugin) {
        this.moduleEnabled = plugin.isModuleEnabled("lands");
        if (!moduleEnabled) {
            plugin.getLogger().info("[LandsManager] Module 'lands' is disabled in config.yml (modules.lands: false). Lands hooks inactive.");
            return;
        }

        this.landsPluginPresent = plugin.getServer().getPluginManager().isPluginEnabled("Lands");
        if (!landsPluginPresent) {
            plugin.getLogger().info("[LandsManager] Module 'lands' is enabled, but Lands plugin is not installed/enabled. Lands hooks inactive.");
            return;
        }

        try {
            ensureHandler(plugin);
            if (handler != null) {
                handler.initOnEnable();
                // Register Lands territory change listeners for TempFly / Combat updates
                plugin.getServer().getPluginManager().registerEvents(new LandsEventListener(plugin), plugin);
                plugin.getLogger().info("[LandsManager] Successfully activated Lands integration module (v7 API).");
            }
        } catch (Throwable t) {
            landsPluginPresent = false;
            plugin.getLogger().warning("[LandsManager] Failed to hook into Lands API: " + t.getMessage());
            t.printStackTrace();
        }
    }

    private void ensureHandler(Plugin plugin) {
        if (handler == null) {
            handler = new LandsIntegrationHandler(plugin);
        }
    }

    /**
     * Returns whether the Lands integration module is currently active and hooked into Lands.
     */
    public boolean isLandsActive() {
        return moduleEnabled && landsPluginPresent && handler != null;
    }

    /**
     * Checks whether flight is permitted at player's location under Lands claims & permissions.
     * Integrates with TempFly permissions:
     * - Wilderness: bharatcore.fly.wilderness
     * - Own Claim: bharatcore.fly.own
     * - Others' Land: bharatcore.fly.others.land
     */
    public boolean canFly(Player player) {
        if (!isLandsActive() || player == null) {
            return true; // Lands module not controlling flight, allow normal flight checks
        }
        return handler.canFly(player);
    }

    /**
     * Checks if the given location is in claimed land territory (non-wilderness).
     */
    public boolean isClaimed(Location location) {
        if (!isLandsActive() || location == null) return false;
        return handler.isClaimed(location);
    }

    /**
     * Checks if PvP is allowed at the given location under Lands settings.
     */
    public boolean isPvpAllowed(Location location) {
        if (!isLandsActive() || location == null) return true;
        return handler.isPvpAllowed(location);
    }

    /**
     * Checks if attacker can damage target at location under Lands combat rules.
     */
    public boolean canPvP(Player attacker, Player target, Location location) {
        if (!isLandsActive() || location == null) return true;
        return handler.canPvP(attacker, target, location);
    }

    /**
     * Checks if player has permission to break block at location.
     */
    public boolean canBreak(Player player, Location location, Material material, boolean notify) {
        if (!isLandsActive() || player == null || location == null) return true;
        return handler.canBreak(player, location, material, notify);
    }

    /**
     * Checks if player has permission to place block at location.
     */
    public boolean canPlace(Player player, Location location, Material material, boolean notify) {
        if (!isLandsActive() || player == null || location == null) return true;
        return handler.canPlace(player, location, material, notify);
    }

    /**
     * Checks if player has permission to interact at location.
     */
    public boolean canInteract(Player player, Location location, Material material, boolean notify) {
        if (!isLandsActive() || player == null || location == null) return true;
        return handler.canInteract(player, location, material, notify);
    }

    /**
     * Checks custom role flag STORE_PERKS at location.
     */
    public boolean canUseStorePerk(Player player, Location location, boolean notify) {
        if (!isLandsActive() || player == null || location == null) return true;
        return handler.canUseStorePerk(player, location, notify);
    }

    /**
     * Checks custom role flag STORE_SPAWNERS at location.
     */
    public boolean canDeployStoreSpawner(Player player, Location location, boolean notify) {
        if (!isLandsActive() || player == null || location == null) return true;
        return handler.canDeployStoreSpawner(player, location, notify);
    }

    /**
     * Checks natural flags (monster or animal spawn).
     */
    public boolean canSpawnNatural(Location location, boolean monster) {
        if (!isLandsActive() || location == null) return true;
        return handler.canSpawnNatural(location, monster);
    }

    /**
     * Returns name of land at location, or null if wilderness.
     */
    public String getLandName(Location location) {
        if (!isLandsActive() || location == null) return null;
        return handler.getLandName(location);
    }

    /**
     * Returns owner UUID of land at location, or null if wilderness.
     */
    public UUID getLandOwner(Location location) {
        if (!isLandsActive() || location == null) return null;
        return handler.getLandOwner(location);
    }

    /**
     * Checks if player is the owner of land at location.
     */
    public boolean isLandOwner(Player player, Location location) {
        if (!isLandsActive() || player == null || location == null) return false;
        UUID owner = getLandOwner(location);
        return owner != null && owner.equals(player.getUniqueId());
    }

    // ─────────────────────────────────────────────────────────────────────────────
    // Isolated Event Listener
    // ─────────────────────────────────────────────────────────────────────────────

    /**
     * Separate event listener class so Lands event types are only loaded when active.
     */
    public static class LandsEventListener implements Listener {
        private final BharatCore plugin;

        public LandsEventListener(BharatCore plugin) {
            this.plugin = plugin;
        }

        @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
        public void onAreaEnter(me.angeschossen.lands.api.events.player.area.PlayerAreaEnterEvent event) {
            Player p = event.getLandPlayer().getPlayer();
            if (p != null && plugin.getFlyManager() != null) {
                plugin.getFlyManager().checkFly(p);
            }
        }

        @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
        public void onAreaLeave(me.angeschossen.lands.api.events.player.area.PlayerAreaLeaveEvent event) {
            Player p = event.getLandPlayer().getPlayer();
            if (p == null || plugin.getFlyManager() == null) return;
            SchedulerUtil.runGlobalDelayed(() -> {
                if (p.isOnline() && plugin.getFlyManager() != null) {
                    plugin.getFlyManager().checkFly(p);
                }
            }, 1L);
        }
    }

    // ─────────────────────────────────────────────────────────────────────────────
    // Isolated Lands API Handler
    // ─────────────────────────────────────────────────────────────────────────────

    private static class LandsIntegrationHandler {
        private final Plugin plugin;
        private me.angeschossen.lands.api.LandsIntegration api;

        private me.angeschossen.lands.api.flags.type.RoleFlag storePerksFlag;
        private me.angeschossen.lands.api.flags.type.RoleFlag storeSpawnersFlag;

        public LandsIntegrationHandler(Plugin plugin) {
            this.plugin = plugin;
        }

        public void initOnLoad() {
            if (api == null) {
                api = me.angeschossen.lands.api.LandsIntegration.of(plugin);
            }
            api.onLoad(this::registerCustomFlags);
        }

        public void initOnEnable() {
            if (api == null) {
                api = me.angeschossen.lands.api.LandsIntegration.of(plugin);
            }
            if (storePerksFlag == null) {
                registerCustomFlags();
            }
        }

        private void registerCustomFlags() {
            try {
                if (api == null) return;
                me.angeschossen.lands.api.flags.FlagRegistry registry = api.getFlagRegistry();
                if (registry == null) return;

                if (storePerksFlag == null) {
                    storePerksFlag = me.angeschossen.lands.api.flags.type.RoleFlag.of(
                            api,
                            me.angeschossen.lands.api.flags.enums.FlagTarget.PLAYER,
                            me.angeschossen.lands.api.flags.enums.RoleFlagCategory.ACTION,
                            "store_perks"
                    );
                    storePerksFlag.setDisplayName("Store Perks & Tools");
                    storePerksFlag.setDescription(java.util.List.of("Allow or deny players using store-bought items,", "tools, or rank perks in this territory."));
                    storePerksFlag.setIcon(new org.bukkit.inventory.ItemStack(Material.NETHER_STAR));
                    storePerksFlag.setDefaultState(false);
                    storePerksFlag.setDisplay(true);
                    try {
                        registry.register(storePerksFlag);
                    } catch (me.angeschossen.lands.api.exceptions.FlagConflictException ignored) {}
                }

                if (storeSpawnersFlag == null) {
                    storeSpawnersFlag = me.angeschossen.lands.api.flags.type.RoleFlag.of(
                            api,
                            me.angeschossen.lands.api.flags.enums.FlagTarget.PLAYER,
                            me.angeschossen.lands.api.flags.enums.RoleFlagCategory.ACTION,
                            "store_spawners"
                    );
                    storeSpawnersFlag.setDisplayName("Store Spawners");
                    storeSpawnersFlag.setDescription(java.util.List.of("Allow or deny deploying store-bought spawners", "and custom generators in this territory."));
                    storeSpawnersFlag.setIcon(new org.bukkit.inventory.ItemStack(Material.SPAWNER));
                    storeSpawnersFlag.setDefaultState(false);
                    storeSpawnersFlag.setDisplay(true);
                    try {
                        registry.register(storeSpawnersFlag);
                    } catch (me.angeschossen.lands.api.exceptions.FlagConflictException ignored) {}
                }
            } catch (Throwable t) {
                plugin.getLogger().warning("[LandsManager] Error registering custom flags: " + t.getMessage());
            }
        }

        public boolean canFly(Player p) {
            me.angeschossen.lands.api.land.Area area = api.getArea(p.getLocation());
            if (area == null) {
                return p.hasPermission("bharatcore.fly.wilderness");
            }
            boolean own = area.getOwnerUID() != null && area.getOwnerUID().equals(p.getUniqueId());
            return own
                    ? p.hasPermission("bharatcore.fly.own")
                    : p.hasPermission("bharatcore.fly.others.land");
        }

        public boolean isClaimed(Location location) {
            me.angeschossen.lands.api.land.Area area = api.getArea(location);
            return area != null;
        }

        public boolean isPvpAllowed(Location location) {
            World world = location.getWorld();
            if (world == null) return true;
            me.angeschossen.lands.api.land.LandWorld landWorld = api.getWorld(world);
            if (landWorld == null) return true;

            // In Lands, peaceful flag indicates safezone/no PvP
            return !landWorld.hasNaturalFlag(location, me.angeschossen.lands.api.flags.type.Flags.PEACEFUL);
        }

        public boolean canPvP(Player attacker, Player target, Location location) {
            if (attacker == null || target == null || location == null) return true;
            return api.canPvP(attacker, target, location, false, true);
        }

        public boolean canBreak(Player player, Location location, Material material, boolean notify) {
            World world = location.getWorld();
            if (world == null) return true;
            me.angeschossen.lands.api.land.LandWorld landWorld = api.getWorld(world);
            if (landWorld == null) return true;

            me.angeschossen.lands.api.player.LandPlayer landPlayer = api.getLandPlayer(player.getUniqueId());
            if (landPlayer == null) return true;

            return landWorld.hasRoleFlag(landPlayer, location, me.angeschossen.lands.api.flags.type.Flags.BLOCK_BREAK, material, notify);
        }

        public boolean canPlace(Player player, Location location, Material material, boolean notify) {
            World world = location.getWorld();
            if (world == null) return true;
            me.angeschossen.lands.api.land.LandWorld landWorld = api.getWorld(world);
            if (landWorld == null) return true;

            me.angeschossen.lands.api.player.LandPlayer landPlayer = api.getLandPlayer(player.getUniqueId());
            if (landPlayer == null) return true;

            return landWorld.hasRoleFlag(landPlayer, location, me.angeschossen.lands.api.flags.type.Flags.BLOCK_PLACE, material, notify);
        }

        public boolean canInteract(Player player, Location location, Material material, boolean notify) {
            World world = location.getWorld();
            if (world == null) return true;
            me.angeschossen.lands.api.land.LandWorld landWorld = api.getWorld(world);
            if (landWorld == null) return true;

            me.angeschossen.lands.api.player.LandPlayer landPlayer = api.getLandPlayer(player.getUniqueId());
            if (landPlayer == null) return true;

            return landWorld.hasRoleFlag(landPlayer, location, me.angeschossen.lands.api.flags.type.Flags.INTERACT_GENERAL, material, notify);
        }

        public boolean canUseStorePerk(Player player, Location location, boolean notify) {
            if (storePerksFlag == null) return true;
            World world = location.getWorld();
            if (world == null) return true;
            me.angeschossen.lands.api.land.LandWorld landWorld = api.getWorld(world);
            if (landWorld == null) return true;

            if (!isClaimed(location)) {
                return true;
            }

            me.angeschossen.lands.api.player.LandPlayer landPlayer = api.getLandPlayer(player.getUniqueId());
            if (landPlayer == null) return true;

            return landWorld.hasRoleFlag(landPlayer, location, storePerksFlag, null, notify);
        }

        public boolean canDeployStoreSpawner(Player player, Location location, boolean notify) {
            if (storeSpawnersFlag == null) return true;
            World world = location.getWorld();
            if (world == null) return true;
            me.angeschossen.lands.api.land.LandWorld landWorld = api.getWorld(world);
            if (landWorld == null) return true;

            if (!isClaimed(location)) {
                return true;
            }

            me.angeschossen.lands.api.player.LandPlayer landPlayer = api.getLandPlayer(player.getUniqueId());
            if (landPlayer == null) return true;

            return landWorld.hasRoleFlag(landPlayer, location, storeSpawnersFlag, null, notify);
        }

        public boolean canSpawnNatural(Location location, boolean monster) {
            World world = location.getWorld();
            if (world == null) return true;
            me.angeschossen.lands.api.land.LandWorld landWorld = api.getWorld(world);
            if (landWorld == null) return true;

            return landWorld.hasNaturalFlag(
                    location,
                    monster ? me.angeschossen.lands.api.flags.type.Flags.MONSTER_SPAWN : me.angeschossen.lands.api.flags.type.Flags.ANIMAL_SPAWN
            );
        }

        public String getLandName(Location location) {
            me.angeschossen.lands.api.land.Area area = api.getArea(location);
            if (area == null || area.getLand() == null) return null;
            return area.getLand().getName();
        }

        public UUID getLandOwner(Location location) {
            me.angeschossen.lands.api.land.Area area = api.getArea(location);
            if (area == null) return null;
            return area.getOwnerUID();
        }
    }
}
