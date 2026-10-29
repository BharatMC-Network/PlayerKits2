package com.sryel.bharatcore.manager;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.sryel.bharatcore.BharatCore;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * Manages high-performance memory caching using Caffeine.
 * Prevents memory leaks by automatically expiring old data.
 */
public class CacheManager {

    private final BharatCore plugin;
    
    // Example: A cache for player data that expires 10 minutes after being accessed
    // Caches for player data
    private final Cache<UUID, String> playerRankCache;
    private final Cache<UUID, com.destroystokyo.paper.profile.PlayerProfile> playerProfileCache;
    private final Cache<String, java.awt.image.BufferedImage> skinTextureCache;

    private final Cache<UUID, Boolean> autoVanishPrefCache;

    public CacheManager(BharatCore plugin) {
        this.plugin = plugin;
        
        this.playerRankCache = Caffeine.newBuilder()
                .expireAfterAccess(10, TimeUnit.MINUTES)
                .maximumSize(1000)
                .build();
                
        this.playerProfileCache = Caffeine.newBuilder()
                .expireAfterAccess(1, TimeUnit.HOURS)
                .maximumSize(2000)
                .build();
                
        this.skinTextureCache = Caffeine.newBuilder()
                .expireAfterWrite(30, TimeUnit.MINUTES)
                .maximumSize(500)
                .build();

        this.autoVanishPrefCache = Caffeine.newBuilder()
                .expireAfterAccess(2, TimeUnit.HOURS)
                .maximumSize(500)
                .build();
                
        plugin.getLogger().info("Caffeine Cache Manager initialized (Automatic Leak Prevention Enabled).");
    }

    public void cachePlayerRank(UUID uuid, String rank) {
        playerRankCache.put(uuid, rank);
    }

    public String getCachedRank(UUID uuid) {
        return playerRankCache.getIfPresent(uuid);
    }

    public void invalidate(UUID uuid) {
        playerRankCache.invalidate(uuid);
    }

    public void clearAll() {
        playerRankCache.invalidateAll();
        playerProfileCache.invalidateAll();
        skinTextureCache.invalidateAll();
        autoVanishPrefCache.invalidateAll();
    }

    public void cacheAutoVanishPref(UUID uuid, boolean enabled) {
        autoVanishPrefCache.put(uuid, enabled);
    }

    public Boolean getCachedAutoVanishPref(UUID uuid) {
        return autoVanishPrefCache.getIfPresent(uuid);
    }

    // --- Skin & Profile Caching ---
    public void cacheProfile(UUID uuid, com.destroystokyo.paper.profile.PlayerProfile profile) {
        if (profile == null) return;
        playerProfileCache.put(uuid, profile);
    }

    public com.destroystokyo.paper.profile.PlayerProfile getCachedProfile(UUID uuid) {
        return playerProfileCache.getIfPresent(uuid);
    }

    public void cacheSkinTexture(String name, java.awt.image.BufferedImage image) {
        if (name == null || image == null) return;
        skinTextureCache.put(name.toLowerCase(), image);
    }

    public java.awt.image.BufferedImage getCachedSkinTexture(String name) {
        return skinTextureCache.getIfPresent(name.toLowerCase());
    }
}
