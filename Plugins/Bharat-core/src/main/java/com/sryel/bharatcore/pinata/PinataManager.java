package com.sryel.bharatcore.pinata;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.BCTask;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.SchedulerUtil;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.entity.Llama;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.locks.ReentrantLock;

public class PinataManager implements Listener {

    private final BharatCore plugin;
    private final PinataConfigManager configManager;
    private Llama activePinata = null;
    private BCTask locationBroadcastTask = null;
    private BCTask boundaryTask = null;

    // FSM State
    private int hitCounter = 0;
    private final ReentrantLock hitLock = new ReentrantLock();

    // Anti-Exploit Tracking
    private final Map<UUID, Long> lastHitTimes = new HashMap<>();
    private long lastVisualThrottle = 0;

    private final NamespacedKey questTypeKey;
    private final Map<String, ItemStack> cachedScrolls = new HashMap<>();

    public PinataManager(BharatCore plugin) {
        this.plugin = plugin;
        this.configManager = new PinataConfigManager(plugin);
        this.questTypeKey = new NamespacedKey(plugin, "quest_type");
        Bukkit.getPluginManager().registerEvents(this, plugin);

        precacheItems();
        startBoundaryCheck();
    }

    public PinataConfigManager getConfigManager() {
        return configManager;
    }

    private void startBoundaryCheck() {
        boundaryTask = SchedulerUtil.runGlobalTimer(() -> {
            if (activePinata == null || activePinata.isDead() || !configManager.isEnabled()) return;

            Location pos1 = configManager.getPos1();
            Location pos2 = configManager.getPos2();
            if (pos1 == null) return;

            int radius = configManager.getRadius();
            Location pinataLoc = activePinata.getLocation();

            boolean outOfBounds = false;
            if (radius > 0) {
                double distSq = Math.pow(pinataLoc.getX() - pos1.getX(), 2) + Math.pow(pinataLoc.getZ() - pos1.getZ(), 2);
                if (distSq > Math.pow(radius + 2, 2)) {
                    outOfBounds = true;
                }
            } else if (pos2 != null) {
                int minX = Math.min(pos1.getBlockX(), pos2.getBlockX()) - 2;
                int maxX = Math.max(pos1.getBlockX(), pos2.getBlockX()) + 2;
                int minZ = Math.min(pos1.getBlockZ(), pos2.getBlockZ()) - 2;
                int maxZ = Math.max(pos1.getBlockZ(), pos2.getBlockZ()) + 2;

                if (pinataLoc.getX() < minX || pinataLoc.getX() > maxX || pinataLoc.getZ() < minZ || pinataLoc.getZ() > maxZ) {
                    outOfBounds = true;
                }
            }

            if (outOfBounds) {
                Location safe = findSafeSpawn(pos1, pos2);
                activePinata.teleport(safe);
                activePinata.setVelocity(new org.bukkit.util.Vector(0, 0, 0));
            }
        }, 40L, 40L);
    }

    public void precacheItems() {
        cachedScrolls.clear();
        for (int i = 1; i <= 7; i++) {
            String tier = "tier" + i;
            String name = configManager.getScrollName(tier);
            List<String> quests = configManager.getQuests(tier);
            if (quests != null) {
                for (String q : quests) {
                    cachedScrolls.put(q, createQuestScroll(name, q, ChatColor.RESET));
                }
            }
        }
    }

    private ItemStack createQuestScroll(String displayName, String questId, ChatColor color) {
        ItemStack item = new ItemStack(Material.PAPER);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(displayName);
            List<String> lore = new ArrayList<>();
            lore.add(ChatColor.GRAY + "Right-Click to claim this quest!");
            lore.add(ChatColor.DARK_GRAY + "Quest ID: " + questId);
            meta.setLore(lore);
            meta.getPersistentDataContainer().set(questTypeKey, PersistentDataType.STRING, questId);
            item.setItemMeta(meta);
        }
        return item;
    }

    public void spawnPinata() {
        if (!configManager.isEnabled()) return;

        Location pos1 = configManager.getPos1();
        Location pos2 = configManager.getPos2();

        if (pos1 == null) {
            plugin.getLogger().warning("Cannot spawn Piñata: Arena bounds are not configured!");
            return;
        }

        despawnPinata();
        hitCounter = 0;

        Location spawnLoc = findSafeSpawn(pos1, pos2);

        activePinata = spawnLoc.getWorld().spawn(spawnLoc, Llama.class, org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason.CUSTOM, llama -> {
            llama.setCustomName(configManager.getPinataName());
            llama.setCustomNameVisible(true);
            llama.setRemoveWhenFarAway(false);
            llama.setGlowing(true);
            llama.setPersistent(true);
        });

        String broadcast = configManager.getSpawnBroadcastMessage();
        if (broadcast != null && !broadcast.isEmpty()) {
            Bukkit.broadcastMessage(broadcast);
        }

        if (locationBroadcastTask != null) {
            locationBroadcastTask.cancel();
        }
        locationBroadcastTask = SchedulerUtil.runGlobalTimer(() -> {
            if (activePinata == null || activePinata.isDead()) {
                if (locationBroadcastTask != null) {
                    locationBroadcastTask.cancel();
                    locationBroadcastTask = null;
                }
                return;
            }
            Location loc = activePinata.getLocation();
            Bukkit.broadcastMessage("§d[Piñata] §fThe Party Piñata is at §e" + loc.getBlockX() + ", " + loc.getBlockY() + ", " + loc.getBlockZ() + " §fin " + loc.getWorld().getName() + "!");
        }, 600L, 600L);
    }

    public void despawnPinata() {
        if (locationBroadcastTask != null) {
            locationBroadcastTask.cancel();
            locationBroadcastTask = null;
        }
        if (activePinata != null && !activePinata.isDead()) {
            activePinata.remove();
            activePinata = null;
        }
    }

    private Location findSafeSpawn(Location pos1, Location pos2) {
        int radius = configManager.getRadius();
        org.bukkit.World world = pos1.getWorld();

        int minX, maxX, minY, maxY, minZ, maxZ;
        if (radius > 0) {
            minX = pos1.getBlockX() - radius;
            maxX = pos1.getBlockX() + radius;
            minZ = pos1.getBlockZ() - radius;
            maxZ = pos1.getBlockZ() + radius;
            minY = Math.max(world.getMinHeight(), pos1.getBlockY() - 30);
            maxY = Math.min(world.getMaxHeight(), pos1.getBlockY() + 30);
        } else {
            minX = Math.min(pos1.getBlockX(), pos2 != null ? pos2.getBlockX() : pos1.getBlockX());
            maxX = Math.max(pos1.getBlockX(), pos2 != null ? pos2.getBlockX() : pos1.getBlockX());
            minY = Math.min(pos1.getBlockY(), pos2 != null ? pos2.getBlockY() : pos1.getBlockY());
            maxY = Math.max(pos1.getBlockY(), pos2 != null ? pos2.getBlockY() : pos1.getBlockY());
            minZ = Math.min(pos1.getBlockZ(), pos2 != null ? pos2.getBlockZ() : pos1.getBlockZ());
            maxZ = Math.max(pos1.getBlockZ(), pos2 != null ? pos2.getBlockZ() : pos1.getBlockZ());
        }

        for (int attempt = 0; attempt < 50; attempt++) {
            int rx = ThreadLocalRandom.current().nextInt(minX, maxX + 1);
            int rz = ThreadLocalRandom.current().nextInt(minZ, maxZ + 1);

            for (int y = maxY; y >= minY; y--) {
                if (!world.getBlockAt(rx, y, rz).getType().isSolid()) continue;
                return new Location(world, rx + 0.5, y + 1.0, rz + 0.5);
            }
        }
        return pos1.clone().add(0, 1, 0);
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPinataDamage(EntityDamageByEntityEvent event) {
        if (activePinata == null || !event.getEntity().getUniqueId().equals(activePinata.getUniqueId())) return;

        event.setDamage(0);
        event.setCancelled(false);

        Player attacker = null;
        if (event.getDamager() instanceof Player) {
            attacker = (Player) event.getDamager();
        } else if (event.getDamager() instanceof org.bukkit.entity.Projectile proj && proj.getShooter() instanceof Player) {
            attacker = (Player) proj.getShooter();
        }

        if (attacker == null) return;

        // Anti-cps throttle
        long last = lastHitTimes.getOrDefault(attacker.getUniqueId(), 0L);
        if (System.currentTimeMillis() - last < 250) {
            return;
        }
        lastHitTimes.put(attacker.getUniqueId(), System.currentTimeMillis());

        hitLock.lock();
        try {
            hitCounter++;
            int maxHits = configManager.getMaxHits();
            activePinata.setCustomName(configManager.getPinataName() + " §7[" + hitCounter + "/" + maxHits + "]");

            giveLoot(attacker);

            if (hitCounter >= maxHits) {
                Bukkit.broadcastMessage(configManager.getDeathBroadcastMessage(attacker.getName()));
                despawnPinata();
            }
        } finally {
            hitLock.unlock();
        }
    }

    private void giveLoot(Player attacker) {
        int roll = ThreadLocalRandom.current().nextInt(100);
        if (roll < configManager.getLootChance("empty")) return;

        // Give Cash
        int cashChance = configManager.getLootChance("cash");
        if (roll < cashChance) {
            int cash = ThreadLocalRandom.current().nextInt(configManager.getLootCashMin(), configManager.getLootCashMax() + 1);
            if (plugin.getEconomyManager() != null) {
                plugin.getEconomyManager().deposit(attacker.getUniqueId(), cash);
                CC.send(attacker, "<green>+ ₹" + cash + " from Party Piñata!");
            }
            return;
        }

        // Give Shards
        List<Integer> shards = configManager.getLootShardsAmounts();
        if (!shards.isEmpty() && plugin.getShardsManager() != null) {
            int amount = shards.get(ThreadLocalRandom.current().nextInt(shards.size()));
            plugin.getShardsManager().addShards(attacker.getUniqueId(), amount);
            CC.send(attacker, "<aqua>+ " + amount + " Shards from Party Piñata!");
        }
    }

    @EventHandler
    public void onQuestScrollAndWandUse(PlayerInteractEvent event) {
        if (!event.getAction().name().contains("RIGHT") && !event.getAction().name().contains("LEFT")) return;

        ItemStack item = event.getItem();
        if (item == null || !item.hasItemMeta()) return;

        // Wand setup check
        if (item.getType() == Material.BLAZE_ROD && item.hasItemMeta() && "§d§lPiñata Setup Wand".equals(item.getItemMeta().getDisplayName())) {
            event.setCancelled(true);
            org.bukkit.block.Block clicked = event.getClickedBlock();
            if (clicked != null) {
                if (event.getAction().name().contains("LEFT")) {
                    configManager.setPos1(clicked.getLocation());
                    CC.send(event.getPlayer(), "<green>Piñata Arena Pos1 (Center) set to " + clicked.getX() + ", " + clicked.getY() + ", " + clicked.getZ());
                } else if (event.getAction().name().contains("RIGHT")) {
                    configManager.setPos2(clicked.getLocation());
                    CC.send(event.getPlayer(), "<green>Piñata Arena Pos2 set to " + clicked.getX() + ", " + clicked.getY() + ", " + clicked.getZ());
                }
            } else {
                if (event.getAction().name().contains("LEFT")) {
                    configManager.setPos1(event.getPlayer().getLocation());
                    CC.send(event.getPlayer(), "<green>Piñata Arena Pos1 (Center) set to your location.");
                } else if (event.getAction().name().contains("RIGHT")) {
                    configManager.setPos2(event.getPlayer().getLocation());
                    CC.send(event.getPlayer(), "<green>Piñata Arena Pos2 set to your location.");
                }
            }
            return;
        }

        if (!event.getAction().name().contains("RIGHT")) return;
        String questId = item.getItemMeta().getPersistentDataContainer().get(questTypeKey, PersistentDataType.STRING);
        if (questId != null) {
            Player p = event.getPlayer();
            item.setAmount(item.getAmount() - 1);
            p.performCommand("quests start " + questId);
            CC.send(p, "<green>You have started the " + questId + " quest!");
            event.setCancelled(true);
        }
    }

    public void cleanup() {
        despawnPinata();
        if (boundaryTask != null) boundaryTask.cancel();
        if (locationBroadcastTask != null) locationBroadcastTask.cancel();
    }
}
