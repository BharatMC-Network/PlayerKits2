package com.bharatmc.login.api;

import java.util.UUID;

/**
 * Interface defining the API exposed by BharatMC-Login.
 */
public interface BharatLoginProvider {
    /**
     * Checks if a player has successfully authenticated and is not in Limbo.
     */
    boolean isAuthenticated(UUID playerUuid);

    /**
     * Checks if a player has an active session according to Redis.
     */
    boolean hasActiveSession(String playerName);

    /**
     * Forces a player session to start (e.g. from another trusted plugin).
     */
    void forceStartSession(UUID playerUuid, String ipAddress);

    /**
     * Forces a player session to end.
     */
    void forceEndSession(String playerName);

    /**
     * Checks if a player is registered in the database.
     */
    boolean isRegistered(String playerName);

    /**
     * Checks if a player is a premium (paid) Minecraft account according to the database.
     */
    boolean isPremium(String playerName);

    /**
     * Checks if a player has 2FA enabled.
     */
    boolean has2FAEnabled(String playerName);

    /**
     * Gets the player's web role (e.g. USER, ADMIN, VIP).
     */
    String getRole(String playerName);

    /**
     * Fetches the offline UUID for a given player name from the database.
     */
    UUID getOfflineUUID(String playerName);

    /**
     * Resolves a player UUID to their known Minecraft username from database or cache.
     */
    String getPlayerName(UUID playerUuid);

    /**
     * Resolves a player username to their authoritative UUID from database or cache.
     */
    UUID getPlayerUUID(String playerName);

    /**
     * Checks if a player is currently online on any Velocity proxy/subserver across the network.
     */
    boolean isOnlineNetworkWide(String playerName);

    /**
     * Directly execute commands on the central Redis connection pool.
     */
    <T> T withRedis(java.util.function.Function<io.lettuce.core.api.sync.RedisCommands<String, String>, T> fn);

    /**
     * Run a consumer on the central Redis connection pool.
     */
    void runRedis(java.util.function.Consumer<io.lettuce.core.api.sync.RedisCommands<String, String>> action);
}