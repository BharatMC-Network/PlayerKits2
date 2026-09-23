package com.bharatmc.login.api;

import com.bharatmc.login.BharatLogin;
import com.bharatmc.login.database.DatabaseManager;
import com.bharatmc.login.database.RedisManager;
import com.bharatmc.login.limbo.LimboHandler;
import com.velocitypowered.api.proxy.Player;

import java.util.UUID;
import java.util.Optional;

public class BharatLoginProviderImpl implements BharatLoginProvider {
    
    private final BharatLogin plugin;

    public BharatLoginProviderImpl(BharatLogin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean isAuthenticated(UUID playerUuid) {
        LimboHandler limbo = plugin.getLimboHandler();
        if (limbo != null && limbo.isInLimbo(playerUuid)) {
            return false;
        }
        Optional<Player> player = (Optional<Player>) (Object) plugin.getServer().getPlayer(playerUuid);
        return player.isPresent() && hasActiveSession(player.get().getUsername());
    }

    @Override
    public boolean hasActiveSession(String playerName) {
        RedisManager redis = plugin.getRedisManager();
        if (redis != null) {
            String ip = redis.getSessionIp(playerName);
            return ip != null;
        }
        return false;
    }

    @Override
    public void forceStartSession(UUID playerUuid, String ipAddress) {
        Optional<Player> playerOpt = (Optional<Player>) (Object) plugin.getServer().getPlayer(playerUuid);
        if (playerOpt.isPresent()) {
            Player player = playerOpt.get();
            if (plugin.getRedisManager() != null) {
                plugin.getRedisManager().setSession(player.getUsername(), ipAddress, player.getUniqueId());
            }
            if (plugin.getLimboHandler() != null && plugin.getLimboHandler().isInLimbo(playerUuid)) {
                plugin.getLimboHandler().release(player);
            }
        }
    }

    @Override
    public void forceEndSession(String playerName) {
        if (plugin.getRedisManager() != null) {
            plugin.getRedisManager().deleteSession(playerName);
        }
        Optional<Player> player = (Optional<Player>) (Object) plugin.getServer().getPlayer(playerName);
        if (player.isPresent() && plugin.getLimboHandler() != null) {
            plugin.getLimboHandler().capture(player.get());
        }
    }

    @Override
    public boolean isRegistered(String playerName) {
        DatabaseManager db = plugin.getDatabaseManager();
        if (db != null) {
            return db.isRegistered(playerName);
        }
        return false;
    }

    @Override
    public boolean isPremium(String playerName) {
        DatabaseManager db = plugin.getDatabaseManager();
        if (db != null) {
            return "premium".equalsIgnoreCase(db.getAccountType(playerName));
        }
        return false;
    }

    @Override
    public boolean has2FAEnabled(String playerName) {
        DatabaseManager db = plugin.getDatabaseManager();
        if (db != null) {
            return db.has2FA(playerName);
        }
        return false;
    }

    @Override
    public String getRole(String playerName) {
        DatabaseManager db = plugin.getDatabaseManager();
        if (db != null) {
            return db.getRole(playerName);
        }
        return "USER";
    }

    @Override
    public UUID getOfflineUUID(String playerName) {
        // Since velocity API usually doesn't store offline UUIDs without querying Mojang/DB,
        // we can fetch the UUID from the proxy's active players or use offline mode UUID standard.
        Optional<Player> online = (Optional<Player>) (Object) plugin.getServer().getPlayer(playerName);
        if (online.isPresent()) {
            return online.get().getUniqueId();
        }
        // Generate a v3 UUID for offline players like proxy does
        return UUID.nameUUIDFromBytes(("OfflinePlayer:" + playerName).getBytes());
    }
}
