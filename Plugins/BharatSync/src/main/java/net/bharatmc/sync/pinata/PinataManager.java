package net.bharatmc.sync.pinata;

import net.bharatmc.sync.BharatSync;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.entity.EntityType;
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
import org.bukkit.util.Vector;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.locks.ReentrantLock;

public class PinataManager implements Listener {

    private final BharatSync plugin;
    private final PinataConfigManager configManager;
    private Llama activePinata = null;
    private com.tcoded.folialib.wrapper.task.WrappedTask locationBroadcastTask = null;
    
    // FSM State
    private int hitCounter = 0;
    private final ReentrantLock hitLock = new ReentrantLock();

    // Anti-Exploit Tracking
    private final Map<UUID, Long> lastHitTimes = new HashMap<>();
    private long lastVisualThrottle = 0;
    
    private final NamespacedKey questTypeKey;

    public PinataManager(BharatSync plugin) {
        this.plugin = plugin;
        this.configManager = new PinataConfigManager(plugin);
        this.questTypeKey = new NamespacedKey(plugin, "quest_type");
        Bukkit.getPluginManager().registerEvents(this, plugin);
        
        precacheItems();
        startBoundaryCheck();
    }
    
    private void startBoundaryCheck() {
        plugin.getFoliaLib().getImpl().runTimer(() -> {
            if (activePinata == null || activePinata.isDead() || !configManager.isEnabled()) return;
            
            Location pos1 = configManager.getPos1();
            Location pos2 = configManager.getPos2();
            if (pos1 == null || pos2 == null) return;
            
            Location loc = activePinata.getLocation();
            int minX = Math.min(pos1.getBlockX(), pos2.getBlockX());
            int maxX = Math.max(pos1.getBlockX(), pos2.getBlockX());
            int minY = Math.min(pos1.getBlockY(), pos2.getBlockY());
            int maxY = Math.max(pos1.getBlockY(), pos2.getBlockY());
            int minZ = Math.min(pos1.getBlockZ(), pos2.getBlockZ());
            int maxZ = Math.max(pos1.getBlockZ(), pos2.getBlockZ());
            
            // Expand slightly to avoid getting stuck exactly on the edge
            if (loc.getX() < minX - 1 || loc.getX() > maxX + 1 || loc.getZ() < minZ - 1 || loc.getZ() > maxZ + 1) {
                // Teleport back to center
                int centerX = (minX + maxX) / 2;
                int centerZ = (minZ + maxZ) / 2;
                
                // Teleport back to center using safe spawn
                Location centerLoc = findSafeSpawn(pos1, pos2);
                activePinata.teleport(centerLoc);
            }
        }, 20L, 20L); // Check every second
    }

    private final Map<String, ItemStack> cachedScrolls = new HashMap<>();

    public PinataConfigManager getConfigManager() {
        return configManager;
    }

    private void precacheItems() {
        cachedScrolls.clear();
        for (int i = 1; i <= 7; i++) {
            String tier = "tier" + i;
            List<String> quests = configManager.getQuests(tier);
            if (quests != null) {
                String name = configManager.getScrollName(tier);
                for (String qId : quests) {
                    cachedScrolls.put(qId, createQuestScroll(name, qId, ChatColor.RESET));
                }
            }
        }
    }

    private ItemStack createQuestScroll(String name, String typeId, ChatColor color) {
        ItemStack item = new ItemStack(Material.PAPER);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(color + "" + ChatColor.BOLD + name);
            List<String> lore = new ArrayList<>();
            lore.add(ChatColor.GRAY + "Right-click to accept this quest!");
            lore.add(ChatColor.GRAY + "Complete tasks to earn the key.");
            meta.setLore(lore);
            meta.getPersistentDataContainer().set(questTypeKey, PersistentDataType.STRING, typeId);
            item.setItemMeta(meta);
        }
        return item;
    }

    public void spawnPinata() {
        if (!configManager.isEnabled()) {
            return;
        }

        Location pos1 = configManager.getPos1();
        Location pos2 = configManager.getPos2();
        
        if (pos1 == null || pos2 == null) {
            plugin.getLogger().severe("Piñata arena pos1 or pos2 not set!");
            return;
        }
        
        if (!pos1.getWorld().getName().equals(pos2.getWorld().getName())) {
            plugin.getLogger().severe("Piñata arena pos1 and pos2 must be in the same world!");
            return;
        }

        despawnPinata();
        hitCounter = 0;
        
        Location spawnLoc = findSafeSpawn(pos1, pos2);
        
        activePinata = spawnLoc.getWorld().spawn(spawnLoc, Llama.class, org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason.COMMAND, true, llama -> {
            llama.setCustomName(configManager.getPinataName());
            llama.setCustomNameVisible(true);
            llama.setRemoveWhenFarAway(false);
            llama.setGlowing(true); // Make it glow so it's easier to find
            llama.setPersistent(true); // Prevent ClearLag from removing it
        });
        
        if (activePinata != null) {
            activePinata.setHealth(activePinata.getAttribute(org.bukkit.attribute.Attribute.GENERIC_MAX_HEALTH).getBaseValue());
        }
        
        plugin.getLogger().info("Piñata spawned at: " + spawnLoc.getBlockX() + ", " + spawnLoc.getBlockY() + ", " + spawnLoc.getBlockZ() + " in world " + spawnLoc.getWorld().getName());

        plugin.getFoliaLib().getImpl().runLater(() -> {
            if (activePinata == null || !activePinata.isValid() || activePinata.isDead()) {
                plugin.getLogger().severe("Piñata was instantly removed or died after spawning! Check WorldGuard mob-spawning deny flags or ClearLag!");
            }
        }, 1L);

        
        String broadcast = configManager.getSpawnBroadcastMessage();
        if (broadcast != null && !broadcast.isEmpty()) {
            Bukkit.broadcastMessage(broadcast);
        }
        
        if (locationBroadcastTask != null) {
            locationBroadcastTask.cancel();
        }
        locationBroadcastTask = plugin.getFoliaLib().getImpl().runTimer(() -> {
            if (activePinata == null || activePinata.isDead()) {
                if (locationBroadcastTask != null) {
                    locationBroadcastTask.cancel();
                    locationBroadcastTask = null;
                }
                return;
            }
            Location loc = activePinata.getLocation();
            Bukkit.broadcastMessage("§d[Piñata] §fThe Party Piñata is currently at §e" + loc.getBlockX() + ", " + loc.getBlockY() + ", " + loc.getBlockZ() + " §fin " + loc.getWorld().getName() + "!");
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
            minY = Math.max(0, pos1.getBlockY() - 30);
            maxY = Math.min(world.getMaxHeight(), pos1.getBlockY() + 30);
        } else {
            minX = Math.min(pos1.getBlockX(), pos2.getBlockX());
            maxX = Math.max(pos1.getBlockX(), pos2.getBlockX());
            minY = Math.min(pos1.getBlockY(), pos2.getBlockY());
            maxY = Math.max(pos1.getBlockY(), pos2.getBlockY());
            minZ = Math.min(pos1.getBlockZ(), pos2.getBlockZ());
            maxZ = Math.max(pos1.getBlockZ(), pos2.getBlockZ());
        }

        for (int attempt = 0; attempt < 50; attempt++) {
            int rx = ThreadLocalRandom.current().nextInt(minX, maxX + 1);
            int rz = ThreadLocalRandom.current().nextInt(minZ, maxZ + 1);
            
            // If using radius, ensure it is actually within the circular radius, not just square
            if (radius > 0) {
                double dist = Math.pow(rx - pos1.getBlockX(), 2) + Math.pow(rz - pos1.getBlockZ(), 2);
                if (dist > radius * radius) {
                    continue; // Out of circular bounds
                }
            }

            for (int y = maxY; y >= minY; y--) {
                if (!world.getBlockAt(rx, y, rz).getType().isSolid()) continue;

                boolean isFlat = true;
                int validNeighbors = 0;

                // Check a 3x3 grid around the potential spawn block
                for (int dx = -1; dx <= 1; dx++) {
                    for (int dz = -1; dz <= 1; dz++) {
                        if (dx == 0 && dz == 0) continue;
                        
                        org.bukkit.block.Block neighbor = world.getBlockAt(rx + dx, y, rz + dz);
                        org.bukkit.block.Block neighborAbove1 = world.getBlockAt(rx + dx, y + 1, rz + dz);
                        org.bukkit.block.Block neighborAbove2 = world.getBlockAt(rx + dx, y + 2, rz + dz);
                        org.bukkit.block.Block neighborBelow = world.getBlockAt(rx + dx, y - 1, rz + dz);

                        // If the adjacent blocks go up 2 or more blocks, it's too steep (like stairs)
                        if (neighbor.getType().isSolid() && neighborAbove1.getType().isSolid() && neighborAbove2.getType().isSolid()) {
                            isFlat = false;
                        } else if (neighbor.getType().isSolid() || neighborBelow.getType().isSolid() || neighborAbove1.getType().isSolid()) {
                            // If the block is at Y, Y-1 or Y+1, it's a valid connected surface
                            validNeighbors++;
                        }
                    }
                }

                // Need space for Llama height
                boolean spaceAbove = !world.getBlockAt(rx, y + 1, rz).getType().isSolid() && 
                                     !world.getBlockAt(rx, y + 2, rz).getType().isSolid();

                // If it is flat, has at least 5 surrounding blocks forming an island/surface, and has space above
                if (isFlat && validNeighbors >= 5 && spaceAbove) {
                    return new Location(world, rx + 0.5, y + 1.0, rz + 0.5);
                }
            }
        }

        // Fallback: Just return the center
        int cx = (minX + maxX) / 2;
        int cz = (minZ + maxZ) / 2;
        int spawnY = minY;
        for (int y = maxY; y >= minY; y--) {
            if (world.getBlockAt(cx, y, cz).getType().isSolid()) {
                spawnY = y;
                break;
            }
        }
        return new Location(world, cx + 0.5, spawnY + 1.0, cz + 0.5);
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPinataDamage(EntityDamageByEntityEvent event) {
        if (activePinata == null || !event.getEntity().equals(activePinata)) return;
        
        // Melee Exclusivity: Drop projectile packets
        if (!(event.getDamager() instanceof Player)) {
            event.setCancelled(true);
            return;
        }

        Player attacker = (Player) event.getDamager();
        
        // Lock for Synchronized i-frame override handling
        if (!hitLock.tryLock()) {
            event.setCancelled(true);
            return;
        }
        
        try {
            // Auto-clicker defense latency check
            long now = System.currentTimeMillis();
            long lastHit = lastHitTimes.getOrDefault(attacker.getUniqueId(), 0L);
            if (now - lastHit < 150) { // Below human possible threshold or spam
                event.setCancelled(true);
                return;
            }
            lastHitTimes.put(attacker.getUniqueId(), now);

            // i-frame Override
            activePinata.setNoDamageTicks(0);
            
            // Arena Voiding (Randomized custom velocity vector)
            Vector pushback = attacker.getLocation().getDirection().multiply(-0.5).setY(0.3);
            // Add randomization every few hits to break macro patterns
            if (ThreadLocalRandom.current().nextInt(100) < 30) {
                pushback.add(new Vector(
                    (ThreadLocalRandom.current().nextDouble() - 0.5) * 0.5,
                    0,
                    (ThreadLocalRandom.current().nextDouble() - 0.5) * 0.5
                ));
            }
            attacker.setVelocity(pushback);
            
            event.setDamage(0); // Set real damage to 0 so it doesn't die normally
            
            processHit(attacker);
            
        } finally {
            hitLock.unlock();
        }
    }

    private void processHit(Player attacker) {
        hitCounter++;
        
        if (hitCounter >= configManager.getMaxHits()) {
            // Death logic
            String deathMsg = configManager.getDeathBroadcastMessage(attacker.getName());
            if (deathMsg != null && !deathMsg.isEmpty()) {
                Bukkit.broadcastMessage(deathMsg);
            }
            despawnPinata();
            
            attacker.getWorld().spawnParticle(org.bukkit.Particle.EXPLOSION_EMITTER, attacker.getLocation(), 1);
            attacker.getWorld().playSound(attacker.getLocation(), Sound.ENTITY_GENERIC_EXPLODE, 1.0f, 1.0f);
            return;
        }

        // Loot logic
        int roll = ThreadLocalRandom.current().nextInt(100);
        int emptyChance = configManager.getLootChance("empty");
        int cashChance = configManager.getLootChance("cash");
        int shardsChance = configManager.getLootChance("shards");
        int coinsChance = configManager.getLootChance("coins");

        if (roll < emptyChance) {
            // Empty
        } else if (roll < emptyChance + cashChance) {
            int min = configManager.getLootCashMin();
            int max = configManager.getLootCashMax();
            int cash = ThreadLocalRandom.current().nextInt(min, max + 1);
            giveCash(attacker, cash);
            attacker.sendMessage(ChatColor.GREEN + "+ $" + cash);
        } else if (roll < emptyChance + cashChance + shardsChance) {
            List<Integer> amounts = configManager.getLootShardsAmounts();
            if (amounts != null && !amounts.isEmpty()) {
                int shards = amounts.get(ThreadLocalRandom.current().nextInt(amounts.size()));
                giveShards(attacker, shards);
                attacker.sendMessage(ChatColor.AQUA + "+ " + shards + " Shards");
            }
        } else if (roll < emptyChance + cashChance + shardsChance + coinsChance) {
            List<Integer> amounts = configManager.getLootCoinsAmounts();
            if (amounts != null && !amounts.isEmpty()) {
                int coins = amounts.get(ThreadLocalRandom.current().nextInt(amounts.size()));
                giveCoins(attacker, coins);
                attacker.sendMessage(ChatColor.GOLD + "+ " + coins + " BMC Coins");
            }
        } else {
            // Quest Scroll
            int state = ThreadLocalRandom.current().nextInt(1, 8); // 1 to 7
            String tier = "tier" + state;
            ItemStack reward = null;
            List<String> quests = configManager.getQuests(tier);
            if (quests != null && !quests.isEmpty()) {
                String qId = quests.get(ThreadLocalRandom.current().nextInt(quests.size()));
                ItemStack cached = cachedScrolls.get(qId);
                if (cached != null) {
                    reward = cached.clone();
                } else {
                    String name = configManager.getScrollName(tier);
                    reward = createQuestScroll(name, qId, ChatColor.RESET);
                }
            }
            if (reward != null) {
                injectReward(attacker, reward);
                attacker.sendMessage(ChatColor.LIGHT_PURPLE + "You found a Quest Scroll!");
            }
        }

        // Visual Throttling
        long now = System.currentTimeMillis();
        if (now - lastVisualThrottle > 200) {
            try {
                Sound sound = Sound.valueOf(configManager.getHitSound().toUpperCase());
                attacker.getWorld().playSound(activePinata.getLocation(), sound, configManager.getHitVolume(), configManager.getHitPitch());
            } catch (Exception e) {
                // Fallback
                attacker.getWorld().playSound(activePinata.getLocation(), Sound.ENTITY_LLAMA_SPIT, 1.0f, 1.5f);
            }
            lastVisualThrottle = now;
        }
    }

    private void giveCash(Player player, double amount) {
        try {
            org.bukkit.plugin.Plugin core = Bukkit.getPluginManager().getPlugin("Bharatcore");
            if (core != null) {
                Object ecoManager = core.getClass().getMethod("getEconomyManager").invoke(core);
                ecoManager.getClass().getMethod("deposit", java.util.UUID.class, double.class).invoke(ecoManager, player.getUniqueId(), amount);
            } else {
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "eco give " + player.getName() + " " + amount);
            }
        } catch (Exception e) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "eco give " + player.getName() + " " + amount);
        }
    }

    private void giveShards(Player player, double amount) {
        try {
            org.bukkit.plugin.Plugin core = Bukkit.getPluginManager().getPlugin("Bharatcore");
            if (core != null) {
                Object shardsManager = core.getClass().getMethod("getShardsManager").invoke(core);
                shardsManager.getClass().getMethod("addShards", java.util.UUID.class, double.class).invoke(shardsManager, player.getUniqueId(), amount);
            } else {
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "shards give " + player.getName() + " " + amount);
            }
        } catch (Exception e) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "shards give " + player.getName() + " " + amount);
        }
    }

    private void giveCoins(Player player, int amount) {
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "points give " + player.getName() + " " + amount);
    }

    private void injectReward(Player player, ItemStack reward) {
        HashMap<Integer, ItemStack> leftover = player.getInventory().addItem(reward);
        if (!leftover.isEmpty()) {
            player.sendMessage(ChatColor.RED + "Your inventory was full! Quest scroll sent to stash (or dropped).");
            player.getWorld().dropItem(player.getLocation(), reward);
        }
    }
    
    @EventHandler
    public void onQuestScrollUse(PlayerInteractEvent event) {
        if (!event.getAction().name().contains("RIGHT")) return;
        
        ItemStack item = event.getItem();
        if (item == null || !item.hasItemMeta()) return;
        
        // Wand setup check
        if (item.getType() == Material.BLAZE_ROD && item.hasItemMeta() && item.getItemMeta().getDisplayName().equals("§d§lPiñata Setup Wand")) {
            event.setCancelled(true);
            org.bukkit.block.Block clicked = event.getClickedBlock();
            if (clicked != null) {
                if (event.getAction().name().contains("LEFT")) {
                    configManager.setPos1(clicked.getLocation());
                    event.getPlayer().sendMessage("§aPiñata Arena Pos1 (Center) set to " + clicked.getX() + ", " + clicked.getY() + ", " + clicked.getZ());
                } else if (event.getAction().name().contains("RIGHT")) {
                    configManager.setPos2(clicked.getLocation());
                    event.getPlayer().sendMessage("§aPiñata Arena Pos2 set to " + clicked.getX() + ", " + clicked.getY() + ", " + clicked.getZ());
                }
            } else {
                if (event.getAction().name().contains("LEFT")) {
                    configManager.setPos1(event.getPlayer().getLocation());
                    event.getPlayer().sendMessage("§aPiñata Arena Pos1 (Center) set to your location.");
                } else if (event.getAction().name().contains("RIGHT")) {
                    configManager.setPos2(event.getPlayer().getLocation());
                    event.getPlayer().sendMessage("§aPiñata Arena Pos2 set to your location.");
                }
            }
            return;
        }
        
        String questId = item.getItemMeta().getPersistentDataContainer().get(questTypeKey, PersistentDataType.STRING);
        if (questId != null) {
            Player p = event.getPlayer();
            item.setAmount(item.getAmount() - 1);
            // Run quests command as the player
            p.performCommand("quests start " + questId);
            p.sendMessage(ChatColor.GREEN + "You have started the " + questId + " quest!");
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onPinataForceSpawn(org.bukkit.event.entity.CreatureSpawnEvent event) {
        if (event.getEntity() instanceof Llama && event.isCancelled()) {
            String name = event.getEntity().getCustomName();
            if (name != null && name.equals(configManager.getPinataName())) {
                event.setCancelled(false); // Force allow it to spawn even if WorldGuard blocked it
            }
        }
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerQuit(org.bukkit.event.player.PlayerQuitEvent event) {
        lastHitTimes.remove(event.getPlayer().getUniqueId());
    }
}

