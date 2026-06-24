package net.bharatmc.bmctools.listeners;

import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.bharatmc.bmctools.BMCToolsPlugin;
import net.bharatmc.bmctools.items.CustomItemService;
import net.bharatmc.bmctools.items.ToolType;
import net.bharatmc.bmctools.util.Chat;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.entity.EnderPearl;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.event.inventory.CraftItemEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.projectiles.ProjectileSource;

/**
 * Folia-safe handler for the BMC Tools Ender Pearl / Pedal utility item.
 *
 * Vanilla pearl usage is always cancelled for this custom item. The handler launches the projectile
 * manually and uses PDC durability/cooldown state, so Survival mode never decrements the stack.
 * Short-lived use locks block fast-click/drop/swap/menu race conditions during the throw window.
 */
public final class PearlPedalHandler implements Listener {
    private static final long DOUBLE_FIRE_WINDOW_MS = 175L;
    private static final long USE_LOCK_MS = 750L;
    private static final long FLIGHT_TTL_MS = 15_000L;

    private final BMCToolsPlugin plugin;
    private final CustomItemService itemService;
    private final NamespacedKey pearlKey;
    private final NamespacedKey toolTypeKey;
    private final NamespacedKey launchIdKey;
    private final NamespacedKey durabilityKey;
    private final NamespacedKey maxDurabilityKey;
    private final NamespacedKey infiniteKey;

    private final Map<UUID, Long> cooldownUntil = new ConcurrentHashMap<UUID, Long>();
    private final Map<UUID, Long> lockedUntil = new ConcurrentHashMap<UUID, Long>();
    private final Map<UUID, Long> lastInteract = new ConcurrentHashMap<UUID, Long>();
    private final Map<UUID, PendingThrow> pendingThrows = new ConcurrentHashMap<UUID, PendingThrow>();
    private final Map<UUID, FlightState> latestFlightByPlayer = new ConcurrentHashMap<UUID, FlightState>();
    private final Map<UUID, FlightState> flightByProjectile = new ConcurrentHashMap<UUID, FlightState>();

    public PearlPedalHandler(BMCToolsPlugin plugin, CustomItemService itemService) {
        this.plugin = plugin;
        this.itemService = itemService;
        this.pearlKey = new NamespacedKey(plugin, "pearl_pedal");
        this.toolTypeKey = new NamespacedKey(plugin, "tool_type");
        this.launchIdKey = new NamespacedKey(plugin, "pearl_launch_id");
        this.durabilityKey = new NamespacedKey(plugin, "pearl_durability");
        this.maxDurabilityKey = new NamespacedKey(plugin, "pearl_max_durability");
        this.infiniteKey = new NamespacedKey(plugin, "pearl_infinite");
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = false)
    public void onInteract(PlayerInteractEvent event) {
        if (event.getHand() != EquipmentSlot.HAND && event.getHand() != EquipmentSlot.OFF_HAND) {
            return;
        }
        Action action = event.getAction();
        if (action != Action.RIGHT_CLICK_AIR && action != Action.RIGHT_CLICK_BLOCK) {
            return;
        }

        Player player = event.getPlayer();
        ItemStack item = event.getItem();
        if (!isPearlPedal(item)) {
            return;
        }

        // The custom pearl is never allowed to reach vanilla handling, because vanilla would
        // decrement Survival stacks before other plugins have finished their cancellation chain.
        event.setCancelled(true);

        if (itemService.consumeIfExpired(player, item)) {
            syncInventory(player, 1L);
            return;
        }

        long now = System.currentTimeMillis();
        if (isDoubleFire(player.getUniqueId(), now)) {
            syncInventory(player, 1L);
            return;
        }

        if (isCooldownActive(player, now)) {
            sendCooldown(player, now);
            syncInventory(player, 1L);
            return;
        }

        if (isLocked(player.getUniqueId(), now)) {
            syncInventory(player, 1L);
            return;
        }

        UseResult use = reserveUse(player, item, event.getHand(), now);
        if (!use.allowed) {
            syncInventory(player, 1L);
            return;
        }

        UUID launchId = UUID.randomUUID();
        PendingThrow pending = new PendingThrow(player.getUniqueId(), launchId, event.getHand(), use.durabilitySpent, now + USE_LOCK_MS);
        pendingThrows.put(player.getUniqueId(), pending);
        lock(player.getUniqueId(), now);

        player.launchProjectile(EnderPearl.class);
        syncInventory(player, 1L);
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = false)
    public void onProjectileLaunch(ProjectileLaunchEvent event) {
        if (!(event.getEntity() instanceof EnderPearl)) {
            return;
        }
        ProjectileSource shooter = event.getEntity().getShooter();
        if (!(shooter instanceof Player)) {
            return;
        }

        Player player = (Player) shooter;
        PendingThrow pending = pendingThrows.remove(player.getUniqueId());
        if (pending == null) {
            return;
        }
        tagProjectile((EnderPearl) event.getEntity(), pending.launchId);

        if (event.isCancelled()) {
            refundUse(player, pending);
            syncInventory(player, 1L);
            return;
        }

        long now = System.currentTimeMillis();
        FlightState state = new FlightState(player.getUniqueId(), event.getEntity().getUniqueId(), pending.hand, pending.durabilitySpent, now + FLIGHT_TTL_MS);
        flightByProjectile.put(event.getEntity().getUniqueId(), state);
        latestFlightByPlayer.put(player.getUniqueId(), state);
        applyCooldown(player, now);
        player.playSound(player.getLocation(), Sound.ENTITY_ENDER_PEARL_THROW, 0.7F, 1.0F);
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = false)
    public void onPearlTeleport(PlayerTeleportEvent event) {
        if (event.getCause() != PlayerTeleportEvent.TeleportCause.ENDER_PEARL) {
            return;
        }

        Player player = event.getPlayer();
        FlightState state = latestFlightByPlayer.remove(player.getUniqueId());
        if (state == null || state.expiresAt < System.currentTimeMillis()) {
            return;
        }
        flightByProjectile.remove(state.projectileId);

        if (event.isCancelled()) {
            refundUse(player, state);
            clearCooldown(player.getUniqueId());
            syncInventory(player, 1L);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onDrop(PlayerDropItemEvent event) {
        if (isPearlPedal(event.getItemDrop().getItemStack()) || isLocked(event.getPlayer().getUniqueId(), System.currentTimeMillis())) {
            event.setCancelled(true);
            syncInventory(event.getPlayer(), 1L);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onSwapHands(PlayerSwapHandItemsEvent event) {
        if (isLocked(event.getPlayer().getUniqueId(), System.currentTimeMillis())
                || isPearlPedal(event.getMainHandItem()) || isPearlPedal(event.getOffHandItem())) {
            event.setCancelled(true);
            syncInventory(event.getPlayer(), 1L);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onInventoryClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player)) {
            return;
        }
        Player player = (Player) event.getWhoClicked();
        if (!isLocked(player.getUniqueId(), System.currentTimeMillis())
                && !isPearlPedal(event.getCurrentItem()) && !isPearlPedal(event.getCursor())) {
            return;
        }
        event.setCancelled(true);
        syncInventory(player, 1L);
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onInventoryDrag(InventoryDragEvent event) {
        if (!(event.getWhoClicked() instanceof Player)) {
            return;
        }
        Player player = (Player) event.getWhoClicked();
        if (isLocked(player.getUniqueId(), System.currentTimeMillis()) || isPearlPedal(event.getOldCursor()) || isPearlPedal(event.getCursor())) {
            event.setCancelled(true);
            syncInventory(player, 1L);
        }
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onInventoryClose(InventoryCloseEvent event) {
        if (event.getPlayer() instanceof Player) {
            syncInventory((Player) event.getPlayer(), 1L);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onCraft(CraftItemEvent event) {
        for (ItemStack stack : event.getInventory().getMatrix()) {
            if (isPearlPedal(stack)) {
                event.setCancelled(true);
                if (event.getWhoClicked() instanceof Player) {
                    syncInventory((Player) event.getWhoClicked(), 1L);
                }
                return;
            }
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onAnvil(PrepareAnvilEvent event) {
        if (isPearlPedal(event.getInventory().getFirstItem()) || isPearlPedal(event.getInventory().getSecondItem())) {
            event.setResult(null);
            for (org.bukkit.entity.HumanEntity viewer : event.getViewers()) {
                if (viewer instanceof Player) {
                    syncInventory((Player) viewer, 1L);
                }
            }
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onEntityInteract(PlayerInteractEntityEvent event) {
        if (isPearlPedal(event.getPlayer().getInventory().getItem(event.getHand()))) {
            event.setCancelled(true);
            syncInventory(event.getPlayer(), 1L);
        }
    }

    private UseResult reserveUse(Player player, ItemStack item, EquipmentSlot hand, long now) {
        if (isInfinite(item) || player.getGameMode() == GameMode.CREATIVE || player.getGameMode() == GameMode.SPECTATOR) {
            itemService.refreshLore(item);
            writeHand(player, hand, item);
            return UseResult.allowed(false);
        }

        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return UseResult.denied();
        }
        PersistentDataContainer pdc = meta.getPersistentDataContainer();
        int max = Math.max(1, valueOrDefault(pdc.get(maxDurabilityKey, PersistentDataType.INTEGER), plugin.getConfig().getInt("Infinite_Pearl.Custom_Durability", 250)));
        int current = valueOrDefault(pdc.get(durabilityKey, PersistentDataType.INTEGER), max);
        current--;
        if (current <= 0) {
            item.setAmount(0);
            player.playSound(player.getLocation(), Sound.ENTITY_ITEM_BREAK, 1.0F, 1.0F);
            writeHand(player, hand, item);
            return UseResult.allowed(false);
        }

        pdc.set(maxDurabilityKey, PersistentDataType.INTEGER, max);
        pdc.set(durabilityKey, PersistentDataType.INTEGER, current);
        item.setItemMeta(meta);
        itemService.refreshLore(item);
        writeHand(player, hand, item);
        return UseResult.allowed(true);
    }

    private void refundUse(Player player, PendingThrow pending) {
        refundUse(player, pending.hand, pending.durabilitySpent);
    }

    private void refundUse(Player player, FlightState state) {
        refundUse(player, state.hand, state.durabilitySpent);
    }

    private void refundUse(Player player, EquipmentSlot hand, boolean durabilitySpent) {
        if (!durabilitySpent) {
            return;
        }
        ItemStack item = readHand(player, hand);
        if (!isPearlPedal(item)) {
            item = findPearl(player.getInventory());
        }
        if (!isPearlPedal(item)) {
            return;
        }
        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return;
        }
        PersistentDataContainer pdc = meta.getPersistentDataContainer();
        int max = Math.max(1, valueOrDefault(pdc.get(maxDurabilityKey, PersistentDataType.INTEGER), plugin.getConfig().getInt("Infinite_Pearl.Custom_Durability", 250)));
        int current = Math.min(max, valueOrDefault(pdc.get(durabilityKey, PersistentDataType.INTEGER), max) + 1);
        pdc.set(maxDurabilityKey, PersistentDataType.INTEGER, max);
        pdc.set(durabilityKey, PersistentDataType.INTEGER, current);
        item.setItemMeta(meta);
        itemService.refreshLore(item);
        writeHand(player, hand, item);
    }

    private boolean isPearlPedal(ItemStack item) {
        if (item == null || item.getType() == Material.AIR || !item.hasItemMeta()) {
            return false;
        }
        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return false;
        }
        PersistentDataContainer pdc = meta.getPersistentDataContainer();
        Byte marker = pdc.get(pearlKey, PersistentDataType.BYTE);
        if (marker != null && marker == (byte) 1) {
            return true;
        }
        String toolType = pdc.get(toolTypeKey, PersistentDataType.STRING);
        return ToolType.INFINITE_PEARL.name().equals(toolType);
    }

    private boolean isInfinite(ItemStack item) {
        if (item == null || !item.hasItemMeta()) {
            return true;
        }
        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return true;
        }
        Byte infinite = meta.getPersistentDataContainer().get(infiniteKey, PersistentDataType.BYTE);
        if (infinite == null) {
            return plugin.getConfig().getBoolean("Infinite_Pearl.Infinite_Mode", true);
        }
        return infinite == (byte) 1;
    }

    private void applyCooldown(Player player, long now) {
        long cooldownMillis = Math.max(0L, Math.round(plugin.getConfig().getDouble("Infinite_Pearl.Cooldown_Seconds", 1.0D) * 1000.0D));
        cooldownUntil.put(player.getUniqueId(), now + cooldownMillis);
        int ticks = (int) Math.max(1L, Math.round(cooldownMillis / 50.0D));
        player.setCooldown(Material.ENDER_PEARL, ticks);
        cleanup(player.getUniqueId(), now);
    }

    private boolean isCooldownActive(Player player, long now) {
        Long until = cooldownUntil.get(player.getUniqueId());
        if (until == null || until <= now) {
            cooldownUntil.remove(player.getUniqueId());
            return false;
        }
        return true;
    }

    private void clearCooldown(UUID uuid) {
        cooldownUntil.remove(uuid);
    }

    private void sendCooldown(Player player, long now) {
        Long until = cooldownUntil.get(player.getUniqueId());
        double remaining = Math.max(0.0D, ((until == null ? now : until) - now) / 1000.0D);
        String message = Chat.color(plugin.getConfig().getString("Messages.Cooldown_Active", "&cPlease wait &e%time%s&c.")
                .replace("%time%", String.format(Locale.US, "%.1f", remaining)));
        player.sendActionBar(legacy(message));
    }

    private boolean isDoubleFire(UUID uuid, long now) {
        Long last = lastInteract.put(uuid, now);
        return last != null && now - last < DOUBLE_FIRE_WINDOW_MS;
    }

    private void lock(UUID uuid, long now) {
        lockedUntil.put(uuid, now + USE_LOCK_MS);
    }

    private boolean isLocked(UUID uuid, long now) {
        Long until = lockedUntil.get(uuid);
        if (until == null || until <= now) {
            lockedUntil.remove(uuid);
            return false;
        }
        return true;
    }

    private void cleanup(UUID uuid, long now) {
        lockedUntil.entrySet().removeIf(entry -> entry.getValue() <= now);
        cooldownUntil.entrySet().removeIf(entry -> entry.getValue() <= now);
        pendingThrows.entrySet().removeIf(entry -> entry.getValue().expiresAt <= now);
        latestFlightByPlayer.entrySet().removeIf(entry -> entry.getValue().expiresAt <= now);
        flightByProjectile.entrySet().removeIf(entry -> entry.getValue().expiresAt <= now);
        lastInteract.entrySet().removeIf(entry -> now - entry.getValue() > 10_000L);
        if (uuid != null) {
            pendingThrows.entrySet().removeIf(entry -> entry.getValue().playerId.equals(uuid) && entry.getValue().expiresAt <= now);
        }
    }

    private void syncInventory(Player player, long delayTicks) {
        runOnPlayer(player, delayTicks, () -> {
            if (player.isOnline()) {
                player.updateInventory();
            }
        });
    }

    private void runOnPlayer(Player player, long delayTicks, Runnable runnable) {
        player.getScheduler().runDelayed(plugin, task -> runnable.run(), null, Math.max(1L, delayTicks));
    }

    private void tagProjectile(EnderPearl pearl, UUID launchId) {
        if (pearl == null) {
            return;
        }
        pearl.getPersistentDataContainer().set(launchIdKey, PersistentDataType.STRING, launchId.toString());
    }

    private ItemStack readHand(Player player, EquipmentSlot hand) {
        return hand == EquipmentSlot.OFF_HAND ? player.getInventory().getItemInOffHand() : player.getInventory().getItemInMainHand();
    }

    private void writeHand(Player player, EquipmentSlot hand, ItemStack item) {
        if (hand == EquipmentSlot.OFF_HAND) {
            player.getInventory().setItemInOffHand(item);
        } else {
            player.getInventory().setItemInMainHand(item);
        }
    }

    private ItemStack findPearl(PlayerInventory inventory) {
        ItemStack offhand = inventory.getItemInOffHand();
        if (isPearlPedal(offhand)) {
            return offhand;
        }
        for (ItemStack stack : inventory.getContents()) {
            if (isPearlPedal(stack)) {
                return stack;
            }
        }
        return null;
    }

    private int valueOrDefault(Integer value, int fallback) {
        return value == null ? fallback : value;
    }

    private Component legacy(String text) {
        return LegacyComponentSerializer.legacyAmpersand().deserialize(text);
    }

    private static final class UseResult {
        private final boolean allowed;
        private final boolean durabilitySpent;

        private UseResult(boolean allowed, boolean durabilitySpent) {
            this.allowed = allowed;
            this.durabilitySpent = durabilitySpent;
        }

        private static UseResult allowed(boolean durabilitySpent) {
            return new UseResult(true, durabilitySpent);
        }

        private static UseResult denied() {
            return new UseResult(false, false);
        }
    }

    private static final class PendingThrow {
        private final UUID playerId;
        private final UUID launchId;
        private final EquipmentSlot hand;
        private final boolean durabilitySpent;
        private final long expiresAt;

        private PendingThrow(UUID playerId, UUID launchId, EquipmentSlot hand, boolean durabilitySpent, long expiresAt) {
            this.playerId = playerId;
            this.launchId = launchId;
            this.hand = hand;
            this.durabilitySpent = durabilitySpent;
            this.expiresAt = expiresAt;
        }
    }

    private static final class FlightState {
        private final UUID playerId;
        private final UUID projectileId;
        private final EquipmentSlot hand;
        private final boolean durabilitySpent;
        private final long expiresAt;

        private FlightState(UUID playerId, UUID projectileId, EquipmentSlot hand, boolean durabilitySpent, long expiresAt) {
            this.playerId = playerId;
            this.projectileId = projectileId;
            this.hand = hand;
            this.durabilitySpent = durabilitySpent;
            this.expiresAt = expiresAt;
        }
    }
}
