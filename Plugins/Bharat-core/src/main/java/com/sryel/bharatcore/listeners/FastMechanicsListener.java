package com.sryel.bharatcore.listeners;

import com.sryel.bharatcore.BharatCore;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.data.type.RespawnAnchor;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

public class FastMechanicsListener implements Listener {

    private final BharatCore plugin;

    public FastMechanicsListener(BharatCore plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onCrystalInteract(org.bukkit.event.player.PlayerInteractEntityEvent event) {
        if (!(event.getRightClicked() instanceof EnderCrystal crystal)) return;
        Player player = event.getPlayer();
 
        com.sryel.bharatcore.model.PlayerProfile profile = plugin.getProfileManager().getProfile(player.getUniqueId());
        if (profile != null && "false".equals(profile.getMetadata("fastmechanics"))) return;
 
        ItemStack mainHand = player.getInventory().getItemInMainHand();
        ItemStack offHand = player.getInventory().getItemInOffHand();
        
        boolean hasCrystal = mainHand.getType() == Material.END_CRYSTAL || offHand.getType() == Material.END_CRYSTAL;
        if (!hasCrystal) return;
 
        Location loc = crystal.getLocation();
        Block blockBelow = loc.clone().subtract(0, 1, 0).getBlock();
        
        if (blockBelow.getType() == Material.OBSIDIAN || blockBelow.getType() == Material.BEDROCK) {
            // Cancel vanilla interaction so we handle it
            event.setCancelled(true);
 
            // Spawn the crystal 1 tick later if the current crystal is gone
            com.sryel.bharatcore.utils.SchedulerUtil.runEntityDelayed(player, () -> {
                if (blockBelow.getType() == Material.OBSIDIAN || blockBelow.getType() == Material.BEDROCK) {
                    ItemStack currentMain = player.getInventory().getItemInMainHand();
                    ItemStack currentOff = player.getInventory().getItemInOffHand();
                    boolean stillHas = currentMain.getType() == Material.END_CRYSTAL || currentOff.getType() == Material.END_CRYSTAL;
                    
                    if (stillHas) {
                        // Check if there are any EnderCrystals at this location now
                        boolean crystalExists = false;
                        for (org.bukkit.entity.Entity nearby : loc.getWorld().getNearbyEntities(loc, 0.5, 0.5, 0.5)) {
                            if (nearby instanceof EnderCrystal) {
                                crystalExists = true;
                                break;
                            }
                        }
                        
                        if (!crystalExists) {
                            loc.getWorld().spawn(loc, EnderCrystal.class, crystalEntity -> crystalEntity.setShowingBottom(false));
                            // Consume item if not in creative
                            if (player.getGameMode() != org.bukkit.GameMode.CREATIVE) {
                                ItemStack toConsume = currentMain.getType() == Material.END_CRYSTAL ? currentMain : currentOff;
                                toConsume.setAmount(toConsume.getAmount() - 1);
                            }
                        }
                    }
                }
            }, 1L);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onAnchorInteract(PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_BLOCK) return;
        Block block = event.getClickedBlock();
        if (block == null || block.getType() != Material.RESPAWN_ANCHOR) return;

        Player player = event.getPlayer();
        
        com.sryel.bharatcore.model.PlayerProfile profile = plugin.getProfileManager().getProfile(player.getUniqueId());
        if (profile != null && "false".equals(profile.getMetadata("fastmechanics"))) return;

        ItemStack item = event.getItem();
        
        if (block.getBlockData() instanceof RespawnAnchor anchor) {
            // Fast charging
            if (item != null && item.getType() == Material.GLOWSTONE) {
                if (anchor.getCharges() < anchor.getMaximumCharges()) {
                    anchor.setCharges(anchor.getCharges() + 1);
                    block.setBlockData(anchor);
                    if (player.getGameMode() != org.bukkit.GameMode.CREATIVE) {
                        item.setAmount(item.getAmount() - 1);
                    }
                    event.setCancelled(true); // Cancel vanilla interaction to apply our instant change
                }
            } else {
                // Fast exploding (when not holding glowstone and anchor is charged)
                if (anchor.getCharges() > 0 && block.getWorld().getEnvironment() != org.bukkit.World.Environment.NETHER) {
                    block.setType(Material.AIR);
                    block.getWorld().createExplosion(block.getLocation().add(0.5, 0.5, 0.5), 5.0f, true, true);
                    event.setCancelled(true);
                }
            }
        }
    }
}
