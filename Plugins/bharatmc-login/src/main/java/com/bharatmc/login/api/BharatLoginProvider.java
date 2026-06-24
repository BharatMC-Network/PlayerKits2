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
}
