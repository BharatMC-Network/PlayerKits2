package net.bharatmc.social.managers;

import com.github.benmanes.caffeine.cache.*;
import net.bharatmc.social.api.SocialApiClient;
import org.slf4j.Logger;

import java.util.*;
import java.util.concurrent.*;

/** In-memory block list cache per player. */
public class IgnoreManager {
    private final SocialApiClient apiClient;
    private final Logger logger;
    // UUID → set of blocked UUIDs
    private final Cache<UUID, Set<UUID>> blockCache = Caffeine.newBuilder()
        .expireAfterWrite(10, TimeUnit.MINUTES).maximumSize(1000).build();

    public IgnoreManager(SocialApiClient apiClient, Logger logger) {
        this.apiClient = apiClient;
        this.logger = logger;
    }

    public CompletableFuture<Boolean> isBlocked(UUID blocker, UUID target) {
        Set<UUID> cached = blockCache.getIfPresent(blocker);
        if (cached != null) return CompletableFuture.completedFuture(cached.contains(target));
        return apiClient.getBlockList(blocker).thenApply(list -> {
            Set<UUID> set = new HashSet<>();
            for (var e : list) {
                var b = e.getAsJsonObject();
                if (b.has("uuid")) set.add(UUID.fromString(b.get("uuid").getAsString()));
            }
            blockCache.put(blocker, set);
            return set.contains(target);
        });
    }

    public void addToCache(UUID blocker, UUID target) {
        Set<UUID> set = blockCache.getIfPresent(blocker);
        if (set != null) set.add(target);
    }

    public void removeFromCache(UUID blocker, UUID target) {
        Set<UUID> set = blockCache.getIfPresent(blocker);
        if (set != null) set.remove(target);
    }
}
