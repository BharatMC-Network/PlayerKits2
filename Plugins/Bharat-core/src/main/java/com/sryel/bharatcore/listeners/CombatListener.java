package com.sryel.bharatcore.listeners;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.util.Vector;

public class CombatListener implements Listener {

    private final BharatCore plugin;

    public CombatListener(BharatCore plugin) {
        this.plugin = plugin;
    }

    // High priority to ensure we only tag if the event wasn't cancelled by WorldGuard/Lands
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onDamage(EntityDamageByEntityEvent event) {
        if (!(event.getEntity() instanceof Player victim)) return;

        Player attacker = null;

        if (event.getDamager() instanceof Player p) {
            attacker = p;
        } else if (event.getDamager() instanceof Projectile proj) {
            if (proj.getShooter() instanceof Player p) {
                attacker = p;
            }
        } else if (event.getDamager() instanceof org.bukkit.entity.AreaEffectCloud cloud) {
            if (cloud.getSource() instanceof Player p) {
                attacker = p;
            }
        } else if (event.getDamager() instanceof org.bukkit.entity.TNTPrimed tnt) {
            if (tnt.getSource() instanceof Player p) {
                attacker = p;
            }
        }

        if (attacker == null || attacker.equals(victim)) return;

        // Two-hit rule for God Mode players
        if (plugin.getGodManager() != null && plugin.getGodManager().isGod(attacker.getUniqueId())) {
            long lastHit = plugin.getGodManager().getLastHitTime(attacker.getUniqueId());
            long now = System.currentTimeMillis();
            
            if (now - lastHit <= 10000) {
                // Second hit! Disable God mode and allow combat.
                plugin.getGodManager().disableGodMode(attacker);
                CC.send(attacker, "<error>You entered combat! God mode disabled.");
                plugin.getGodManager().clearHitTime(attacker.getUniqueId());
                // Fallthrough to combat tagging
            } else {
                // First hit! Cancel damage and warn.
                event.setCancelled(true);
                plugin.getGodManager().recordHitTime(attacker.getUniqueId());
                CC.send(attacker, "<error>You are in God Mode! Hit again within 10s to disable God Mode and enter PvP.");
                return; // Do not tag
            }
        }

        // Tag both players
        plugin.getCombatManager().tag(attacker, victim);
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onQuit(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        if (plugin.getCombatManager().isInCombat(player.getUniqueId())) {
            // Combat Logged
            plugin.getCombatManager().untagGlobally(player);
            player.damage(Double.MAX_VALUE); // Kill them instantly using damage to ensure proper drops
            
            // Broadcast death to action bars instead of chat
            String message = "<error>☠ " + player.getName() + " <gray>logged out in combat!";
            for (Player p : Bukkit.getOnlinePlayers()) {
                CC.sendActionBar(p, message);
            }
        }
    }

    @EventHandler
    public void onDeath(PlayerDeathEvent event) {
        Player player = event.getEntity();
        if (plugin.getCombatManager().isInCombat(player.getUniqueId())) {
            plugin.getCombatManager().untagGlobally(player);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onMove(PlayerMoveEvent event) {
        Location from = event.getFrom();
        Location to = event.getTo();
        
        if (to == null) return;
        if (from.getBlockX() == to.getBlockX() && from.getBlockY() == to.getBlockY() && from.getBlockZ() == to.getBlockZ()) {
            return; // Only care about block changes
        }

        Player player = event.getPlayer();
        if (plugin.getCombatManager().isInCombat(player.getUniqueId())) {
            boolean pvpAllowedHere = isPvpAllowedAt(to);
            if (!pvpAllowedHere) {
                // They are trying to enter a safezone while in combat!
                event.setCancelled(true);

                // Knockback calculation
                Vector direction = from.toVector().subtract(to.toVector()).normalize().multiply(0.5);
                direction.setY(0.2); // slight hop
                player.setVelocity(direction);

                CC.send(player, "<error>You cannot enter a safezone while in combat!");
            }

            // --- Glass Barrier Logic ---
            java.util.Set<Location> safeBlocks = new java.util.HashSet<>();
            for (int x = -4; x <= 4; x++) {
                for (int y = -1; y <= 3; y++) {
                    for (int z = -4; z <= 4; z++) {
                        // Circular radius optimization
                        if (x * x + z * z > 16) continue;
                        Location loc = to.clone().add(x, y, z);

                        // Only replace AIR blocks visually
                        if (loc.getBlock().getType().isAir()) {
                            if (!isPvpAllowedAt(loc)) {
                                safeBlocks.add(loc);
                            }
                        }
                    }
                }
            }
            plugin.getCombatManager().updateFakeBlocks(player, safeBlocks);
        }
    }

    private boolean isPvpAllowedAt(Location location) {
        if (location == null) return true;
        if (plugin.getWorldGuardHook() != null && plugin.getWorldGuardHook().isEnabled()) {
            if (!plugin.getWorldGuardHook().isPvpAllowed(location)) {
                return false;
            }
        }
        if (plugin.getLandsManager() != null && plugin.getLandsManager().isLandsActive()) {
            if (!plugin.getLandsManager().isPvpAllowed(location)) {
                return false;
            }
        }
        return true;
    }

    @EventHandler(ignoreCancelled = true)
    public void onTeleport(PlayerTeleportEvent event) {
        Player player = event.getPlayer();
        if (event.getCause() == PlayerTeleportEvent.TeleportCause.ENDER_PEARL) {
            // Centralized custom sound when landing with ender pearl
            com.sryel.bharatcore.manager.SoundManager.play(player, "teleportation.enderpearl-land");
        }

        if (plugin.getCombatManager().isInCombat(player.getUniqueId())) {
            // If they are enderpearling into a safezone
            if (event.getCause() == PlayerTeleportEvent.TeleportCause.ENDER_PEARL || event.getCause().name().equals("CHORUS_FRUIT")) {
                if (!isPvpAllowedAt(event.getTo())) {
                    event.setCancelled(true);
                    CC.send(player, "<error>You cannot teleport into a safezone while in combat!");
                }
            }
        }
    }

    // --- Combat Restrictions ---

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onToggleGlide(org.bukkit.event.entity.EntityToggleGlideEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (!event.isGliding()) return; // Allowing landing / stopping glide

        if (plugin.getCombatManager() != null && plugin.getCombatManager().isDisableElytra()) {
            if (plugin.getCombatManager().isInCombat(player.getUniqueId())) {
                if (!player.hasPermission("bharatcore.combat.bypass")) {
                    event.setCancelled(true);
                    CC.send(player, plugin.getCombatManager().getMsgElytraDisabled());
                }
            }
        }
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onPlayerInteract(org.bukkit.event.player.PlayerInteractEvent event) {
        Player player = event.getPlayer();
        if (plugin.getCombatManager() == null || !plugin.getCombatManager().isInCombat(player.getUniqueId())) return;
        if (player.hasPermission("bharatcore.combat.bypass")) return;

        org.bukkit.inventory.ItemStack item = event.getItem();
        if (item == null || item.getType().isAir()) return;
        org.bukkit.Material mat = item.getType();

        // 1. Elytra Firework check: player is gliding and attempts to boost with firework rocket
        if (plugin.getCombatManager().isDisableElytraFireworks() && mat == org.bukkit.Material.FIREWORK_ROCKET) {
            if (player.isGliding()) {
                event.setCancelled(true);
                CC.send(player, plugin.getCombatManager().getMsgElytraFireworksDisabled());
                return;
            }
        }

        // 2. Ender Pearl check
        if (plugin.getCombatManager().isDisableEnderPearls() && mat == org.bukkit.Material.ENDER_PEARL) {
            if (event.getAction() == org.bukkit.event.block.Action.RIGHT_CLICK_AIR || event.getAction() == org.bukkit.event.block.Action.RIGHT_CLICK_BLOCK) {
                event.setCancelled(true);
                CC.send(player, plugin.getCombatManager().getMsgEnderPearlDisabled());
                return;
            }
        }

        // 3. Trident check (throwing or riptide charge)
        if (plugin.getCombatManager().isDisableTrident() && mat == org.bukkit.Material.TRIDENT) {
            if (event.getAction() == org.bukkit.event.block.Action.RIGHT_CLICK_AIR || event.getAction() == org.bukkit.event.block.Action.RIGHT_CLICK_BLOCK) {
                event.setCancelled(true);
                CC.send(player, plugin.getCombatManager().getMsgTridentDisabled());
                return;
            }
        }

        // 4. Wind Charge check
        if (plugin.getCombatManager().isDisableWindCharge() && (mat == org.bukkit.Material.WIND_CHARGE || mat.name().equals("BREEZE_WIND_CHARGE"))) {
            if (event.getAction() == org.bukkit.event.block.Action.RIGHT_CLICK_AIR || event.getAction() == org.bukkit.event.block.Action.RIGHT_CLICK_BLOCK) {
                event.setCancelled(true);
                CC.send(player, plugin.getCombatManager().getMsgWindChargeDisabled());
                return;
            }
        }

        // 5. Custom Blocked Items check
        if (plugin.getCombatManager().isItemBlocked(mat)) {
            if (event.getAction() == org.bukkit.event.block.Action.RIGHT_CLICK_AIR || event.getAction() == org.bukkit.event.block.Action.RIGHT_CLICK_BLOCK) {
                event.setCancelled(true);
                CC.send(player, plugin.getCombatManager().getMsgItemBlocked());
            }
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onPlayerRiptide(org.bukkit.event.player.PlayerRiptideEvent event) {
        Player player = event.getPlayer();
        if (plugin.getCombatManager() != null && plugin.getCombatManager().isDisableTrident()) {
            if (plugin.getCombatManager().isInCombat(player.getUniqueId())) {
                if (!player.hasPermission("bharatcore.combat.bypass")) {
                    // Halt riptide momentum if triggered
                    player.setVelocity(new Vector(0, 0, 0));
                    CC.send(player, plugin.getCombatManager().getMsgTridentDisabled());
                }
            }
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onItemConsume(org.bukkit.event.player.PlayerItemConsumeEvent event) {
        Player player = event.getPlayer();
        if (plugin.getCombatManager() == null || !plugin.getCombatManager().isInCombat(player.getUniqueId())) return;
        if (player.hasPermission("bharatcore.combat.bypass")) return;

        org.bukkit.Material mat = event.getItem().getType();

        // Chorus Fruit
        if (plugin.getCombatManager().isDisableChorusFruit() && mat == org.bukkit.Material.CHORUS_FRUIT) {
            event.setCancelled(true);
            CC.send(player, plugin.getCombatManager().getMsgChorusFruitDisabled());
            return;
        }

        // Blocked Items list
        if (plugin.getCombatManager().isItemBlocked(mat)) {
            event.setCancelled(true);
            CC.send(player, plugin.getCombatManager().getMsgItemBlocked());
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onInventoryClick(org.bukkit.event.inventory.InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player player)) return;
        if (plugin.getCombatManager() == null || !plugin.getCombatManager().isInCombat(player.getUniqueId())) return;
        if (player.hasPermission("bharatcore.combat.bypass")) return;

        // Block equipping Elytra directly to armor slot during combat if disable-elytra is enabled
        if (plugin.getCombatManager().isDisableElytra()) {
            if (event.getSlotType() == org.bukkit.event.inventory.InventoryType.SlotType.ARMOR) {
                org.bukkit.inventory.ItemStack cursor = event.getCursor();
                if (cursor != null && cursor.getType() == org.bukkit.Material.ELYTRA) {
                    event.setCancelled(true);
                    CC.send(player, plugin.getCombatManager().getMsgElytraDisabled());
                    return;
                }
            }
            if (event.isShiftClick() && event.getCurrentItem() != null && event.getCurrentItem().getType() == org.bukkit.Material.ELYTRA) {
                // If player shift clicks elytra into armor slot
                event.setCancelled(true);
                CC.send(player, plugin.getCombatManager().getMsgElytraDisabled());
            }
        }
    }
}
