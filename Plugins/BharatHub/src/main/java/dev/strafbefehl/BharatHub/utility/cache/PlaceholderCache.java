package dev.strafbefehl.BharatHub.utility.cache;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Caches PlaceholderAPI results to avoid repeated expensive calculations.
 * Each cache entry has a TTL (time-to-live) after which it expires.
 */
public class PlaceholderCache {

    private static final long DEFAULT_TTL = 2000; // 2 seconds in milliseconds
    private final Map<String, CacheEntry> cache = new HashMap<>();
    private final long ttl;

    public PlaceholderCache(long ttlMillis) {
        this.ttl = ttlMillis;
    }

    public PlaceholderCache() {
        this(DEFAULT_TTL);
    }

    /**
     * Get a cached value, or null if not cached or expired.
     *
     * @param uuid     The player UUID
     * @param template The template string
     * @return The cached result, or null if not cached/expired
     */
    public String get(UUID uuid, String template) {
        String key = generateKey(uuid, template);
        CacheEntry entry = cache.get(key);

        if (entry != null && !entry.isExpired(ttl)) {
            return entry.value;
        }

        // Remove expired entry
        if (entry != null) {
            cache.remove(key);
        }

        return null;
    }

    /**
     * Store a value in the cache.
     *
     * @param uuid     The player UUID
     * @param template The template string
     * @param result   The placeholder-parsed result
     */
    public void put(UUID uuid, String template, String result) {
        String key = generateKey(uuid, template);
        cache.put(key, new CacheEntry(result, System.currentTimeMillis()));
    }

    /**
     * Clear all cache entries for a specific player (called on player quit).
     *
     * @param uuid The player UUID
     */
    public void clearPlayer(UUID uuid) {
        cache.entrySet().removeIf(entry -> entry.getKey().startsWith(uuid.toString() + ":"));
    }

    /**
     * Clear all cache entries.
     */
    public void clear() {
        cache.clear();
    }

    /**
     * Get cache size (for debugging).
     *
     * @return Number of cached entries
     */
    public int size() {
        return cache.size();
    }

    /**
     * Clean up expired entries.
     */
    public void cleanup() {
        cache.entrySet().removeIf(entry -> entry.getValue().isExpired(ttl));
    }

    private String generateKey(UUID uuid, String template) {
        // Use hash code to reduce string length for very long templates
        return uuid.toString() + ":" + Integer.toHexString(template.hashCode());
    }

    /**
     * Inner class for cache entries.
     */
    private static class CacheEntry {
        private final String value;
        private final long timestamp;

        CacheEntry(String value, long timestamp) {
            this.value = value;
            this.timestamp = timestamp;
        }

        boolean isExpired(long ttl) {
            return System.currentTimeMillis() - timestamp > ttl;
        }
    }
}

