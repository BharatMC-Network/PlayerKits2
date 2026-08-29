package com.sryel.bharatcore.bounty.util;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class Cooldowns {
    private final Map<String, Long> values = new ConcurrentHashMap<>();

    public boolean isCooling(UUID playerId, String key, long millis) {
        long now = System.currentTimeMillis();
        Long last = values.get(playerId + ":" + key);
        return last != null && now - last < millis;
    }

    public long remaining(UUID playerId, String key, long millis) {
        Long last = values.get(playerId + ":" + key);
        if (last == null) {
            return 0L;
        }
        return Math.max(0L, millis - (System.currentTimeMillis() - last));
    }

    public void mark(UUID playerId, String key) {
        values.put(playerId + ":" + key, System.currentTimeMillis());
    }

    public void clear(UUID playerId, String key) {
        values.remove(playerId + ":" + key);
    }
}
