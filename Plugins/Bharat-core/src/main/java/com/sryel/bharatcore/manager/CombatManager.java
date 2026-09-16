package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.BCTask;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.SchedulerUtil;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class CombatManager {

    private final BharatCore plugin;
    // Map of Player -> (Map of Enemy -> ExpiryTime)
    private final Map<UUID, Map<UUID, Long>> activeFights = new ConcurrentHashMap<>();
    private final Map<UUID, java.util.Set<org.bukkit.Location>> fakeBlocks = new ConcurrentHashMap<>();
    
    private final int combatDurationSeconds;
    private final java.util.Set<String> whitelistedCommands = new java.util.HashSet<>();
    private BCTask combatTask;

    // Restrictions
    private boolean disableElytra;
    private boolean disableElytraFireworks;
    private boolean disableEnderPearls;
    private boolean disableTrident;
    private boolean disableWindCharge;
    private boolean disableChorusFruit;
    private final java.util.Set<org.bukkit.Material> blockedItems = new java.util.HashSet<>();

    // Messages
    private String msgElytraDisabled;
    private String msgElytraFireworksDisabled;
    private String msgEnderPearlDisabled;
    private String msgTridentDisabled;
    private String msgWindChargeDisabled;
    private String msgChorusFruitDisabled;
    private String msgItemBlocked;

    public CombatManager(BharatCore plugin) {
        this.plugin = plugin;
        this.combatDurationSeconds = plugin.getConfig().getInt("combat.combat-duration", 15);
        loadConfig();
        startTask();
    }

    public void reload() {
        loadConfig();
    }

    private void loadConfig() {
        this.whitelistedCommands.clear();
        java.util.List<String> whitelist = plugin.getConfig().getStringList("combat.whitelisted-commands");
        if (whitelist == null || whitelist.isEmpty()) {
            this.whitelistedCommands.addAll(java.util.Arrays.asList("/msg", "/r", "/reply", "/m", "/w", "/tell"));
        } else {
            this.whitelistedCommands.addAll(whitelist);
        }

        this.disableElytra = plugin.getConfig().getBoolean("combat.restrictions.disable-elytra", false);
        this.disableElytraFireworks = plugin.getConfig().getBoolean("combat.restrictions.disable-elytra-fireworks", false);
        this.disableEnderPearls = plugin.getConfig().getBoolean("combat.restrictions.disable-ender-pearls", false);
        this.disableTrident = plugin.getConfig().getBoolean("combat.restrictions.disable-trident", false);
        this.disableWindCharge = plugin.getConfig().getBoolean("combat.restrictions.disable-wind-charge", false);
        this.disableChorusFruit = plugin.getConfig().getBoolean("combat.restrictions.disable-chorus-fruit", false);

        this.blockedItems.clear();
        for (String itemName : plugin.getConfig().getStringList("combat.restrictions.blocked-items")) {
            try {
                org.bukkit.Material mat = org.bukkit.Material.matchMaterial(itemName.trim().toUpperCase());
                if (mat != null) {
                    this.blockedItems.add(mat);
                }
            } catch (Exception ignored) {}
        }

        this.msgElytraDisabled = plugin.getConfig().getString("combat.messages.elytra-disabled", "<error>You cannot use an Elytra while in combat!");
        this.msgElytraFireworksDisabled = plugin.getConfig().getString("combat.messages.elytra-fireworks-disabled", "<error>You cannot use fireworks while gliding in combat!");
        this.msgEnderPearlDisabled = plugin.getConfig().getString("combat.messages.ender-pearl-disabled", "<error>You cannot use Ender Pearls while in combat!");
        this.msgTridentDisabled = plugin.getConfig().getString("combat.messages.trident-disabled", "<error>You cannot use a Trident while in combat!");
        this.msgWindChargeDisabled = plugin.getConfig().getString("combat.messages.wind-charge-disabled", "<error>You cannot use Wind Charges while in combat!");
        this.msgChorusFruitDisabled = plugin.getConfig().getString("combat.messages.chorus-fruit-disabled", "<error>You cannot eat Chorus Fruit while in combat!");
        this.msgItemBlocked = plugin.getConfig().getString("combat.messages.item-blocked", "<error>You cannot use this item while in combat!");
    }

    public void shutdown() {
        if (combatTask != null) {
            combatTask.cancel();
        }
        activeFights.clear();
    }

    private void startTask() {
        combatTask = SchedulerUtil.runGlobalTimer(() -> {
            long now = System.currentTimeMillis();
            
            Iterator<Map.Entry<UUID, Map<UUID, Long>>> it = activeFights.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<UUID, Map<UUID, Long>> entry = it.next();
                UUID uuid = entry.getKey();
                Map<UUID, Long> enemies = entry.getValue();
                
                // Remove expired enemies
                enemies.entrySet().removeIf(e -> now >= e.getValue());
                
                Player p = Bukkit.getPlayer(uuid);
                if (p != null && p.isOnline()) {
                    if (enemies.isEmpty()) {
                        it.remove();
                        CC.sendActionBar(p, "<success>✔ COMBAT ENDED");
                        p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0f, 1.0f);
                        clearFakeBlocks(p);
                    } else {
                        long maxLeft = 0;
                        for (long expiry : enemies.values()) {
                            long left = (expiry - now) / 1000L;
                            if (left > maxLeft) maxLeft = left;
                        }
                        CC.sendActionBar(p, "<dark_red>COMBAT <error>LOG <gray>| <warning>" + maxLeft + "s remaining <dark_gray>(<error>No Safe Zone!<dark_gray>)");
                    }
                } else if (enemies.isEmpty()) {
                    it.remove();
                }
            }
        }, 20L, 20L); // Check every second
    }

    public void tag(Player attacker, Player victim) {
        long expiry = System.currentTimeMillis() + (combatDurationSeconds * 1000L);
        
        if (!attacker.hasPermission("bharatcore.combat.bypass")) {
            Map<UUID, Long> attackerEnemies = activeFights.computeIfAbsent(attacker.getUniqueId(), k -> new ConcurrentHashMap<>());
            if (attackerEnemies.isEmpty()) {
                attacker.playSound(attacker.getLocation(), Sound.ENTITY_IRON_GOLEM_HURT, 1.0f, 0.8f);
            }
            attackerEnemies.put(victim.getUniqueId(), expiry);
            if (disableElytra && attacker.isGliding()) {
                attacker.setGliding(false);
                CC.send(attacker, msgElytraDisabled);
            }
        }

        if (!victim.hasPermission("bharatcore.combat.bypass")) {
            Map<UUID, Long> victimEnemies = activeFights.computeIfAbsent(victim.getUniqueId(), k -> new ConcurrentHashMap<>());
            if (victimEnemies.isEmpty()) {
                victim.playSound(victim.getLocation(), Sound.ENTITY_IRON_GOLEM_HURT, 1.0f, 0.8f);
            }
            victimEnemies.put(attacker.getUniqueId(), expiry);
            if (disableElytra && victim.isGliding()) {
                victim.setGliding(false);
                CC.send(victim, msgElytraDisabled);
            }
        }
    }

    // Call this only when forced to end all combat for this player (e.g. death or combat log)
    public void untagGlobally(Player player) {
        UUID dyingUuid = player.getUniqueId();
        
        // Remove the dying player completely
        activeFights.remove(dyingUuid);
        
        // For every other player, remove the dying player from their active fights
        Iterator<Map.Entry<UUID, Map<UUID, Long>>> it = activeFights.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<UUID, Map<UUID, Long>> entry = it.next();
            UUID otherUuid = entry.getKey();
            Map<UUID, Long> enemies = entry.getValue();
            
            if (enemies.remove(dyingUuid) != null) {
                // If this made their enemy list empty, they are now out of combat!
                if (enemies.isEmpty()) {
                    it.remove();
                    Player other = Bukkit.getPlayer(otherUuid);
                    if (other != null && other.isOnline()) {
                        CC.sendActionBar(other, "<success>✔ COMBAT ENDED");
                        other.playSound(other.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0f, 1.0f);
                        clearFakeBlocks(other);
                    }
                }
            }
        }
    }

    public void untag(UUID uuid) {
        activeFights.remove(uuid);
    }

    public boolean isInCombat(UUID uuid) {
        Map<UUID, Long> enemies = activeFights.get(uuid);
        return enemies != null && !enemies.isEmpty();
    }

    public long getRemainingSeconds(UUID uuid) {
        Map<UUID, Long> enemies = activeFights.get(uuid);
        if (enemies == null || enemies.isEmpty()) return 0;
        
        long maxLeft = 0;
        long now = System.currentTimeMillis();
        for (long expiry : enemies.values()) {
            long left = (expiry - now) / 1000L;
            if (left > maxLeft) maxLeft = left;
        }
        return maxLeft;
    }

    public boolean isCommandWhitelisted(String cmd) {
        return whitelistedCommands.contains(cmd.toLowerCase());
    }

    public void addFakeBlock(UUID uuid, org.bukkit.Location loc) {
        fakeBlocks.computeIfAbsent(uuid, k -> ConcurrentHashMap.newKeySet()).add(loc);
    }
    
    public void clearFakeBlocks(Player player) {
        java.util.Set<org.bukkit.Location> blocks = fakeBlocks.remove(player.getUniqueId());
        if (blocks != null && !blocks.isEmpty()) {
            org.bukkit.block.data.BlockData air = org.bukkit.Material.AIR.createBlockData();
            for (org.bukkit.Location loc : blocks) {
                player.sendBlockChange(loc, air);
            }
        }
    }

    public void updateFakeBlocks(Player player, java.util.Set<org.bukkit.Location> newBlocks) {
        java.util.Set<org.bukkit.Location> currentBlocks = fakeBlocks.getOrDefault(player.getUniqueId(), java.util.Collections.emptySet());
        
        org.bukkit.block.data.BlockData air = org.bukkit.Material.AIR.createBlockData();
        org.bukkit.block.data.BlockData redGlass = org.bukkit.Material.RED_STAINED_GLASS.createBlockData();
        
        // Remove blocks that are no longer in newBlocks
        for (org.bukkit.Location loc : currentBlocks) {
            if (!newBlocks.contains(loc)) {
                player.sendBlockChange(loc, air);
            }
        }
        
        // Add blocks that are in newBlocks but not in currentBlocks
        java.util.Set<org.bukkit.Location> toStore = ConcurrentHashMap.newKeySet();
        for (org.bukkit.Location loc : newBlocks) {
            if (!currentBlocks.contains(loc)) {
                player.sendBlockChange(loc, redGlass);
            }
            toStore.add(loc);
        }
        
        if (toStore.isEmpty()) {
            fakeBlocks.remove(player.getUniqueId());
        } else {
            fakeBlocks.put(player.getUniqueId(), toStore);
        }
    }

    public boolean isDisableElytra() {
        return disableElytra;
    }

    public boolean isDisableElytraFireworks() {
        return disableElytraFireworks;
    }

    public boolean isDisableEnderPearls() {
        return disableEnderPearls;
    }

    public boolean isDisableTrident() {
        return disableTrident;
    }

    public boolean isDisableWindCharge() {
        return disableWindCharge;
    }

    public boolean isDisableChorusFruit() {
        return disableChorusFruit;
    }

    public boolean isItemBlocked(org.bukkit.Material material) {
        return material != null && blockedItems.contains(material);
    }

    public String getMsgElytraDisabled() {
        return msgElytraDisabled;
    }

    public String getMsgElytraFireworksDisabled() {
        return msgElytraFireworksDisabled;
    }

    public String getMsgEnderPearlDisabled() {
        return msgEnderPearlDisabled;
    }

    public String getMsgTridentDisabled() {
        return msgTridentDisabled;
    }

    public String getMsgWindChargeDisabled() {
        return msgWindChargeDisabled;
    }

    public String getMsgChorusFruitDisabled() {
        return msgChorusFruitDisabled;
    }

    public String getMsgItemBlocked() {
        return msgItemBlocked;
    }
}
