package com.sryel.bharatcore.listeners;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.SchedulerUtil;
import com.sryel.bharatcore.manager.JailManager;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityPickupItemEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.vehicle.VehicleEnterEvent;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;
import java.util.List;

public class JailListener implements Listener {

    private final BharatCore plugin;
    // Strict Whitelist
    private final List<String> allowedCommands = Arrays.asList("/msg", "/r", "/reply", "/rules", "/discord", "/ping", "/help");

    public JailListener(BharatCore plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onCommand(PlayerCommandPreprocessEvent e) {
        if (plugin.getJailManager().isJailed(e.getPlayer().getUniqueId())) {
            String cmd = e.getMessage().split(" ")[0].toLowerCase();
            if (!allowedCommands.contains(cmd)) {
                e.setCancelled(true);
                CC.send(e.getPlayer(), "<red>You cannot use this command while jailed.");
            }
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onTeleport(PlayerTeleportEvent e) {
        if (plugin.getJailManager().isJailed(e.getPlayer().getUniqueId())) {
            // Allow plugin to teleport them to the jail, but block leaving.
            if (e.getCause() == PlayerTeleportEvent.TeleportCause.COMMAND || e.getCause() == PlayerTeleportEvent.TeleportCause.ENDER_PEARL || e.getCause() == PlayerTeleportEvent.TeleportCause.CHORUS_FRUIT || e.getCause() == PlayerTeleportEvent.TeleportCause.PLUGIN) {
                // If it's a plugin teleport, we check if the destination is still inside the jail
                JailManager.JailedPlayer jp = plugin.getJailManager().getJailedPlayer(e.getPlayer().getUniqueId());
                if (jp != null) {
                    JailManager.Jail jail = plugin.getJailManager().getJail(jp.jailName);
                    if (jail != null && jail.contains(e.getTo())) {
                        return; // Allowed
                    }
                }
                
                // If it's NOT a plugin teleport to the jail, block it
                if (e.getCause() != PlayerTeleportEvent.TeleportCause.PLUGIN) {
                    e.setCancelled(true);
                    CC.send(e.getPlayer(), "<red>You cannot teleport while jailed.");
                }
            }
        }
    }

    @EventHandler
    public void onDamage(EntityDamageEvent e) {
        if (e.getEntity() instanceof Player p) {
            if (plugin.getJailManager().isJailed(p.getUniqueId())) {
                e.setCancelled(true); // Prevent death loops
            }
        }
    }

    @EventHandler
    public void onDrop(PlayerDropItemEvent e) {
        if (plugin.getJailManager().isJailed(e.getPlayer().getUniqueId())) {
            e.setCancelled(true);
        }
    }

    @EventHandler
    public void onPickup(EntityPickupItemEvent e) {
        if (e.getEntity() instanceof Player p) {
            if (plugin.getJailManager().isJailed(p.getUniqueId())) {
                e.setCancelled(true);
            }
        }
    }

    @EventHandler
    public void onVehicleEnter(VehicleEnterEvent e) {
        if (e.getEntered() instanceof Player p) {
            if (plugin.getJailManager().isJailed(p.getUniqueId())) {
                e.setCancelled(true);
            }
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onBlockBreak(BlockBreakEvent e) {
        Player p = e.getPlayer();
        if (plugin.getJailManager().isJailed(p.getUniqueId())) {
            e.setCancelled(true); // Always cancel to prevent real breaking
            
            // Allow mining stone/cobble for time reduction
            if (e.getBlock().getType() == Material.STONE || e.getBlock().getType() == Material.COBBLESTONE) {
                // Temporarily set block to bedrock
                Material oldType = e.getBlock().getType();
                e.getBlock().setType(Material.BEDROCK);
                
                // Reduce time by 2 seconds
                plugin.getJailManager().reduceTime(p.getUniqueId(), 2000L);
                p.playSound(p.getLocation(), org.bukkit.Sound.BLOCK_STONE_BREAK, 1f, 1f);
                
                // Revert block after 3 seconds
                SchedulerUtil.runGlobalDelayed(() -> {
                    e.getBlock().setType(oldType);
                }, 60L);
            }
        }
    }

    @EventHandler
    public void onBlockPlace(BlockPlaceEvent e) {
        if (plugin.getJailManager().isJailed(e.getPlayer().getUniqueId())) {
            e.setCancelled(true);
        }
    }
    
    // Jail Wand Logic
    @EventHandler
    public void onInteract(PlayerInteractEvent e) {
        Player p = e.getPlayer();
        if (!p.hasPermission("bharatcore.admin.jail")) return;
        
        ItemStack item = p.getInventory().getItemInMainHand();
        if (item.getType() == Material.WOODEN_AXE && item.hasItemMeta() && item.getItemMeta().hasDisplayName() && item.getItemMeta().getDisplayName().contains("Jail Wand")) {
            if (e.getClickedBlock() == null) return;
            
            e.setCancelled(true);
            if (e.getAction() == Action.LEFT_CLICK_BLOCK) {
                plugin.getJailManager().setWandPos1(p, e.getClickedBlock().getLocation());
            } else if (e.getAction() == Action.RIGHT_CLICK_BLOCK) {
                plugin.getJailManager().setWandPos2(p, e.getClickedBlock().getLocation());
            }
        }
    }
}
