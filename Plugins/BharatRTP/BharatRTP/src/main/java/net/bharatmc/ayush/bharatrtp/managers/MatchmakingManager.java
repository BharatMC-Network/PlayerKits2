package net.bharatmc.ayush.bharatrtp.managers;

import net.bharatmc.ayush.bharatrtp.BharatRTP;
import net.bharatmc.ayush.bharatrtp.utils.LocationUtil;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class MatchmakingManager {
    private final BharatRTP plugin;
    
    // Zone ID -> List of UUIDs in Matchmaking Queue
    private final Map<String, List<UUID>> matchmakingQueues = new ConcurrentHashMap<>();
    private final Map<UUID, Long> timeInQueue = new ConcurrentHashMap<>();

    public MatchmakingManager(BharatRTP plugin) {
        this.plugin = plugin;
        startMatcher();
    }

    public void joinQueue(Player player, Zone zone) {
        if (isInQueue(player)) {
            plugin.getMessageUtil().sendMessage(player, "queue-already");
            return;
        }

        if (plugin.getCooldownManager().isOnCooldown(player)) {
            long remaining = plugin.getCooldownManager().getRemainingCooldown(player);
            plugin.getMessageUtil().sendMessage(player, "cooldown", java.util.Map.of("cooldown", String.valueOf(remaining)));
            return;
        }

        matchmakingQueues.computeIfAbsent(zone.id(), k -> new ArrayList<>()).add(player.getUniqueId());
        timeInQueue.put(player.getUniqueId(), System.currentTimeMillis());
        
        player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_PLING, 1f, 1f);
        
        int pos = getQueuePositionInZone(player, zone.id());
        plugin.getMessageUtil().sendMessage(player, "queue-joined", java.util.Map.of("queue_position", String.valueOf(pos)));
        Bukkit.broadcastMessage(net.bharatmc.ayush.bharatrtp.utils.ColorUtil.color(
                plugin.getMessageUtil().getPrefix() + "&e" + player.getName() + " &7has joined the RTP queue for &e" + zone.id() + "&7!"
        ));
    }

    public void leaveQueue(Player player) {
        matchmakingQueues.values().forEach(q -> q.remove(player.getUniqueId()));
        timeInQueue.remove(player.getUniqueId());
    }

    public boolean isInQueue(Player player) {
        return matchmakingQueues.values().stream().anyMatch(q -> q.contains(player.getUniqueId()));
    }

    public int getQueuePosition(Player player) {
        UUID uuid = player.getUniqueId();
        for (List<UUID> q : matchmakingQueues.values()) {
            int index = q.indexOf(uuid);
            if (index != -1) {
                return index + 1; // 1-based index (1, 2, 3...)
            }
        }
        return -1;
    }

    public int getQueuePositionInZone(Player player, String zoneId) {
        List<UUID> q = matchmakingQueues.get(zoneId.toLowerCase());
        if (q != null) {
            int index = q.indexOf(player.getUniqueId());
            if (index != -1) {
                return index + 1; // 1-based index (1, 2, 3...)
            }
        }
        return -1;
    }

    public boolean isInQueueOfZone(Player player, String zoneId) {
        List<UUID> q = matchmakingQueues.get(zoneId.toLowerCase());
        return q != null && q.contains(player.getUniqueId());
    }

    private void startMatcher() {
        new BukkitRunnable() {
            @Override
            public void run() {
                for (Map.Entry<String, List<UUID>> entry : matchmakingQueues.entrySet()) {
                    String zoneId = entry.getKey();
                    List<UUID> queue = entry.getValue();
                    
                    if (queue.isEmpty()) continue;

                    Zone zone = plugin.getZoneManager().getZone(zoneId);
                    if (zone == null) continue;

                    // Send Action Bar Updates
                    for (UUID uuid : queue) {
                        Player p = Bukkit.getPlayer(uuid);
                        if (p != null) {
                            long secondsWaiting = (System.currentTimeMillis() - timeInQueue.get(uuid)) / 1000;
                            p.spigot().sendMessage(ChatMessageType.ACTION_BAR, new TextComponent(
                                net.bharatmc.ayush.bharatrtp.utils.ColorUtil.color("&eSearching for opponent... [&6⏱ &e" + secondsWaiting + "s]")
                            ));
                        }
                    }

                    // Check for Match (Pair of 2)
                    if (queue.size() >= 2) {
                        Player p1 = Bukkit.getPlayer(queue.get(0));
                        Player p2 = Bukkit.getPlayer(queue.get(1));
                        
                        queue.remove(0);
                        queue.remove(0);

                        if (p1 != null) timeInQueue.remove(p1.getUniqueId());
                        if (p2 != null) timeInQueue.remove(p2.getUniqueId());

                        if (p1 == null || p2 == null || !p1.isOnline() || !p2.isOnline()) {
                            if (p1 != null && p1.isOnline()) joinQueue(p1, zone); // re-queue
                            if (p2 != null && p2.isOnline()) joinQueue(p2, zone); // re-queue
                            continue;
                        }

                        // Match Found!
                        plugin.getMessageUtil().sendTitle(p1, "rtp-match-found-title");
                        plugin.getMessageUtil().sendTitle(p2, "rtp-match-found-title");
                        p1.playSound(p1.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 1f, 1f);
                        p2.playSound(p2.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 1f, 1f);

                        Location loc = plugin.getCacheManager().getCachedLocation(zone);
                        if (loc != null) {
                            plugin.getTeleportManager().executeTeleport(p1, loc, zone);
                            plugin.getTeleportManager().executeTeleport(p2, loc, zone);
                        } else {
                            World world = Bukkit.getWorld(zone.targetWorld());
                            LocationUtil.findSafeLocation(plugin, world, zone, 20).thenAccept(generatedLoc -> {
                                if (generatedLoc != null) {
                                    if (p1.isOnline()) plugin.getTeleportManager().executeTeleport(p1, generatedLoc, zone);
                                    if (p2.isOnline()) plugin.getTeleportManager().executeTeleport(p2, generatedLoc, zone);
                                } else {
                                    if (p1.isOnline()) p1.sendMessage("§cFailed to find a safe location.");
                                    if (p2.isOnline()) p2.sendMessage("§cFailed to find a safe location.");
                                }
                            });
                        }
                    } else if (queue.size() == 1) {
                        // Fallback & Automated Timeout (60 seconds)
                        Player p1 = Bukkit.getPlayer(queue.get(0));
                        if (p1 != null && p1.isOnline()) {
                            long secondsWaiting = (System.currentTimeMillis() - timeInQueue.get(p1.getUniqueId())) / 1000;
                            if (secondsWaiting >= 60) {
                                queue.remove(0);
                                timeInQueue.remove(p1.getUniqueId());
                                
                                plugin.getMessageUtil().sendTitle(p1, "rtp-solo-title");
                                p1.playSound(p1.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 1f, 1f);
                                
                                Location loc = plugin.getCacheManager().getCachedLocation(zone);
                                if (loc != null) {
                                    plugin.getTeleportManager().executeTeleport(p1, loc, zone);
                                } else {
                                    World world = Bukkit.getWorld(zone.targetWorld());
                                    LocationUtil.findSafeLocation(plugin, world, zone, 20).thenAccept(generatedLoc -> {
                                        if (generatedLoc != null && p1.isOnline()) {
                                            plugin.getTeleportManager().executeTeleport(p1, generatedLoc, zone);
                                        } else if (p1.isOnline()) {
                                            p1.sendMessage("§cFailed to find a safe location.");
                                        }
                                    });
                                }
                            }
                        }
                    }
                }
            }
        }.runTaskTimer(plugin, 20L, 20L); // Run every second
    }
}
