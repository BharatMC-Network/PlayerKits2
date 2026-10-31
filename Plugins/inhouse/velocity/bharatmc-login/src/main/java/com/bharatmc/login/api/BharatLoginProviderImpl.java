package com.bharatmc.login.api;

import com.bharatmc.login.BharatLogin;
import com.bharatmc.login.database.DatabaseManager;
import com.bharatmc.login.database.RedisManager;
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
        if (plugin.isPlayerInLimbo(playerUuid)) {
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
            if (plugin.isPlayerInLimbo(playerUuid)) {
                com.bharatmc.login.util.RedirectUtil.releaseAndRedirect(player, plugin);
            }
        }
    }

    @Override
    public void forceEndSession(String playerName) {
        if (plugin.getRedisManager() != null) {
            plugin.getRedisManager().deleteSession(playerName);
        }
        Optional<Player> player = (Optional<Player>) (Object) plugin.getServer().getPlayer(playerName);
        if (player.isPresent()) {
            plugin.captureToLimbo(player.get());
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
        UUID dbUuid = plugin.getDatabaseManager().getUUIDByUsername(playerName);
        if (dbUuid != null) return dbUuid;
        Optional<? extends Player> online = plugin.getServer().getPlayer(playerName);
        if (online.isPresent()) {
            return online.get().getUniqueId();
        }
        return UUID.nameUUIDFromBytes(("OfflinePlayer:" + playerName).getBytes());
    }

    @Override
    public String getPlayerName(UUID playerUuid) {
        Optional<? extends Player> online = plugin.getServer().getPlayer(playerUuid);
        if (online.isPresent()) {
            return online.get().getUsername();
        }
        return plugin.getDatabaseManager().getUsernameByUUID(playerUuid);
    }

    @Override
    public UUID getPlayerUUID(String playerName) {
        return getOfflineUUID(playerName);
    }

    @Override
    public boolean isOnlineNetworkWide(String playerName) {
        return hasActiveSession(playerName);
    }

    @Override
    public <T> T withRedis(java.util.function.Function<io.lettuce.core.api.sync.RedisCommands<String, String>, T> fn) {
        RedisManager redis = plugin.getRedisManager();
        if (redis == null || redis.isClosed()) throw new IllegalStateException("Redis is not available in BharatLogin");
        return redis.withCommands(fn);
    }

    @Override
    public void runRedis(java.util.function.Consumer<io.lettuce.core.api.sync.RedisCommands<String, String>> action) {
        withRedis(cmds -> { action.accept(cmds); return null; });
    }
}