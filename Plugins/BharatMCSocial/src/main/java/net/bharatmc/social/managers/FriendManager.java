package net.bharatmc.social.managers;

import com.github.benmanes.caffeine.cache.*;
import com.google.gson.JsonArray;
import net.bharatmc.social.api.SocialApiClient;
import org.slf4j.Logger;

import java.util.UUID;
import java.util.concurrent.*;

/** Caches friend lists and tracks friendship state with Caffeine. */
public class FriendManager {
    private final SocialApiClient apiClient;
    private final Logger logger;
    // UUID → friend list (cache 5 min)
    private final Cache<UUID, JsonArray> friendListCache = Caffeine.newBuilder()
        .expireAfterWrite(5, TimeUnit.MINUTES).maximumSize(1000).build();
    // UUID → friend count
    private final Cache<UUID, Integer> friendCountCache = Caffeine.newBuilder()
        .expireAfterWrite(5, TimeUnit.MINUTES).maximumSize(1000).build();

    public FriendManager(SocialApiClient apiClient, Logger logger) {
        this.apiClient = apiClient;
        this.logger = logger;
    }

    public CompletableFuture<Boolean> isFriend(UUID a, UUID b) {
        return apiClient.getFriendList(a).thenApply(friends -> {
            for (var elem : friends) {
                var f = elem.getAsJsonObject();
                if (f.has("uuid") && f.get("uuid").getAsString().equals(b.toString())) return true;
            }
            return false;
        });
    }

    public CompletableFuture<Integer> getFriendCount(UUID uuid) {
        Integer cached = friendCountCache.getIfPresent(uuid);
        if (cached != null) return CompletableFuture.completedFuture(cached);
        return apiClient.getFriendList(uuid).thenApply(friends -> {
            int count = friends.size();
            friendCountCache.put(uuid, count);
            return count;
        });
    }

    public void invalidateCache(UUID uuid) {
        friendListCache.invalidate(uuid);
        friendCountCache.invalidate(uuid);
    }
}
