package net.bharatmc.pvp.listeners;

import net.bharatmc.pvp.BharatPVP;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.entity.Player;

public class PlayerConnectionListener implements Listener {

    private final BharatPVP plugin;

    public PlayerConnectionListener(BharatPVP plugin) {
        this.plugin = plugin;
    }

    @org.bukkit.event.EventHandler
    public void onPreLogin(org.bukkit.event.player.AsyncPlayerPreLoginEvent event) {
        // Pre-load profile asynchronously before the player even joins
        plugin.getRankingManager().loadProfile(event.getUniqueId());
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        
        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            String session = null;
            boolean redisError = false;
            try {
                session = plugin.getRedisManager().syncConnection().sync().get("auth:session:" + player.getName().toLowerCase());
            } catch (Exception e) {
                redisError = true;
                plugin.getLogger().warning("Failed to verify Redis session for " + player.getName() + ": " + e.getMessage());
            }
            
            final String finalSession = session;
            final boolean finalRedisError = redisError;

            plugin.getServer().getGlobalRegionScheduler().run(plugin, t -> {
                if (!player.isOnline()) {
                    return;
                }

                if (finalRedisError) {
                    player.kick(net.kyori.adventure.text.Component.text(
                        "§c[BharatMC Security]\n\n§eAuthentication service temporarily unreachable.\n§7Please rejoin via the proxy in a moment."));
                    return;
                }

                if (finalSession == null) {
                    plugin.getLogger().warning("[ZeroTrust] Kicking unauthenticated player " + player.getName() + " (no valid Redis session)");
                    player.kick(net.kyori.adventure.text.Component.text(
                        "§c[BharatMC Security]\n\n§eUnauthenticated session detected.\n§7Please log in through the proxy."));
                    return;
                }

                // If session contains bound UUID (format ip:uuid), verify that it matches this player's exact UUID
                int colonIndex = finalSession.indexOf(':');
                if (colonIndex != -1) {
                    String boundUuid = finalSession.substring(colonIndex + 1);
                    if (!boundUuid.equalsIgnoreCase(player.getUniqueId().toString())) {
                        plugin.getLogger().warning("[ZeroTrust] Kicking identity-spoofing player " + player.getName() + 
                            " (UUID mismatch: expected " + boundUuid + ", got " + player.getUniqueId() + ")");
                        player.kick(net.kyori.adventure.text.Component.text(
                            "§c[BharatMC Security]\n\n§eIdentity verification failed.\n§7Session does not match player UUID."));
                        return;
                    }
                }

                handleAuthenticatedJoin(player);
            });
        });
    }

    @EventHandler
    public void onPlayerAuthenticated(net.bharatmc.pvp.events.PlayerAuthenticatedEvent event) {
        handleAuthenticatedJoin(event.getPlayer());
    }

    public void handleAuthenticatedJoin(Player player) {
        // 1. Reset all state (Inventory, Health, Metadata, etc.)
        resetPlayerState(player);
        
        // Profile is already pre-loaded in AsyncPlayerPreLoginEvent
        
        // Global Presence Registration
        plugin.getRedisManager().registerPlayer(player);
        
        // Ensure profile is ready and prompt placement if needed
        plugin.getRankingManager().checkPlacement(player);

        if (plugin.getQueueManager() != null) {
            plugin.getQueueManager().remove(player);
        }

        // Handle Cross-server Spectate Hint
        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            String hint = plugin.getRedisManager().syncConnection().sync().get("spectate_hint:" + player.getUniqueId());
            if (hint != null) {
                plugin.getRedisManager().syncConnection().async().del("spectate_hint:" + player.getUniqueId());
                
                plugin.getServer().getGlobalRegionScheduler().runDelayed(plugin, t -> {
                    org.bukkit.entity.Player target = org.bukkit.Bukkit.getPlayer(hint);
                    if (target != null) {
                        plugin.getSpectateManager().startSpectating(player, target);
                    } else {
                        player.sendMessage("§cThe player you wanted to spectate is no longer on this server.");
                        plugin.getProxyManager().sendToServer(player, "lobby-1");
                    }
                }, 20); // Wait 1 second for world loading
            }
        });



        if ("ARENA".equalsIgnoreCase(plugin.getServerType()) || "FFA".equalsIgnoreCase(plugin.getServerType())) {
            // Async check for FFA redirection
            plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
                String uuid = player.getUniqueId().toString();
                String targetArena = plugin.getRedisManager().syncConnection().sync().get("player_ffa_target:" + uuid);
                
                if (targetArena != null) {
                    plugin.getRedisManager().syncConnection().sync().del("player_ffa_target:" + uuid);
                    
                    plugin.getServer().getGlobalRegionScheduler().runDelayed(plugin, t -> {
                        Player p = plugin.getServer().getPlayer(java.util.UUID.fromString(uuid));
                        if (p != null && p.isOnline()) {
                            plugin.getFfaManager().joinFFA(p, targetArena);
                        }
                    }, 20L);
                }
            });

            // Check for pending Duels/Matches
            plugin.getServer().getGlobalRegionScheduler().runDelayed(plugin, t -> {
                plugin.getCombatManager().handleJoin(player);
            }, 10L);
        }

        // Reset any stray health tint from previous sessions
        net.bharatmc.pvp.utils.AnimationUtils.showLowHealthTint(player, false);
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        
        // Handle Arena Match Forfeiture
        if ("ARENA".equalsIgnoreCase(plugin.getServerType())) {
            net.bharatmc.pvp.arena.CombatManager.DuelMatch match = plugin.getCombatManager().getMatch(player);
            if (match != null) {
                // BUG-18: capture snapshot before ending match so winner can view forfeit inventory
                plugin.getCombatManager().captureSnapshot(player);
                
                org.bukkit.entity.Player opponent = org.bukkit.Bukkit.getPlayer(match.p1.equals(player.getUniqueId()) ? match.p2 : match.p1);
                if (opponent != null) {
                    plugin.getCombatManager().endMatch(opponent, player);
                }
            }
        }

        // Clean up from Matchmaking
        if (plugin.getQueueManager() != null) {
            plugin.getQueueManager().remove(player);
        }
        
        plugin.getRematchManager().clear(player);
        plugin.getCombatTagManager().removeTag(player);
        
        // Global Presence Removal
        plugin.getRedisManager().unregisterPlayer(player);

        // Save and evict the cache

        plugin.getRankingManager().saveProfile(player.getUniqueId());
    }

    private void resetPlayerState(Player player) {
        player.setHealth(20.0);
        player.setFoodLevel(20);
        player.setSaturation(5.0f);
        player.setFireTicks(0);
        player.setExp(0);
        player.setLevel(0);
        player.getInventory().clear();
        player.getInventory().setArmorContents(null);
        player.getInventory().setExtraContents(null);
        player.getActivePotionEffects().forEach(effect -> player.removePotionEffect(effect.getType()));
        player.setAllowFlight(false);
        player.setFlying(false);
        
        // Clean up metadata
        player.removeMetadata("build_mode", plugin);
        player.removeMetadata("EDITING_KIT", plugin);
        
        // Clear screen visuals
        player.clearTitle();
        player.sendActionBar(net.kyori.adventure.text.Component.empty());
        net.bharatmc.pvp.utils.AnimationUtils.showLowHealthTint(player, false);
        
        // Teleport to spawn if in Lobby
        if ("LOBBY".equalsIgnoreCase(plugin.getServerType())) {
            org.bukkit.Location spawn = plugin.getDatabaseManager().loadGlobalLocation("spawn");
            if (spawn != null) {
                player.teleport(spawn);
            }
        }
    }
}
