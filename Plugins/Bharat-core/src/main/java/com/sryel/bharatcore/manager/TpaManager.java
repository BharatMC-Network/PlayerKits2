package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import org.bukkit.entity.Player;

import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class TpaManager {

    private final BharatCore plugin;
    // Thread-safe collections
    private final Map<UUID, TpaRequest> requests = new ConcurrentHashMap<>();
    private final Map<UUID, Set<UUID>> ignoredPlayers = new ConcurrentHashMap<>();
    private final Map<UUID, Long> tpaCooldowns = new ConcurrentHashMap<>();

    public TpaManager(BharatCore plugin) {
        this.plugin = plugin;
        
        // Cleanup expired TPA requests every 30 seconds — tracked for clean shutdown
        plugin.activeTasks.add(com.sryel.bharatcore.utils.SchedulerUtil.runGlobalTimer(this::cleanup, 600L, 600L));
    }

    private void cleanup() {
        // Safe to remove while iterating thanks to ConcurrentHashMap
        requests.values().removeIf(TpaRequest::isExpired);
    }

    public void handleQuit(UUID uuid) {
        requests.remove(uuid);
        ignoredPlayers.remove(uuid);
        tpaCooldowns.remove(uuid);
        removeOutgoingRequests(uuid);
    }

    public void setCooldown(UUID uuid) {
        tpaCooldowns.put(uuid, System.currentTimeMillis());
    }

    public boolean isOnCooldown(UUID uuid) {
        long lastTpa = tpaCooldowns.getOrDefault(uuid, 0L);
        return System.currentTimeMillis() - lastTpa < 3000L;
    }

    public void setToggle(UUID uuid, boolean isOff) {
        com.sryel.bharatcore.model.PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
        if (profile != null) {
            profile.setTpaEnabled(!isOff);
        }
    }

    public boolean isToggledOff(UUID uuid) {
        com.sryel.bharatcore.model.PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
        return profile != null && !profile.isTpaEnabled();
    }

    public void removeOutgoingRequests(UUID senderUuid) {
        requests.values().removeIf(req -> req.sender.equals(senderUuid));
    }

    public boolean toggleIgnore(UUID user, UUID target) {
        Set<UUID> ignores = ignoredPlayers.computeIfAbsent(user, k -> ConcurrentHashMap.newKeySet());
        if (ignores.contains(target)) {
            ignores.remove(target);
            return false;
        } else {
            ignores.add(target);
            return true;
        }
    }

    public boolean isIgnored(UUID user, UUID target) {
        Set<UUID> ignores = ignoredPlayers.get(user);
        return ignores != null && ignores.contains(target);
    }

    public enum Type {
        NORMAL, // sender goes to target
        HERE    // target goes to sender
    }

    public void addRequest(Player sender, Player target, Type type) {
        requests.put(target.getUniqueId(), new TpaRequest(sender.getUniqueId(), System.currentTimeMillis(), type));
    }

    public void addRequest(UUID sender, Player target, Type type) {
        requests.put(target.getUniqueId(), new TpaRequest(sender, System.currentTimeMillis(), type, null));
    }

    public void addRequest(UUID sender, Player target, Type type, String senderServerName) {
        requests.put(target.getUniqueId(), new TpaRequest(sender, System.currentTimeMillis(), type, senderServerName));
    }

    public TpaRequest getRequest(Player target) {
        return requests.get(target.getUniqueId());
    }

    public void removeRequest(Player target) {
        requests.remove(target.getUniqueId());
    }

    public class TpaRequest {
        public UUID sender;
        public long timestamp;
        public Type type;
        public String senderServerName;

        public TpaRequest(UUID sender, long timestamp, Type type) {
            this(sender, timestamp, type, null);
        }

        public TpaRequest(UUID sender, long timestamp, Type type, String senderServerName) {
            this.sender = sender;
            this.timestamp = timestamp;
            this.type = type;
            this.senderServerName = senderServerName;
        }

        public boolean isExpired() {
            int expiry = plugin.getConfig().getInt("teleport-settings.tpa-expiry", 120);
            return (System.currentTimeMillis() - timestamp) > (expiry * 1000L);
        }
    }
}
