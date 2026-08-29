package com.bharatmc.login.util;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class RateLimiter {

    // Cache stores IP address -> Number of attempts in the last 10 seconds
    private static final Cache<String, AtomicInteger> attemptsCache = Caffeine.newBuilder()
            .expireAfterWrite(10, TimeUnit.SECONDS)
            .build();

    /**
     * Checks if the given IP address is allowed to make a request.
     * Limits requests to maxRequests per 10 seconds.
     *
     * @param ip The IP address of the user.
     * @param maxRequests The maximum number of requests allowed in the time window.
     * @return true if the request is allowed, false if rate limited.
     */
    public static boolean tryConsume(String ip, int maxRequests) {
        AtomicInteger attempts = attemptsCache.get(ip, k -> new AtomicInteger(0));
        return attempts.incrementAndGet() <= maxRequests;
    }
}
